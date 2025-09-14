package main;

import java.util.Date;

import utils.StringUtil;

public class Block {
	public String hash;
	public String previousHash;
	private String data; // Data = simple message
	private long timeStamp;
	private int nonce;
	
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
				Integer.toString(nonce) +
				data
				);
		return calculatedHash;
	}
	
	public void mineBlock(int difficulty) {
		String target = new String(new char[difficulty]).replace('\0', '0'); // If difficulty = 5, create a string = "00000". 
		while(!hash.substring(0, difficulty).equals(target)) {
			nonce++;
			hash = calculateHash();
		}
		System.out.println("Block Mined! : " + hash);
	}
}

