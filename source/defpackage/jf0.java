package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jf0 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ String o;

    public /* synthetic */ jf0(String str, String str2, String str3, byte b) {
        this.i = b;
        this.m = str;
        this.n = str2;
        this.o = str3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        boolean z;
        byte b = this.i;
        boolean z2 = false;
        String str = this.o;
        String str2 = this.n;
        String str3 = this.m;
        switch (b) {
            case 0:
                se0 se0Var = (se0) obj;
                String str4 = se0Var.f;
                String str5 = se0Var.e;
                str3.getClass();
                str2.getClass();
                String str6 = se0Var.d;
                boolean z3 = str6 == null || wv6.f0(str3) || ua3.m(te0.b(str6), te0.b(str3));
                ArrayList arrayListC = te0.c(str2);
                ArrayList<String> arrayListC2 = te0.c(str5 == null ? VideoStream.RESOLUTION_UNKNOWN : str5);
                if (str5 == null || wv6.f0(str2)) {
                    z = true;
                } else {
                    if (!arrayListC.isEmpty() && !arrayListC2.isEmpty()) {
                        if (!arrayListC.isEmpty()) {
                            Iterator it = arrayListC.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str7 = (String) it.next();
                                    if (!arrayListC2.isEmpty()) {
                                        for (String str8 : arrayListC2) {
                                            if (ua3.m(str8, str7) || wv6.P(str8, str7, false) || wv6.P(str7, str8, false)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                    z = false;
                }
                boolean z4 = str4 == null || wv6.f0(str4) || str == null || wv6.f0(str) || ua3.m(te0.b(str4), te0.b(str));
                if (z3 && z && z4) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            default:
                kw7 kw7Var = (kw7) obj;
                kw7Var.getClass();
                String str9 = kw7Var.a;
                if (!wv6.f0(str9)) {
                    if (str9.equals(str3)) {
                        z2 = true;
                    } else {
                        gt5 gt5Var = x67.a;
                        if (x67.c(kw7Var.b, str2, str)) {
                            z2 = true;
                        }
                    }
                }
                return Boolean.valueOf(z2);
        }
    }
}
