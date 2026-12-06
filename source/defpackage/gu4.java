package defpackage;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gu4 {
    public final Bundle a;
    public IconCompat b;
    public final ru5[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final CharSequence g;
    public final PendingIntent h;

    public gu4(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, ru5[] ru5VarArr, boolean z, boolean z2) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int i = iconCompat.a;
            if ((i == -1 ? ((Icon) iconCompat.b).getType() : i) == 2) {
                this.f = iconCompat.b();
            }
        }
        this.g = ku4.c(charSequence);
        this.h = pendingIntent;
        this.a = bundle;
        this.c = ru5VarArr;
        this.d = z;
        this.e = z2;
    }
}
