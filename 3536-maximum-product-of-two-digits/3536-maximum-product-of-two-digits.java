class Solution {
    public int maxProduct(int n) {
        int arr[] = new int[100];
        for(int i = 0; n != 0; i++){
            arr[i] = n % 10;
            n /= 10;
        }
        int max_product = 0;
        for(int i = 0 ;i<arr.length-1; i++){
            for(int j = i+1; j< arr.length-1;j++){
                int product = arr[i] * arr[j];
                if(product > max_product) max_product = product;
            }
        }
        return max_product;
    }
}