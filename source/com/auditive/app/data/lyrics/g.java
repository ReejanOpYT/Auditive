package com.auditive.app.data.lyrics;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparator {
    public final /* synthetic */ Integer i;

    public g(Integer num) {
        this.i = num;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer num = this.i;
        return Long.valueOf(h.k(num, (KugouCandidate) obj)).compareTo(Long.valueOf(h.k(num, (KugouCandidate) obj2)));
    }
}
