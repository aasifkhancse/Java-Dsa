import java.util.*;

public class SlidingWindowMaximum  {


	public static class Pair implements Comparable<Pair> {
		int val;
		int inx;

		Pair(int val,int inx) {
			this.val = val;
			this.inx = inx;
		}

		@Override
		public int compareTo(Pair p) {
			return p.val - this.val;
		}
	}

	public static void slidingWindow(int arr[],int k) {

		PriorityQueue<Pair> q = new PriorityQueue<>();
		int n = arr.length;
		int repo[] = new int[n-k+1];

		for(int i=0; i<k; i++) {
			q.add(new Pair(arr[i],i));
		}

		repo[0] = q.peek().val;

		for(int i=k; i<n; i++) {
			while(q.peek().inx <= (i-k) && q.size() > 0) {
				q.remove();
			}

			q.add(new Pair(arr[i],i));
			repo[i-k+1] = q.peek().val;
		}

		for(int i=0; i<repo.length; i++) {
			System.out.print(repo[i]+" ");
		}
		System.out.println();
	}
	public static void main(String[] args) {

		int arr[] = {9,8,5,6,7,4,3,2,1,0};
		slidingWindow(arr,3);
	}
}




