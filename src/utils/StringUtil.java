package utils;

import java.security.MessageDigest;

public class StringUtil {
	// Applies SHA256 (hashing algorithm) to a string and returns the result.
	public static String applySha256(String input) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			// Applies SHA256 to our input.
			byte[] hash = digest.digest(input.getBytes("UTF-8"));
			StringBuffer hexString = new StringBuffer(); // Hash as hexadecimal
			for(int i=0; i<hash.length; i++) {
				// bitwise AND operation, to convert signed byte to an unsigned integer.
				String hex = Integer.toHexString(0xff & hash[i]);
				if(hex.length() == 1) hexString.append('0');
				hexString.append(hex);
			}
			return hexString.toString();
		}
		catch(Exception e) {
			throw new RuntimeException(e);
		}
	}
}
