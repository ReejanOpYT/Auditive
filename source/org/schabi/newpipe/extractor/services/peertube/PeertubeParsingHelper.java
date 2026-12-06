package org.schabi.newpipe.extractor.services.peertube;

import defpackage.f20;
import defpackage.gc2;
import defpackage.gn4;
import defpackage.i20;
import defpackage.oj5;
import defpackage.ph7;
import defpackage.td3;
import defpackage.wc3;
import j$.util.stream.DesugarCollectors;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.InfoItemsCollector;
import org.schabi.newpipe.extractor.Page;
import org.schabi.newpipe.extractor.exceptions.ContentNotAvailableException;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.services.peertube.extractors.PeertubeChannelInfoItemExtractor;
import org.schabi.newpipe.extractor.services.peertube.extractors.PeertubePlaylistInfoItemExtractor;
import org.schabi.newpipe.extractor.services.peertube.extractors.PeertubeSepiaStreamInfoItemExtractor;
import org.schabi.newpipe.extractor.services.peertube.extractors.PeertubeStreamInfoItemExtractor;
import org.schabi.newpipe.extractor.utils.JsonUtils;
import org.schabi.newpipe.extractor.utils.Parser;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class PeertubeParsingHelper {
    public static final String COUNT_KEY = "count";
    public static final int ITEMS_PER_PAGE = 12;
    public static final String START_KEY = "start";
    public static final String START_PATTERN = "start=(\\d*)";

    private PeertubeParsingHelper() {
    }

    public static void collectItemsFrom(InfoItemsCollector infoItemsCollector, td3 td3Var, String str, boolean z) throws ParsingException {
        Object peertubeChannelInfoItemExtractor;
        try {
            for (Object obj : (wc3) JsonUtils.getValue(td3Var, "data")) {
                if (obj instanceof td3) {
                    td3 td3VarE = (td3) obj;
                    if (td3VarE.containsKey("video")) {
                        td3VarE = td3VarE.e("video");
                    }
                    boolean zContainsKey = td3VarE.containsKey("videosLength");
                    boolean zContainsKey2 = td3VarE.containsKey("followersCount");
                    if (z) {
                        peertubeChannelInfoItemExtractor = new PeertubeSepiaStreamInfoItemExtractor(td3VarE, str);
                    } else if (zContainsKey) {
                        peertubeChannelInfoItemExtractor = new PeertubePlaylistInfoItemExtractor(td3VarE, str);
                    } else {
                        peertubeChannelInfoItemExtractor = zContainsKey2 ? new PeertubeChannelInfoItemExtractor(td3VarE, str) : new PeertubeStreamInfoItemExtractor(td3VarE, str);
                    }
                    infoItemsCollector.commit(peertubeChannelInfoItemExtractor);
                }
            }
        } catch (Exception e) {
            gc2.l("Unable to extract list info", e);
        }
    }

    public static List<Image> getAvatarsFromOwnerAccountOrVideoChannelObject(String str, td3 td3Var) {
        return getImagesFromAvatarsOrBanners(str, td3Var, "avatars", "avatar");
    }

    public static List<Image> getBannersFromAccountOrVideoChannelObject(String str, td3 td3Var) {
        return getImagesFromAvatarsOrBanners(str, td3Var, "banners", "banner");
    }

    private static List<Image> getImagesFromAvatarOrBannerArray(String str, wc3 wc3Var) {
        return (List) wc3Var.b().filter(new f20((byte) 7)).map(new i20(str, (byte) 2)).collect(DesugarCollectors.toUnmodifiableList());
    }

    private static List<Image> getImagesFromAvatarsOrBanners(String str, td3 td3Var, String str2, String str3) {
        wc3 wc3VarA = td3Var.a(str2);
        if (!Utils.isNullOrEmpty(wc3VarA)) {
            return getImagesFromAvatarOrBannerArray(str, wc3VarA);
        }
        td3 td3VarE = td3Var.e(str3);
        String strG = td3VarE.g("path", null);
        if (Utils.isNullOrEmpty(strG)) {
            return Collections.EMPTY_LIST;
        }
        Object[] objArr = {new Image(oj5.l(str, strG), -1, td3VarE.c(-1, "width"), Image.ResolutionLevel.UNKNOWN)};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        return ph7.f(obj, arrayList, obj, arrayList);
    }

    public static Page getNextPage(String str, long j) {
        try {
            String strMatchGroup1 = Parser.matchGroup1(START_PATTERN, str);
            if (Utils.isBlank(strMatchGroup1)) {
                return null;
            }
            long j2 = Long.parseLong(strMatchGroup1) + 12;
            if (j2 >= j) {
                return null;
            }
            return new Page(str.replace(gn4.p("start=", strMatchGroup1), "start=" + j2));
        } catch (NumberFormatException | Parser.RegexException unused) {
            return null;
        }
    }

    public static List<Image> getThumbnailsFromPlaylistOrVideoItem(String str, td3 td3Var) {
        ArrayList arrayList = new ArrayList(2);
        String strG = td3Var.g("thumbnailPath", null);
        if (!Utils.isNullOrEmpty(strG)) {
            arrayList.add(new Image(oj5.l(str, strG), -1, -1, Image.ResolutionLevel.LOW));
        }
        String strG2 = td3Var.g("previewPath", null);
        if (!Utils.isNullOrEmpty(strG2)) {
            arrayList.add(new Image(oj5.l(str, strG2), -1, -1, Image.ResolutionLevel.MEDIUM));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$getImagesFromAvatarOrBannerArray$0(td3 td3Var) {
        return !Utils.isNullOrEmpty(td3Var.g("path", null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Image lambda$getImagesFromAvatarOrBannerArray$1(String str, td3 td3Var) {
        return new Image(oj5.l(str, td3Var.g("path", null)), -1, td3Var.c(-1, "width"), Image.ResolutionLevel.UNKNOWN);
    }

    public static void validate(td3 td3Var) {
        String strG = td3Var.g("error", null);
        if (!Utils.isBlank(strG)) {
            throw new ContentNotAvailableException(strG);
        }
    }

    public static void collectItemsFrom(InfoItemsCollector infoItemsCollector, td3 td3Var, String str) throws ParsingException {
        collectItemsFrom(infoItemsCollector, td3Var, str, false);
    }
}
