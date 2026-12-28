class Solution {
    public int minLights(int[] lights) {
        int count = lights[0];
        boolean arr[] = new boolean[lights.length];
        if(lights[0] > 0){
            arr[0] = true;
        }
        
        for(int i=1;i<lights.length;i++){
            if(lights[i]>0){
                arr[i] = true;
            }
            if(count > 0){
                arr[i] = true;
            }
            count = Math.max(count-1, lights[i]);
        }
        count = lights[lights.length-1];
        for(int i=lights.length-2;i>=0;i--){
            if(count > 0){
                arr[i] = true;
            }
            count = Math.max(count -1, lights[i]);
        }
    
        count = 0;
        int ans = 0;
        for(int i=0;i<lights.length;i++){
            if(!arr[i]){
                if(i+2 >= arr.length){
                    count++;
                    break;
                }
                if(!arr[i+1] && !arr[i+2]){
                    count++;
                    i+=2;
                }
                else{
                    count++;
                    arr[i+1] = true;
                    arr[i+2] = true;
                }
            }
        }
        
        return count;

    }
}