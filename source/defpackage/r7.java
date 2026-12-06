package defpackage;

import android.graphics.RuntimeShader;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.inputmethod.EditorBoundsInfo;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class r7 {
    public static /* synthetic */ RuntimeShader a() {
        return new RuntimeShader("uniform shader curArt;\nuniform shader prevArt;\nuniform float2 curArtSize;\nuniform float2 prevArtSize;\nuniform float fade;\n\nuniform float4 sides;\nuniform float4 angles;\nuniform float2 centre0;\nuniform float2 centre1;\nuniform float2 centre2;\nuniform float2 centre3;\n\nuniform float2 twistA;\nuniform float2 twistB;\nuniform float twistRadius;\nuniform float twistAngle;\n\nuniform float saturation;\nuniform float brightness;\nuniform float contrast;\n\nfloat2 twist(float2 coord, float2 offset, float radius, float angle) {\n    float2 d = coord - offset;\n    float dist = length(d);\n    if (dist < radius) {\n        float ratio = (radius - dist) / radius;\n        float a = ratio * ratio * angle;\n        float s = sin(a);\n        float c = cos(a);\n        d = float2(d.x * c - d.y * s, d.x * s + d.y * c);\n    }\n    return d + offset;\n}\n\nfloat2 localOf(float2 p, float2 centre, float angle, float side) {\n    float2 d = p - centre;\n    float c = cos(-angle);\n    float s = sin(-angle);\n    return float2(d.x * c - d.y * s, d.x * s + d.y * c) / side + 0.5;\n}\n\nbool covers(float2 uv) {\n    return uv.x >= 0.0 && uv.x <= 1.0 && uv.y >= 0.0 && uv.y <= 1.0;\n}\n\nhalf4 main(float2 fragCoord) {\n    float2 p = twist(fragCoord, twistA, twistRadius, twistAngle);\n    p = twist(p, twistB, twistRadius, -twistAngle);\n\n    float2 uv = clamp(localOf(p, centre0, angles.x, sides.x), 0.0, 1.0);\n    float2 u1 = localOf(p, centre1, angles.y, sides.y);\n    float2 u2 = localOf(p, centre2, angles.z, sides.z);\n    float2 u3 = localOf(p, centre3, angles.w, sides.w);\n    if (covers(u1)) uv = u1;\n    if (covers(u2)) uv = u2;\n    if (covers(u3)) uv = u3;\n\n    float3 cur = float3(curArt.eval(uv * curArtSize).rgb);\n    float3 prv = float3(prevArt.eval(uv * prevArtSize).rgb);\n    float3 c = mix(prv, cur, fade);\n\n    float mid = (c.r + c.g + c.b) / 3.0;\n    c = float3(mid) + (c - float3(mid)) * saturation;\n    c *= brightness;\n    c = c * (1.0 + contrast) - float3(0.5 * contrast);\n    return half4(half3(clamp(c, 0.0, 1.0)), 1.0);\n}");
    }

    public static /* synthetic */ RuntimeShader b(String str) {
        return new RuntimeShader(str);
    }

    public static /* synthetic */ BoringLayout c(CharSequence charSequence, TextPaint textPaint, int i, Layout.Alignment alignment, BoringLayout.Metrics metrics, boolean z, TextUtils.TruncateAt truncateAt, int i2) {
        return new BoringLayout(charSequence, textPaint, i, alignment, 1.0f, 0.0f, metrics, z, truncateAt, i2, true);
    }

    public static /* synthetic */ EditorBoundsInfo.Builder d() {
        return new EditorBoundsInfo.Builder();
    }

    public static /* synthetic */ void e() {
    }
}
