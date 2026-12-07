import java.util.*;

public class MinHeapMethod {

	static class Heap {
		ArrayList<Integer>arr = new ArrayList<>();

		public void add(int data) {
			arr.add(data);

			int childinx = arr.size()-1;
			int parentinx = (childinx-1)/2;

			while(arr.get(parentinx) > arr.get(childinx)) {
				int a = arr.get(parentinx);
				int b = arr.get(childinx);
				arr.set(childinx,a);
				arr.set(parentinx,b);
				childinx = parentinx;
				parentinx = (childinx-1)/2;
			}
		}
		public boolean empty() {
			return arr.size() == 0;
		}

		public int peek() {
			return arr.get(0);
		}
		private void heapfy(int i) {
			int left = (2*i)+1;
			int right = (2*i)+2;
			int mininx = i;

			if(left < arr.size() && arr.get(mininx) > arr.get(left)) {
				mininx = left;
			}

			if(right < arr.size() && arr.get(mininx) > arr.get(right)) {
				mininx = right;
			}

			if(mininx != i) {
				int a = arr.get(mininx);
				int b = arr.get(i);
				arr.set(i,a);
				arr.set(mininx,b);

				heapfy(mininx);
			}
		}

		public void remove() {
			int data = arr.get(0);
			//	System.out.println(data);
			int a = arr.get(0);
			int b = arr.get(arr.size()-1);
			arr.set(arr.size()-1,a);
			arr.set(0,b);

			arr.remove(arr.size()-1);

			heapfy(0);

		}


	}


	public static void main(String[] args) {
		Heap h = new Heap();
		h.add(10);
		h.add(9);
		h.add(8);
		h.add(6);
		h.add(5);
		h.add(4);
		h.add(7);
		h.add(3);
		h.add(2);
		h.add(1);
		h.add(0);


		while(!h.empty()) {
			System.out.print(h.peek()+ " ");
			h.remove();
		}
	}
}




