package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xt extends uy6 implements gg2 {
    public final /* synthetic */ byte i = 1;
    public byte m;
    public long n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt(long j, zy6 zy6Var, cy0 cy0Var) {
        super(2, cy0Var);
        this.n = j;
        this.o = zy6Var;
    }

    @Override // defpackage.s20
    public final cy0 create(Object obj, cy0 cy0Var) {
        byte b = this.i;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                return new xt((lu) obj2, cy0Var);
            default:
                return new xt(this.n, (zy6) obj2, cy0Var);
        }
    }

    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.i;
        Unit unit = Unit.a;
        uz0 uz0Var = (uz0) obj;
        cy0 cy0Var = (cy0) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((xt) create(uz0Var, cy0Var)).invokeSuspend(unit);
    }

    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (defpackage.jb1.r(8, r17) == r6) goto L16;
     */
    @Override // defpackage.s20
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt(lu luVar, cy0 cy0Var) {
        super(2, cy0Var);
        this.o = luVar;
    }
}
