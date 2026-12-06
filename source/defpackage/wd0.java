package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wd0 implements oe3, Serializable, dg3 {
    public static final Object NO_RECEIVER = vd0.i;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient oe3 reflected;
    private final String signature;

    public wd0(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.oe3
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.oe3
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public oe3 compute() {
        oe3 oe3Var = this.reflected;
        if (oe3Var != null) {
            return oe3Var;
        }
        oe3 oe3VarComputeReflected = computeReflected();
        this.reflected = oe3VarComputeReflected;
        return oe3VarComputeReflected;
    }

    public oe3 computeReflected() {
        dt5.a.getClass();
        return this;
    }

    @Override // defpackage.dg3
    public GenericDeclaration findJavaDeclaration() {
        qe3 owner = getOwner();
        String signature = getSignature();
        signature.getClass();
        if (!(owner instanceof dl0)) {
            return null;
        }
        String strC0 = wv6.C0(signature, '(');
        if (strC0.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + owner + '/' + signature);
        }
        Method[] declaredMethods = ((dl0) owner).b().getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (ua3.m(method.getName(), strC0)) {
                StringBuilder sb = new StringBuilder();
                sb.append(method.getName());
                sb.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                for (Class<?> cls : parameterTypes) {
                    cls.getClass();
                    pd1.l(sb, cls);
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                returnType.getClass();
                pd1.l(sb, returnType);
                if (sb.toString().equals(signature)) {
                    return method;
                }
            }
        }
        return null;
    }

    @Override // defpackage.ne3
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public qe3 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return dt5.a(cls);
        }
        dt5.a.getClass();
        return new y05(cls);
    }

    @Override // defpackage.oe3
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract oe3 getReflected();

    @Override // defpackage.oe3
    public df3 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.oe3
    public List<mh7> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.oe3
    public hf3 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.oe3
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.oe3
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.oe3
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // defpackage.oe3
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
