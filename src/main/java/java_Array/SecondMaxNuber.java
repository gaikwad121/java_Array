package java_Array;

public class SecondMaxNuber {
public static void main(String[] args) {
	int arr[]= {32,54,78,23,90,12,34,56};
	int max=Integer.MIN_VALUE;
for(int i=0;i<arr.length;i++) {
	if(arr[i]>max) {
		max=arr[i];
	}
}
int secondMax=Integer.MIN_VALUE;
for(int i=0;i<arr.length;i++) {
	if(arr[i]!=max && arr[i]>secondMax) {
		secondMax=arr[i];
	}
}
System.out.println(secondMax);
}
}
