package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.RouteListingPreference;
import android.os.Build;
import android.os.CancellationSignal;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.util.Log;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k3 {
    public static RouteListingPreference A(jz5 jz5Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = jz5Var.a.iterator();
        while (it.hasNext()) {
            arrayList.add(new RouteListingPreference.Item.Builder(((iz5) it.next()).a).setFlags(0).setSubText(0).setCustomSubtextMessage(null).setSelectionBehavior(1).build());
        }
        return new RouteListingPreference.Builder().setItems(arrayList).setLinkedItemComponentName(null).setUseSystemOrdering(jz5Var.b).build();
    }

    public static final void a(CursorAnchorInfo.Builder builder, q67 q67Var, tr5 tr5Var) {
        if (tr5Var.f()) {
            return;
        }
        vg4 vg4Var = q67Var.b;
        int i = vg4Var.f - 1;
        if (i < 0) {
            i = 0;
        }
        int iM = zc1.m(vg4Var.e(tr5Var.b), 0, i);
        int iM2 = zc1.m(vg4Var.e(tr5Var.d), 0, i);
        if (iM > iM2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(q67Var.e(iM), vg4Var.f(iM), q67Var.f(iM), vg4Var.b(iM));
            if (iM == iM2) {
                return;
            } else {
                iM++;
            }
        }
    }

    public static final void b(CursorAnchorInfo.Builder builder, q67 q67Var, tr5 tr5Var) {
        if (tr5Var.f()) {
            return;
        }
        vg4 vg4Var = q67Var.b;
        int i = vg4Var.f - 1;
        if (i < 0) {
            i = 0;
        }
        int iM = zc1.m(vg4Var.e(tr5Var.b), 0, i);
        int iM2 = zc1.m(vg4Var.e(tr5Var.d), 0, i);
        if (iM > iM2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(q67Var.e(iM), vg4Var.f(iM), q67Var.f(iM), vg4Var.b(iM));
            if (iM == iM2) {
                return;
            } else {
                iM++;
            }
        }
    }

    public static int c(HandwritingGesture handwritingGesture, ch5 ch5Var) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        ch5Var.invoke(new hp0(fallbackText, 1));
        return 5;
    }

    public static AccessibilityNodeInfo.AccessibilityAction d() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static float e(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    public static void f(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence g(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static Set h(MediaRoute2Info mediaRoute2Info) {
        return mediaRoute2Info.getDeduplicationIds();
    }

    public static int[] i(o67 o67Var, RectF rectF, int i, final d0 d0Var) {
        return o67Var.f.getRangeForRect(rectF, i == 1 ? new om(new bp7(o67Var.f.getText(), o67Var.k(), (byte) 4)) : new GraphemeClusterSegmentFinder(o67Var.f.getText(), o67Var.a), new Layout.TextInclusionStrategy() { // from class: cg
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) d0Var.invoke(rectF2, rectF3)).booleanValue();
            }
        });
    }

    public static float j(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingGestureLineMargin();
    }

    public static float k(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingSlop();
    }

    public static int l(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static int m(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }

    public static int n(MediaRoute2Info mediaRoute2Info) {
        return mediaRoute2Info.getType();
    }

    public static boolean o(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static boolean p(AccessibilityManager accessibilityManager) {
        return accessibilityManager.isRequestFromAccessibilityTool();
    }

    public static final ColorSpace q(io0 io0Var) {
        if (ua3.m(io0Var, mo0.v)) {
            return ColorSpace.get(ColorSpace.Named.BT2020_HLG);
        }
        if (ua3.m(io0Var, mo0.w)) {
            return ColorSpace.get(ColorSpace.Named.BT2020_PQ);
        }
        return null;
    }

    public static void r(long j, ul ulVar, boolean z, ch5 ch5Var) {
        if (z) {
            int i = b77.c;
            int iCharCount = (int) (j >> 32);
            int iCharCount2 = (int) (j & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(ulVar, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < ulVar.m.length() ? Character.codePointAt(ulVar, iCharCount2) : 10;
            if (ad1.A(iCodePointBefore) && (ad1.z(iCodePointAt) || ad1.v(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(ulVar, iCharCount);
                    }
                } while (ad1.A(iCodePointBefore));
                j = jk6.c(iCharCount, iCharCount2);
            } else if (ad1.A(iCodePointAt) && (ad1.z(iCodePointBefore) || ad1.v(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == ulVar.m.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(ulVar, iCharCount2);
                    }
                } while (ad1.A(iCodePointAt));
                j = jk6.c(iCharCount, iCharCount2);
            }
        }
        int i2 = (int) (4294967295L & j);
        ch5Var.invoke(new cp2(new zr1[]{new dc6(i2, i2), new cc1(b77.d(j), 0)}));
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0264  */
    public static int s(hm3 hm3Var, HandwritingGesture handwritingGesture, s57 s57Var, xo7 xo7Var, ch5 ch5Var) {
        long jH;
        int i;
        r67 r67VarD;
        r67 r67VarD2;
        p67 p67Var;
        ul ulVar = hm3Var.j;
        if (ulVar == null) {
            return 3;
        }
        r67 r67VarD3 = hm3Var.d();
        if (!ulVar.equals((r67VarD3 == null || (p67Var = r67VarD3.a.a) == null) ? null : p67Var.a)) {
            return 3;
        }
        if (handwritingGesture instanceof SelectGesture) {
            SelectGesture selectGesture = (SelectGesture) handwritingGesture;
            long jR = ad1.r(hm3Var, y81.U(selectGesture.getSelectionArea()), selectGesture.getGranularity() == 1 ? 1 : 0);
            if (b77.c(jR)) {
                return c(selectGesture, ch5Var);
            }
            ch5Var.invoke(new dc6((int) (jR >> 32), (int) (jR & 4294967295L)));
            if (s57Var != null) {
                s57Var.e(true);
                return 1;
            }
        } else {
            if (handwritingGesture instanceof DeleteGesture) {
                DeleteGesture deleteGesture = (DeleteGesture) handwritingGesture;
                int i2 = deleteGesture.getGranularity() != 1 ? 0 : 1;
                long jR2 = ad1.r(hm3Var, y81.U(deleteGesture.getDeletionArea()), i2);
                if (b77.c(jR2)) {
                    return c(deleteGesture, ch5Var);
                }
                r(jR2, ulVar, i2 == 1, ch5Var);
                return 1;
            }
            if (!(handwritingGesture instanceof SelectRangeGesture)) {
                if (handwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) handwritingGesture;
                    int i3 = deleteRangeGesture.getGranularity() != 1 ? 0 : 1;
                    long jS = ad1.s(hm3Var, y81.U(deleteRangeGesture.getDeletionStartArea()), y81.U(deleteRangeGesture.getDeletionEndArea()), i3);
                    if (b77.c(jS)) {
                        return c(deleteRangeGesture, ch5Var);
                    }
                    r(jS, ulVar, i3 == 1, ch5Var);
                    return 1;
                }
                if (handwritingGesture instanceof JoinOrSplitGesture) {
                    JoinOrSplitGesture joinOrSplitGesture = (JoinOrSplitGesture) handwritingGesture;
                    if (xo7Var == null) {
                        return c(joinOrSplitGesture, ch5Var);
                    }
                    int iP = ad1.p(hm3Var, ad1.M(joinOrSplitGesture.getJoinOrSplitPoint()), xo7Var);
                    if (iP == -1 || ((r67VarD2 = hm3Var.d()) != null && ad1.u(r67VarD2.a, iP))) {
                        return c(joinOrSplitGesture, ch5Var);
                    }
                    int iCharCount = iP;
                    while (iCharCount > 0) {
                        int iCodePointBefore = Character.codePointBefore(ulVar, iCharCount);
                        if (!ad1.z(iCodePointBefore)) {
                            break;
                        }
                        iCharCount -= Character.charCount(iCodePointBefore);
                    }
                    while (iP < ulVar.m.length()) {
                        int iCodePointAt = Character.codePointAt(ulVar, iP);
                        if (!ad1.z(iCodePointAt)) {
                            break;
                        }
                        iP += Character.charCount(iCodePointAt);
                    }
                    long jC = jk6.c(iCharCount, iP);
                    if (!b77.c(jC)) {
                        r(jC, ulVar, false, ch5Var);
                        return 1;
                    }
                    int i4 = (int) (jC >> 32);
                    ch5Var.invoke(new cp2(new zr1[]{new dc6(i4, i4), new hp0(Stream.ID_UNKNOWN, 1)}));
                    return 1;
                }
                if (handwritingGesture instanceof InsertGesture) {
                    InsertGesture insertGesture = (InsertGesture) handwritingGesture;
                    if (xo7Var == null) {
                        return c(insertGesture, ch5Var);
                    }
                    int iP2 = ad1.p(hm3Var, ad1.M(insertGesture.getInsertionPoint()), xo7Var);
                    if (iP2 == -1 || ((r67VarD = hm3Var.d()) != null && ad1.u(r67VarD.a, iP2))) {
                        return c(insertGesture, ch5Var);
                    }
                    ch5Var.invoke(new cp2(new zr1[]{new dc6(iP2, iP2), new hp0(insertGesture.getTextToInsert(), 1)}));
                    return 1;
                }
                if (!(handwritingGesture instanceof RemoveSpaceGesture)) {
                    return 2;
                }
                RemoveSpaceGesture removeSpaceGesture = (RemoveSpaceGesture) handwritingGesture;
                r67 r67VarD4 = hm3Var.d();
                q67 q67Var = r67VarD4 != null ? r67VarD4.a : null;
                long jM = ad1.M(removeSpaceGesture.getStartPoint());
                long jM2 = ad1.M(removeSpaceGesture.getEndPoint());
                sh3 sh3VarC = hm3Var.c();
                if (q67Var != null) {
                    vg4 vg4Var = q67Var.b;
                    if (sh3VarC == null) {
                        jH = b77.b;
                    } else {
                        long jK = sh3VarC.K(jM);
                        long jK2 = sh3VarC.K(jM2);
                        int iN = ad1.n(vg4Var, jK, xo7Var);
                        int iN2 = ad1.n(vg4Var, jK2, xo7Var);
                        if (iN != -1) {
                            if (iN2 != -1) {
                                iN = Math.min(iN, iN2);
                            }
                            iN2 = iN;
                        } else if (iN2 == -1) {
                            jH = b77.b;
                        }
                        float fB = (vg4Var.b(iN2) + vg4Var.f(iN2)) / 2.0f;
                        int i5 = (int) (jK >> 32);
                        int i6 = (int) (jK2 >> 32);
                        jH = vg4Var.h(new tr5(Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), fB - 0.1f, Math.max(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), fB + 0.1f), 0, yr1.G);
                    }
                } else {
                    jH = b77.b;
                }
                if (b77.c(jH)) {
                    return c(removeSpaceGesture, ch5Var);
                }
                ys5 ys5Var = new ys5();
                ys5Var.i = -1;
                ys5 ys5Var2 = new ys5();
                ys5Var2.i = -1;
                String strF = new gt5("\\s+").f(ulVar.subSequence(b77.f(jH), b77.e(jH)).m, new g32(ys5Var, ys5Var2, (byte) 8));
                int i7 = ys5Var.i;
                if (i7 == -1 || (i = ys5Var2.i) == -1) {
                    return c(removeSpaceGesture, ch5Var);
                }
                int i8 = (int) (jH >> 32);
                ch5Var.invoke(new cp2(new zr1[]{new dc6(i8 + i7, i8 + i), new hp0(strF.substring(i7, strF.length() - (b77.d(jH) - ys5Var2.i)), 1)}));
                return 1;
            }
            SelectRangeGesture selectRangeGesture = (SelectRangeGesture) handwritingGesture;
            long jS2 = ad1.s(hm3Var, y81.U(selectRangeGesture.getSelectionStartArea()), y81.U(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() == 1 ? 1 : 0);
            if (b77.c(jS2)) {
                return c(selectRangeGesture, ch5Var);
            }
            ch5Var.invoke(new dc6((int) (jS2 >> 32), (int) (jS2 & 4294967295L)));
            if (s57Var != null) {
                s57Var.e(true);
            }
        }
        return 1;
    }

    public static boolean t(hm3 hm3Var, PreviewableHandwritingGesture previewableHandwritingGesture, s57 s57Var, CancellationSignal cancellationSignal) {
        p67 p67Var;
        ul ulVar = hm3Var.j;
        if (ulVar != null) {
            r67 r67VarD = hm3Var.d();
            if (ulVar.equals((r67VarD == null || (p67Var = r67VarD.a.a) == null) ? null : p67Var.a)) {
                boolean z = previewableHandwritingGesture instanceof SelectGesture;
                wo2 wo2Var = wo2.i;
                byte b = 1;
                if (z) {
                    SelectGesture selectGesture = (SelectGesture) previewableHandwritingGesture;
                    if (s57Var != null) {
                        long jR = ad1.r(hm3Var, y81.U(selectGesture.getSelectionArea()), selectGesture.getGranularity() != 1 ? 0 : 1);
                        hm3 hm3Var2 = s57Var.d;
                        if (hm3Var2 != null) {
                            hm3Var2.f(jR);
                        }
                        hm3 hm3Var3 = s57Var.d;
                        if (hm3Var3 != null) {
                            hm3Var3.e(b77.b);
                        }
                        if (!b77.c(jR)) {
                            s57Var.u(false);
                            s57Var.r(wo2Var);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof DeleteGesture) {
                    DeleteGesture deleteGesture = (DeleteGesture) previewableHandwritingGesture;
                    if (s57Var != null) {
                        long jR2 = ad1.r(hm3Var, y81.U(deleteGesture.getDeletionArea()), deleteGesture.getGranularity() != 1 ? 0 : 1);
                        hm3 hm3Var4 = s57Var.d;
                        if (hm3Var4 != null) {
                            hm3Var4.e(jR2);
                        }
                        hm3 hm3Var5 = s57Var.d;
                        if (hm3Var5 != null) {
                            hm3Var5.f(b77.b);
                        }
                        if (!b77.c(jR2)) {
                            s57Var.u(false);
                            s57Var.r(wo2Var);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof SelectRangeGesture) {
                    SelectRangeGesture selectRangeGesture = (SelectRangeGesture) previewableHandwritingGesture;
                    if (s57Var != null) {
                        long jS = ad1.s(hm3Var, y81.U(selectRangeGesture.getSelectionStartArea()), y81.U(selectRangeGesture.getSelectionEndArea()), selectRangeGesture.getGranularity() != 1 ? 0 : 1);
                        hm3 hm3Var6 = s57Var.d;
                        if (hm3Var6 != null) {
                            hm3Var6.f(jS);
                        }
                        hm3 hm3Var7 = s57Var.d;
                        if (hm3Var7 != null) {
                            hm3Var7.e(b77.b);
                        }
                        if (!b77.c(jS)) {
                            s57Var.u(false);
                            s57Var.r(wo2Var);
                        }
                    }
                } else if (previewableHandwritingGesture instanceof DeleteRangeGesture) {
                    DeleteRangeGesture deleteRangeGesture = (DeleteRangeGesture) previewableHandwritingGesture;
                    if (s57Var != null) {
                        long jS2 = ad1.s(hm3Var, y81.U(deleteRangeGesture.getDeletionStartArea()), y81.U(deleteRangeGesture.getDeletionEndArea()), deleteRangeGesture.getGranularity() != 1 ? 0 : 1);
                        hm3 hm3Var8 = s57Var.d;
                        if (hm3Var8 != null) {
                            hm3Var8.e(jS2);
                        }
                        hm3 hm3Var9 = s57Var.d;
                        if (hm3Var9 != null) {
                            hm3Var9.f(b77.b);
                        }
                        if (!b77.c(jS2)) {
                            s57Var.u(false);
                            s57Var.r(wo2Var);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new rs0(s57Var, b));
                }
                return true;
            }
        }
        return false;
    }

    public static void u(PendingIntent pendingIntent) {
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            if (Build.VERSION.SDK_INT >= 36) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(4);
            } else {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            }
            pendingIntent.send(activityOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e);
        }
    }

    public static void v(AccessibilityEvent accessibilityEvent, boolean z) {
        accessibilityEvent.setAccessibilityDataSensitive(z);
    }

    public static void w(AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        accessibilityNodeInfo.setAccessibilityDataSensitive(z);
    }

    public static void x(EditorInfo editorInfo) {
        editorInfo.setSupportedHandwritingGestures(o90.E(SelectGesture.class, DeleteGesture.class, SelectRangeGesture.class, DeleteRangeGesture.class, JoinOrSplitGesture.class, InsertGesture.class, RemoveSpaceGesture.class));
        editorInfo.setSupportedHandwritingGesturePreviews(qr.m0(new Class[]{SelectGesture.class, DeleteGesture.class, SelectRangeGesture.class, DeleteRangeGesture.class}));
    }

    public static void y(MediaRouter2 mediaRouter2, RouteListingPreference routeListingPreference) {
        mediaRouter2.setRouteListingPreference(routeListingPreference);
    }

    public static boolean z(MediaRouter2 mediaRouter2) {
        return mediaRouter2.showSystemOutputSwitcher();
    }
}
