package defpackage;

import java.util.regex.Pattern;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gr7 {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final y35 a = new y35();
    public final StringBuilder b = new StringBuilder();

    public static String a(y35 y35Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = y35Var.b;
        int i2 = y35Var.c;
        while (i < i2 && !z) {
            char c2 = (char) y35Var.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        y35Var.G(i - y35Var.b);
        return sb.toString();
    }

    public static String b(y35 y35Var, StringBuilder sb) {
        c(y35Var);
        if (y35Var.a() == 0) {
            return null;
        }
        String strA = a(y35Var, sb);
        if (!VideoStream.RESOLUTION_UNKNOWN.equals(strA)) {
            return strA;
        }
        return VideoStream.RESOLUTION_UNKNOWN + ((char) y35Var.u());
    }

    public static void c(y35 y35Var) {
        while (true) {
            for (boolean z = true; y35Var.a() > 0 && z; z = false) {
                int i = y35Var.b;
                byte[] bArr = y35Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    y35Var.G(1);
                } else {
                    int i2 = y35Var.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            y35Var.G(i2 - y35Var.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
