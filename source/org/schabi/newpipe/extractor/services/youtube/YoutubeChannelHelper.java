package org.schabi.newpipe.extractor.services.youtube;

import defpackage.ad3;
import defpackage.f20;
import defpackage.f34;
import defpackage.g21;
import defpackage.h20;
import defpackage.hs6;
import defpackage.lx7;
import defpackage.ph7;
import defpackage.td3;
import defpackage.y91;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import org.schabi.newpipe.extractor.exceptions.ContentNotAvailableException;
import org.schabi.newpipe.extractor.exceptions.ExtractionException;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.localization.ContentCountry;
import org.schabi.newpipe.extractor.localization.Localization;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class YoutubeChannelHelper {
    private static final String BROWSE_ENDPOINT = "browseEndpoint";
    private static final String BROWSE_ID = "browseId";
    private static final String C4_TABBED_HEADER_RENDERER = "c4TabbedHeaderRenderer";
    private static final String CAROUSEL_HEADER_RENDERER = "carouselHeaderRenderer";
    private static final String CONTENT = "content";
    private static final String CONTENTS = "contents";
    private static final String HEADER = "header";
    private static final String PAGE_HEADER_VIEW_MODEL = "pageHeaderViewModel";
    private static final String TAB_RENDERER = "tabRenderer";
    private static final String TITLE = "title";
    private static final String TOPIC_CHANNEL_DETAILS_RENDERER = "topicChannelDetailsRenderer";

    /* JADX INFO: renamed from: org.schabi.newpipe.extractor.services.youtube.YoutubeChannelHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$schabi$newpipe$extractor$services$youtube$YoutubeChannelHelper$ChannelHeader$HeaderType;

        static {
            int[] iArr = new int[ChannelHeader.HeaderType.values().length];
            $SwitchMap$org$schabi$newpipe$extractor$services$youtube$YoutubeChannelHelper$ChannelHeader$HeaderType = iArr;
            try {
                iArr[ChannelHeader.HeaderType.CAROUSEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$schabi$newpipe$extractor$services$youtube$YoutubeChannelHelper$ChannelHeader$HeaderType[ChannelHeader.HeaderType.PAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$schabi$newpipe$extractor$services$youtube$YoutubeChannelHelper$ChannelHeader$HeaderType[ChannelHeader.HeaderType.INTERACTIVE_TABBED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$schabi$newpipe$extractor$services$youtube$YoutubeChannelHelper$ChannelHeader$HeaderType[ChannelHeader.HeaderType.C4_TABBED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class ChannelHeader implements Serializable {
        public final HeaderType headerType;
        public final td3 json;

        /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
        public enum HeaderType {
            C4_TABBED,
            INTERACTIVE_TABBED,
            CAROUSEL,
            PAGE
        }

        public ChannelHeader(td3 td3Var, HeaderType headerType) {
            this.json = td3Var;
            this.headerType = headerType;
        }
    }

    private YoutubeChannelHelper() {
    }

    private static void checkIfChannelResponseIsValid(td3 td3Var) throws ContentNotAvailableException {
        if (Utils.isNullOrEmpty(td3Var.e("error"))) {
            return;
        }
        td3 td3VarE = td3Var.e("error");
        if (td3VarE.c(0, "code") != 404) {
            throw new ContentNotAvailableException(g21.p("Got error:\"", td3VarE.g("status", null), "\": ", td3VarE.g("message", null)));
        }
        throw new ContentNotAvailableException("This channel doesn't exist.");
    }

    public static td3 getChannelAgeGateRenderer(td3 td3Var) {
        return (td3) td3Var.e(CONTENTS).e("twoColumnBrowseResultsRenderer").a("tabs").b().flatMap(new f34((byte) 27)).filter(new f20((byte) 12)).map(new f34((byte) 28)).findFirst().orElse(null);
    }

    public static ChannelHeader getChannelHeader(td3 td3Var) {
        td3 td3VarE = td3Var.e(HEADER);
        if (td3VarE.containsKey(C4_TABBED_HEADER_RENDERER)) {
            return (ChannelHeader) Optional.of(td3VarE.e(C4_TABBED_HEADER_RENDERER)).map(new lx7((byte) 0)).orElse(null);
        }
        if (td3VarE.containsKey(CAROUSEL_HEADER_RENDERER)) {
            return (ChannelHeader) td3VarE.e(CAROUSEL_HEADER_RENDERER).a(CONTENTS).b().filter(new f20((byte) 14)).findFirst().map(new lx7((byte) 1)).map(new lx7((byte) 2)).orElse(null);
        }
        if (td3VarE.containsKey("pageHeaderRenderer")) {
            return (ChannelHeader) Optional.of(td3VarE.e("pageHeaderRenderer")).map(new lx7((byte) 3)).orElse(null);
        }
        if (td3VarE.containsKey("interactiveTabbedHeaderRenderer")) {
            return (ChannelHeader) Optional.of(td3VarE.e("interactiveTabbedHeaderRenderer")).map(new lx7((byte) 4)).orElse(null);
        }
        return null;
    }

    public static String getChannelId(ChannelHeader channelHeader, td3 td3Var, String str) throws ParsingException {
        if (channelHeader != null) {
            int i = AnonymousClass1.$SwitchMap$org$schabi$newpipe$extractor$services$youtube$YoutubeChannelHelper$ChannelHeader$HeaderType[channelHeader.headerType.ordinal()];
            if (i == 1) {
                String strG = ((td3) channelHeader.json.e(HEADER).e(CAROUSEL_HEADER_RENDERER).a(CONTENTS).b().filter(new f20((byte) 13)).findFirst().orElse(new td3())).e(TOPIC_CHANNEL_DETAILS_RENDERER).e("navigationEndpoint").e(BROWSE_ENDPOINT).g(BROWSE_ID, null);
                if (!Utils.isNullOrEmpty(strG)) {
                    return strG;
                }
            } else if (i == 4) {
                String strN = g21.n(channelHeader.json, HEADER, C4_TABBED_HEADER_RENDERER, "channelId", VideoStream.RESOLUTION_UNKNOWN);
                if (!Utils.isNullOrEmpty(strN)) {
                    return strN;
                }
                String strN2 = g21.n(channelHeader.json, "navigationEndpoint", BROWSE_ENDPOINT, BROWSE_ID, null);
                if (!Utils.isNullOrEmpty(strN2)) {
                    return strN2;
                }
            }
        }
        String strN3 = g21.n(td3Var, "metadata", "channelMetadataRenderer", "externalChannelId", null);
        if (!Utils.isNullOrEmpty(strN3)) {
            return strN3;
        }
        if (!Utils.isNullOrEmpty(str)) {
            return str;
        }
        hs6.n("Could not get channel ID");
        return null;
    }

    public static String getChannelName(ChannelHeader channelHeader, td3 td3Var, td3 td3Var2) throws ParsingException {
        if (td3Var != null) {
            String strG = td3Var.g("channelTitle", null);
            if (!Utils.isNullOrEmpty(strG)) {
                return strG;
            }
            hs6.n("Could not get channel name");
            return null;
        }
        String strN = g21.n(td3Var2, "metadata", "channelMetadataRenderer", TITLE, null);
        if (!Utils.isNullOrEmpty(strN)) {
            return strN;
        }
        Optional map = Optional.ofNullable(channelHeader).map(new f34((byte) 29));
        if (!map.isPresent()) {
            map = lambda$getChannelName$8(td3Var2);
            Objects.requireNonNull(map);
        }
        return (String) map.orElseThrow(new h20((byte) 14));
    }

    public static ChannelResponseData getChannelResponse(String str, String str2, Localization localization, ContentCountry contentCountry) {
        td3 td3Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            td3Var = null;
            if (i2 >= 3) {
                break;
            }
            ad3 ad3VarPrepareDesktopJsonBuilder = YoutubeParsingHelper.prepareDesktopJsonBuilder(localization, contentCountry);
            ad3VarPrepareDesktopJsonBuilder.d(str, BROWSE_ID);
            ad3VarPrepareDesktopJsonBuilder.d(str2, "params");
            td3 jsonPostResponse = YoutubeParsingHelper.getJsonPostResponse("browse", y91.R(ad3VarPrepareDesktopJsonBuilder.b).getBytes(StandardCharsets.UTF_8), localization);
            checkIfChannelResponseIsValid(jsonPostResponse);
            td3 td3VarE = jsonPostResponse.a("onResponseReceivedActions").a(0).e("navigateAction").e("endpoint");
            String strN = g21.n(td3VarE, "commandMetadata", "webCommandMetadata", "webPageType", null);
            String strG = td3VarE.e(BROWSE_ENDPOINT).g(BROWSE_ID, VideoStream.RESOLUTION_UNKNOWN);
            if ((!"WEB_PAGE_TYPE_BROWSE".equalsIgnoreCase(strN) && !"WEB_PAGE_TYPE_CHANNEL".equalsIgnoreCase(strN)) || strG.isEmpty()) {
                td3Var = jsonPostResponse;
                break;
            }
            if (!strG.startsWith("UC")) {
                throw new ExtractionException("Redirected id is not pointing to a channel");
            }
            i2++;
            str = strG;
        }
        if (td3Var == null) {
            throw new ExtractionException("Got no channel response after 3 redirects");
        }
        YoutubeParsingHelper.defaultAlertsCheck(td3Var);
        return new ChannelResponseData(td3Var, str, i);
    }

    public static boolean isChannelVerified(ChannelHeader channelHeader) {
        int i = AnonymousClass1.$SwitchMap$org$schabi$newpipe$extractor$services$youtube$YoutubeChannelHelper$ChannelHeader$HeaderType[channelHeader.headerType.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            td3 td3Var = channelHeader.json;
            return i != 3 ? YoutubeParsingHelper.isVerified(td3Var.a("badges")) : td3Var.containsKey("autoGenerated");
        }
        td3 td3VarE = channelHeader.json.e(CONTENT).e(PAGE_HEADER_VIEW_MODEL);
        boolean zHasArtistOrVerifiedIconBadgeAttachment = YoutubeParsingHelper.hasArtistOrVerifiedIconBadgeAttachment(td3VarE.e(TITLE).e("dynamicTextViewModel").e("text").a("attachmentRuns"));
        if (zHasArtistOrVerifiedIconBadgeAttachment || !td3VarE.e("image").containsKey("contentPreviewImageViewModel")) {
            return zHasArtistOrVerifiedIconBadgeAttachment;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Stream lambda$getChannelAgeGateRenderer$10(td3 td3Var) {
        return td3Var.e(TAB_RENDERER).e(CONTENT).e("sectionListRenderer").a(CONTENTS).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$getChannelAgeGateRenderer$11(td3 td3Var) {
        return td3Var.containsKey("channelAgeGateRenderer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ td3 lambda$getChannelAgeGateRenderer$12(td3 td3Var) {
        return td3Var.e("channelAgeGateRenderer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ChannelHeader lambda$getChannelHeader$0(td3 td3Var) {
        return new ChannelHeader(td3Var, ChannelHeader.HeaderType.C4_TABBED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$getChannelHeader$1(td3 td3Var) {
        return td3Var.containsKey(TOPIC_CHANNEL_DETAILS_RENDERER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ td3 lambda$getChannelHeader$2(td3 td3Var) {
        return td3Var.e(TOPIC_CHANNEL_DETAILS_RENDERER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ChannelHeader lambda$getChannelHeader$3(td3 td3Var) {
        return new ChannelHeader(td3Var, ChannelHeader.HeaderType.CAROUSEL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ChannelHeader lambda$getChannelHeader$4(td3 td3Var) {
        return new ChannelHeader(td3Var, ChannelHeader.HeaderType.PAGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ChannelHeader lambda$getChannelHeader$5(td3 td3Var) {
        return new ChannelHeader(td3Var, ChannelHeader.HeaderType.INTERACTIVE_TABBED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$getChannelId$6(td3 td3Var) {
        return td3Var.containsKey(TOPIC_CHANNEL_DETAILS_RENDERER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$getChannelName$7(ChannelHeader channelHeader) {
        td3 td3Var = channelHeader.json;
        int i = AnonymousClass1.$SwitchMap$org$schabi$newpipe$extractor$services$youtube$YoutubeChannelHelper$ChannelHeader$HeaderType[channelHeader.headerType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return ph7.d(td3Var, CONTENT, PAGE_HEADER_VIEW_MODEL, TITLE, "dynamicTextViewModel").e("text").g(CONTENT, td3Var.g("pageTitle", null));
            }
            if (i != 3) {
                return td3Var.g(TITLE, null);
            }
        }
        return YoutubeParsingHelper.getTextFromObject(td3Var.e(TITLE));
    }

    private static Optional lambda$getChannelName$8(td3 td3Var) {
        return Optional.ofNullable(td3Var.e("microformat").e("microformatDataRenderer").g(TITLE, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ParsingException lambda$getChannelName$9() {
        return new ParsingException("Could not get channel name");
    }

    public static String resolveChannelId(String str) throws ExtractionException {
        String[] strArrSplit = str.split("/");
        if (strArrSplit[0].startsWith("UC")) {
            return strArrSplit[0];
        }
        if (!strArrSplit[0].equals("channel")) {
            String strConcat = "https://www.youtube.com/".concat(str);
            td3 td3Var = new td3();
            String strN = VideoStream.RESOLUTION_UNKNOWN;
            for (int i = 0; strConcat != null && i < 3; i++) {
                Localization localization = Localization.DEFAULT;
                ad3 ad3VarPrepareDesktopJsonBuilder = YoutubeParsingHelper.prepareDesktopJsonBuilder(localization, ContentCountry.DEFAULT);
                ad3VarPrepareDesktopJsonBuilder.d(strConcat, "url");
                td3 jsonPostResponse = YoutubeParsingHelper.getJsonPostResponse("navigation/resolve_url", y91.R(ad3VarPrepareDesktopJsonBuilder.b).getBytes(StandardCharsets.UTF_8), localization);
                checkIfChannelResponseIsValid(jsonPostResponse);
                td3Var = jsonPostResponse.e("endpoint");
                strN = g21.n(td3Var, "commandMetadata", "webCommandMetadata", "webPageType", null);
                strConcat = "WEB_PAGE_TYPE_UNKNOWN".equals(strN) ? td3Var.e("urlEndpoint").g("url", null) : null;
            }
            String strG = td3Var.e(BROWSE_ENDPOINT).g(BROWSE_ID, VideoStream.RESOLUTION_UNKNOWN);
            if (("WEB_PAGE_TYPE_BROWSE".equalsIgnoreCase(strN) || "WEB_PAGE_TYPE_CHANNEL".equalsIgnoreCase(strN)) && !strG.isEmpty()) {
                if (strG.startsWith("UC")) {
                    return strG;
                }
                throw new ExtractionException("Redirected id is not pointing to a channel");
            }
            if (strArrSplit.length < 2) {
                throw new ExtractionException("Failed to resolve channelId for ".concat(str));
            }
        }
        return strArrSplit[1];
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class ChannelResponseData {
        public final String channelId;
        public final td3 jsonResponse;

        private ChannelResponseData(td3 td3Var, String str) {
            this.jsonResponse = td3Var;
            this.channelId = str;
        }

        public /* synthetic */ ChannelResponseData(td3 td3Var, String str, int i) {
            this(td3Var, str);
        }
    }
}
