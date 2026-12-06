package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zi6 extends p80 {
    public dx6 a;
    public long b = 9205357640488583168L;

    @Override // defpackage.p80
    public final void a(float f, long j, h25 h25Var) {
        dx6 dx6Var = this.a;
        if (dx6Var == null || !en6.a(this.b, j)) {
            if (en6.e(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                dx6Var = null;
            } else {
                dx6Var = this.a;
                if (dx6Var == null) {
                    dx6Var = new dx6((byte) 7, false);
                    this.a = dx6Var;
                }
                dx6Var.m = b(j);
                this.a = dx6Var;
                this.b = j;
            }
        }
        pg pgVar = (pg) h25Var;
        Paint paint = pgVar.a;
        long jA = iv7.a.a(paint);
        long j2 = vn0.b;
        if (!hi7.a(jA, j2)) {
            pgVar.e(j2);
        }
        if (!ua3.m(pgVar.c, dx6Var != null ? (Shader) dx6Var.m : null)) {
            pgVar.i(dx6Var != null ? (Shader) dx6Var.m : null);
        }
        if (paint.getAlpha() / 255.0f == f) {
            return;
        }
        pgVar.c(f);
    }

    public abstract Shader b(long j);
}
