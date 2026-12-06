package defpackage;

import android.media.MediaCodecInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q34 {
    public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, String str, int i, int i2, double d) {
        int i3;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d);
            int i4 = 0;
            while (true) {
                if (i4 >= supportedPerformancePoints.size()) {
                    i3 = 1;
                    break;
                }
                if (supportedPerformancePoints.get(i4).covers(performancePoint)) {
                    i3 = 2;
                    break;
                }
                i4++;
            }
            if (i3 != 1 || !str.equals("video/avc")) {
                return i3;
            }
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint2 = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
            for (int i5 = 0; i5 < supportedPerformancePoints.size(); i5++) {
                if (supportedPerformancePoints.get(i5).covers(performancePoint2)) {
                    return i3;
                }
            }
        }
        return 0;
    }
}
