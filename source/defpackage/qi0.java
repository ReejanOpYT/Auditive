package defpackage;

import java.util.ArrayList;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qi0 implements CharSequence, Appendable {
    public final ev4 i;
    public ArrayList m;
    public char[] n;
    public String o;
    public boolean p;
    public int q;
    public int r;

    public qi0() {
        ev4 ev4Var = ui0.a;
        ev4Var.getClass();
        this.i = ev4Var;
    }

    public final char[] a(int i) {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            char[] cArr = this.n;
            cArr.getClass();
            return (char[]) arrayList.get(i / cArr.length);
        }
        if (i >= 2048) {
            f(i);
            throw null;
        }
        char[] cArr2 = this.n;
        if (cArr2 != null) {
            return cArr2;
        }
        f(i);
        throw null;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            return this;
        }
        int i3 = i;
        while (i3 < i2) {
            char[] cArrD = d();
            int length = cArrD.length;
            int i4 = this.q;
            int i5 = length - i4;
            int iMin = Math.min(i2 - i3, i4);
            for (int i6 = 0; i6 < iMin; i6++) {
                cArrD[i5 + i6] = charSequence.charAt(i3 + i6);
            }
            i3 += iMin;
            this.q -= iMin;
        }
        this.o = null;
        this.r = (i2 - i) + this.r;
        return this;
    }

    public final CharSequence b(int i, int i2) {
        if (i == i2) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        StringBuilder sb = new StringBuilder(i2 - i);
        for (int i3 = i - (i % 2048); i3 < i2; i3 += 2048) {
            char[] cArrA = a(i3);
            int iMin = Math.min(i2 - i3, 2048);
            for (int iMax = Math.max(0, i - i3); iMax < iMin; iMax++) {
                sb.append(cArrA[iMax]);
            }
        }
        return sb;
    }

    public final char c(int i) {
        char[] cArrA = a(i);
        char[] cArr = this.n;
        cArr.getClass();
        return cArrA[i % cArr.length];
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        if (i < 0) {
            ed0.d(gn4.l(i, "index is negative: "));
            return (char) 0;
        }
        if (i < this.r) {
            return c(i);
        }
        ed0.d(oj5.n(gn4.s(i, "index ", " is not in range [0, "), this.r, ')'));
        return (char) 0;
    }

    public final char[] d() {
        if (this.q != 0) {
            char[] cArr = this.n;
            cArr.getClass();
            return cArr;
        }
        char[] cArr2 = (char[]) this.i.o();
        char[] cArr3 = this.n;
        this.n = cArr2;
        this.q = cArr2.length;
        this.p = false;
        if (cArr3 != null) {
            ArrayList arrayList = this.m;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.m = arrayList;
                arrayList.add(cArr3);
            }
            arrayList.add(cArr2);
        }
        return cArr2;
    }

    public final void e() {
        ArrayList arrayList = this.m;
        ev4 ev4Var = this.i;
        if (arrayList != null) {
            this.n = null;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ev4Var.U(arrayList.get(i));
            }
        } else {
            char[] cArr = this.n;
            if (cArr != null) {
                ev4Var.U(cArr);
            }
            this.n = null;
        }
        this.p = true;
        this.m = null;
        this.o = null;
        this.r = 0;
        this.q = 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (this.r == charSequence.length()) {
                int i = this.r;
                for (int i2 = 0; i2 < i; i2++) {
                    if (c(i2) != charSequence.charAt(i2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i) {
        if (this.p) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" is not in range [0; ");
        char[] cArr = this.n;
        cArr.getClass();
        sb.append(cArr.length - this.q);
        sb.append(')');
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final int hashCode() {
        String str = this.o;
        if (str != null) {
            return str.hashCode();
        }
        int i = this.r;
        int iC = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iC = (iC * 31) + c(i2);
        }
        return iC;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.r;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(("startIndex (" + i + ") should be less or equal to endIndex (" + i2 + ')').toString());
        }
        if (i < 0) {
            ed0.d(gn4.l(i, "startIndex is negative: "));
            return null;
        }
        if (i2 <= this.r) {
            return new pi0(this, i, i2);
        }
        ed0.d(oj5.n(gn4.s(i2, "endIndex (", ") is greater than length ("), this.r, ')'));
        return null;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.o;
        if (str != null) {
            return str;
        }
        String string = b(0, this.r).toString();
        this.o = string;
        return string;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        char[] cArrD = d();
        char[] cArr = this.n;
        cArr.getClass();
        int length = cArr.length;
        int i = this.q;
        cArrD[length - i] = c;
        this.o = null;
        this.q = i - 1;
        this.r++;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }
}
