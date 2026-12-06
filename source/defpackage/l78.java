package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l78 implements fx5 {
    public final j78 i;

    public l78(j78 j78Var) {
        this.i = j78Var;
    }

    @Override // defpackage.fx5
    public final Status a() {
        return Status.p;
    }

    public final String toString() {
        j78 j78Var = this.i;
        fd1.o(j78Var);
        return "OptInOptionsResultImpl[" + (j78Var.i == 1) + "]";
    }
}
