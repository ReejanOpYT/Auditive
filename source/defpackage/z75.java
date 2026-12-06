package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z75 {
    public final lz0 a;
    public final Context b;
    public final n86 c;
    public final ms3 d;
    public TextClassifier f;
    public final cn4 e = new cn4();
    public final r35 g = jm6.k(null);
    public final Object h = new Object();

    public z75(lz0 lz0Var, Context context, n86 n86Var, ms3 ms3Var) {
        this.a = lz0Var;
        this.b = context;
        this.c = n86Var;
        this.d = ms3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(CharSequence charSequence, long j, TextClassifier textClassifier, dy0 dy0Var) throws Throwable {
        w75 w75Var;
        long j2;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        cn4 cn4Var;
        Object obj;
        Object obj2;
        p37 p37VarB;
        Object obj3;
        an4 an4Var;
        if (dy0Var instanceof w75) {
            w75Var = (w75) dy0Var;
            int i = w75Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                w75Var.r = i - Integer.MIN_VALUE;
            } else {
                w75Var = new w75(this, dy0Var);
            }
        } else {
            w75Var = new w75(this, dy0Var);
        }
        Object obj4 = w75Var.p;
        int i2 = w75Var.r;
        r35 r35Var = this.g;
        Unit unit = Unit.a;
        cn4 cn4Var2 = this.e;
        vz0 vz0Var = vz0.i;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        j2 = w75Var.o;
                        cn4 cn4Var3 = w75Var.n;
                        textClassifier2 = (TextClassifier) w75Var.m;
                        charSequence2 = (CharSequence) w75Var.i;
                        mt.R(obj4);
                        cn4Var = cn4Var3;
                    } else {
                        if (i2 != 2) {
                            ed0.l("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        an4 an4Var2 = (an4) w75Var.m;
                        p37VarB = (p37) w75Var.i;
                        mt.R(obj4);
                        obj3 = null;
                        an4Var = an4Var2;
                    }
                    r35Var.setValue(p37VarB);
                    return unit;
                }
                mt.R(obj4);
                w75Var.i = charSequence;
                w75Var.m = textClassifier;
                w75Var.n = cn4Var2;
                j2 = j;
                w75Var.o = j2;
                w75Var.r = 1;
                if (cn4Var2.c(w75Var) == vz0Var) {
                    return vz0Var;
                }
                charSequence2 = charSequence;
                textClassifier2 = textClassifier;
                cn4Var = cn4Var2;
                r35Var.setValue(p37VarB);
                return unit;
            } finally {
                an4Var.e(obj3);
            }
            p37 p37Var = (p37) r35Var.getValue();
            if (p37Var != null) {
                try {
                    if (b77.b(j2, p37Var.b) && ua3.m(charSequence2, p37Var.a)) {
                        cn4Var.e(null);
                        return unit;
                    }
                    obj2 = null;
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    cn4Var.e(obj);
                    throw th;
                }
            } else {
                obj2 = null;
            }
            cn4Var.e(obj2);
            p37VarB = b(charSequence2, j2, textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, b77.f(j2), b77.e(j2)).setDefaultLocales(c()).build()));
            w75Var.i = p37VarB;
            w75Var.m = cn4Var2;
            obj3 = null;
            w75Var.n = null;
            w75Var.r = 2;
            Object objC = cn4Var2.c(w75Var);
            an4Var = cn4Var2;
            if (objC == vz0Var) {
                return vz0Var;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
    }

    public final p37 b(CharSequence charSequence, long j, TextClassification textClassification) {
        Icon icon;
        int size = textClassification.getActions().size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            RemoteAction remoteAction = textClassification.getActions().get(i);
            RemoteAction remoteAction2 = remoteAction;
            Drawable drawableLoadDrawable = null;
            if (i != 0 && !remoteAction2.shouldShowIcon()) {
                remoteAction = null;
            }
            RemoteAction remoteAction3 = remoteAction;
            if (remoteAction3 != null && (icon = remoteAction3.getIcon()) != null) {
                drawableLoadDrawable = icon.loadDrawable(this.b);
            }
            arrayList.add(drawableLoadDrawable);
        }
        return new p37(charSequence, j, textClassification, arrayList);
    }

    public final LocaleList c() {
        ms3 ms3Var = this.d;
        if (ms3Var == null) {
            return new LocaleList(((ls3) m75.a.M().i.get(0)).a);
        }
        ArrayList arrayList = new ArrayList(pn0.S(ms3Var, 10));
        Iterator it = ms3Var.i.iterator();
        while (it.hasNext()) {
            arrayList.add(((ls3) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
