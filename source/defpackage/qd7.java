package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qd7 implements n90 {
    public static final qd7 o = new qd7(new pd7[0]);
    public static final String p;
    public final int i;
    public final rt5 m;
    public int n;

    static {
        int i = nl7.a;
        p = Integer.toString(0, 36);
    }

    public qd7(pd7... pd7VarArr) {
        rt5 rt5VarL = m23.l(pd7VarArr);
        this.m = rt5VarL;
        this.i = pd7VarArr.length;
        int i = 0;
        while (i < rt5VarL.o) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < rt5VarL.o; i3++) {
                if (((pd7) rt5VarL.get(i)).equals(rt5VarL.get(i3))) {
                    dr7.m("TrackGroupArray", VideoStream.RESOLUTION_UNKNOWN, new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final pd7 a(int i) {
        return (pd7) this.m.get(i);
    }

    public final int b(pd7 pd7Var) {
        int iIndexOf = this.m.indexOf(pd7Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qd7.class != obj.getClass()) {
            return false;
        }
        qd7 qd7Var = (qd7) obj;
        return this.i == qd7Var.i && this.m.equals(qd7Var.m);
    }

    public final int hashCode() {
        int i = this.n;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.m.hashCode();
        this.n = iHashCode;
        return iHashCode;
    }
}
