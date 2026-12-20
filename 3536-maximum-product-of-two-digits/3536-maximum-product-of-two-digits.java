class Solution {
    public int maxProduct(int n) {
        int temp = n;
        int arr[] = new int[100];
        int n1 = 0;
        while(temp != 0){
            temp /= 10;
            n1++;
        }
        for(int i = 0; i < n1; i++){
            arr[i] = n % 10;
            n /= 10;
        }
        int max_product = 0;
        for(int i = 0 ;i<n1; i++){
            for(int j = i+1; j < n1 ;j++){
                int product = arr[i] * arr[j];
                if(product > max_product) max_product = product;
            }
        }
        return max_product;
    }
}