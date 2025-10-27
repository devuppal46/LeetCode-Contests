class Solution {
    public String maxSumOfSquares(int num, int sum) {

        StringBuilder sb = new StringBuilder("");
        for (int i=0 ; i<num ; i++){
            if (sum > 9){
                sb.append(9);
                sum -=9;
            }else{
                sb.append(sum);
                sum -=sum;
            }
        }
        if (sum > 0) return "";
        else return sb.toString();
        
    }
}