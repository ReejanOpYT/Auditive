package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ub0 extends xb0 {
    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new pb0(this);
    }
}
