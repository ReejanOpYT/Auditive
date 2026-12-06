package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vy6 extends re4 {
    public final Object a;
    public final Object b;
    public final Object[] c;
    public final PointerInputEventHandler d;

    public vy6(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i) {
        obj = (i & 1) != 0 ? null : obj;
        obj2 = (i & 2) != 0 ? null : obj2;
        objArr = (i & 4) != 0 ? null : objArr;
        this.a = obj;
        this.b = obj2;
        this.c = objArr;
        this.d = pointerInputEventHandler;
    }

    @Override // defpackage.re4
    public final le4 create() {
        return new az6(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy6)) {
            return false;
        }
        vy6 vy6Var = (vy6) obj;
        if (!ua3.m(this.a, vy6Var.a) || !ua3.m(this.b, vy6Var.b)) {
            return false;
        }
        Object[] objArr = vy6Var.c;
        Object[] objArr2 = this.c;
        if (objArr2 != null) {
            if (objArr == null || !Arrays.equals(objArr2, objArr)) {
                return false;
            }
        } else if (objArr != null) {
            return false;
        }
        return this.d == vy6Var.d;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.c;
        return this.d.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @Override // defpackage.re4
    public final void inspectableProperties(o73 o73Var) {
        o73Var.a = "pointerInput";
        sr srVar = o73Var.c;
        srVar.c(this.a, "key1");
        srVar.c(this.b, "key2");
        srVar.c(this.c, "keys");
        srVar.c(this.d, "pointerInputEventHandler");
    }

    @Override // defpackage.re4
    public final void update(le4 le4Var) {
        az6 az6Var = (az6) le4Var;
        Object obj = az6Var.i;
        Object obj2 = this.a;
        boolean z = !ua3.m(obj, obj2);
        az6Var.i = obj2;
        Object obj3 = az6Var.m;
        Object obj4 = this.b;
        if (!ua3.m(obj3, obj4)) {
            z = true;
        }
        az6Var.m = obj4;
        Object[] objArr = az6Var.n;
        Object[] objArr2 = this.c;
        if (objArr != null && objArr2 == null) {
            z = true;
        }
        if (objArr == null && objArr2 != null) {
            z = true;
        }
        if (objArr != null && objArr2 != null && !Arrays.equals(objArr2, objArr)) {
            z = true;
        }
        az6Var.n = objArr2;
        Class<?> cls = az6Var.o.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.d;
        if (cls == pointerInputEventHandler.getClass() ? z : true) {
            az6Var.l0();
        }
        az6Var.o = pointerInputEventHandler;
    }
}
