package java_Array;

public class removeDuplicate {
public static void main(String[] args) {
	int arr[]= {1,2,4,3,3,5,4,7,9};
	
	for(int i=0;i<arr.length;i++) {
		boolean duplicate=false;
	for(int j=0;j<arr.length;j++) {
		if(i!=j && arr[i]==arr[j]) {
			duplicate=true;
			break;
		}
	}
	if(!duplicate) {
		System.out.println(arr[i]);
	}
	}
	}
}
