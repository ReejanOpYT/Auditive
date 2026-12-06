package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xo {
    public final /* synthetic */ byte a;
    public int b;
    public int c;
    public Object d;
    public Object e;

    public xo(CharSequence charSequence, int i, Locale locale) {
        this.a = (byte) 3;
        this.d = charSequence;
        if (charSequence.length() < 0) {
            d43.a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            d43.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.b = Math.max(0, -50);
        this.c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new zi0(charSequence, i));
    }

    public synchronized void a(long j, Object obj) {
        int i = this.c;
        if (i > 0) {
            if (j <= ((long[]) this.d)[((this.b + i) - 1) % ((Object[]) this.e).length]) {
                synchronized (this) {
                    this.b = 0;
                    this.c = 0;
                    Arrays.fill((Object[]) this.e, (Object) null);
                }
            }
        }
        d();
        int i2 = this.b;
        int i3 = this.c;
        Object[] objArr = (Object[]) this.e;
        int length = (i2 + i3) % objArr.length;
        ((long[]) this.d)[length] = j;
        objArr[length] = obj;
        this.c = i3 + 1;
    }

    public void b(final int i) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: nw5
            @Override // java.lang.Runnable
            public final void run() {
                this.i.m(i);
            }
        });
    }

    public void c(int i) {
        int i2 = this.b;
        int i3 = this.c;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbR = g21.r(i, i2, "Invalid offset: ", ". Valid range is [", " , ");
        sbR.append(i3);
        sbR.append("]");
        d43.a(sbR.toString());
    }

    public void d() {
        int length = ((Object[]) this.e).length;
        if (this.c < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        Object[] objArr = new Object[i];
        int i2 = this.b;
        int i3 = length - i2;
        System.arraycopy((long[]) this.d, i2, jArr, 0, i3);
        System.arraycopy((Object[]) this.e, this.b, objArr, 0, i3);
        int i4 = this.b;
        if (i4 > 0) {
            System.arraycopy((long[]) this.d, 0, jArr, i3, i4);
            System.arraycopy((Object[]) this.e, 0, objArr, i3, this.b);
        }
        this.d = jArr;
        this.e = objArr;
        this.b = 0;
    }

    public int e() {
        zk0 zk0Var = (zk0) this.e;
        String str = (String) this.d;
        if (zk0Var == null) {
            return str.length();
        }
        return (zk0Var.b - zk0Var.c()) + (str.length() - (this.c - this.b));
    }

    public boolean f(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!os1.d()) {
                    return false;
                }
                os1 os1VarA = os1.a();
                if (os1VarA.c() != 1 || os1VarA.b(charSequence, i3) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean g(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return ic6.p(Character.codePointBefore((CharSequence) this.d, i));
    }

    public boolean h(int i) {
        c(i);
        if (!((BreakIterator) this.e).isBoundary(i)) {
            return false;
        }
        if (j(i) && j(i - 1) && j(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.d).length() - 1 || !(i(i) || i(i + 1));
    }

    public boolean i(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = i - 1;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (ua3.m(unicodeBlockOf, unicodeBlock) && ua3.m(Character.UnicodeBlock.of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return ua3.m(Character.UnicodeBlock.of(charSequence.charAt(i)), unicodeBlock) && ua3.m(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    public boolean j(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!os1.d()) {
                return false;
            }
            os1 os1VarA = os1.a();
            if (os1VarA.c() != 1 || os1VarA.b(charSequence, i) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean k(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        return ic6.p(Character.codePointAt((CharSequence) this.d, i));
    }

    public int l(int i) {
        c(i);
        int iFollowing = ((BreakIterator) this.e).following(i);
        return (j(iFollowing + (-1)) && j(iFollowing) && !i(iFollowing)) ? l(iFollowing) : iFollowing;
    }

    public void m(int i) {
    }

    public void n(Typeface typeface) {
        int i = this.b;
        if (i != -1) {
            typeface = cp.a(typeface, i, (this.c & 2) != 0);
        }
        dp dpVar = (dp) this.e;
        WeakReference weakReference = (WeakReference) this.d;
        if (dpVar.m) {
            dpVar.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                WeakHashMap weakHashMap = vo7.a;
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = dpVar.j;
                if (zIsAttachedToWindow) {
                    textView.post(new yo(textView, typeface, i2, (byte) 0));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }

    public Object o() {
        l5.j(this.c > 0);
        Object[] objArr = (Object[]) this.e;
        int i = this.b;
        Object obj = objArr[i];
        objArr[i] = null;
        this.b = (i + 1) % objArr.length;
        this.c--;
        return obj;
    }

    public int p(int i) {
        c(i);
        int iPreceding = ((BreakIterator) this.e).preceding(i);
        return (j(iPreceding) && f(iPreceding) && !i(iPreceding)) ? p(iPreceding) : iPreceding;
    }

    public void q(int i, int i2, String str) {
        if (i > i2) {
            d43.a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            d43.a("start must be non-negative, but was " + i);
        }
        zk0 zk0Var = (zk0) this.e;
        if (zk0Var == null) {
            int iMax = Math.max(255, str.length() + Token.CASE);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.d).length() - i2, 64);
            String str2 = (String) this.d;
            int i3 = i - iMin;
            str2.getClass();
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.d;
            int i4 = iMax - iMin2;
            int i5 = iMin2 + i2;
            str3.getClass();
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            zk0 zk0Var2 = new zk0((byte) 4);
            zk0Var2.b = iMax;
            zk0Var2.e = cArr;
            zk0Var2.c = length;
            zk0Var2.d = i4;
            this.e = zk0Var2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > zk0Var.b - zk0Var.c()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            q(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > zk0Var.c()) {
            int iC = length2 - zk0Var.c();
            int i9 = zk0Var.b;
            do {
                i9 *= 2;
            } while (i9 - zk0Var.b < iC);
            char[] cArr2 = new char[i9];
            System.arraycopy((char[]) zk0Var.e, 0, cArr2, 0, zk0Var.c);
            int i10 = zk0Var.b;
            int i11 = zk0Var.d;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            System.arraycopy((char[]) zk0Var.e, i11, cArr2, i13, (i12 + i11) - i11);
            zk0Var.e = cArr2;
            zk0Var.b = i9;
            zk0Var.d = i13;
        }
        int i14 = zk0Var.c;
        if (i7 < i14 && i8 <= i14) {
            int i15 = i14 - i8;
            char[] cArr3 = (char[]) zk0Var.e;
            System.arraycopy(cArr3, i8, cArr3, zk0Var.d - i15, i15);
            zk0Var.c = i7;
            zk0Var.d -= i15;
        } else if (i7 >= i14 || i8 < i14) {
            int iC2 = zk0Var.c() + i7;
            int iC3 = zk0Var.c() + i8;
            int i16 = zk0Var.d;
            int i17 = iC2 - i16;
            char[] cArr4 = (char[]) zk0Var.e;
            System.arraycopy(cArr4, i16, cArr4, zk0Var.c, i17);
            i7 = zk0Var.c + i17;
            zk0Var.c = i7;
            zk0Var.d = iC3;
        } else {
            zk0Var.d = zk0Var.c() + i8;
            zk0Var.c = i7;
        }
        str.getChars(0, str.length(), (char[]) zk0Var.e, i7);
        zk0Var.c = str.length() + zk0Var.c;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                zk0 zk0Var = (zk0) this.e;
                String str = (String) this.d;
                if (zk0Var == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.b);
                sb.append((char[]) zk0Var.e, 0, zk0Var.c);
                char[] cArr = (char[]) zk0Var.e;
                int i = zk0Var.d;
                sb.append(cArr, i, zk0Var.b - i);
                String str2 = (String) this.d;
                sb.append((CharSequence) str2, this.c, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public xo(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.d = new long[10];
                this.e = new Object[10];
                break;
        }
    }

    public xo(dp dpVar, int i, int i2, WeakReference weakReference) {
        this.a = (byte) 0;
        this.e = dpVar;
        this.b = i;
        this.c = i2;
        this.d = weakReference;
    }
}
