package before;

import java.util.ArrayList;
import java.util.List;

public class ImagesDAO {
	
	public List<Image> getImagesFromDB(){
		// connect to DB and get all image URLs
		String[] urls = queryTheDB();
		List<Image> images = new ArrayList<Image>();
		for(String url : urls){
			images.add(new GraphicImage(url));
		}
		// The list of images occupies 10 GB of memory (100 MB per image and 100 images per patient)
		// It is very unlikely that 10 GB RAM is available on the device present in the hospital.
		// There is no guarantee that the other 99 images will be displayed after the first image.
		// But all the 100 images have been loaded into memory.
		// Graphic Image is a resource hungry class and many of its objects are getting instantiated prematurely.
		return images;
	}
	
	private String[] queryTheDB(){
		String[] s = {"http://server.com/image1.jpg",
			"http://server.com/image2.jpg",
			"http://server.com/image3.jpg"};
		return s;
		}
	

}
