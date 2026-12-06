package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class w17 implements fa6 {
    public final /* synthetic */ byte a;
    public final fa6 b;
    public final sf2 c;

    public /* synthetic */ w17(fa6 fa6Var, sf2 sf2Var, byte b) {
        this.a = b;
        this.b = fa6Var;
        this.c = sf2Var;
    }

    @Override // defpackage.fa6
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new h62(this);
            default:
                return new ze7(this);
        }
    }
}
