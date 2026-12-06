package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class v00 implements b76 {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public v00(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        d76 d76Var = j2 == 0 ? d76.c : new d76(0L, j2);
        this.c = new a76(d76Var, d76Var);
    }

    @Override // defpackage.b76
    public final boolean e() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.b76
    public final a76 h(long j) {
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                w00 w00Var = (w00) obj;
                a76 a76VarB = w00Var.g[0].b(j);
                while (true) {
                    lk0[] lk0VarArr = w00Var.g;
                    if (i >= lk0VarArr.length) {
                        return a76VarB;
                    }
                    a76 a76VarB2 = lk0VarArr[i].b(j);
                    if (a76VarB2.a.b < a76VarB.a.b) {
                        a76VarB = a76VarB2;
                    }
                    i++;
                }
                break;
            case 1:
                b72 b72Var = (b72) obj;
                l5.k(b72Var.k);
                m71 m71Var = b72Var.k;
                long[] jArr = (long[]) m71Var.m;
                long[] jArr2 = (long[]) m71Var.n;
                int iF = nl7.f(jArr, nl7.k((((long) b72Var.e) * j) / 1000000, 0L, b72Var.j - 1), false);
                long j2 = iF == -1 ? 0L : jArr[iF];
                long j3 = iF != -1 ? jArr2[iF] : 0L;
                int i2 = b72Var.e;
                long j4 = (j2 * 1000000) / ((long) i2);
                long j5 = this.b;
                d76 d76Var = new d76(j4, j3 + j5);
                if (j4 == j || iF == jArr.length - 1) {
                    return new a76(d76Var, d76Var);
                }
                int i3 = iF + 1;
                return new a76(d76Var, new d76((jArr[i3] * 1000000) / ((long) i2), j5 + jArr2[i3]));
            default:
                return (a76) obj;
        }
    }

    @Override // defpackage.b76
    public final long i() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((b72) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v00(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ v00(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
