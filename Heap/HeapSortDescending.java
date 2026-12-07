import java.util.*;

public class HeapSortDescending {

	public static void heapify(int arr[],int i,int size) {
		int left = 2*i+1;
		int right = 2*i+2;
		int maxInx = i;

		if(left<size && arr[left] < arr[maxInx]) {
			maxInx = left;
		}

		if(right<size && arr[right] < arr[maxInx]) {
			maxInx = right;
		}

		if(maxInx != i) {
			int a = arr[i];
			int b = arr[maxInx];
			arr[i] = b;
			arr[maxInx] = a;

			heapify(arr,maxInx,size);
		}


	}

	public static void heapSort(int arr[]) {
		int n = arr.length;

		for(int i=n/2; i>=0; i--) {
			heapify(arr,i,arr.length);
		}

		for(int i=n-1; i>0; i--) {
			int a = arr[0];
			int b = arr[i];
			arr[0] = b;
			arr[i] = a;

			heapify(arr,0,i);
		}

	}

	public static void main(String[] args) {

		int arr[] = {9,8,5,6,7,4,3,2,1,0};
		heapSort(arr);

		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
}




