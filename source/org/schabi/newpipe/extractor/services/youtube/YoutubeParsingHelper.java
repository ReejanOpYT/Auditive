package org.schabi.newpipe.extractor.services.youtube;

import defpackage.ad3;
import defpackage.cr4;
import defpackage.ds1;
import defpackage.e34;
import defpackage.ed0;
import defpackage.f20;
import defpackage.g21;
import defpackage.gc2;
import defpackage.gn4;
import defpackage.hb3;
import defpackage.hs6;
import defpackage.ie2;
import defpackage.lx7;
import defpackage.oj5;
import defpackage.ph7;
import defpackage.td3;
import defpackage.wc3;
import defpackage.wd3;
import defpackage.y91;
import defpackage.zd3;
import j$.util.stream.DesugarCollectors;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.Stack;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.jsoup.helper.HttpConnection;
import org.jsoup.nodes.Entities;
import org.mozilla.javascript.ES6Iterator;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.NewPipe;
import org.schabi.newpipe.extractor.downloader.Response;
import org.schabi.newpipe.extractor.exceptions.AccountTerminatedException;
import org.schabi.newpipe.extractor.exceptions.ContentNotAvailableException;
import org.schabi.newpipe.extractor.exceptions.ExtractionException;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.localization.ContentCountry;
import org.schabi.newpipe.extractor.localization.Localization;
import org.schabi.newpipe.extractor.playlist.PlaylistInfo;
import org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags;
import org.schabi.newpipe.extractor.stream.AudioTrackType;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.JsonUtils;
import org.schabi.newpipe.extractor.utils.Parser;
import org.schabi.newpipe.extractor.utils.RandomStringFromAlphabetGenerator;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class YoutubeParsingHelper {
    public static final String CONTENT_CHECK_OK = "contentCheckOk";
    private static final String CONTENT_PLAYBACK_NONCE_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_";
    public static final String CPN = "cpn";
    public static final String DISABLE_PRETTY_PRINT_PARAMETER = "prettyPrint=false";
    private static final String FEED_BASE_CHANNEL_ID = "https://www.youtube.com/feeds/videos.xml?channel_id=";
    private static final String FEED_BASE_USER = "https://www.youtube.com/feeds/videos.xml?user=";
    private static final Set<String> GOOGLE_URLS;
    private static final Set<String> INVIDIOUS_URLS;
    public static final String RACY_CHECK_OK = "racyCheckOk";
    public static final String VIDEO_ID = "videoId";
    public static final String YOUTUBEI_V1_GAPIS_URL = "https://youtubei.googleapis.com/youtubei/v1/";
    public static final String YOUTUBEI_V1_URL = "https://www.youtube.com/youtubei/v1/";
    private static final String YOUTUBE_MUSIC_URL = "https://music.youtube.com";
    private static final Set<String> YOUTUBE_URLS;
    private static String clientVersion;
    private static boolean clientVersionExtracted;
    private static boolean consentAccepted;
    private static String youtubeMusicClientVersion;
    private static Optional<Boolean> hardcodedClientVersionValid = Optional.empty();
    private static final String[] INNERTUBE_CONTEXT_CLIENT_VERSION_REGEXES = {"INNERTUBE_CONTEXT_CLIENT_VERSION\":\"([0-9\\.]+?)\"", "innertube_context_client_version\":\"([0-9\\.]+?)\"", "client.version=([0-9\\.]+)"};
    private static final String[] INITIAL_DATA_REGEXES = {"window\\[\"ytInitialData\"\\]\\s*=\\s*(\\{.*?\\});", "var\\s*ytInitialData\\s*=\\s*(\\{.*?\\});"};
    private static Random numberGenerator = new Random();
    private static final Pattern C_WEB_PATTERN = Pattern.compile("&c=WEB");
    private static final Pattern C_WEB_EMBEDDED_PLAYER_PATTERN = Pattern.compile("&c=WEB_EMBEDDED_PLAYER");
    private static final Pattern C_ANDROID_PATTERN = Pattern.compile("&c=ANDROID");
    private static final Pattern C_IOS_PATTERN = Pattern.compile("&c=IOS");
    private static final Pattern C_VISIONOS_PATTERN = Pattern.compile("&c=VISIONOS");

    static {
        Object[] objArr = {"google.", "m.google.", "www.google."};
        HashSet hashSet = new HashSet(3);
        for (int i = 0; i < 3; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            if (!hashSet.add(obj)) {
                ed0.j(oj5.j(obj, "duplicate element: "));
                return;
            }
        }
        GOOGLE_URLS = Collections.unmodifiableSet(hashSet);
        String[] strArr = {"invidio.us", "dev.invidio.us", "www.invidio.us", "redirect.invidious.io", "invidious.snopyta.org", "yewtu.be", "tube.connect.cafe", "tubus.eduvid.org", "invidious.kavin.rocks", "invidious.site", "invidious-us.kavin.rocks", "piped.kavin.rocks", "vid.mint.lgbt", "invidiou.site", "invidious.fdn.fr", "invidious.048596.xyz", "invidious.zee.li", "vid.puffyan.us", "ytprivate.com", "invidious.namazso.eu", "invidious.silkky.cloud", "ytb.trom.tf", "invidious.exonip.de", "inv.riverside.rocks", "invidious.blamefran.net", "y.com.cm", "invidious.moomoo.me", "yt.cyberhost.uk"};
        HashSet hashSet2 = new HashSet(28);
        for (int i2 = 0; i2 < 28; i2++) {
            String str = strArr[i2];
            Objects.requireNonNull(str);
            if (!hashSet2.add(str)) {
                cr4.n(str, "duplicate element: ");
                return;
            }
        }
        INVIDIOUS_URLS = Collections.unmodifiableSet(hashSet2);
        Object[] objArr2 = {"youtube.com", "www.youtube.com", "m.youtube.com", "music.youtube.com"};
        HashSet hashSet3 = new HashSet(4);
        for (int i3 = 0; i3 < 4; i3++) {
            Object obj2 = objArr2[i3];
            Objects.requireNonNull(obj2);
            if (!hashSet3.add(obj2)) {
                ed0.j(oj5.j(obj2, "duplicate element: "));
                return;
            }
        }
        YOUTUBE_URLS = Collections.unmodifiableSet(hashSet3);
        consentAccepted = false;
    }

    private YoutubeParsingHelper() {
    }

    private static int convertDurationToInt(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return Integer.parseInt(Utils.removeNonDigitCharacters(str));
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    public static void defaultAlertsCheck(td3 td3Var) {
        wc3 wc3VarA = td3Var.a("alerts");
        if (Utils.isNullOrEmpty(wc3VarA)) {
            return;
        }
        td3 td3VarE = wc3VarA.a(0).e("alertRenderer");
        String textFromObject = getTextFromObject(td3VarE.e("text"));
        if (td3VarE.g("type", VideoStream.RESOLUTION_UNKNOWN).equalsIgnoreCase("ERROR")) {
            if (textFromObject == null || !(textFromObject.contains("This account has been terminated") || textFromObject.contains("This channel was removed"))) {
                throw new ContentNotAvailableException(g21.o("Got error: \"", textFromObject, "\""));
            }
            if (!textFromObject.matches(".*violat(ed|ion|ing).*") && !textFromObject.contains("infringement")) {
                throw new AccountTerminatedException(textFromObject);
            }
            throw new AccountTerminatedException(textFromObject, AccountTerminatedException.Reason.VIOLATION);
        }
    }

    public static AudioTrackType extractAudioTrackType(String str) {
        if (str == null) {
            return null;
        }
        try {
            String str2 = (String) Xtags.XTags.parseFrom(Base64.getUrlDecoder().decode(str)).getXtagsList().stream().filter(new f20((byte) 29)).findFirst().map(new lx7((byte) 13)).orElse(null);
            if (str2 == null) {
                return null;
            }
            switch (str2) {
                case "descriptive":
                    return AudioTrackType.DESCRIPTIVE;
                case "dubbed":
                case "dubbed-auto":
                    return AudioTrackType.DUBBED;
                case "secondary":
                    return AudioTrackType.SECONDARY;
                case "original":
                    return AudioTrackType.ORIGINAL;
                default:
                    return null;
            }
        } catch (hb3 unused) {
            return null;
        }
    }

    public static String extractCachedUrlIfNeeded(String str) {
        if (str == null) {
            return null;
        }
        return str.contains("webcache.googleusercontent.com") ? str.split("cache:")[1] : str;
    }

    private static void extractClientVersionFromHtmlSearchResultsPage() throws ParsingException {
        if (clientVersionExtracted) {
            return;
        }
        String strResponseBody = NewPipe.getDownloader().get("https://www.youtube.com/results?search_query=&ucbcb=1", getCookieHeader()).responseBody();
        Stream streamB = getInitialData(strResponseBody).e("responseContext").a("serviceTrackingParams").b();
        String clientVersionFromServiceTrackingParam = getClientVersionFromServiceTrackingParam(streamB, "CSI", "cver");
        clientVersion = clientVersionFromServiceTrackingParam;
        if (clientVersionFromServiceTrackingParam == null) {
            try {
                clientVersion = Utils.getStringResultFromRegexArray(strResponseBody, INNERTUBE_CONTEXT_CLIENT_VERSION_REGEXES, 1);
            } catch (Parser.RegexException unused) {
            }
        }
        if (Utils.isNullOrEmpty(clientVersion)) {
            clientVersion = getClientVersionFromServiceTrackingParam(streamB, "ECATCHER", "client.version");
        }
        if (clientVersion != null) {
            clientVersionExtracted = true;
        } else {
            hs6.n("Could not extract YouTube WEB InnerTube client version from HTML search results page");
        }
    }

    private static void extractClientVersionFromSwJs() throws ParsingException {
        if (clientVersionExtracted) {
            return;
        }
        try {
            clientVersion = Utils.getStringResultFromRegexArray(NewPipe.getDownloader().get("https://www.youtube.com/sw.js", getOriginReferrerHeaders("https://www.youtube.com")).responseBody(), INNERTUBE_CONTEXT_CLIENT_VERSION_REGEXES, 1);
            clientVersionExtracted = true;
        } catch (Parser.RegexException e) {
            gc2.l("Could not extract YouTube WEB InnerTube client version from sw.js", e);
        }
    }

    public static String extractCookieValue(String str, Response response) {
        List<String> list = response.responseHeaders().get("set-cookie");
        String strSubstring = VideoStream.RESOLUTION_UNKNOWN;
        if (list == null) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        for (String str2 : list) {
            int iIndexOf = str2.indexOf(str);
            if (iIndexOf != -1) {
                strSubstring = str2.substring(str.length() + iIndexOf + 1, str2.indexOf(";", iIndexOf));
            }
        }
        return strSubstring;
    }

    public static PlaylistInfo.PlaylistType extractPlaylistTypeFromPlaylistId(String str) throws ParsingException {
        if (Utils.isNullOrEmpty(str)) {
            hs6.n("Could not extract playlist type from empty playlist id");
            return null;
        }
        if (isYoutubeMusicMixId(str)) {
            return PlaylistInfo.PlaylistType.MIX_MUSIC;
        }
        if (isYoutubeGenreMixId(str)) {
            return PlaylistInfo.PlaylistType.MIX_GENRE;
        }
        return isYoutubeMixId(str) ? PlaylistInfo.PlaylistType.MIX_STREAM : PlaylistInfo.PlaylistType.NORMAL;
    }

    public static PlaylistInfo.PlaylistType extractPlaylistTypeFromPlaylistUrl(String str) throws ParsingException {
        try {
            return extractPlaylistTypeFromPlaylistId(Utils.getQueryValue(Utils.stringToURL(str), "list"));
        } catch (MalformedURLException e) {
            gc2.l("Could not extract playlist type from malformed url", e);
            return null;
        }
    }

    public static String extractVideoIdFromMixId(String str) throws ParsingException {
        if (Utils.isNullOrEmpty(str)) {
            hs6.n("Video id could not be determined from empty playlist id");
            return null;
        }
        if (isYoutubeMyMixId(str)) {
            return str.substring(4);
        }
        if (isYoutubeMusicMixId(str)) {
            return str.substring(6);
        }
        if (isYoutubeGenreMixId(str)) {
            throw new ParsingException(gn4.p("Video id could not be determined from genre mix id: ", str));
        }
        if (!isYoutubeMixId(str)) {
            throw new ParsingException(gn4.p("Video id could not be determined from playlist id: ", str));
        }
        if (str.length() == 13) {
            return str.substring(2);
        }
        throw new ParsingException("Video id could not be determined from mix id: ".concat(str));
    }

    public static String fixThumbnailUrl(String str) {
        if (str.startsWith("//")) {
            str = str.substring(2);
        }
        if (str.startsWith(Utils.HTTP)) {
            return Utils.replaceHttpWithHttps(str);
        }
        return !str.startsWith(Utils.HTTPS) ? Utils.HTTPS.concat(str) : str;
    }

    public static String generateConsentCookie() {
        return "SOCS=".concat(isConsentAccepted() ? "CAISAiAD" : "CAE=");
    }

    public static String generateContentPlaybackNonce() {
        return RandomStringFromAlphabetGenerator.generate(CONTENT_PLAYBACK_NONCE_ALPHABET, 16, numberGenerator);
    }

    public static String generateTParameter() {
        return RandomStringFromAlphabetGenerator.generate(CONTENT_PLAYBACK_NONCE_ALPHABET, 12, numberGenerator);
    }

    public static String getAndroidUserAgent(Localization localization) {
        if (localization == null) {
            localization = Localization.DEFAULT;
        }
        return g21.o("com.google.android.youtube/21.03.36 (Linux; U; Android 15; ", localization.getCountryCode(), ") gzip");
    }

    public static Map<String, List<String>> getClientHeaders(String str, String str2) {
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{str}[0];
        List listF = ph7.f(obj, arrayList, obj, arrayList);
        ArrayList arrayList2 = new ArrayList(1);
        Object obj2 = new Object[]{str2}[0];
        Map.Entry[] entryArr = {new AbstractMap.SimpleEntry("X-YouTube-Client-Name", listF), new AbstractMap.SimpleEntry("X-YouTube-Client-Version", ph7.f(obj2, arrayList2, obj2, arrayList2))};
        HashMap map = new HashMap(2);
        for (int i = 0; i < 2; i++) {
            Map.Entry entry = entryArr[i];
            Object key = entry.getKey();
            Objects.requireNonNull(key);
            Object value = entry.getValue();
            Objects.requireNonNull(value);
            if (map.put(key, value) != null) {
                ed0.j(oj5.j(key, "duplicate key: "));
                return null;
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public static Map<String, List<String>> getClientInfoHeaders() {
        HashMap map = new HashMap(getOriginReferrerHeaders("https://www.youtube.com"));
        map.putAll(getClientHeaders("1", getClientVersion()));
        return map;
    }

    public static String getClientVersion() throws ExtractionException {
        if (!Utils.isNullOrEmpty(clientVersion)) {
            return clientVersion;
        }
        try {
            extractClientVersionFromSwJs();
        } catch (Exception unused) {
            extractClientVersionFromHtmlSearchResultsPage();
        }
        if (clientVersionExtracted) {
            return clientVersion;
        }
        if (!isHardcodedClientVersionValid()) {
            throw new ExtractionException("Could not get YouTube WEB client version");
        }
        clientVersion = "2.20260120.01.00";
        return "2.20260120.01.00";
    }

    private static String getClientVersionFromServiceTrackingParam(Stream<td3> stream, String str, String str2) {
        return (String) stream.filter(new e34(str, (byte) 9)).flatMap(new lx7((byte) 15)).filter(new e34(str2, (byte) 10)).map(new lx7((byte) 16)).filter(new f20((byte) 28)).findFirst().orElse(null);
    }

    public static Map<String, List<String>> getCookieHeader() {
        Object[] objArr = {generateConsentCookie()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Map.Entry[] entryArr = {new AbstractMap.SimpleEntry("Cookie", ph7.f(obj, arrayList, obj, arrayList))};
        HashMap map = new HashMap(1);
        Map.Entry entry = entryArr[0];
        Object key = entry.getKey();
        Objects.requireNonNull(key);
        Object value = entry.getValue();
        Objects.requireNonNull(value);
        if (map.put(key, value) == null) {
            return Collections.unmodifiableMap(map);
        }
        ed0.j(oj5.j(key, "duplicate key: "));
        return null;
    }

    public static String getFeedUrlFrom(String str) {
        if (str.startsWith("user/")) {
            return gn4.p(FEED_BASE_USER, str.replace("user/", VideoStream.RESOLUTION_UNKNOWN));
        }
        return str.startsWith("channel/") ? gn4.p(FEED_BASE_CHANNEL_ID, str.replace("channel/", VideoStream.RESOLUTION_UNKNOWN)) : FEED_BASE_CHANNEL_ID.concat(str);
    }

    public static td3 getFirstCollaborator(td3 td3Var) {
        try {
            return JsonUtils.getArray(td3Var, "showDialogCommand.panelLoadingStrategy.inlineContent.dialogViewModel.customContent.listViewModel.listItems").a(0).e("listItemViewModel");
        } catch (ParsingException unused) {
            return null;
        }
    }

    public static List<Image> getImagesFromThumbnailsArray(wc3 wc3Var) {
        return (List) wc3Var.b().filter(new f20((byte) 27)).map(new lx7((byte) 14)).collect(DesugarCollectors.toUnmodifiableList());
    }

    private static td3 getInitialData(String str) throws ParsingException {
        try {
            return (td3) ie2.N().r(Utils.getStringResultFromRegexArray(str, INITIAL_DATA_REGEXES, 1));
        } catch (Parser.RegexException | wd3 e) {
            gc2.l("Could not get ytInitialData", e);
            return null;
        }
    }

    public static String getIosUserAgent(Localization localization) {
        if (localization == null) {
            localization = Localization.DEFAULT;
        }
        return g21.o("com.google.ios.youtube/21.03.2(iPhone16,2; U; CPU iOS 18_7_2 like Mac OS X; ", localization.getCountryCode(), ")");
    }

    public static td3 getJsonPostResponse(String str, List<String> list, byte[] bArr, Localization localization) {
        return JsonUtils.toJsonObject(getValidJsonResponseBody(NewPipe.getDownloader().postWithContentTypeJson(g21.o(YOUTUBEI_V1_URL, str, list.isEmpty() ? "?prettyPrint=false" : g21.o("?", String.join("&", list), "&prettyPrint=false")), getYouTubeHeaders(), bArr, localization)));
    }

    public static Map<String, List<String>> getOriginReferrerHeaders(String str) {
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{str}[0];
        List listF = ph7.f(obj, arrayList, obj, arrayList);
        Map.Entry[] entryArr = {new AbstractMap.SimpleEntry("Origin", listF), new AbstractMap.SimpleEntry("Referer", listF)};
        HashMap map = new HashMap(2);
        for (int i = 0; i < 2; i++) {
            Map.Entry entry = entryArr[i];
            Object key = entry.getKey();
            Objects.requireNonNull(key);
            Object value = entry.getValue();
            Objects.requireNonNull(value);
            if (map.put(key, value) != null) {
                ed0.j(oj5.j(key, "duplicate key: "));
                return null;
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public static String getTextAtKey(td3 td3Var, String str) {
        return td3Var.get(str) instanceof String ? td3Var.g(str, null) : getTextFromObject(td3Var.e(str));
    }

    public static String getTextFromObject(td3 td3Var, boolean z) {
        if (!Utils.isNullOrEmpty(td3Var)) {
            if (td3Var.containsKey("simpleText")) {
                return td3Var.g("simpleText", null);
            }
            wc3<td3> wc3VarA = td3Var.a("runs");
            if (!wc3VarA.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (td3 td3Var2 : wc3VarA) {
                    String strG = td3Var2.g("text", null);
                    if (z) {
                        if (td3Var2.containsKey("navigationEndpoint")) {
                            String urlFromNavigationEndpoint = getUrlFromNavigationEndpoint(td3Var2.e("navigationEndpoint"));
                            if (!Utils.isNullOrEmpty(urlFromNavigationEndpoint)) {
                                strG = gn4.q("<a href=\"", Entities.escape(urlFromNavigationEndpoint), "\">", Entities.escape(strG), "</a>");
                            }
                        }
                        boolean z2 = false;
                        boolean z3 = td3Var2.containsKey("bold") && td3Var2.b("bold");
                        boolean z4 = td3Var2.containsKey("italics") && td3Var2.b("italics");
                        if (td3Var2.containsKey("strikethrough") && td3Var2.b("strikethrough")) {
                            z2 = true;
                        }
                        if (z3) {
                            sb.append("<b>");
                        }
                        if (z4) {
                            sb.append("<i>");
                        }
                        if (z2) {
                            sb.append("<s>");
                        }
                        sb.append(strG);
                        if (z2) {
                            sb.append("</s>");
                        }
                        if (z4) {
                            sb.append("</i>");
                        }
                        if (z3) {
                            sb.append("</b>");
                        }
                    } else {
                        sb.append(strG);
                    }
                }
                String string = sb.toString();
                return z ? string.replaceAll("\\n", "<br>").replaceAll(" {2}", " &nbsp;") : string;
            }
        }
        return null;
    }

    public static String getTextFromObjectOrThrow(td3 td3Var, String str) throws ParsingException {
        String textFromObject = getTextFromObject(td3Var);
        if (textFromObject != null) {
            return textFromObject;
        }
        throw new ParsingException(gn4.p("Could not extract text: ", str));
    }

    public static List<Image> getThumbnailsFromInfoItem(td3 td3Var) throws ParsingException {
        try {
            return getImagesFromThumbnailsArray(td3Var.e("thumbnail").a("thumbnails"));
        } catch (Exception e) {
            gc2.l("Could not get thumbnails from InfoItem", e);
            return null;
        }
    }

    public static String getUrlFromNavigationEndpoint(td3 td3Var) {
        if (td3Var.containsKey("urlEndpoint")) {
            String strG = td3Var.e("urlEndpoint").g("url", null);
            if (strG.startsWith("https://www.youtube.com/redirect?")) {
                strG = strG.substring(23);
            }
            if (strG.startsWith("/redirect?")) {
                for (String str : strG.substring(10).split("&")) {
                    if (str.split("=")[0].equals("q")) {
                        return Utils.decodeUrlUtf8(str.split("=")[1]);
                    }
                }
            } else {
                if (strG.startsWith("http")) {
                    return strG;
                }
                if (strG.startsWith("/channel") || strG.startsWith("/user") || strG.startsWith("/watch")) {
                    return "https://www.youtube.com".concat(strG);
                }
            }
        }
        if (td3Var.containsKey("browseEndpoint")) {
            td3 td3VarE = td3Var.e("browseEndpoint");
            String strG2 = td3VarE.g("canonicalBaseUrl", null);
            String strG3 = td3VarE.g("browseId", null);
            if (strG3 != null) {
                if (strG3.startsWith("UC")) {
                    return "https://www.youtube.com/channel/".concat(strG3);
                }
                if (strG3.startsWith("VL")) {
                    return "https://www.youtube.com/playlist?list=".concat(strG3.substring(2));
                }
            }
            if (!Utils.isNullOrEmpty(strG2)) {
                return gn4.p("https://www.youtube.com", strG2);
            }
        }
        if (td3Var.containsKey("watchEndpoint")) {
            StringBuilder sb = new StringBuilder("https://www.youtube.com/watch?v=");
            sb.append(td3Var.e("watchEndpoint").g(VIDEO_ID, null));
            if (td3Var.e("watchEndpoint").containsKey("playlistId")) {
                sb.append("&list=");
                sb.append(td3Var.e("watchEndpoint").g("playlistId", null));
            }
            if (td3Var.e("watchEndpoint").containsKey("startTimeSeconds")) {
                sb.append("&t=");
                sb.append(td3Var.e("watchEndpoint").c(0, "startTimeSeconds"));
            }
            return sb.toString();
        }
        if (td3Var.containsKey("watchPlaylistEndpoint")) {
            return gn4.p("https://www.youtube.com/playlist?list=", td3Var.e("watchPlaylistEndpoint").g("playlistId", null));
        }
        if (td3Var.containsKey("showDialogCommand")) {
            try {
                return getUrlFromNavigationEndpoint(JsonUtils.getObject(JsonUtils.getArray(td3Var, "showDialogCommand.panelLoadingStrategy.inlineContent.dialogViewModel.customContent.listViewModel.listItems").a(0), "listItemViewModel.rendererContext.commandContext.onTap.innertubeCommand"));
            } catch (ParsingException unused) {
            }
        }
        if (td3Var.containsKey("commandMetadata")) {
            td3 td3VarE2 = td3Var.e("commandMetadata").e("webCommandMetadata");
            if (td3VarE2.containsKey("url")) {
                return gn4.p("https://www.youtube.com", td3VarE2.g("url", null));
            }
        }
        return null;
    }

    public static String getUrlFromObject(td3 td3Var) {
        if (Utils.isNullOrEmpty(td3Var)) {
            return null;
        }
        wc3 wc3VarA = td3Var.a("runs");
        if (wc3VarA.isEmpty()) {
            return null;
        }
        Iterator<E> it = wc3VarA.iterator();
        while (it.hasNext()) {
            String urlFromNavigationEndpoint = getUrlFromNavigationEndpoint(((td3) it.next()).e("navigationEndpoint"));
            if (!Utils.isNullOrEmpty(urlFromNavigationEndpoint)) {
                return urlFromNavigationEndpoint;
            }
        }
        return null;
    }

    public static String getValidJsonResponseBody(Response response) throws ParsingException {
        if (response.responseCode() == 404) {
            throw new ContentNotAvailableException("Not found (\"" + response.responseCode() + org.schabi.newpipe.extractor.stream.Stream.ID_UNKNOWN + response.responseMessage() + "\")");
        }
        String strResponseBody = response.responseBody();
        if (strResponseBody.length() < 50) {
            hs6.n("JSON response is too short");
            return null;
        }
        URL url = new URL(response.latestUrl());
        if (url.getHost().equalsIgnoreCase("www.youtube.com")) {
            String path = url.getPath();
            if (path.equalsIgnoreCase("/oops") || path.equalsIgnoreCase("/error")) {
                throw new ContentNotAvailableException("Content unavailable");
            }
        }
        String header = response.getHeader(HttpConnection.CONTENT_TYPE);
        if (header == null || !header.toLowerCase().contains("text/html")) {
            return strResponseBody;
        }
        throw new ParsingException(g21.o("Got HTML document, expected JSON response (latest url was: \"", response.latestUrl(), "\")"));
    }

    public static String getVisionOsUserAgent(Localization localization) {
        if (localization == null) {
            localization = Localization.DEFAULT;
        }
        return g21.o("com.google.visionos.youtube/1.02(RealityDevice14,1; U; CPU visionOS 25_6_0 like Mac OS X; ", localization.getCountryCode(), ")");
    }

    public static String getVisitorDataFromInnertube(InnertubeClientRequestInfo innertubeClientRequestInfo, Localization localization, ContentCountry contentCountry, Map<String, List<String>> map, String str, String str2, boolean z) throws ParsingException {
        String strG = JsonUtils.toJsonObject(getValidJsonResponseBody(NewPipe.getDownloader().postWithContentTypeJson(g21.A(str, z ? "guide" : "visitor_id", "?prettyPrint=false"), map, y91.R(prepareJsonBuilder(localization, contentCountry, innertubeClientRequestInfo, str2).b).getBytes(StandardCharsets.UTF_8)))).e("responseContext").g("visitorData", null);
        if (!Utils.isNullOrEmpty(strG)) {
            return strG;
        }
        hs6.n("Could not get visitorData");
        return null;
    }

    public static Map<String, List<String>> getYouTubeHeaders() {
        Map<String, List<String>> clientInfoHeaders = getClientInfoHeaders();
        Object[] objArr = {generateConsentCookie()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        clientInfoHeaders.put("Cookie", ph7.f(obj, arrayList, obj, arrayList));
        return clientInfoHeaders;
    }

    public static String getYoutubeMusicClientVersion() {
        if (!Utils.isNullOrEmpty(youtubeMusicClientVersion)) {
            return youtubeMusicClientVersion;
        }
        if (isHardcodedYoutubeMusicClientVersionValid()) {
            youtubeMusicClientVersion = "1.20260121.03.00";
            return "1.20260121.03.00";
        }
        try {
            String stringResultFromRegexArray = Utils.getStringResultFromRegexArray(NewPipe.getDownloader().get("https://music.youtube.com/sw.js", getOriginReferrerHeaders("https://music.youtube.com")).responseBody(), INNERTUBE_CONTEXT_CLIENT_VERSION_REGEXES, 1);
            youtubeMusicClientVersion = stringResultFromRegexArray;
            return stringResultFromRegexArray;
        } catch (Exception unused) {
            String stringResultFromRegexArray2 = Utils.getStringResultFromRegexArray(NewPipe.getDownloader().get("https://music.youtube.com/?ucbcb=1", getCookieHeader()).responseBody(), INNERTUBE_CONTEXT_CLIENT_VERSION_REGEXES, 1);
            youtubeMusicClientVersion = stringResultFromRegexArray2;
            return stringResultFromRegexArray2;
        }
    }

    public static Map<String, List<String>> getYoutubeMusicHeaders() {
        HashMap map = new HashMap(getOriginReferrerHeaders("https://music.youtube.com"));
        map.putAll(getClientHeaders("67", youtubeMusicClientVersion));
        return map;
    }

    public static boolean hasArtistOrVerifiedIconBadgeAttachment(wc3 wc3Var) {
        return wc3Var.b().anyMatch(new f20((byte) 26));
    }

    public static boolean isAndroidStreamingUrl(String str) {
        return Parser.isMatch(C_ANDROID_PATTERN, str);
    }

    public static boolean isConsentAccepted() {
        return consentAccepted;
    }

    public static boolean isGoogleURL(String str) {
        try {
            return GOOGLE_URLS.stream().anyMatch(new ds1(new URL(extractCachedUrlIfNeeded(str)), (byte) 15));
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public static boolean isHardcodedClientVersionValid() {
        if (hardcodedClientVersionValid.isPresent()) {
            return hardcodedClientVersionValid.get().booleanValue();
        }
        zd3 zd3Var = new zd3();
        zd3Var.h();
        zd3Var.i("context");
        zd3Var.i("client");
        zd3Var.q("hl", "en-GB");
        zd3Var.q("gl", "GB");
        zd3Var.q("clientName", "WEB");
        zd3Var.q("clientVersion", "2.20260120.01.00");
        zd3Var.q("platform", "DESKTOP");
        zd3Var.l("utcOffsetMinutes");
        boolean z = false;
        zd3Var.n(Integer.toString(0));
        zd3Var.e();
        zd3Var.i("request");
        zd3Var.b("internalExperimentFlags");
        zd3Var.e();
        zd3Var.r("useSsl", true);
        zd3Var.e();
        zd3Var.i("user");
        zd3Var.r("lockedSafetyMode", false);
        zd3Var.e();
        zd3Var.e();
        zd3Var.r("fetchLiveState", true);
        zd3Var.e();
        Response responsePostWithContentTypeJson = NewPipe.getDownloader().postWithContentTypeJson("https://www.youtube.com/youtubei/v1/guide?prettyPrint=false", getClientHeaders("1", "2.20260120.01.00"), zd3Var.c().getBytes(StandardCharsets.UTF_8));
        String strResponseBody = responsePostWithContentTypeJson.responseBody();
        int iResponseCode = responsePostWithContentTypeJson.responseCode();
        if (strResponseBody.length() > 5000 && iResponseCode == 200) {
            z = true;
        }
        Optional<Boolean> optionalOf = Optional.of(Boolean.valueOf(z));
        hardcodedClientVersionValid = optionalOf;
        return optionalOf.get().booleanValue();
    }

    public static boolean isHardcodedYoutubeMusicClientVersionValid() {
        zd3 zd3Var = new zd3();
        zd3Var.h();
        zd3Var.i("context");
        zd3Var.i("client");
        zd3Var.q("clientName", "WEB_REMIX");
        zd3Var.q("clientVersion", "1.20260121.03.00");
        zd3Var.q("hl", "en-GB");
        zd3Var.q("gl", "GB");
        zd3Var.q("platform", "DESKTOP");
        zd3Var.l("utcOffsetMinutes");
        zd3Var.n(Integer.toString(0));
        zd3Var.e();
        zd3Var.i("request");
        zd3Var.b("internalExperimentFlags");
        zd3Var.e();
        zd3Var.r("useSsl", true);
        zd3Var.e();
        zd3Var.i("user");
        zd3Var.r("lockedSafetyMode", false);
        zd3Var.e();
        zd3Var.e();
        zd3Var.q("input", VideoStream.RESOLUTION_UNKNOWN);
        zd3Var.e();
        byte[] bytes = zd3Var.c().getBytes(StandardCharsets.UTF_8);
        HashMap map = new HashMap(getOriginReferrerHeaders("https://music.youtube.com"));
        map.putAll(getClientHeaders("67", "2.20260120.01.00"));
        Response responsePostWithContentTypeJson = NewPipe.getDownloader().postWithContentTypeJson("https://music.youtube.com/youtubei/v1/music/get_search_suggestions?prettyPrint=false", map, bytes);
        return responsePostWithContentTypeJson.responseBody().length() > 500 && responsePostWithContentTypeJson.responseCode() == 200;
    }

    public static boolean isHooktubeURL(URL url) {
        return url.getHost().equalsIgnoreCase("hooktube.com");
    }

    public static boolean isInvidiousURL(URL url) {
        return INVIDIOUS_URLS.contains(url.getHost().toLowerCase(Locale.ROOT));
    }

    public static boolean isIosStreamingUrl(String str) {
        return Parser.isMatch(C_IOS_PATTERN, str);
    }

    public static boolean isVerified(wc3 wc3Var) {
        if (Utils.isNullOrEmpty(wc3Var)) {
            return false;
        }
        Iterator<E> it = wc3Var.iterator();
        while (it.hasNext()) {
            String strG = ((td3) it.next()).e("metadataBadgeRenderer").g("style", null);
            if (strG != null && (strG.equals("BADGE_STYLE_TYPE_VERIFIED") || strG.equals("BADGE_STYLE_TYPE_VERIFIED_ARTIST"))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isVisionOsStreamingUrl(String str) {
        return Parser.isMatch(C_VISIONOS_PATTERN, str);
    }

    public static boolean isWebEmbeddedPlayerStreamingUrl(String str) {
        return Parser.isMatch(C_WEB_EMBEDDED_PLAYER_PATTERN, str);
    }

    public static boolean isWebStreamingUrl(String str) {
        return Parser.isMatch(C_WEB_PATTERN, str);
    }

    public static boolean isY2ubeURL(URL url) {
        return url.getHost().equalsIgnoreCase("y2u.be");
    }

    public static boolean isYoutubeGenreMixId(String str) {
        return str.startsWith("RDGMEM");
    }

    public static boolean isYoutubeMixId(String str) {
        return str.startsWith("RD");
    }

    public static boolean isYoutubeMusicMixId(String str) {
        return str.startsWith("RDAMVM") || str.startsWith("RDCLAK");
    }

    public static boolean isYoutubeMyMixId(String str) {
        return str.startsWith("RDMM");
    }

    public static boolean isYoutubeServiceURL(URL url) {
        String host = url.getHost();
        return host.equalsIgnoreCase("www.youtube-nocookie.com") || host.equalsIgnoreCase("youtu.be");
    }

    public static boolean isYoutubeURL(URL url) {
        return YOUTUBE_URLS.contains(url.getHost().toLowerCase(Locale.ROOT));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$extractAudioTrackType$10(Xtags.KeyValuePair keyValuePair) {
        return "acont".equals(keyValuePair.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getClientVersionFromServiceTrackingParam$1(String str, td3 td3Var) {
        return td3Var.g("service", VideoStream.RESOLUTION_UNKNOWN).equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Stream lambda$getClientVersionFromServiceTrackingParam$2(td3 td3Var) {
        return td3Var.a("params").b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getClientVersionFromServiceTrackingParam$3(String str, td3 td3Var) {
        return td3Var.g("key", VideoStream.RESOLUTION_UNKNOWN).equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$getClientVersionFromServiceTrackingParam$4(td3 td3Var) {
        return td3Var.g(ES6Iterator.VALUE_PROPERTY, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getClientVersionFromServiceTrackingParam$5(String str) {
        return !Utils.isNullOrEmpty(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$getImagesFromThumbnailsArray$6(td3 td3Var) {
        return !Utils.isNullOrEmpty(td3Var.g("url", null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Image lambda$getImagesFromThumbnailsArray$7(td3 td3Var) {
        int iC = td3Var.c(-1, "height");
        return new Image(fixThumbnailUrl(td3Var.g("url", null)), iC, td3Var.c(-1, "width"), Image.ResolutionLevel.fromHeight(iC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$hasArtistOrVerifiedIconBadgeAttachment$8(td3 td3Var) {
        String strG = td3Var.e("clientResource").g("imageName", null);
        return "CHECK_CIRCLE_FILLED".equals(strG) || "AUDIO_BADGE".equals(strG) || "MUSIC_FILLED".equals(strG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasArtistOrVerifiedIconBadgeAttachment$9(td3 td3Var) {
        return ph7.d(td3Var, "element", "type", "imageType", "image").a("sources").b().anyMatch(new f20((byte) 25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isGoogleURL$0(URL url, String str) {
        return url.getHost().startsWith(str);
    }

    public static int parseDurationString(String str) throws ParsingException {
        if (!str.matches(".*\\d.*") && !str.equalsIgnoreCase("SHORTS")) {
            throw new ParsingException("Error duration string contains no digits: ".concat(str));
        }
        String[] strArrSplit = str.contains(":") ? str.split(":") : str.split("\\.");
        int[] iArr = {24, 60, 60, 1};
        int length = 4 - strArrSplit.length;
        if (length < 0) {
            throw new ParsingException("Error duration string with unknown format: ".concat(str));
        }
        int iConvertDurationToInt = 0;
        for (int i = 0; i < strArrSplit.length; i++) {
            iConvertDurationToInt = (iConvertDurationToInt + convertDurationToInt(strArrSplit[i])) * iArr[i + length];
        }
        return iConvertDurationToInt;
    }

    public static ad3 prepareDesktopJsonBuilder(Localization localization, ContentCountry contentCountry) {
        td3 td3Var = new td3();
        ad3 ad3Var = new ad3();
        Stack stack = new Stack();
        ad3Var.a = stack;
        ad3Var.b = td3Var;
        stack.push(td3Var);
        ad3Var.b("context");
        ad3Var.b("client");
        ad3Var.d(localization.getLocalizationCode(), "hl");
        ad3Var.d(contentCountry.getCountryCode(), "gl");
        ad3Var.d("WEB", "clientName");
        ad3Var.d(getClientVersion(), "clientVersion");
        ad3Var.d("https://www.youtube.com", "originalUrl");
        ad3Var.d("DESKTOP", "platform");
        ad3Var.c(0, "utcOffsetMinutes");
        ad3Var.a();
        ad3Var.b("request");
        wc3 wc3Var = new wc3();
        ad3Var.d(wc3Var, "internalExperimentFlags");
        stack.push(wc3Var);
        ad3Var.a();
        ad3Var.e("useSsl", true);
        ad3Var.a();
        ad3Var.b("user");
        ad3Var.e("lockedSafetyMode", false);
        ad3Var.a();
        ad3Var.a();
        return ad3Var;
    }

    public static ad3 prepareJsonBuilder(Localization localization, ContentCountry contentCountry, InnertubeClientRequestInfo innertubeClientRequestInfo, String str) {
        td3 td3Var = new td3();
        ad3 ad3Var = new ad3();
        Stack stack = new Stack();
        ad3Var.a = stack;
        ad3Var.b = td3Var;
        stack.push(td3Var);
        ad3Var.b("context");
        ad3Var.b("client");
        ad3Var.d(innertubeClientRequestInfo.clientInfo.clientName, "clientName");
        ad3Var.d(innertubeClientRequestInfo.clientInfo.clientVersion, "clientVersion");
        String str2 = innertubeClientRequestInfo.clientInfo.clientScreen;
        if (str2 != null) {
            ad3Var.d(str2, "clientScreen");
        }
        String str3 = innertubeClientRequestInfo.deviceInfo.platform;
        if (str3 != null) {
            ad3Var.d(str3, "platform");
        }
        String str4 = innertubeClientRequestInfo.clientInfo.visitorData;
        if (str4 != null) {
            ad3Var.d(str4, "visitorData");
        }
        String str5 = innertubeClientRequestInfo.deviceInfo.deviceMake;
        if (str5 != null) {
            ad3Var.d(str5, "deviceMake");
        }
        String str6 = innertubeClientRequestInfo.deviceInfo.deviceModel;
        if (str6 != null) {
            ad3Var.d(str6, "deviceModel");
        }
        String str7 = innertubeClientRequestInfo.deviceInfo.osName;
        if (str7 != null) {
            ad3Var.d(str7, "osName");
        }
        String str8 = innertubeClientRequestInfo.deviceInfo.osVersion;
        if (str8 != null) {
            ad3Var.d(str8, "osVersion");
        }
        int i = innertubeClientRequestInfo.deviceInfo.androidSdkVersion;
        if (i > 0) {
            ad3Var.c(i, "androidSdkVersion");
        }
        ad3Var.d(localization.getLocalizationCode(), "hl");
        ad3Var.d(contentCountry.getCountryCode(), "gl");
        ad3Var.c(0, "utcOffsetMinutes");
        ad3Var.a();
        if (str != null) {
            ad3Var.b("thirdParty");
            ad3Var.d(str, "embedUrl");
            ad3Var.a();
        }
        ad3Var.b("request");
        wc3 wc3Var = new wc3();
        ad3Var.d(wc3Var, "internalExperimentFlags");
        stack.push(wc3Var);
        ad3Var.a();
        ad3Var.e("useSsl", true);
        ad3Var.a();
        ad3Var.b("user");
        ad3Var.e("lockedSafetyMode", false);
        ad3Var.a();
        ad3Var.a();
        return ad3Var;
    }

    public static void resetClientVersion() {
        clientVersion = null;
        clientVersionExtracted = false;
    }

    public static void setConsentAccepted(boolean z) {
        consentAccepted = z;
    }

    public static void setNumberGenerator(Random random) {
        numberGenerator = random;
    }

    public static td3 getJsonPostResponse(String str, byte[] bArr, Localization localization) {
        return JsonUtils.toJsonObject(getValidJsonResponseBody(NewPipe.getDownloader().postWithContentTypeJson(g21.o(YOUTUBEI_V1_URL, str, "?prettyPrint=false"), getYouTubeHeaders(), bArr, localization)));
    }

    public static String getTextFromObject(td3 td3Var) {
        return getTextFromObject(td3Var, false);
    }
}
