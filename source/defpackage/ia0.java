package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface ia0 extends ka0 {
    default void a(Throwable th) {
        Object dx5Var;
        cy0 cy0VarD = d();
        if (th != null) {
            dx5Var = new dx5(th);
        } else {
            ka0.a.getClass();
            dx5Var = Unit.a;
        }
        cy0VarD.resumeWith(dx5Var);
    }

    default void b() {
        cy0 cy0VarD = d();
        ka0.a.getClass();
        cy0VarD.resumeWith(Unit.a);
    }

    Throwable c();

    cy0 d();
}
