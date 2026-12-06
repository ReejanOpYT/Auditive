package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f14 implements b14 {
    public final Matcher a;
    public final CharSequence b;
    public final e14 c;
    public d14 d;

    public f14(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new e14(this, (byte) 0);
    }

    public final List a() {
        d14 d14Var = this.d;
        if (d14Var != null) {
            return d14Var;
        }
        d14 d14Var2 = new d14(this);
        this.d = d14Var2;
        return d14Var2;
    }

    public final f83 b() {
        Matcher matcher = this.a;
        return zc1.S(matcher.start(), matcher.end());
    }

    public final String c() {
        String strGroup = this.a.group();
        strGroup.getClass();
        return strGroup;
    }

    public final f14 d() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        return ob1.q(matcher2, iEnd, charSequence);
    }
}
