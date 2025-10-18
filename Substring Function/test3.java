package string;

public class test3 {
    public static void main(String[] args) {
        String str = "Hello how are you?";
        int pos=0,k=0,c=0;
        while(pos!=-1) {
    		pos=str.indexOf(" ",k);
    		c+=1;
    		if(c!=4)System.out.println(str.substring(k,pos)+" - "+k+" - "+pos);
    		else System.out.println(str.substring(k)+" - "+k+" - "+pos);
    		k=pos+1;
    	}
    }
}