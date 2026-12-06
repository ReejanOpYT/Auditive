package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ga2 {
    public static final ga2 b = new ga2();
    public static final ga2 c = new ga2();
    public static final ga2 d = new ga2();
    public final qm4 a = new qm4(new ia2[16]);

    public static void a(ga2 ga2Var) {
        ga2Var.getClass();
        if (ga2Var == b) {
            ed0.l("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        if (ga2Var == c) {
            ed0.l("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        qm4 qm4Var = ga2Var.a;
        int i = qm4Var.n;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return;
        }
        Object[] objArr = qm4Var.i;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = (ia2) objArr[i2];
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
                int i3 = qm4Var2.n;
                if (i3 == 0) {
                    break;
                }
                le4 le4VarF = (le4) qm4Var2.l(i3 - 1);
                if ((le4VarF.getAggregateChildKindSet$ui() & 1024) == 0) {
                    nb1.c(qm4Var2, le4VarF);
                } else {
                    while (le4VarF != null) {
                        if ((le4VarF.getKindSet$ui() & 1024) != 0) {
                            qm4 qm4Var3 = null;
                            while (le4VarF != null) {
                                if (le4VarF instanceof pa2) {
                                    if (((pa2) le4VarF).r0(7)) {
                                        break;
                                    }
                                } else if ((le4VarF.getKindSet$ui() & 1024) != 0 && (le4VarF instanceof sb1)) {
                                    int i4 = 0;
                                    for (le4 child$ui2 = ((sb1) le4VarF).m; child$ui2 != null; child$ui2 = child$ui2.getChild$ui()) {
                                        if ((child$ui2.getKindSet$ui() & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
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
                                    if (i4 == 1) {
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
    }
}
