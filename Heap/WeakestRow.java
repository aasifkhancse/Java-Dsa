import java.util.*;
public class WeakestRow {

	public static class Row implements Comparable<Row> {
		int soldier;
		int inx;

		Row(int soldier, int inx) {
			this.soldier = soldier;
			this.inx = inx;
		}

		@Override
		public int compareTo(Row r) {
			if(this.soldier == r.soldier) {
				return this.inx - r.inx;
			}
			return this.soldier - r.soldier;
		}
	}



	public static void main(String[] args) {

		PriorityQueue<Row> pq = new PriorityQueue<>();
		int [][]arr = {{1,1,0,0,0},
			{1,1,1,1,1},
			{1,0,0,0,0},
			{1,1,1,1,0},
			{1,0,0,0,0},
			{0,1,0,1,0}
		};

		int k = 2;

		for(int i=0; i<arr.length; i++) {
			int ans = 0;
			for(int j=0; j<arr[0].length; j++) {
				ans += arr[i][j] == 1 ? 1 : 0;
			}
			pq.add(new Row(ans,i));
		}

		for(int i=0; i<k; i++) {
			System.out.println("R"+pq.remove().inx);
		}

	}
}