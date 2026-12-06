package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v9 implements z34, rq7 {
    public final /* synthetic */ byte i;
    public int m;
    public Object n;

    public v9(byte b) {
        this.i = b;
        switch (b) {
            case 10:
                this.n = new y35(8);
                break;
            default:
                this.n = new LinkedHashMap();
                break;
        }
    }

    @Override // defpackage.z34
    public int A() {
        MediaCodecInfo[] codecInfos = (MediaCodecInfo[]) this.n;
        if (codecInfos == null) {
            codecInfos = new MediaCodecList(this.m).getCodecInfos();
            this.n = codecInfos;
        }
        return codecInfos.length;
    }

    @Override // defpackage.z34
    public boolean J() {
        return true;
    }

    public Object a() {
        Object[] objArr = (Object[]) this.n;
        int i = this.m;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object obj = objArr[i2];
        obj.getClass();
        objArr[i2] = null;
        this.m--;
        return obj;
    }

    public void b() {
        this.m = 0;
        Iterator it = ((LinkedHashMap) this.n).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                qq5 qq5Var = (qq5) on0.m0(arrayList);
                if ((qq5Var != null ? (Bitmap) qq5Var.b.get() : null) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int i3 = i2 - i;
                    if (((qq5) arrayList.get(i3)).b.get() == null) {
                        arrayList.remove(i3);
                        i++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @Override // defpackage.rq7
    public synchronized p94 c(o94 o94Var) {
        try {
            ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.n).get(o94Var);
            p94 p94Var = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                qq5 qq5Var = (qq5) arrayList.get(i);
                Bitmap bitmap = (Bitmap) qq5Var.b.get();
                p94 p94Var2 = bitmap != null ? new p94(bitmap, qq5Var.c) : null;
                if (p94Var2 != null) {
                    p94Var = p94Var2;
                    break;
                }
            }
            int i2 = this.m;
            this.m = i2 + 1;
            if (i2 >= 10) {
                b();
            }
            return p94Var;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.z34
    public MediaCodecInfo d(int i) {
        MediaCodecInfo[] codecInfos = (MediaCodecInfo[]) this.n;
        if (codecInfos == null) {
            codecInfos = new MediaCodecList(this.m).getCodecInfos();
            this.n = codecInfos;
        }
        return codecInfos[i];
    }

    @Override // defpackage.rq7
    public synchronized void e(int i) {
        if (i >= 10 && i != 20) {
            b();
        }
    }

    public w9 f() {
        r9 r9Var = (r9) this.n;
        ContextThemeWrapper contextThemeWrapper = r9Var.a;
        w9 w9Var = new w9(contextThemeWrapper, this.m);
        View view = r9Var.e;
        u9 u9Var = w9Var.q;
        if (view != null) {
            u9Var.n = view;
        } else {
            CharSequence charSequence = r9Var.d;
            if (charSequence != null) {
                u9Var.d = charSequence;
                TextView textView = u9Var.l;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = r9Var.c;
            if (drawable != null) {
                u9Var.j = drawable;
                ImageView imageView = u9Var.k;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    u9Var.k.setImageDrawable(drawable);
                }
            }
        }
        if (r9Var.g != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) r9Var.b.inflate(u9Var.r, (ViewGroup) null);
            int i = r9Var.i ? u9Var.s : u9Var.t;
            ListAdapter t9Var = r9Var.g;
            if (t9Var == null) {
                t9Var = new t9(contextThemeWrapper, i, R.id.text1, null);
            }
            u9Var.o = t9Var;
            u9Var.p = r9Var.j;
            if (r9Var.h != null) {
                alertController$RecycleListView.setOnItemClickListener(new q9(r9Var, u9Var));
            }
            if (r9Var.i) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            u9Var.e = alertController$RecycleListView;
        }
        w9Var.setCancelable(true);
        w9Var.setCanceledOnTouchOutside(true);
        w9Var.setOnCancelListener(null);
        w9Var.setOnDismissListener(null);
        v94 v94Var = r9Var.f;
        if (v94Var != null) {
            w9Var.setOnKeyListener(v94Var);
        }
        return w9Var;
    }

    @Override // defpackage.rq7
    public synchronized void g(o94 o94Var, Bitmap bitmap, Map map, int i) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.n;
            Object arrayList = linkedHashMap.get(o94Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(o94Var, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            qq5 qq5Var = new qq5(iIdentityHashCode, new WeakReference(bitmap), map, i);
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    arrayList2.add(qq5Var);
                    break;
                }
                qq5 qq5Var2 = (qq5) arrayList2.get(i2);
                if (i >= qq5Var2.d) {
                    if (qq5Var2.a != iIdentityHashCode || qq5Var2.b.get() != bitmap) {
                        arrayList2.add(i2, qq5Var);
                        break;
                    } else {
                        arrayList2.set(i2, qq5Var);
                        break;
                    }
                }
                i2++;
            }
            int i3 = this.m;
            this.m = i3 + 1;
            if (i3 >= 10) {
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public tg7 h(int i, dm0 dm0Var) {
        String str = (String) dm0Var.m;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new n65(new qg4(str));
            }
            if (i == 21) {
                return new n65(new fr1());
            }
            if (i == 27) {
                if (l(4)) {
                    return null;
                }
                return new n65(new po2(new x76(j(dm0Var), (byte) 0), l(1), l(8)));
            }
            if (i == 36) {
                return new n65(new ro2(new x76(j(dm0Var), (byte) 0)));
            }
            if (i == 89) {
                return new n65(new fr1((List) dm0Var.n));
            }
            if (i != 138) {
                if (i == 172) {
                    return new n65(new a3(str, (byte) 1));
                }
                if (i == 257) {
                    return new x66(new q84("application/vnd.dvb.ait"));
                }
                if (i == 134) {
                    if (l(16)) {
                        return null;
                    }
                    return new x66(new q84("application/x-scte35"));
                }
                if (i != 135) {
                    switch (i) {
                        case 15:
                            if (l(2)) {
                                return null;
                            }
                            return new n65(new n7(false, str));
                        case 16:
                            return new n65(new mo2(new x76(j(dm0Var), (byte) 1)));
                        case 17:
                            if (l(2)) {
                                return null;
                            }
                            return new n65(new fh3(str));
                        default:
                            switch (i) {
                                case Token.CASE /* 128 */:
                                    break;
                                case Token.DEFAULT /* 129 */:
                                    break;
                                case 130:
                                    if (!l(64)) {
                                        return null;
                                    }
                                    break;
                                default:
                                    return null;
                            }
                            break;
                    }
                }
                return new n65(new a3(str, (byte) 0));
            }
            return new n65(new qq1(str));
        }
        return new n65(new jo2(new x76(j(dm0Var), (byte) 1)));
    }

    public void i(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.n;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.n = Arrays.copyOf(cArr, i3);
        }
    }

    public List j(dm0 dm0Var) {
        String str;
        int i;
        List list = (List) this.n;
        if (l(32)) {
            return list;
        }
        y35 y35Var = new y35((byte[]) dm0Var.o);
        while (y35Var.a() > 0) {
            int iU = y35Var.u();
            int iU2 = y35Var.b + y35Var.u();
            if (iU == 134) {
                ArrayList arrayList = new ArrayList();
                int iU3 = y35Var.u() & 31;
                for (int i2 = 0; i2 < iU3; i2++) {
                    String strS = y35Var.s(3, dj0.c);
                    int iU4 = y35Var.u();
                    boolean z = (iU4 & Token.CASE) != 0;
                    if (z) {
                        i = iU4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bU = (byte) y35Var.u();
                    y35Var.G(1);
                    List listSingletonList = z ? Collections.singletonList((bU & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    oc2 oc2Var = new oc2();
                    oc2Var.k = str;
                    oc2Var.c = strS;
                    oc2Var.C = i;
                    oc2Var.m = listSingletonList;
                    arrayList.add(new pc2(oc2Var));
                }
                list = arrayList;
            }
            y35Var.F(iU2);
        }
        return list;
    }

    public boolean k() {
        return this.m < ((ArrayList) this.n).size();
    }

    public boolean l(int i) {
        return (this.m & i) != 0;
    }

    public long m(l71 l71Var) {
        y35 y35Var = (y35) this.n;
        int i = 0;
        l71Var.g(y35Var.a, 0, 1, false);
        int i2 = y35Var.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = Token.CASE;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        l71Var.g(y35Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (y35Var.a[i] & 255) + (i5 << 8);
        }
        this.m = i4 + 1 + this.m;
        return i5;
    }

    public void n() {
        ri0 ri0Var = ri0.c;
        char[] cArr = (char[]) this.n;
        ri0Var.getClass();
        cArr.getClass();
        synchronized (ri0Var) {
            int i = ri0Var.b;
            if (cArr.length + i < or.a) {
                ri0Var.b = i + cArr.length;
                ri0Var.a.addLast(cArr);
            }
        }
    }

    public void o(Object obj) {
        Object[] objArr = (Object[]) this.n;
        int i = this.m;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == obj) {
                ed0.l("Already in the pool!");
                return;
            }
        }
        int i3 = this.m;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.m = i3 + 1;
        }
    }

    @Override // defpackage.z34
    public boolean p(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public void q(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        i(this.m, length);
        str.getChars(0, str.length(), (char[]) this.n, this.m);
        this.m += length;
    }

    public String toString() {
        switch (this.i) {
            case 3:
                return new String((char[]) this.n, 0, this.m);
            default:
                return super.toString();
        }
    }

    @Override // defpackage.z34
    public boolean z(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    public v9(dv0 dv0Var, int i) {
        this.i = (byte) 11;
        fd1.o(dv0Var);
        this.n = dv0Var;
        this.m = i;
    }

    public /* synthetic */ v9(byte b, boolean z) {
        this.i = b;
    }

    public v9(int i) {
        this.i = (byte) 7;
        if (i > 0) {
            this.n = new Object[i];
        } else {
            ed0.j("The max pool size must be > 0");
            throw null;
        }
    }

    public v9(int i, IOException iOException) {
        this.i = (byte) 4;
        this.n = iOException;
        this.m = i;
    }

    public v9(int i, List list) {
        this.i = (byte) 1;
        this.m = i;
        this.n = list;
    }

    public v9(ArrayList arrayList) {
        this.i = (byte) 9;
        this.n = arrayList;
    }

    public v9(Context context) {
        this.i = (byte) 0;
        int iF = w9.f(context, 0);
        this.n = new r9(new ContextThemeWrapper(context, w9.f(context, iF)));
        this.m = iF;
    }

    public v9(boolean z, boolean z2) {
        this.i = (byte) 5;
        this.m = (z || z2) ? 1 : 0;
    }
}
