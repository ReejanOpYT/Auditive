package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ux1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Long.valueOf(gc2.g(obj).getTimestamp()).compareTo(Long.valueOf(gc2.g(obj2).getTimestamp()));
    }
}
