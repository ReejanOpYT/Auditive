package com.metrolist.innertubex.cipher;

import defpackage.cy0;
import defpackage.dy0;
import defpackage.e51;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@e51(c = "com.metrolist.innertubex.cipher.ZemerCipherSolver$Companion", f = "ZemerCipherSolver.kt", l = {24, 25, 26, 27, 29, Token.SETPROP_SUPER, Token.SETELEM}, m = "create", v = 2)
public final class ZemerCipherSolver$Companion$create$1 extends dy0 {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ZemerCipherSolver.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZemerCipherSolver$Companion$create$1(ZemerCipherSolver.Companion companion, cy0<? super ZemerCipherSolver$Companion$create$1> cy0Var) {
        super(cy0Var);
        this.this$0 = companion;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.create(null, null, this);
    }
}
