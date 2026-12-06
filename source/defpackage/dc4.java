package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dc4 extends le4 implements ut0, ci3 {
    public LinkedHashMap i;

    @Override // defpackage.ci3
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final e24 mo20measure3p2s80s(f24 f24Var, z14 z14Var, long j) {
        float f = ((hm1) f18.k(this, q83.c)).i;
        if (f < 0.0f) {
            f = 0.0f;
        }
        a75 a75VarT = z14Var.t(j);
        boolean z = isAttached() && !Float.isNaN(f) && hm1.a(f, 0.0f) > 0;
        int iMo10roundToPx0680j_4 = !Float.isNaN(f) ? f24Var.mo10roundToPx0680j_4(f) : 0;
        int iMax = a75VarT.i;
        if (z) {
            iMax = Math.max(iMax, iMo10roundToPx0680j_4);
        }
        int iMax2 = a75VarT.m;
        if (z) {
            iMax2 = Math.max(iMax2, iMo10roundToPx0680j_4);
        }
        if (z) {
            LinkedHashMap linkedHashMap = this.i;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.i = linkedHashMap;
            }
            un7 un7Var = q83.b;
            int iRound = Math.round((iMo10roundToPx0680j_4 - a75VarT.i) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(un7Var, Integer.valueOf(iRound));
            ou2 ou2Var = q83.a;
            int iRound2 = Math.round((iMo10roundToPx0680j_4 - a75VarT.m) / 2.0f);
            linkedHashMap.put(ou2Var, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map map = this.i;
        if (map == null) {
            map = qt1.i;
        }
        return f24Var.y(iMax, iMax2, map, new i73(iMax, a75VarT, iMax2));
    }
}
