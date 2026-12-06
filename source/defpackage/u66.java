package defpackage;

import com.auditive.app.playback.PlayableTrack;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u66 extends ep7 {
    public final n56 b;
    public final i56 c;
    public final zk4 d;
    public final iu6 e;
    public final rp5 f;
    public rt6 g;
    public rt6 h;
    public rt6 i;
    public String j;

    public u66(n56 n56Var, i56 i56Var, zk4 zk4Var) {
        n56Var.getClass();
        i56Var.getClass();
        zk4Var.getClass();
        this.b = n56Var;
        this.c = i56Var;
        this.d = zk4Var;
        g66 g66Var = g66.i;
        h66 h66Var = h66.i;
        pt1 pt1Var = pt1.i;
        iu6 iu6VarF = ua3.f(new i66(VideoStream.RESOLUTION_UNKNOWN, h66Var, g66Var, pt1Var, pt1Var, pt1Var, false));
        this.e = iu6VarF;
        this.f = vf1.l(iu6VarF);
        this.j = VideoStream.RESOLUTION_UNKNOWN;
        ua3.Y(fu4.Y(this), null, null, new sz5((Object) this, (cy0) null, (byte) 1), 3);
    }

    public final void e(String str) {
        iu6 iu6Var;
        Object value;
        str.getClass();
        String string = wv6.I0(str).toString();
        if (wv6.f0(string)) {
            return;
        }
        rt6 rt6Var = this.g;
        if (rt6Var != null) {
            rt6Var.e(null);
        }
        rt6 rt6Var2 = this.h;
        if (rt6Var2 != null) {
            rt6Var2.e(null);
        }
        this.c.a(string);
        do {
            iu6Var = this.e;
            value = iu6Var.getValue();
        } while (!iu6Var.c(value, i66.a((i66) value, string, null, null, null, null, null, false, 62)));
        j(string, true);
    }

    public final void f(o56 o56Var) {
        o56Var.getClass();
        h66 h66Var = ((i66) this.e.getValue()).b;
        int iOrdinal = h66Var.ordinal();
        if (iOrdinal == 0) {
            String str = o56Var.a;
            String str2 = o56Var.b;
            if (str2 == null) {
                str2 = VideoStream.RESOLUTION_UNKNOWN;
            }
            this.d.r0(new PlayableTrack(str, str2, o56Var.f, o56Var.e, o56Var.g, (String) null, (String) null, (String) null, (Long) null, 480, (DefaultConstructorMarker) null), "Search");
            return;
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            ua3.Y(fu4.Y(this), null, null, new ty5((Object) this, (Object) o56Var, (Object) h66Var, (cy0) null, (byte) 1), 3);
        } else {
            if (iOrdinal == 3 || iOrdinal == 4) {
                return;
            }
            ed0.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object g(String str, boolean z, dy0 dy0Var) throws Exception {
        t66 t66Var;
        h66 h66Var;
        Object value;
        Exception e;
        Object value2;
        Object value3;
        String str2 = str;
        if (dy0Var instanceof t66) {
            t66Var = (t66) dy0Var;
            int i = t66Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                t66Var.p = i - Integer.MIN_VALUE;
            } else {
                t66Var = new t66(this, dy0Var);
            }
        } else {
            t66Var = new t66(this, dy0Var);
        }
        Object objB = t66Var.n;
        int i2 = t66Var.p;
        g66 g66Var = g66.n;
        iu6 iu6Var = this.e;
        if (i2 == 0) {
            mt.R(objB);
            h66Var = ((i66) iu6Var.getValue()).b;
            this.j = str2;
            do {
                value = iu6Var.getValue();
            } while (!iu6Var.c(value, i66.a((i66) value, null, null, g66.m, null, null, null, false, Token.EXPORT)));
            if (z) {
                this.c.a(str2);
            }
            try {
                n56 n56Var = this.b;
                t66Var.i = str2;
                t66Var.m = h66Var;
                t66Var.p = 1;
                objB = n56Var.b(h66Var, str2, t66Var);
                vz0 vz0Var = vz0.i;
                if (objB == vz0Var) {
                    return vz0Var;
                }
            } catch (Exception e2) {
                e = e2;
                if (!(e instanceof CancellationException)) {
                    throw e;
                }
                if (ua3.m(this.j, str2) && ua3.m(wv6.I0(((i66) iu6Var.getValue()).a).toString(), wv6.I0(str2).toString()) && ((i66) iu6Var.getValue()).b == h66Var) {
                    do {
                        value2 = iu6Var.getValue();
                    } while (!iu6Var.c(value2, i66.a((i66) value2, null, null, g66Var, pt1.i, null, null, false, Token.HOOK)));
                }
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h66 h66Var2 = t66Var.m;
            String str3 = t66Var.i;
            try {
                mt.R(objB);
                h66Var = h66Var2;
                str2 = str3;
            } catch (Exception e3) {
                e = e3;
                h66Var = h66Var2;
                str2 = str3;
                if (!(e instanceof CancellationException)) {
                    throw e;
                }
                if (ua3.m(this.j, str2)) {
                    do {
                        value2 = iu6Var.getValue();
                    } while (!iu6Var.c(value2, i66.a((i66) value2, null, null, g66Var, pt1.i, null, null, false, Token.HOOK)));
                }
            }
        }
        List list = (List) objB;
        if (ua3.m(this.j, str2) && ua3.m(wv6.I0(((i66) iu6Var.getValue()).a).toString(), wv6.I0(str2).toString()) && ((i66) iu6Var.getValue()).b == h66Var) {
            do {
                value3 = iu6Var.getValue();
            } while (!iu6Var.c(value3, i66.a((i66) value3, null, null, list.isEmpty() ? g66Var : g66.o, list, null, null, false, Token.HOOK)));
        }
        return Unit.a;
    }

    public final void h() {
        String str = ((i66) this.e.getValue()).a;
        if (wv6.f0(str)) {
            return;
        }
        e(str);
    }

    public final void i(String str) {
        iu6 iu6Var;
        String str2;
        Object value;
        g66 g66Var;
        pt1 pt1Var;
        str.getClass();
        while (true) {
            iu6Var = this.e;
            Object value2 = iu6Var.getValue();
            str2 = str;
            if (iu6Var.c(value2, i66.a((i66) value2, str2, null, null, null, null, null, !wv6.f0(str), 62))) {
                break;
            } else {
                str = str2;
            }
        }
        rt6 rt6Var = this.g;
        cy0 cy0Var = null;
        if (rt6Var != null) {
            rt6Var.e(null);
        }
        rt6 rt6Var2 = this.h;
        if (rt6Var2 != null) {
            rt6Var2.e(null);
        }
        if (!wv6.f0(str2)) {
            this.h = ua3.Y(fu4.Y(this), null, null, new x6(this, str2, cy0Var, (byte) 19), 3);
            this.g = ua3.Y(fu4.Y(this), null, null, new tt4(this, str2, cy0Var, (byte) 15), 3);
            return;
        }
        rt6 rt6Var3 = this.i;
        if (rt6Var3 != null) {
            rt6Var3.e(null);
        }
        do {
            value = iu6Var.getValue();
            g66Var = g66.i;
            pt1Var = pt1.i;
        } while (!iu6Var.c(value, i66.a((i66) value, null, null, g66Var, pt1Var, pt1Var, null, false, 35)));
    }

    public final void j(String str, boolean z) {
        rt6 rt6Var = this.i;
        cy0 cy0Var = null;
        if (rt6Var != null) {
            rt6Var.e(null);
        }
        this.i = ua3.Y(fu4.Y(this), null, null, new ot2((byte) 4, cy0Var, this, str, z), 3);
    }
}
