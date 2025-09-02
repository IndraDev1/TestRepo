
public class PrintingIndex {
	public static void main(String[] args) {
		
		int arr[] = {1,2,3,1,3,4,5,6,7,8,1,5,1,9,0,1};
		
		int element =1;
		int pos=0;
		int count=0;
		for(int i=0; i< arr.length;i++) {
			if(arr[i]==element)
			{
				count++;
				if(count==2)
				{
					pos=i;
					System.out.println(pos);
				}

			}
				
		}
		if(pos==0)
		{
			System.out.println("No such element found");
		}
	}
}
