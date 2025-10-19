
public class Hash {
	int[] table = new int[13];
	int[] bucketTable = new int[10];
	final int N = 13;
	final int PRIME = 19;
	
	public void add(int num) {
		int index = num % N;
		
		int q = num / N;
		int offset;
		if (q % N != 0) {
			offset = q;
		} else {
			offset = PRIME;
		}
		
		while (table[index] != 0) {
			index = (index + offset) % N;
		}
		
		table[index] = num;
	}
	
	public String search(int num) {
		int index = num % N;
		
		int q = num / N;
		int offset;
		if (q % N != 0) {
			offset = q;
		} else {
			offset = PRIME;
		}
		
		int comparisons = 1;
		int newIndex = index;
		int i = 0;
		
		while (table[newIndex] != 0) {
			if (table[newIndex] == num) {
				return "key " + num + ": " + comparisons;
			}
			if (i == N) {
			    return "Table is full — cannot insert ";
			}
			newIndex = (index + offset * (++i)) % N;
			comparisons++;
		}
		return "Not found";
	}
	
	public void bucketHash(int num) {
		final int N = 10;
		int index = num % N;
		System.out.println("Index " + index + ": " + num);
	}
	
	public void printTable() {
    	for (int i = 0; i < N; i++) {
    		System.out.println("Index " + i + ": " + table[i]);
    	}
    }
	
	public static void main(String[] args) {
		int[] arr = {27, 53, 13, 10, 138, 109, 49, 174, 26, 24};
		
		Hash hash = new Hash();
		
		for (int key : arr) {
			hash.add(key);
		}
		
		System.out.println();
		
		for (int key : arr) {
			System.out.println(hash.search(key));
		}
		
		hash.printTable();
		System.out.println();
		
		for (int key : arr) {
			hash.bucketHash(key);
		}
	}
}
