package com.sdkintegration.util;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.Base64;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;



public class AdmsPushUtil {

  
    public String getStreamData(HttpServletRequest request) throws IOException
    {
        StringBuilder bufferData = new StringBuilder();
        BufferedReader br = null;
        try
        {
            //String admsUnicode = PropertiesUtil.getValue("adms.pushUnicode");
            String admsUnicode = "UTF-8";
            request.setCharacterEncoding(admsUnicode);
            br = new BufferedReader(new InputStreamReader(request.getInputStream(), admsUnicode));
            String inline = "";
            while ((inline = br.readLine()) != null)
            {
                bufferData.append(inline + "\r\n");
            }
        }
        finally
        {
            if (br != null)
            {
                br.close();
            }
        }
        return bufferData.toString().trim();
    }



    public static String generateBioPhoto(String pin, String photoName,String imgStr,ServletContext servletContext)
    {
        
        if (imgStr == null || imgStr.equals("")) 
        {
            return "";
        }
        try
        {
          

            
            String realPath = servletContext.getRealPath(File.separator + "upload");
            //String personPhotoPath = "pers/photo/cropFace/" + pin + "/" + photoName;
            String personPhotoPath = "\\upload" + "\\" + photoName;
           
            byte[] b = Base64.getDecoder().decode(imgStr);
            for (int i = 0; i < b.length; ++i)
            {
                if (b[i] < 0)
                {
                    b[i] += 256;
                }
            }

           
            File photoDir = new File(realPath);
            if (!photoDir.exists())
            {
                photoDir.mkdirs();
            }
            String imgFilePath = realPath + "\\" + photoName;
            OutputStream out = new FileOutputStream(imgFilePath);
            out.write(b);
            out.flush();
            out.close();
            return personPhotoPath;
        }
        catch (Exception e)
        {
            return "";
        }
    }

}

