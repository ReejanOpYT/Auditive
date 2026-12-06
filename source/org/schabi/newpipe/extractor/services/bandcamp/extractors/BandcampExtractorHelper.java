package org.schabi.newpipe.extractor.services.bandcamp.extractors;

import defpackage.c81;
import defpackage.f20;
import defpackage.g21;
import defpackage.gc2;
import defpackage.hs6;
import defpackage.i0;
import defpackage.i20;
import defpackage.ie2;
import defpackage.oj5;
import defpackage.td3;
import defpackage.wd3;
import defpackage.zd3;
import j$.util.stream.DesugarCollectors;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.DateTimeException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.mozilla.javascript.Context;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.NewPipe;
import org.schabi.newpipe.extractor.downloader.Downloader;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.exceptions.ReCaptchaException;
import org.schabi.newpipe.extractor.localization.DateWrapper;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ImageSuffix;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class BandcampExtractorHelper {
    public static final String BASE_API_URL = "https://bandcamp.com/api";
    public static final String BASE_URL = "https://bandcamp.com";
    private static final String IMAGES_DOMAIN_AND_PATH = "https://f4.bcbits.com/img/";
    private static final String IMAGE_URL_APPENDIX_AND_EXTENSION_REGEX = "_\\d+\\.\\w+";
    private static final List<ImageSuffix> IMAGE_URL_SUFFIXES_AND_RESOLUTIONS;

    static {
        Image.ResolutionLevel resolutionLevel = Image.ResolutionLevel.HIGH;
        ImageSuffix imageSuffix = new ImageSuffix("10.jpg", -1, 1200, resolutionLevel);
        Image.ResolutionLevel resolutionLevel2 = Image.ResolutionLevel.LOW;
        ImageSuffix imageSuffix2 = new ImageSuffix("101.jpg", 90, -1, resolutionLevel2);
        Image.ResolutionLevel resolutionLevel3 = Image.ResolutionLevel.MEDIUM;
        ImageSuffix[] imageSuffixArr = {imageSuffix, imageSuffix2, new ImageSuffix("170.jpg", 422, -1, resolutionLevel3), new ImageSuffix("171.jpg", 646, -1, resolutionLevel3), new ImageSuffix("20.jpg", -1, 1024, resolutionLevel), new ImageSuffix("200.jpg", 420, -1, resolutionLevel3), new ImageSuffix("201.jpg", 280, -1, resolutionLevel3), new ImageSuffix("202.jpg", 140, -1, resolutionLevel2), new ImageSuffix("204.jpg", 360, -1, resolutionLevel3), new ImageSuffix("205.jpg", 240, -1, resolutionLevel3), new ImageSuffix("206.jpg", 180, -1, resolutionLevel3), new ImageSuffix("207.jpg", 120, -1, resolutionLevel2), new ImageSuffix("43.jpg", 100, -1, resolutionLevel2), new ImageSuffix("44.jpg", Context.VERSION_ES6, -1, resolutionLevel3)};
        ArrayList arrayList = new ArrayList(14);
        for (int i = 0; i < 14; i++) {
            ImageSuffix imageSuffix3 = imageSuffixArr[i];
            Objects.requireNonNull(imageSuffix3);
            arrayList.add(imageSuffix3);
        }
        IMAGE_URL_SUFFIXES_AND_RESOLUTIONS = Collections.unmodifiableList(arrayList);
    }

    private BandcampExtractorHelper() {
    }

    public static td3 getArtistDetails(String str) throws ParsingException {
        try {
            c81 c81VarN = ie2.N();
            Downloader downloader = NewPipe.getDownloader();
            Map<String, List<String>> map = Collections.EMPTY_MAP;
            zd3 zd3Var = new zd3();
            zd3Var.h();
            zd3Var.q("band_id", str);
            zd3Var.e();
            return (td3) c81VarN.r(downloader.postWithContentTypeJson("https://bandcamp.com/api/mobile/22/band_details", map, zd3Var.c().getBytes(StandardCharsets.UTF_8)).responseBody());
        } catch (IOException | ReCaptchaException | wd3 e) {
            gc2.l("Could not download band details", e);
            return null;
        }
    }

    public static String getImageUrl(long j, boolean z) {
        return IMAGES_DOMAIN_AND_PATH + (z ? 'a' : VideoStream.RESOLUTION_UNKNOWN) + j + "_10.jpg";
    }

    private static List<Image> getImagesFromImageBaseUrl(String str) {
        return (List) IMAGE_URL_SUFFIXES_AND_RESOLUTIONS.stream().map(new i20(str, (byte) 0)).collect(DesugarCollectors.toUnmodifiableList());
    }

    public static List<Image> getImagesFromImageId(long j, boolean z) {
        if (j == 0) {
            return Collections.EMPTY_LIST;
        }
        return getImagesFromImageBaseUrl(IMAGES_DOMAIN_AND_PATH + (z ? 'a' : VideoStream.RESOLUTION_UNKNOWN) + j + "_");
    }

    public static List<Image> getImagesFromImageUrl(String str) {
        return Utils.isNullOrEmpty(str) ? Collections.EMPTY_LIST : getImagesFromImageBaseUrl(str.replaceFirst(IMAGE_URL_APPENDIX_AND_EXTENSION_REGEX, "_"));
    }

    public static List<Image> getImagesFromSearchResult(Element element) {
        return getImagesFromImageUrl((String) element.getElementsByClass("art").stream().flatMap(new i0((byte) 5)).map(new i0((byte) 6)).filter(new f20((byte) 2)).findFirst().orElse(VideoStream.RESOLUTION_UNKNOWN));
    }

    public static String getStreamUrlFromIds(long j, long j2, String str) throws ParsingException {
        try {
            return Utils.replaceHttpWithHttps(((td3) ie2.N().r(NewPipe.getDownloader().get("https://bandcamp.com/api/mobile/22/tralbum_details?band_id=" + j + "&tralbum_id=" + j2 + "&tralbum_type=" + str.charAt(0)).responseBody())).g("bandcamp_url", null));
        } catch (IOException | ReCaptchaException | wd3 e) {
            gc2.l("Ids could not be translated to URL", e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean isArtistDomain(String str) throws ParsingException {
        if (str.toLowerCase().matches("https?://.+\\.bandcamp\\.com(/.*)?")) {
            return true;
        }
        if (str.toLowerCase().matches("https?://bandcamp\\.com(/.*)?")) {
            return false;
        }
        try {
            return ((Element) ((Element) Jsoup.parse(NewPipe.getDownloader().get(Utils.replaceHttpWithHttps(str)).responseBody()).getElementsByClass("cart-wrapper").get(0)).getElementsByTag("a").get(0)).attr("href").equals("https://bandcamp.com/cart");
        } catch (IOException | ReCaptchaException unused) {
            hs6.n("Could not determine whether URL is custom domain (not available? network error?)");
            return false;
        } catch (IndexOutOfBoundsException | NullPointerException unused2) {
            return false;
        }
    }

    public static boolean isRadioUrl(String str) {
        return str.toLowerCase().matches("https?://bandcamp\\.com/\\?show=\\d+");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Image lambda$getImagesFromImageBaseUrl$3(String str, ImageSuffix imageSuffix) {
        return new Image(oj5.l(str, imageSuffix.getSuffix()), imageSuffix.getHeight(), imageSuffix.getWidth(), imageSuffix.getResolutionLevel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Stream lambda$getImagesFromSearchResult$0(Element element) {
        return element.getElementsByTag("img").stream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getImagesFromSearchResult$1(Element element) {
        return element.attr("src");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getImagesFromSearchResult$2(String str) {
        return !Utils.isNullOrEmpty(str);
    }

    public static DateWrapper parseDate(String str) throws ParsingException {
        try {
            return new DateWrapper(ZonedDateTime.parse(str, DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm:ss zzz", Locale.ENGLISH)).toInstant());
        } catch (DateTimeException e) {
            throw new ParsingException(g21.o("Could not parse date '", str, "'"), e);
        }
    }
}
