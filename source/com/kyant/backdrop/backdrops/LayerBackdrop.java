package com.kyant.backdrop.backdrops;

import androidx.compose.runtime.MutableState;
import com.kyant.backdrop.internal.InverseLayerScope;
import defpackage.az5;
import defpackage.bc1;
import defpackage.dm0;
import defpackage.ep1;
import defpackage.jc1;
import defpackage.jm6;
import defpackage.oj5;
import defpackage.pv4;
import defpackage.sf2;
import defpackage.sh3;
import defpackage.tn2;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class LayerBackdrop implements com.kyant.backdrop.Backdrop {
    public static final int $stable = 0;
    private final tn2 graphicsLayer;
    private InverseLayerScope inverseLayerScope;
    private final boolean isCoordinatesDependent;
    private final MutableState layerCoordinates$delegate;
    private final sf2 onDraw;

    public LayerBackdrop(tn2 tn2Var, sf2 sf2Var) {
        tn2Var.getClass();
        sf2Var.getClass();
        this.graphicsLayer = tn2Var;
        this.onDraw = sf2Var;
        this.isCoordinatesDependent = true;
        this.layerCoordinates$delegate = jm6.k(null);
    }

    private final InverseLayerScope obtainInverseLayerScope() {
        InverseLayerScope inverseLayerScope = this.inverseLayerScope;
        if (inverseLayerScope != null) {
            inverseLayerScope.reset();
            return inverseLayerScope;
        }
        InverseLayerScope inverseLayerScope2 = new InverseLayerScope();
        this.inverseLayerScope = inverseLayerScope2;
        return inverseLayerScope2;
    }

    @Override // com.kyant.backdrop.Backdrop
    public void drawBackdrop(ep1 ep1Var, jc1 jc1Var, sh3 sh3Var, sf2 sf2Var) {
        sh3 layerCoordinates$Glass_backdrop;
        long jD;
        ep1Var.getClass();
        jc1Var.getClass();
        if (sh3Var == null || (layerCoordinates$Glass_backdrop = getLayerCoordinates$Glass_backdrop()) == null) {
            return;
        }
        dm0 dm0VarQ = ep1Var.Q();
        long jZ = dm0VarQ.Z();
        dm0VarQ.K().h();
        try {
            az5 az5Var = (az5) dm0VarQ.m;
            if (sf2Var != null) {
                obtainInverseLayerScope().inverseTransform(az5Var, jc1Var, sf2Var);
            }
            try {
                jD = layerCoordinates$Glass_backdrop.L(sh3Var, 0L);
            } catch (Exception unused) {
                jD = pv4.d(sh3Var.c(0L), layerCoordinates$Glass_backdrop.c(0L));
            }
            az5Var.R(-Float.intBitsToFloat((int) (jD >> 32)), -Float.intBitsToFloat((int) (jD & 4294967295L)));
            bc1.j(ep1Var, this.graphicsLayer);
            oj5.x(dm0VarQ, jZ);
        } catch (Throwable th) {
            oj5.x(dm0VarQ, jZ);
            throw th;
        }
    }

    public final tn2 getGraphicsLayer() {
        return this.graphicsLayer;
    }

    public final sh3 getLayerCoordinates$Glass_backdrop() {
        return (sh3) this.layerCoordinates$delegate.getValue();
    }

    public final sf2 getOnDraw$Glass_backdrop() {
        return this.onDraw;
    }

    @Override // com.kyant.backdrop.Backdrop
    public boolean isCoordinatesDependent() {
        return this.isCoordinatesDependent;
    }

    public final void setLayerCoordinates$Glass_backdrop(sh3 sh3Var) {
        this.layerCoordinates$delegate.setValue(sh3Var);
    }
}
