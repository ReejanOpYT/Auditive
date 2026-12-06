package com.kyant.backdrop.backdrops;

import defpackage.ep1;
import defpackage.jc1;
import defpackage.sf2;
import defpackage.sh3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class Combined3Backdrops implements com.kyant.backdrop.Backdrop {
    private final com.kyant.backdrop.Backdrop backdrop1;
    private final com.kyant.backdrop.Backdrop backdrop2;
    private final com.kyant.backdrop.Backdrop backdrop3;
    private final boolean isCoordinatesDependent;

    public Combined3Backdrops(com.kyant.backdrop.Backdrop backdrop, com.kyant.backdrop.Backdrop backdrop2, com.kyant.backdrop.Backdrop backdrop3) {
        backdrop.getClass();
        backdrop2.getClass();
        backdrop3.getClass();
        this.backdrop1 = backdrop;
        this.backdrop2 = backdrop2;
        this.backdrop3 = backdrop3;
        this.isCoordinatesDependent = backdrop.isCoordinatesDependent() || backdrop2.isCoordinatesDependent() || backdrop3.isCoordinatesDependent();
    }

    @Override // com.kyant.backdrop.Backdrop
    public void drawBackdrop(ep1 ep1Var, jc1 jc1Var, sh3 sh3Var, sf2 sf2Var) {
        ep1Var.getClass();
        jc1Var.getClass();
        this.backdrop1.drawBackdrop(ep1Var, jc1Var, sh3Var, sf2Var);
        this.backdrop2.drawBackdrop(ep1Var, jc1Var, sh3Var, sf2Var);
        this.backdrop3.drawBackdrop(ep1Var, jc1Var, sh3Var, sf2Var);
    }

    public final com.kyant.backdrop.Backdrop getBackdrop1() {
        return this.backdrop1;
    }

    public final com.kyant.backdrop.Backdrop getBackdrop2() {
        return this.backdrop2;
    }

    public final com.kyant.backdrop.Backdrop getBackdrop3() {
        return this.backdrop3;
    }

    @Override // com.kyant.backdrop.Backdrop
    public boolean isCoordinatesDependent() {
        return this.isCoordinatesDependent;
    }
}
