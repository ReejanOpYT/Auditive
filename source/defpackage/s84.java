package defpackage;

import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class s84 {
    public int a;
    public int b;

    public final boolean equals(Object obj) {
        int i = this.b;
        int i2 = this.a;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s84)) {
            return false;
        }
        s84 s84Var = (s84) obj;
        int i3 = s84Var.b;
        int i4 = s84Var.a;
        if (i2 < 0 || i4 < 0) {
            return TextUtils.equals("android.media.session.MediaController", "android.media.session.MediaController") && i == i3;
        }
        return TextUtils.equals("android.media.session.MediaController", "android.media.session.MediaController") && i2 == i4 && i == i3;
    }

    public final int hashCode() {
        return Objects.hash("android.media.session.MediaController", Integer.valueOf(this.b));
    }
}
