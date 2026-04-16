import java.io.*;
import java.net.*;

class Sender {
    static String enc(String s,int k){
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            if(Character.isUpperCase(c))
                sb.append((char)('A'+(c-'A'+k)%26));
            else if(Character.isLowerCase(c))
                sb.append((char)('a'+(c-'a'+k)%26));
            else sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args)throws Exception{
        Socket s=new Socket("localhost",12000);
        DataOutputStream out=new DataOutputStream(s.getOutputStream());

        String text="HELLO";
        int key=3;

        String c=enc(text,key);
        System.out.println("Cipher="+c);

        out.writeInt(key);
        out.writeUTF(c);
        s.close();
    }
}