package defpackage;

import io.ktor.util.date.GMTDate;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uy2 implements qx2, uz0 {
    public abstract pw2 A();

    public abstract xa0 b();

    public abstract GMTDate c();

    public abstract GMTDate d();

    public abstract oz2 e();

    public abstract cy2 f();

    public final String toString() {
        return "HttpResponse[" + A().c().getUrl() + ", " + e() + ']';
    }
}
