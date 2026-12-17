public class BubbleSort {
	public static void main(String[] args) {
		int[] values = {64, 34, 25, 12, 22, 11, 90, 5};
		int n = values.length;

		for (int i = 0; i < n-1; i++) {
			for (int j = 0; j < n-i-1; j++) {
				if (values[j] > values[j+1]) {
					int temp = values[j];
					values[j] = values[j+1];
					values[j+1] = temp;
				}
			}
		}

		System.out.print("Sorted array: ");
		for (int i = 0; i < n; i++) {
			System.out.print(values[i] + " ");
		}
		System.out.println();

		improvedBubbleSort();
	}


	private static void improvedBubbleSort() {
		int[] values = {7, 3, 9, 12, 11};
		int n = values.length;

		for (int i = 0 ; i < n-1; i++) {
			boolean swapped = false;
			for (int j = 0; j < n-i-1; j++) {
				if(values[j] > values[j+1]) {
					int temp = values[j];
					values[j] = values[j+1];
					values[j+1] = temp;
					swapped = true;
				}
			}
			if(!swapped) {
				break;
			}
		}

		System.out.print("Sorted improved array: ");
		for (int i = 0; i < n; i++) {
			System.out.print(values[i] + " ");
		}
		System.out.println();
	}
}
