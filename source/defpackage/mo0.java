package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mo0 {
    public static final float[] a;
    public static final float[] b;
    public static final ue7 c;
    public static final ue7 d;
    public static final zx5 e;
    public static final zx5 f;
    public static final zx5 g;
    public static final zx5 h;
    public static final zx5 i;
    public static final zx5 j;
    public static final zx5 k;
    public static final zx5 l;
    public static final zx5 m;
    public static final zx5 n;
    public static final zx5 o;
    public static final zx5 p;
    public static final zx5 q;
    public static final zx5 r;
    public static final hg3 s;
    public static final hg3 t;
    public static final zx5 u;
    public static final zx5 v;
    public static final zx5 w;
    public static final tw4 x;
    public static final io0[] y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        ue7 ue7Var = new ue7(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        ue7 ue7Var2 = new ue7(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        ue7 ue7Var3 = new ue7(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        c = ue7Var3;
        ue7 ue7Var4 = new ue7(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        d = ue7Var4;
        qr7 qr7Var = m35.z;
        zx5 zx5Var = new zx5("sRGB IEC61966-2.1", fArr, qr7Var, ue7Var, 0);
        e = zx5Var;
        zx5 zx5Var2 = new zx5("sRGB IEC61966-2.1 (Linear)", fArr, qr7Var, 1.0d, 0.0f, 1.0f, 1);
        f = zx5Var2;
        zx5 zx5Var3 = new zx5("scRGB-nl IEC 61966-2-2:2003", fArr, qr7Var, null, new ed0((byte) 29), new lo0((byte) 0), -0.799f, 2.399f, ue7Var, 2);
        g = zx5Var3;
        zx5 zx5Var4 = new zx5("scRGB IEC 61966-2-2:2003", fArr, qr7Var, 1.0d, -0.5f, 7.499f, 3);
        h = zx5Var4;
        zx5 zx5Var5 = new zx5("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, qr7Var, new ue7(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        i = zx5Var5;
        zx5 zx5Var6 = new zx5("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, qr7Var, new ue7(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        j = zx5Var6;
        zx5 zx5Var7 = new zx5("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new qr7(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        k = zx5Var7;
        zx5 zx5Var8 = new zx5("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, qr7Var, ue7Var, 7);
        l = zx5Var8;
        zx5 zx5Var9 = new zx5("NTSC (1953)", fArr2, m35.w, new ue7(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        m = zx5Var9;
        zx5 zx5Var10 = new zx5("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, qr7Var, new ue7(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        n = zx5Var10;
        zx5 zx5Var11 = new zx5("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, qr7Var, 2.2d, 0.0f, 1.0f, 10);
        o = zx5Var11;
        zx5 zx5Var12 = new zx5("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, m35.x, new ue7(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        p = zx5Var12;
        qr7 qr7Var2 = m35.y;
        zx5 zx5Var13 = new zx5("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, qr7Var2, 1.0d, -65504.0f, 65504.0f, 12);
        q = zx5Var13;
        zx5 zx5Var14 = new zx5("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, qr7Var2, 1.0d, -65504.0f, 65504.0f, 13);
        r = zx5Var14;
        hg3 hg3Var = new hg3("Generic XYZ", 12884901889L, 14, (byte) 1);
        s = hg3Var;
        hg3 hg3Var2 = new hg3("Generic L*a*b*", 12884901890L, 15, (byte) 0);
        t = hg3Var2;
        zx5 zx5Var15 = new zx5("None", fArr, qr7Var, ue7Var2, 16);
        u = zx5Var15;
        zx5 zx5Var16 = new zx5("Hybrid Log Gamma encoding", fArr3, qr7Var, null, new lo0((byte) 1), new lo0((byte) 2), 0.0f, 1.0f, ue7Var3, 17);
        v = zx5Var16;
        zx5 zx5Var17 = new zx5("Perceptual Quantizer encoding", fArr3, qr7Var, null, new lo0((byte) 3), new lo0((byte) 4), 0.0f, 1.0f, ue7Var4, 18);
        w = zx5Var17;
        tw4 tw4Var = new tw4("Oklab", 12884901890L, 19);
        x = tw4Var;
        y = new io0[]{zx5Var, zx5Var2, zx5Var3, zx5Var4, zx5Var5, zx5Var6, zx5Var7, zx5Var8, zx5Var9, zx5Var10, zx5Var11, zx5Var12, zx5Var13, zx5Var14, hg3Var, hg3Var2, zx5Var15, zx5Var16, zx5Var17, tw4Var};
    }

    public static double a(ue7 ue7Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = ue7Var.b;
        double d6 = ue7Var.c;
        double d7 = ue7Var.d;
        double d8 = ue7Var.e;
        double d9 = ue7Var.f;
        double d10 = d5 * d4;
        return (ue7Var.g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(ue7 ue7Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = 1.0d / ue7Var.b;
        double d5 = 1.0d / ue7Var.c;
        double d6 = 1.0d / ue7Var.d;
        double d7 = ue7Var.e;
        double d8 = ue7Var.f;
        double d9 = (d2 * d3) / (ue7Var.g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(ue7 ue7Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = ue7Var.b;
        double d6 = ue7Var.d;
        double dPow = (Math.pow(d4, d6) * ue7Var.c) + d5;
        return Math.pow((dPow >= 0.0d ? dPow : 0.0d) / ((Math.pow(d4, d6) * ue7Var.f) + ue7Var.e), ue7Var.g) * d3;
    }

    public static double d(ue7 ue7Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -ue7Var.b;
        double d6 = ue7Var.e;
        double d7 = 1.0d / ue7Var.g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, 0.0d) / ((Math.pow(d4, d7) * (-ue7Var.f)) + ue7Var.c), 1.0d / ue7Var.d) * d3;
    }
}
