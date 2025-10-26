package before;

import java.util.Iterator;
import java.util.List;

public class ImageClient {
	
	public static void main(String[] args) {
		
		ImagesDAO dao = new ImagesDAO();
		List<Image> images = dao.getImagesFromDB();

		Image first = images.get(0);
		first.displayImage(null);
		// Suppose physician gets all info from first image, then no need to render the rest of the images.


		// Not the best way to loop through a collection of images.
		int size = images.size();
		for(int i = 0; i < size; i++) {
			Image image = images.get(i);
			image.displayImage(null);
		}

		// Iterator Pattern
		Iterator<Image> it = images.iterator();
		System.out.println(it.getClass().getName());

		while(it.hasNext())	{
			Image image = it.next();
			image.displayImage(null);
		}
		

	}

}
