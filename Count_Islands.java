import java.util.*;

class Count_Islands {
    public int countIslands(char[][] grid) {
        if(grid==null||grid.length==0)return 0;
        int rows=grid.length;
        int cols=grid[0].length;
        int count=0;
         int[][]dirs={{-1, 0}, {1, 0}, {0, -1}, {0, 1},
            {-1, -1}, {-1, 1}, {1, -1}, {1, 1}};
      
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j]=='L'){
                    count++;
             Queue<int[]>q=new LinkedList<>();
             q.add(new int[]{i,j});
             grid[i][j]='W';
             while(!q.isEmpty()){
                 int[]curr=q.poll();
                 int r = curr[0], c = curr[1];
                 for(int[]d:dirs){
                     int nr=r+d[0];
                     int nc=c+d[1];
                     if(nr>=0&&nr<rows&&nc>=0&&nc<cols&&grid[nr][nc]=='L'){
                         grid[nr][nc]='W';
                          q.add(new int[]{nr,nc});
                     }
                 }
             }
            }
         }   
        }
        return count;
    }
}
