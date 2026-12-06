package org.schabi.newpipe.extractor.services.youtube.linkHandler;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Locale;
import org.schabi.newpipe.extractor.linkhandler.ListLinkHandlerFactory;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class YoutubeTrendingMoviesAndShowsTrailersLinkHandlerFactory extends ListLinkHandlerFactory {
    public static final YoutubeTrendingMoviesAndShowsTrailersLinkHandlerFactory INSTANCE = new YoutubeTrendingMoviesAndShowsTrailersLinkHandlerFactory();
    public static final String KIOSK_ID = "trending_movies_and_shows";
    private static final String PATH = "/charts/TrendingTrailers";

    private YoutubeTrendingMoviesAndShowsTrailersLinkHandlerFactory() {
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.LinkHandlerFactory
    public String getId(String str) {
        return KIOSK_ID;
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.ListLinkHandlerFactory
    public String getUrl(String str, List<String> list, String str2) {
        return "https://charts.youtube.com/charts/TrendingTrailers";
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.LinkHandlerFactory
    public boolean onAcceptUrl(String str) {
        try {
            URL urlStringToURL = Utils.stringToURL(str);
            return Utils.isHTTP(urlStringToURL) && "charts.youtube.com".equals(urlStringToURL.getHost().toLowerCase(Locale.ROOT)) && PATH.equals(urlStringToURL.getPath());
        } catch (MalformedURLException unused) {
            return false;
        }
    }
}
