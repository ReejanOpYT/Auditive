package defpackage;

import java.util.function.Consumer;
import org.schabi.newpipe.extractor.InfoItemExtractor;
import org.schabi.newpipe.extractor.MultiInfoItemsCollector;
import org.schabi.newpipe.extractor.services.media_ccc.extractors.MediaCCCChannelTabExtractor;
import org.schabi.newpipe.extractor.services.soundcloud.SoundcloudParsingHelper;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c34 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MultiInfoItemsCollector b;

    public /* synthetic */ c34(MultiInfoItemsCollector multiInfoItemsCollector, byte b) {
        this.a = b;
        this.b = multiInfoItemsCollector;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte b = this.a;
        MultiInfoItemsCollector multiInfoItemsCollector = this.b;
        switch (b) {
            case 0:
                MediaCCCChannelTabExtractor.lambda$getInitialPage$0(multiInfoItemsCollector, (td3) obj);
                break;
            case 1:
                SoundcloudParsingHelper.lambda$getInfoItemsFromApi$0(multiInfoItemsCollector, (td3) obj);
                break;
            default:
                multiInfoItemsCollector.commit((InfoItemExtractor) obj);
                break;
        }
    }
}
