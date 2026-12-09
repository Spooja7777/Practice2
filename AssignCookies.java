import java.util.*;
class AssignCookies {
    public static int findContentChildren(int[] g, int[] s) {
      Arrays.sort(g);
      Arrays.sort(s);
      int count=0,index=0; 
        for(int i=0;i<s.length;i++){
            while(index<g.length){
            if(s[i]>=g[index]){
                count++;
                index++;     
            }
            
        }
      }
      return count; 
    }
 public static void main(String []args){
   int []arr={1,2};
   int []arr2={1,2,3};
       System.out.println(findContentChildren(arr,arr2));
    }
    }