package java_Array;

public class smallNumArray {
public static void main(String[] args) {
	int arr[]= {54,2,13,89,0,21,56};
	int min=Integer.MAX_VALUE;
	for(int i=0;i<arr.length;i++) {
		if(arr[i]<min) {
			min=arr[i];
		}
	}
	System.out.println(min);
}
}
