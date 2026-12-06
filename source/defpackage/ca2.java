package defpackage;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.jsoup.internal.SharedConstants;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ca2 implements z92 {
    public final ae a;
    public final ae b;
    public final x92 d;
    public vl4 f;
    public pa2 h;
    public final pa2 c = new pa2(2, null, 14);
    public final ba2 e = new ba2(this);
    public final bm4 g = new bm4(1);

    public ca2(ae aeVar, ae aeVar2) {
        this.a = aeVar;
        this.b = aeVar2;
        this.d = new x92(this, aeVar2);
    }

    public final boolean b(boolean z) {
        gt4 gt4Var;
        if (g() != null) {
            pa2 pa2VarG = g();
            j(null);
            if (pa2VarG != null) {
                ka2 ka2Var = ka2.i;
                ka2 ka2Var2 = ka2.n;
                pa2VarG.k0(ka2Var, ka2Var2);
                if (!pa2VarG.getNode().isAttached()) {
                    c43.b("visitAncestors called on an unattached node");
                }
                le4 parent$ui = pa2VarG.getNode().getParent$ui();
                ki3 ki3VarJ = nb1.J(pa2VarG);
                while (ki3VarJ != null) {
                    if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & 1024) != 0) {
                        while (parent$ui != null) {
                            if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                                le4 le4VarF = parent$ui;
                                qm4 qm4Var = null;
                                while (le4VarF != null) {
                                    if (le4VarF instanceof pa2) {
                                        ((pa2) le4VarF).k0(ka2.m, ka2Var2);
                                    } else if ((le4VarF.getKindSet$ui() & 1024) != 0 && (le4VarF instanceof sb1)) {
                                        int i = 0;
                                        for (le4 child$ui = ((sb1) le4VarF).m; child$ui != null; child$ui = child$ui.getChild$ui()) {
                                            if ((child$ui.getKindSet$ui() & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    le4VarF = child$ui;
                                                } else {
                                                    if (qm4Var == null) {
                                                        qm4Var = new qm4(new le4[16]);
                                                    }
                                                    if (le4VarF != null) {
                                                        qm4Var.b(le4VarF);
                                                        le4VarF = null;
                                                    }
                                                    qm4Var.b(child$ui);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    le4VarF = nb1.F(qm4Var);
                                }
                            }
                            parent$ui = parent$ui.getParent$ui();
                        }
                    }
                    ki3VarJ = ki3VarJ.w();
                    parent$ui = (ki3VarJ == null || (gt4Var = ki3VarJ.Q) == null) ? null : gt4Var.e;
                }
            }
        }
        return true;
    }

    public final boolean c(int i, boolean z, boolean z2) {
        int iOrdinal;
        boolean z3 = true;
        if (z || (iOrdinal = ob1.C(this.c, i).ordinal()) == 0) {
            b(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                ed0.b();
                return false;
            }
            z3 = false;
        }
        if (z3 && z2) {
            d();
        }
        return z3;
    }

    public final void d() {
        ae aeVar = this.a;
        if (aeVar.isFocused() || aeVar.hasFocus()) {
            aeVar.clearFocus();
        } else if (aeVar.hasFocus()) {
            View viewFindFocus = aeVar.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            aeVar.clearFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x018b A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0199 A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:316:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:323:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:336:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0192 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x017b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0084 A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[ADDED_TO_REGION, LOOP:12: B:39:0x0090->B:67:0x00e4, LOOP_START, PHI: r6
      0x0090: PHI (r6v27 le4) = (r6v22 le4), (r6v28 le4) binds: [B:38:0x008e, B:67:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0092 A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:44:0x009e A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3 A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00fd A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0105 A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x010f A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0120 A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x012c A[ADDED_TO_REGION, LOOP:16: B:85:0x012c->B:113:0x0180, LOOP_START, PHI: r12
      0x012c: PHI (r12v13 le4) = (r12v8 le4), (r12v14 le4) binds: [B:84:0x012a, B:113:0x0180] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x012e A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0136  */
    /* JADX WARN: Code duplicated, block: B:90:0x013a A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x013f A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0147 A[Catch: all -> 0x0344, TryCatch #0 {all -> 0x0344, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x004a, B:22:0x0051, B:24:0x0059, B:28:0x0063, B:126:0x01a3, B:128:0x01ad, B:129:0x01b0, B:131:0x01bf, B:134:0x01cd, B:138:0x01d9, B:141:0x01df, B:142:0x01e4, B:145:0x01ec, B:147:0x01f4, B:149:0x01f8, B:151:0x0200, B:153:0x0208, B:157:0x0210, B:159:0x0219, B:160:0x021d, B:161:0x0220, B:164:0x0228, B:165:0x022d, B:166:0x0232, B:168:0x0238, B:170:0x023c, B:173:0x0245, B:175:0x024d, B:182:0x0264, B:184:0x026b, B:186:0x026f, B:209:0x02b7, B:190:0x027b, B:192:0x0283, B:194:0x0287, B:196:0x028f, B:198:0x0297, B:202:0x029f, B:204:0x02a8, B:205:0x02ac, B:206:0x02af, B:210:0x02bc, B:214:0x02cc, B:216:0x02d3, B:218:0x02d7, B:241:0x031f, B:222:0x02e3, B:224:0x02eb, B:226:0x02ef, B:228:0x02f7, B:230:0x02ff, B:234:0x0307, B:236:0x0310, B:237:0x0314, B:238:0x0317, B:243:0x0326, B:245:0x032d, B:32:0x006d, B:34:0x0077, B:35:0x007a, B:37:0x0084, B:40:0x0092, B:44:0x009e, B:75:0x00f9, B:77:0x00fd, B:47:0x00a3, B:49:0x00ab, B:51:0x00af, B:53:0x00b7, B:55:0x00bf, B:59:0x00c7, B:61:0x00d0, B:62:0x00d4, B:63:0x00d7, B:66:0x00df, B:67:0x00e4, B:68:0x00e9, B:70:0x00ef, B:72:0x00f3, B:78:0x0105, B:80:0x010f, B:81:0x0112, B:83:0x0120, B:86:0x012e, B:90:0x013a, B:121:0x0195, B:123:0x0199, B:93:0x013f, B:95:0x0147, B:97:0x014b, B:99:0x0153, B:101:0x015b, B:105:0x0163, B:107:0x016c, B:108:0x0170, B:109:0x0173, B:112:0x017b, B:113:0x0180, B:114:0x0185, B:116:0x018b, B:118:0x018f), top: B:255:0x0007 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v20, types: [qm4] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [qm4] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v23, types: [le4] */
    /* JADX WARN: Type inference failed for: r12v24, types: [le4] */
    /* JADX WARN: Type inference failed for: r12v28, types: [le4] */
    /* JADX WARN: Type inference failed for: r12v29, types: [le4] */
    /* JADX WARN: Type inference failed for: r12v33, types: [le4] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v42, types: [le4] */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v62 */
    /* JADX WARN: Type inference failed for: r12v63 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [qm4] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [qm4] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r6v37 */
    public final boolean e(KeyEvent keyEvent, qf2 qf2Var) {
        le4 parent$ui;
        ki3 ki3VarJ;
        Object obj;
        Object obj2;
        le4 node;
        gt4 gt4Var;
        le4 le4VarF;
        qm4 qm4Var;
        le4 node2;
        ki3 ki3VarJ2;
        Object obj3;
        Object obj4;
        gt4 gt4Var2;
        qm4 qm4Var2;
        le4 le4VarF2;
        int size;
        gt4 gt4Var3;
        boolean z;
        pa2 pa2Var = this.c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                Trace.endSection();
                return false;
            }
            if (!k(keyEvent)) {
                Trace.endSection();
                return false;
            }
            pa2 pa2VarJ = ac1.j(pa2Var);
            if (pa2VarJ != null) {
                if (!pa2VarJ.getNode().isAttached()) {
                    c43.b("visitLocalDescendants called on an unattached node");
                }
                le4 node3 = pa2VarJ.getNode();
                if ((node3.getAggregateChildKindSet$ui() & 9216) != 0) {
                    node = null;
                    for (le4 child$ui = node3.getChild$ui(); child$ui != null; child$ui = child$ui.getChild$ui()) {
                        if ((child$ui.getKindSet$ui() & 9216) != 0) {
                            if ((child$ui.getKindSet$ui() & 1024) != 0) {
                                break;
                            }
                            node = child$ui;
                        }
                    }
                } else {
                    node = null;
                }
                if (node == null) {
                    if (pa2VarJ == null) {
                        if (!pa2Var.getNode().isAttached()) {
                            c43.b("visitAncestors called on an unattached node");
                        }
                        parent$ui = pa2Var.getNode().getParent$ui();
                        ki3VarJ = nb1.J(pa2Var);
                        loop15: while (true) {
                            if (ki3VarJ != null) {
                                obj = null;
                                break;
                            }
                            if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                while (parent$ui != null) {
                                    if ((parent$ui.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                        le4VarF = parent$ui;
                                        qm4Var = null;
                                        while (le4VarF != null) {
                                            if (le4VarF instanceof pf3) {
                                                obj = le4VarF;
                                                break loop15;
                                            }
                                            if ((le4VarF.getKindSet$ui() & SharedConstants.DefaultBufferSize) == 0) {
                                            }
                                            le4VarF = nb1.F(qm4Var);
                                        }
                                    }
                                    parent$ui = parent$ui.getParent$ui();
                                }
                            }
                            ki3VarJ = ki3VarJ.w();
                            if (ki3VarJ != null) {
                            }
                        }
                        obj2 = (pf3) obj;
                        if (obj2 != null) {
                            node = ((le4) obj2).getNode();
                        } else {
                            node = null;
                        }
                    } else {
                        if (!pa2VarJ.getNode().isAttached()) {
                            c43.b("visitAncestors called on an unattached node");
                        }
                        node2 = pa2VarJ.getNode();
                        ki3VarJ2 = nb1.J(pa2VarJ);
                        loop11: while (true) {
                            if (ki3VarJ2 != null) {
                                obj3 = null;
                                break;
                            }
                            if ((ki3VarJ2.Q.f.getAggregateChildKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                while (node2 != null) {
                                    if ((node2.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                        qm4Var2 = null;
                                        le4VarF2 = node2;
                                        while (le4VarF2 != null) {
                                            if (le4VarF2 instanceof pf3) {
                                                obj3 = le4VarF2;
                                                break loop11;
                                            }
                                            if ((le4VarF2.getKindSet$ui() & SharedConstants.DefaultBufferSize) == 0) {
                                            }
                                            le4VarF2 = nb1.F(qm4Var2);
                                        }
                                    }
                                    node2 = node2.getParent$ui();
                                }
                            }
                            ki3VarJ2 = ki3VarJ2.w();
                            if (ki3VarJ2 != null) {
                            }
                        }
                        obj4 = (pf3) obj3;
                        if (obj4 != null) {
                            node = ((le4) obj4).getNode();
                        } else {
                            if (!pa2Var.getNode().isAttached()) {
                                c43.b("visitAncestors called on an unattached node");
                            }
                            parent$ui = pa2Var.getNode().getParent$ui();
                            ki3VarJ = nb1.J(pa2Var);
                            loop15: while (true) {
                                if (ki3VarJ != null) {
                                    obj = null;
                                    break;
                                }
                                if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                    while (parent$ui != null) {
                                        if ((parent$ui.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                            le4VarF = parent$ui;
                                            qm4Var = null;
                                            while (le4VarF != null) {
                                                if (le4VarF instanceof pf3) {
                                                    obj = le4VarF;
                                                    break loop15;
                                                }
                                                if ((le4VarF.getKindSet$ui() & SharedConstants.DefaultBufferSize) == 0) {
                                                }
                                                le4VarF = nb1.F(qm4Var);
                                            }
                                        }
                                        parent$ui = parent$ui.getParent$ui();
                                    }
                                }
                                ki3VarJ = ki3VarJ.w();
                                if (ki3VarJ != null) {
                                }
                            }
                            obj2 = (pf3) obj;
                            if (obj2 != null) {
                                node = ((le4) obj2).getNode();
                            } else {
                                node = null;
                            }
                        }
                    }
                }
            } else if (pa2VarJ == null) {
                if (!pa2Var.getNode().isAttached()) {
                    c43.b("visitAncestors called on an unattached node");
                }
                parent$ui = pa2Var.getNode().getParent$ui();
                ki3VarJ = nb1.J(pa2Var);
                loop15: while (true) {
                    if (ki3VarJ != null) {
                        obj = null;
                        break;
                    }
                    if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                        while (parent$ui != null) {
                            if ((parent$ui.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                le4VarF = parent$ui;
                                qm4Var = null;
                                while (le4VarF != null) {
                                    if (le4VarF instanceof pf3) {
                                        obj = le4VarF;
                                        break loop15;
                                    }
                                    if ((le4VarF.getKindSet$ui() & SharedConstants.DefaultBufferSize) == 0 && (le4VarF instanceof sb1)) {
                                        le4 child$ui2 = ((sb1) le4VarF).m;
                                        int i = 0;
                                        le4VarF = le4VarF;
                                        qm4Var = qm4Var;
                                        while (child$ui2 != null) {
                                            if ((child$ui2.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                                i++;
                                                qm4Var = qm4Var;
                                                if (i == 1) {
                                                    le4VarF = child$ui2;
                                                } else {
                                                    if (qm4Var == null) {
                                                        qm4Var = new qm4(new le4[16]);
                                                    }
                                                    if (le4VarF != null) {
                                                        qm4Var.b(le4VarF);
                                                        le4VarF = null;
                                                    }
                                                    qm4Var.b(child$ui2);
                                                }
                                            }
                                            child$ui2 = child$ui2.getChild$ui();
                                            le4VarF = le4VarF;
                                            qm4Var = qm4Var;
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    le4VarF = nb1.F(qm4Var);
                                }
                            }
                            parent$ui = parent$ui.getParent$ui();
                        }
                    }
                    ki3VarJ = ki3VarJ.w();
                    parent$ui = (ki3VarJ != null || (gt4Var = ki3VarJ.Q) == null) ? null : gt4Var.e;
                }
                obj2 = (pf3) obj;
                if (obj2 != null) {
                    node = ((le4) obj2).getNode();
                } else {
                    node = null;
                }
            } else {
                if (!pa2VarJ.getNode().isAttached()) {
                    c43.b("visitAncestors called on an unattached node");
                }
                node2 = pa2VarJ.getNode();
                ki3VarJ2 = nb1.J(pa2VarJ);
                loop11: while (true) {
                    if (ki3VarJ2 != null) {
                        obj3 = null;
                        break;
                    }
                    if ((ki3VarJ2.Q.f.getAggregateChildKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                        while (node2 != null) {
                            if ((node2.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                qm4Var2 = null;
                                le4VarF2 = node2;
                                while (le4VarF2 != null) {
                                    if (le4VarF2 instanceof pf3) {
                                        obj3 = le4VarF2;
                                        break loop11;
                                    }
                                    if ((le4VarF2.getKindSet$ui() & SharedConstants.DefaultBufferSize) == 0 && (le4VarF2 instanceof sb1)) {
                                        le4 child$ui3 = ((sb1) le4VarF2).m;
                                        int i2 = 0;
                                        le4VarF2 = le4VarF2;
                                        qm4Var2 = qm4Var2;
                                        while (child$ui3 != null) {
                                            if ((child$ui3.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                                i2++;
                                                qm4Var2 = qm4Var2;
                                                if (i2 == 1) {
                                                    le4VarF2 = child$ui3;
                                                } else {
                                                    if (qm4Var2 == null) {
                                                        qm4Var2 = new qm4(new le4[16]);
                                                    }
                                                    if (le4VarF2 != null) {
                                                        qm4Var2.b(le4VarF2);
                                                        le4VarF2 = null;
                                                    }
                                                    qm4Var2.b(child$ui3);
                                                }
                                            }
                                            child$ui3 = child$ui3.getChild$ui();
                                            le4VarF2 = le4VarF2;
                                            qm4Var2 = qm4Var2;
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    le4VarF2 = nb1.F(qm4Var2);
                                }
                            }
                            node2 = node2.getParent$ui();
                        }
                    }
                    ki3VarJ2 = ki3VarJ2.w();
                    node2 = (ki3VarJ2 != null || (gt4Var2 = ki3VarJ2.Q) == null) ? null : gt4Var2.e;
                }
                obj4 = (pf3) obj3;
                if (obj4 != null) {
                    node = ((le4) obj4).getNode();
                } else {
                    if (!pa2Var.getNode().isAttached()) {
                        c43.b("visitAncestors called on an unattached node");
                    }
                    parent$ui = pa2Var.getNode().getParent$ui();
                    ki3VarJ = nb1.J(pa2Var);
                    loop15: while (true) {
                        if (ki3VarJ != null) {
                            obj = null;
                            break;
                        }
                        if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                            while (parent$ui != null) {
                                if ((parent$ui.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                    le4VarF = parent$ui;
                                    qm4Var = null;
                                    while (le4VarF != null) {
                                        if (le4VarF instanceof pf3) {
                                            obj = le4VarF;
                                            break loop15;
                                        }
                                        if ((le4VarF.getKindSet$ui() & SharedConstants.DefaultBufferSize) == 0) {
                                        }
                                        le4VarF = nb1.F(qm4Var);
                                    }
                                }
                                parent$ui = parent$ui.getParent$ui();
                            }
                        }
                        ki3VarJ = ki3VarJ.w();
                        if (ki3VarJ != null) {
                        }
                    }
                    obj2 = (pf3) obj;
                    if (obj2 != null) {
                        node = ((le4) obj2).getNode();
                    } else {
                        node = null;
                    }
                }
            }
            if (node != null) {
                if (!node.getNode().isAttached()) {
                    c43.b("visitAncestors called on an unattached node");
                }
                le4 parent$ui2 = node.getNode().getParent$ui();
                ki3 ki3VarJ3 = nb1.J(node);
                ArrayList arrayList = null;
                while (ki3VarJ3 != null) {
                    if ((ki3VarJ3.Q.f.getAggregateChildKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                        while (parent$ui2 != null) {
                            if ((parent$ui2.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                le4 le4VarF3 = parent$ui2;
                                qm4 qm4Var3 = null;
                                while (le4VarF3 != null) {
                                    if (le4VarF3 instanceof pf3) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(le4VarF3);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (le4VarF3.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0 && (le4VarF3 instanceof sb1)) {
                                        int i3 = 0;
                                        for (le4 child$ui4 = ((sb1) le4VarF3).m; child$ui4 != null; child$ui4 = child$ui4.getChild$ui()) {
                                            if ((child$ui4.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    le4VarF3 = child$ui4;
                                                } else {
                                                    if (qm4Var3 == null) {
                                                        qm4Var3 = new qm4(new le4[16]);
                                                    }
                                                    if (le4VarF3 != null) {
                                                        qm4Var3.b(le4VarF3);
                                                        le4VarF3 = null;
                                                    }
                                                    qm4Var3.b(child$ui4);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    le4VarF3 = nb1.F(qm4Var3);
                                }
                            }
                            parent$ui2 = parent$ui2.getParent$ui();
                        }
                    }
                    ki3VarJ3 = ki3VarJ3.w();
                    parent$ui2 = (ki3VarJ3 == null || (gt4Var3 = ki3VarJ3.Q) == null) ? null : gt4Var3.e;
                }
                if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i4 = size - 1;
                        if (((pf3) arrayList.get(size)).d(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                        if (i4 < 0) {
                            break;
                        }
                        size = i4;
                    }
                }
                ?? node4 = node.getNode();
                ?? qm4Var4 = 0;
                while (node4 != 0) {
                    if (node4 instanceof pf3) {
                        if (((pf3) node4).d(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((node4.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0 && (node4 instanceof sb1)) {
                        le4 child$ui5 = ((sb1) node4).m;
                        int i5 = 0;
                        qm4Var4 = qm4Var4;
                        node4 = node4;
                        while (child$ui5 != null) {
                            if ((child$ui5.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                i5++;
                                qm4Var4 = qm4Var4;
                                if (i5 == 1) {
                                    node4 = child$ui5;
                                } else {
                                    if (qm4Var4 == 0) {
                                        qm4Var4 = new qm4(new le4[16]);
                                    }
                                    if (node4 != 0) {
                                        qm4Var4.b(node4);
                                        node4 = 0;
                                    }
                                    qm4Var4.b(child$ui5);
                                }
                            }
                            child$ui5 = child$ui5.getChild$ui();
                            qm4Var4 = qm4Var4;
                            node4 = node4;
                        }
                        if (i5 == 1) {
                        }
                    }
                    node4 = nb1.F(qm4Var4);
                }
                if (((Boolean) qf2Var.b()).booleanValue()) {
                    Trace.endSection();
                    return true;
                }
                ?? node5 = node.getNode();
                ?? qm4Var5 = 0;
                while (node5 != 0) {
                    if (node5 instanceof pf3) {
                        if (((pf3) node5).r(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((node5.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0 && (node5 instanceof sb1)) {
                        le4 child$ui6 = ((sb1) node5).m;
                        int i6 = 0;
                        node5 = node5;
                        qm4Var5 = qm4Var5;
                        while (child$ui6 != null) {
                            if ((child$ui6.getKindSet$ui() & SharedConstants.DefaultBufferSize) != 0) {
                                i6++;
                                qm4Var5 = qm4Var5;
                                if (i6 == 1) {
                                    node5 = child$ui6;
                                } else {
                                    if (qm4Var5 == 0) {
                                        qm4Var5 = new qm4(new le4[16]);
                                    }
                                    if (node5 != 0) {
                                        qm4Var5.b(node5);
                                        node5 = 0;
                                    }
                                    qm4Var5.b(child$ui6);
                                }
                            }
                            child$ui6 = child$ui6.getChild$ui();
                            node5 = node5;
                            qm4Var5 = qm4Var5;
                        }
                        if (i6 == 1) {
                        }
                    }
                    node5 = nb1.F(qm4Var5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        if (((pf3) arrayList.get(i7)).r(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    }
                }
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final Boolean f(int i, tr5 tr5Var, sf2 sf2Var) {
        boolean zG;
        pa2 pa2Var;
        gt4 gt4Var;
        pa2 pa2Var2 = this.c;
        pa2 pa2VarJ = ac1.j(pa2Var2);
        int i2 = 4;
        ae aeVar = this.b;
        boolean zBooleanValue = false;
        if (pa2VarJ != null) {
            th3 layoutDirection = aeVar.getLayoutDirection();
            ea2 ea2VarL0 = pa2VarJ.l0();
            ga2 ga2Var = ea2VarL0.h;
            ga2 ga2Var2 = ea2VarL0.i;
            if (i == 1) {
                ga2Var = ea2VarL0.b;
            } else if (i == 2) {
                ga2Var = ea2VarL0.c;
            } else if (i == 5) {
                ga2Var = ea2VarL0.d;
            } else if (i == 6) {
                ga2Var = ea2VarL0.e;
            } else if (i == 3) {
                int iOrdinal = layoutDirection.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        ed0.b();
                        return null;
                    }
                    ga2Var = ga2Var2;
                }
                if (ga2Var == ga2.b) {
                    ga2Var = null;
                }
                if (ga2Var == null) {
                    ga2Var = ea2VarL0.f;
                }
            } else if (i == 4) {
                int iOrdinal2 = layoutDirection.ordinal();
                if (iOrdinal2 == 0) {
                    ga2Var = ga2Var2;
                } else if (iOrdinal2 != 1) {
                    ed0.b();
                    return null;
                }
                if (ga2Var == ga2.b) {
                    ga2Var = null;
                }
                if (ga2Var == null) {
                    ga2Var = ea2VarL0.g;
                }
            } else {
                if (i != 7 && i != 8) {
                    ed0.l("invalid FocusDirection");
                    return null;
                }
                he0 he0Var = new he0(i);
                ca2 ca2Var = (ca2) ((ae) nb1.K(pa2VarJ)).getFocusOwner();
                pa2 pa2VarG = ca2Var.g();
                if (i == 7) {
                    ea2VarL0.j.invoke(he0Var);
                } else {
                    ea2VarL0.k.invoke(he0Var);
                }
                ga2Var = he0Var.b ? ga2.c : pa2VarG != ca2Var.g() ? ga2.d : ga2.b;
            }
            ga2 ga2Var3 = ga2.c;
            if (!ua3.m(ga2Var, ga2Var3)) {
                if (ua3.m(ga2Var, ga2.d)) {
                    pa2 pa2VarJ2 = ac1.j(pa2Var2);
                    if (pa2VarJ2 != null) {
                        return (Boolean) sf2Var.invoke(pa2VarJ2);
                    }
                } else {
                    ga2 ga2Var4 = ga2.b;
                    if (!ua3.m(ga2Var, ga2Var4)) {
                        if (ga2Var == ga2Var4) {
                            ed0.l("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        if (ga2Var == ga2Var3) {
                            ed0.l("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        qm4 qm4Var = ga2Var.a;
                        int i3 = qm4Var.n;
                        if (i3 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        } else {
                            Object[] objArr = qm4Var.i;
                            boolean z = false;
                            for (int i4 = 0; i4 < i3; i4++) {
                                Object obj = (ia2) objArr[i4];
                                if (!((le4) obj).getNode().isAttached()) {
                                    c43.b("visitChildren called on an unattached node");
                                }
                                qm4 qm4Var2 = new qm4(new le4[16]);
                                le4 le4Var = (le4) obj;
                                le4 child$ui = le4Var.getNode().getChild$ui();
                                if (child$ui == null) {
                                    nb1.c(qm4Var2, le4Var.getNode());
                                } else {
                                    qm4Var2.b(child$ui);
                                }
                                while (true) {
                                    int i5 = qm4Var2.n;
                                    if (i5 == 0) {
                                        break;
                                    }
                                    le4 le4VarF = (le4) qm4Var2.l(i5 - 1);
                                    if ((le4VarF.getAggregateChildKindSet$ui() & 1024) == 0) {
                                        nb1.c(qm4Var2, le4VarF);
                                    } else {
                                        while (le4VarF != null) {
                                            if ((le4VarF.getKindSet$ui() & 1024) != 0) {
                                                qm4 qm4Var3 = null;
                                                while (le4VarF != null) {
                                                    if (le4VarF instanceof pa2) {
                                                        if (((Boolean) sf2Var.invoke((pa2) le4VarF)).booleanValue()) {
                                                            z = true;
                                                            break;
                                                        }
                                                    } else if ((le4VarF.getKindSet$ui() & 1024) != 0 && (le4VarF instanceof sb1)) {
                                                        int i6 = 0;
                                                        for (le4 child$ui2 = ((sb1) le4VarF).m; child$ui2 != null; child$ui2 = child$ui2.getChild$ui()) {
                                                            if ((child$ui2.getKindSet$ui() & 1024) != 0) {
                                                                i6++;
                                                                if (i6 == 1) {
                                                                    le4VarF = child$ui2;
                                                                } else {
                                                                    if (qm4Var3 == null) {
                                                                        qm4Var3 = new qm4(new le4[16]);
                                                                    }
                                                                    if (le4VarF != null) {
                                                                        qm4Var3.b(le4VarF);
                                                                        le4VarF = null;
                                                                    }
                                                                    qm4Var3.b(child$ui2);
                                                                }
                                                            }
                                                        }
                                                        if (i6 == 1) {
                                                        }
                                                    }
                                                    le4VarF = nb1.F(qm4Var3);
                                                }
                                                break;
                                            }
                                            le4VarF = le4VarF.getChild$ui();
                                        }
                                    }
                                }
                            }
                            zBooleanValue = z;
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                }
            }
            return null;
        }
        pa2VarJ = null;
        th3 layoutDirection2 = aeVar.getLayoutDirection();
        bj bjVar = new bj((Object) pa2VarJ, (Object) this, (Object) sf2Var, (byte) 15);
        if (i == 1 || i == 2) {
            if (i == 1) {
                zG = nb1.p(pa2Var2, bjVar);
            } else {
                if (i != 2) {
                    ed0.l("This function should only be used for 1-D focus search");
                    return null;
                }
                zG = nb1.g(pa2Var2, bjVar);
            }
            return Boolean.valueOf(zG);
        }
        if (i == 3 || i == 4 || i == 5 || i == 6) {
            return km6.D(i, bjVar, pa2Var2, tr5Var);
        }
        if (i == 7) {
            int iOrdinal3 = layoutDirection2.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    ed0.b();
                    return null;
                }
                i2 = 3;
            }
            pa2 pa2VarJ3 = ac1.j(pa2Var2);
            if (pa2VarJ3 != null) {
                return km6.D(i2, bjVar, pa2VarJ3, tr5Var);
            }
            return null;
        }
        if (i != 8) {
            throw new IllegalStateException("Focus search invoked with invalid FocusDirection ".concat(p92.a(i)).toString());
        }
        pa2 pa2VarJ4 = ac1.j(pa2Var2);
        if (pa2VarJ4 == null) {
            pa2Var = null;
            break;
        }
        if (!pa2VarJ4.getNode().isAttached()) {
            c43.b("visitAncestors called on an unattached node");
        }
        le4 parent$ui = pa2VarJ4.getNode().getParent$ui();
        ki3 ki3VarJ = nb1.J(pa2VarJ4);
        loop5: while (true) {
            if (ki3VarJ == null) {
                pa2Var = null;
                break;
            }
            if ((ki3VarJ.Q.f.getAggregateChildKindSet$ui() & 1024) != 0) {
                while (parent$ui != null) {
                    if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                        le4 le4VarF2 = parent$ui;
                        qm4 qm4Var4 = null;
                        while (le4VarF2 != null) {
                            if (le4VarF2 instanceof pa2) {
                                pa2 pa2Var3 = (pa2) le4VarF2;
                                if (pa2Var3.l0().a) {
                                    pa2Var = pa2Var3;
                                    break loop5;
                                }
                            } else if ((le4VarF2.getKindSet$ui() & 1024) != 0 && (le4VarF2 instanceof sb1)) {
                                int i7 = 0;
                                for (le4 child$ui3 = ((sb1) le4VarF2).m; child$ui3 != null; child$ui3 = child$ui3.getChild$ui()) {
                                    if ((child$ui3.getKindSet$ui() & 1024) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            le4VarF2 = child$ui3;
                                        } else {
                                            if (qm4Var4 == null) {
                                                qm4Var4 = new qm4(new le4[16]);
                                            }
                                            if (le4VarF2 != null) {
                                                qm4Var4.b(le4VarF2);
                                                le4VarF2 = null;
                                            }
                                            qm4Var4.b(child$ui3);
                                        }
                                    }
                                }
                                if (i7 != 1) {
                                    le4VarF2 = nb1.F(qm4Var4);
                                }
                            }
                            le4VarF2 = nb1.F(qm4Var4);
                        }
                    }
                    parent$ui = parent$ui.getParent$ui();
                }
            }
            ki3VarJ = ki3VarJ.w();
            parent$ui = (ki3VarJ == null || (gt4Var = ki3VarJ.Q) == null) ? null : gt4Var.e;
        }
        if (pa2Var != null && pa2Var != pa2Var2) {
            zBooleanValue = ((Boolean) bjVar.invoke(pa2Var)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final pa2 g() {
        pa2 pa2Var = this.h;
        if (pa2Var == null || !pa2Var.isAttached()) {
            return null;
        }
        return this.h;
    }

    public final boolean h(int i, boolean z) {
        pa2 pa2VarG = g();
        ae aeVar = this.a;
        if (pa2VarG == null || !pa2VarG.i || !aeVar.x(i)) {
            at5 at5Var = new at5();
            at5Var.i = Boolean.FALSE;
            pa2 pa2VarG2 = g();
            Boolean boolF = f(i, aeVar.getEmbeddedViewFocusRect(), new aa2(at5Var, i, (byte) 0));
            if (!ua3.m(boolF, Boolean.TRUE) || pa2VarG2 == g()) {
                if (boolF != null && at5Var.i != null) {
                    if (!boolF.booleanValue() || !((Boolean) at5Var.i).booleanValue()) {
                        if ((i == 1 || i == 2) && z && c(i, false, false)) {
                            Boolean boolF2 = f(i, null, new od(i, (byte) 4));
                            if (boolF2 != null ? boolF2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean i(int i) {
        if (!c(i, false, false)) {
            return false;
        }
        Boolean boolF = f(i, null, new od(i, (byte) 3));
        boolean zBooleanValue = boolF != null ? boolF.booleanValue() : false;
        if (!zBooleanValue) {
            d();
        }
        return zBooleanValue;
    }

    public final void j(pa2 pa2Var) {
        pa2 pa2Var2 = this.h;
        this.h = pa2Var;
        bm4 bm4Var = this.g;
        Object[] objArr = bm4Var.a;
        int i = bm4Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((y92) objArr[i2]).a(pa2Var2, pa2Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r21v3, types: [int] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    public final boolean k(KeyEvent keyEvent) {
        int iNumberOfTrailingZeros;
        boolean z;
        long j;
        int iNumberOfTrailingZeros2;
        long[] jArr;
        int i;
        long jX = bc1.x(keyEvent);
        int iB = bc1.B(keyEvent);
        int i2 = -862048943;
        long j2 = 0;
        char c = '\b';
        int i3 = 0;
        boolean z2 = true;
        if (iB != 2) {
            if (iB != 1) {
                return true;
            }
            vl4 vl4Var = this.f;
            if (vl4Var == null || !vl4Var.a(jX)) {
                return false;
            }
            vl4 vl4Var2 = this.f;
            if (vl4Var2 != null) {
                int iHashCode = Long.hashCode(jX) * (-862048943);
                int i4 = iHashCode ^ (iHashCode << 16);
                int i5 = i4 & Token.SWITCH;
                int i6 = vl4Var2.c;
                int i7 = i4 >>> 7;
                loop5: while (true) {
                    int i8 = i7 & i6;
                    long[] jArr2 = vl4Var2.a;
                    int i9 = i8 >> 3;
                    int i10 = (i8 & 7) << 3;
                    long j3 = ((jArr2[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr2[i9] >>> i10);
                    long j4 = (((long) i5) * 72340172838076673L) ^ j3;
                    for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                        iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i8) & i6;
                        if (vl4Var2.b[iNumberOfTrailingZeros] == jX) {
                            break loop5;
                        }
                    }
                    if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                        iNumberOfTrailingZeros = -1;
                        break;
                    }
                    i3 += 8;
                    i7 = i8 + i3;
                }
                if (iNumberOfTrailingZeros >= 0) {
                    vl4Var2.d--;
                    long[] jArr3 = vl4Var2.a;
                    int i11 = vl4Var2.c;
                    int i12 = iNumberOfTrailingZeros >> 3;
                    int i13 = (iNumberOfTrailingZeros & 7) << 3;
                    long j6 = (jArr3[i12] & (~(255 << i13))) | (254 << i13);
                    jArr3[i12] = j6;
                    jArr3[(((iNumberOfTrailingZeros - 7) & i11) + (i11 & 7)) >> 3] = j6;
                    return true;
                }
            }
            return true;
        }
        vl4 vl4Var3 = this.f;
        if (vl4Var3 == null) {
            vl4Var3 = new vl4(3);
            this.f = vl4Var3;
        }
        vl4 vl4Var4 = vl4Var3;
        int iHashCode2 = Long.hashCode(jX) * (-862048943);
        int i14 = iHashCode2 ^ (iHashCode2 << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & Token.SWITCH;
        int i17 = vl4Var4.c;
        int i18 = i15 & i17;
        int i19 = 0;
        loop0: while (true) {
            long[] jArr4 = vl4Var4.a;
            int i20 = i18 >> 3;
            int i21 = (i18 & 7) << 3;
            long j7 = (jArr4[i20] >>> i21) | ((jArr4[i20 + 1] << (64 - i21)) & ((-i21) >> 63));
            int i22 = i2;
            long j8 = i16;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            long j10 = (j9 - 72340172838076673L) & (~j9) & (-9187201950435737472L);
            while (j10 != j2) {
                iNumberOfTrailingZeros2 = (i18 + (Long.numberOfTrailingZeros(j10) >> 3)) & i17;
                long j11 = j2;
                if (vl4Var4.b[iNumberOfTrailingZeros2] == jX) {
                    z = true;
                    break loop0;
                }
                j10 &= j10 - 1;
                j2 = j11;
            }
            long j12 = j2;
            if ((j7 & ((~j7) << 6) & (-9187201950435737472L)) != j12) {
                int iB2 = vl4Var4.b(i15);
                if (vl4Var4.e != 0 || ((vl4Var4.a[iB2 >> 3] >> ((iB2 & 7) << 3)) & 255) == 254) {
                    z = true;
                    j = 128;
                } else {
                    int i23 = vl4Var4.c;
                    if (i23 <= 8 || Long.compareUnsigned(((long) vl4Var4.d) * 32, ((long) i23) * 25) > 0) {
                        z = true;
                        j = 128;
                        int iB3 = p26.b(vl4Var4.c);
                        long[] jArr5 = vl4Var4.a;
                        long[] jArr6 = vl4Var4.b;
                        int i24 = vl4Var4.c;
                        vl4Var4.c(iB3);
                        long[] jArr7 = vl4Var4.a;
                        long[] jArr8 = vl4Var4.b;
                        int i25 = vl4Var4.c;
                        int i26 = 0;
                        while (i26 < i24) {
                            if (((jArr5[i26 >> 3] >> ((i26 & 7) << 3)) & 255) < 128) {
                                long j13 = jArr6[i26];
                                int iHashCode3 = Long.hashCode(j13) * i22;
                                int i27 = iHashCode3 ^ (iHashCode3 << 16);
                                jArr = jArr7;
                                int iB4 = vl4Var4.b(i27 >>> 7);
                                long j14 = i27 & Token.SWITCH;
                                int i28 = iB4 >> 3;
                                int i29 = (iB4 & 7) << 3;
                                long j15 = (jArr[i28] & (~(255 << i29))) | (j14 << i29);
                                jArr[i28] = j15;
                                jArr[(((iB4 - 7) & i25) + (i25 & 7)) >> 3] = j15;
                                jArr8[iB4] = j13;
                            } else {
                                jArr = jArr7;
                            }
                            i26++;
                            jArr7 = jArr;
                            jArr5 = jArr5;
                            jArr6 = jArr6;
                        }
                    } else {
                        long[] jArr9 = vl4Var4.a;
                        int i30 = vl4Var4.c;
                        long[] jArr10 = vl4Var4.b;
                        int i31 = (i30 + 7) >> 3;
                        int i32 = 0;
                        while (i32 < i31) {
                            long j16 = jArr9[i32] & (-9187201950435737472L);
                            jArr9[i32] = ((~j16) + (j16 >>> 7)) & (-72340172838076674L);
                            i32++;
                            c = c;
                            i30 = i30;
                        }
                        char c2 = c;
                        int i33 = i30;
                        j = 128;
                        int iY = qr.Y(jArr9);
                        int i34 = iY - 1;
                        long j17 = 72057594037927935L;
                        jArr9[i34] = (jArr9[i34] & 72057594037927935L) | (-72057594037927936L);
                        jArr9[iY] = jArr9[0];
                        int i35 = i33;
                        int i36 = 0;
                        while (i36 != i35) {
                            int i37 = i36 >> 3;
                            int i38 = (i36 & 7) << 3;
                            long j18 = (jArr9[i37] >> i38) & 255;
                            if (j18 != 128 && j18 == 254) {
                                int iHashCode4 = Long.hashCode(jArr10[i36]) * i22;
                                int i39 = iHashCode4 ^ (iHashCode4 << 16);
                                long j19 = j17;
                                int i40 = i39 >>> 7;
                                int iB5 = vl4Var4.b(i40);
                                int i41 = i40 & i35;
                                char c3 = c2;
                                if (((iB5 - i41) & i35) / 8 == ((i36 - i41) & i35) / 8) {
                                    jArr9[i37] = ((~(255 << i38)) & jArr9[i37]) | (((long) (i39 & Token.SWITCH)) << i38);
                                    jArr9[jArr9.length - 1] = (jArr9[0] & j19) | Long.MIN_VALUE;
                                    i36++;
                                } else {
                                    int i42 = iB5 >> 3;
                                    long j20 = jArr9[i42];
                                    int i43 = (iB5 & 7) << 3;
                                    if (((j20 >> i43) & 255) == 128) {
                                        int i44 = i36;
                                        jArr9[i42] = (j20 & (~(255 << i43))) | (((long) (i39 & Token.SWITCH)) << i43);
                                        jArr9[i37] = (jArr9[i37] & (~(255 << i38))) | (128 << i38);
                                        jArr10[iB5] = jArr10[i44];
                                        jArr10[i44] = j12;
                                        i = i44;
                                    } else {
                                        int i45 = i36;
                                        jArr9[i42] = (j20 & (~(255 << i43))) | (((long) (i39 & Token.SWITCH)) << i43);
                                        long j21 = jArr10[iB5];
                                        jArr10[iB5] = jArr10[i45];
                                        jArr10[i45] = j21;
                                        i = i45 - 1;
                                    }
                                    jArr9[jArr9.length - 1] = (jArr9[0] & j19) | Long.MIN_VALUE;
                                    i36 = i + 1;
                                    i35 = i35;
                                }
                                j17 = j19;
                                c2 = c3;
                                z2 = z2;
                            } else {
                                i36++;
                            }
                        }
                        z = z2;
                        vl4Var4.e = p26.a(vl4Var4.c) - vl4Var4.d;
                    }
                    iB2 = vl4Var4.b(i15);
                }
                iNumberOfTrailingZeros2 = iB2;
                vl4Var4.d++;
                int i46 = vl4Var4.e;
                long[] jArr11 = vl4Var4.a;
                int i47 = iNumberOfTrailingZeros2 >> 3;
                long j22 = jArr11[i47];
                int i48 = (iNumberOfTrailingZeros2 & 7) << 3;
                vl4Var4.e = i46 - (((j22 >> i48) & 255) == j ? z : 0);
                int i49 = vl4Var4.c;
                long j23 = (j22 & (~(255 << i48))) | (j8 << i48);
                jArr11[i47] = j23;
                jArr11[(((iNumberOfTrailingZeros2 - 7) & i49) + (i49 & 7)) >> 3] = j23;
                break;
            }
            i19 += 8;
            i18 = (i18 + i19) & i17;
            i2 = i22;
            j2 = j12;
        }
        vl4Var4.b[iNumberOfTrailingZeros2] = jX;
        return z;
    }
}
