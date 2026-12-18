public class SelectionSort {
	public static void main(String[] args) {
		int[] values = {64, 34, 25, 5, 22, 11, 90, 12};
		int n = values.length;

		for (int i = 0; i < n-1; i++) {
			int min_index = i;
			for (int j = i+1; j < n; j++) {
				if(values[j] < values[min_index]) {
					min_index = j;
				}
			}
			// This results in shifting operations, which can take a longer time.
			// int min_value = values[min_index];
			// for (int k = min_index; k > i; k--) {
			// 	values[k] = values[k-1];
			// }
			// values[i] = min_value;
			
			// Swapping values solves the shifting problem.
			int temp = values[i];
			values[i] = values[min_index];
			values[min_index] = temp;
		}

		System.out.print("Sorted array: ");
		for (int i = 0; i < n; i++) {
			System.out.print(values[i] + " ");
		}
		System.out.println();
	}

}

