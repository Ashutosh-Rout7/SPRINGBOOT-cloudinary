package in.sp.main.service;

import java.io.IOException;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;

@Service
public class CloudinaryServiceimpl implements CloudinaryService
{
	@Autowired
     private Cloudinary cloudinary;
	
	@Override
	public Map upload(MultipartFile file)
	{
		try {
		   Map data=	this.cloudinary.uploader().upload(file.getBytes(),Map.of());
		    //ObjectUtils.asMap("resource_type", "auto"));
	       // return data.get("url").toString();  // image URL

		   return data;
		   }
		catch (IOException e) {
			throw new RuntimeException("Image uploading failed !!"+e.getMessage());
		}
		
	}

}
