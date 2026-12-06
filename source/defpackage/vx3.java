package defpackage;

import java.util.function.IntPredicate;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vx3 implements IntPredicate {
    @Override // java.util.function.IntPredicate
    public final boolean test(int i) {
        return Character.isLetter(i) && Character.UnicodeScript.of(i) != Character.UnicodeScript.LATIN;
    }
}
