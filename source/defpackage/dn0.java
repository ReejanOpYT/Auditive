package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dn0 extends gn0 {
    public final byte[] c;
    public int d;
    public int e;
    public int f;
    public final int g;
    public int h;
    public int i = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;

    public dn0(byte[] bArr, int i, int i2, boolean z) {
        this.c = bArr;
        this.d = i2 + i;
        this.f = i;
        this.g = i;
    }

    @Override // defpackage.gn0
    public final int A() {
        return F();
    }

    @Override // defpackage.gn0
    public final long B() {
        return H();
    }

    public final int C() throws hb3 {
        int i = this.f;
        if (this.d - i < 4) {
            throw hb3.g();
        }
        this.f = i + 4;
        byte[] bArr = this.c;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long D() throws hb3 {
        int i = this.f;
        if (this.d - i < 8) {
            throw hb3.g();
        }
        this.f = i + 8;
        byte[] bArr = this.c;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public final int E() {
        return G();
    }

    public final int F() {
        return G();
    }

    public final int G() {
        int i;
        int i2 = this.f;
        int i3 = this.d;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.c;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.f = i5;
                return i;
            }
        }
        return (int) I();
    }

    public final long H() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.f;
        int i2 = this.d;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.c;
            byte b = bArr[i];
            if (b >= 0) {
                this.f = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (((long) bArr[i8]) << 28);
                            if (j6 >= 0) {
                                j2 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                if (j7 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (((long) bArr[i8]) << 42);
                                    if (j6 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (((long) bArr[i4]) << 49);
                                        if (j7 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            j6 = j7 ^ (((long) bArr[i8]) << 56);
                                            if (j6 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                int i10 = i + 10;
                                                long j8 = (((long) bArr[i4]) << 63) ^ j6;
                                                if (j8 >= 0) {
                                                    j = j8 ^ (-9151873028817141888L);
                                                    i4 = i10;
                                                }
                                            }
                                        }
                                    }
                                }
                                j4 = j3 ^ j7;
                            }
                            j = j2 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.f = i4;
                return j;
            }
        }
        return I();
    }

    public final long I() throws hb3 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f;
            if (i2 == this.d) {
                throw hb3.g();
            }
            this.f = i2 + 1;
            byte b = this.c[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw hb3.d();
    }

    public final void J() {
        int i = this.d + this.e;
        this.d = i;
        int i2 = i - this.g;
        int i3 = this.i;
        if (i2 <= i3) {
            this.e = 0;
            return;
        }
        int i4 = i2 - i3;
        this.e = i4;
        this.d = i - i4;
    }

    @Override // defpackage.gn0
    public final void a(int i) throws hb3 {
        if (this.h != i) {
            throw new hb3("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.gn0
    public final int d() {
        return this.f - this.g;
    }

    @Override // defpackage.gn0
    public final boolean e() {
        return this.f == this.d;
    }

    @Override // defpackage.gn0
    public final void h(int i) {
        this.i = i;
        J();
    }

    @Override // defpackage.gn0
    public final int i(int i) throws hb3 {
        if (i < 0) {
            throw hb3.e();
        }
        int iD = d() + i;
        if (iD < 0) {
            throw new hb3("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i2 = this.i;
        if (iD > i2) {
            throw hb3.g();
        }
        this.i = iD;
        J();
        return i2;
    }

    @Override // defpackage.gn0
    public final boolean j() {
        return H() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    @Override // defpackage.gn0
    public final vb0 k() throws hb3 {
        byte[] bArrCopyOfRange;
        int iF = F();
        byte[] bArr = this.c;
        if (iF > 0) {
            int i = this.d;
            int i2 = this.f;
            if (iF <= i - i2) {
                vb0 vb0VarD = xb0.d(i2, bArr, iF);
                this.f += iF;
                return vb0VarD;
            }
        }
        if (iF == 0) {
            return xb0.m;
        }
        if (iF > 0) {
            int i3 = this.d;
            int i4 = this.f;
            if (iF <= i3 - i4) {
                int i5 = iF + i4;
                this.f = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iF <= 0) {
                    throw hb3.g();
                }
                if (iF == 0) {
                    throw hb3.e();
                }
                bArrCopyOfRange = i93.a;
            }
        } else {
            if (iF <= 0) {
                throw hb3.g();
            }
            if (iF == 0) {
                throw hb3.e();
            }
            bArrCopyOfRange = i93.a;
        }
        vb0 vb0Var = xb0.m;
        return bArrCopyOfRange.length == 0 ? xb0.m : new vb0(bArrCopyOfRange);
    }

    @Override // defpackage.gn0
    public final double l() {
        return Double.longBitsToDouble(D());
    }

    @Override // defpackage.gn0
    public final int m() {
        return E();
    }

    @Override // defpackage.gn0
    public final int n() {
        return C();
    }

    @Override // defpackage.gn0
    public final long o() {
        return D();
    }

    @Override // defpackage.gn0
    public final float p() {
        return Float.intBitsToFloat(C());
    }

    @Override // defpackage.gn0
    public final int q() {
        return E();
    }

    @Override // defpackage.gn0
    public final long r() {
        return H();
    }

    @Override // defpackage.gn0
    public final int t() {
        return C();
    }

    @Override // defpackage.gn0
    public final long u() {
        return D();
    }

    @Override // defpackage.gn0
    public final int v() {
        return gn0.b(F());
    }

    @Override // defpackage.gn0
    public final long w() {
        return gn0.c(H());
    }

    @Override // defpackage.gn0
    public final String x() throws hb3 {
        int iF = F();
        if (iF > 0) {
            int i = this.d;
            int i2 = this.f;
            if (iF <= i - i2) {
                String str = new String(this.c, i2, iF, StandardCharsets.UTF_8);
                this.f += iF;
                return str;
            }
        }
        if (iF == 0) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        if (iF < 0) {
            throw hb3.e();
        }
        throw hb3.g();
    }

    @Override // defpackage.gn0
    public final String y() throws hb3 {
        int iF = F();
        String strN = VideoStream.RESOLUTION_UNKNOWN;
        if (iF > 0) {
            int i = this.d;
            int i2 = this.f;
            if (iF <= i - i2) {
                if (iF == 0) {
                    km6 km6Var = jl7.a;
                } else {
                    strN = jl7.a.n(i2, this.c, iF);
                }
                this.f += iF;
                return strN;
            }
        }
        if (iF == 0) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        if (iF <= 0) {
            throw hb3.e();
        }
        throw hb3.g();
    }

    @Override // defpackage.gn0
    public final int z() throws hb3 {
        if (e()) {
            this.h = 0;
            return 0;
        }
        int iF = F();
        this.h = iF;
        if ((iF >>> 3) != 0) {
            return iF;
        }
        throw hb3.a();
    }
}
