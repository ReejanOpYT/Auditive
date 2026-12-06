package io.ktor.client.engine.cio;

import defpackage.ax2;
import defpackage.bx2;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class CIOEngineContainer implements ax2 {
    private final bx2 factory = CIO.INSTANCE;

    @Override // defpackage.ax2
    public bx2 getFactory() {
        return this.factory;
    }

    public String toString() {
        return "CIO";
    }
}
