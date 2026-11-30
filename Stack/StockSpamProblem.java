import java.util.*;

public class StockSpamProblem {

	public static void stockSpamProblem(int stock[],int spam[]) {
		Stack<Integer>s = new Stack<>();
		spam[0] = 1;
		s.push(0);

		for(int i=1; i<stock.length; i++) {
			int currPrice = stock[i];

			while(!s.empty() && currPrice >= stock[s.peek()]) {
				s.pop();
			}

			if(s.empty()) {
				spam[i] = i+1;
			}
			else {
				int prevtHigh = s.peek();
				spam[i] = i - prevtHigh;
			}
			s.push(i);
		}
	}
	public static void main(String[] args) {
		int []stock = {100,20,30,40,20,110};
		int []spam = new int[stock.length];
		stockSpamProblem(stock,spam);

		for(int i=0; i<spam.length; i++) {
			System.out.print(spam[i]+" ");
		}
	}
}