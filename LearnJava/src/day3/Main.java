package day3;
import java.util.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//declaration
//		String a="hai";
//		String z=new String("welcome");

		//String methods
		//length
		String a="hello World!";
		String b="Welcome to Java";
		String c="Lets play with selenium!!";
//		System.out.println(a.length());
		//concat
//		System.out.println(a.concat(b).concat(c));
		
		//trim()
//		String d="    welcome   ";
//		System.out.println(d);
//		System.out.println(d.trim());
//		System.out.println(d.length());
		
		//charAt
//		String d="hello";
//		System.out.println(d.charAt(2));
		
		//contains()
//		String j="welcome";
//		System.out.println(j.contains("Wel"));
		
		//equals
		String j="Hai";
		String s="hai";
		//System.out.println(j.equals(s));
		
		//equalIgnoreCase()
//		System.out.println(j.equalsIgnoreCase(s));
		
		
		//replace()
//		String u="Hai Let us play with selenium";
//		System.out.println(u.replace(" ","hai"));
		
		//substring()
		
//		String u="Hai Let us play with selenium";
//		
//		System.out.println(u.substring(1,5));
		
		//toUpperCase(), toLowerCase()
//		String u="Hai Let us play with selenium";
//		System.out.println(u.toUpperCase());
//		System.out.println(u.toLowerCase());
	
		
		//split() -> *, %, ^, &, (,)
//		String u="jais@yopmail.com";
//		
//		String []g=u.split("@");
//		System.out.println(Arrays.toString(g));
		
		
		String l="welcome";
		String rev="";
		
		for(int i=l.length()-1;i>=0;i--) {
			
			rev=rev+l.charAt(i);
		}
//		System.out.println(rev);
		
		
		//declare
//		StringBuilder sb=new StringBuilder("welcome");
//		
//		System.out.println(sb.reverse());
//		
//		
//		StringBuffer sb1=new StringBuffer("hai");
//		
//		System.out.println(sb1.reverse());
		
		
		//string mutability
		
//		String x="welcome";
//		String x1="java";
//		x.concat(x1);
//		System.out.println(x);
		
//		String sb3="welcome";
//		StringBuilder sb=new StringBuilder("welcome");
//		StringBuilder sb1=new StringBuilder("java");
//		String sb2="playwright";
//		sb.append(sb2);
//		System.out.println(sb);
		
		
	//	String Comparison
		
//		String sb4="welcome";
//		String sb5="welcome";
//		
//		System.out.println(sb4==sb5);
//		System.out.println(sb4.equals(sb5));
		
		String sb6=new String("welcome");
		String sb7="welcome";
		
		System.out.println(sb6==sb7); //false
		System.out.println(sb6.equals(sb7)); //true
		
//		StringBuilder sb8=new StringBuilder("welcome");
//		String sb9="welcome";
//		
//		System.out.println(sb8.equals(sb9));
			
		// == will compare the objects
		// .equals() will check the actual value
		
	
		
		
		
		
	}

}
