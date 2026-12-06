package defpackage;

import android.content.ClipData;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.ScrollCaptureTarget;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yw0 implements zw0, bx0 {
    public final /* synthetic */ byte a;
    public final Object b;

    public yw0() {
        this.a = (byte) 2;
        this.b = jm6.k(Boolean.FALSE);
    }

    @Override // defpackage.bx0
    public ClipData a() {
        return ((ContentInfo) this.b).getClip();
    }

    @Override // defpackage.zw0
    public void b(Uri uri) {
        ((ContentInfo.Builder) this.b).setLinkUri(uri);
    }

    @Override // defpackage.zw0
    public cx0 build() {
        return new cx0(new yw0(((ContentInfo.Builder) this.b).build()));
    }

    @Override // defpackage.zw0
    public void c(int i) {
        ((ContentInfo.Builder) this.b).setFlags(i);
    }

    @Override // defpackage.bx0
    public int d() {
        return ((ContentInfo) this.b).getFlags();
    }

    @Override // defpackage.bx0
    public ContentInfo e() {
        return (ContentInfo) this.b;
    }

    @Override // defpackage.bx0
    public int f() {
        return ((ContentInfo) this.b).getSource();
    }

    public void g(ae aeVar, n96 n96Var, lz0 lz0Var, Consumer consumer) {
        qm4 qm4Var = new qm4(new c46[16]);
        bc1.M(n96Var.a(), 0, new b46(1, qm4Var, qm4.class, "add", "add(Ljava/lang/Object;)Z", 8, (byte) 0));
        Arrays.sort(qm4Var.i, 0, qm4Var.n, kh7.m(new b26((byte) 22), new b26((byte) 23)));
        int i = qm4Var.n;
        c46 c46Var = (c46) (i == 0 ? null : qm4Var.i[i - 1]);
        if (c46Var == null) {
            return;
        }
        g83 g83Var = c46Var.c;
        qs0 qs0Var = new qs0(c46Var.a, g83Var, oe.b(lz0Var), this, aeVar);
        kt4 kt4Var = c46Var.d;
        tr5 tr5VarP = y91.y(kt4Var).P(kt4Var, true);
        long jC = g83Var.c();
        ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(aeVar, y81.S(bc1.I(tr5VarP)), new Point((int) (jC >> 32), (int) (jC & 4294967295L)), qs0Var);
        scrollCaptureTarget.setScrollBounds(y81.S(g83Var));
        consumer.accept(scrollCaptureTarget);
    }

    @Override // defpackage.zw0
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.b).setExtras(bundle);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "ContentInfoCompat{" + ((ContentInfo) this.b) + "}";
            default:
                return super.toString();
        }
    }

    public yw0(ContentInfo contentInfo) {
        this.a = (byte) 1;
        contentInfo.getClass();
        this.b = contentInfo;
    }

    public yw0(ClipData clipData, int i) {
        this.a = (byte) 0;
        this.b = qe.a(clipData, i);
    }
}
