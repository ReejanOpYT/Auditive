package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qk7 {
    public final ArrayList a;
    public final int b;
    public final int c;

    public qk7(ArrayList arrayList, int i, int i2) {
        this.a = arrayList;
        this.b = i;
        this.c = i2;
    }

    public final String toString() {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            return on0.s0(arrayList, "/", null, null, null, 62);
        }
        return this.b + "-" + this.c;
    }
}
