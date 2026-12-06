package defpackage;

import java.util.Map;
import java.util.function.Function;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampExtractorHelper;
import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCLiveStreamExtractor;
import org.schabi.newpipe.extractor.services.peertube.PeertubeParsingHelper;
import org.schabi.newpipe.extractor.services.soundcloud.SoundcloudParsingHelper;
import org.schabi.newpipe.extractor.services.youtube.YoutubeDescriptionHelper;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeMixPlaylistExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamExtractor;
import org.schabi.newpipe.extractor.utils.ImageSuffix;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i20 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ i20(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 0:
                return BandcampExtractorHelper.lambda$getImagesFromImageBaseUrl$3(str, (ImageSuffix) obj);
            case 1:
                return MediaCCCLiveStreamExtractor.lambda$getManifestOfDeliveryMethodWanted$2(str, (td3) obj);
            case 2:
                return PeertubeParsingHelper.lambda$getImagesFromAvatarOrBannerArray$1(str, (td3) obj);
            case 3:
                return SoundcloudParsingHelper.lambda$getAllImagesFromImageUrlReturned$1(str, (ImageSuffix) obj);
            case 4:
                return Utils.lambda$join$0(str, (Map.Entry) obj);
            case 5:
                return YoutubeDescriptionHelper.lambda$getTransformContentFun$4(str, (String) obj);
            case 6:
                return YoutubeMixPlaylistExtractor.lambda$getThumbnailsFromVideoId$1(str, (ImageSuffix) obj);
            default:
                return YoutubeStreamExtractor.lambda$getVideoInfoRenderer$13(str, (td3) obj);
        }
    }
}
