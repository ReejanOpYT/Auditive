package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class de1 implements Executor {
    public static final de1 i;
    public static final /* synthetic */ de1[] m;

    static {
        de1 de1Var = new de1("INSTANCE", 0);
        i = de1Var;
        m = new de1[]{de1Var};
    }

    public static de1 valueOf(String str) {
        return (de1) Enum.valueOf(de1.class, str);
    }

    public static de1[] values() {
        return (de1[]) m.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
