package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a96 {
    public static final ll a = new ll(Float.NaN, Float.NaN);
    public static final fh7 b = new fh7(new z56(7), new z56(8));
    public static final long c;
    public static final bt6 d;

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        c = jFloatToRawIntBits;
        d = new bt6(new pv4(jFloatToRawIntBits));
    }
}
