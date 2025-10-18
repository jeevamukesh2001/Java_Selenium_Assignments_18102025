package string;

public class test2 {
    public static void main(String[] args) {
        String str = "I have joined HCL in Mar 2024. Now I am getting trained in java selenium";
        int pos=0,k=0,c=0;
        while(pos!=-1) {
    		pos=str.indexOf(" ",k);
    		c+=1;
    		if(c==4) System.out.println("4th word : "+str.substring(k,pos));
    		if(c==6) System.out.println("6th word : "+str.substring(k,pos));
    		k=pos+1;
        }
    }
}