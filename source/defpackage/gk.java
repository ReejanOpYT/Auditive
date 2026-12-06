package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gk extends ig3 implements sf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ hk n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gk(hk hkVar, byte b) {
        super(1);
        this.m = b;
        this.n = hkVar;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.m;
        Unit unit = Unit.a;
        int i = 0;
        hk hkVar = this.n;
        switch (b) {
            case 0:
                z65 z65Var = (z65) obj;
                a75[] a75VarArr = hkVar.c;
                a75VarArr.getClass();
                int i2 = hkVar.e;
                int i3 = hkVar.g;
                int length = a75VarArr.length;
                while (i < length) {
                    a75 a75Var = a75VarArr[i];
                    if (a75Var != null) {
                        long jA = hkVar.a.b.a((((long) a75Var.i) << 32) | (((long) a75Var.m) & 4294967295L), (((long) i2) << 32) | (((long) i3) & 4294967295L), th3.i);
                        z65Var.e(a75Var, (int) (jA >> 32), (int) (jA & 4294967295L), 0.0f);
                    }
                    i++;
                    a75VarArr = a75VarArr;
                }
                break;
            default:
                z65 z65Var2 = (z65) obj;
                a75[] a75VarArr2 = hkVar.b;
                a75VarArr2.getClass();
                int i4 = hkVar.d;
                int i5 = hkVar.f;
                int length2 = a75VarArr2.length;
                while (i < length2) {
                    a75 a75Var2 = a75VarArr2[i];
                    if (a75Var2 != null) {
                        u40 u40Var = hkVar.a.b;
                        int i6 = a75Var2.i;
                        long jA2 = u40Var.a((((long) a75Var2.m) & 4294967295L) | (((long) i6) << 32), (((long) i4) << 32) | (((long) i5) & 4294967295L), th3.i);
                        z65Var2.e(a75Var2, (int) (jA2 >> 32), (int) (jA2 & 4294967295L), 0.0f);
                    }
                    i++;
                    unit = unit;
                }
                break;
        }
        return unit;
    }
}
