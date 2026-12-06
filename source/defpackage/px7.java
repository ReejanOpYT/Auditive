package defpackage;

import java.util.Objects;
import java.util.function.Predicate;
import org.schabi.newpipe.extractor.InfoItemExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubePlaylistExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamInfoItemExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamInfoItemLockupExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeSubscriptionExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeSuggestionExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.kiosk.YoutubeTrendingExtractor;
import org.schabi.newpipe.extractor.subscription.SubscriptionItem;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class px7 implements Predicate {
    public final /* synthetic */ byte a;

    public /* synthetic */ px7(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return YoutubePlaylistExtractor.lambda$getInitialPage$6((td3) obj);
            case 1:
                return YoutubePlaylistExtractor.lambda$getNextPageFrom$7((td3) obj);
            case 2:
                return YoutubePlaylistExtractor.lambda$getUploaderInfo$0((td3) obj);
            case 3:
                return YoutubePlaylistExtractor.lambda$getPlaylistInfo$3((td3) obj);
            case 4:
                return YoutubeStreamExtractor.lambda$parseLikeCountFromLikeButtonViewModel$10((td3) obj);
            case 5:
                return YoutubeStreamExtractor.lambda$parseLikeCountFromLikeButtonRenderer$8((td3) obj);
            case 6:
                return Objects.nonNull((InfoItemExtractor) obj);
            case 7:
                return YoutubeStreamExtractor.lambda$getPrivacy$19((td3) obj);
            case 8:
                return YoutubeStreamExtractor.lambda$getStreamSegments$20((td3) obj);
            case 9:
                return YoutubeStreamExtractor.lambda$getAgeLimit$6((String) obj);
            case 10:
                return "BADGE_STYLE_TYPE_MEMBERS_ONLY".equals((String) obj);
            case 11:
                return YoutubeStreamInfoItemExtractor.lambda$getDuration$0((td3) obj);
            case 12:
                return YoutubeStreamInfoItemExtractor.lambda$getDuration$2((String) obj);
            case 13:
                return YoutubeStreamInfoItemExtractor.lambda$isShortFormContent$3((td3) obj);
            case 14:
                return YoutubeStreamInfoItemExtractor.lambda$isShortFormContent$5((td3) obj);
            case 15:
                return YoutubeStreamInfoItemLockupExtractor.lambda$determineStreamType$6((td3) obj);
            case 16:
                return "BADGE_MEMBERS_ONLY".equals((String) obj);
            case 17:
                return "LIVE".equals((String) obj);
            case 18:
                return YoutubeStreamInfoItemLockupExtractor.lambda$determineStreamType$3((td3) obj);
            case 19:
                return YoutubeSubscriptionExtractor.lambda$fromCsvInputStream$1((String[]) obj);
            case 20:
                return Objects.nonNull((SubscriptionItem) obj);
            case 21:
                return wc3.class.isInstance(obj);
            case 22:
                return YoutubeSuggestionExtractor.lambda$suggestionList$1((String) obj);
            case 23:
                return YoutubeTrendingExtractor.lambda$getTrendingTab$10((td3) obj);
            case 24:
                return YoutubeTrendingExtractor.lambda$getTrendingTab$11((td3) obj);
            case 25:
                return YoutubeTrendingExtractor.lambda$getInitialPage$0((td3) obj);
            default:
                return YoutubeTrendingExtractor.lambda$getInitialPage$5((td3) obj);
        }
    }
}
