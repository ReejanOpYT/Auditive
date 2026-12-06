package defpackage;

import android.content.Context;
import com.auditive.app.R;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class is1 {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public is1(Context context) {
        boolean zE = vc1.E(context, R.attr.elevationOverlayEnabled, false);
        int iA = zc1.A(context, R.attr.elevationOverlayColor);
        int iA2 = zc1.A(context, R.attr.elevationOverlayAccentColor);
        int iA3 = zc1.A(context, R.attr.colorSurface);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zE;
        this.b = iA;
        this.c = iA2;
        this.d = iA3;
        this.e = f2;
    }
}
