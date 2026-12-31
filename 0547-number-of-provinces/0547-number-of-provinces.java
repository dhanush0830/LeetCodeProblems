class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean visited[] = new boolean[n];
        Deque<Integer> stack = new ArrayDeque<>();
        int count =0;

        for(int i = 0;i < n;i++){

            
            if(!visited[i]){
                count++;
                visited[i]=true;
                stack.push(i);

                while(!stack.isEmpty()){
                    int city = stack.pop();

                    for(int j=0;j<n;j++){ 

                    if(isConnected[city][j] == 1 && !visited[j]){
                        stack.push(j);
                         visited[j]=true;
                    }
                   

                    }
                }
            }

        }
        return count;
        
    }
}