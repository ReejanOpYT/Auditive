package com.dokar.quickjs;

import defpackage.dw6;
import defpackage.io3;
import defpackage.it6;
import defpackage.on0;
import defpackage.wv6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class QuickJsException extends Exception {
    private final Integer columnNumber;
    private final String fileName;
    private final Integer lineNumber;
    private final it6 location;
    private final String message;
    private final String stack;

    public QuickJsException(String str, String str2) {
        it6 it6Var;
        int i;
        Integer num;
        this.message = str;
        this.stack = str2;
        if (str2 != null) {
            io3 io3Var = new io3(str2);
            it6Var = null;
            while (io3Var.hasNext()) {
                String strN0 = wv6.n0("at ", wv6.I0((String) io3Var.next()).toString());
                boolean z = dw6.B(strN0, ")", false) && wv6.Q(strN0, '(');
                strN0 = z ? wv6.T(1, wv6.A0('(', strN0, strN0)) : strN0;
                if (strN0.length() != 0 && !strN0.equals("native")) {
                    List listT0 = wv6.t0(strN0, new char[]{':'}, 6);
                    int size = listT0.size();
                    Integer numN = listT0.size() > 1 ? dw6.N((String) on0.t0(listT0)) : null;
                    if (numN != null) {
                        Integer numN2 = listT0.size() > 2 ? dw6.N((String) listT0.get(listT0.size() - 2)) : null;
                        if (numN2 != null) {
                            int i2 = size - 2;
                            num = numN;
                            numN = numN2;
                            i = i2;
                        } else {
                            i = size - 1;
                            num = null;
                        }
                    } else {
                        numN = null;
                        i = size;
                        num = null;
                    }
                    String strS0 = on0.s0(listT0.subList(0, i), ":", null, null, null, 62);
                    if (strS0.length() == 0) {
                        continue;
                    } else if (numN != null) {
                        it6Var = new it6(strS0, numN, num);
                        break;
                    } else if (z && it6Var == null) {
                        it6Var = new it6(strS0, null, null);
                    }
                }
            }
        } else {
            it6Var = null;
        }
        this.location = it6Var;
        this.fileName = it6Var != null ? it6Var.a : null;
        this.lineNumber = it6Var != null ? it6Var.b : null;
        this.columnNumber = it6Var != null ? it6Var.c : null;
    }

    public final Integer getColumnNumber() {
        return this.columnNumber;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.message;
    }

    public final String getStack() {
        return this.stack;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QuickJsException(String str) {
        this(str, null, 2, 0 == true ? 1 : 0);
    }

    public /* synthetic */ QuickJsException(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
