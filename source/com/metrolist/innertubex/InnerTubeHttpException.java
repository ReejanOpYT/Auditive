package com.metrolist.innertubex;

import defpackage.oz2;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class InnerTubeHttpException extends IllegalStateException {
    private final String operation;
    private final oz2 status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerTubeHttpException(String str, oz2 oz2Var) {
        super(str + " failed with HTTP " + oz2Var.i);
        str.getClass();
        oz2Var.getClass();
        this.operation = str;
        this.status = oz2Var;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final oz2 getStatus() {
        return this.status;
    }
}
