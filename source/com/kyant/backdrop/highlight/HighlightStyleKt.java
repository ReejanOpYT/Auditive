package com.kyant.backdrop.highlight;

import defpackage.dz5;
import defpackage.en6;
import defpackage.ep1;
import defpackage.ij6;
import defpackage.iz0;
import defpackage.th3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class HighlightStyleKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] getCornerRadii(ep1 ep1Var, ij6 ij6Var) {
        long jMo153getSizeNHjbRc = ep1Var.mo153getSizeNHjbRc();
        float fC = en6.c(jMo153getSizeNHjbRc) / 2.0f;
        dz5 dz5Var = ij6Var instanceof dz5 ? (dz5) ij6Var : null;
        if (dz5Var == null) {
            float[] fArr = new float[4];
            for (int i = 0; i < 4; i++) {
                fArr[i] = fC;
            }
            return fArr;
        }
        iz0 iz0Var = dz5Var.d;
        iz0 iz0Var2 = dz5Var.c;
        iz0 iz0Var3 = dz5Var.b;
        iz0 iz0Var4 = dz5Var.a;
        boolean z = ep1Var.getLayoutDirection() == th3.i;
        float fA = z ? iz0Var4.a(jMo153getSizeNHjbRc, ep1Var) : iz0Var3.a(jMo153getSizeNHjbRc, ep1Var);
        float fA2 = z ? iz0Var3.a(jMo153getSizeNHjbRc, ep1Var) : iz0Var4.a(jMo153getSizeNHjbRc, ep1Var);
        float fA3 = z ? iz0Var2.a(jMo153getSizeNHjbRc, ep1Var) : iz0Var.a(jMo153getSizeNHjbRc, ep1Var);
        float fA4 = z ? iz0Var.a(jMo153getSizeNHjbRc, ep1Var) : iz0Var2.a(jMo153getSizeNHjbRc, ep1Var);
        if (fA > fC) {
            fA = fC;
        }
        if (fA2 > fC) {
            fA2 = fC;
        }
        if (fA3 > fC) {
            fA3 = fC;
        }
        if (fA4 <= fC) {
            fC = fA4;
        }
        return new float[]{fA, fA2, fA3, fC};
    }
}
