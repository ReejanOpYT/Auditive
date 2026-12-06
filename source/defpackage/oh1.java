package defpackage;

import android.text.TextUtils;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.Month;
import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class oh1 implements zs1, gy6 {
    public final /* synthetic */ byte i;
    public String m;

    public oh1(String str, byte b) {
        this.i = b;
        switch (b) {
            case 3:
                str.getClass();
                this.m = str;
                return;
            case 4:
            default:
                str.getClass();
                this.m = str;
                if (str.length() > 0) {
                    return;
                }
                ed0.l("Date parser pattern shouldn't be empty.");
                throw null;
            case 5:
                if (TextUtils.isEmpty(str)) {
                    cr4.m();
                    throw null;
                }
                this.m = str;
                return;
        }
    }

    public static void b(vn vnVar, char c, String str) {
        Object next;
        if (c != '*') {
            if (c == 'M') {
                Month.m.getClass();
                Iterator it = Month.o.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((Month) next).i.equals(str));
                Month month = (Month) next;
                if (month == null) {
                    throw new IllegalStateException("Invalid month: ".concat(str).toString());
                }
                vnVar.f = month;
                return;
            }
            if (c == 'Y') {
                vnVar.g = Integer.valueOf(Integer.parseInt(str));
                return;
            }
            if (c == 'd') {
                vnVar.e = Integer.valueOf(Integer.parseInt(str));
                return;
            }
            if (c == 'h') {
                vnVar.d = Integer.valueOf(Integer.parseInt(str));
                return;
            }
            if (c == 'm') {
                vnVar.c = Integer.valueOf(Integer.parseInt(str));
                return;
            }
            if (c == 's') {
                vnVar.b = Integer.valueOf(Integer.parseInt(str));
                return;
            }
            if (c == 'z') {
                if (str.equals("GMT")) {
                    return;
                }
                ed0.l("Check failed.");
            } else {
                for (int i = 0; i < str.length(); i++) {
                    if (str.charAt(i) != c) {
                        ed0.l("Check failed.");
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static oh1 c(y35 y35Var) {
        String str;
        y35Var.G(2);
        int iU = y35Var.u();
        int i = iU >> 1;
        int iU2 = ((y35Var.u() >> 3) & 31) | ((iU & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else {
            if (i != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(".0");
        sb.append(i);
        return new oh1((byte) 0, ph7.e(iU2, iU2 >= 10 ? "." : ".0", sb), 0 == true ? 1 : 0);
    }

    public void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.m);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public GMTDate d(String str) {
        vn vnVar = new vn((byte) 6);
        String str2 = this.m;
        char cCharAt = str2.charAt(0);
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i2 < str2.length()) {
            try {
                if (str2.charAt(i2) == cCharAt) {
                    i2++;
                } else {
                    int i4 = (i + i2) - i3;
                    b(vnVar, cCharAt, str.substring(i, i4));
                    try {
                        cCharAt = str2.charAt(i2);
                        i3 = i2;
                        i2++;
                        i = i4;
                    } catch (Throwable unused) {
                        i = i4;
                        StringBuilder sbR = oj5.r(i, "Failed to parse date string: \"", str, "\" at index ", ". Pattern: \"");
                        sbR.append(str2);
                        sbR.append('\"');
                        throw new eb3(sbR.toString());
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (i < str.length()) {
            b(vnVar, cCharAt, str.substring(i));
        }
        Integer num = (Integer) vnVar.b;
        num.getClass();
        int iIntValue = num.intValue();
        Integer num2 = (Integer) vnVar.c;
        num2.getClass();
        int iIntValue2 = num2.intValue();
        Integer num3 = (Integer) vnVar.d;
        num3.getClass();
        int iIntValue3 = num3.intValue();
        Integer num4 = (Integer) vnVar.e;
        num4.getClass();
        int iIntValue4 = num4.intValue();
        Month month = (Month) vnVar.f;
        if (month == null) {
            ua3.s0("month");
            throw null;
        }
        Integer num5 = (Integer) vnVar.g;
        num5.getClass();
        return a51.a(iIntValue, iIntValue2, iIntValue3, iIntValue4, month, num5.intValue());
    }

    @Override // defpackage.zs1
    public Object e() {
        return this;
    }

    @Override // defpackage.gy6
    public String h() {
        return this.m;
    }

    @Override // defpackage.gy6
    public void n(fy6 fy6Var) {
    }

    public String toString() {
        switch (this.i) {
            case 4:
                return oj5.o(new StringBuilder("Phase('"), this.m, "')");
            case 8:
                return "<" + this.m + '>';
            default:
                return super.toString();
        }
    }

    @Override // defpackage.zs1
    public boolean v(CharSequence charSequence, int i, int i2, sh7 sh7Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.m)) {
            return true;
        }
        sh7Var.c = (sh7Var.c & 3) | 4;
        return false;
    }

    public /* synthetic */ oh1(byte b, String str, boolean z) {
        this.i = b;
        this.m = str;
    }
}
