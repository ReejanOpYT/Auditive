package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class ct5 extends i98 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ct5(byte b) {
        super((byte) 25);
        this.q = b;
    }

    @Override // defpackage.i98
    public String N(Method method, int i) {
        switch (this.q) {
            case 1:
                Parameter parameter = method.getParameters()[i];
                if (!parameter.isNamePresent()) {
                    return super.N(method, i);
                }
                return "parameter '" + parameter.getName() + '\'';
            default:
                return super.N(method, i);
        }
    }

    @Override // defpackage.i98
    public final Object R(Method method, Object obj, Object[] objArr) {
        switch (this.q) {
            case 0:
                break;
        }
        return y81.J(method, obj, objArr);
    }

    @Override // defpackage.i98
    public final boolean S(Method method) {
        switch (this.q) {
            case 0:
                break;
        }
        return method.isDefault();
    }
}
