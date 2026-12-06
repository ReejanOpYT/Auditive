package org.jsoup.select;

import java.util.function.Function;
import org.jsoup.nodes.Node;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function {
    public final /* synthetic */ byte a;

    public /* synthetic */ a(byte b) {
        this.a = b;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return new StructuralEvaluator.Is((Evaluator) obj);
            case 1:
                return new StructuralEvaluator.Has((Evaluator) obj);
            default:
                return StructuralEvaluator.lambda$memoMatches$0((Node) obj);
        }
    }
}
