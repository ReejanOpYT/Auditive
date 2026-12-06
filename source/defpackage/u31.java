package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface u31 extends q31 {
    void close();

    long f(y31 y31Var);

    default Map n() {
        return Collections.EMPTY_MAP;
    }

    Uri u();

    void w(n61 n61Var);
}
