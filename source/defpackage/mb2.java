package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mb2 {
    public static final ho6 a = new ho6(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final bm6 d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new qv5());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new bm6(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((gb2) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static lb2 b(String str, Context context, List list, int i) {
        int i2;
        Typeface typefaceA;
        ho6 ho6Var = a;
        jl6.a("getFontSync");
        try {
            Typeface typeface = (Typeface) ho6Var.h(str);
            if (typeface != null) {
                lb2 lb2Var = new lb2(typeface);
                Trace.endSection();
                return lb2Var;
            }
            try {
                cc2 cc2VarA = fb2.a(context, list);
                List list2 = cc2VarA.b;
                boolean z = cc2VarA.c;
                if (!z) {
                    dc2[] dc2VarArr = (dc2[]) list2.get(0);
                    if (dc2VarArr == null || dc2VarArr.length == 0) {
                        i2 = 1;
                    } else {
                        int length = dc2VarArr.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                i2 = 0;
                                break;
                            }
                            int i4 = dc2VarArr[i3].e;
                            if (i4 != 0) {
                                if (i4 >= 0) {
                                    i2 = i4;
                                    break;
                                }
                                i2 = -3;
                                break;
                            }
                            i3++;
                        }
                    }
                } else {
                    if (!z) {
                        i2 = -3;
                        break;
                    }
                    i2 = -2;
                }
                if (i2 != 0) {
                    lb2 lb2Var2 = new lb2(i2);
                    Trace.endSection();
                    return lb2Var2;
                }
                if (list2.size() > 1) {
                    m17 m17Var = qh7.a;
                    jl6.a("TypefaceCompat.createFromFontInfoWithFallback");
                    try {
                        qh7.a.getClass();
                        typefaceA = m17.b(context, list2, i);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    typefaceA = qh7.a(context, (dc2[]) list2.get(0), i);
                }
                if (typefaceA == null) {
                    lb2 lb2Var3 = new lb2(-3);
                    Trace.endSection();
                    return lb2Var3;
                }
                ho6Var.m(str, typefaceA);
                lb2 lb2Var4 = new lb2(typefaceA);
                Trace.endSection();
                return lb2Var4;
            } catch (PackageManager.NameNotFoundException unused) {
                lb2 lb2Var5 = new lb2(-1);
                Trace.endSection();
                return lb2Var5;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }
}
