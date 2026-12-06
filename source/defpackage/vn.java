package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.auditive.app.R;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vn {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public vn() {
        this.a = (byte) 0;
        this.b = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.c = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.d = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        this.e = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.f = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.g = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public static boolean c(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList g(Context context, int i) {
        int iC = q87.c(context, R.attr.colorControlHighlight);
        int iB = q87.b(context, R.attr.colorButtonNormal);
        int[] iArr = q87.b;
        int[] iArr2 = q87.d;
        int iG = qo0.g(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, q87.c, q87.f}, new int[]{iB, iG, qo0.g(iC, i), i});
    }

    public static u84 h(oy1 oy1Var, m23 m23Var, u84 u84Var, s97 s97Var) {
        int iB;
        u97 u97VarO = oy1Var.o();
        oy1Var.g0();
        if (oy1Var.a0.a.p()) {
            iB = 0;
        } else {
            o85 o85Var = oy1Var.a0;
            iB = o85Var.a.b(o85Var.b.a);
        }
        Object objL = u97VarO.p() ? null : u97VarO.l(iB);
        int iB2 = (oy1Var.B() || u97VarO.p()) ? -1 : u97VarO.f(iB, s97Var, false).b(nl7.J(oy1Var.m()) - s97Var.p);
        for (int i = 0; i < m23Var.size(); i++) {
            u84 u84Var2 = (u84) m23Var.get(i);
            if (o(u84Var2, objL, oy1Var.B(), oy1Var.i(), oy1Var.j(), iB2)) {
                return u84Var2;
            }
        }
        if (m23Var.isEmpty() && u84Var != null && o(u84Var, objL, oy1Var.B(), oy1Var.i(), oy1Var.j(), iB2)) {
            return u84Var;
        }
        return null;
    }

    public static LayerDrawable l(jw5 jw5Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableD = jw5Var.d(context, R.drawable.abc_star_black_48dp);
        Drawable drawableD2 = jw5Var.d(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableD instanceof BitmapDrawable) && drawableD.getIntrinsicWidth() == dimensionPixelSize && drawableD.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableD;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableD.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableD2 instanceof BitmapDrawable) && drawableD2.getIntrinsicWidth() == dimensionPixelSize && drawableD2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableD2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableD2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static boolean o(u84 u84Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = u84Var.a;
        int i4 = u84Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && u84Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && u84Var.e == i3;
    }

    public static r61 r(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                gc2.k(gn4.l(i3, "Invalid value size: "));
                return null;
            }
            int iMin = Math.min(i3, 10485760);
            byte[] bArrCopyOf = nl7.f;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, 10485760);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new r61(map);
    }

    public static void s(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterF;
        int[] iArr = qp1.a;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = wn.b;
        }
        PorterDuff.Mode mode2 = wn.b;
        synchronized (wn.class) {
            porterDuffColorFilterF = jw5.f(i, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterF);
    }

    public static void v(r61 r61Var, DataOutputStream dataOutputStream) {
        Set<Map.Entry> setEntrySet = r61Var.b.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public void a(String str, String str2) {
        HashMap map = (HashMap) this.g;
        if (map != null) {
            map.put(str, str2);
        } else {
            ed0.l("Property \"autoMetadata\" has not been set");
        }
    }

    public void b(ie2 ie2Var, u84 u84Var, u97 u97Var) {
        if (u84Var == null) {
            return;
        }
        if (u97Var.b(u84Var.a) != -1) {
            ie2Var.P(u84Var, u97Var);
            return;
        }
        u97 u97Var2 = (u97) ((wt5) this.d).get(u84Var);
        if (u97Var2 != null) {
            ie2Var.P(u84Var, u97Var2);
        }
    }

    public c00 d() {
        String strConcat = ((String) this.b) == null ? " transportName" : VideoStream.RESOLUTION_UNKNOWN;
        if (((yt1) this.d) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.e) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.f) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.g) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new c00((String) this.b, (Integer) this.c, (yt1) this.d, ((Long) this.e).longValue(), ((Long) this.f).longValue(), (HashMap) this.g);
        }
        ed0.l("Missing required properties:".concat(strConcat));
        return null;
    }

    public gq5 e() {
        Context context = (Context) this.b;
        j91 j91Var = (j91) this.c;
        lz6 lz6Var = (lz6) this.d;
        if (lz6Var == null) {
            final byte b = 0;
            lz6Var = new lz6(new qf2(this) { // from class: q13
                public final /* synthetic */ vn m;

                {
                    this.m = this;
                }

                @Override // defpackage.qf2
                public final Object b() {
                    dq5 dq5VarA;
                    byte b2 = b;
                    vn vnVar = this.m;
                    switch (b2) {
                        case 0:
                            return new n94((Context) vnVar.b).a();
                        default:
                            yr1 yr1Var = yr1.E;
                            Context context2 = (Context) vnVar.b;
                            synchronized (yr1Var) {
                                try {
                                    dq5VarA = yr1.F;
                                    if (dq5VarA == null) {
                                        cg1 cg1Var = new cg1();
                                        Bitmap.Config[] configArr = g.a;
                                        File cacheDir = context2.getCacheDir();
                                        if (cacheDir == null) {
                                            throw new IllegalStateException("cacheDir == null");
                                        }
                                        cacheDir.mkdirs();
                                        File fileX = c62.X(cacheDir, "image_cache");
                                        String str = l45.m;
                                        cg1Var.a = b98.j(fileX);
                                        dq5VarA = cg1Var.a();
                                        yr1.F = dq5VarA;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return dq5VarA;
                    }
                }
            });
        }
        lz6 lz6Var2 = (lz6) this.e;
        if (lz6Var2 == null) {
            final byte b2 = 1;
            lz6Var2 = new lz6(new qf2(this) { // from class: q13
                public final /* synthetic */ vn m;

                {
                    this.m = this;
                }

                @Override // defpackage.qf2
                public final Object b() {
                    dq5 dq5VarA;
                    byte b3 = b2;
                    vn vnVar = this.m;
                    switch (b3) {
                        case 0:
                            return new n94((Context) vnVar.b).a();
                        default:
                            yr1 yr1Var = yr1.E;
                            Context context2 = (Context) vnVar.b;
                            synchronized (yr1Var) {
                                try {
                                    dq5VarA = yr1.F;
                                    if (dq5VarA == null) {
                                        cg1 cg1Var = new cg1();
                                        Bitmap.Config[] configArr = g.a;
                                        File cacheDir = context2.getCacheDir();
                                        if (cacheDir == null) {
                                            throw new IllegalStateException("cacheDir == null");
                                        }
                                        cacheDir.mkdirs();
                                        File fileX = c62.X(cacheDir, "image_cache");
                                        String str = l45.m;
                                        cg1Var.a = b98.j(fileX);
                                        dq5VarA = cg1Var.a();
                                        yr1.F = dq5VarA;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return dq5VarA;
                    }
                }
            });
        }
        Lazy lz6Var3 = (x33) this.f;
        if (lz6Var3 == null) {
            lz6Var3 = new lz6(new bm2((byte) 8));
        }
        pt1 pt1Var = pt1.i;
        return new gq5(context, j91Var, lz6Var, lz6Var2, lz6Var3, new vq0(pt1Var, pt1Var, pt1Var, pt1Var, pt1Var), (r13) this.g);
    }

    public uc0 f() {
        uc0 uc0Var = (uc0) this.g;
        if (uc0Var != null) {
            return uc0Var;
        }
        uc0 uc0Var2 = uc0.n;
        uc0 uc0VarC0 = fu4.c0((up2) this.d);
        this.g = uc0VarC0;
        return uc0VarC0;
    }

    public void i() {
        Messenger messenger;
        m24 m24Var = ((n24) this.g).a;
        m71 m71Var = m24Var.f;
        if (m71Var != null && (messenger = m24Var.g) != null) {
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 7;
                messageObtain.arg1 = 1;
                messageObtain.setData(null);
                messageObtain.replyTo = messenger;
                ((Messenger) m71Var.m).send(messageObtain);
            } catch (RemoteException unused) {
                Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
            }
        }
        m24Var.b.disconnect();
        ((BroadcastReceiver.PendingResult) this.f).finish();
    }

    public nd0 j(String str) {
        return (nd0) ((HashMap) this.b).get(str);
    }

    public nd0 k(String str) {
        HashMap map = (HashMap) this.b;
        nd0 nd0Var = (nd0) map.get(str);
        if (nd0Var != null) {
            return nd0Var;
        }
        SparseArray sparseArray = (SparseArray) this.c;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        nd0 nd0Var2 = new nd0(iKeyAt, str, r61.c);
        map.put(str, nd0Var2);
        sparseArray.put(iKeyAt, str);
        ((SparseBooleanArray) this.e).put(iKeyAt, true);
        ((od0) this.f).j(nd0Var2);
        return nd0Var2;
    }

    public ColorStateList m(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return oe.A(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return oe.A(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return g(context, q87.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return g(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return g(context, q87.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return oe.A(context, R.color.abc_tint_spinner);
            }
            if (c(i, (int[]) this.c)) {
                return q87.d(context, R.attr.colorControlNormal);
            }
            if (c(i, (int[]) this.f)) {
                return oe.A(context, R.color.abc_tint_default);
            }
            if (c(i, (int[]) this.g)) {
                return oe.A(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return oe.A(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = q87.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = q87.b;
            iArr2[0] = q87.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = q87.e;
            iArr2[1] = q87.c(context, R.attr.colorControlActivated);
            iArr[2] = q87.f;
            iArr2[2] = q87.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = q87.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = q87.e;
            iArr2[1] = q87.c(context, R.attr.colorControlActivated);
            iArr[2] = q87.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void n(long j) {
        od0 od0Var;
        SparseArray sparseArray = (SparseArray) this.c;
        HashMap map = (HashMap) this.b;
        od0 od0Var2 = (od0) this.f;
        od0Var2.o(j);
        od0 od0Var3 = (od0) this.g;
        if (od0Var3 != null) {
            od0Var3.o(j);
        }
        if (od0Var2.l() || (od0Var = (od0) this.g) == null || !od0Var.l()) {
            od0Var2.p(map, sparseArray);
        } else {
            ((od0) this.g).p(map, sparseArray);
            od0Var2.b(map);
        }
        od0 od0Var4 = (od0) this.g;
        if (od0Var4 != null) {
            od0Var4.v();
            this.g = null;
        }
    }

    public void p(String str) {
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.e;
        HashMap map = (HashMap) this.b;
        nd0 nd0Var = (nd0) map.get(str);
        if (nd0Var != null && nd0Var.c.isEmpty() && nd0Var.d.isEmpty()) {
            map.remove(str);
            int i = nd0Var.a;
            boolean z = sparseBooleanArray.get(i);
            ((od0) this.f).d(nd0Var, z);
            SparseArray sparseArray = (SparseArray) this.c;
            if (z) {
                sparseArray.remove(i);
                sparseBooleanArray.delete(i);
            } else {
                sparseArray.put(i, null);
                ((SparseBooleanArray) this.d).put(i, true);
            }
        }
    }

    public xn0 q() {
        xn0 xn0Var = new xn0();
        xn0Var.p = new LinkedHashMap();
        xn0Var.m = (zz2) this.b;
        xn0Var.n = (String) this.c;
        xn0Var.o = (mv5) this.e;
        Map map = (Map) this.f;
        xn0Var.p = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        xn0Var.i = ((up2) this.d).d();
        return xn0Var;
    }

    public void t() {
        ((od0) this.f).n((HashMap) this.b);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.d;
        int size = sparseBooleanArray.size();
        for (int i = 0; i < size; i++) {
            ((SparseArray) this.c).remove(sparseBooleanArray.keyAt(i));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.e).clear();
    }

    public String toString() {
        switch (this.a) {
            case 10:
                Map map = (Map) this.f;
                StringBuilder sb = new StringBuilder("Request{method=");
                sb.append((String) this.c);
                sb.append(", url=");
                sb.append((zz2) this.b);
                up2 up2Var = (up2) this.d;
                if (up2Var.size() != 0) {
                    sb.append(", headers=[");
                    Iterator it = up2Var.iterator();
                    int i = 0;
                    while (true) {
                        f1 f1Var = (f1) it;
                        if (f1Var.hasNext()) {
                            Object next = f1Var.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                o90.O();
                                throw null;
                            }
                            Pair pair = (Pair) next;
                            String str = (String) pair.i;
                            String str2 = (String) pair.m;
                            if (i > 0) {
                                sb.append(", ");
                            }
                            sb.append(str);
                            sb.append(':');
                            sb.append(str2);
                            i = i2;
                        } else {
                            sb.append(']');
                        }
                    }
                }
                if (!map.isEmpty()) {
                    sb.append(", tags=");
                    sb.append(map);
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(u97 u97Var) {
        m23 m23Var;
        ie2 ie2Var = new ie2(4);
        if (((m23) this.c).isEmpty()) {
            b(ie2Var, (u84) this.f, u97Var);
            if (!be1.T((u84) this.g, (u84) this.f)) {
                b(ie2Var, (u84) this.g, u97Var);
            }
            if (!be1.T((u84) this.e, (u84) this.f) && !be1.T((u84) this.e, (u84) this.g)) {
                b(ie2Var, (u84) this.e, u97Var);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((m23) this.c).size();
                m23Var = (m23) this.c;
                if (i >= size) {
                    break;
                }
                b(ie2Var, (u84) m23Var.get(i), u97Var);
                i++;
            }
            if (!m23Var.contains((u84) this.e)) {
                b(ie2Var, (u84) this.e, u97Var);
            }
        }
        this.d = ie2Var.g();
    }

    public vn(Set set, String str, String str2) {
        this.a = (byte) 3;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.b = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.d = str;
        this.e = str2;
        this.f = ml6.b;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.c = Collections.unmodifiableSet(hashSet);
            return;
        }
        throw g21.i(it);
    }

    public vn(zz2 zz2Var, String str, up2 up2Var, mv5 mv5Var, Map map) {
        this.a = (byte) 10;
        zz2Var.getClass();
        str.getClass();
        this.b = zz2Var;
        this.c = str;
        this.d = up2Var;
        this.e = mv5Var;
        this.f = map;
    }

    public /* synthetic */ vn(byte b) {
        this.a = b;
    }

    public vn(Context context) {
        this.a = (byte) 8;
        this.b = context.getApplicationContext();
        this.c = f.a;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = new r13(true, true, true, 4, px1.i);
    }

    public vn(st6 st6Var, File file) {
        this.a = (byte) 2;
        this.b = new HashMap();
        this.c = new SparseArray();
        this.d = new SparseBooleanArray();
        this.e = new SparseBooleanArray();
        je7 je7Var = new je7();
        je7Var.i = st6Var;
        je7Var.m = new SparseArray();
        File file2 = new File(file, "cached_content_index.exi");
        sc0 sc0Var = new sc0();
        sc0Var.m = null;
        sc0Var.n = null;
        sc0Var.o = new v63(file2);
        this.f = je7Var;
        this.g = sc0Var;
    }

    public vn(s27 s27Var) {
        this.a = (byte) 7;
        s27Var.getClass();
        this.b = s27Var;
        this.g = pv2.a;
    }

    public vn(m02 m02Var) {
        this.a = (byte) 5;
        this.b = m02Var;
        this.c = new HashMap();
        this.d = new HashSet();
        this.e = new HashMap();
    }

    public vn(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
        this.a = (byte) 9;
        this.b = new l24(this);
        this.d = context;
        this.e = intent;
        this.f = pendingResult;
    }

    public vn(s97 s97Var) {
        this.a = (byte) 4;
        this.b = s97Var;
        j23 j23Var = m23.m;
        this.c = rt5.p;
        this.d = wt5.r;
    }
}
