package defpackage;

import java.io.Serializable;
import java.security.SecureRandom;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t75 extends h2 implements Serializable {
    public final SecureRandom n;

    public t75(SecureRandom secureRandom) {
        this.n = secureRandom;
    }

    @Override // defpackage.h2
    public final Random i() {
        return this.n;
    }
}
