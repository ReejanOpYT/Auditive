package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e78 extends n38 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ n27 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e78(j28 j28Var, n27 n27Var) {
        super((byte) 0);
        this.f = (byte) 0;
        this.g = n27Var;
        Objects.requireNonNull(j28Var);
    }

    @Override // defpackage.n38
    public final void o(Bundle bundle) {
        byte b = this.f;
        n27 n27Var = this.g;
        switch (b) {
            case 0:
                n27Var.b(bundle);
                break;
            case 1:
                n27Var.b(bundle);
                break;
            default:
                n27Var.b(bundle);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e78(j28 j28Var, n27 n27Var, byte b) {
        super((byte) 0);
        this.f = b;
        this.g = n27Var;
    }
}
