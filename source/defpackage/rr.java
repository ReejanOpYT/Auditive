package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rr implements Iterable, se3 {
    public final /* synthetic */ byte i;
    public final Object m;

    public /* synthetic */ rr(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                return new f1((Object[]) obj);
            case 1:
                return new mq1((Iterator) ((qf2) obj).b());
            case 2:
                return new gc1((hc1) obj);
            default:
                return new f1((iv1) obj);
        }
    }
}
