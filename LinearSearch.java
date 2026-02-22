public class LinearSearch {
    public static void main (String ar[]){
        int cout=0;
        int max=0;
        int arr[]={12,2,6,1,3,10,12,67,54,32,20};
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }
            if (arr[i]==32){
                cout ++;
              System.out.println("index number of key of 10 elemnet : "+i);
            }
           
            
        }
         if(cout==0){
                System.out.println("elemte does not exit ");
            }
            System.out.println("maximum : "+max);
        
    }
}
