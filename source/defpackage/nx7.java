package defpackage;

import java.util.ArrayList;
import java.util.function.Consumer;
import org.schabi.newpipe.extractor.MetaInfo;
import org.schabi.newpipe.extractor.services.youtube.extractors.YoutubeStreamExtractor;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nx7 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ nx7(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte b = this.a;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                arrayList.add((MetaInfo) obj);
                break;
            default:
                YoutubeStreamExtractor.lambda$getItags$15(arrayList, (Stream) obj);
                break;
        }
    }
}
