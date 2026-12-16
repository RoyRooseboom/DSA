public class FindLowestValue {
	public static void main(String[] args){
		int[] values = {7, 12, 5, 21, 13, 3, 8};
		int minValue = values[0];

		for (int i : values) {
			if(i < minValue) {
				minValue = i;
			}
		}

		System.out.println("Lowest value: " + minValue);
	}
}
