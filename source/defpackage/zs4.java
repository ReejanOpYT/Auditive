package defpackage;

import com.auditive.app.playback.PlayableTrack;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zs4 extends ep7 {
    public final us4 b;
    public final zk4 c;
    public final iu6 d;
    public final rp5 e;
    public rt6 f;

    public zs4(us4 us4Var, zk4 zk4Var) {
        us4Var.getClass();
        zk4Var.getClass();
        this.b = us4Var;
        this.c = zk4Var;
        iu6 iu6VarF = ua3.f(new xs4(true, false, pt1.i, null, false, false));
        this.d = iu6VarF;
        this.e = vf1.l(iu6VarF);
        g(false);
    }

    public static PlayableTrack i(kw7 kw7Var) {
        String str = kw7Var.b;
        String str2 = kw7Var.c;
        String str3 = kw7Var.d;
        String str4 = kw7Var.e;
        String str5 = kw7Var.a;
        Long lValueOf = null;
        String str6 = !wv6.f0(str5) ? str5 : null;
        Integer num = kw7Var.f;
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                lValueOf = Long.valueOf(((long) num.intValue()) * 1000);
            }
        }
        return new PlayableTrack(str, str2, str3, str4, str6, (String) null, (String) null, (String) null, lValueOf, 224, (DefaultConstructorMarker) null);
    }

    public final void e() {
        Object value;
        iu6 iu6Var = this.d;
        xs4 xs4Var = (xs4) iu6Var.getValue();
        rt6 rt6Var = this.f;
        if ((rt6Var != null && rt6Var.c()) || xs4Var.c.isEmpty() || xs4Var.f) {
            return;
        }
        do {
            value = iu6Var.getValue();
        } while (!iu6Var.c(value, xs4.a((xs4) value, false, true, null, null, false, false, 53)));
        this.f = ua3.Y(fu4.Y(this), null, null, new ys4(this, null, (byte) 0), 3);
    }

    public final void f(int i) {
        List list = ((xs4) this.d.getValue()).c;
        if (list.isEmpty() || i < 0 || i >= list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList(pn0.S(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(i((kw7) it.next()));
        }
        zk4.t0(this.c, arrayList, i, "New Releases", false, 24);
    }

    public final void g(boolean z) {
        rt6 rt6Var = this.f;
        cy0 cy0Var = null;
        if (rt6Var != null) {
            rt6Var.e(null);
        }
        while (true) {
            iu6 iu6Var = this.d;
            Object value = iu6Var.getValue();
            xs4 xs4Var = (xs4) value;
            boolean z2 = z;
            if (iu6Var.c(value, xs4.a(xs4Var, xs4Var.c.isEmpty(), false, null, null, z2, false, 4))) {
                this.f = ua3.Y(fu4.Y(this), null, null, new ys4(this, cy0Var, (byte) 1), 3);
                return;
            }
            z = z2;
        }
    }

    public final void h() {
        List list = ((xs4) this.d.getValue()).c;
        if (list.isEmpty()) {
            return;
        }
        List listU0 = on0.U0(list);
        Collections.shuffle(listU0);
        ArrayList arrayList = new ArrayList(pn0.S(listU0, 10));
        Iterator it = ((ArrayList) listU0).iterator();
        while (it.hasNext()) {
            arrayList.add(i((kw7) it.next()));
        }
        zk4.t0(this.c, arrayList, 0, "New Releases", false, 24);
    }
}
