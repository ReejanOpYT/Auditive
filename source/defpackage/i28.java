package defpackage;

import android.os.Build;
import com.metrolist.innertubex.sabr.SabrUmpProcessor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i28 {
    public static final int a;

    static {
        a = Build.VERSION.SDK_INT >= 31 ? SabrUmpProcessor.DEFAULT_MAX_PENDING_MEDIA_BYTES : 0;
    }
}
