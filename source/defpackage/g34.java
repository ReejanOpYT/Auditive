package defpackage;

import java.util.function.Consumer;
import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCRecentKioskExtractor;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamInfoItemExtractor;
import org.schabi.newpipe.extractor.stream.StreamInfoItemExtractor;
import org.schabi.newpipe.extractor.stream.StreamInfoItemsCollector;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g34 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StreamInfoItemsCollector b;

    public /* synthetic */ g34(StreamInfoItemsCollector streamInfoItemsCollector, byte b) {
        this.a = b;
        this.b = streamInfoItemsCollector;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        StreamInfoItemExtractor streamInfoItemExtractor;
        byte b = this.a;
        StreamInfoItemsCollector streamInfoItemsCollector = this.b;
        switch (b) {
            case 0:
                streamInfoItemExtractor = (MediaCCCRecentKioskExtractor) obj;
                break;
            default:
                streamInfoItemExtractor = (YoutubeStreamInfoItemExtractor) obj;
                break;
        }
        streamInfoItemsCollector.commit(streamInfoItemExtractor);
    }
}
