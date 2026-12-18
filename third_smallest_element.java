package one_dimensional_array;

public class third_smallest_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {10, 20, 5, 8, 15};

        int largest = arr[0];
        int second = arr[0];
        int third = arr[0];

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] < largest) {
                second = largest;
                largest = arr[i];
            }
            else if(arr[i] < second && arr[i] != largest) {
                second = arr[i];
            }
            else if(arr[i] < third && arr[i]<second && arr[i] != largest) {
            	third = arr[i];
            }
        }
        System.out.println("third largest: " + third);

	}

}
