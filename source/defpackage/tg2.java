package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tg2 extends wd0 implements rg2, re3 {
    private final int arity;

    public tg2(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
    }

    @Override // defpackage.wd0
    public oe3 computeReflected() {
        dt5.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tg2) {
            tg2 tg2Var = (tg2) obj;
            return getName().equals(tg2Var.getName()) && getSignature().equals(tg2Var.getSignature()) && ua3.m(getBoundReceiver(), tg2Var.getBoundReceiver()) && ua3.m(getOwner(), tg2Var.getOwner());
        }
        if (obj instanceof re3) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.rg2
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.wd0
    public re3 getReflected() {
        oe3 oe3VarCompute = compute();
        if (oe3VarCompute != this) {
            return (re3) oe3VarCompute;
        }
        throw new yz0("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.re3
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.re3
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.re3
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.re3
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.wd0, defpackage.oe3
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        oe3 oe3VarCompute = compute();
        if (oe3VarCompute != this) {
            return oe3VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
