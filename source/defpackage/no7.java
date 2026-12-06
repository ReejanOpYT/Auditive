package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class no7 implements View.OnApplyWindowInsetsListener {
    public xs7 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ uw4 c;

    public no7(View view, uw4 uw4Var) {
        this.b = view;
        this.c = uw4Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        xs7 xs7VarC = xs7.c(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        uw4 uw4Var = this.c;
        if (i < 30) {
            oo7.a(windowInsets, this.b);
            if (xs7VarC.equals(this.a)) {
                return uw4Var.j(view, xs7VarC).b();
            }
        }
        this.a = xs7VarC;
        xs7 xs7VarJ = uw4Var.j(view, xs7VarC);
        if (i >= 30) {
            return xs7VarJ.b();
        }
        WeakHashMap weakHashMap = vo7.a;
        mo7.c(view);
        return xs7VarJ.b();
    }
}
