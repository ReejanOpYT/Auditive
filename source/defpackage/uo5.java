package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uo5 {
    public static final to5 i = new to5();
    public static final h2 m;

    static {
        Integer num = wb3.a;
        m = (num == null || num.intValue() >= 34) ? new h85() : new s02();
    }

    public int a(int i2) {
        return m.a(i2);
    }

    public double b() {
        return ((((long) a(26)) << 27) + ((long) a(27))) / 9.007199254740992E15d;
    }

    public int c() {
        return m.c();
    }

    public int d(int i2) {
        return e(0, i2);
    }

    public int e(int i2, int i3) {
        int iC;
        int i4;
        int iA;
        if (i3 <= i2) {
            ed0.d(vc1.f(Integer.valueOf(i2), Integer.valueOf(i3)));
            return 0;
        }
        int i5 = i3 - i2;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                iA = a(31 - Integer.numberOfLeadingZeros(i5));
            } else {
                do {
                    iC = c() >>> 1;
                    i4 = iC % i5;
                } while ((i5 - 1) + (iC - i4) < 0);
                iA = i4;
            }
            return i2 + iA;
        }
        while (true) {
            int iC2 = c();
            if (i2 <= iC2 && iC2 < i3) {
                return iC2;
            }
        }
    }

    public long f() {
        return (((long) c()) << 32) + ((long) c());
    }

    public long g(long j) {
        return h(j);
    }

    public long h(long j) {
        long jF;
        long j2;
        int iC;
        if (j <= 0) {
            ed0.d(vc1.f(0L, Long.valueOf(j)));
            return 0L;
        }
        if (j > 0) {
            if (((-j) & j) != j) {
                do {
                    jF = f() >>> 1;
                    j2 = jF % j;
                } while ((j - 1) + (jF - j2) < 0);
                return j2;
            }
            int i2 = (int) j;
            int i3 = (int) (j >>> 32);
            if (i2 != 0) {
                iC = a(31 - Integer.numberOfLeadingZeros(i2));
            } else {
                if (i3 != 1) {
                    return (((long) a(31 - Integer.numberOfLeadingZeros(i3))) << 32) + (((long) c()) & 4294967295L);
                }
                iC = c();
            }
            return ((long) iC) & 4294967295L;
        }
        while (true) {
            long jF2 = f();
            if (0 <= jF2 && jF2 < j) {
                return jF2;
            }
        }
    }
}
