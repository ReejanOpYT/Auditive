package com.kyant.backdrop;

import defpackage.ed0;
import defpackage.ep1;
import defpackage.jc1;
import defpackage.sf2;
import defpackage.sh3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface Backdrop {

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class DefaultImpls {
    }

    static /* synthetic */ void drawBackdrop$default(Backdrop backdrop, ep1 ep1Var, jc1 jc1Var, sh3 sh3Var, sf2 sf2Var, int i, Object obj) {
        if (obj != null) {
            ed0.h("Super calls with default arguments not supported in this target, function: drawBackdrop");
            return;
        }
        if ((i & 4) != 0) {
            sf2Var = null;
        }
        backdrop.drawBackdrop(ep1Var, jc1Var, sh3Var, sf2Var);
    }

    void drawBackdrop(ep1 ep1Var, jc1 jc1Var, sh3 sh3Var, sf2 sf2Var);

    boolean isCoordinatesDependent();
}
