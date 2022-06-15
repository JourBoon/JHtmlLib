package fr.jhtml.html.req;

import java.io.IOException;


//WARNING: TEST CLASS ! I let that here maybe if I need it later for something else. So don't give too much attention here.
//All you need is in req.HTMLContent <-
public class HTML {

    public static void main(String[] args) throws IOException {

        HTMLContent cont = new HTMLContent("https://github.com/JourBoon/JHtmlLib", Type.ALL);

    }
}
