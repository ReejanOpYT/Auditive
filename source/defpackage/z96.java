package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z96 {
    public static final oh1 b;
    public static final oh1 c;
    public static final oh1 d;
    public static final oh1 e;
    public static final int a = dj6.r(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
    public static final int f = dj6.r(16, 12, "kotlinx.coroutines.semaphore.segmentSize");

    static {
        byte b2 = 8;
        boolean z = false;
        b = new oh1(b2, "PERMIT", z);
        c = new oh1(b2, "TAKEN", z);
        d = new oh1(b2, "BROKEN", z);
        e = new oh1(b2, "CANCELLED", z);
    }

    public static y96 a(int i) {
        return new y96(i);
    }
}
