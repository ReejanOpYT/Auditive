package org.schabi.newpipe.extractor.services.soundcloud;

import defpackage.c34;
import defpackage.ed0;
import defpackage.g21;
import defpackage.gc2;
import defpackage.gn4;
import defpackage.hs6;
import defpackage.i20;
import defpackage.ie2;
import defpackage.td3;
import defpackage.wd3;
import j$.util.stream.DesugarCollectors;
import java.io.IOException;
import java.net.MalformedURLException;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.mozilla.javascript.Context;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.MultiInfoItemsCollector;
import org.schabi.newpipe.extractor.NewPipe;
import org.schabi.newpipe.extractor.ServiceList;
import org.schabi.newpipe.extractor.channel.ChannelInfoItemsCollector;
import org.schabi.newpipe.extractor.downloader.Downloader;
import org.schabi.newpipe.extractor.downloader.Response;
import org.schabi.newpipe.extractor.exceptions.ExtractionException;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.localization.DateWrapper;
import org.schabi.newpipe.extractor.services.soundcloud.extractors.SoundcloudChannelInfoItemExtractor;
import org.schabi.newpipe.extractor.services.soundcloud.extractors.SoundcloudLikesInfoItemExtractor;
import org.schabi.newpipe.extractor.services.soundcloud.extractors.SoundcloudPlaylistInfoItemExtractor;
import org.schabi.newpipe.extractor.services.soundcloud.extractors.SoundcloudStreamInfoItemExtractor;
import org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor;
import org.schabi.newpipe.extractor.stream.StreamInfoItemsCollector;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ImageSuffix;
import org.schabi.newpipe.extractor.utils.JsonUtils;
import org.schabi.newpipe.extractor.utils.Parser;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class SoundcloudParsingHelper {
    private static final List<ImageSuffix> ALBUMS_AND_ARTWORKS_IMAGE_SUFFIXES;
    private static final Pattern ON_URL_PATTERN;
    public static final String SOUNDCLOUD_API_V2_URL = "https://api-v2.soundcloud.com/";
    private static final List<ImageSuffix> VISUALS_IMAGE_SUFFIXES;
    private static String clientId;

    static {
        Image.ResolutionLevel resolutionLevel = Image.ResolutionLevel.LOW;
        ImageSuffix imageSuffix = new ImageSuffix("mini", 16, 16, resolutionLevel);
        ImageSuffix imageSuffix2 = new ImageSuffix("t20x20", 20, 20, resolutionLevel);
        ImageSuffix imageSuffix3 = new ImageSuffix("small", 32, 32, resolutionLevel);
        ImageSuffix imageSuffix4 = new ImageSuffix("badge", 47, 47, resolutionLevel);
        ImageSuffix imageSuffix5 = new ImageSuffix("t50x50", 50, 50, resolutionLevel);
        ImageSuffix imageSuffix6 = new ImageSuffix("t60x60", 60, 60, resolutionLevel);
        ImageSuffix imageSuffix7 = new ImageSuffix("t67x67", 67, 67, resolutionLevel);
        ImageSuffix imageSuffix8 = new ImageSuffix("t80x80", 80, 80, resolutionLevel);
        ImageSuffix imageSuffix9 = new ImageSuffix("large", 100, 100, resolutionLevel);
        ImageSuffix imageSuffix10 = new ImageSuffix("t120x120", 120, 120, resolutionLevel);
        Image.ResolutionLevel resolutionLevel2 = Image.ResolutionLevel.MEDIUM;
        ImageSuffix[] imageSuffixArr = {imageSuffix, imageSuffix2, imageSuffix3, imageSuffix4, imageSuffix5, imageSuffix6, imageSuffix7, imageSuffix8, imageSuffix9, imageSuffix10, new ImageSuffix("t200x200", Context.VERSION_ES6, Context.VERSION_ES6, resolutionLevel2), new ImageSuffix("t240x240", 240, 240, resolutionLevel2), new ImageSuffix("t250x250", Context.VERSION_ECMASCRIPT, Context.VERSION_ECMASCRIPT, resolutionLevel2), new ImageSuffix("t300x300", 300, 300, resolutionLevel2), new ImageSuffix("t500x500", 500, 500, resolutionLevel2)};
        ArrayList arrayList = new ArrayList(15);
        for (int i = 0; i < 15; i++) {
            ImageSuffix imageSuffix11 = imageSuffixArr[i];
            Objects.requireNonNull(imageSuffix11);
            arrayList.add(imageSuffix11);
        }
        ALBUMS_AND_ARTWORKS_IMAGE_SUFFIXES = Collections.unmodifiableList(arrayList);
        Image.ResolutionLevel resolutionLevel3 = Image.ResolutionLevel.MEDIUM;
        Object[] objArr = {new ImageSuffix("t1240x260", 1240, 260, resolutionLevel3), new ImageSuffix("t2480x520", 2480, 520, resolutionLevel3)};
        ArrayList arrayList2 = new ArrayList(2);
        for (int i2 = 0; i2 < 2; i2++) {
            Object obj = objArr[i2];
            Objects.requireNonNull(obj);
            arrayList2.add(obj);
        }
        VISUALS_IMAGE_SUFFIXES = Collections.unmodifiableList(arrayList2);
        ON_URL_PATTERN = Pattern.compile("^https?://on.soundcloud.com/[0-9a-zA-Z]+$");
    }

    private SoundcloudParsingHelper() {
    }

    public static synchronized String clientId() {
        if (!Utils.isNullOrEmpty(clientId)) {
            return clientId;
        }
        Downloader downloader = NewPipe.getDownloader();
        Elements elementsSelect = Jsoup.parse(downloader.get("https://soundcloud.com").responseBody()).select("script[src*=\"sndcdn.com/assets/\"][src$=\".js\"]");
        Collections.reverse(elementsSelect);
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{"bytes=0-50000"}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        Map<String, List<String>> mapU = gn4.u(Collections.unmodifiableList(arrayList));
        Iterator<T> it = elementsSelect.iterator();
        while (it.hasNext()) {
            String strAttr = ((Element) it.next()).attr("src");
            if (!Utils.isNullOrEmpty(strAttr)) {
                try {
                    String strMatchGroup1 = Parser.matchGroup1(",client_id:\"(.*?)\"", downloader.get(strAttr, mapU).responseBody());
                    clientId = strMatchGroup1;
                    return strMatchGroup1;
                } catch (Parser.RegexException unused) {
                    continue;
                }
            }
        }
        throw new ExtractionException("Couldn't extract client id");
    }

    public static List<Image> getAllImagesFromArtworkOrAvatarUrl(String str) {
        return Utils.isNullOrEmpty(str) ? Collections.EMPTY_LIST : getAllImagesFromImageUrlReturned(str.replace("-large.", "-%s."), ALBUMS_AND_ARTWORKS_IMAGE_SUFFIXES);
    }

    private static List<Image> getAllImagesFromImageUrlReturned(String str, List<ImageSuffix> list) {
        return (List) list.stream().map(new i20(str, (byte) 3)).collect(DesugarCollectors.toUnmodifiableList());
    }

    public static List<Image> getAllImagesFromTrackObject(td3 td3Var) throws ParsingException {
        String strG = td3Var.g("artwork_url", null);
        if (strG != null) {
            return getAllImagesFromArtworkOrAvatarUrl(strG);
        }
        String strG2 = td3Var.e("user").g("avatar_url", null);
        if (strG2 != null) {
            return getAllImagesFromArtworkOrAvatarUrl(strG2);
        }
        hs6.n("Could not get track or track user's thumbnails");
        return null;
    }

    public static List<Image> getAllImagesFromVisualUrl(String str) {
        return Utils.isNullOrEmpty(str) ? Collections.EMPTY_LIST : getAllImagesFromImageUrlReturned(str.replace("-original.", "-%s."), VISUALS_IMAGE_SUFFIXES);
    }

    public static String getAvatarUrl(td3 td3Var) {
        return Utils.replaceHttpWithHttps(td3Var.e("user").g("avatar_url", VideoStream.RESOLUTION_UNKNOWN));
    }

    public static String getInfoItemsFromApi(MultiInfoItemsCollector multiInfoItemsCollector, String str) throws IOException, ParsingException {
        Response response = NewPipe.getDownloader().get(str, ServiceList.SoundCloud.getLocalization());
        if (response.responseCode() >= 400) {
            gc2.k(gn4.l(response.responseCode(), "Could not get streams from API, HTTP "));
            return null;
        }
        try {
            td3 td3Var = (td3) ie2.N().r(response.responseBody());
            td3Var.a("collection").b().forEach(new c34(multiInfoItemsCollector, (byte) 1));
            try {
                String strG = td3Var.g("next_href", null);
                if (strG.contains("client_id=")) {
                    return strG;
                }
                return strG + "&client_id=" + clientId();
            } catch (Exception unused) {
                return VideoStream.RESOLUTION_UNKNOWN;
            }
        } catch (wd3 e) {
            gc2.l("Could not parse json response", e);
            return null;
        }
    }

    private static String getNextPageUrl(td3 td3Var) {
        try {
            String strG = td3Var.g("next_href", null);
            if (strG.contains("client_id=")) {
                return strG;
            }
            return strG + "&client_id=" + clientId();
        } catch (Exception unused) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
    }

    public static String getStreamsFromApi(StreamInfoItemsCollector streamInfoItemsCollector, String str, boolean z) throws IOException, ParsingException {
        Response response = NewPipe.getDownloader().get(str, ServiceList.SoundCloud.getLocalization());
        if (response.responseCode() >= 400) {
            gc2.k(gn4.l(response.responseCode(), "Could not get streams from API, HTTP "));
            return null;
        }
        try {
            td3 td3Var = (td3) ie2.N().r(response.responseBody());
            for (Object obj : td3Var.a("collection")) {
                if (obj instanceof td3) {
                    td3 td3VarE = (td3) obj;
                    if (z) {
                        td3VarE = td3VarE.e("track");
                    }
                    streamInfoItemsCollector.commit((StreamInfoItemExtractor) new SoundcloudStreamInfoItemExtractor(td3VarE));
                }
            }
            return getNextPageUrl(td3Var);
        } catch (wd3 e) {
            gc2.l("Could not parse json response", e);
            return null;
        }
    }

    public static String getStreamsFromApiMinItems(int i, StreamInfoItemsCollector streamInfoItemsCollector, String str) {
        String streamsFromApi = getStreamsFromApi(streamInfoItemsCollector, str);
        while (!streamsFromApi.isEmpty() && streamInfoItemsCollector.getItems().size() < i) {
            streamsFromApi = getStreamsFromApi(streamInfoItemsCollector, streamsFromApi);
        }
        return streamsFromApi;
    }

    public static String getUploaderName(td3 td3Var) {
        return td3Var.e("user").g("username", VideoStream.RESOLUTION_UNKNOWN);
    }

    public static String getUploaderUrl(td3 td3Var) {
        return Utils.replaceHttpWithHttps(td3Var.e("user").g("permalink_url", VideoStream.RESOLUTION_UNKNOWN));
    }

    public static String getUsersFromApi(ChannelInfoItemsCollector channelInfoItemsCollector, String str) throws ParsingException {
        try {
            td3 td3Var = (td3) ie2.N().r(NewPipe.getDownloader().get(str, ServiceList.SoundCloud.getLocalization()).responseBody());
            for (Object obj : td3Var.a("collection")) {
                if (obj instanceof td3) {
                    channelInfoItemsCollector.commit(new SoundcloudChannelInfoItemExtractor((td3) obj));
                }
            }
            return getNextPageUrl(td3Var);
        } catch (wd3 e) {
            gc2.l("Could not parse json response", e);
            return null;
        }
    }

    public static String getUsersFromApiMinItems(int i, ChannelInfoItemsCollector channelInfoItemsCollector, String str) throws ParsingException {
        String usersFromApi = getUsersFromApi(channelInfoItemsCollector, str);
        while (!usersFromApi.isEmpty() && channelInfoItemsCollector.getItems().size() < i) {
            usersFromApi = getUsersFromApi(channelInfoItemsCollector, usersFromApi);
        }
        return usersFromApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Image lambda$getAllImagesFromImageUrlReturned$1(String str, ImageSuffix imageSuffix) {
        return new Image(String.format(str, imageSuffix.getSuffix()), imageSuffix.getHeight(), imageSuffix.getWidth(), imageSuffix.getResolutionLevel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getInfoItemsFromApi$0(MultiInfoItemsCollector multiInfoItemsCollector, td3 td3Var) {
        String strG = td3Var.g("kind", VideoStream.RESOLUTION_UNKNOWN);
        strG.getClass();
        switch (strG) {
            case "like":
                td3 td3VarF = td3Var.f("playlist", null);
                multiInfoItemsCollector.commit(td3VarF == null ? new SoundcloudLikesInfoItemExtractor(td3Var) : new SoundcloudPlaylistInfoItemExtractor(td3VarF));
                break;
            case "user":
                multiInfoItemsCollector.commit(new SoundcloudChannelInfoItemExtractor(td3Var));
                break;
            case "track":
                multiInfoItemsCollector.commit(new SoundcloudStreamInfoItemExtractor(td3Var));
                break;
            case "playlist":
                multiInfoItemsCollector.commit(new SoundcloudPlaylistInfoItemExtractor(td3Var));
                break;
        }
    }

    public static DateWrapper parseDate(String str) throws ParsingException {
        try {
            return DateWrapper.fromInstant(str);
        } catch (DateTimeParseException e) {
            try {
                return new DateWrapper(OffsetDateTime.parse(str, DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss +0000")));
            } catch (DateTimeParseException e2) {
                e2.addSuppressed(e);
                throw new ParsingException(g21.o("Could not parse date: \"", str, "\""), e2);
            }
        }
    }

    public static td3 resolveFor(Downloader downloader, String str) throws ParsingException {
        try {
            return (td3) ie2.N().r(downloader.get(g21.p("https://api-v2.soundcloud.com/resolve?url=", Utils.encodeUrlUtf8(str), "&client_id=", clientId()), ServiceList.SoundCloud.getLocalization()).responseBody());
        } catch (wd3 e) {
            gc2.l("Could not parse json response", e);
            return null;
        }
    }

    public static String resolveIdWithWidgetApi(String str) throws ParsingException {
        if (ON_URL_PATTERN.matcher(str).find()) {
            try {
                str = NewPipe.getDownloader().head(str).latestUrl().split("\\?")[0];
            } catch (ExtractionException e) {
                gc2.l("Could not follow on.soundcloud.com redirect", e);
                return null;
            }
        }
        if (str.charAt(str.length() - 1) == '/') {
            str = str.substring(0, str.length() - 1);
        }
        try {
            try {
                return String.valueOf(JsonUtils.getValue((td3) ie2.N().r(NewPipe.getDownloader().get("https://api-widget.soundcloud.com/resolve?url=" + Utils.encodeUrlUtf8(Utils.stringToURL(Utils.removeMAndWWWFromUrl(str.toLowerCase())).toString()) + "&format=json&client_id=" + clientId(), ServiceList.SoundCloud.getLocalization()).responseBody()), "id"));
            } catch (ExtractionException e2) {
                gc2.l("Could not resolve id with embedded player. ClientId not extracted", e2);
                return null;
            } catch (wd3 e3) {
                gc2.l("Could not parse JSON response", e3);
                return null;
            }
        } catch (MalformedURLException unused) {
            ed0.j("The given URL is not valid");
            return null;
        }
    }

    public static String resolveUrlWithEmbedPlayer(String str) {
        return Jsoup.parse(NewPipe.getDownloader().get(gn4.p("https://w.soundcloud.com/player/?url=", Utils.encodeUrlUtf8(str)), ServiceList.SoundCloud.getLocalization()).responseBody()).select("link[rel=\"canonical\"]").first().attr("abs:href");
    }

    public static String getStreamsFromApi(StreamInfoItemsCollector streamInfoItemsCollector, String str) {
        return getStreamsFromApi(streamInfoItemsCollector, str, false);
    }
}
