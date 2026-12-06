package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kh2 {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final boolean a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i = nl7.a;
            int i2 = Integer.parseInt(strGroup, 16);
            int i3 = Integer.parseInt(matcher.group(2), 16);
            if (i2 <= 0 && i3 <= 0) {
                return false;
            }
            this.a = i2;
            this.b = i3;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void b(ob4 ob4Var) {
        int i = 0;
        while (true) {
            nb4[] nb4VarArr = ob4Var.i;
            if (i >= nb4VarArr.length) {
                return;
            }
            nb4 nb4Var = nb4VarArr[i];
            if (nb4Var instanceof gp0) {
                gp0 gp0Var = (gp0) nb4Var;
                if ("iTunSMPB".equals(gp0Var.n) && a(gp0Var.o)) {
                    return;
                }
            } else if (nb4Var instanceof ea3) {
                ea3 ea3Var = (ea3) nb4Var;
                if ("com.apple.iTunes".equals(ea3Var.m) && "iTunSMPB".equals(ea3Var.n) && a(ea3Var.o)) {
                    return;
                }
            } else {
                continue;
            }
            i++;
        }
    }
}
