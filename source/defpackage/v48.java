package defpackage;

import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v48 implements fx5 {
    public final /* synthetic */ byte i = 2;
    public final Status m;

    public v48(h58 h58Var, Status status) {
        this.m = status;
        Objects.requireNonNull(h58Var);
    }

    @Override // defpackage.fx5
    public final Status a() {
        byte b = this.i;
        return this.m;
    }

    public v48(y48 y48Var, Status status) {
        this.m = status;
    }

    public v48(Status status) {
        this.m = status;
    }
}
