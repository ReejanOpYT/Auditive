package defpackage;

import io.ktor.http.URLProtocol;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ky2 {
    public final ji7 a = new ji7();
    public rx2 b = rx2.b;
    public final xp2 c = new xp2((byte) 4);
    public Object d = lt1.a;
    public px6 e = tl6.i();
    public final ku0 f = fu4.F(true);

    public final void a(jh7 jh7Var) {
        ku0 ku0Var = this.f;
        if (jh7Var != null) {
            ku0Var.e(nv5.a, jh7Var);
            return;
        }
        pw pwVar = nv5.a;
        pwVar.getClass();
        ku0Var.c().remove(pwVar);
    }

    public final void b(qz2 qz2Var) {
        ((Map) this.f.b(yw2.a, new bm2((byte) 7))).put(pz2.a, qz2Var);
    }

    public final void c(rx2 rx2Var) {
        rx2Var.getClass();
        this.b = rx2Var;
    }

    public final void d(ky2 ky2Var) {
        ky2Var.getClass();
        this.b = ky2Var.b;
        this.d = ky2Var.d;
        ku0 ku0Var = ky2Var.f;
        a((jh7) ku0Var.d(nv5.a));
        ji7 ji7Var = ky2Var.a;
        URLProtocol uRLProtocol = ji7Var.d;
        ji7 ji7Var2 = this.a;
        ji7Var2.d = uRLProtocol;
        String str = ji7Var.a;
        str.getClass();
        ji7Var2.a = str;
        ji7Var2.e(ji7Var.c);
        List list = ji7Var.h;
        list.getClass();
        ji7Var2.h = list;
        ji7Var2.e = ji7Var.e;
        ji7Var2.f = ji7Var.f;
        k35 k35Var = new k35((byte) 4);
        ek6.e(k35Var, ji7Var.i);
        ji7Var2.i = k35Var;
        ji7Var2.j = new dx6((Object) k35Var, (byte) 9);
        String str2 = ji7Var.g;
        str2.getClass();
        ji7Var2.g = str2;
        ji7Var2.b = ji7Var.b;
        List list2 = ji7Var2.h;
        list2.getClass();
        ji7Var2.h = list2;
        ek6.e(this.c, ky2Var.c);
        vx4.q0(this.f, ku0Var);
    }
}
