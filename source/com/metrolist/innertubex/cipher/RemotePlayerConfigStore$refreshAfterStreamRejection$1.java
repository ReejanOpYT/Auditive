package com.metrolist.innertubex.cipher;

import defpackage.cy0;
import defpackage.dy0;
import defpackage.e51;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@e51(c = "com.metrolist.innertubex.cipher.RemotePlayerConfigStore", f = "RemotePlayerConfigStore.kt", l = {Token.FUNCTION, Token.IMPORT, Token.ELSE}, m = "refreshAfterStreamRejection$com_github_MetrolistGroup_innertubex", v = 2)
public final class RemotePlayerConfigStore$refreshAfterStreamRejection$1 extends dy0 {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RemotePlayerConfigStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemotePlayerConfigStore$refreshAfterStreamRejection$1(RemotePlayerConfigStore remotePlayerConfigStore, cy0<? super RemotePlayerConfigStore$refreshAfterStreamRejection$1> cy0Var) {
        super(cy0Var);
        this.this$0 = remotePlayerConfigStore;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.refreshAfterStreamRejection$com_github_MetrolistGroup_innertubex(this);
    }
}
