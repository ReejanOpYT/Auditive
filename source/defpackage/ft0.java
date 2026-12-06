package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ft0 extends jk0 {
    public final boolean c;

    public ft0(v9 v9Var, boolean z) {
        super(v9Var);
        this.c = z;
    }

    @Override // defpackage.jk0
    public final void f(byte b) {
        if (this.c) {
            k(String.valueOf(b & 255));
            return;
        }
        String strValueOf = String.valueOf(b & 255);
        strValueOf.getClass();
        ((v9) this.b).q(strValueOf);
    }

    @Override // defpackage.jk0
    public final void h(int i) {
        boolean z = this.c;
        String unsignedString = Integer.toUnsignedString(i);
        if (z) {
            k(unsignedString);
        } else {
            unsignedString.getClass();
            ((v9) this.b).q(unsignedString);
        }
    }

    @Override // defpackage.jk0
    public final void i(long j) {
        boolean z = this.c;
        String unsignedString = Long.toUnsignedString(j);
        if (z) {
            k(unsignedString);
        } else {
            unsignedString.getClass();
            ((v9) this.b).q(unsignedString);
        }
    }

    @Override // defpackage.jk0
    public final void j(short s) {
        if (this.c) {
            k(String.valueOf(s & 65535));
            return;
        }
        String strValueOf = String.valueOf(s & 65535);
        strValueOf.getClass();
        ((v9) this.b).q(strValueOf);
    }
}
