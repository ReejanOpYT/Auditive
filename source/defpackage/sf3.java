package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sf3 {
    public static final sf3 d = new sf3(null, null, null, 63);
    public final sf2 a;
    public final sf2 b;
    public final sf2 c;

    public sf3(sf2 sf2Var, sf2 sf2Var2, sf2 sf2Var3, int i) {
        sf2Var = (i & 1) != 0 ? null : sf2Var;
        sf2Var2 = (i & 2) != 0 ? null : sf2Var2;
        sf2Var3 = (i & 16) != 0 ? null : sf2Var3;
        this.a = sf2Var;
        this.b = sf2Var2;
        this.c = sf2Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sf3)) {
            return false;
        }
        sf3 sf3Var = (sf3) obj;
        return this.a == sf3Var.a && this.b == sf3Var.b && this.c == sf3Var.c;
    }

    public final int hashCode() {
        sf2 sf2Var = this.a;
        int iHashCode = (sf2Var != null ? sf2Var.hashCode() : 0) * 31;
        sf2 sf2Var2 = this.b;
        int iHashCode2 = (iHashCode + (sf2Var2 != null ? sf2Var2.hashCode() : 0)) * 29791;
        sf2 sf2Var3 = this.c;
        return (iHashCode2 + (sf2Var3 != null ? sf2Var3.hashCode() : 0)) * 31;
    }
}
