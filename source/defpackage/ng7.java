package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ng7 {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(ae7 ae7Var, zd7 zd7Var) {
        if (this.c > 0) {
            ae7Var.a(this.d, this.e, this.f, this.g, zd7Var);
            this.c = 0;
        }
    }

    public final void b(ae7 ae7Var, long j, int i, int i2, int i3, zd7 zd7Var) {
        if (!(this.g <= i2 + i3)) {
            ed0.l("TrueHD chunk samples must be contiguous in the sample queue.");
            return;
        }
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(ae7Var, zd7Var);
            }
        }
    }

    public final void c(k02 k02Var) {
        if (this.b) {
            return;
        }
        int i = 0;
        byte[] bArr = this.a;
        k02Var.d(0, bArr, 10);
        k02Var.p();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i == 0) {
            return;
        }
        this.b = true;
    }
}
