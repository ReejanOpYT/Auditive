package defpackage;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import org.jsoup.internal.SharedConstants;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r34 {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public r34(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z2;
        this.f = z3;
        this.h = zb4.k(str2);
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(nl7.g(i, widthAlignment) * widthAlignment, nl7.g(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    public static r34 h(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        boolean z3;
        int i;
        if (codecCapabilities == null || (i = nl7.a) < 19 || !codecCapabilities.isFeatureSupported("adaptive-playback")) {
            z3 = false;
        } else {
            if (i <= 22) {
                String str4 = nl7.d;
                if (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                    z3 = false;
                }
            }
            z3 = true;
        }
        if (codecCapabilities != null && nl7.a >= 21) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        return new r34(str, str2, str3, codecCapabilities, z, z3, z2 || (codecCapabilities != null && nl7.a >= 21 && codecCapabilities.isFeatureSupported("secure-playback")));
    }

    public final s51 b(pc2 pc2Var, pc2 pc2Var2) {
        pc2 pc2Var3;
        pc2 pc2Var4;
        int i = !nl7.a(pc2Var.w, pc2Var2.w) ? 8 : 0;
        if (this.h) {
            if (pc2Var.E != pc2Var2.E) {
                i |= 1024;
            }
            if (!this.e && (pc2Var.B != pc2Var2.B || pc2Var.C != pc2Var2.C)) {
                i |= 512;
            }
            if (!nl7.a(pc2Var.I, pc2Var2.I)) {
                i |= 2048;
            }
            if (nl7.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !pc2Var.b(pc2Var2)) {
                i |= 2;
            }
            if (i == 0) {
                return new s51(this.a, pc2Var, pc2Var2, pc2Var.b(pc2Var2) ? 3 : 2, 0);
            }
            pc2Var3 = pc2Var;
            pc2Var4 = pc2Var2;
        } else {
            pc2Var3 = pc2Var;
            pc2Var4 = pc2Var2;
            if (pc2Var3.J != pc2Var4.J) {
                i |= 4096;
            }
            if (pc2Var3.K != pc2Var4.K) {
                i |= SharedConstants.DefaultBufferSize;
            }
            if (pc2Var3.L != pc2Var4.L) {
                i |= 16384;
            }
            String str = this.b;
            if (i == 0 && "audio/mp4a-latm".equals(str)) {
                Pair pairD = b44.d(pc2Var3);
                Pair pairD2 = b44.d(pc2Var4);
                if (pairD != null && pairD2 != null) {
                    int iIntValue = ((Integer) pairD.first).intValue();
                    int iIntValue2 = ((Integer) pairD2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new s51(this.a, pc2Var3, pc2Var4, 3, 0);
                    }
                }
            }
            if (!pc2Var3.b(pc2Var4)) {
                i |= 32;
            }
            if ("audio/opus".equals(str)) {
                i |= 2;
            }
            if (i == 0) {
                return new s51(this.a, pc2Var3, pc2Var4, 1, 0);
            }
        }
        return new s51(this.a, pc2Var3, pc2Var4, 0, i);
    }

    public final boolean c(pc2 pc2Var, boolean z) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair pairD = b44.d(pc2Var);
        if (pairD != null) {
            int iIntValue = ((Integer) pairD.first).intValue();
            int iIntValue2 = ((Integer) pairD.second).intValue();
            boolean zEquals = "video/dolby-vision".equals(pc2Var.w);
            int i = 8;
            String str = this.b;
            if (zEquals) {
                if ("video/avc".equals(str)) {
                    iIntValue = 8;
                } else if ("video/hevc".equals(str)) {
                    iIntValue = 2;
                }
                iIntValue2 = 0;
            }
            if (this.h || iIntValue == 42) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (nl7.a <= 23 && "video/x-vnd.on2.vp9".equals(str) && codecProfileLevelArr.length == 0) {
                    int iIntValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
                    if (iIntValue3 >= 180000000) {
                        i = 1024;
                    } else if (iIntValue3 >= 120000000) {
                        i = 512;
                    } else if (iIntValue3 >= 60000000) {
                        i = 256;
                    } else if (iIntValue3 >= 30000000) {
                        i = Token.CASE;
                    } else if (iIntValue3 >= 18000000) {
                        i = 64;
                    } else if (iIntValue3 >= 12000000) {
                        i = 32;
                    } else if (iIntValue3 >= 7200000) {
                        i = 16;
                    } else if (iIntValue3 < 3600000) {
                        i = iIntValue3 >= 1800000 ? 4 : iIntValue3 >= 800000 ? 2 : 1;
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel.profile = 1;
                    codecProfileLevel.level = i;
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
                    if (codecProfileLevel2.profile == iIntValue && (codecProfileLevel2.level >= iIntValue2 || !z)) {
                        if ("video/hevc".equals(str) && 2 == iIntValue) {
                            String str2 = nl7.b;
                            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                            }
                        }
                    }
                }
                g("codec.profileLevel, " + pc2Var.t + ", " + this.c);
                return false;
            }
        }
        return true;
    }

    public final boolean d(pc2 pc2Var) {
        int i;
        String str = pc2Var.w;
        String str2 = this.b;
        boolean z = str2.equals(str) || str2.equals(b44.b(pc2Var));
        int i2 = pc2Var.C;
        int i3 = pc2Var.B;
        if (!z || !c(pc2Var, true)) {
            return false;
        }
        if (!this.h) {
            int i4 = nl7.a;
            if (i4 >= 21) {
                int i5 = pc2Var.K;
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
                if (i5 != -1) {
                    if (codecCapabilities == null) {
                        g("sampleRate.caps");
                        return false;
                    }
                    MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities == null) {
                        g("sampleRate.aCaps");
                        return false;
                    }
                    if (!audioCapabilities.isSampleRateSupported(i5)) {
                        g("sampleRate.support, " + i5);
                        return false;
                    }
                }
                int i6 = pc2Var.J;
                if (i6 != -1) {
                    if (codecCapabilities == null) {
                        g("channelCount.caps");
                        return false;
                    }
                    MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        g("channelCount.aCaps");
                        return false;
                    }
                    int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                    if (maxInputChannelCount <= 1 && ((i4 < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                        if ("audio/ac3".equals(str2)) {
                            i = 6;
                        } else {
                            i = "audio/eac3".equals(str2) ? 16 : 30;
                        }
                        StringBuilder sbR = oj5.r(maxInputChannelCount, "AssumedMaxChannelAdjustment: ", this.a, ", [", " to ");
                        sbR.append(i);
                        sbR.append("]");
                        dr7.F("MediaCodecInfo", sbR.toString());
                        maxInputChannelCount = i;
                    }
                    if (maxInputChannelCount < i6) {
                        g("channelCount.support, " + i6);
                        return false;
                    }
                }
            }
        } else if (i3 > 0 && i2 > 0) {
            if (nl7.a >= 21) {
                return f(i3, i2, pc2Var.D);
            }
            boolean z2 = i3 * i2 <= b44.i();
            if (!z2) {
                g("legacyFrameSize, " + i3 + "x" + i2);
            }
            return z2;
        }
        return true;
    }

    public final boolean e(pc2 pc2Var) {
        if (this.h) {
            return this.e;
        }
        Pair pairD = b44.d(pc2Var);
        return pairD != null && ((Integer) pairD.first).intValue() == 42;
    }

    public final boolean f(int i, int i2, double d) {
        int i3;
        int i4;
        double d2;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            g("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            g("sizeAndRate.vCaps");
            return false;
        }
        if (nl7.a >= 29) {
            i3 = i;
            i4 = i2;
            d2 = d;
            int iA = q34.a(videoCapabilities, this.b, i3, i4, d2);
            if (iA == 2) {
                return true;
            }
            if (iA == 1) {
                StringBuilder sbR = g21.r(i3, i4, "sizeAndRate.cover, ", "x", "@");
                sbR.append(d2);
                g(sbR.toString());
                return false;
            }
        } else {
            i3 = i;
            i4 = i2;
            d2 = d;
        }
        if (!a(videoCapabilities, i3, i4, d2)) {
            if (i3 < i4) {
                String str = this.a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(nl7.b)) && a(videoCapabilities, i4, i3, d2)) {
                    StringBuilder sbR2 = g21.r(i3, i4, "sizeAndRate.rotated, ", "x", "@");
                    sbR2.append(d2);
                    StringBuilder sbU = g21.u("AssumedSupport [", sbR2.toString(), "] [", str, ", ");
                    sbU.append(this.b);
                    sbU.append("] [");
                    sbU.append(nl7.e);
                    sbU.append("]");
                    dr7.k("MediaCodecInfo", sbU.toString());
                }
            }
            StringBuilder sbR3 = g21.r(i3, i4, "sizeAndRate.support, ", "x", "@");
            sbR3.append(d2);
            g(sbR3.toString());
            return false;
        }
        return true;
    }

    public final void g(String str) {
        StringBuilder sbS = oj5.s("NoSupport [", str, "] [");
        sbS.append(this.a);
        sbS.append(", ");
        sbS.append(this.b);
        sbS.append("] [");
        sbS.append(nl7.e);
        sbS.append("]");
        dr7.k("MediaCodecInfo", sbS.toString());
    }

    public final String toString() {
        return this.a;
    }
}
