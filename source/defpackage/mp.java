package defpackage;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class mp {
    public static final Class[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {R.attr.onClick};
    public static final String[] d = {"android.widget.", "android.view.", "android.webkit."};
    public static final bm6 e = new bm6(0);
    public final Object[] a = new Object[2];

    public an a(Context context, AttributeSet attributeSet) {
        return new an(context, attributeSet);
    }

    public cn b(Context context, AttributeSet attributeSet) {
        return new cn(context, attributeSet, com.auditive.app.R.attr.buttonStyle);
    }

    public dn c(Context context, AttributeSet attributeSet) {
        return new dn(context, attributeSet);
    }

    public fo d(Context context, AttributeSet attributeSet) {
        return new fo(context, attributeSet);
    }

    public fp e(Context context, AttributeSet attributeSet) {
        return new fp(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String strConcat;
        bm6 bm6Var = e;
        Constructor constructor = (Constructor) bm6Var.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(b);
            bm6Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.a);
    }
}
