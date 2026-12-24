class Solution {
    public int checkOpr(char[] arr1, char[] arr2){
        int n = arr1.length;
        int opr1 = 0;
        int opr2 = 1;
    
        if(arr2[0] == '1'){
            arr2[0] = '0';
        }else{
            arr2[0] = '1';
        }
        int i = 0;
        int j = i+1;
        while (j != n){
            if(arr1[i] == arr1[j]){
                if(arr1[j] == '1'){
                    arr1[j] = '0';
                }else {
                    arr1[j] = '1';
                }
                opr1++;
            }
            i++;
            j++;
        }
        i = 0;
        j = i+1;
        while (j != n){
            if(arr2[i] == arr2[j]){
                if(arr2[j] == '1'){
                    arr2[j] = '0';
                }else {
                    arr2[j] = '1';
                }
                opr2++;
            }
            i++;
            j++;
        }
        return Math.min(opr1, opr2);
    }
    public int minOperations(String s) {
        char[] arr1 = s.toCharArray();
        char[] arr2 = s.toCharArray();
        return checkOpr (arr1, arr2);
    }
}