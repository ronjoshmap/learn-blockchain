package main;

import java.util.ArrayList;
import com.google.gson.GsonBuilder;

public class BlockChain {
	
	public static ArrayList<Block> blockChain = new ArrayList<Block>();
	public static int difficulty = 5;
	
	public static void main(String[] args) {
		// Add our blocks to the blockChain ArrayList.
		blockChain.add(new Block("Hi im the first block", "0"));
		System.out.println("Attempting to mine block 1...");
		blockChain.get(0).mineBlock(difficulty);
		
		blockChain.add(new Block("Yo im the second block", blockChain.get(blockChain.size()-1).hash));
		System.out.println("Attempting to mine block 2...");
		blockChain.get(1).mineBlock(difficulty);
		
		blockChain.add(new Block("Heya im the third block", blockChain.get(blockChain.size()-1).hash));
		System.out.println("Attempting to mine block 3...");
		blockChain.get(2).mineBlock(difficulty);
		
		System.out.println("\nBlockchain is Valid: " + isChainValid());
		
		String blockChainJson = new GsonBuilder().setPrettyPrinting().create().toJson(blockChain);
		System.out.println("\nThe blockchain: ");
		System.out.println(blockChainJson);
	}
	
	public static Boolean isChainValid() {
		Block currentBlock;
		Block previousBlock;
		String hashTarget = new String(new char[difficulty]).replace('\0', '0');
		
		// Loop through blockChain to check hashes:
		for(int i=1; i<blockChain.size(); i++) {
			currentBlock = blockChain.get(i);
			previousBlock = blockChain.get(i-1);
			// Compare registered hash and calculated hash:
			if(!currentBlock.hash.equals(currentBlock.calculateHash())) {
				System.out.println("Current hashes not equal.");
				return false;
			}
			// Compare previous hash and registered previous hash:
			if(!previousBlock.hash.equals(currentBlock.previousHash)) {
				System.out.println("Previous hashes not equal.");
				return false;
			}
			
			// Check if hash is solved:
			if(!currentBlock.hash.substring(0, difficulty).equals(hashTarget)) {
				System.out.println("This block hasn't been mined yet!");
				return false;
			}
		}
		return true;
	}
}
