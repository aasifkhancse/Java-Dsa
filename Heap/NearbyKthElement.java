import java.util.*;

public class NearbyKthElement {

	public static class Point implements Comparable<Point> {
		int x;
		int y;
		int i;
		int sq;

		Point(int x,int y,int i,int sq) {
			this.x = x;
			this.y = y;
			this.i = i;
			this.sq = sq;
		}

		@Override
		public int compareTo(Point h) {
			return this.sq - h.sq;
		}
	}




	public static void main(String[] args) {

		int arr[][] = {{9,1},{9,2},{2,3},{9,4},{4,5}};
		int k = 2;
		PriorityQueue<Point>pq = new PriorityQueue<>();

		for(int j=0; j<arr.length; j++) {
			int sqr = (arr[j][0]*arr[j][0]) + (arr[j][1]*arr[j][1]);
			pq.add(new Point(arr[j][0],arr[j][1],j,sqr));
		}

		for(int j=0; j<k; j++) {
			System.out.println("P"+pq.remove().i);
		}

	}
}




