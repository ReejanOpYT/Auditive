package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gh2 {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final pl4 e;
    public final lz6 f;

    public gh2(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
        if (i < 0) {
            ui5.a("Invalid start index");
        }
        this.d = new ArrayList();
        pl4 pl4Var = new pl4();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            nf3 nf3Var = (nf3) this.a.get(i3);
            int i4 = nf3Var.c;
            int i5 = nf3Var.d;
            pl4Var.i(i4, new co2(i3, i2, i5));
            i2 += i5;
        }
        this.e = pl4Var;
        this.f = new lz6(new v91(this, (byte) 1));
    }

    public final boolean a(int i, int i2) {
        co2 co2Var;
        int i3;
        int i4;
        pl4 pl4Var = this.e;
        co2 co2Var2 = (co2) pl4Var.b(i);
        if (co2Var2 == null) {
            return false;
        }
        int i5 = co2Var2.b;
        int i6 = i2 - co2Var2.c;
        co2Var2.c = i2;
        if (i6 == 0) {
            return true;
        }
        Object[] objArr = pl4Var.c;
        long[] jArr = pl4Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j = jArr[i7];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j) < 128 && (i3 = (co2Var = (co2) objArr[(i7 << 3) + i9]).b) >= i5 && co2Var != co2Var2 && (i4 = i3 + i6) >= 0) {
                        co2Var.b = i4;
                    }
                    j >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }
}
