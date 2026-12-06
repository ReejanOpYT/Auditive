package defpackage;

import android.app.AlertDialog;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.WindowInsetsAnimation;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.model.WorkName;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkTag;
import androidx.work.impl.model.WorkTagDao;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bp7 implements ix6, r76, WorkNameDao, WorkTagDao, fx4, pu5, n28 {
    public final /* synthetic */ byte i;
    public Object m;
    public Object n;

    public bp7(byte b) {
        this.i = b;
        switch (b) {
            case 1:
                this.m = new qm4(new Reference[16]);
                this.n = new ReferenceQueue();
                break;
            case 2:
                this.m = new y35();
                this.n = new gr7();
                break;
            case 7:
                List list = Collections.EMPTY_LIST;
                this.m = list;
                this.n = list;
                break;
            case 8:
                this.m = Collections.synchronizedMap(new WeakHashMap());
                this.n = Collections.synchronizedMap(new WeakHashMap());
                break;
            default:
                this.m = new bm6(0);
                this.n = new ju3((Object) null);
                break;
        }
    }

    @Override // androidx.work.impl.model.WorkTagDao
    public void a(WorkTag workTag) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.m;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((pc1) this.n).l(workTag);
            workDatabase_Impl.q();
        } finally {
            workDatabase_Impl.n();
        }
    }

    @Override // defpackage.pu5
    public void accept(Object obj, Object obj2) {
        n27 n27Var = (n27) obj2;
        r58 r58Var = (r58) this.m;
        String str = (String) this.n;
        ne8 ne8Var = (ne8) obj;
        fd1.q("Not connected to device", r58Var.F == 3);
        s38 s38Var = (s38) ne8Var.i();
        sm smVarX = dj6.x();
        Parcel parcelE = s38Var.e();
        parcelE.writeString(str);
        a68.b(parcelE, smVarX);
        s38Var.n(parcelE, 5);
        synchronized (r58Var.s) {
            try {
                if (r58Var.p != null) {
                    n27Var.a(new qm(new Status(2001, null, null, null)));
                } else {
                    r58Var.p = n27Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.n28
    public void b(Bitmap bitmap) {
        bp7 bp7Var = (bp7) this.m;
        bp7Var.n = bitmap;
        p88 p88Var = (p88) this.n;
        p88Var.l = bp7Var;
        p88Var.a();
    }

    @Override // androidx.work.impl.model.WorkTagDao
    public ArrayList c(String str) throws IOException {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.m;
        wy5 wy5VarC = wy5.c(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            wy5VarC.f(1);
        } else {
            wy5VarC.m(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorI0 = ua3.i0(workDatabase_Impl, wy5VarC, false);
        try {
            ArrayList arrayList = new ArrayList(cursorI0.getCount());
            while (cursorI0.moveToNext()) {
                arrayList.add(cursorI0.getString(0));
            }
            cursorI0.close();
            wy5VarC.e();
            return arrayList;
        } catch (Throwable th) {
            cursorI0.close();
            wy5VarC.e();
            throw th;
        }
    }

    @Override // defpackage.fx4
    public void d(sc0 sc0Var) {
        ((Map) ((bp7) this.n).n).remove((n27) this.m);
    }

    @Override // androidx.work.impl.model.WorkNameDao
    public void f(WorkName workName) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.m;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((pc1) this.n).l(workName);
            workDatabase_Impl.q();
        } finally {
            workDatabase_Impl.n();
        }
    }

    @Override // androidx.work.impl.model.WorkNameDao
    public ArrayList g(String str) throws IOException {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.m;
        wy5 wy5VarC = wy5.c(1, "SELECT name FROM workname WHERE work_spec_id=?");
        if (str == null) {
            wy5VarC.f(1);
        } else {
            wy5VarC.m(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorI0 = ua3.i0(workDatabase_Impl, wy5VarC, false);
        try {
            ArrayList arrayList = new ArrayList(cursorI0.getCount());
            while (cursorI0.moveToNext()) {
                arrayList.add(cursorI0.getString(0));
            }
            cursorI0.close();
            wy5VarC.e();
            return arrayList;
        } catch (Throwable th) {
            cursorI0.close();
            wy5VarC.e();
            throw th;
        }
    }

    public void h(ss5 ss5Var, n02 n02Var) {
        bm6 bm6Var = (bm6) this.m;
        ap7 ap7VarA = (ap7) bm6Var.get(ss5Var);
        if (ap7VarA == null) {
            ap7VarA = ap7.a();
            bm6Var.put(ss5Var, ap7VarA);
        }
        ap7VarA.c = n02Var;
        ap7VarA.a |= 8;
    }

    @Override // defpackage.r76
    public int i(int i) {
        CharSequence charSequence = (CharSequence) this.m;
        do {
            i = ((xo) this.n).l(i);
            if (i == -1 || i == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // defpackage.r76
    public int j(int i) {
        do {
            i = ((xo) this.n).p(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.m).charAt(i - 1)));
        return i;
    }

    public n02 k(ss5 ss5Var, int i) {
        ap7 ap7Var;
        n02 n02Var;
        bm6 bm6Var = (bm6) this.m;
        int iC = bm6Var.c(ss5Var);
        if (iC >= 0 && (ap7Var = (ap7) bm6Var.h(iC)) != null) {
            int i2 = ap7Var.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                ap7Var.a = i3;
                if (i == 4) {
                    n02Var = ap7Var.b;
                } else if (i == 8) {
                    n02Var = ap7Var.c;
                } else {
                    ed0.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    bm6Var.f(iC);
                    ap7Var.a = 0;
                    ap7Var.b = null;
                    ap7Var.c = null;
                    ap7.d.o(ap7Var);
                }
                return n02Var;
            }
        }
        return null;
    }

    public void l(ss5 ss5Var) {
        ap7 ap7Var = (ap7) ((bm6) this.m).get(ss5Var);
        if (ap7Var == null) {
            return;
        }
        ap7Var.a &= -2;
    }

    public void m(ss5 ss5Var) {
        ju3 ju3Var = (ju3) this.n;
        for (int iF = ju3Var.f() - 1; iF >= 0; iF--) {
            if (ss5Var == ju3Var.g(iF)) {
                Object[] objArr = ju3Var.n;
                Object obj = objArr[iF];
                Object obj2 = d18.v;
                if (obj == obj2) {
                    break;
                }
                objArr[iF] = obj2;
                ju3Var.i = true;
                break;
            }
        }
        ap7 ap7Var = (ap7) ((bm6) this.m).remove(ss5Var);
        if (ap7Var != null) {
            ap7Var.a = 0;
            ap7Var.b = null;
            ap7Var.c = null;
            ap7.d.o(ap7Var);
        }
    }

    public void n(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        Map map3 = (Map) this.m;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = (Map) this.n;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).c(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((n27) entry2.getKey()).c(new qm(status));
            }
        }
    }

    public String o() {
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) this.m;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                ed0.j("Invalid application ID: ".concat(str));
                return null;
            }
            sb.append("/");
            sb.append(upperCase);
        }
        Collection<String> collection = (Collection) this.n;
        boolean z = false;
        if (collection != null) {
            if (collection.isEmpty()) {
                ed0.j("Must specify at least one namespace");
                return null;
            }
            boolean z2 = str != null;
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z3 = true;
            for (String string : collection) {
                zg0.b(string);
                if (!z3) {
                    sb.append(",");
                }
                if (!zg0.a.matcher(string).matches()) {
                    StringBuilder sb2 = new StringBuilder(string.length());
                    for (int i = 0; i < string.length(); i++) {
                        char cCharAt = string.charAt(i);
                        if ((cCharAt < 'A' || cCharAt > 'Z') && ((cCharAt < 'a' || cCharAt > 'z') && !((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '_' || cCharAt == '-' || cCharAt == '.' || cCharAt == ':'))) {
                            sb2.append(String.format("%%%04x", Integer.valueOf(cCharAt)));
                        } else {
                            sb2.append(cCharAt);
                        }
                    }
                    string = sb2.toString();
                }
                sb.append(string);
                z3 = false;
            }
            z = z2;
        } else if (str != null) {
            z = true;
        }
        if (true != z && collection == null) {
            sb.append("/");
        }
        if (collection == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override // defpackage.r76
    public int p(int i) {
        do {
            i = ((xo) this.n).p(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.m).charAt(i)));
        return i;
    }

    @Override // defpackage.r76
    public int r(int i) {
        do {
            i = ((xo) this.n).l(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.m).charAt(i - 1)));
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0232  */
    /* JADX WARN: Code duplicated, block: B:129:0x0253  */
    /* JADX WARN: Code duplicated, block: B:130:0x025e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0267  */
    /* JADX WARN: Code duplicated, block: B:133:0x0271  */
    /* JADX WARN: Code duplicated, block: B:135:0x0279  */
    /* JADX WARN: Code duplicated, block: B:137:0x0281  */
    /* JADX WARN: Code duplicated, block: B:138:0x0285  */
    /* JADX WARN: Code duplicated, block: B:140:0x028d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0294  */
    /* JADX WARN: Code duplicated, block: B:143:0x029c  */
    /* JADX WARN: Code duplicated, block: B:149:0x02af  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:153:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:158:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:163:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:166:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:168:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:170:0x0302  */
    /* JADX WARN: Code duplicated, block: B:172:0x030a  */
    /* JADX WARN: Code duplicated, block: B:174:0x031a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0334  */
    /* JADX WARN: Code duplicated, block: B:178:0x0345  */
    /* JADX WARN: Code duplicated, block: B:181:0x034e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0350  */
    /* JADX WARN: Code duplicated, block: B:185:0x0359  */
    /* JADX WARN: Code duplicated, block: B:186:0x035b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0364  */
    /* JADX WARN: Code duplicated, block: B:193:0x036c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0371  */
    /* JADX WARN: Code duplicated, block: B:195:0x0376  */
    /* JADX WARN: Code duplicated, block: B:197:0x0389  */
    /* JADX WARN: Code duplicated, block: B:238:0x0368 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x031a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v16 */
    @Override // defpackage.ix6
    public void t(byte[] bArr, int i, int i2, hx6 hx6Var, kw0 kw0Var) {
        ir7 ir7VarD;
        String strTrim;
        int i3;
        String string;
        int i4;
        Matcher matcher;
        String strGroup;
        byte b;
        boolean z;
        bp7 bp7Var = this;
        y35 y35Var = (y35) bp7Var.m;
        y35Var.D(i + i2, bArr);
        y35Var.F(i);
        ArrayList arrayList = new ArrayList();
        try {
            pr7.d(y35Var);
            while (!TextUtils.isEmpty(y35Var.h(dj0.c))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z2 = false;
                int i5 = -1;
                int i6 = 0;
                byte b2 = -1;
                while (true) {
                    int i7 = 1;
                    if (b2 == -1) {
                        i6 = y35Var.b;
                        String strH = y35Var.h(dj0.c);
                        if (strH == null) {
                            b2 = 0;
                        } else if ("STYLE".equals(strH)) {
                            b2 = 2;
                        } else {
                            b2 = strH.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                        }
                    } else {
                        y35Var.F(i6);
                        if (b2 == 0) {
                            ac1.U(new q84(arrayList2), hx6Var, kw0Var);
                            return;
                        }
                        if (b2 == 1) {
                            while (!TextUtils.isEmpty(y35Var.h(dj0.c))) {
                            }
                        } else {
                            String str = null;
                            if (b2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    ed0.j("A style block was found after the first cue.");
                                    return;
                                }
                                y35Var.h(dj0.c);
                                gr7 gr7Var = (gr7) bp7Var.n;
                                y35 y35Var2 = gr7Var.a;
                                StringBuilder sb = gr7Var.b;
                                sb.setLength(0);
                                int i8 = y35Var.b;
                                while (!TextUtils.isEmpty(y35Var.h(dj0.c))) {
                                }
                                y35Var2.D(y35Var.b, y35Var.a);
                                y35Var2.F(i8);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    gr7.c(y35Var2);
                                    if (y35Var2.a() >= 5 && "::cue".equals(y35Var2.s(5, dj0.c))) {
                                        int i9 = y35Var2.b;
                                        String strB = gr7.b(y35Var2, sb);
                                        if (strB == null) {
                                            strTrim = str;
                                        } else if ("{".equals(strB)) {
                                            y35Var2.F(i9);
                                            strTrim = VideoStream.RESOLUTION_UNKNOWN;
                                        } else {
                                            if ("(".equals(strB)) {
                                                int i10 = y35Var2.b;
                                                int i11 = y35Var2.c;
                                                int i12 = z2 ? 1 : 0;
                                                while (i10 < i11 && i12 == 0) {
                                                    int i13 = i10 + 1;
                                                    i12 = ((char) y35Var2.a[i10]) == ')' ? i7 : z2 ? 1 : 0;
                                                    i10 = i13;
                                                }
                                                strTrim = y35Var2.s((i10 - 1) - y35Var2.b, dj0.c).trim();
                                            } else {
                                                strTrim = str;
                                            }
                                            if (!")".equals(gr7.b(y35Var2, sb))) {
                                                strTrim = str;
                                            }
                                        }
                                    } else {
                                        strTrim = str;
                                    }
                                    if (strTrim != null && "{".equals(gr7.b(y35Var2, sb))) {
                                        hr7 hr7Var = new hr7();
                                        hr7Var.a = VideoStream.RESOLUTION_UNKNOWN;
                                        hr7Var.b = VideoStream.RESOLUTION_UNKNOWN;
                                        hr7Var.c = Collections.EMPTY_SET;
                                        hr7Var.d = VideoStream.RESOLUTION_UNKNOWN;
                                        hr7Var.e = str;
                                        hr7Var.g = z2;
                                        hr7Var.i = z2;
                                        hr7Var.j = i5;
                                        hr7Var.k = i5;
                                        hr7Var.l = i5;
                                        hr7Var.m = i5;
                                        hr7Var.n = i5;
                                        hr7Var.p = i5;
                                        hr7Var.q = z2;
                                        if (!VideoStream.RESOLUTION_UNKNOWN.equals(strTrim)) {
                                            int iIndexOf = strTrim.indexOf(91);
                                            if (iIndexOf != i5) {
                                                Matcher matcher2 = gr7.c.matcher(strTrim.substring(iIndexOf));
                                                if (matcher2.matches()) {
                                                    String strGroup2 = matcher2.group(i7);
                                                    strGroup2.getClass();
                                                    hr7Var.d = strGroup2;
                                                }
                                                strTrim = strTrim.substring(z2 ? 1 : 0, iIndexOf);
                                            }
                                            int i14 = nl7.a;
                                            String[] strArrSplit = strTrim.split("\\.", i5);
                                            String str2 = strArrSplit[z2 ? 1 : 0];
                                            int iIndexOf2 = str2.indexOf(35);
                                            if (iIndexOf2 != i5) {
                                                hr7Var.b = str2.substring(z2 ? 1 : 0, iIndexOf2);
                                                hr7Var.a = str2.substring(iIndexOf2 + 1);
                                            } else {
                                                hr7Var.b = str2;
                                            }
                                            if (strArrSplit.length > i7) {
                                                int length = strArrSplit.length;
                                                l5.f(length <= strArrSplit.length ? i7 : z2 ? 1 : 0);
                                                hr7Var.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i7, length)));
                                            }
                                        }
                                        ?? r7 = z2 ? 1 : 0;
                                        String strB2 = null;
                                        while (r7 == 0) {
                                            int i15 = y35Var2.b;
                                            strB2 = gr7.b(y35Var2, sb);
                                            ?? r14 = (strB2 == null || "}".equals(strB2)) ? i7 : z2;
                                            if (r14 == 0) {
                                                y35Var2.F(i15);
                                                gr7.c(y35Var2);
                                                String strA = gr7.a(y35Var2, sb);
                                                if (!VideoStream.RESOLUTION_UNKNOWN.equals(strA) && ":".equals(gr7.b(y35Var2, sb))) {
                                                    gr7.c(y35Var2);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    boolean z3 = false;
                                                    while (true) {
                                                        if (z3) {
                                                            string = sb2.toString();
                                                        } else {
                                                            int i16 = y35Var2.b;
                                                            boolean z4 = z3;
                                                            String strB3 = gr7.b(y35Var2, sb);
                                                            if (strB3 == null) {
                                                                string = null;
                                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                                y35Var2.F(i16);
                                                                z3 = true;
                                                            } else {
                                                                sb2.append(strB3);
                                                                z3 = z4;
                                                            }
                                                        }
                                                    }
                                                    if (string == null || VideoStream.RESOLUTION_UNKNOWN.equals(string)) {
                                                        i3 = 1;
                                                    } else {
                                                        int i17 = y35Var2.b;
                                                        String strB4 = gr7.b(y35Var2, sb);
                                                        if (";".equals(strB4)) {
                                                            if ("color".equals(strA)) {
                                                                i4 = 1;
                                                                hr7Var.f = do0.a(string, true);
                                                                hr7Var.g = true;
                                                            } else {
                                                                i4 = 1;
                                                                if ("background-color".equals(strA)) {
                                                                    hr7Var.h = do0.a(string, true);
                                                                    hr7Var.i = true;
                                                                } else if ("ruby-position".equals(strA)) {
                                                                    if ("text-combine-upright".equals(strA)) {
                                                                        if ("all".equals(string)) {
                                                                            z = true;
                                                                        } else {
                                                                            z = true;
                                                                        }
                                                                        hr7Var.q = z;
                                                                    } else if ("text-decoration".equals(strA)) {
                                                                        if ("underline".equals(string)) {
                                                                            i4 = 1;
                                                                            hr7Var.k = 1;
                                                                        }
                                                                    } else if ("font-family".equals(strA)) {
                                                                        hr7Var.e = f18.I(string);
                                                                    } else if ("font-weight".equals(strA)) {
                                                                        i4 = 1;
                                                                        if ("font-style".equals(strA)) {
                                                                            if ("italic".equals(string)) {
                                                                                hr7Var.m = 1;
                                                                            }
                                                                        } else if ("font-size".equals(strA)) {
                                                                            matcher = gr7.d.matcher(f18.I(string));
                                                                            if (matcher.matches()) {
                                                                                strGroup = matcher.group(2);
                                                                                strGroup.getClass();
                                                                                switch (strGroup.hashCode()) {
                                                                                    case Token.SETPROP /* 37 */:
                                                                                        if (!strGroup.equals("%")) {
                                                                                            b = 0;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                lo0.i();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup3 = matcher.group(i3);
                                                                                        strGroup3.getClass();
                                                                                        hr7Var.o = Float.parseFloat(strGroup3);
                                                                                        break;
                                                                                    case 3240:
                                                                                        if (!strGroup.equals("em")) {
                                                                                            b = 1;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                lo0.i();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup4 = matcher.group(i3);
                                                                                        strGroup4.getClass();
                                                                                        hr7Var.o = Float.parseFloat(strGroup4);
                                                                                        break;
                                                                                    case 3592:
                                                                                        if (!strGroup.equals("px")) {
                                                                                            b = 2;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                lo0.i();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup5 = matcher.group(i3);
                                                                                        strGroup5.getClass();
                                                                                        hr7Var.o = Float.parseFloat(strGroup5);
                                                                                        break;
                                                                                }
                                                                                b = -1;
                                                                                switch (b) {
                                                                                    case 0:
                                                                                        i3 = 1;
                                                                                        hr7Var.n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i3 = 1;
                                                                                        hr7Var.n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i3 = 1;
                                                                                        hr7Var.n = 1;
                                                                                        break;
                                                                                    default:
                                                                                        lo0.i();
                                                                                        return;
                                                                                }
                                                                                String strGroup6 = matcher.group(i3);
                                                                                strGroup6.getClass();
                                                                                hr7Var.o = Float.parseFloat(strGroup6);
                                                                            } else {
                                                                                dr7.F("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                            }
                                                                        }
                                                                    } else if ("bold".equals(string)) {
                                                                        i4 = 1;
                                                                        hr7Var.l = 1;
                                                                    }
                                                                    i3 = 1;
                                                                } else if ("over".equals(string)) {
                                                                    hr7Var.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    hr7Var.p = 2;
                                                                    i3 = 1;
                                                                } else {
                                                                    i3 = 1;
                                                                }
                                                            }
                                                            i3 = i4;
                                                        } else if ("}".equals(strB4)) {
                                                            y35Var2.F(i17);
                                                            if ("color".equals(strA)) {
                                                                i4 = 1;
                                                                hr7Var.f = do0.a(string, true);
                                                                hr7Var.g = true;
                                                            } else {
                                                                i4 = 1;
                                                                if ("background-color".equals(strA)) {
                                                                    hr7Var.h = do0.a(string, true);
                                                                    hr7Var.i = true;
                                                                } else if ("ruby-position".equals(strA)) {
                                                                    if ("text-combine-upright".equals(strA)) {
                                                                        if ("all".equals(string) || string.startsWith("digits")) {
                                                                            z = true;
                                                                        } else {
                                                                            z = false;
                                                                        }
                                                                        hr7Var.q = z;
                                                                    } else if ("text-decoration".equals(strA)) {
                                                                        if ("underline".equals(string)) {
                                                                            i4 = 1;
                                                                            hr7Var.k = 1;
                                                                        }
                                                                    } else if ("font-family".equals(strA)) {
                                                                        hr7Var.e = f18.I(string);
                                                                    } else if ("font-weight".equals(strA)) {
                                                                        i4 = 1;
                                                                        if ("font-style".equals(strA)) {
                                                                            if ("italic".equals(string)) {
                                                                                hr7Var.m = 1;
                                                                            }
                                                                        } else if ("font-size".equals(strA)) {
                                                                            matcher = gr7.d.matcher(f18.I(string));
                                                                            if (matcher.matches()) {
                                                                                dr7.F("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                            } else {
                                                                                strGroup = matcher.group(2);
                                                                                strGroup.getClass();
                                                                                switch (strGroup.hashCode()) {
                                                                                    case Token.SETPROP /* 37 */:
                                                                                        if (!strGroup.equals("%")) {
                                                                                            b = 0;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                lo0.i();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup7 = matcher.group(i3);
                                                                                        strGroup7.getClass();
                                                                                        hr7Var.o = Float.parseFloat(strGroup7);
                                                                                        break;
                                                                                    case 3240:
                                                                                        if (!strGroup.equals("em")) {
                                                                                            b = 1;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                lo0.i();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup8 = matcher.group(i3);
                                                                                        strGroup8.getClass();
                                                                                        hr7Var.o = Float.parseFloat(strGroup8);
                                                                                        break;
                                                                                    case 3592:
                                                                                        if (!strGroup.equals("px")) {
                                                                                            b = 2;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                hr7Var.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                lo0.i();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup9 = matcher.group(i3);
                                                                                        strGroup9.getClass();
                                                                                        hr7Var.o = Float.parseFloat(strGroup9);
                                                                                        break;
                                                                                }
                                                                                b = -1;
                                                                                switch (b) {
                                                                                    case 0:
                                                                                        i3 = 1;
                                                                                        hr7Var.n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i3 = 1;
                                                                                        hr7Var.n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i3 = 1;
                                                                                        hr7Var.n = 1;
                                                                                        break;
                                                                                    default:
                                                                                        lo0.i();
                                                                                        return;
                                                                                }
                                                                                String strGroup10 = matcher.group(i3);
                                                                                strGroup10.getClass();
                                                                                hr7Var.o = Float.parseFloat(strGroup10);
                                                                            }
                                                                        }
                                                                    } else if ("bold".equals(string)) {
                                                                        i4 = 1;
                                                                        hr7Var.l = 1;
                                                                    }
                                                                    i3 = 1;
                                                                } else if ("over".equals(string)) {
                                                                    hr7Var.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    hr7Var.p = 2;
                                                                    i3 = 1;
                                                                } else {
                                                                    i3 = 1;
                                                                }
                                                            }
                                                            i3 = i4;
                                                        } else {
                                                            i3 = 1;
                                                        }
                                                    }
                                                } else {
                                                    i3 = i7;
                                                }
                                            } else {
                                                i3 = i7;
                                            }
                                            i7 = i3;
                                            r7 = r14;
                                            z2 = false;
                                        }
                                        int i18 = i7;
                                        if ("}".equals(strB2)) {
                                            arrayList3.add(hr7Var);
                                        }
                                        i7 = i18;
                                        z2 = false;
                                        i5 = -1;
                                        str = null;
                                    }
                                }
                                arrayList.addAll(arrayList3);
                            } else if (b2 == 3) {
                                Pattern pattern = nr7.a;
                                Charset charset = dj0.c;
                                String strH2 = y35Var.h(charset);
                                if (strH2 == null) {
                                    ir7VarD = null;
                                } else {
                                    Pattern pattern2 = nr7.a;
                                    Matcher matcher3 = pattern2.matcher(strH2);
                                    if (matcher3.matches()) {
                                        ir7VarD = nr7.d(null, matcher3, y35Var, arrayList);
                                    } else {
                                        ir7VarD = null;
                                        String strH3 = y35Var.h(charset);
                                        if (strH3 != null) {
                                            Matcher matcher4 = pattern2.matcher(strH3);
                                            if (matcher4.matches()) {
                                                ir7VarD = nr7.d(strH2.trim(), matcher4, y35Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (ir7VarD != null) {
                                    arrayList2.add(ir7VarD);
                                }
                            }
                            bp7Var = this;
                        }
                    }
                }
            }
        } catch (c45 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public String toString() {
        switch (this.i) {
            case 3:
                return "Bounds{lower=" + ((c73) this.m) + " upper=" + ((c73) this.n) + "}";
            default:
                return super.toString();
        }
    }

    public bp7(Context context) {
        this.i = (byte) 12;
        this.m = context;
    }

    public /* synthetic */ bp7(Object obj, Object obj2, byte b) {
        this.i = b;
        this.m = obj;
        this.n = obj2;
    }

    public bp7(bp7 bp7Var, n27 n27Var) {
        this.i = (byte) 10;
        this.m = n27Var;
        Objects.requireNonNull(bp7Var);
        this.n = bp7Var;
    }

    public bp7(zq7 zq7Var) {
        this.i = (byte) 14;
        this.m = zq7Var == null ? null : zq7Var.m;
    }

    public bp7(p88 p88Var, bp7 bp7Var) {
        this.i = (byte) 13;
        this.m = bp7Var;
        Objects.requireNonNull(p88Var);
        this.n = p88Var;
    }

    public bp7(WorkDatabase_Impl workDatabase_Impl, byte b) {
        this.i = b;
        switch (b) {
            case 6:
                this.m = workDatabase_Impl;
                this.n = new pc1(workDatabase_Impl, (byte) 6);
                break;
            default:
                this.m = workDatabase_Impl;
                this.n = new pc1(workDatabase_Impl, (byte) 3);
                break;
        }
    }

    public bp7(xd xdVar, AlertDialog alertDialog) {
        this.i = (byte) 9;
        this.m = alertDialog;
        this.n = xdVar;
    }

    public bp7(WindowInsetsAnimation.Bounds bounds) {
        this.i = (byte) 3;
        this.m = hs7.g(bounds);
        this.n = hs7.f(bounds);
    }
}
