package defpackage;

import java.util.Collections;
import java.util.List;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e54 implements n90 {
    public static final e54 r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final gc2 y;
    public final String i;
    public final y44 m;
    public final x44 n;
    public final l54 o;
    public final t44 p;
    public final z44 q;

    static {
        r44 r44Var = new r44();
        j23 j23Var = m23.m;
        rt5 rt5Var = rt5.p;
        List list = Collections.EMPTY_LIST;
        j23 j23Var2 = m23.m;
        rt5 rt5Var2 = rt5.p;
        r = new e54(VideoStream.RESOLUTION_UNKNOWN, new t44(r44Var), null, new x44(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), l54.T, z44.n);
        int i = nl7.a;
        s = Integer.toString(0, 36);
        t = Integer.toString(1, 36);
        u = Integer.toString(2, 36);
        v = Integer.toString(3, 36);
        w = Integer.toString(4, 36);
        x = Integer.toString(5, 36);
        y = new gc2((byte) 23);
    }

    public e54(String str, t44 t44Var, y44 y44Var, x44 x44Var, l54 l54Var, z44 z44Var) {
        this.i = str;
        this.m = y44Var;
        this.n = x44Var;
        this.o = l54Var;
        this.p = t44Var;
        this.q = z44Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e54)) {
            return false;
        }
        e54 e54Var = (e54) obj;
        return nl7.a(this.i, e54Var.i) && this.p.equals(e54Var.p) && nl7.a(this.m, e54Var.m) && nl7.a(this.n, e54Var.n) && nl7.a(this.o, e54Var.o) && nl7.a(this.q, e54Var.q);
    }

    public final int hashCode() {
        int iHashCode = this.i.hashCode() * 31;
        y44 y44Var = this.m;
        return this.q.hashCode() + ((this.o.hashCode() + ((this.p.hashCode() + ((this.n.hashCode() + ((iHashCode + (y44Var != null ? y44Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
