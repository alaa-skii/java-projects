package xslt;
import javax.xml.transform.*;
import javax.xml.transform.stream.*;
public class XsltXml {

	public static void main(String[] args) {

		TransformerFactory factory=TransformerFactory.newInstance();
		Source xsl=new StreamSource("C:/Users/Alaad/Desktop/a.xsl");
		Source xml=new StreamSource("C:/Users/Alaad/Desktop/a.xml");
		Result out=new StreamResult("C:/Users/Alaad/Desktop/a.html");
		
		try {
			Transformer transformer=factory.newTransformer(xsl);//build transformer transform xml to html with xsl roles
			transformer.transform(xml, out);
			System.out.println("html build succees");
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}

}
