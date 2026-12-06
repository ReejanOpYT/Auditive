package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class le4 implements mb1 {
    public static final int $stable = 8;
    private le4 child;
    private kt4 coordinator;
    private qf2 detachedListener;
    private boolean insertedNodeAwaitingAttachForInvalidation;
    private boolean isAttached;
    private int kindSet;
    private boolean onAttachRunExpected;
    private boolean onDetachRunExpected;
    private jv4 ownerScope;
    private le4 parent;
    private uz0 scope;
    private boolean updatedNodeAwaitingAttachForInvalidation;
    private le4 node = this;
    private int aggregateChildKindSet = -1;

    public static /* synthetic */ void getNode$annotations() {
    }

    public static /* synthetic */ void getShouldAutoInvalidate$annotations() {
    }

    public final int getAggregateChildKindSet$ui() {
        return this.aggregateChildKindSet;
    }

    public final le4 getChild$ui() {
        return this.child;
    }

    public final kt4 getCoordinator$ui() {
        return this.coordinator;
    }

    public final uz0 getCoroutineScope() {
        uz0 uz0Var = this.scope;
        if (uz0Var != null) {
            return uz0Var;
        }
        jc0 jc0VarB = oe.b(((ae) nb1.K(this)).getCoroutineContext().R(new hc3((fc3) ((ae) nb1.K(this)).getCoroutineContext().T(yr1.v))));
        this.scope = jc0VarB;
        return jc0VarB;
    }

    public final qf2 getDetachedListener$ui() {
        return this.detachedListener;
    }

    public final boolean getInsertedNodeAwaitingAttachForInvalidation$ui() {
        return this.insertedNodeAwaitingAttachForInvalidation;
    }

    public final int getKindSet$ui() {
        return this.kindSet;
    }

    @Override // defpackage.mb1
    public final le4 getNode() {
        return this.node;
    }

    public final jv4 getOwnerScope$ui() {
        return this.ownerScope;
    }

    public final le4 getParent$ui() {
        return this.parent;
    }

    public boolean getShouldAutoInvalidate() {
        return true;
    }

    public final boolean getUpdatedNodeAwaitingAttachForInvalidation$ui() {
        return this.updatedNodeAwaitingAttachForInvalidation;
    }

    public final boolean isAttached() {
        return this.isAttached;
    }

    /* JADX INFO: renamed from: isKind-H91voCI$ui, reason: not valid java name */
    public final boolean m184isKindH91voCI$ui(int i) {
        return (getKindSet$ui() & i) != 0;
    }

    public boolean m() {
        return isAttached();
    }

    public void markAsAttached$ui() {
        if (this.isAttached) {
            c43.b("node attached multiple times");
        }
        if (!(this.coordinator != null)) {
            c43.b("attach invoked on a node without a coordinator");
        }
        this.isAttached = true;
        this.onAttachRunExpected = true;
    }

    public void markAsDetached$ui() {
        if (!this.isAttached) {
            c43.b("Cannot detach a node that is not attached");
        }
        if (this.onAttachRunExpected) {
            c43.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.onDetachRunExpected) {
            c43.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.isAttached = false;
        uz0 uz0Var = this.scope;
        if (uz0Var != null) {
            oe.j(uz0Var, new qe4("The Modifier.Node was detached", (byte) 2));
            this.scope = null;
        }
    }

    public void onAttach() {
    }

    public void onDetach() {
    }

    public void onReset() {
    }

    public void reset$ui() {
        if (!this.isAttached) {
            c43.b("reset() called on an unattached node");
        }
        onReset();
    }

    public void runAttachLifecycle$ui() {
        if (!this.isAttached) {
            c43.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.onAttachRunExpected) {
            c43.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.onAttachRunExpected = false;
        onAttach();
        this.onDetachRunExpected = true;
    }

    public void runDetachLifecycle$ui() {
        if (!this.isAttached) {
            c43.b("node detached multiple times");
        }
        if (this.coordinator == null) {
            c43.b("detach invoked on a node without a coordinator");
        }
        if (!this.onDetachRunExpected) {
            c43.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.onDetachRunExpected = false;
        qf2 qf2Var = this.detachedListener;
        if (qf2Var != null) {
            qf2Var.b();
        }
        onDetach();
    }

    public final void setAggregateChildKindSet$ui(int i) {
        this.aggregateChildKindSet = i;
    }

    public void setAsDelegateTo$ui(le4 le4Var) {
        this.node = le4Var;
    }

    public final void setChild$ui(le4 le4Var) {
        this.child = le4Var;
    }

    public final void setDetachedListener$ui(qf2 qf2Var) {
        this.detachedListener = qf2Var;
    }

    public final void setInsertedNodeAwaitingAttachForInvalidation$ui(boolean z) {
        this.insertedNodeAwaitingAttachForInvalidation = z;
    }

    public final void setKindSet$ui(int i) {
        this.kindSet = i;
    }

    public final void setOwnerScope$ui(jv4 jv4Var) {
        this.ownerScope = jv4Var;
    }

    public final void setParent$ui(le4 le4Var) {
        this.parent = le4Var;
    }

    public final void setUpdatedNodeAwaitingAttachForInvalidation$ui(boolean z) {
        this.updatedNodeAwaitingAttachForInvalidation = z;
    }

    public final void sideEffect(qf2 qf2Var) {
        bm4 bm4Var = ((ae) nb1.K(this)).B0;
        if (bm4Var.g(qf2Var) >= 0) {
            return;
        }
        bm4Var.a(qf2Var);
    }

    public void updateCoordinator$ui(kt4 kt4Var) {
        this.coordinator = kt4Var;
    }
}
