package Arrays;

public class JaggedArray {

	public static void main(String[] args) {
		int nums[][] = new int[3][]; // Integer Array of 3 rows and dynamic column // Jagged arrays
		nums[0] = new int[4]; // row 1 has 4 columns
		nums[1] = new int[2]; // row 2 has 2 columns
		nums[2] = new int[3]; // row 3 has 3 columns
		
		for(int i=0;i<3;i++) {
			for(int j=0;j<nums[i].length;j++) {
				nums[i][j]=(int)(Math.random()*10);
			}
		}
		
		for(int n[]:nums) {
			for(int m:n) {
				System.out.print(m+" ");
			}
			System.out.println();
		}
		
		System.out.println("3 Dimentional Arrays");
		
		int nums1[][][] = new int[3][4][5];
		
		for(int i=0;i<3;i++) {
			for(int j=0;j<4;j++) {
				for(int k=0;k<5;k++) {
					nums1[i][j][k]=(int)(Math.random()*10);
				}
			}
		}
		for(int[][] n:nums1) {
			for(int m[]:n) {
				for(int o:m) {
					System.out.print(o+" ");
				}
				System.out.println();
			}
			System.out.println();
		}

	}

}
