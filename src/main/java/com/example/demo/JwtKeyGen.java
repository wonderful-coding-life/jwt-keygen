package com.example.demo;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;
import java.util.Optional;

@Component
public class JwtKeyGen implements ApplicationRunner {
    @Override
    public void run(ApplicationArguments args) throws Exception {
        String outputDir = getOption(args, "o", "output")
                .orElse(System.getProperty("user.home") + "/.jwt");

        int keySize = getOption(args, "s", "size")
                .map(Integer::parseInt)
                .orElse(2048);

        Path outputPath = Path.of(outputDir);
        Files.createDirectories(outputPath);

        Path privateKeyPath = outputPath.resolve("app.key");
        Path publicKeyPath = outputPath.resolve("app.pub");

        KeyPair keyPair = generateRsaKeyPair(keySize);

        String privateKeyPem = toPem("PRIVATE KEY", keyPair.getPrivate().getEncoded());
        String publicKeyPem = toPem("PUBLIC KEY", keyPair.getPublic().getEncoded());

        Files.writeString(privateKeyPath, privateKeyPem, StandardCharsets.UTF_8);
        Files.writeString(publicKeyPath, publicKeyPem, StandardCharsets.UTF_8);

        System.out.println("JWT RSA Key generated.");
        System.out.println("Private Key : " + privateKeyPath.toAbsolutePath());
        System.out.println("Public Key  : " + publicKeyPath.toAbsolutePath());
        System.out.println("Algorithm   : RSA");
        System.out.println("Key Size    : " + keySize);
    }

    private KeyPair generateRsaKeyPair(int keySize) throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(keySize);
        return generator.generateKeyPair();
    }

    private String toPem(String type, byte[] encoded) {
        return "-----BEGIN " + type + "-----\n"
                + Base64.getMimeEncoder(64, "\n".getBytes(StandardCharsets.UTF_8))
                .encodeToString(encoded)
                + "\n-----END " + type + "-----\n";
    }

    private Optional<String> getOption(
            ApplicationArguments args,
            String shortName,
            String longName) {

        if (args.containsOption(shortName)) {
            return Optional.ofNullable(args.getOptionValues(shortName))
                    .filter(v -> !v.isEmpty())
                    .map(v -> v.getFirst());
        }

        if (args.containsOption(longName)) {
            return Optional.ofNullable(args.getOptionValues(longName))
                    .filter(v -> !v.isEmpty())
                    .map(v -> v.getFirst());
        }

        return Optional.empty();
    }
}
