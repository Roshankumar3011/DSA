public class linearSearch_String {
    public static void main(String[] args) {
        int cout=0;
        String [] name={"Roshan","Khushi","Ritik","Suku","Piyush","Shreya","Roshan"};
        for(int i=0;i<name.length;i++){
            if (name[i]=="Roshan"){
                cout ++;
              System.out.println("index number of key of Roshan elemnet : "+i);
            }
           
            
        }
         if(cout==0){
                System.out.println("elemte does not exit ");
            }
    }
}
