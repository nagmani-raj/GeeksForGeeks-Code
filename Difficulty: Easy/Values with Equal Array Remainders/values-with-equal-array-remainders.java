class Solution {
    public int sameMod(int[] arr) {
        int n = arr.length;
        int max = arr[0];
        int count = 1;
        
        
        for(int i=1; i<n; i++){
            if(arr[i] == arr[i-1]){
                count++;
            }
            max = Math.max(max, arr[i]);
        }
        
        if(count == n) return -1;
        int key = 1;
        
        for(int i=2; i<=max; i++){
            int x = arr[0]%i;
              int l = 0;
            for(int j=0; j<n; j++){
                if(arr[j]%i!=x) break;
              l++;
            }
            if(l==n)
            key++;
            
        }
        return key;
        
    }
}