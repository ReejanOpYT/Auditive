package com.google.android.datatransport.cct;

import android.content.Context;
import defpackage.a00;
import defpackage.bh0;
import defpackage.h01;
import defpackage.rf7;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory {
    public rf7 create(h01 h01Var) {
        Context context = ((a00) h01Var).a;
        a00 a00Var = (a00) h01Var;
        return new bh0(context, a00Var.b, a00Var.c);
    }
}
