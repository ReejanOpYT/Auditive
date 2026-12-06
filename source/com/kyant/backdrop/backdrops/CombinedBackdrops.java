package com.kyant.backdrop.backdrops;

import defpackage.ep1;
import defpackage.jc1;
import defpackage.sf2;
import defpackage.sh3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class CombinedBackdrops implements com.kyant.backdrop.Backdrop {
    private final com.kyant.backdrop.Backdrop[] backdrops;
    private final boolean isCoordinatesDependent;

    public CombinedBackdrops(com.kyant.backdrop.Backdrop... backdropArr) {
        backdropArr.getClass();
        this.backdrops = backdropArr;
        boolean z = false;
        for (com.kyant.backdrop.Backdrop backdrop : backdropArr) {
            if (backdrop.isCoordinatesDependent()) {
                z = true;
                break;
            }
        }
        this.isCoordinatesDependent = z;
    }

    @Override // com.kyant.backdrop.Backdrop
    public void drawBackdrop(ep1 ep1Var, jc1 jc1Var, sh3 sh3Var, sf2 sf2Var) {
        ep1Var.getClass();
        jc1Var.getClass();
        for (com.kyant.backdrop.Backdrop backdrop : this.backdrops) {
            backdrop.drawBackdrop(ep1Var, jc1Var, sh3Var, sf2Var);
        }
    }

    public final com.kyant.backdrop.Backdrop[] getBackdrops() {
        return this.backdrops;
    }

    @Override // com.kyant.backdrop.Backdrop
    public boolean isCoordinatesDependent() {
        return this.isCoordinatesDependent;
    }
}
