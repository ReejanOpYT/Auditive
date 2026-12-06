package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hi7 implements Comparable {
    public final long i;

    public /* synthetic */ hi7(long j) {
        this.i = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static String b(long j) {
        if (j >= 0) {
            kh7.k(10);
            String string = Long.toString(j, 10);
            string.getClass();
            return string;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        kh7.k(10);
        String string2 = Long.toString(j2, 10);
        string2.getClass();
        kh7.k(10);
        String string3 = Long.toString(j3, 10);
        string3.getClass();
        return string2.concat(string3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ua3.y(this.i ^ Long.MIN_VALUE, ((hi7) obj).i ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hi7) {
            return this.i == ((hi7) obj).i;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.i);
    }

    public final String toString() {
        return b(this.i);
    }
}
