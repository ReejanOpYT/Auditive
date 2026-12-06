package defpackage;

import java.util.Comparator;
import org.schabi.newpipe.extractor.stream.AudioStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gx7 implements Comparator {
    public final /* synthetic */ hx7 i;
    public final /* synthetic */ boolean m;

    public gx7(hx7 hx7Var, boolean z) {
        this.i = hx7Var;
        this.m = z;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.i.getClass();
        boolean z = this.m;
        return Integer.valueOf(hx7.a((AudioStream) obj, z)).compareTo(Integer.valueOf(hx7.a((AudioStream) obj2, z)));
    }
}
