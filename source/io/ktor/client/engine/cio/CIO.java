package io.ktor.client.engine.cio;

import defpackage.bx2;
import defpackage.sf2;
import defpackage.uw2;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class CIO implements bx2 {
    public static final CIO INSTANCE = new CIO();

    private CIO() {
    }

    @Override // defpackage.bx2
    public uw2 create(sf2 sf2Var) {
        sf2Var.getClass();
        CIOEngineConfig cIOEngineConfig = new CIOEngineConfig();
        sf2Var.invoke(cIOEngineConfig);
        return new CIOEngine(cIOEngineConfig);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof CIO);
    }

    public int hashCode() {
        return 1717340481;
    }

    public String toString() {
        return "CIO";
    }
}
