package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gt5 implements Serializable {
    public final Pattern i;

    public gt5(String str, Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((ht5) it.next()).i;
        }
        Pattern patternCompile = Pattern.compile(str, nb1.o(i));
        patternCompile.getClass();
        this.i = patternCompile;
    }

    public static f14 b(gt5 gt5Var, CharSequence charSequence) {
        gt5Var.getClass();
        charSequence.getClass();
        Matcher matcher = gt5Var.i.matcher(charSequence);
        matcher.getClass();
        return ob1.q(matcher, 0, charSequence);
    }

    public static nh1 c(gt5 gt5Var, CharSequence charSequence) {
        gt5Var.getClass();
        charSequence.getClass();
        if (charSequence.length() >= 0) {
            return new nh1(new cf2((Object) gt5Var, (Object) charSequence, (byte) 28), ft5.i, (byte) 2);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + charSequence.length());
    }

    public final boolean a(String str) {
        str.getClass();
        return this.i.matcher(str).find();
    }

    public final f14 d(String str) {
        str.getClass();
        Matcher matcher = this.i.matcher(str);
        matcher.getClass();
        if (matcher.matches()) {
            return new f14(matcher, str);
        }
        return null;
    }

    public final boolean e(CharSequence charSequence) {
        charSequence.getClass();
        return this.i.matcher(charSequence).matches();
    }

    public final String f(CharSequence charSequence, sf2 sf2Var) {
        charSequence.getClass();
        Matcher matcher = this.i.matcher(charSequence);
        matcher.getClass();
        int i = 0;
        f14 f14VarQ = ob1.q(matcher, 0, charSequence);
        if (f14VarQ == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, i, f14VarQ.b().i);
            sb.append((CharSequence) sf2Var.invoke(f14VarQ));
            i = f14VarQ.b().m + 1;
            f14VarQ = f14VarQ.d();
            if (i >= length) {
                break;
            }
        } while (f14VarQ != null);
        if (i < length) {
            sb.append(charSequence, i, length);
        }
        return sb.toString();
    }

    public final String g(CharSequence charSequence, String str) {
        charSequence.getClass();
        String strReplaceAll = this.i.matcher(charSequence).replaceAll(str);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final List h(int i, String str) {
        str.getClass();
        wv6.r0(i);
        Matcher matcher = this.i.matcher(str);
        if (i == 1 || !matcher.find()) {
            return o90.D(str.toString());
        }
        int i2 = 10;
        if (i > 0 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i3 >= 0 && arrayList.size() == i3) {
                break;
            }
        } while (matcher.find());
        arrayList.add(str.subSequence(iEnd, str.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String string = this.i.toString();
        string.getClass();
        return string;
    }

    public gt5(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.i = patternCompile;
    }

    public gt5(String str, ht5 ht5Var) {
        Pattern patternCompile = Pattern.compile(str, nb1.o(ht5Var.i));
        patternCompile.getClass();
        this.i = patternCompile;
    }
}
