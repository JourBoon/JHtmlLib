package fr.jhtml.html.req;

import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import fr.jhtml.html.References;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;


//WARNING: OLD CLASSES ! I let that here maybe if I need it later for something else. So don't give too much attention here.
//All you need is in req.HTMLContent <-
public class HTMLAll {

    private String git = "https://github.com/JourBoon/JHtmlLib";
    private String mUrl;

    public HTMLAll(String url) throws IOException {
        this.mUrl = url;
        OkHttpClient okHttpClient = new OkHttpClient();

        Request.Builder builder = new Request.Builder().url(this.mUrl);
        Request req = builder.get().build();

        Response res = null;
        try {
            res = okHttpClient.newCall(req).execute();
            References.logger.log(Level.INFO, "[" + References.NAME + "]: Succesfully got all HTML content of" + this.mUrl + "!");
            References.logger.log(Level.INFO, "[" + References.NAME + "]: More info on GitHub" + this.git);
        } catch (IOException e) {
           References.logger.log(Level.SEVERE, "[" + References.NAME + "]: Could not get HTML content! Crash report:" + e.getMessage());
            References.logger.log(Level.INFO, "[" + References.NAME + "]: More info on GitHub" + this.git);

        }

        System.out.println(res.body().string());
    }
}
