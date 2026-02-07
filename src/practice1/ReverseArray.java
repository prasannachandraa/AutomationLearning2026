package practice1;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input="Its a Happy Day";
		String output="";
		
		String[] words=input.split( " ");
		
		for(int i=words.length-1; i>=0; i--) {
			output= output + words[i] +" ";
		}
		System.out.println("Input is:" +input);
		System.out.println("Output is:" +output);
		

	}

}
