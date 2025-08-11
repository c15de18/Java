import java.util.*;
import java.io.*;

class Packer
{
    public static void main(String arg[]) throws Exception
    {
        System.out.println("-------------------------------------------------------------");
        System.out.println("---------------Marvelllous Packer Unpacker-------------------");
        Scanner sobj = new Scanner(System.in);
        boolean bret = false;

        System.out.println("Enter the name of Directory : ");
        String DirectoryName = sobj.nextLine();

        System.out.println("Enter the name of packed file that you want to create : ");
        String PackedFile = sobj.nextLine();

        File fobjPack = new File(PackedFile);

        bret = fobjPack.createNewFile();
        if(bret == false)
        {
            System.out.println("Unable to create packed file...");
            return;
        }

        File fobj = new File(DirectoryName);

        bret = fobj.isDirectory();
        if(bret == true)
        {
            System.out.println("Directory is present");

            File Arr[] = fobj.listFiles();
            System.out.println("Number of files in the directory are : "+Arr.length);

            String Header = null;

            FileOutputStream fcombine = new FileOutputStream(PackedFile);
            int iRet= 0;
            byte Buffer[] = new byte[1024];
            //travel directory
            for(int i = 0; i < Arr.length ; i++)
            {
                //create header
                Header = Arr[i].getName() + " " + Arr[i].length();//header banavle
                
                //add extra white spaces at end of header
                for(int j = Header.length(); j < 100; j++)
                {
                    Header = Header + " ";
                }
                byte hArr[] = Header.getBytes();

                //write header into packed file
                fcombine.write(hArr,0,100);

                FileInputStream fiobj = new FileInputStream(Arr[i]);

                while((iRet = fiobj.read(Buffer)) != -1 )
                {
                    fcombine.write(Buffer,0,iRet);
                }
                fiobj.close();
                
            }
        }
        else 
        {
            System.out.println("There is no such directory");
        }
    }
} 