package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class c45 extends IOException {
    public final boolean i;
    public final byte m;

    /* JADX WARN: Multi-variable type inference failed */
    public c45(String str, Throwable th, boolean z, int i) {
        super(str, th);
        this.i = z;
        this.m = i;
    }

    public static c45 a(RuntimeException runtimeException, String str) {
        return new c45(str, runtimeException, true, 1);
    }

    public static c45 b(String str, Exception exc) {
        return new c45(str, exc, true, 4);
    }

    public static c45 c(String str) {
        return new c45(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.getMessage());
        sb.append("{contentIsMalformed=");
        sb.append(this.i);
        sb.append(", dataType=");
        return gn4.n(this.m, "}", sb);
    }
}
