package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import org.jsoup.internal.Functions;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.parser.TokenQueue;
import org.mozilla.javascript.AbstractEcmaObjectOperations;
import org.schabi.newpipe.extractor.localization.DateWrapper;
import org.schabi.newpipe.extractor.localization.Localization;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampChannelExtractor;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampCommentsExtractor;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampExtractorHelper;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampPlaylistExtractor;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampRelatedPlaylistInfoItemExtractor;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampSearchExtractor;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampStreamExtractor;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampSuggestionExtractor;
import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCLiveStreamExtractor;
import org.schabi.newpipe.extractor.stream.StreamInfoItem;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i0 implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ i0(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return AbstractEcmaObjectOperations.lambda$groupBy$0(obj);
            case 1:
                return BandcampChannelExtractor.lambda$getBanners$0((Element) obj);
            case 2:
                return BandcampChannelExtractor.lambda$getBanners$1((Element) obj);
            case 3:
                return BandcampChannelExtractor.lambda$getBanners$3((String) obj);
            case 4:
                return BandcampCommentsExtractor.lambda$getNextPageToken$0((td3) obj);
            case 5:
                return BandcampExtractorHelper.lambda$getImagesFromSearchResult$0((Element) obj);
            case 6:
                return BandcampExtractorHelper.lambda$getImagesFromSearchResult$1((Element) obj);
            case 7:
                return BandcampPlaylistExtractor.lambda$getUploaderAvatars$0((Element) obj);
            case 8:
                return BandcampSearchExtractor.lambda$getPage$0((Element) obj);
            case 9:
                return BandcampSearchExtractor.lambda$getPage$1((Element) obj);
            case 10:
                return BandcampStreamExtractor.lambda$getUploaderAvatars$0((Element) obj);
            case 11:
                return BandcampStreamExtractor.lambda$getCategory$1((Element) obj);
            case 12:
                return new BandcampRelatedPlaylistInfoItemExtractor((Element) obj);
            case 13:
                return BandcampSuggestionExtractor.lambda$suggestionList$0((td3) obj);
            case 14:
                return Collections.unmodifiableList((List) obj);
            case 15:
                return Element.lambda$wholeTextOf$0((Node) obj);
            case 16:
                return TokenQueue.escapeCssIdentifier((String) obj);
            case 17:
                return ((Element) obj).html();
            case 18:
                return ((Element) obj).text();
            case 19:
                return Functions.lambda$static$0(obj);
            case 20:
                return Functions.lambda$static$1(obj);
            case 21:
                return Functions.lambda$static$2(obj);
            case 22:
                return Functions.lambda$static$3(obj);
            case 23:
                return td3.class.cast(obj);
            case 24:
                return Localization.fromLocale((Locale) obj);
            case 25:
                return MediaCCCLiveStreamExtractor.lambda$getManifestOfDeliveryMethodWanted$0((td3) obj);
            case 26:
                return (td3) td3.class.cast(obj);
            case 27:
                return MediaCCCLiveStreamExtractor.lambda$getStreams$8((td3) obj);
            case 28:
                return ((StreamInfoItem) obj).getUploadDate();
            default:
                return ((DateWrapper) obj).getInstant();
        }
    }
}
