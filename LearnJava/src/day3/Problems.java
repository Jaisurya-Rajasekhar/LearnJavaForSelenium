package day3;

public class Problems {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//reverse the string
//		String a="welcome";
//		String rev="";
//		
//		for(int i=a.length()-1;i>=0;i--) {
//			
//			rev=rev+a.charAt(i);
//		}
//		System.out.println(rev);
//		
	
		
		
		String a="iiiiaaaaabbbbcccccrtyie";
		int count=0;
		
		for(int i=0;i<a.length();i++) {
			
			if(a.charAt(i)=='i') {
				count++;
			}
			
			
		}
		System.out.println(count);
		

	}

}
