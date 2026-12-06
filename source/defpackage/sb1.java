package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sb1 extends le4 {
    public final int i = lt4.f(this);
    public le4 m;

    public final void j0(mb1 mb1Var) {
        le4 node = mb1Var.getNode();
        if (node != mb1Var) {
            le4 le4Var = mb1Var instanceof le4 ? (le4) mb1Var : null;
            le4 parent$ui = le4Var != null ? le4Var.getParent$ui() : null;
            if (node == getNode() && ua3.m(parent$ui, this)) {
                return;
            }
            ed0.l("Cannot delegate to an already delegated node");
            return;
        }
        if (node.isAttached()) {
            c43.b("Cannot delegate to an already attached node");
        }
        node.setAsDelegateTo$ui(getNode());
        int kindSet$ui = getKindSet$ui();
        int iG = lt4.g(node);
        node.setKindSet$ui(iG);
        int kindSet$ui2 = getKindSet$ui();
        int i = iG & 2;
        if (i != 0 && (kindSet$ui2 & 2) != 0 && !(this instanceof ci3)) {
            c43.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + node);
        }
        node.setChild$ui(this.m);
        this.m = node;
        node.setParent$ui(this);
        l0(iG | getKindSet$ui(), false);
        if (isAttached()) {
            if (i == 0 || (kindSet$ui & 2) != 0) {
                updateCoordinator$ui(getCoordinator$ui());
            } else {
                gt4 gt4Var = nb1.J(this).Q;
                getNode().updateCoordinator$ui(null);
                gt4Var.g();
            }
            node.markAsAttached$ui();
            node.runAttachLifecycle$ui();
            lt4.a(node);
        }
    }

    public final void k0(mb1 mb1Var) {
        le4 le4Var = null;
        for (le4 child$ui = this.m; child$ui != null; child$ui = child$ui.getChild$ui()) {
            if (child$ui == mb1Var) {
                if (child$ui.isAttached()) {
                    xl4 xl4Var = lt4.a;
                    if (!child$ui.isAttached()) {
                        c43.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    lt4.b(child$ui, -1, 2);
                    child$ui.runDetachLifecycle$ui();
                    child$ui.markAsDetached$ui();
                }
                child$ui.setAsDelegateTo$ui(child$ui);
                child$ui.setAggregateChildKindSet$ui(0);
                if (le4Var == null) {
                    this.m = child$ui.getChild$ui();
                } else {
                    le4Var.setChild$ui(child$ui.getChild$ui());
                }
                child$ui.setChild$ui(null);
                child$ui.setParent$ui(null);
                int kindSet$ui = getKindSet$ui();
                int iG = lt4.g(this);
                l0(iG, true);
                if (isAttached() && (kindSet$ui & 2) != 0 && (iG & 2) == 0) {
                    gt4 gt4Var = nb1.J(this).Q;
                    getNode().updateCoordinator$ui(null);
                    gt4Var.g();
                    return;
                }
                return;
            }
            le4Var = child$ui;
        }
        lo0.m(mb1Var, "Could not find delegate: ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [le4] */
    /* JADX WARN: Type inference failed for: r2v2, types: [le4] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void l0(int i, boolean z) {
        le4 child$ui;
        int kindSet$ui = getKindSet$ui();
        setKindSet$ui(i);
        if (kindSet$ui != i) {
            if (getNode() == this) {
                setAggregateChildKindSet$ui(i);
            }
            if (isAttached()) {
                le4 node = getNode();
                ?? parent$ui = this;
                while (parent$ui != 0) {
                    i |= parent$ui.getKindSet$ui();
                    parent$ui.setKindSet$ui(i);
                    if (parent$ui == node) {
                        break;
                    } else {
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                if (z && parent$ui == node) {
                    i = lt4.g(node);
                    node.setKindSet$ui(i);
                }
                int aggregateChildKindSet$ui = i | ((parent$ui == 0 || (child$ui = parent$ui.getChild$ui()) == null) ? 0 : child$ui.getAggregateChildKindSet$ui());
                for (?? parent$ui2 = parent$ui; parent$ui2 != 0; parent$ui2 = parent$ui2.getParent$ui()) {
                    aggregateChildKindSet$ui |= parent$ui2.getKindSet$ui();
                    parent$ui2.setAggregateChildKindSet$ui(aggregateChildKindSet$ui);
                }
            }
        }
    }

    @Override // defpackage.le4
    public final void markAsAttached$ui() {
        super.markAsAttached$ui();
        for (le4 child$ui = this.m; child$ui != null; child$ui = child$ui.getChild$ui()) {
            child$ui.updateCoordinator$ui(getCoordinator$ui());
            if (!child$ui.isAttached()) {
                child$ui.markAsAttached$ui();
            }
        }
    }

    @Override // defpackage.le4
    public final void markAsDetached$ui() {
        for (le4 child$ui = this.m; child$ui != null; child$ui = child$ui.getChild$ui()) {
            child$ui.markAsDetached$ui();
        }
        super.markAsDetached$ui();
    }

    @Override // defpackage.le4
    public final void reset$ui() {
        super.reset$ui();
        for (le4 child$ui = this.m; child$ui != null; child$ui = child$ui.getChild$ui()) {
            child$ui.reset$ui();
        }
    }

    @Override // defpackage.le4
    public final void runAttachLifecycle$ui() {
        for (le4 child$ui = this.m; child$ui != null; child$ui = child$ui.getChild$ui()) {
            child$ui.runAttachLifecycle$ui();
        }
        super.runAttachLifecycle$ui();
    }

    @Override // defpackage.le4
    public final void runDetachLifecycle$ui() {
        super.runDetachLifecycle$ui();
        for (le4 child$ui = this.m; child$ui != null; child$ui = child$ui.getChild$ui()) {
            child$ui.runDetachLifecycle$ui();
        }
    }

    @Override // defpackage.le4
    public final void setAsDelegateTo$ui(le4 le4Var) {
        super.setAsDelegateTo$ui(le4Var);
        for (le4 child$ui = this.m; child$ui != null; child$ui = child$ui.getChild$ui()) {
            child$ui.setAsDelegateTo$ui(le4Var);
        }
    }

    @Override // defpackage.le4
    public final void updateCoordinator$ui(kt4 kt4Var) {
        super.updateCoordinator$ui(kt4Var);
        for (le4 child$ui = this.m; child$ui != null; child$ui = child$ui.getChild$ui()) {
            child$ui.updateCoordinator$ui(kt4Var);
        }
    }
}
