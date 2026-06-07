

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class InternetIp {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://api.ipify.org"); // موقع يعطي الـ IP
            BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));
            String publicIP = br.readLine();
            System.out.println("عنوان الـ IP الخارجي الخاص بك هو: " + publicIP);
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

