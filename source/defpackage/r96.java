package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r96 {
    public final String a;
    public final gg2 b;
    public final boolean c;

    public /* synthetic */ r96(String str) {
        this(str, new o96((byte) 6));
    }

    public final String toString() {
        return gn4.p("AccessibilityKey: ", this.a);
    }

    public r96(String str, gg2 gg2Var) {
        this.a = str;
        this.b = gg2Var;
    }

    public r96(String str, int i) {
        this(str);
        this.c = true;
    }

    public r96(String str, boolean z, gg2 gg2Var) {
        this(str, gg2Var);
        this.c = z;
    }
}
