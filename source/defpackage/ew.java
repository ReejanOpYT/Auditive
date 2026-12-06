package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ew extends gw {
    public final long n;
    public final ArrayList o;
    public final ArrayList p;

    public ew(int i, long j) {
        super(i, (byte) 0);
        this.n = j;
        this.o = new ArrayList();
        this.p = new ArrayList();
    }

    public final ew o(int i) {
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ew ewVar = (ew) arrayList.get(i2);
            if (ewVar.m == i) {
                return ewVar;
            }
        }
        return null;
    }

    public final fw p(int i) {
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fw fwVar = (fw) arrayList.get(i2);
            if (fwVar.m == i) {
                return fwVar;
            }
        }
        return null;
    }

    @Override // defpackage.gw
    public final String toString() {
        return gw.d(this.m) + " leaves: " + Arrays.toString(this.o.toArray()) + " containers: " + Arrays.toString(this.p.toArray());
    }
}
