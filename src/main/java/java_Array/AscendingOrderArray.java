package java_Array;

public class AscendingOrderArray {
public static void main(String[] args) {
	int arr[]= {1,4,6,87,9,3,4,9};
	ASc(arr);
}
public static void ASc(int arr[]) {
for(int i=0;i<arr.length;i++) {
for(int j=i+1;j<arr.length;j++) {
if(arr[i]>arr[j]) {
	int temp=arr[i];
	arr[i]=arr[j];
	arr[j]=temp;
}
}
}
for(int a:arr) {
	System.out.println(a);
}
}
}
