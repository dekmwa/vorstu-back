package dev.vorstu.security;

import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;

import dev.vorstu.entity.AppUser;
import dev.vorstu.entity.Professor;
import dev.vorstu.entity.Student;
import dev.vorstu.repositories.AppUserRepository;
import dev.vorstu.repositories.ProfessorRepositoryV2;
import dev.vorstu.repositories.StudentRepositoryV2;
import dev.vorstu.user.Role;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.util.Base64;

@Service
public class JwtService {

    private final JwtEncoder encoder;
    private final StudentRepositoryV2 studentRepositoryV2;
    private final ProfessorRepositoryV2 professorRepositoryV2;

    public JwtService(@Value("${jwt.public-key-location}") Resource publicKeyResource,
                    @Value("${jwt.private-key-location}") Resource privateKeyResource,
                    AppUserRepository repo,
                    StudentRepositoryV2 studentRepositoryV2,
                    ProfessorRepositoryV2 professorRepositoryV2) throws Exception {
        RSAPublicKey publicKey = readPublicKey(publicKeyResource);
        RSAPrivateKey privateKey = readPrivateKey(privateKeyResource);

        JWK jwk = new RSAKey.Builder(publicKey).privateKey(privateKey).build();
        JWKSource<SecurityContext> jwks = new ImmutableJWKSet<>(new JWKSet(jwk));
        this.encoder = new NimbusJwtEncoder(jwks);

        this.studentRepositoryV2 = studentRepositoryV2;
        this.professorRepositoryV2 = professorRepositoryV2;
    }

    private JwtClaimsSet appendStudentClaims(AppUser user, JwtClaimsSet baseClaims) {
        Student student = studentRepositoryV2.getByUser(user);
        return JwtClaimsSet.from(baseClaims)
                .claim("student_id", student.getId())
                .claim("group_id", student.getGroup().getId())
                .build();
    }

    private JwtClaimsSet appendProfessorClaims(AppUser user, JwtClaimsSet baseClaims) {
        Professor professor = professorRepositoryV2.getByUser(user);
        return JwtClaimsSet.from(baseClaims)
                .claim("professor_id", professor.getId())
                .claim("professor_group_ids", 
                        professorRepositoryV2.findGroupIdsByProfessorId(professor.getId()))
                .build();
    }

    public String generateToken(AppUser user) {
        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("self")
                .issuedAt(now)
                .expiresAt(now.plusSeconds(3600))    // 1 час
                .subject(user.getUsername())
                .claim("scope", user.getRole().name())
                .claim("user_id", user.getId())
                .build();

        if (user.getRole() == Role.ROLE_STUDENT) {
            claims = appendStudentClaims(user, claims);
        } else if (user.getRole() == Role.ROLE_PROFESSOR) {
            claims = appendProfessorClaims(user, claims);
        }

        return encoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }

    // --- PEM parsing ---

    public static RSAPublicKey readPublicKey(Resource resource) throws Exception {
        String pem = readResource(resource)
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s+", "");
        byte[] der = Base64.getDecoder().decode(pem);
        return (RSAPublicKey) KeyFactory.getInstance("RSA")
                .generatePublic(new X509EncodedKeySpec(der));
    }

    public static RSAPrivateKey readPrivateKey(Resource resource) throws Exception {
        String pem = readResource(resource)
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s+", "");
        byte[] der = Base64.getDecoder().decode(pem);
        return (RSAPrivateKey) KeyFactory.getInstance("RSA")
                .generatePrivate(new PKCS8EncodedKeySpec(der));
    }

    private static String readResource(Resource resource) throws Exception {
        try (InputStream is = resource.getInputStream()) {
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}