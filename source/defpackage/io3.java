package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class io3 implements Iterator, se3 {
    public final CharSequence i;
    public byte m;
    public int n;
    public int o;
    public int p;

    public io3(CharSequence charSequence) {
        this.i = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        byte b = this.m;
        if (b != 0) {
            return b == 1;
        }
        if (this.p < 0) {
            this.m = (byte) 2;
            return false;
        }
        CharSequence charSequence = this.i;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.n; i3 < length2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i3 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i3;
                this.m = (byte) 1;
                this.p = i;
                this.o = length;
                return true;
            }
        }
        i = -1;
        this.m = (byte) 1;
        this.p = i;
        this.o = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            hs6.l();
            return null;
        }
        this.m = (byte) 0;
        int i = this.o;
        int i2 = this.n;
        this.n = this.p + i;
        return this.i.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
