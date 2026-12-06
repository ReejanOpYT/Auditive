package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ub3 implements Iterator {
    public static final ub3 i;
    public static final /* synthetic */ ub3[] m;

    static {
        ub3 ub3Var = new ub3("INSTANCE", 0);
        i = ub3Var;
        m = new ub3[]{ub3Var};
    }

    public static ub3 valueOf(String str) {
        return (ub3) Enum.valueOf(ub3.class, str);
    }

    public static ub3[] values() {
        return (ub3[]) m.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("no calls to next() since the last call to remove()");
    }
}
