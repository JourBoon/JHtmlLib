# JHtmlLib

JHtmlLib is a Java library to retrieve the code of an HTML page.

**_`! JHtml is in a SNAPSHOT VERSION. You can only get head content to an html page. !`_**


## Usage to get all content of the web page.

```java
import fr.jhtml.html.req.HTMLHeader;
import fr.jhtml.html.req.Type;
import java.io.IOException;

public class HTML{

    public static void main(String[] args) throws IOException{
        
    HTMLContent <yourhtml> = new HTMLContent("https://examplesite.com/", Type.ALL);

    }

}
```

## Usage to get doctype content of the web page.

```java
import fr.jhtml.html.req.HTMLHeader;
import fr.jhtml.html.req.Type;
import java.io.IOException;

public class HTML{

    public static void main(String[] args) throws IOException{
        
    HTMLContent <yourhtml> = new HTMLContent("https://examplesite.com/", Type.DOCTYPE);

    }

}
```

## Usage to get head content of the web page.

```java
import fr.jhtml.html.req.HTMLHeader;
import fr.jhtml.html.req.Type;
import java.io.IOException;

public class HTML{

    public static void main(String[] args) throws IOException{
        
    HTMLContent <yourhtml> = new HTMLContent("https://examplesite.com/", Type.HEAD);

    }

}
```

## Usage to get body content of the web page.

```java
import fr.jhtml.html.req.HTMLHeader;
import fr.jhtml.html.req.Type;
import java.io.IOException;

public class HTML{

    public static void main(String[] args) throws IOException{
        
    HTMLContent <yourhtml> = new HTMLContent("https://examplesite.com/", Type.BODY);

    }

}
```
*Don't forget* -> **throws IOException**

## To Contributing
Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

Please make sure to update tests as appropriate.



