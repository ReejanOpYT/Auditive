package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h2 extends uo5 {
    @Override // defpackage.uo5
    public final int a(int i) {
        return (i().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.uo5
    public final double b() {
        return i().nextDouble();
    }

    @Override // defpackage.uo5
    public final int c() {
        return i().nextInt();
    }

    @Override // defpackage.uo5
    public final int d(int i) {
        return i().nextInt(i);
    }

    @Override // defpackage.uo5
    public final long f() {
        return i().nextLong();
    }

    public Random i() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        threadLocalRandomCurrent.getClass();
        return threadLocalRandomCurrent;
    }
}
