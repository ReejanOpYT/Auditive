package defpackage;

import java.io.File;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hc1 implements fa6 {
    public final /* synthetic */ byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;

    public hc1(CharSequence charSequence, int i, gg2 gg2Var) {
        charSequence.getClass();
        this.c = charSequence;
        this.b = i;
        this.d = gg2Var;
    }

    public hc1 c() {
        return new hc1((File) this.c, (b62) this.d, 6);
    }

    @Override // defpackage.fa6
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new gc1(this);
            default:
                return new z52(this);
        }
    }

    public hc1(File file, b62 b62Var, int i) {
        this.c = file;
        this.d = b62Var;
        this.b = i;
    }
}
