class Solution {
   // New Appraoch #1
   public int countGoodRectangles(int[][] rectangles) {
        int cnt = 0, max = 0;
        for (int []rectangle: rectangles) {
	    //	get the minimum from width and height
            int side = Math.min(rectangle[0], rectangle[1]); //[4,6], you can cut it to get a square with a side length of at most  4.
            if (side > max) {  //comparing max side with new side 
                cnt = 1; // intialise count with 1
                max = side; //update the max by new side 
            }else if (side == max) { // square with maxlength 
                cnt++; //just increase the count of square with max len
            }
        }
        return cnt;
    }
}
  //Old Appraoch
   
// class Solution {
//     public int countGoodRectangles(int[][] rectangles) {
//         int l=0;int k=4;
//         int w=0;
//         int cnt=0;int out=0;
//         for(int i=0;i<rectangles.length-1;i++){
//              for(int j=i+1;j<rectangles.length-1;j++){
//                     for (int k = i; k <=j; k++){
//    l=rectangles[k];w=rectangles[k+1];
//     if(k<= l && k <= w){
//         out+=Math.max(cnt(l,w));
//                 }
//         }            
//         }
//     }return out;}

// }
