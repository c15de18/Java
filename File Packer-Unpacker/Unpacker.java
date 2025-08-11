import java.io.*;
import java.util.*;

class Unpacker 
{
    public static void main(String[] args) throws Exception 
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the name of the packed file to extract:");
        String PackedFile = sobj.nextLine();

        FileInputStream fin = new FileInputStream(PackedFile);

        byte Header[] = new byte[100];  // Header size is 100 bytes
        int iRet = 0;

        while ((iRet = fin.read(Header)) != -1) 
        { 
            // Convert header to String and extract file name & size
            String strHeader = new String(Header);
            String FileName = strHeader.split(" ")[0]; // Extract file name
            int FileSize = Integer.parseInt(strHeader.split(" ")[1].trim()); // Extract file size

            // Create new file
            FileOutputStream fout = new FileOutputStream(FileName);
            byte Buffer[] = new byte[1024];
            int remainingSize = FileSize;

            // Read file content and write to extracted file
            while (remainingSize > 0) 
            {
                iRet = fin.read(Buffer, 0, Math.min(Buffer.length, remainingSize));
                fout.write(Buffer, 0, iRet);
                remainingSize -= iRet;
            }
            fout.close();
            System.out.println("Extracted: " + FileName);
        }
        fin.close();
        System.out.println("Unpacking completed!");
    }
}
