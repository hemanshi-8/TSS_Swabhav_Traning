package com.tss.security.util;

import java.security.SecureRandom;
import java.util.Base64;

public class JWTSecretGenerator {
	
	 public static void main(String[] args) {
	        // 32 bytes = 256 bits (good for HS256)
	        byte[] secretBytes = new byte[32];
	        SecureRandom secureRandom = new SecureRandom();
	        secureRandom.nextBytes(secretBytes);

	        // Base64 URL-safe (no +, /, or =)
	        String secret = Base64.getUrlEncoder().withoutPadding().encodeToString(secretBytes);

	        System.out.println("Your JWT Secret Key (Base64URL-encoded):");
	        System.out.println(secret);
	    }

}
