package ra.testMd03.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {
    public static final String CLOUD_NAME = "dxszsmdx3";
    public static final String API_KEY = "663295466519862";
    public static final String API_SECRET = "EgT__K0eJagk5jf5kvX32opnSQs";

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", CLOUD_NAME,
                "api_key", API_KEY,
                "api_secret", API_SECRET));
    }
}
