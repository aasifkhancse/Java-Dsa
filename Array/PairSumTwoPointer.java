import java.util.*;

public class PairSumTwoPointer {
	public static boolean pairSum(ArrayList<Integer>arr,int target) {
		int bp = 0;
		int n = arr.size();
		for(int i=0; i<n-1; i++) {
			if(arr.get(i) > arr.get(i+1)) {
				bp = i;
				break;
			}
		}

		int i = bp+1;
		int j = bp;

		while(i != j) {
			if(arr.get(i) + arr.get(j) == target) {
				return true;
			}

			if(arr.get(i) + arr.get(j) < target) {
				i = (i+1)%n;
			}
			else {
				j = (n+j-1)%n;
			}
		}
		return false;
	}
	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>();
		arr.add(50);
		arr.add(60);
		arr.add(70);
		arr.add(80);
		arr.add(90);
		arr.add(10);
		arr.add(20);
		arr.add(30);
		arr.add(40);

		System.out.println(pairSum(arr,980));

	}
}