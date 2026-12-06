package com.kyant.backdrop.backdrops;

import defpackage.ep1;
import defpackage.jc1;
import defpackage.sf2;
import defpackage.sh3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class EmptyBackdrop implements com.kyant.backdrop.Backdrop {
    public static final EmptyBackdrop INSTANCE = new EmptyBackdrop();
    private static final boolean isCoordinatesDependent = false;

    private EmptyBackdrop() {
    }

    @Override // com.kyant.backdrop.Backdrop
    public void drawBackdrop(ep1 ep1Var, jc1 jc1Var, sh3 sh3Var, sf2 sf2Var) {
        ep1Var.getClass();
        jc1Var.getClass();
    }

    @Override // com.kyant.backdrop.Backdrop
    public boolean isCoordinatesDependent() {
        return isCoordinatesDependent;
    }
}
