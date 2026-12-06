package defpackage;

import androidx.compose.runtime.MutableState;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xn1 implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ArrayList m;
    public final /* synthetic */ MutableState n;

    public /* synthetic */ xn1(ArrayList arrayList, MutableState mutableState, byte b) {
        this.i = b;
        this.m = arrayList;
        this.n = mutableState;
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        byte b = this.i;
        Unit unit = Unit.a;
        MutableState mutableState = this.n;
        ArrayList arrayList = this.m;
        switch (b) {
            case 0:
                m83 m83Var = (m83) obj;
                if (m83Var instanceof vn1) {
                    arrayList.add(m83Var);
                } else if (m83Var instanceof wn1) {
                    arrayList.remove(((wn1) m83Var).a);
                } else if (m83Var instanceof un1) {
                    arrayList.remove(((un1) m83Var).a);
                }
                mutableState.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 1:
                m83 m83Var2 = (m83) obj;
                if (m83Var2 instanceof u92) {
                    arrayList.add(m83Var2);
                } else if (m83Var2 instanceof v92) {
                    arrayList.remove(((v92) m83Var2).a);
                }
                mutableState.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            default:
                m83 m83Var3 = (m83) obj;
                if (m83Var3 instanceof ck5) {
                    arrayList.add(m83Var3);
                } else if (m83Var3 instanceof dk5) {
                    arrayList.remove(((dk5) m83Var3).a);
                } else if (m83Var3 instanceof bk5) {
                    arrayList.remove(((bk5) m83Var3).a);
                }
                mutableState.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
        }
        return unit;
    }
}
