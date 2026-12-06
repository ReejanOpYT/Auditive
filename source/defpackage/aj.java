package defpackage;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class aj implements xo7 {
    public final ViewConfiguration a;

    public aj(ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // defpackage.xo7
    public final long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // defpackage.xo7
    public final long b() {
        return 40L;
    }

    @Override // defpackage.xo7
    public final long c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // defpackage.xo7
    public final float d() {
        if (Build.VERSION.SDK_INT >= 34) {
            return k3.k(this.a);
        }
        return 2.0f;
    }

    @Override // defpackage.xo7
    public final float f() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // defpackage.xo7
    public final float g() {
        return this.a.getScaledTouchSlop();
    }

    @Override // defpackage.xo7
    public final float h() {
        if (Build.VERSION.SDK_INT >= 34) {
            return k3.j(this.a);
        }
        return 16.0f;
    }
}
