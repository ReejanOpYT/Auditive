package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hv6 {
    public ae7 b;
    public l02 c;
    public bw4 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final zv4 a = new zv4();
    public pb4 j = new pb4((byte) 23, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(y35 y35Var) {
        byte[] bArr = y35Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            y35Var.G(4);
            y35Var.A();
        }
        int iJ = ob1.J(i, y35Var);
        y35Var.F(0);
        return iJ;
    }

    public abstract boolean c(y35 y35Var, long j, pb4 pb4Var);

    public void d(boolean z) {
        if (z) {
            this.j = new pb4((byte) 23, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
