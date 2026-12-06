package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class td3 extends LinkedHashMap {
    /* JADX WARN: Multi-variable type inference failed */
    public final wc3 a(String str) {
        wc3 wc3Var = new wc3();
        V v = get(str);
        return v instanceof wc3 ? (wc3) v : wc3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(String str) {
        V v = get(str);
        if (v instanceof Boolean) {
            return ((Boolean) v).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int c(int i, String str) {
        V v = get(str);
        return v instanceof Number ? ((Number) v).intValue() : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d(long j, String str) {
        V v = get(str);
        return v instanceof Number ? ((Number) v).longValue() : j;
    }

    public final td3 e(String str) {
        return f(str, new td3());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final td3 f(String str, td3 td3Var) {
        V v = get(str);
        return v instanceof td3 ? (td3) v : td3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String g(String str, String str2) {
        V v = get(str);
        return v instanceof String ? (String) v : str2;
    }

    public final boolean h(String str) {
        return containsKey(str) && get(str) == 0;
    }
}
