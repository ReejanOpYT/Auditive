package defpackage;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.function.Supplier;
import org.jsoup.internal.SoftPool;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.CharacterReader;
import org.jsoup.select.Elements;
import org.jsoup.select.Nodes;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampCommentsExtractor;
import org.schabi.newpipe.extractor.services.bandcamp.extractors.BandcampRadioStreamExtractor;
import org.schabi.newpipe.extractor.services.peertube.linkHandler.PeertubeTrendingLinkHandlerFactory;
import org.schabi.newpipe.extractor.services.youtube.YoutubeChannelHelper;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeChannelExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeCommentsExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeMixOrPlaylistLockupInfoItemExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubePlaylistExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.kiosk.YoutubeTrendingExtractor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h20 implements Supplier {
    public final /* synthetic */ byte a;

    public /* synthetic */ h20(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.a) {
            case 0:
                return BandcampCommentsExtractor.lambda$getNextPageToken$2();
            case 1:
                return BandcampRadioStreamExtractor.lambda$getUploaderName$0();
            case 2:
                return CharacterReader.lambda$static$0();
            case 3:
                return CharacterReader.lambda$static$1();
            case 4:
                return new Nodes();
            case 5:
                return new Elements();
            case 6:
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
            case 7:
                return Entities.lambda$static$0();
            case 8:
                return PeertubeTrendingLinkHandlerFactory.lambda$getId$1();
            case 9:
                return SoftPool.lambda$new$0();
            case 10:
                return StringUtil.lambda$static$0();
            case 11:
                return new WeakHashMap();
            case 12:
                return YoutubeChannelExtractor.lambda$getAvatars$0();
            case 13:
                return YoutubeChannelExtractor.lambda$getAvatars$2();
            case 14:
                return YoutubeChannelHelper.lambda$getChannelName$9();
            case 15:
                return YoutubeCommentsExtractor.lambda$getMutationPayloadFromEntityKey$3();
            case 16:
                return YoutubeMixOrPlaylistLockupInfoItemExtractor.lambda$getStreamCount$1();
            case 17:
                return YoutubeMixOrPlaylistLockupInfoItemExtractor.lambda$getStreamCount$3();
            case 18:
                return YoutubePlaylistExtractor.lambda$getUploaderInfo$2();
            case 19:
                return YoutubePlaylistExtractor.lambda$getPlaylistInfo$5();
            default:
                return YoutubeTrendingExtractor.lambda$getTrendingTab$12();
        }
    }
}
