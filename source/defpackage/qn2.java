package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qn2 {
    public final String a;
    public int b;

    public qn2(String str, int i, boolean z) {
        this.a = z ? gn4.j(')', "(", str) : str;
        this.b = z ? i + 1 : i;
    }

    public boolean a(sf2 sf2Var) {
        sf2Var.getClass();
        boolean zC = c(sf2Var);
        if (zC) {
            this.b++;
        }
        return zC;
    }

    public void b(sf2 sf2Var) {
        if (c(sf2Var)) {
            while (c(sf2Var)) {
                this.b++;
            }
        }
    }

    public boolean c(sf2 sf2Var) {
        sf2Var.getClass();
        int i = this.b;
        String str = this.a;
        return i < str.length() && ((Boolean) sf2Var.invoke(Character.valueOf(str.charAt(this.b)))).booleanValue();
    }

    public /* synthetic */ qn2(String str, int i, int i2) {
        this(str, (i2 & 2) != 0 ? 0 : i, false);
    }

    public qn2(String str) {
        str.getClass();
        this.a = str;
    }
}
