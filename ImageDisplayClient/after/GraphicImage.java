package after;

import java.awt.Canvas;
import java.net.URL;
import java.net.URLConnection;

public class GraphicImage implements Image {
	private byte[] imageData;
	
	public GraphicImage(String urlString){
		try {
			URL imageURL = new URL(urlString);
			URLConnection conn = imageURL.openConnection();
			//and read bytes into imageData field
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void displayImage(Canvas c){
		//draw the bytes in imageData field on to the given canvas
		System.out.println("displaying image!!");
	}
	

}
