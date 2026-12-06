package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jr2 implements Comparable {
    public final String i;
    public final ir2 m;
    public final long n;
    public final int o;
    public final long p;
    public final sp1 q;
    public final String r;
    public final String s;
    public final long t;
    public final long u;
    public final boolean v;

    public jr2(String str, ir2 ir2Var, long j, int i, long j2, sp1 sp1Var, String str2, String str3, long j3, long j4, boolean z) {
        this.i = str;
        this.m = ir2Var;
        this.n = j;
        this.o = i;
        this.p = j2;
        this.q = sp1Var;
        this.r = str2;
        this.s = str3;
        this.t = j3;
        this.u = j4;
        this.v = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long jLongValue = l.longValue();
        long j = this.p;
        if (j > jLongValue) {
            return 1;
        }
        return j < l.longValue() ? -1 : 0;
    }
}
