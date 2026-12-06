package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xv3 {
    public final /* synthetic */ byte a;
    public long b;
    public final Object c;
    public final Object d;

    public xv3() {
        this.a = (byte) 0;
        this.c = new kn7();
        this.d = new kn7();
    }

    public void a(long j, long j2) {
        ((kn7) this.c).a(j, Float.intBitsToFloat((int) (j2 >> 32)));
        ((kn7) this.d).a(j, Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public String toString() {
        switch (this.a) {
            case 1:
                double d = (this.b - m85.d) / 1000.0d;
                String str = (String) this.c;
                String str2 = (String) this.d;
                StringBuilder sb = new StringBuilder("+");
                sb.append(d);
                sb.append("s [");
                sb.append(str);
                return oj5.o(sb, "] ", str2);
            default:
                return super.toString();
        }
    }

    public xv3(long j, String str, String str2) {
        this.a = (byte) 1;
        this.b = j;
        this.c = str;
        this.d = str2;
    }
}
