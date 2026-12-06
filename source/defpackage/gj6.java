package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gj6 implements jr1 {
    public final int i;

    public gj6() {
        new Path();
        Paint paint = new Paint();
        Paint paint2 = new Paint();
        this.i = qo0.i(-16777216, 68);
        qo0.i(-16777216, 20);
        qo0.i(-16777216, 0);
        paint2.setColor(this.i);
        paint.setColor(0);
        Paint paint3 = new Paint(4);
        paint3.setStyle(Paint.Style.FILL);
        new Paint(paint3);
    }

    @Override // defpackage.jr1
    public int a(Context context, boolean z) {
        return 0;
    }

    @Override // defpackage.jr1
    public int b(Context context) {
        return this.i;
    }

    public boolean c(int i) {
        return (this.i & i) == i;
    }

    public boolean d() {
        return !(!c(32) || c(64) || c(Token.CASE)) || c(64);
    }

    public boolean e() {
        return d() || c(Token.CASE);
    }

    public gj6(h94 h94Var) {
        this.i = h94Var.p;
    }
}
