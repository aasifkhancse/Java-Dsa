import java.util.*;
public class MinimumNthRopes
{

	public static void main(String[] args) {

		PriorityQueue<Integer> pq = new PriorityQueue<>();
		int []arr = {5,6,7,8,3,4,1,2,9};

		for(int i=0; i<arr.length; i++) {
			pq.add(arr[i]);
		}

		int ans = 0;
		while(pq.size() > 1) {
			int m = pq.remove();
			int n = pq.remove();
			ans = m + n;
			pq.add(ans);
		}

		System.out.println(ans);

	}
}