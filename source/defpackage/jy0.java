package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jy0 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ MutableState m;
    public final /* synthetic */ MutableState n;

    public /* synthetic */ jy0(MutableState mutableState, MutableState mutableState2, byte b) {
        this.i = b;
        this.m = mutableState;
        this.n = mutableState2;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        MutableState mutableState = this.n;
        MutableState mutableState2 = this.m;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                mutableState2.setValue(str);
                if (((String) mutableState.getValue()) != null) {
                    mutableState.setValue(null);
                }
                break;
            case 1:
                Float f = (Float) obj;
                f.getClass();
                mutableState2.setValue(f);
                mutableState.setValue(f);
                break;
            case 2:
                Float f2 = (Float) obj;
                f2.getClass();
                mutableState2.setValue(f2);
                mutableState.setValue(f2);
                break;
            case 3:
                Float f3 = (Float) obj;
                f3.getClass();
                mutableState2.setValue(f3);
                mutableState.setValue(f3);
                break;
            default:
                String str2 = (String) obj;
                str2.getClass();
                mutableState2.setValue(str2);
                mutableState.setValue(null);
                break;
        }
        return unit;
    }
}
