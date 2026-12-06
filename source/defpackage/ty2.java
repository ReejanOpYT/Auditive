package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ty2 extends IOException implements oy0 {
    public final String i;
    public final Long m;

    public ty2(String str, Long l, Throwable th) {
        str.getClass();
        StringBuilder sb = new StringBuilder("Request timeout has expired [url=");
        sb.append(str);
        sb.append(", request_timeout=");
        sb.append(l == null ? "unknown" : l);
        sb.append(" ms]");
        super(sb.toString(), th);
        this.i = str;
        this.m = l;
    }

    @Override // defpackage.oy0
    public final Throwable a() {
        return new ty2(this.i, this.m, getCause());
    }
}
