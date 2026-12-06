package defpackage;

import java.util.function.Predicate;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Evaluator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zv1 implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Evaluator b;
    public final /* synthetic */ Element c;

    public /* synthetic */ zv1(Evaluator evaluator, Element element, byte b) {
        this.a = b;
        this.b = evaluator;
        this.c = element;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        byte b = this.a;
        Element element = this.c;
        Evaluator evaluator = this.b;
        switch (b) {
            case 0:
                return evaluator.lambda$asNodePredicate$1(element, (Node) obj);
            default:
                return evaluator.lambda$asPredicate$0(element, (Element) obj);
        }
    }
}
