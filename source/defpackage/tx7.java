package defpackage;

import java.util.function.Function;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamInfoItemLockupExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeSubscriptionExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeSuggestionExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.kiosk.YoutubeTrendingExtractor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tx7 implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ tx7(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return YoutubeStreamInfoItemLockupExtractor.lambda$isChannelsMembersOnlyOrFirst$9((td3) obj);
            case 1:
                return YoutubeStreamInfoItemLockupExtractor.lambda$determineStreamType$4((td3) obj);
            case 2:
                return YoutubeStreamInfoItemLockupExtractor.lambda$determineStreamType$5((td3) obj);
            case 3:
                return YoutubeStreamInfoItemLockupExtractor.lambda$isChannelsMembersOnlyOrFirst$10((td3) obj);
            case 4:
                return YoutubeStreamInfoItemLockupExtractor.lambda$getDuration$7((td3) obj);
            case 5:
                return YoutubeStreamInfoItemLockupExtractor.lambda$getDuration$8((td3) obj);
            case 6:
                return YoutubeStreamInfoItemLockupExtractor.lambda$determineStreamType$2((td3) obj);
            case 7:
                return YoutubeStreamInfoItemLockupExtractor.lambda$determineStreamType$0((td3) obj);
            case 8:
                return YoutubeStreamInfoItemLockupExtractor.lambda$determineStreamType$1((td3) obj);
            case 9:
                return YoutubeSubscriptionExtractor.lambda$fromCsvInputStream$0((String) obj);
            case 10:
                return (wc3) wc3.class.cast(obj);
            case 11:
                return YoutubeSuggestionExtractor.lambda$suggestionList$0((wc3) obj);
            case 12:
                return YoutubeTrendingExtractor.lambda$getTrendingTab$9((td3) obj);
            case 13:
                return YoutubeTrendingExtractor.lambda$getInitialPage$6((td3) obj);
            case 14:
                return YoutubeTrendingExtractor.lambda$getInitialPage$7((td3) obj);
            case 15:
                return YoutubeTrendingExtractor.lambda$getInitialPage$1((td3) obj);
            case 16:
                return YoutubeTrendingExtractor.lambda$getInitialPage$3((td3) obj);
            default:
                return YoutubeTrendingExtractor.lambda$getInitialPage$4((td3) obj);
        }
    }
}
