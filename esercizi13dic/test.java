import java.util.*;


class test{
	
	static void main(String[] args){
		
		ArrayList <String> N = new ArrayList<String>();
		ArrayList <Integer> M = new ArrayList<Integer>();
		
		
		for(int i = 0; i < 200; i++){
			M.add(0, i);
		}
		
		for(int i = 0; i < M.size(); i++){
			System.out.println(M);
		}
	}
	
}