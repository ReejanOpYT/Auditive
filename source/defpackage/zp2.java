package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zp2 {
    public ArrayList a;

    public final int a(int i) {
        return ((int[]) this.a.get(i / 768))[i % 768];
    }

    public final sr b() {
        return new sr(new yp2(this, null), (byte) 3);
    }

    public final void c(int i, int i2) {
        ((int[]) this.a.get(i / 768))[i % 768] = i2;
    }
}
