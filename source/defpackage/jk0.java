package defpackage;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class jk0 {
    public boolean a;
    public Object b;

    public jk0() {
        this.b = new SparseBooleanArray();
    }

    public void a(int i) {
        l5.j(!this.a);
        ((SparseBooleanArray) this.b).append(i, true);
    }

    public c72 b() {
        l5.j(!this.a);
        this.a = true;
        return new c72((SparseBooleanArray) this.b);
    }

    public void c() {
        this.a = true;
    }

    public void d() {
        this.a = false;
    }

    public void e() {
        this.a = false;
    }

    public void f(byte b) {
        ((v9) this.b).q(String.valueOf(b));
    }

    public void g(char c) {
        v9 v9Var = (v9) this.b;
        v9Var.i(v9Var.m, 1);
        char[] cArr = (char[]) v9Var.n;
        int i = v9Var.m;
        v9Var.m = i + 1;
        cArr[i] = c;
    }

    public void h(int i) {
        ((v9) this.b).q(String.valueOf(i));
    }

    public void i(long j) {
        ((v9) this.b).q(String.valueOf(j));
    }

    public void j(short s) {
        ((v9) this.b).q(String.valueOf(s));
    }

    public void k(String str) {
        byte b;
        str.getClass();
        v9 v9Var = (v9) this.b;
        v9Var.i(v9Var.m, str.length() + 2);
        char[] cArr = (char[]) v9Var.n;
        int i = v9Var.m;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = qv6.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    v9Var.i(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = qv6.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) v9Var.n)[i4] = cCharAt;
                        i4 = i6;
                    } else if (b == 1) {
                        String str2 = qv6.a[cCharAt];
                        str2.getClass();
                        v9Var.i(i4, str2.length());
                        str2.getChars(0, str2.length(), (char[]) v9Var.n, i4);
                        int length3 = str2.length() + i4;
                        v9Var.m = length3;
                        i4 = length3;
                    } else {
                        char[] cArr2 = (char[]) v9Var.n;
                        cArr2[i4] = '\\';
                        cArr2[i4 + 1] = (char) b;
                        i4 += 2;
                        v9Var.m = i4;
                    }
                }
                v9Var.i(i4, 1);
                ((char[]) v9Var.n)[i4] = '\"';
                v9Var.m = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        v9Var.m = i3 + 1;
    }

    public void l() {
    }

    public void m() {
    }

    public /* synthetic */ jk0(Object obj) {
        this.b = obj;
        this.a = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jk0(ag7 ag7Var, int i) {
        this.b = ag7Var;
        this.a = i;
    }
}
