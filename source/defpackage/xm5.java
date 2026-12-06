package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xm5 {
    public final /* synthetic */ byte a;
    public final ga7 b;
    public final y35 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public xm5(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ga7(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new y35();
                break;
            default:
                this.b = new ga7(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new y35();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static long c(y35 y35Var) {
        int i = y35Var.b;
        if (y35Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        y35Var.e(0, bArr, 9);
        y35Var.F(i);
        byte b = bArr[0];
        if ((b & 196) != 68) {
            return -9223372036854775807L;
        }
        byte b2 = bArr[2];
        if ((b2 & 4) != 4) {
            return -9223372036854775807L;
        }
        byte b3 = bArr[4];
        if ((b3 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return -9223372036854775807L;
        }
        long j = b;
        long j2 = b2;
        return ((j2 & 3) << 13) | ((((long) bArr[1]) & 255) << 20) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | (((j2 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b3) & 248) >> 3);
    }

    public final void a(k02 k02Var) {
        byte b = this.a;
        y35 y35Var = this.c;
        switch (b) {
            case 0:
                byte[] bArr = nl7.f;
                y35Var.D(bArr.length, bArr);
                this.d = true;
                k02Var.p();
                break;
            default:
                byte[] bArr2 = nl7.f;
                y35Var.D(bArr2.length, bArr2);
                this.d = true;
                k02Var.p();
                break;
        }
    }
}
