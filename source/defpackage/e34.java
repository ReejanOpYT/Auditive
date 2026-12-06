package defpackage;

import java.util.Map;
import java.util.function.Predicate;
import org.schabi.newpipe.extractor.MediaFormat;
import org.schabi.newpipe.extractor.NewPipe;
import org.schabi.newpipe.extractor.StreamingService;
import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCLiveStreamExtractor;
import org.schabi.newpipe.extractor.services.peertube.linkHandler.PeertubeTrendingLinkHandlerFactory;
import org.schabi.newpipe.extractor.services.youtube.YoutubeParsingHelper;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeChannelTabExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeCommentsExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamExtractor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e34 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ e34(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 0:
                return MediaCCCLiveStreamExtractor.lambda$getManifestOfDeliveryMethodWanted$1(str, (td3) obj);
            case 1:
                return MediaCCCLiveStreamExtractor.lambda$getStreams$5(str, (td3) obj);
            case 2:
                return MediaFormat.lambda$getFromMimeType$1(str, (MediaFormat) obj);
            case 3:
                return MediaFormat.lambda$getAllFromMimeType$2(str, (MediaFormat) obj);
            case 4:
                return MediaFormat.lambda$getFromSuffix$4(str, (MediaFormat) obj);
            case 5:
                return NewPipe.lambda$getService$2(str, (StreamingService) obj);
            case 6:
                return PeertubeTrendingLinkHandlerFactory.lambda$getId$0(str, (Map.Entry) obj);
            case 7:
                return YoutubeChannelTabExtractor.lambda$getTabData$4(str, (td3) obj);
            case 8:
                return YoutubeCommentsExtractor.lambda$getMutationPayloadFromEntityKey$2(str, (td3) obj);
            case 9:
                return YoutubeParsingHelper.lambda$getClientVersionFromServiceTrackingParam$1(str, (td3) obj);
            case 10:
                return YoutubeParsingHelper.lambda$getClientVersionFromServiceTrackingParam$3(str, (td3) obj);
            default:
                return YoutubeStreamExtractor.lambda$getVideoInfoRenderer$12(str, (td3) obj);
        }
    }
}
