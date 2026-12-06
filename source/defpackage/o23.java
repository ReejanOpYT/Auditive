package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o23 extends f23 {
    @Override // defpackage.f23
    public final f23 c(Object obj) {
        obj.getClass();
        a(obj);
        return this;
    }

    public final p23 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = p23.n;
            return xt5.u;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            p23 p23VarK = p23.k(i, objArr);
            this.b = p23VarK.size();
            this.c = true;
            return p23VarK;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = p23.n;
        return new an6(obj);
    }
}
