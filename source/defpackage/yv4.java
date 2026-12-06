package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yv4 implements jw, uq, sv4, zm7 {
    public static final byte[] o = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};
    public static final byte[] p = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    public int i;
    public int m;
    public Object n;

    public yv4(int i, int i2, mr1 mr1Var) {
        this.i = i;
        this.m = i2;
        this.n = new je7(new p72(i, i2, mr1Var));
    }

    public static void n(ByteBuffer byteBuffer, long j, int i, int i2, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        long j2 = i2;
        pd1.q("out of range: %s", j2, (j2 >> 8) == 0);
        byteBuffer.put((byte) j2);
    }

    @Override // defpackage.uq
    public void B(Object obj, gg2 gg2Var) {
        ((uq) this.n).B(obj, gg2Var);
    }

    @Override // defpackage.jw
    public int b() {
        return this.i;
    }

    @Override // defpackage.uq
    public void d(int i, Object obj) {
        ((uq) this.n).d(i + (this.m == 0 ? this.i : 0), obj);
    }

    @Override // defpackage.uq
    public void e(Object obj) {
        this.m++;
        ((uq) this.n).e(obj);
    }

    @Override // defpackage.uq
    public void f() {
        ((uq) this.n).f();
    }

    @Override // defpackage.uq
    public void g(int i, int i2, int i3) {
        int i4 = this.m == 0 ? this.i : 0;
        ((uq) this.n).g(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.uq
    public void h(int i, int i2) {
        ((uq) this.n).h(i + (this.m == 0 ? this.i : 0), i2);
    }

    @Override // defpackage.xm7
    public ol i(long j, ol olVar, ol olVar2, ol olVar3) {
        return ((je7) this.n).i(j, olVar, olVar2, olVar3);
    }

    @Override // defpackage.sv4
    public int j(int i) {
        int iJ = ((sv4) this.n).j(i);
        if (i >= 0 && i <= this.m) {
            vl7.c(iJ, this.i, i);
        }
        return iJ;
    }

    @Override // defpackage.jw
    public int k() {
        return this.m;
    }

    @Override // defpackage.jw
    public int l() {
        int i = this.i;
        return i == -1 ? ((y35) this.n).x() : i;
    }

    @Override // defpackage.sv4
    public int m(int i) {
        int iM = ((sv4) this.n).m(i);
        if (i >= 0 && i <= this.i) {
            vl7.b(iM, this.m, i);
        }
        return iM;
    }

    @Override // defpackage.uq
    public void p() {
        if (this.m <= 0) {
            gt0.a("OffsetApplier up called with no corresponding down");
        }
        this.m--;
        ((uq) this.n).p();
    }

    @Override // defpackage.zm7
    public int r() {
        return this.m;
    }

    @Override // defpackage.uq
    public void v(int i, Object obj) {
        ((uq) this.n).v(i + (this.m == 0 ? this.i : 0), obj);
    }

    @Override // defpackage.uq
    public Object x() {
        return ((uq) this.n).x();
    }

    @Override // defpackage.zm7
    public int y() {
        return this.i;
    }

    @Override // defpackage.xm7
    public ol z(long j, ol olVar, ol olVar2, ol olVar3) {
        return ((je7) this.n).z(j, olVar, olVar2, olVar3);
    }

    public yv4(sv4 sv4Var, int i, int i2) {
        this.n = sv4Var;
        this.i = i;
        this.m = i2;
    }

    public yv4() {
        this.n = new yv4[256];
        this.i = 0;
        this.m = 0;
    }

    public /* synthetic */ yv4(Object obj, int i, int i2) {
        this.i = i;
        this.m = i2;
        this.n = obj;
    }
}
