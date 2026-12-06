package org.schabi.newpipe.extractor.services.youtube.linkHandler;

import defpackage.gc2;
import defpackage.gn4;
import defpackage.hs6;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.schabi.newpipe.extractor.exceptions.FoundAdException;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.linkhandler.LinkHandlerFactory;
import org.schabi.newpipe.extractor.services.youtube.YoutubeParsingHelper;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class YoutubeStreamLinkHandlerFactory extends LinkHandlerFactory {
    private static final List<String> SUBPATHS;
    private static final Pattern YOUTUBE_VIDEO_ID_REGEX_PATTERN = Pattern.compile("^([a-zA-Z0-9_-]{11})");
    private static final YoutubeStreamLinkHandlerFactory INSTANCE = new YoutubeStreamLinkHandlerFactory();

    static {
        Object[] objArr = {"embed/", "live/", "shorts/", "watch/", "v/", "w/"};
        ArrayList arrayList = new ArrayList(6);
        for (int i = 0; i < 6; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        SUBPATHS = Collections.unmodifiableList(arrayList);
    }

    private YoutubeStreamLinkHandlerFactory() {
    }

    private static String assertIsId(String str) throws ParsingException {
        String strExtractId = extractId(str);
        if (strExtractId != null) {
            return strExtractId;
        }
        hs6.n("The given string is not a YouTube video ID");
        return null;
    }

    private static String extractId(String str) {
        if (str != null) {
            Matcher matcher = YOUTUBE_VIDEO_ID_REGEX_PATTERN.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    private String getIdFromSubpathsInPath(String str) {
        for (String str2 : SUBPATHS) {
            if (str.startsWith(str2)) {
                return assertIsId(str.substring(str2.length()));
            }
        }
        return null;
    }

    public static YoutubeStreamLinkHandlerFactory getInstance() {
        return INSTANCE;
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.LinkHandlerFactory
    public String getId(String str) throws ParsingException {
        String queryValue;
        try {
            URI uri = new URI(str);
            String scheme = uri.getScheme();
            if (scheme != null && (scheme.equals("vnd.youtube") || scheme.equals("vnd.youtube.launch"))) {
                String schemeSpecificPart = uri.getSchemeSpecificPart();
                if (!schemeSpecificPart.startsWith("//")) {
                    return assertIsId(schemeSpecificPart);
                }
                String strExtractId = extractId(schemeSpecificPart.substring(2));
                if (strExtractId != null) {
                    return strExtractId;
                }
                str = "https:".concat(schemeSpecificPart);
            }
        } catch (URISyntaxException unused) {
        }
        try {
            URL urlStringToURL = Utils.stringToURL(str);
            String host = urlStringToURL.getHost();
            String path = urlStringToURL.getPath();
            if (!path.isEmpty()) {
                path = path.substring(1);
            }
            if (!Utils.isHTTP(urlStringToURL) || (!YoutubeParsingHelper.isYoutubeURL(urlStringToURL) && !YoutubeParsingHelper.isYoutubeServiceURL(urlStringToURL) && !YoutubeParsingHelper.isHooktubeURL(urlStringToURL) && !YoutubeParsingHelper.isInvidiousURL(urlStringToURL) && !YoutubeParsingHelper.isY2ubeURL(urlStringToURL))) {
                if (host.equalsIgnoreCase("googleads.g.doubleclick.net")) {
                    throw new FoundAdException(gn4.p("Error: found ad: ", str));
                }
                hs6.n("The URL is not a YouTube URL");
                return null;
            }
            if (YoutubePlaylistLinkHandlerFactory.getInstance().acceptUrl(str)) {
                throw new ParsingException(gn4.p("Error: no suitable URL: ", str));
            }
            String upperCase = host.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "INVIDIOUS.ZEE.LI":
                case "TUBUS.EDUVID.ORG":
                case "YT.CYBERHOST.UK":
                case "VID.MINT.LGBT":
                case "YTB.TROM.TF":
                case "VID.PUFFYAN.US":
                case "PIPED.KAVIN.ROCKS":
                case "INVIDIOUS.NAMAZSO.EU":
                case "DEV.INVIDIO.US":
                case "INV.RIVERSIDE.ROCKS":
                case "INVIDIOU.SITE":
                case "YEWTU.BE":
                case "INVIDIOUS.KAVIN.ROCKS":
                case "INVIDIOUS-US.KAVIN.ROCKS":
                case "HOOKTUBE.COM":
                case "INVIDIOUS.MOOMOO.ME":
                case "Y.COM.CM":
                case "INVIDIOUS.EXONIP.DE":
                case "TUBE.CONNECT.CAFE":
                case "INVIDIO.US":
                case "INVIDIOUS.FDN.FR":
                case "INVIDIOUS.SNOPYTA.ORG":
                case "REDIRECT.INVIDIOUS.IO":
                case "YTPRIVATE.COM":
                case "INVIDIOUS.048596.XYZ":
                case "INVIDIOUS.BLAMEFRAN.NET":
                case "INVIDIOUS.SILKKY.CLOUD":
                case "WWW.INVIDIO.US":
                case "INVIDIOUS.SITE":
                    if (path.equals("watch") && (queryValue = Utils.getQueryValue(urlStringToURL, "v")) != null) {
                        return assertIsId(queryValue);
                    }
                    String idFromSubpathsInPath = getIdFromSubpathsInPath(path);
                    if (idFromSubpathsInPath != null) {
                        return idFromSubpathsInPath;
                    }
                    String queryValue2 = Utils.getQueryValue(urlStringToURL, "v");
                    return queryValue2 != null ? assertIsId(queryValue2) : assertIsId(path);
                case "Y2U.BE":
                case "YOUTU.BE":
                    String queryValue3 = Utils.getQueryValue(urlStringToURL, "v");
                    return queryValue3 != null ? assertIsId(queryValue3) : assertIsId(path);
                case "M.YOUTUBE.COM":
                case "MUSIC.YOUTUBE.COM":
                case "WWW.YOUTUBE.COM":
                case "YOUTUBE.COM":
                    if (!path.equals("attribution_link")) {
                        String idFromSubpathsInPath2 = getIdFromSubpathsInPath(path);
                        return idFromSubpathsInPath2 != null ? idFromSubpathsInPath2 : assertIsId(Utils.getQueryValue(urlStringToURL, "v"));
                    }
                    try {
                        return assertIsId(Utils.getQueryValue(Utils.stringToURL("https://www.youtube.com" + Utils.getQueryValue(urlStringToURL, "u")), "v"));
                    } catch (MalformedURLException unused2) {
                        throw new ParsingException(gn4.p("Error: no suitable URL: ", str));
                    }
                case "WWW.YOUTUBE-NOCOOKIE.COM":
                    if (path.startsWith("embed/")) {
                        return assertIsId(path.substring(6));
                    }
                    break;
            }
            throw new ParsingException(gn4.p("Error: no suitable URL: ", str));
        } catch (MalformedURLException e) {
            gc2.l("The given URL is not valid", e);
            return null;
        }
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.LinkHandlerFactory
    public String getUrl(String str) {
        return gn4.p("https://www.youtube.com/watch?v=", str);
    }

    @Override // org.schabi.newpipe.extractor.linkhandler.LinkHandlerFactory
    public boolean onAcceptUrl(String str) throws FoundAdException {
        try {
            getId(str);
            return true;
        } catch (FoundAdException e) {
            throw e;
        } catch (ParsingException unused) {
            return false;
        }
    }
}
