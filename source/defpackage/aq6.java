package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class aq6 implements Iterable, se3 {
    public static final aq6 p = new aq6(0, 0, 0, null);
    public final long i;
    public final long m;
    public final long n;
    public final long[] o;

    public aq6(long j, long j2, long j3, long[] jArr) {
        this.i = j;
        this.m = j2;
        this.n = j3;
        this.o = jArr;
    }

    public final aq6 a(aq6 aq6Var) {
        long[] jArr;
        aq6 aq6VarB = this;
        aq6 aq6Var2 = p;
        if (aq6Var == aq6Var2) {
            return aq6VarB;
        }
        if (aq6VarB == aq6Var2) {
            return aq6Var2;
        }
        long j = aq6Var.n;
        long j2 = aq6Var.n;
        long[] jArr2 = aq6Var.o;
        long j3 = aq6Var.m;
        long j4 = aq6Var.i;
        long j5 = aq6VarB.n;
        if (j == j5 && jArr2 == (jArr = aq6VarB.o)) {
            return new aq6(aq6VarB.i & (~j4), aq6VarB.m & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                aq6VarB = aq6VarB.b(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    aq6VarB = aq6VarB.b(((long) i) + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    aq6VarB = aq6VarB.b(((long) i2) + j2 + 64);
                }
            }
        }
        return aq6VarB;
    }

    public final aq6 b(long j) {
        long[] jArr;
        int iB;
        long[] jArr2;
        long j2 = j - this.n;
        if (ua3.y(j2, 0L) >= 0 && ua3.y(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.m;
            if ((j4 & j3) != 0) {
                return new aq6(this.i, j4 & (~j3), this.n, this.o);
            }
        } else if (ua3.y(j2, 64L) >= 0 && ua3.y(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.i;
            if ((j6 & j5) != 0) {
                return new aq6(j6 & (~j5), this.m, this.n, this.o);
            }
        } else if (ua3.y(j2, 0L) < 0 && (jArr = this.o) != null && (iB = jl6.b(jArr, j)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (iB > 0) {
                    qr.N(jArr, jArr3, 0, 0, iB);
                }
                if (iB < i) {
                    qr.N(jArr, jArr3, iB, iB + 1, length);
                }
                jArr2 = jArr3;
            }
            return new aq6(this.i, this.m, this.n, jArr2);
        }
        return this;
    }

    public final boolean d(long j) {
        long[] jArr;
        long j2 = j - this.n;
        if (ua3.y(j2, 0L) >= 0 && ua3.y(j2, 64L) < 0) {
            return ((1 << ((int) j2)) & this.m) != 0;
        }
        if (ua3.y(j2, 64L) < 0 || ua3.y(j2, 128L) >= 0) {
            return ua3.y(j2, 0L) <= 0 && (jArr = this.o) != null && jl6.b(jArr, j) >= 0;
        }
        return ((1 << (((int) j2) + (-64))) & this.i) != 0;
    }

    public final aq6 f(aq6 aq6Var) {
        aq6 aq6VarG;
        long[] jArr;
        aq6 aq6VarG2 = this;
        aq6 aq6Var2 = p;
        if (aq6Var == aq6Var2) {
            return aq6VarG2;
        }
        if (aq6VarG2 == aq6Var2) {
            return aq6Var;
        }
        long j = aq6Var.n;
        long j2 = aq6Var.n;
        long[] jArr2 = aq6Var.o;
        long j3 = aq6Var.m;
        long j4 = aq6Var.i;
        long j5 = aq6VarG2.n;
        long j6 = aq6VarG2.m;
        long j7 = aq6VarG2.i;
        if (j == j5 && jArr2 == (jArr = aq6VarG2.o)) {
            return new aq6(j7 | j4, j6 | j3, j5, jArr);
        }
        int i = 0;
        long[] jArr3 = aq6VarG2.o;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    aq6VarG2 = aq6VarG2.g(j8);
                }
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        aq6VarG2 = aq6VarG2.g(((long) i2) + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        aq6VarG2 = aq6VarG2.g(((long) i) + j2 + 64);
                    }
                    i++;
                }
            }
            return aq6VarG2;
        }
        if (jArr3 != null) {
            aq6VarG = aq6Var;
            for (long j9 : jArr3) {
                aq6VarG = aq6VarG.g(j9);
            }
        } else {
            aq6VarG = aq6Var;
        }
        long j10 = aq6VarG2.n;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    aq6VarG = aq6VarG.g(((long) i3) + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    aq6VarG = aq6VarG.g(((long) i) + j10 + 64);
                }
                i++;
            }
        }
        return aq6VarG;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00fa  */
    public final aq6 g(long j) {
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        long j4 = this.n;
        long j5 = j - j4;
        long j6 = 0;
        int iY = ua3.y(j5, 0L);
        long j7 = this.m;
        if (iY < 0 || ua3.y(j5, 64L) >= 0) {
            int iY2 = ua3.y(j5, 64L);
            long j8 = this.i;
            int i2 = 64;
            if (iY2 < 0 || ua3.y(j5, 128L) >= 0) {
                int iY3 = ua3.y(j5, 128L);
                long[] jArr3 = this.o;
                if (iY3 < 0) {
                    if (jArr3 == null) {
                        return new aq6(this.i, this.m, this.n, new long[]{j});
                    }
                    int iB = jl6.b(jArr3, j);
                    if (iB < 0) {
                        int i3 = -(iB + 1);
                        int length = jArr3.length;
                        long[] jArr4 = new long[length + 1];
                        qr.N(jArr3, jArr4, 0, 0, i3);
                        qr.N(jArr3, jArr4, i3 + 1, i3, length);
                        jArr4[i3] = j;
                        return new aq6(this.i, this.m, this.n, jArr4);
                    }
                } else if (!d(j)) {
                    long j9 = ((j + 1) / 64) * 64;
                    if (ua3.y(j9, 0L) < 0) {
                        j9 = 9223372036854775680L;
                    }
                    long j10 = j8;
                    p44 p44Var = null;
                    while (true) {
                        if (ua3.y(j4, j9) >= 0) {
                            j2 = j4;
                            j3 = j7;
                            break;
                        }
                        if (j7 != j6) {
                            if (p44Var == null) {
                                p44Var = new p44(jArr3);
                            }
                            int i4 = 0;
                            i = i2;
                            while (i4 < i) {
                                if ((j7 & (1 << i4)) != j6) {
                                    ((tl4) p44Var.m).a(((long) i4) + j4);
                                }
                                i4++;
                                j6 = j6;
                            }
                        } else {
                            i = i2;
                        }
                        long j11 = j6;
                        if (j10 == j11) {
                            j2 = j9;
                            j3 = j11;
                            break;
                        }
                        j4 += 64;
                        j6 = j11;
                        j7 = j10;
                        i2 = i;
                        j10 = j6;
                    }
                    if (p44Var == null) {
                        jArr = jArr3;
                    } else {
                        tl4 tl4Var = (tl4) p44Var.m;
                        int i5 = tl4Var.b;
                        if (i5 == 0) {
                            jArr2 = null;
                        } else {
                            long[] jArr5 = new long[i5];
                            long[] jArr6 = tl4Var.a;
                            for (int i6 = 0; i6 < i5; i6++) {
                                jArr5[i6] = jArr6[i6];
                            }
                            jArr2 = jArr5;
                        }
                        if (jArr2 == null) {
                            jArr = jArr3;
                        } else {
                            jArr = jArr2;
                        }
                    }
                    return new aq6(j10, j3, j2, jArr).g(j);
                }
            } else {
                long j12 = 1 << (((int) j5) - 64);
                if ((j8 & j12) == 0) {
                    return new aq6(j8 | j12, this.m, this.n, this.o);
                }
            }
        } else {
            long j13 = 1 << ((int) j5);
            if ((j7 & j13) == 0) {
                return new aq6(this.i, j7 | j13, this.n, this.o);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ad1.B(new zp6(this, null));
    }

    public final String toString() {
        String string = super.toString();
        ArrayList arrayList = new ArrayList(pn0.S(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) VideoStream.RESOLUTION_UNKNOWN);
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) obj.toString());
            }
        }
        sb.append((CharSequence) VideoStream.RESOLUTION_UNKNOWN);
        return string + " [" + sb.toString() + "]";
    }
}
