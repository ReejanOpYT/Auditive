package com.kyant.backdrop;

import defpackage.ep1;
import defpackage.sf2;
import defpackage.wn2;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ DrawBackdropNode m;

    public /* synthetic */ a(DrawBackdropNode drawBackdropNode, byte b) {
        this.i = b;
        this.m = drawBackdropNode;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        DrawBackdropNode drawBackdropNode = this.m;
        switch (b) {
            case 0:
                return DrawBackdropNode.layoutLayerBlock$lambda$0(drawBackdropNode, (wn2) obj);
            case 1:
                return DrawBackdropNode.recordBackdropBlock$lambda$0(drawBackdropNode, (ep1) obj);
            case 2:
                return DrawBackdropNode.drawBackdropLayer$lambda$0(drawBackdropNode, (ep1) obj);
            case 3:
                return DrawBackdropNode.draw$lambda$0$0(drawBackdropNode, (ep1) obj);
            default:
                return DrawBackdropNode.recordBackdropBlock$lambda$0$0(drawBackdropNode, (ep1) obj);
        }
    }
}
