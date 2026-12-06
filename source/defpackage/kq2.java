package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kq2 {
    public static final kq2 d;
    public final boolean a;
    public final iq2 b;
    public final jq2 c;

    static {
        iq2 iq2Var = iq2.c;
        jq2 jq2Var = jq2.a;
        d = new kq2(false, iq2Var, jq2Var);
        new kq2(true, iq2Var, jq2Var);
    }

    public kq2(boolean z, iq2 iq2Var, jq2 jq2Var) {
        iq2Var.getClass();
        jq2Var.getClass();
        this.a = z;
        this.b = iq2Var;
        this.c = jq2Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HexFormat(\n    upperCase = ");
        sb.append(this.a);
        sb.append(",\n    bytes = BytesHexFormat(\n");
        this.b.a(sb, "        ");
        sb.append('\n');
        sb.append("    ),");
        sb.append('\n');
        sb.append("    number = NumberHexFormat(");
        sb.append('\n');
        this.c.a(sb, "        ");
        sb.append('\n');
        sb.append("    )");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
