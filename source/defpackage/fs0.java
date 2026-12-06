package defpackage;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fs0 extends View.DragShadowBuilder {
    public final mc1 a;
    public final long b;
    public final sf2 c;

    public fs0(mc1 mc1Var, long j, sf2 sf2Var) {
        this.a = mc1Var;
        this.b = j;
        this.c = sf2Var;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        ef0 ef0Var = new ef0();
        Canvas canvas2 = dd.a;
        cd cdVar = new cd();
        cdVar.a = canvas;
        df0 df0Var = ef0Var.i;
        jc1 jc1Var = df0Var.a;
        th3 th3Var = df0Var.b;
        re0 re0Var = df0Var.c;
        long j = df0Var.d;
        df0Var.a = this.a;
        df0Var.b = th3.i;
        df0Var.c = cdVar;
        df0Var.d = this.b;
        cdVar.h();
        this.c.invoke(ef0Var);
        cdVar.p();
        df0Var.a = jc1Var;
        df0Var.b = th3Var;
        df0Var.c = re0Var;
        df0Var.d = j;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j = this.b;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        mc1 mc1Var = this.a;
        point.set(mc1Var.mo10roundToPx0680j_4(fIntBitsToFloat / mc1Var.getDensity()), mc1Var.mo10roundToPx0680j_4(Float.intBitsToFloat((int) (j & 4294967295L)) / mc1Var.getDensity()));
        point2.set(point.x / 2, point.y / 2);
    }
}
