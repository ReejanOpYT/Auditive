package defpackage;

import java.time.LocalDate;
import java.util.function.Function;
import org.schabi.newpipe.extractor.services.youtube.YoutubeChannelHelper;
import org.schabi.newpipe.extractor.services.youtube.YoutubeDescriptionHelper;
import org.schabi.newpipe.extractor.services.youtube.YoutubeMetaInfoHelper;
import org.schabi.newpipe.extractor.services.youtube.YoutubeParsingHelper;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeChannelTabExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeCommentsExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeMusicSearchExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubePlaylistExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamInfoItemExtractor;
import org.schabi.newpipe.extractor.services.youtube.protos.video.Xtags;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lx7 implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ lx7(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return YoutubeChannelHelper.lambda$getChannelHeader$0((td3) obj);
            case 1:
                return YoutubeChannelHelper.lambda$getChannelHeader$2((td3) obj);
            case 2:
                return YoutubeChannelHelper.lambda$getChannelHeader$3((td3) obj);
            case 3:
                return YoutubeChannelHelper.lambda$getChannelHeader$4((td3) obj);
            case 4:
                return YoutubeChannelHelper.lambda$getChannelHeader$5((td3) obj);
            case 5:
                return YoutubeChannelTabExtractor.lambda$getTabData$3((td3) obj);
            case 6:
                return YoutubeChannelTabExtractor.lambda$getPage$1((td3) obj);
            case 7:
                return YoutubeCommentsExtractor.lambda$findInitialCommentsToken$1((td3) obj);
            case 8:
                return YoutubeDescriptionHelper.lambda$getTransformContentFun$3((String) obj);
            case 9:
                return YoutubeMetaInfoHelper.lambda$getEmergencyOneboxRenderer$1(obj);
            case 10:
                return YoutubeMusicSearchExtractor.lambda$collectMusicStreamsFrom$4((td3) obj);
            case 11:
                return YoutubeMusicSearchExtractor.lambda$getItemSectionRendererContents$0((td3) obj);
            case 12:
                return YoutubeMusicSearchExtractor.lambda$getItemSectionRendererContents$2((td3) obj);
            case 13:
                return ((Xtags.KeyValuePair) obj).getValue();
            case 14:
                return YoutubeParsingHelper.lambda$getImagesFromThumbnailsArray$7((td3) obj);
            case 15:
                return YoutubeParsingHelper.lambda$getClientVersionFromServiceTrackingParam$2((td3) obj);
            case 16:
                return YoutubeParsingHelper.lambda$getClientVersionFromServiceTrackingParam$4((td3) obj);
            case 17:
                return YoutubePlaylistExtractor.lambda$getUploaderInfo$1((td3) obj);
            case 18:
                return YoutubePlaylistExtractor.lambda$getPlaylistInfo$4((td3) obj);
            case 19:
                return YoutubeStreamExtractor.lambda$parseLikeCountFromLikeButtonViewModel$9((td3) obj);
            case 20:
                return YoutubeStreamExtractor.lambda$parseLikeCountFromLikeButtonRenderer$7((td3) obj);
            case 21:
                return YoutubeStreamExtractor.lambda$getUploadDate$1((LocalDate) obj);
            case 22:
                return YoutubeStreamExtractor.lambda$getStreamSegments$21((td3) obj);
            case 23:
                return YoutubeStreamExtractor.lambda$getStreamSegments$22((td3) obj);
            case 24:
                return YoutubeStreamExtractor.lambda$getAgeLimit$3((td3) obj);
            case 25:
                return YoutubeStreamExtractor.lambda$getAgeLimit$4((td3) obj);
            case 26:
                return YoutubeStreamExtractor.lambda$getAgeLimit$5((td3) obj);
            case 27:
                return YoutubeStreamInfoItemExtractor.lambda$isMembersOnly$6((td3) obj);
            case 28:
                return YoutubeStreamInfoItemExtractor.lambda$getDuration$1((td3) obj);
            default:
                return YoutubeStreamInfoItemExtractor.lambda$isShortFormContent$4((td3) obj);
        }
    }
}
