package org.mozilla.javascript;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Predicate {
    public final /* synthetic */ byte a;

    public /* synthetic */ a(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return CodeGenerator.lambda$visitObjectLiteral$0(obj);
            default:
                return NativeProxy.lambda$getIds$0(obj);
        }
    }
}
