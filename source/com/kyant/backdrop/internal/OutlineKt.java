package com.kyant.backdrop.internal;

import defpackage.a05;
import defpackage.ed0;
import defpackage.n45;
import defpackage.re0;
import defpackage.wg;
import defpackage.xz4;
import defpackage.yz4;
import defpackage.zz4;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class OutlineKt {
    public static final void clipOutline(re0 re0Var, a05 a05Var, n45 n45Var) {
        re0Var.getClass();
        a05Var.getClass();
        if (a05Var instanceof yz4) {
            re0.r(re0Var, ((yz4) a05Var).a);
            return;
        }
        if (a05Var instanceof zz4) {
            n45Var.getClass();
            ((wg) n45Var).i();
            n45.b(n45Var, ((zz4) a05Var).a);
            re0Var.k(n45Var);
            return;
        }
        if (a05Var instanceof xz4) {
            re0Var.k(((xz4) a05Var).a);
        } else {
            ed0.b();
        }
    }
}
