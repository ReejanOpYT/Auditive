package org.schabi.newpipe.extractor.services.youtube.extractors;

import defpackage.g21;
import defpackage.gc2;
import defpackage.hs6;
import defpackage.lx7;
import defpackage.px7;
import defpackage.td3;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.schabi.newpipe.extractor.Image;
import org.schabi.newpipe.extractor.channel.tabs.ChannelTabs;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.localization.DateWrapper;
import org.schabi.newpipe.extractor.localization.TimeAgoParser;
import org.schabi.newpipe.extractor.services.youtube.YoutubeParsingHelper;
import org.schabi.newpipe.extractor.services.youtube.linkHandler.YoutubeStreamLinkHandlerFactory;
import org.schabi.newpipe.extractor.stream.ContentAvailability;
import org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor;
import org.schabi.newpipe.extractor.stream.StreamType;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.JsonUtils;
import org.schabi.newpipe.extractor.utils.Parser;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class YoutubeStreamInfoItemExtractor implements StreamInfoItemExtractor {
    private static final Pattern ACCESSIBILITY_DATA_VIEW_COUNT_REGEX = Pattern.compile("([\\d,]+) views$");
    private static final String NO_VIEWS_LOWERCASE = "no views";
    private StreamType cachedStreamType;
    private Boolean isPremiere;
    private final TimeAgoParser timeAgoParser;
    private final td3 videoInfo;

    public YoutubeStreamInfoItemExtractor(td3 td3Var, TimeAgoParser timeAgoParser) {
        this.videoInfo = td3Var;
        this.timeAgoParser = timeAgoParser;
    }

    private Instant getInstantFromPremiere() throws ParsingException {
        String strG = this.videoInfo.e("upcomingEventData").g("startTime", null);
        try {
            return Instant.ofEpochSecond(Long.parseLong(strG));
        } catch (Exception e) {
            gc2.l(g21.o("Could not parse date from premiere: \"", strG, "\""), e);
            return null;
        }
    }

    private long getViewCountFromAccessibilityData() {
        String strG = this.videoInfo.e("title").e("accessibility").e("accessibilityData").g("label", VideoStream.RESOLUTION_UNKNOWN);
        if (strG.toLowerCase().endsWith(NO_VIEWS_LOWERCASE)) {
            return 0L;
        }
        return Long.parseLong(Utils.removeNonDigitCharacters(Parser.matchGroup1(ACCESSIBILITY_DATA_VIEW_COUNT_REGEX, strG)));
    }

    private long getViewCountFromViewCountText(String str, boolean z) {
        if (str.toLowerCase().contains(NO_VIEWS_LOWERCASE)) {
            return 0L;
        }
        if (str.toLowerCase().contains("recommended")) {
            return -1L;
        }
        return z ? Utils.mixedNumberWordToLong(str) : Long.parseLong(Utils.removeNonDigitCharacters(str));
    }

    private boolean isMembersOnly() {
        return this.videoInfo.a("badges").b().map(new lx7((byte) 27)).anyMatch(new px7((byte) 10));
    }

    private boolean isPremiere() {
        Boolean boolValueOf = this.isPremiere;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(this.videoInfo.containsKey("upcomingEventData"));
            this.isPremiere = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    private boolean isPremium() {
        Iterator<E> it = this.videoInfo.a("badges").iterator();
        while (it.hasNext()) {
            if (((td3) it.next()).e("metadataBadgeRenderer").g("label", VideoStream.RESOLUTION_UNKNOWN).equals("Premium")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$getDuration$0(td3 td3Var) {
        return td3Var.containsKey("thumbnailOverlayTimeStatusRenderer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getDuration$1(td3 td3Var) {
        return YoutubeParsingHelper.getTextFromObject(td3Var.e("thumbnailOverlayTimeStatusRenderer").e("text"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getDuration$2(String str) {
        return !Utils.isNullOrEmpty(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String lambda$isMembersOnly$6(td3 td3Var) {
        return td3Var.e("metadataBadgeRenderer").g("style", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$isShortFormContent$3(td3 td3Var) {
        return td3Var.containsKey("thumbnailOverlayTimeStatusRenderer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ td3 lambda$isShortFormContent$4(td3 td3Var) {
        return td3Var.e("thumbnailOverlayTimeStatusRenderer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isShortFormContent$5(td3 td3Var) {
        return td3Var.g("style", VideoStream.RESOLUTION_UNKNOWN).equalsIgnoreCase("SHORTS") || td3Var.e("icon").g("iconType", VideoStream.RESOLUTION_UNKNOWN).toLowerCase().contains(ChannelTabs.SHORTS);
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public ContentAvailability getContentAvailability() {
        if (isPremiere()) {
            return ContentAvailability.UPCOMING;
        }
        if (isMembersOnly()) {
            return ContentAvailability.MEMBERSHIP;
        }
        return isPremium() ? ContentAvailability.PAID : ContentAvailability.AVAILABLE;
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public long getDuration() throws ParsingException {
        if (getStreamType() == StreamType.LIVE_STREAM) {
            return -1L;
        }
        String textFromObject = YoutubeParsingHelper.getTextFromObject(this.videoInfo.e("lengthText"));
        if (Utils.isNullOrEmpty(textFromObject)) {
            textFromObject = this.videoInfo.g("lengthSeconds", null);
            if (Utils.isNullOrEmpty(textFromObject)) {
                Iterator it = ((List) this.videoInfo.a("thumbnailOverlays").b().filter(new px7((byte) 11)).map(new lx7((byte) 28)).filter(new px7((byte) 12)).collect(Collectors.toList())).iterator();
                while (it.hasNext()) {
                    try {
                        return YoutubeParsingHelper.parseDurationString((String) it.next());
                    } catch (ParsingException unused) {
                    }
                }
            }
            if (Utils.isNullOrEmpty(textFromObject)) {
                if (this.isPremiere()) {
                    return -1L;
                }
                hs6.n("Could not get duration");
                return 0L;
            }
        }
        return YoutubeParsingHelper.parseDurationString(textFromObject);
    }

    @Override // org.schabi.newpipe.extractor.InfoItemExtractor
    public String getName() throws ParsingException {
        td3 td3VarE = this.videoInfo.e("title");
        String textFromObject = YoutubeParsingHelper.getTextFromObject(td3VarE);
        if (!Utils.isNullOrEmpty(textFromObject)) {
            return textFromObject;
        }
        if (!Utils.isNullOrEmpty(td3VarE) && !td3VarE.containsKey("runs")) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        hs6.n("Could not get name");
        return null;
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public String getShortDescription() {
        boolean zContainsKey = this.videoInfo.containsKey("detailedMetadataSnippets");
        td3 td3Var = this.videoInfo;
        if (zContainsKey) {
            return YoutubeParsingHelper.getTextFromObject(td3Var.a("detailedMetadataSnippets").a(0).e("snippetText"));
        }
        if (td3Var.containsKey("descriptionSnippet")) {
            return YoutubeParsingHelper.getTextFromObject(this.videoInfo.e("descriptionSnippet"));
        }
        return null;
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public StreamType getStreamType() {
        StreamType streamType = this.cachedStreamType;
        if (streamType != null) {
            return streamType;
        }
        for (Object obj : this.videoInfo.a("badges")) {
            if (obj instanceof td3) {
                td3 td3VarE = ((td3) obj).e("metadataBadgeRenderer");
                if (td3VarE.g("style", VideoStream.RESOLUTION_UNKNOWN).equals("BADGE_STYLE_TYPE_LIVE_NOW") || td3VarE.g("label", VideoStream.RESOLUTION_UNKNOWN).equals("LIVE NOW")) {
                    StreamType streamType2 = StreamType.LIVE_STREAM;
                    this.cachedStreamType = streamType2;
                    return streamType2;
                }
            }
        }
        for (Object obj2 : this.videoInfo.a("thumbnailOverlays")) {
            if ((obj2 instanceof td3) && ((td3) obj2).e("thumbnailOverlayTimeStatusRenderer").g("style", VideoStream.RESOLUTION_UNKNOWN).equalsIgnoreCase("LIVE")) {
                StreamType streamType3 = StreamType.LIVE_STREAM;
                this.cachedStreamType = streamType3;
                return streamType3;
            }
        }
        StreamType streamType4 = StreamType.VIDEO_STREAM;
        this.cachedStreamType = streamType4;
        return streamType4;
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public String getTextualUploadDate() {
        if (getStreamType() == StreamType.LIVE_STREAM) {
            return null;
        }
        if (isPremiere()) {
            return DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").format(LocalDateTime.ofInstant(getInstantFromPremiere(), ZoneId.systemDefault()));
        }
        String textFromObject = YoutubeParsingHelper.getTextFromObject(this.videoInfo.e("publishedTimeText"));
        if (Utils.isNullOrEmpty(textFromObject) && this.videoInfo.containsKey("videoInfo")) {
            textFromObject = this.videoInfo.e("videoInfo").a("runs").a(2).g("text", null);
        }
        if (Utils.isNullOrEmpty(textFromObject)) {
            return null;
        }
        return textFromObject;
    }

    @Override // org.schabi.newpipe.extractor.InfoItemExtractor
    public List<Image> getThumbnails() {
        return YoutubeParsingHelper.getThumbnailsFromInfoItem(this.videoInfo);
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public DateWrapper getUploadDate() throws ParsingException {
        if (getStreamType() == StreamType.LIVE_STREAM) {
            return null;
        }
        if (isPremiere()) {
            return new DateWrapper(getInstantFromPremiere());
        }
        String textualUploadDate = getTextualUploadDate();
        if (this.timeAgoParser == null || Utils.isNullOrEmpty(textualUploadDate)) {
            return null;
        }
        try {
            return this.timeAgoParser.parse(textualUploadDate);
        } catch (ParsingException e) {
            gc2.l("Could not get upload date", e);
            return null;
        }
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public List<Image> getUploaderAvatars() {
        boolean zContainsKey = this.videoInfo.containsKey("channelThumbnailSupportedRenderers");
        td3 td3Var = this.videoInfo;
        if (zContainsKey) {
            return YoutubeParsingHelper.getImagesFromThumbnailsArray(JsonUtils.getArray(td3Var, "channelThumbnailSupportedRenderers.channelThumbnailWithLinkRenderer.thumbnail.thumbnails"));
        }
        return td3Var.containsKey("channelThumbnail") ? YoutubeParsingHelper.getImagesFromThumbnailsArray(JsonUtils.getArray(this.videoInfo, "channelThumbnail.thumbnails")) : Collections.EMPTY_LIST;
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public String getUploaderName() throws ParsingException {
        String textFromObject = YoutubeParsingHelper.getTextFromObject(this.videoInfo.e("longBylineText"));
        if (Utils.isNullOrEmpty(textFromObject)) {
            textFromObject = YoutubeParsingHelper.getTextFromObject(this.videoInfo.e("ownerText"));
            if (Utils.isNullOrEmpty(textFromObject)) {
                String textFromObject2 = YoutubeParsingHelper.getTextFromObject(this.videoInfo.e("shortBylineText"));
                if (!Utils.isNullOrEmpty(textFromObject2)) {
                    return textFromObject2;
                }
                hs6.n("Could not get uploader name");
                return null;
            }
        }
        return textFromObject;
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public String getUploaderUrl() throws ParsingException {
        String urlFromNavigationEndpoint = YoutubeParsingHelper.getUrlFromNavigationEndpoint(this.videoInfo.e("longBylineText").a("runs").a(0).e("navigationEndpoint"));
        if (Utils.isNullOrEmpty(urlFromNavigationEndpoint)) {
            urlFromNavigationEndpoint = YoutubeParsingHelper.getUrlFromNavigationEndpoint(this.videoInfo.e("ownerText").a("runs").a(0).e("navigationEndpoint"));
            if (Utils.isNullOrEmpty(urlFromNavigationEndpoint)) {
                String urlFromNavigationEndpoint2 = YoutubeParsingHelper.getUrlFromNavigationEndpoint(this.videoInfo.e("shortBylineText").a("runs").a(0).e("navigationEndpoint"));
                if (!Utils.isNullOrEmpty(urlFromNavigationEndpoint2)) {
                    return urlFromNavigationEndpoint2;
                }
                hs6.n("Could not get uploader url");
                return null;
            }
        }
        return urlFromNavigationEndpoint;
    }

    @Override // org.schabi.newpipe.extractor.InfoItemExtractor
    public String getUrl() throws ParsingException {
        try {
            return YoutubeStreamLinkHandlerFactory.getInstance().getUrl(this.videoInfo.g(YoutubeParsingHelper.VIDEO_ID, null));
        } catch (Exception e) {
            gc2.l("Could not get url", e);
            return null;
        }
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public long getViewCount() {
        if (!isPremium() && !isPremiere()) {
            String textFromObject = YoutubeParsingHelper.getTextFromObject(this.videoInfo.e("viewCountText"));
            if (!Utils.isNullOrEmpty(textFromObject)) {
                try {
                    return getViewCountFromViewCountText(textFromObject, false);
                } catch (Exception unused) {
                }
            }
            if (getStreamType() != StreamType.LIVE_STREAM) {
                try {
                    return getViewCountFromAccessibilityData();
                } catch (Exception unused2) {
                }
            }
            if (this.videoInfo.containsKey("videoInfo")) {
                try {
                    return getViewCountFromViewCountText(this.videoInfo.e("videoInfo").a("runs").a(0).g("text", VideoStream.RESOLUTION_UNKNOWN), true);
                } catch (Exception unused3) {
                }
            }
            if (this.videoInfo.containsKey("shortViewCountText")) {
                try {
                    String textFromObject2 = YoutubeParsingHelper.getTextFromObject(this.videoInfo.e("shortViewCountText"));
                    if (!Utils.isNullOrEmpty(textFromObject2)) {
                        return getViewCountFromViewCountText(textFromObject2, true);
                    }
                } catch (Exception unused4) {
                }
            }
        }
        return -1L;
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public boolean isAd() {
        return isPremium() || getName().equals("[Private video]") || getName().equals("[Deleted video]");
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public boolean isShortFormContent() throws ParsingException {
        try {
            String strG = this.videoInfo.e("navigationEndpoint").e("commandMetadata").e("webCommandMetadata").g("webPageType", null);
            boolean zContainsKey = !Utils.isNullOrEmpty(strG) && strG.equals("WEB_PAGE_TYPE_SHORTS");
            if (!zContainsKey) {
                zContainsKey = this.videoInfo.e("navigationEndpoint").containsKey("reelWatchEndpoint");
            }
            return (zContainsKey || !this.videoInfo.containsKey("thumbnailOverlays")) ? zContainsKey : this.videoInfo.a("thumbnailOverlays").b().filter(new px7((byte) 13)).map(new lx7((byte) 29)).anyMatch(new px7((byte) 14));
        } catch (Exception e) {
            gc2.l("Could not determine if this is short-form content", e);
            return false;
        }
    }

    @Override // org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor
    public boolean isUploaderVerified() {
        return YoutubeParsingHelper.isVerified(this.videoInfo.a("ownerBadges"));
    }
}
