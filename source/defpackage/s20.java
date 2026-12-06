package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s20 implements cy0, wz0, Serializable {
    private final cy0<Object> completion;

    public s20(cy0 cy0Var) {
        this.completion = cy0Var;
    }

    public cy0<Unit> create(cy0<?> cy0Var) {
        cy0Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public wz0 getCallerFrame() {
        cy0<Object> cy0Var = this.completion;
        if (cy0Var instanceof wz0) {
            return (wz0) cy0Var;
        }
        return null;
    }

    public final cy0<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        e51 e51Var = (e51) getClass().getAnnotation(e51.class);
        String str = null;
        if (e51Var == null || e51Var.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? e51Var.l()[iIntValue] : -1;
        dm0 dm0Var = o90.q;
        dm0 dm0Var2 = o90.r;
        if (dm0Var2 == null) {
            try {
                dm0 dm0Var3 = new dm0((Object) Class.class.getDeclaredMethod("getModule", null), (Object) getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), (Object) getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), (byte) 15);
                o90.r = dm0Var3;
                dm0Var2 = dm0Var3;
            } catch (Exception unused2) {
                o90.r = dm0Var;
                dm0Var2 = dm0Var;
            }
        }
        if (dm0Var2 != dm0Var && (method = (Method) dm0Var2.m) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = (Method) dm0Var2.n) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) dm0Var2.o;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = e51Var.c();
        } else {
            strC = str + '/' + e51Var.c();
        }
        return new StackTraceElement(strC, e51Var.m(), e51Var.f(), i);
    }

    public Object invokeSuspend(Object obj) {
        mt.R(obj);
        return obj;
    }

    public void releaseIntercepted() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.cy0
    public final void resumeWith(Object obj) {
        ?? r2 = this;
        while (true) {
            s20 s20Var = (s20) r2;
            cy0<Object> cy0Var = s20Var.completion;
            cy0Var.getClass();
            try {
                obj = s20Var.invokeSuspend(obj);
                if (obj == vz0.i) {
                    return;
                }
            } catch (Throwable th) {
                obj = new dx5(th);
            }
            s20Var.releaseIntercepted();
            if (!(cy0Var instanceof s20)) {
                cy0Var.resumeWith(obj);
                return;
            }
            r2 = cy0Var;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public cy0<Unit> create(Object obj, cy0<?> cy0Var) {
        cy0Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
