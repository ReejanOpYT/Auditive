package org.jsoup.select;

import defpackage.h20;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Function;
import org.jsoup.internal.SoftPool;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.LeafNode;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.NodeIterator;
import org.jsoup.nodes.TextNode;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
abstract class StructuralEvaluator extends Evaluator {
    final Evaluator evaluator;
    final ThreadLocal<Map<Node, Map<Node, Boolean>>> threadMemo = ThreadLocal.withInitial(new h20(11));
    boolean wantsNodes;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class Ancestor extends StructuralEvaluator {
        public Ancestor(Evaluator evaluator) {
            super(evaluator);
        }

        @Override // org.jsoup.select.Evaluator
        public int cost() {
            return this.evaluator.cost() * 8;
        }

        @Override // org.jsoup.select.StructuralEvaluator
        public boolean evaluateMatch(Element element, Node node) {
            if (element == node) {
                return false;
            }
            do {
                node = node.parent();
                if (node == null) {
                    break;
                }
                if (memoMatches(element, node)) {
                    return true;
                }
            } while (node != element);
            return false;
        }

        public String toString() {
            return String.format("%s ", this.evaluator);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class Has extends StructuralEvaluator {
        static final SoftPool<NodeIterator<Node>> NodeIterPool = new SoftPool<>(new c());
        private final boolean checkSiblings;

        public Has(Evaluator evaluator) {
            super(evaluator);
            this.checkSiblings = evalWantsSiblings(evaluator);
        }

        private static boolean evalWantsSiblings(Evaluator evaluator) {
            if (!(evaluator instanceof CombiningEvaluator)) {
                return false;
            }
            for (Evaluator evaluator2 : ((CombiningEvaluator) evaluator).evaluators) {
                if ((evaluator2 instanceof PreviousSibling) || (evaluator2 instanceof ImmediatePreviousSibling)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ NodeIterator lambda$static$0() {
            return new NodeIterator(new TextNode(VideoStream.RESOLUTION_UNKNOWN), Node.class);
        }

        @Override // org.jsoup.select.Evaluator
        public int cost() {
            return this.evaluator.cost() * 10;
        }

        @Override // org.jsoup.select.StructuralEvaluator
        public boolean evaluateMatch(Element element, Node node) {
            return false;
        }

        @Override // org.jsoup.select.StructuralEvaluator, org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: matches */
        public boolean lambda$asPredicate$0(Element element, Element element2) {
            if (this.checkSiblings) {
                for (Element elementFirstElementSibling = element2.firstElementSibling(); elementFirstElementSibling != null; elementFirstElementSibling = elementFirstElementSibling.nextElementSibling()) {
                    if (elementFirstElementSibling != element2 && this.evaluator.lambda$asPredicate$0(element2, elementFirstElementSibling)) {
                        return true;
                    }
                }
            }
            NodeIterator<Node> nodeIteratorBorrow = NodeIterPool.borrow();
            nodeIteratorBorrow.restart(element2);
            while (nodeIteratorBorrow.hasNext()) {
                try {
                    Node next = nodeIteratorBorrow.next();
                    if (next != element2 && this.evaluator.lambda$asNodePredicate$1(element2, next)) {
                        return true;
                    }
                } finally {
                    NodeIterPool.release(nodeIteratorBorrow);
                }
            }
            NodeIterPool.release(nodeIteratorBorrow);
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", this.evaluator);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class ImmediateParentRun extends StructuralEvaluator {
        int cost;
        final ArrayList<Evaluator> evaluators;

        public ImmediateParentRun(Evaluator evaluator) {
            super(evaluator);
            ArrayList<Evaluator> arrayList = new ArrayList<>();
            this.evaluators = arrayList;
            this.cost = 2;
            arrayList.add(evaluator);
            this.cost = evaluator.cost() + this.cost;
        }

        public void add(Evaluator evaluator) {
            this.evaluators.add(evaluator);
            this.cost = evaluator.cost() + this.cost;
            this.wantsNodes = evaluator.wantsNodes() | this.wantsNodes;
        }

        @Override // org.jsoup.select.Evaluator
        public int cost() {
            return this.cost;
        }

        @Override // org.jsoup.select.StructuralEvaluator
        public boolean evaluateMatch(Element element, Node node) {
            if (node == element) {
                return false;
            }
            for (int size = this.evaluators.size() - 1; size >= 0; size--) {
                if (node == null || !this.evaluators.get(size).lambda$asNodePredicate$1(element, node)) {
                    return false;
                }
                node = node.parent();
            }
            return true;
        }

        @Override // org.jsoup.select.StructuralEvaluator, org.jsoup.select.Evaluator
        public void reset() {
            Iterator<Evaluator> it = this.evaluators.iterator();
            while (it.hasNext()) {
                it.next().reset();
            }
            super.reset();
        }

        public String toString() {
            return StringUtil.join(this.evaluators, " > ");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class ImmediatePreviousSibling extends StructuralEvaluator {
        public ImmediatePreviousSibling(Evaluator evaluator) {
            super(evaluator);
        }

        @Override // org.jsoup.select.Evaluator
        public int cost() {
            return this.evaluator.cost() + 2;
        }

        @Override // org.jsoup.select.StructuralEvaluator
        public boolean evaluateMatch(Element element, Node node) {
            if (element == node) {
                return false;
            }
            Node nodePreviousSibling = this.wantsNodes ? node.previousSibling() : node.previousElementSibling();
            return nodePreviousSibling != null && memoMatches(element, nodePreviousSibling);
        }

        public String toString() {
            return String.format("%s + ", this.evaluator);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class Is extends StructuralEvaluator {
        public Is(Evaluator evaluator) {
            super(evaluator);
        }

        @Override // org.jsoup.select.Evaluator
        public int cost() {
            return this.evaluator.cost() + 2;
        }

        @Override // org.jsoup.select.StructuralEvaluator
        public boolean evaluateMatch(Element element, Node node) {
            return this.evaluator.lambda$asNodePredicate$1(element, node);
        }

        public String toString() {
            return String.format(":is(%s)", this.evaluator);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class Not extends StructuralEvaluator {
        public Not(Evaluator evaluator) {
            super(evaluator);
        }

        @Override // org.jsoup.select.Evaluator
        public int cost() {
            return this.evaluator.cost() + 2;
        }

        @Override // org.jsoup.select.StructuralEvaluator
        public boolean evaluateMatch(Element element, Node node) {
            return !memoMatches(element, node);
        }

        public String toString() {
            return String.format(":not(%s)", this.evaluator);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class PreviousSibling extends StructuralEvaluator {
        public PreviousSibling(Evaluator evaluator) {
            super(evaluator);
        }

        @Override // org.jsoup.select.Evaluator
        public int cost() {
            return this.evaluator.cost() * 3;
        }

        @Override // org.jsoup.select.StructuralEvaluator
        public boolean evaluateMatch(Element element, Node node) {
            if (element == node) {
                return false;
            }
            for (Node nodeFirstSibling = node.firstSibling(); nodeFirstSibling != null && nodeFirstSibling != node; nodeFirstSibling = nodeFirstSibling.nextSibling()) {
                if (memoMatches(element, nodeFirstSibling)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("%s ~ ", this.evaluator);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static class Root extends Evaluator {
        @Override // org.jsoup.select.Evaluator
        public int cost() {
            return 1;
        }

        @Override // org.jsoup.select.Evaluator
        /* JADX INFO: renamed from: matches */
        public boolean lambda$asPredicate$0(Element element, Element element2) {
            return element == element2;
        }

        public String toString() {
            return ">";
        }
    }

    public StructuralEvaluator(Evaluator evaluator) {
        this.evaluator = evaluator;
        this.wantsNodes = evaluator.wantsNodes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$memoMatches$0(Node node) {
        return new WeakHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$memoMatches$1(Element element, Node node) {
        return Boolean.valueOf(this.evaluator.lambda$asNodePredicate$1(element, node));
    }

    public abstract boolean evaluateMatch(Element element, Node node);

    @Override // org.jsoup.select.Evaluator
    /* JADX INFO: renamed from: matches */
    public boolean lambda$asPredicate$0(Element element, Element element2) {
        return evaluateMatch(element, element2);
    }

    public boolean memoMatches(final Element element, Node node) {
        return this.threadMemo.get().computeIfAbsent(element, new a((byte) 2)).computeIfAbsent(node, new Function() { // from class: org.jsoup.select.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.lambda$memoMatches$1(element, (Node) obj);
            }
        }).booleanValue();
    }

    @Override // org.jsoup.select.Evaluator
    public void reset() {
        this.threadMemo.remove();
        this.evaluator.reset();
        super.reset();
    }

    @Override // org.jsoup.select.Evaluator
    public boolean wantsNodes() {
        return this.wantsNodes;
    }

    @Override // org.jsoup.select.Evaluator
    public boolean matches(Element element, LeafNode leafNode) {
        return evaluateMatch(element, leafNode);
    }
}
