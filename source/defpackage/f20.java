package defpackage;

import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import org.jsoup.nodes.Element;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampChannelExtractor;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampExtractorHelper;
import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCLiveStreamExtractor;
import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCRecentKiosk;
import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCRecentKioskExtractor;
import org.schabi.newpipe.extractor.services.peertube.PeertubeParsingHelper;
import org.schabi.newpipe.extractor.services.youtube.YoutubeChannelHelper;
import org.schabi.newpipe.extractor.services.youtube.YoutubeMetaInfoHelper;
import org.schabi.newpipe.extractor.services.youtube.YoutubeParsingHelper;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeChannelExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeChannelTabExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeCommentsExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeMixOrPlaylistLockupInfoItemExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeMusicSearchExtractor;
import org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags;
import org.schabi.newpipe.extractor.utils.Parser;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f20 implements Predicate {
    public final /* synthetic */ byte a;

    public /* synthetic */ f20(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return Objects.nonNull((Element) obj);
            case 1:
                return BandcampChannelExtractor.lambda$getBanners$2((String) obj);
            case 2:
                return BandcampExtractorHelper.lambda$getImagesFromSearchResult$2((String) obj);
            case 3:
                return td3.class.isInstance(obj);
            case 4:
                return MediaCCCLiveStreamExtractor.lambda$getStreams$6((Map.Entry) obj);
            case 5:
                return MediaCCCRecentKiosk.lambda$getInitialPage$0((MediaCCCRecentKioskExtractor) obj);
            case 6:
                return Parser.lambda$compatParseMap$1((String[]) obj);
            case 7:
                return PeertubeParsingHelper.lambda$getImagesFromAvatarOrBannerArray$0((td3) obj);
            case 8:
                return Objects.nonNull((String) obj);
            case 9:
                return Utils.lambda$nonEmptyAndNullJoin$1((String) obj);
            case 10:
                return YoutubeChannelExtractor.lambda$getTabsForNonAgeRestrictedChannels$5((td3) obj);
            case 11:
                return String.class.isInstance(obj);
            case 12:
                return YoutubeChannelHelper.lambda$getChannelAgeGateRenderer$11((td3) obj);
            case 13:
                return YoutubeChannelHelper.lambda$getChannelId$6((td3) obj);
            case 14:
                return YoutubeChannelHelper.lambda$getChannelHeader$1((td3) obj);
            case 15:
                return YoutubeChannelTabExtractor.lambda$getTabData$2((td3) obj);
            case 16:
                return YoutubeChannelTabExtractor.lambda$getTabData$5((td3) obj);
            case 17:
                return YoutubeChannelTabExtractor.lambda$getPage$0((td3) obj);
            case 18:
                return Objects.nonNull((td3) obj);
            case 19:
                return YoutubeCommentsExtractor.lambda$findInitialCommentsToken$0((td3) obj);
            case 20:
                return YoutubeMetaInfoHelper.lambda$getEmergencyOneboxRenderer$0(obj);
            case 21:
                return YoutubeMixOrPlaylistLockupInfoItemExtractor.lambda$getStreamCount$0((td3) obj);
            case 22:
                return YoutubeMixOrPlaylistLockupInfoItemExtractor.lambda$getStreamCount$2((td3) obj);
            case 23:
                return YoutubeMusicSearchExtractor.lambda$isCorrectedSearch$3((td3) obj);
            case 24:
                return YoutubeMusicSearchExtractor.lambda$getItemSectionRendererContents$1((td3) obj);
            case 25:
                return YoutubeParsingHelper.lambda$hasArtistOrVerifiedIconBadgeAttachment$8((td3) obj);
            case 26:
                return YoutubeParsingHelper.lambda$hasArtistOrVerifiedIconBadgeAttachment$9((td3) obj);
            case 27:
                return YoutubeParsingHelper.lambda$getImagesFromThumbnailsArray$6((td3) obj);
            case 28:
                return YoutubeParsingHelper.lambda$getClientVersionFromServiceTrackingParam$5((String) obj);
            default:
                return YoutubeParsingHelper.lambda$extractAudioTrackType$10((Xtags.KeyValuePair) obj);
        }
    }
}
