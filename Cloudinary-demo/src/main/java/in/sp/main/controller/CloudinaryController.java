package in.sp.main.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import in.sp.main.service.CloudinaryService;

@RestController
public class CloudinaryController
{
	@Autowired
	private CloudinaryService cloudinaryserv;
	
  @PostMapping("/upload")
  public ResponseEntity<Map> uploadimage(@RequestParam("image") MultipartFile file) //we send data in form.
  {
	 Map data = this.cloudinaryserv.upload(file);
	  return new ResponseEntity<>(data,HttpStatus.OK);
  }
}
