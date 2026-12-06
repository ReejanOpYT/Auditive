package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k46 implements s05 {
    public final int i;
    public final List m;
    public Float n = null;
    public Float o = null;
    public a46 p = null;
    public a46 q = null;

    public k46(ArrayList arrayList, int i) {
        this.i = i;
        this.m = arrayList;
    }

    @Override // defpackage.s05
    public final boolean m() {
        return this.m.contains(this);
    }
}
