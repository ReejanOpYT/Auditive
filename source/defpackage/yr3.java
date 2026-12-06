package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yr3 {
    public static final pm5 a;

    static {
        Object dx5Var;
        try {
            ClassLoader classLoader = w16.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof pm5) {
                        dx5Var = (pm5) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof qc1)) {
                    i++;
                }
                dx5Var = null;
                break;
            }
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        pm5 gr1Var = (pm5) (dx5Var instanceof dx5 ? null : dx5Var);
        if (gr1Var == null) {
            gr1Var = new gr1(new xr3((byte) 0), (byte) 1);
        }
        a = gr1Var;
    }
}
