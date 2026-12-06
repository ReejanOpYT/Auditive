package com.metrolist.innertubex.extraction;

import defpackage.ed0;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class PlayerRequestBudget {
    private int remaining;

    public PlayerRequestBudget(int i) {
        if (i > 0) {
            this.remaining = i;
        } else {
            ed0.j("Player request budget must be positive");
            throw null;
        }
    }

    public final synchronized void consume() {
        int i = this.remaining;
        if (i <= 0) {
            throw new IllegalStateException("Player request budget exhausted");
        }
        this.remaining = i - 1;
    }

    public final int getRemaining() {
        return this.remaining;
    }
}
