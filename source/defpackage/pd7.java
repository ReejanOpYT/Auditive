package defpackage;

import java.util.Arrays;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pd7 implements n90 {
    public static final String q;
    public static final String r;
    public static final hs6 s;
    public final int i;
    public final String m;
    public final int n;
    public final pc2[] o;
    public int p;

    static {
        int i = nl7.a;
        q = Integer.toString(0, 36);
        r = Integer.toString(1, 36);
        s = new hs6((byte) 11);
    }

    public pd7(String str, pc2... pc2VarArr) {
        l5.f(pc2VarArr.length > 0);
        this.m = str;
        this.o = pc2VarArr;
        this.i = pc2VarArr.length;
        int iG = zb4.g(pc2VarArr[0].w);
        this.n = iG == -1 ? zb4.g(pc2VarArr[0].v) : iG;
        String str2 = pc2VarArr[0].n;
        str2 = (str2 == null || str2.equals("und")) ? VideoStream.RESOLUTION_UNKNOWN : str2;
        int i = pc2VarArr[0].p | 16384;
        for (int i2 = 1; i2 < pc2VarArr.length; i2++) {
            String str3 = pc2VarArr[i2].n;
            if (!str2.equals((str3 == null || str3.equals("und")) ? VideoStream.RESOLUTION_UNKNOWN : str3)) {
                b(i2, "languages", pc2VarArr[0].n, pc2VarArr[i2].n);
                return;
            } else {
                if (i != (pc2VarArr[i2].p | 16384)) {
                    b(i2, "role flags", Integer.toBinaryString(pc2VarArr[0].p), Integer.toBinaryString(pc2VarArr[i2].p));
                    return;
                }
            }
        }
    }

    public static void b(int i, String str, String str2, String str3) {
        StringBuilder sbU = g21.u("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbU.append(str3);
        sbU.append("' (track ");
        sbU.append(i);
        sbU.append(")");
        dr7.m("TrackGroup", VideoStream.RESOLUTION_UNKNOWN, new IllegalStateException(sbU.toString()));
    }

    public final int a(pc2 pc2Var) {
        int i = 0;
        while (true) {
            pc2[] pc2VarArr = this.o;
            if (i >= pc2VarArr.length) {
                return -1;
            }
            if (pc2Var == pc2VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pd7.class == obj.getClass()) {
            pd7 pd7Var = (pd7) obj;
            if (this.m.equals(pd7Var.m) && Arrays.equals(this.o, pd7Var.o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int iD = gn4.d(527, 31, this.m) + Arrays.hashCode(this.o);
        this.p = iD;
        return iD;
    }
}
