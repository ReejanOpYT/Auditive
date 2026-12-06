package com.kyant.backdrop.backdrops;

import defpackage.ep1;
import defpackage.gg2;
import defpackage.jc1;
import defpackage.sf2;
import defpackage.sh3;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class Backdrop implements com.kyant.backdrop.Backdrop {
    private final com.kyant.backdrop.Backdrop backdrop;
    private final boolean isCoordinatesDependent;
    private final gg2 onDraw;

    public Backdrop(com.kyant.backdrop.Backdrop backdrop, gg2 gg2Var) {
        backdrop.getClass();
        gg2Var.getClass();
        this.backdrop = backdrop;
        this.onDraw = gg2Var;
        this.isCoordinatesDependent = backdrop.isCoordinatesDependent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawBackdrop$lambda$0(Backdrop backdrop, jc1 jc1Var, sh3 sh3Var, sf2 sf2Var, ep1 ep1Var) {
        ep1Var.getClass();
        backdrop.backdrop.drawBackdrop(ep1Var, jc1Var, sh3Var, sf2Var);
        return Unit.a;
    }

    @Override // com.kyant.backdrop.Backdrop
    public void drawBackdrop(ep1 ep1Var, final jc1 jc1Var, final sh3 sh3Var, final sf2 sf2Var) {
        ep1Var.getClass();
        jc1Var.getClass();
        this.onDraw.invoke(ep1Var, new sf2() { // from class: com.kyant.backdrop.backdrops.a
            @Override // defpackage.sf2
            public final Object invoke(Object obj) {
                return Backdrop.drawBackdrop$lambda$0(this.i, jc1Var, sh3Var, sf2Var, (ep1) obj);
            }
        });
    }

    public final com.kyant.backdrop.Backdrop getBackdrop() {
        return this.backdrop;
    }

    public final gg2 getOnDraw() {
        return this.onDraw;
    }

    @Override // com.kyant.backdrop.Backdrop
    public boolean isCoordinatesDependent() {
        return this.isCoordinatesDependent;
    }
}
