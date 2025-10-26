package before;

import java.awt.Canvas;
import java.net.URL;
import java.net.URLConnection;

public class GraphicImage implements Image {
	private byte[] imageData;
	
	public GraphicImage(String urlString){
		try {
			URL imageURL = new URL(urlString);
			URLConnection conn = imageURL.openConnection();
			// downloads the image and read bytes into imageData field
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	@Override
	public void displayImage(Canvas c) {
		// Draw the bytes in imageData on to the given canvas
		// Rendering is quite fast since imageData is already loaded
		System.out.println("displaying image!!");
	}
}
