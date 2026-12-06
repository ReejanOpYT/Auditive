package defpackage;

import java.text.CharacterIterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zi0 implements CharacterIterator {
    public final CharSequence i;
    public final int m;
    public int n = 0;

    public zi0(CharSequence charSequence, int i) {
        this.i = charSequence;
        this.m = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.n;
        if (i == this.m) {
            return (char) 65535;
        }
        return this.i.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.n = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.m;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.n;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.m;
        if (i == 0) {
            this.n = i;
            return (char) 65535;
        }
        int i2 = i - 1;
        this.n = i2;
        return this.i.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.n + 1;
        this.n = i;
        int i2 = this.m;
        if (i < i2) {
            return this.i.charAt(i);
        }
        this.n = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.n;
        if (i <= 0) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.n = i2;
        return this.i.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.m || i < 0) {
            ed0.j("invalid position");
            return (char) 0;
        }
        this.n = i;
        return current();
    }
}
