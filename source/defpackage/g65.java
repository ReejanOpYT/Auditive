package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class g65 extends v2 implements q23 {
    public final /* synthetic */ byte i;
    public final z55 m;

    public /* synthetic */ g65(z55 z55Var, byte b) {
        this.i = b;
        this.m = z55Var;
    }

    @Override // defpackage.c0
    public final int a() {
        byte b = this.i;
        z55 z55Var = this.m;
        switch (b) {
            case 0:
                break;
        }
        return z55Var.m;
    }

    @Override // defpackage.c0, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.i;
        z55 z55Var = this.m;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object obj2 = z55Var.get(entry.getKey());
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && z55Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return z55Var.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.i;
        z55 z55Var = this.m;
        switch (b) {
            case 0:
                ag7 ag7Var = z55Var.i;
                bg7[] bg7VarArr = new bg7[8];
                for (int i = 0; i < 8; i++) {
                    bg7VarArr[i] = new cg7((byte) 0);
                }
                return new h65(ag7Var, bg7VarArr);
            default:
                ag7 ag7Var2 = z55Var.i;
                bg7[] bg7VarArr2 = new bg7[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    bg7VarArr2[i2] = new cg7((byte) 1);
                }
                return new h65(ag7Var2, bg7VarArr2);
        }
    }
}
