package defpackage;

import android.content.Context;
import com.auditive.app.data.ytmusic.c;
import java.io.InputStream;
import java.util.Locale;
import java.util.Set;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cx7 extends ep7 {
    public final Context b;
    public final o63 c;
    public final oe5 d;
    public final gy7 e;
    public final c f;
    public final iu6 g;
    public final rp5 h;

    public cx7(Context context, o63 o63Var, oe5 oe5Var, gy7 gy7Var, c cVar) {
        o63Var.getClass();
        oe5Var.getClass();
        gy7Var.getClass();
        cVar.getClass();
        this.b = context;
        this.c = o63Var;
        this.d = oe5Var;
        this.e = gy7Var;
        this.f = cVar;
        r23 r23Var = r23.SEARCH;
        pt1 pt1Var = pt1.i;
        iu6 iu6VarF = ua3.f(new yv7(r23Var, VideoStream.RESOLUTION_UNKNOWN, VideoStream.RESOLUTION_UNKNOWN, false, pt1Var, pt1Var, false, false, VideoStream.RESOLUTION_UNKNOWN, null, false, wt1.i, false, null, null, 0, null, false));
        this.g = iu6VarF;
        this.h = vf1.l(iu6VarF);
        cy0 cy0Var = null;
        ua3.Y(fu4.Y(this), null, null, new yw7(this, cy0Var, (byte) 0), 3);
        ua3.Y(fu4.Y(this), null, null, new yw7(this, cy0Var, (byte) 1), 3);
        l("Top Hits 2024");
    }

    public final void e() {
        iu6 iu6Var;
        Object value;
        do {
            iu6Var = this.g;
            value = iu6Var.getValue();
        } while (!iu6Var.c(value, yv7.a((yv7) value, null, null, null, false, null, null, false, false, null, null, false, null, false, null, null, 0, null, false, 261631)));
    }

    public final void f(InputStream inputStream, String str, ad0 ad0Var) {
        String upperCase = wv6.A0('.', str, "File").toUpperCase(Locale.ROOT);
        upperCase.getClass();
        ua3.Y(fu4.Y(this), null, null, new d9(this, inputStream, ad0Var, upperCase, str, (cy0) null), 3);
    }

    public final void g(sf2 sf2Var) {
        Set set = ((yv7) this.g.getValue()).l;
        if (set.isEmpty()) {
            return;
        }
        ua3.Y(fu4.Y(this), null, null, new ax7(this, set, sf2Var, null), 3);
    }

    public final void h(boolean z) {
        iu6 iu6Var = this.g;
        if (((yv7) iu6Var.getValue()).h && !((yv7) iu6Var.getValue()).g) {
            if (z || ((yv7) iu6Var.getValue()).f.isEmpty()) {
                ua3.Y(fu4.Y(this), null, null, new yw7(this, null, (byte) 2), 3);
            }
        }
    }

    public final void i(String str) {
        str.getClass();
        ua3.Y(fu4.Y(this), null, null, new bx7(this, str, null, (byte) 0), 3);
    }

    public final void j(String str) {
        iu6 iu6Var;
        Object value;
        do {
            iu6Var = this.g;
            value = iu6Var.getValue();
        } while (!iu6Var.c(value, yv7.a((yv7) value, null, null, str, false, null, null, false, false, null, null, false, null, false, null, null, 0, null, false, 245755)));
    }

    public final void k(String str) {
        iu6 iu6Var;
        Object value;
        str.getClass();
        do {
            iu6Var = this.g;
            value = iu6Var.getValue();
        } while (!iu6Var.c(value, yv7.a((yv7) value, null, str, null, false, null, null, false, false, null, null, false, null, false, null, null, 0, null, false, 245757)));
    }

    public final void l(String str) {
        str.getClass();
        if (wv6.f0(str)) {
            return;
        }
        String string = wv6.I0(str).toString();
        this.c.getClass();
        String strI = o63.i(string);
        if (!dw6.K(strI, "PL", false) && !dw6.K(strI, "VL", false) && !dw6.K(strI, "RDCLAK", false)) {
            oe5.Companion.getClass();
            if (!ne5.a(strI) && !wv6.P(string, "list=", false)) {
                ua3.Y(fu4.Y(this), null, null, new bx7(this, string, null, (byte) 1), 3);
                return;
            }
        }
        i(strI);
    }

    public final void m(r23 r23Var) {
        iu6 iu6Var;
        Object value;
        do {
            iu6Var = this.g;
            value = iu6Var.getValue();
        } while (!iu6Var.c(value, yv7.a((yv7) value, r23Var, null, null, false, null, null, false, false, null, null, false, null, false, null, null, 0, null, false, 245758)));
        if (r23Var == r23.LIBRARY && ((yv7) iu6Var.getValue()).f.isEmpty() && !((yv7) iu6Var.getValue()).g) {
            h(false);
        }
    }

    public final void n(String str) {
        iu6 iu6Var;
        Object value;
        do {
            iu6Var = this.g;
            value = iu6Var.getValue();
        } while (!iu6Var.c(value, yv7.a((yv7) value, null, null, null, false, null, null, false, false, null, null, false, null, false, null, str, 0, null, false, 245759)));
    }

    public final void o(String str) {
        iu6 iu6Var;
        Object value;
        yv7 yv7Var;
        Set set;
        str.getClass();
        do {
            iu6Var = this.g;
            value = iu6Var.getValue();
            yv7Var = (yv7) value;
            set = yv7Var.l;
        } while (!iu6Var.c(value, yv7.a(yv7Var, null, null, null, false, null, null, false, false, null, null, false, set.contains(str) ? ic6.q(set, str) : ic6.v(set, str), false, null, null, 0, null, false, 260095)));
    }
}
