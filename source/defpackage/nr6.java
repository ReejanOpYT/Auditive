package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nr6 implements px {
    public int b;
    public float c;
    public float d;
    public nx e;
    public nx f;
    public nx g;
    public nx h;
    public boolean i;
    public mr6 j;
    public ByteBuffer k;
    public ShortBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    @Override // defpackage.px
    public final boolean c() {
        if (this.f.a != -1) {
            return Math.abs(this.c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f.a != this.e.a;
        }
        return false;
    }

    @Override // defpackage.px
    public final boolean d() {
        if (!this.p) {
            return false;
        }
        mr6 mr6Var = this.j;
        return mr6Var == null || (mr6Var.m * mr6Var.b) * 2 == 0;
    }

    @Override // defpackage.px
    public final ByteBuffer e() {
        mr6 mr6Var = this.j;
        if (mr6Var != null) {
            int i = mr6Var.b;
            int i2 = mr6Var.m * i * 2;
            if (i2 > 0) {
                if (this.k.capacity() < i2) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
                    this.k = byteBufferOrder;
                    this.l = byteBufferOrder.asShortBuffer();
                } else {
                    this.k.clear();
                    this.l.clear();
                }
                ShortBuffer shortBuffer = this.l;
                int iMin = Math.min(shortBuffer.remaining() / i, mr6Var.m);
                int i3 = iMin * i;
                shortBuffer.put(mr6Var.l, 0, i3);
                int i4 = mr6Var.m - iMin;
                mr6Var.m = i4;
                short[] sArr = mr6Var.l;
                System.arraycopy(sArr, i3, sArr, 0, i4 * i);
                this.o += (long) i2;
                this.k.limit(i2);
                this.m = this.k;
            }
        }
        ByteBuffer byteBuffer = this.m;
        this.m = px.a;
        return byteBuffer;
    }

    @Override // defpackage.px
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            mr6 mr6Var = this.j;
            mr6Var.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i = mr6Var.b;
            int i2 = iRemaining2 / i;
            short[] sArrC = mr6Var.c(mr6Var.j, mr6Var.k, i2);
            mr6Var.j = sArrC;
            shortBufferAsShortBuffer.get(sArrC, mr6Var.k * i, ((i2 * i) * 2) / 2);
            mr6Var.k += i2;
            mr6Var.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // defpackage.px
    public final void flush() {
        if (c()) {
            nx nxVar = this.e;
            this.g = nxVar;
            nx nxVar2 = this.f;
            this.h = nxVar2;
            if (this.i) {
                this.j = new mr6(this.c, this.d, nxVar.a, nxVar.b, nxVar2.a);
            } else {
                mr6 mr6Var = this.j;
                if (mr6Var != null) {
                    mr6Var.k = 0;
                    mr6Var.m = 0;
                    mr6Var.o = 0;
                    mr6Var.p = 0;
                    mr6Var.q = 0;
                    mr6Var.r = 0;
                    mr6Var.s = 0;
                    mr6Var.t = 0;
                    mr6Var.u = 0;
                    mr6Var.v = 0;
                }
            }
        }
        this.m = px.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // defpackage.px
    public final nx g(nx nxVar) throws ox {
        if (nxVar.c != 2) {
            throw new ox(nxVar);
        }
        int i = this.b;
        if (i == -1) {
            i = nxVar.a;
        }
        this.e = nxVar;
        nx nxVar2 = new nx(i, nxVar.b, 2);
        this.f = nxVar2;
        this.i = true;
        return nxVar2;
    }

    @Override // defpackage.px
    public final void h() {
        mr6 mr6Var = this.j;
        if (mr6Var != null) {
            int i = mr6Var.k;
            float f = mr6Var.c;
            float f2 = mr6Var.d;
            int i2 = mr6Var.m + ((int) ((((i / (f / f2)) + mr6Var.o) / (mr6Var.e * f2)) + 0.5f));
            short[] sArr = mr6Var.j;
            int i3 = mr6Var.h * 2;
            mr6Var.j = mr6Var.c(sArr, i, i3 + i);
            int i4 = 0;
            while (true) {
                int i5 = mr6Var.b;
                if (i4 >= i3 * i5) {
                    break;
                }
                mr6Var.j[(i5 * i) + i4] = 0;
                i4++;
            }
            mr6Var.k = i3 + mr6Var.k;
            mr6Var.f();
            if (mr6Var.m > i2) {
                mr6Var.m = i2;
            }
            mr6Var.k = 0;
            mr6Var.r = 0;
            mr6Var.o = 0;
        }
        this.p = true;
    }

    @Override // defpackage.px
    public final void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        nx nxVar = nx.e;
        this.e = nxVar;
        this.f = nxVar;
        this.g = nxVar;
        this.h = nxVar;
        ByteBuffer byteBuffer = px.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
