package defpackage;

import java.util.List;
import java.util.function.Consumer;
import org.schabi.newpipe.extractor.services.youtube.YoutubeDescriptionHelper;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mx7 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ List b;
    public final /* synthetic */ List c;

    public /* synthetic */ mx7(List list, List list2, byte b) {
        this.a = b;
        this.b = list;
        this.c = list2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                YoutubeDescriptionHelper.lambda$addAllStyleRuns$5(this.b, this.c, (td3) obj);
                break;
            default:
                YoutubeDescriptionHelper.lambda$addAllCommandRuns$2(this.b, this.c, (td3) obj);
                break;
        }
    }
}
