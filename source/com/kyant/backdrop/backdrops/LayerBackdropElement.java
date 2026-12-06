package com.kyant.backdrop.backdrops;

import defpackage.gg2;
import defpackage.me4;
import defpackage.o73;
import defpackage.re4;
import defpackage.sf2;
import defpackage.ua3;
import defpackage.y91;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class LayerBackdropElement extends re4 {
    private final LayerBackdrop backdrop;

    public LayerBackdropElement(LayerBackdrop layerBackdrop) {
        layerBackdrop.getClass();
        this.backdrop = layerBackdrop;
    }

    @Override // defpackage.ke4, defpackage.me4
    public /* bridge */ /* synthetic */ boolean all(sf2 sf2Var) {
        return super.all(sf2Var);
    }

    public boolean any(sf2 sf2Var) {
        return ((Boolean) sf2Var.invoke(this)).booleanValue();
    }

    @Override // defpackage.re4
    public LayerBackdropNode create() {
        return new LayerBackdropNode(this.backdrop);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayerBackdropElement) && ua3.m(this.backdrop, ((LayerBackdropElement) obj).backdrop);
    }

    @Override // defpackage.ke4, defpackage.me4
    public Object foldIn(Object obj, gg2 gg2Var) {
        return gg2Var.invoke(obj, this);
    }

    public Object foldOut(Object obj, gg2 gg2Var) {
        return gg2Var.invoke(this, obj);
    }

    public final LayerBackdrop getBackdrop() {
        return this.backdrop;
    }

    public int hashCode() {
        return this.backdrop.hashCode();
    }

    @Override // defpackage.re4
    public void inspectableProperties(o73 o73Var) {
        o73Var.getClass();
        o73Var.a = "layerBackdrop";
        o73Var.c.c(this.backdrop, "backdrop");
    }

    @Override // defpackage.me4
    public /* bridge */ /* synthetic */ me4 then(me4 me4Var) {
        return super.then(me4Var);
    }

    @Override // defpackage.re4
    public void update(LayerBackdropNode layerBackdropNode) {
        layerBackdropNode.getClass();
        if (!ua3.m(layerBackdropNode.getBackdrop(), this.backdrop)) {
            layerBackdropNode.getBackdrop().setLayerCoordinates$Glass_backdrop(null);
            layerBackdropNode.setBackdrop(this.backdrop);
        }
        y91.H(layerBackdropNode);
    }
}
