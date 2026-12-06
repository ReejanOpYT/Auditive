package defpackage;

import android.content.ComponentName;
import android.content.Context;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x05 {
    public static final String a = pt3.g("PackageManagerHelper");

    public static void a(Context context, Class cls, boolean z) {
        String str = a;
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
            pt3.e().b(str, cls.getName() + Stream.ID_UNKNOWN + (z ? "enabled" : "disabled"), new Throwable[0]);
        } catch (Exception e) {
            pt3.e().b(str, g21.o(cls.getName(), " could not be ", z ? "enabled" : "disabled"), e);
        }
    }
}
