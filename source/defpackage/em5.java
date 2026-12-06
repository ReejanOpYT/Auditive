package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class em5 extends wd0 implements cf3 {
    private final boolean syntheticJavaProperty;

    public em5(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = false;
    }

    @Override // defpackage.wd0
    public oe3 compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof em5) {
            em5 em5Var = (em5) obj;
            return getOwner().equals(em5Var.getOwner()) && getName().equals(em5Var.getName()) && getSignature().equals(em5Var.getSignature()) && ua3.m(getBoundReceiver(), em5Var.getBoundReceiver());
        }
        if (obj instanceof cf3) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.wd0
    public cf3 getReflected() {
        if (this.syntheticJavaProperty) {
            ed0.h("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        oe3 oe3VarCompute = compute();
        if (oe3VarCompute != this) {
            return (cf3) oe3VarCompute;
        }
        throw new yz0("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.cf3
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // defpackage.cf3
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        oe3 oe3VarCompute = compute();
        if (oe3VarCompute != this) {
            return oe3VarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
