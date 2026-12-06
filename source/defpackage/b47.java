package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class b47 extends s37 {
    public final String b;
    public final int c;
    public final sf2 d;

    public b47(Object obj, String str, int i, sf2 sf2Var) {
        super(obj);
        this.b = str;
        this.c = i;
        this.d = sf2Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.a);
        sb.append(", label=\"");
        sb.append(this.b);
        sb.append("\", leadingIcon=");
        return gn4.n(this.c, ")", sb);
    }
}
