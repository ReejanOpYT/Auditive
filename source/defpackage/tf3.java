package defpackage;

import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tf3 {
    public static final tf3 c = new tf3(0, Token.SWITCH);
    public final int a;
    public final int b;

    public tf3(int i, int i2) {
        int i3 = (i2 & 4) != 0 ? 0 : 3;
        i = (i2 & 8) != 0 ? -1 : i;
        this.a = i3;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf3)) {
            return false;
        }
        tf3 tf3Var = (tf3) obj;
        return this.a == tf3Var.a && this.b == tf3Var.b;
    }

    public final int hashCode() {
        return g21.c(this.b, g21.c(this.a, Integer.hashCode(-1) * 961, 31), 29791);
    }

    public final String toString() {
        return gn4.q("KeyboardOptions(capitalization=Unspecified, autoCorrectEnabled=null, keyboardType=", uf3.a(this.a), ", imeAction=", c23.a(this.b), ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)");
    }
}
