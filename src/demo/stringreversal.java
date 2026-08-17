package demo;

public class stringreversal {

	public static void main(String[] args) {
		
		String st = "hello";
		
//		int size = st.length();
//		
//		System.out.println(size);
//		
//		int i,j;
//		char temp;
//		char[] arr = st.toCharArray();
//		
//		for(char v:arr)
//		{
//			System.out.print(v);
//		}
//		System.out.println();
//		
//		for(i=0,j=size-1; i<j; i++,j--)
//		{
//			temp = arr[i];
//			arr[i] = arr[j];
//			arr[j] = temp;
//		}
//		
//		for(char v1:arr)
//		{
//			System.out.print(v1);
//		}
		String reverse = "";
		
		
		for(int i= (st.length())-1;i>=0;i--)
		{
			reverse = reverse+st.charAt(i);
		}
		
		System.out.println(reverse);

	}

}
