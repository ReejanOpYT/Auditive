package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bh0 implements rf7 {
    public final c81 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final om0 e;
    public final om0 f;

    public bh0(Context context, om0 om0Var, om0 om0Var2) {
        gd3 gd3Var = new gd3();
        hz hzVar = hz.a;
        gd3Var.a(g40.class, hzVar);
        gd3Var.a(yz.class, hzVar);
        kz kzVar = kz.a;
        gd3Var.a(it3.class, kzVar);
        gd3Var.a(f00.class, kzVar);
        iz izVar = iz.a;
        gd3Var.a(am0.class, izVar);
        gd3Var.a(zz.class, izVar);
        gz gzVar = gz.a;
        gd3Var.a(fd.class, gzVar);
        gd3Var.a(wz.class, gzVar);
        jz jzVar = jz.a;
        gd3Var.a(bt3.class, jzVar);
        gd3Var.a(e00.class, jzVar);
        lz lzVar = lz.a;
        gd3Var.a(zr4.class, lzVar);
        gd3Var.a(h00.class, lzVar);
        gd3Var.d = true;
        this.a = new c81(gd3Var, (byte) 17);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(ec0.c);
        this.e = om0Var2;
        this.f = om0Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(gn4.p("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:30:0x010b  */
    public final c00 a(c00 c00Var) {
        int type;
        int subtype;
        HashMap map;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        vn vnVarC = c00Var.c();
        int i = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) vnVarC.g;
        if (map2 == null) {
            ed0.l("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("sdk-version", String.valueOf(i));
        vnVarC.a("model", Build.MODEL);
        vnVarC.a("hardware", Build.HARDWARE);
        vnVarC.a("device", Build.DEVICE);
        vnVarC.a("product", Build.PRODUCT);
        vnVarC.a("os-uild", Build.ID);
        vnVarC.a("manufacturer", Build.MANUFACTURER);
        vnVarC.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) vnVarC.g;
        if (map3 == null) {
            ed0.l("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = yr4.i;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) vnVarC.g;
        if (map4 == null) {
            ed0.l("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = xr4.i;
                subtype = 100;
            } else if (((xr4) xr4.i.get(subtype)) == null) {
            }
            map = (HashMap) vnVarC.g;
            if (map != null) {
                ed0.l("Property \"autoMetadata\" has not been set");
                return null;
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            vnVarC.a("country", Locale.getDefault().getCountry());
            vnVarC.a("locale", Locale.getDefault().getLanguage());
            Context context = this.c;
            vnVarC.a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TransportRuntime.CctTransportBackend", "Unable to find version code for package", e);
            }
            vnVarC.a("application_build", Integer.toString(i2));
            return vnVarC.d();
        }
        SparseArray sparseArray3 = xr4.i;
        subtype = 0;
        map = (HashMap) vnVarC.g;
        if (map != null) {
            ed0.l("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        vnVarC.a("country", Locale.getDefault().getCountry());
        vnVarC.a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.c;
        vnVarC.a("mcc_mnc", ((TelephonyManager) context2.getSystemService("phone")).getSimOperator());
        i2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        vnVarC.a("application_build", Integer.toString(i2));
        return vnVarC.d();
    }
}
