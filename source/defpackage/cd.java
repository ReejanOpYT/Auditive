package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cd implements re0 {
    public Canvas a = dd.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.re0
    public final void a(long j, long j2, h25 h25Var) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), m35.u(h25Var));
    }

    @Override // defpackage.re0
    public final void b(float f, float f2, float f3, float f4, float f5, float f6, h25 h25Var) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, m35.u(h25Var));
    }

    @Override // defpackage.re0
    public final void c(n45 n45Var, h25 h25Var) {
        Canvas canvas = this.a;
        if (n45Var instanceof wg) {
            canvas.drawPath(((wg) n45Var).a, m35.u(h25Var));
        } else {
            ed0.h("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.re0
    public final void d(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.re0
    public final void e(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.re0
    public final void f(ag agVar, long j, long j2, long j3, long j4, h25 h25Var) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapD = u14.d(agVar);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        int i3 = (int) (j3 >> 32);
        rect2.left = i3;
        int i4 = (int) (j3 & 4294967295L);
        rect2.top = i4;
        rect2.right = i3 + ((int) (j4 >> 32));
        rect2.bottom = i4 + ((int) (j4 & 4294967295L));
        canvas.drawBitmap(bitmapD, rect, rect2, m35.u(h25Var));
    }

    @Override // defpackage.re0
    public final void g(ag agVar, h25 h25Var) {
        this.a.drawBitmap(u14.d(agVar), Float.intBitsToFloat(0), Float.intBitsToFloat(0), m35.u(h25Var));
    }

    @Override // defpackage.re0
    public final void h() {
        this.a.save();
    }

    @Override // defpackage.re0
    public final void i(float f, float f2, float f3, float f4, float f5, float f6, h25 h25Var) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, m35.u(h25Var));
    }

    @Override // defpackage.re0
    public final void j() {
        this.a.disableZ();
    }

    @Override // defpackage.re0
    public final void k(n45 n45Var) {
        Canvas canvas = this.a;
        if (n45Var instanceof wg) {
            canvas.clipPath(((wg) n45Var).a, Region.Op.INTERSECT);
        } else {
            ed0.h("Unable to obtain android.graphics.Path");
        }
    }

    @Override // defpackage.re0
    public final void l(float[] fArr) {
        if (mt.M(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        fu4.e0(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // defpackage.re0
    public final void m(tr5 tr5Var, h25 h25Var) {
        this.a.saveLayer(tr5Var.a, tr5Var.b, tr5Var.c, tr5Var.d, m35.u(h25Var), 31);
    }

    @Override // defpackage.re0
    public final void n(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.re0
    public final void o(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.re0
    public final void p() {
        this.a.restore();
    }

    @Override // defpackage.re0
    public final void q(float f, long j, h25 h25Var) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, m35.u(h25Var));
    }

    @Override // defpackage.re0
    public final void s(float f, float f2, float f3, float f4, h25 h25Var) {
        this.a.drawRect(f, f2, f3, f4, m35.u(h25Var));
    }

    @Override // defpackage.re0
    public final void t() {
        this.a.enableZ();
    }
}
