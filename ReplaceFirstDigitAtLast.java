class ReplaceFirstDigitAtLast {

	public static int lastDigit(int num){
		 while(num>9)
		 	num=num/10;
		 return num;
	}
	public static int countDigits(int num){
		 int cnt=0;
		  while(num>0){
		  	 num=num/10;
		  	 cnt++;
		  }
		  return cnt;
	}

	public static int getMultiplier(int digits){
		int multipler=10; int res=1;
		int i=1;
		while(i<digits){
			 res=res*multipler;
			i++;
		}
     return res;
	}


	static void replaceFirstDigitAtLast(int A[]){
		for(int i=0;i<A.length;i++){
			  int x=lastDigit(A[i]);
			  int digits=countDigits(A[i]);
			  int y=A[i]%getMultiplier(digits);
			  A[i]=y*10+x;
        		}
	}
	static void displayArray(int A[]){
		  for(int ele:A){
		  	System.out.print(ele+"  ");
		  }
		  System.out.println();
	}


	public static void main(String[] args) {
		 
		 int arr[]= {123,235,6754,3257,64,2367,288,35,645,374};
                   // x=1 ---> firstDigit
		 		   // 23 ---> num%*(10)
		 		   // digitcounting
		           // multipler
		           //y=23 ---> num%(multipler)
		           // y*10+x
                   // 231
		 displayArray(arr);

		 replaceFirstDigitAtLast(arr);

		displayArray(arr);   

		
}	
}








	
