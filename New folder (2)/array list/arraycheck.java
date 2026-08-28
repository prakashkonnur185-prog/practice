public class arraycheck{
    public static void main(String[] args){
        int array[]={20,30,50,10,15};

        for (int i=1;i<array.length;i++){
           if(array[i]<array[i-1]){
               System.out.println("false");
               return;
             
           }
           }
           
               System.out.println("true");
               
           }
        }
        
    
