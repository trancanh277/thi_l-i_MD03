package ra.testMd03.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
@Service
public class UploadFileService implements ra.testMd03.service.UploadFileService {
@Autowired
private Cloudinary cloudinary;
    @Override
    public String uploadFile(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        if(originalFilename != null & originalFilename.contains(".")) {
            originalFilename = originalFilename.substring(0, originalFilename.lastIndexOf("."));
        }
            Map cloudinaryParams = ObjectUtils.asMap(
                    "public_id", originalFilename
            );
            Map cloudResult = null;
            try {
                cloudResult = cloudinary.uploader().upload(file.getBytes(), cloudinaryParams);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return cloudResult.get("url").toString();
        }

}
