package defpackage;

import io.ktor.http.Url;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ly2 {
    public final Url a;
    public final rx2 b;
    public final aq2 c;
    public final wz4 d;
    public final px6 e;
    public final ku0 f;
    public final Set g;

    public ly2(Url url, rx2 rx2Var, aq2 aq2Var, wz4 wz4Var, px6 px6Var, ku0 ku0Var) {
        Set setKeySet;
        rx2Var.getClass();
        this.a = url;
        this.b = rx2Var;
        this.c = aq2Var;
        this.d = wz4Var;
        this.e = px6Var;
        this.f = ku0Var;
        Map map = (Map) ku0Var.d(yw2.a);
        this.g = (map == null || (setKeySet = map.keySet()) == null) ? wt1.i : setKeySet;
    }

    public final Object a(xw2 xw2Var) {
        Map map = (Map) this.f.d(yw2.a);
        if (map != null) {
            return map.get(xw2Var);
        }
        return null;
    }

    public final String toString() {
        return "HttpRequestData(url=" + this.a + ", method=" + this.b + ')';
    }
}
