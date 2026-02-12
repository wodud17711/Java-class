package ch06;

public class Exercise6_22 {
	
	public static boolean isNumber(String str) {
		if(str==null || str.length()==0) {
			return false;
		}else {
			for(int j=0; j<str.length() ; j++) {
				if(str.charAt(j)==' ' || str.charAt(j)<'0' || str.charAt(j)>'9') {
						return false;
				}
			}
		}
		return true;
	}

	public static void main(String[] args) {
		String str = "1234";
		System.out.println(str+"은(는) 숫자입니까? " + isNumber(str));
		
		str = "1234o";
		System.out.println(str+"은(는) 숫자입니까? " + isNumber(str));

	}

}
