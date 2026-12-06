package defpackage;

import java.util.function.Predicate;
import org.schabi.newpipe.extractor.MediaFormat;
import org.schabi.newpipe.extractor.NewPipe;
import org.schabi.newpipe.extractor.StreamingService;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o44 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ o44(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return MediaFormat.lambda$getById$0(i, (MediaFormat) obj);
            default:
                return NewPipe.lambda$getService$0(i, (StreamingService) obj);
        }
    }
}
