package h2;

public class H2_main {
	public static void main(String[] args){
		int i=-3;
		int j=2;
		int k=3;
		int min;
		int max;
		
		if(i>=j & i>=k) {
			max = i;
		}
		else{
			if(j>k) {
				max=j;
			}
			else {max=k;
			}
		}
		System.out.println(max);

		if(i<=j & i<=k) {
			min = i;
		}
		else{
			if(j<k) {
				min=j;
			}
			else {min=k;	
			}
		}
		System.out.println(min);
	}
}