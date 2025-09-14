package main;

import java.util.Date;

import utils.StringUtil;

public class Block {
	public String hash;
	public String previousHash;
	private String data;
	private long timeStamp;
	
	// Constructor
	public Block(String data, String previousHash) {
		this.data = data;
		this.previousHash = previousHash;
		this.timeStamp = new Date().getTime();
		this.hash = calculateHash();
	}
	
	public String calculateHash() {
		// Note that the hash must include hash, prevHash, data and timeStamp, to prevent our hash from getting tampered with.
		String calculatedHash = StringUtil.applySha256(
				previousHash + 
				Long.toString(timeStamp) +
				data
				);
		return calculatedHash;
	}
}

