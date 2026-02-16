import java.util.Random;

public class MaximumContiguousSubsequence {
  //MscON3
    public static int mscOn3(int[] X){
        int n=X.length;
        int maxsofar=0;

        for(int low=0;low<n;low++){
          for(int high=low;high<n;high++){
              int sum=0;
              for(int r=low;r<high;r++){
                  sum+=X[r];
                  if(sum>maxsofar){
                      maxsofar=sum;

                  }
              }
          }
        }
        return maxsofar;
    }
    public static int mscOn2A(int[] X){
        int n= X.length;
        int maxsofar=0;

        for(int low=0;low<n;low++){
            int sum=0;
            for(int r=low;r<n;r++){
                sum+=X[r];
                if(sum>maxsofar){
                    maxsofar=sum;
                }

            }
        }
        return maxsofar;

    }
    public static int mscOn2B(int[] X){
        int n=X.length;
        int[] prefix=new int[n+1];

        for(int i=0;i<n;i++){
            prefix[i]=prefix[i-1]+X[i];
            int maxsofar=0;
        for(int low=0;low<n;low++){
            for(int high=low;high<n;high++){
                int sum=prefix[high]-prefix[low-1];
                if(sum>maxsofar){
                    maxsofar=sum;
                }

            }
        }
        }
        return n;
    }
    public static int mcsOn(int[] X){
        int N=X.length;
        int maxsofar=0;
        int maxToHere=0;

        for(int i=1;i<N;i++){
            maxToHere=Math.max(0,maxToHere +X[i]);
            maxsofar=Math.max(maxsofar,maxToHere);

        }
        return N;
    }
    public static int[] array(int n){
        Random rand=new Random();
        int[] arr=new int[n];

        for(int i=1;i<n;i++){
            arr[i]=rand.nextInt(20);

        }

        return arr;
    }
    public static void main(String[] args){
        int n=20;

    }



    }


}
