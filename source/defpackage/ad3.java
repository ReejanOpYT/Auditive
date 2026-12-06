package defpackage;

import java.util.Stack;

/* JADX INFO: loaded from: classes3.dex */
public final class ad3 {
    public Stack a;
    public td3 b;

    public final void a() {
        Stack stack = this.a;
        if (stack.size() == 1) {
            throw new dq0("Cannot end the root object or array");
        }
        stack.pop();
    }

    public final void b(String str) {
        td3 td3Var = new td3();
        d(td3Var, str);
        this.a.push(td3Var);
    }

    public final void c(int i, String str) {
        d(Integer.valueOf(i), str);
    }

    public final void d(Object obj, String str) {
        try {
            ((td3) this.a.peek()).put(str, obj);
        } catch (ClassCastException unused) {
            throw new dq0("Attempted to write a keyed value to a JsonArray");
        }
    }

    public final void e(String str, boolean z) {
        d(Boolean.valueOf(z), str);
    }
}
