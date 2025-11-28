package IO;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;

public class IODemo {
    // InputStream
    // OutputStream
    public static void main(String[] args) throws IOException {
        byte a[]={1,2,3,4,5};
        ByteArrayInputStream b=new ByteArrayInputStream(a);
        b.read();
        FileInputStream f=new FileInputStream("hello");// taking a file as an input
        f.read();
//        InputStreamReader

        // BufferedInputStream b1=new BufferedInputStream(System.in);
        // b1.read();
        // System.out.println(b);
        // Reader



    }
}
