package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gf implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ArrayList m;

    public /* synthetic */ gf(ArrayList arrayList, byte b) {
        this.i = b;
        this.m = arrayList;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        int i = 0;
        ArrayList arrayList = this.m;
        switch (b) {
            case 0:
                z65 z65Var = (z65) obj;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    z65.j(z65Var, (a75) arrayList.get(i2), 0, 0);
                }
                break;
            case 1:
                z65 z65Var2 = (z65) obj;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    z65.j(z65Var2, (a75) arrayList.get(i3), 0, 0);
                }
                break;
            case 2:
                z65 z65Var3 = (z65) obj;
                int size3 = arrayList.size();
                int i4 = 0;
                while (i4 < size3) {
                    g24 g24Var = (g24) arrayList.get(i4);
                    List list = g24Var.b;
                    boolean z = g24Var.g;
                    if (g24Var.k == Integer.MIN_VALUE) {
                        f43.a("position() should be called first");
                    }
                    int size4 = list.size();
                    int i5 = i;
                    while (i5 < size4) {
                        a75 a75Var = (a75) list.get(i5);
                        int[] iArr = g24Var.i;
                        int i6 = i5 * 2;
                        int i7 = i4;
                        long jD = c83.d((((long) iArr[i6 + 1]) & 4294967295L) | (((long) iArr[i6]) << 32), g24Var.c);
                        if (z) {
                            z65.q(z65Var3, a75Var, jD, null, 6);
                        } else {
                            z65.n(z65Var3, a75Var, jD);
                        }
                        i5++;
                        i4 = i7;
                    }
                    i4++;
                    i = 0;
                }
                break;
            case 3:
                z65 z65Var4 = (z65) obj;
                int size5 = arrayList.size();
                for (int i8 = 0; i8 < size5; i8++) {
                    z65.m(z65Var4, (a75) arrayList.get(i8), 0, 0);
                }
                break;
            default:
                z65 z65Var5 = (z65) obj;
                int size6 = arrayList.size();
                for (int i9 = 0; i9 < size6; i9++) {
                    z65Var5.e((a75) arrayList.get(i9), 0, 0, 0.0f);
                }
                break;
        }
        return unit;
    }
}
