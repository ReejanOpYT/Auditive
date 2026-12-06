package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pi0 implements CharSequence {
    public final int i;
    public final int m;
    public String n;
    public final /* synthetic */ qi0 o;

    public pi0(qi0 qi0Var, int i, int i2) {
        this.o = qi0Var;
        this.i = i;
        this.m = i2;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        int i2 = this.i + i;
        if (i < 0) {
            ed0.d(gn4.l(i, "index is negative: "));
            return (char) 0;
        }
        if (i2 < this.m) {
            return this.o.c(i2);
        }
        StringBuilder sbS = gn4.s(i, "index (", ") should be less than length (");
        sbS.append(length());
        sbS.append(')');
        throw new IllegalArgumentException(sbS.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence.length() == length()) {
                int length = length();
                for (int i = 0; i < length; i++) {
                    if (this.o.c(this.i + i) != charSequence.charAt(i)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.n;
        if (str != null) {
            return str.hashCode();
        }
        int iC = 0;
        for (int i = this.i; i < this.m; i++) {
            iC = (iC * 31) + this.o.c(i);
        }
        return iC;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.m - this.i;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        if (i < 0) {
            ed0.d(gn4.l(i, "start is negative: "));
            return null;
        }
        if (i > i2) {
            throw new IllegalArgumentException(("start (" + i + ") should be less or equal to end (" + i2 + ')').toString());
        }
        int i3 = this.m;
        int i4 = this.i;
        if (i2 > i3 - i4) {
            lo0.k(length(), 41, "end should be less than length (");
            return null;
        }
        if (i == i2) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        return new pi0(this.o, i + i4, i4 + i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.n;
        if (str != null) {
            return str;
        }
        String string = this.o.b(this.i, this.m).toString();
        this.n = string;
        return string;
    }
}
