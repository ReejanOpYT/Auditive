package defpackage;

import android.media.MediaMetadataRetriever;
import android.util.Log;
import com.metrolist.innertubex.sabr.SabrMediaStream;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lx1 {
    public static final String[] C;
    public static final int[] D;
    public static final byte[] E;
    public static final ix1 F;
    public static final ix1[][] G;
    public static final ix1[] H;
    public static final HashMap[] I;
    public static final HashMap[] J;
    public static final HashSet K;
    public static final HashMap L;
    public static final Charset M;
    public static final byte[] N;
    public static final byte[] O;
    public final FileDescriptor a;
    public int b;
    public final HashMap[] c;
    public final HashSet d;
    public ByteOrder e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public static final boolean k = Log.isLoggable("ExifInterface", 3);
    public static final List l = Arrays.asList(1, 6, 3, 8);
    public static final List m = Arrays.asList(2, 7, 4, 5);
    public static final int[] n = {8, 8, 8};
    public static final int[] o = {8};
    public static final byte[] p = {-1, -40, -1};
    public static final byte[] q = {102, 116, 121, 112};
    public static final byte[] r = {109, 105, 102, 49};
    public static final byte[] s = {104, 101, 105, 99};
    public static final byte[] t = {79, 76, 89, 77, 80, 0};
    public static final byte[] u = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] v = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] w = {101, 88, 73, 102};
    public static final byte[] x = {73, 72, 68, 82};
    public static final byte[] y = {73, 69, 78, 68};
    public static final byte[] z = {82, 73, 70, 70};
    public static final byte[] A = {87, 69, 66, 80};
    public static final byte[] B = {69, 88, 73, 70};

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        C = new String[]{VideoStream.RESOLUTION_UNKNOWN, "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        D = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        E = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        ix1[] ix1VarArr = {new ix1("NewSubfileType", 254, 4), new ix1("SubfileType", 255, 4), new ix1("ImageWidth", 256, 3, 4), new ix1("ImageLength", 257, 3, 4), new ix1("BitsPerSample", 258, 3), new ix1("Compression", 259, 3), new ix1("PhotometricInterpretation", 262, 3), new ix1("ImageDescription", 270, 2), new ix1("Make", 271, 2), new ix1("Model", 272, 2), new ix1("StripOffsets", 273, 3, 4), new ix1("Orientation", 274, 3), new ix1("SamplesPerPixel", 277, 3), new ix1("RowsPerStrip", 278, 3, 4), new ix1("StripByteCounts", 279, 3, 4), new ix1("XResolution", 282, 5), new ix1("YResolution", 283, 5), new ix1("PlanarConfiguration", 284, 3), new ix1("ResolutionUnit", 296, 3), new ix1("TransferFunction", 301, 3), new ix1("Software", 305, 2), new ix1("DateTime", 306, 2), new ix1("Artist", 315, 2), new ix1("WhitePoint", 318, 5), new ix1("PrimaryChromaticities", 319, 5), new ix1("SubIFDPointer", 330, 4), new ix1("JPEGInterchangeFormat", 513, 4), new ix1("JPEGInterchangeFormatLength", 514, 4), new ix1("YCbCrCoefficients", 529, 5), new ix1("YCbCrSubSampling", 530, 3), new ix1("YCbCrPositioning", 531, 3), new ix1("ReferenceBlackWhite", 532, 5), new ix1("Copyright", 33432, 2), new ix1("ExifIFDPointer", 34665, 4), new ix1("GPSInfoIFDPointer", 34853, 4), new ix1("SensorTopBorder", 4, 4), new ix1("SensorLeftBorder", 5, 4), new ix1("SensorBottomBorder", 6, 4), new ix1("SensorRightBorder", 7, 4), new ix1("ISO", 23, 3), new ix1("JpgFromRaw", 46, 7), new ix1("Xmp", 700, 1)};
        ix1[] ix1VarArr2 = {new ix1("ExposureTime", 33434, 5), new ix1("FNumber", 33437, 5), new ix1("ExposureProgram", 34850, 3), new ix1("SpectralSensitivity", 34852, 2), new ix1("PhotographicSensitivity", 34855, 3), new ix1("OECF", 34856, 7), new ix1("SensitivityType", 34864, 3), new ix1("StandardOutputSensitivity", 34865, 4), new ix1("RecommendedExposureIndex", 34866, 4), new ix1("ISOSpeed", 34867, 4), new ix1("ISOSpeedLatitudeyyy", 34868, 4), new ix1("ISOSpeedLatitudezzz", 34869, 4), new ix1("ExifVersion", 36864, 2), new ix1("DateTimeOriginal", 36867, 2), new ix1("DateTimeDigitized", 36868, 2), new ix1("OffsetTime", 36880, 2), new ix1("OffsetTimeOriginal", 36881, 2), new ix1("OffsetTimeDigitized", 36882, 2), new ix1("ComponentsConfiguration", 37121, 7), new ix1("CompressedBitsPerPixel", 37122, 5), new ix1("ShutterSpeedValue", 37377, 10), new ix1("ApertureValue", 37378, 5), new ix1("BrightnessValue", 37379, 10), new ix1("ExposureBiasValue", 37380, 10), new ix1("MaxApertureValue", 37381, 5), new ix1("SubjectDistance", 37382, 5), new ix1("MeteringMode", 37383, 3), new ix1("LightSource", 37384, 3), new ix1("Flash", 37385, 3), new ix1("FocalLength", 37386, 5), new ix1("SubjectArea", 37396, 3), new ix1("MakerNote", 37500, 7), new ix1("UserComment", 37510, 7), new ix1("SubSecTime", 37520, 2), new ix1("SubSecTimeOriginal", 37521, 2), new ix1("SubSecTimeDigitized", 37522, 2), new ix1("FlashpixVersion", 40960, 7), new ix1("ColorSpace", 40961, 3), new ix1("PixelXDimension", 40962, 3, 4), new ix1("PixelYDimension", 40963, 3, 4), new ix1("RelatedSoundFile", 40964, 2), new ix1("InteroperabilityIFDPointer", 40965, 4), new ix1("FlashEnergy", 41483, 5), new ix1("SpatialFrequencyResponse", 41484, 7), new ix1("FocalPlaneXResolution", 41486, 5), new ix1("FocalPlaneYResolution", 41487, 5), new ix1("FocalPlaneResolutionUnit", 41488, 3), new ix1("SubjectLocation", 41492, 3), new ix1("ExposureIndex", 41493, 5), new ix1("SensingMethod", 41495, 3), new ix1("FileSource", 41728, 7), new ix1("SceneType", 41729, 7), new ix1("CFAPattern", 41730, 7), new ix1("CustomRendered", 41985, 3), new ix1("ExposureMode", 41986, 3), new ix1("WhiteBalance", 41987, 3), new ix1("DigitalZoomRatio", 41988, 5), new ix1("FocalLengthIn35mmFilm", 41989, 3), new ix1("SceneCaptureType", 41990, 3), new ix1("GainControl", 41991, 3), new ix1("Contrast", 41992, 3), new ix1("Saturation", 41993, 3), new ix1("Sharpness", 41994, 3), new ix1("DeviceSettingDescription", 41995, 7), new ix1("SubjectDistanceRange", 41996, 3), new ix1("ImageUniqueID", 42016, 2), new ix1("CameraOwnerName", 42032, 2), new ix1("BodySerialNumber", 42033, 2), new ix1("LensSpecification", 42034, 5), new ix1("LensMake", 42035, 2), new ix1("LensModel", 42036, 2), new ix1("Gamma", 42240, 5), new ix1("DNGVersion", 50706, 1), new ix1("DefaultCropSize", 50720, 3, 4)};
        ix1[] ix1VarArr3 = {new ix1("GPSVersionID", 0, 1), new ix1("GPSLatitudeRef", 1, 2), new ix1("GPSLatitude", 2, 5, 10), new ix1("GPSLongitudeRef", 3, 2), new ix1("GPSLongitude", 4, 5, 10), new ix1("GPSAltitudeRef", 5, 1), new ix1("GPSAltitude", 6, 5), new ix1("GPSTimeStamp", 7, 5), new ix1("GPSSatellites", 8, 2), new ix1("GPSStatus", 9, 2), new ix1("GPSMeasureMode", 10, 2), new ix1("GPSDOP", 11, 5), new ix1("GPSSpeedRef", 12, 2), new ix1("GPSSpeed", 13, 5), new ix1("GPSTrackRef", 14, 2), new ix1("GPSTrack", 15, 5), new ix1("GPSImgDirectionRef", 16, 2), new ix1("GPSImgDirection", 17, 5), new ix1("GPSMapDatum", 18, 2), new ix1("GPSDestLatitudeRef", 19, 2), new ix1("GPSDestLatitude", 20, 5), new ix1("GPSDestLongitudeRef", 21, 2), new ix1("GPSDestLongitude", 22, 5), new ix1("GPSDestBearingRef", 23, 2), new ix1("GPSDestBearing", 24, 5), new ix1("GPSDestDistanceRef", 25, 2), new ix1("GPSDestDistance", 26, 5), new ix1("GPSProcessingMethod", 27, 7), new ix1("GPSAreaInformation", 28, 7), new ix1("GPSDateStamp", 29, 2), new ix1("GPSDifferential", 30, 3), new ix1("GPSHPositioningError", 31, 5)};
        ix1[] ix1VarArr4 = {new ix1("InteroperabilityIndex", 1, 2)};
        ix1[] ix1VarArr5 = {new ix1("NewSubfileType", 254, 4), new ix1("SubfileType", 255, 4), new ix1("ThumbnailImageWidth", 256, 3, 4), new ix1("ThumbnailImageLength", 257, 3, 4), new ix1("BitsPerSample", 258, 3), new ix1("Compression", 259, 3), new ix1("PhotometricInterpretation", 262, 3), new ix1("ImageDescription", 270, 2), new ix1("Make", 271, 2), new ix1("Model", 272, 2), new ix1("StripOffsets", 273, 3, 4), new ix1("ThumbnailOrientation", 274, 3), new ix1("SamplesPerPixel", 277, 3), new ix1("RowsPerStrip", 278, 3, 4), new ix1("StripByteCounts", 279, 3, 4), new ix1("XResolution", 282, 5), new ix1("YResolution", 283, 5), new ix1("PlanarConfiguration", 284, 3), new ix1("ResolutionUnit", 296, 3), new ix1("TransferFunction", 301, 3), new ix1("Software", 305, 2), new ix1("DateTime", 306, 2), new ix1("Artist", 315, 2), new ix1("WhitePoint", 318, 5), new ix1("PrimaryChromaticities", 319, 5), new ix1("SubIFDPointer", 330, 4), new ix1("JPEGInterchangeFormat", 513, 4), new ix1("JPEGInterchangeFormatLength", 514, 4), new ix1("YCbCrCoefficients", 529, 5), new ix1("YCbCrSubSampling", 530, 3), new ix1("YCbCrPositioning", 531, 3), new ix1("ReferenceBlackWhite", 532, 5), new ix1("Copyright", 33432, 2), new ix1("ExifIFDPointer", 34665, 4), new ix1("GPSInfoIFDPointer", 34853, 4), new ix1("DNGVersion", 50706, 1), new ix1("DefaultCropSize", 50720, 3, 4)};
        F = new ix1("StripOffsets", 273, 3);
        G = new ix1[][]{ix1VarArr, ix1VarArr2, ix1VarArr3, ix1VarArr4, ix1VarArr5, ix1VarArr, new ix1[]{new ix1("ThumbnailImage", 256, 7), new ix1("CameraSettingsIFDPointer", 8224, 4), new ix1("ImageProcessingIFDPointer", 8256, 4)}, new ix1[]{new ix1("PreviewImageStart", 257, 4), new ix1("PreviewImageLength", 258, 4)}, new ix1[]{new ix1("AspectFrame", 4371, 3)}, new ix1[]{new ix1("ColorSpace", 55, 3)}};
        H = new ix1[]{new ix1("SubIFDPointer", 330, 4), new ix1("ExifIFDPointer", 34665, 4), new ix1("GPSInfoIFDPointer", 34853, 4), new ix1("InteroperabilityIFDPointer", 40965, 4), new ix1("CameraSettingsIFDPointer", 8224, 1), new ix1("ImageProcessingIFDPointer", 8256, 1)};
        I = new HashMap[10];
        J = new HashMap[10];
        K = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        L = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        M = charsetForName;
        N = "Exif\u0000\u0000".getBytes(charsetForName);
        O = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            ix1[][] ix1VarArr6 = G;
            if (i >= ix1VarArr6.length) {
                HashMap map = L;
                ix1[] ix1VarArr7 = H;
                map.put(Integer.valueOf(ix1VarArr7[0].a), 5);
                map.put(Integer.valueOf(ix1VarArr7[1].a), 1);
                map.put(Integer.valueOf(ix1VarArr7[2].a), 2);
                map.put(Integer.valueOf(ix1VarArr7[3].a), 3);
                map.put(Integer.valueOf(ix1VarArr7[4].a), 7);
                map.put(Integer.valueOf(ix1VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            I[i] = new HashMap();
            J[i] = new HashMap();
            for (ix1 ix1Var : ix1VarArr6[i]) {
                I[i].put(Integer.valueOf(ix1Var.a), ix1Var);
                J[i].put(ix1Var.b, ix1Var);
            }
            i++;
        }
    }

    public lx1(mx1 mx1Var) {
        ix1[][] ix1VarArr = G;
        this.c = new HashMap[ix1VarArr.length];
        this.d = new HashSet(ix1VarArr.length);
        this.e = ByteOrder.BIG_ENDIAN;
        boolean z2 = k;
        this.a = null;
        for (int i = 0; i < ix1VarArr.length; i++) {
            try {
                try {
                    this.c[i] = new HashMap();
                } catch (IOException | UnsupportedOperationException e) {
                    if (z2) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    a();
                    if (!z2) {
                        return;
                    }
                }
            } catch (Throwable th) {
                a();
                if (z2) {
                    p();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(mx1Var, 5000);
        int iF = f(bufferedInputStream);
        this.b = iF;
        if (iF == 4 || iF == 9 || iF == 13 || iF == 14) {
            gx1 gx1Var = new gx1(bufferedInputStream);
            int i2 = this.b;
            if (i2 == 4) {
                e(gx1Var, 0, 0);
            } else if (i2 == 13) {
                h(gx1Var);
            } else if (i2 == 9) {
                i(gx1Var);
            } else if (i2 == 14) {
                l(gx1Var);
            }
        } else {
            kx1 kx1Var = new kx1(bufferedInputStream);
            int i3 = this.b;
            if (i3 == 12) {
                d(kx1Var);
            } else if (i3 == 7) {
                g(kx1Var);
            } else if (i3 == 10) {
                k(kx1Var);
            } else {
                j(kx1Var);
            }
            kx1Var.e(this.g);
            u(kx1Var);
        }
        a();
        if (!z2) {
            return;
        }
        p();
    }

    public static ByteOrder q(gx1 gx1Var) throws IOException {
        short s2 = gx1Var.readShort();
        boolean z2 = k;
        if (s2 == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 != 19789) {
            gc2.o(Integer.toHexString(s2), "Invalid byte order: ");
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.c;
        if (strB != null && b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(M);
            map.put("DateTime", new hx1(2, bytes, bytes.length));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", hx1.a(0L, this.e));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", hx1.a(0L, this.e));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", hx1.a(0L, this.e));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", hx1.a(0L, this.e));
        }
    }

    public final String b(String str) {
        hx1 hx1VarC = c(str);
        if (hx1VarC != null) {
            int i = hx1VarC.a;
            if (!K.contains(str)) {
                return hx1VarC.f(this.e);
            }
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                jx1[] jx1VarArr = (jx1[]) hx1VarC.g(this.e);
                if (jx1VarArr == null || jx1VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(jx1VarArr));
                    return null;
                }
                jx1 jx1Var = jx1VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (jx1Var.a / jx1Var.b));
                jx1 jx1Var2 = jx1VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (jx1Var2.a / jx1Var2.b));
                jx1 jx1Var3 = jx1VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (jx1Var3.a / jx1Var3.b)));
            }
            try {
                return Double.toString(hx1VarC.d(this.e));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final hx1 c(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (k) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < G.length; i++) {
            hx1 hx1Var = (hx1) this.c[i].get(str);
            if (hx1Var != null) {
                return hx1Var;
            }
        }
        return null;
    }

    public final void d(kx1 kx1Var) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                ox1.a(mediaMetadataRetriever, new fx1(kx1Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.c;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", hx1.c(Integer.parseInt(strExtractMetadata), this.e));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", hx1.c(Integer.parseInt(strExtractMetadata2), this.e));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    mapArr[0].put("Orientation", hx1.c(i, this.e));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    kx1Var.e(i3);
                    byte[] bArr = new byte[6];
                    kx1Var.readFully(bArr);
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, N)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    kx1Var.readFully(bArr2);
                    this.g = i5;
                    r(0, bArr2);
                }
                if (k) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x013b A[LOOP:2: B:65:0x0131->B:70:0x013b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x014d  */
    /* JADX WARN: Code duplicated, block: B:98:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x017f A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void e(defpackage.gx1 r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx1.e(gx1, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:108:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:113:0x0147  */
    /* JADX WARN: Code duplicated, block: B:118:0x0154  */
    /* JADX WARN: Code duplicated, block: B:121:0x015b A[LOOP:3: B:116:0x014f->B:121:0x015b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x0165  */
    /* JADX WARN: Code duplicated, block: B:128:0x016f A[LOOP:4: B:123:0x0160->B:128:0x016f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0175 A[LOOP:2: B:111:0x0142->B:131:0x0175, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x017d  */
    /* JADX WARN: Code duplicated, block: B:154:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x016e A[EDGE_INSN: B:168:0x016e->B:127:0x016e BREAK  A[LOOP:3: B:116:0x014f->B:121:0x015b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x016e A[EDGE_INSN: B:170:0x016e->B:127:0x016e BREAK  A[LOOP:3: B:116:0x014f->B:121:0x015b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x0122  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    public final int f(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        gx1 gx1Var;
        gx1 gx1Var2;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        int i5;
        byte[] bArr2;
        int i6;
        byte[] bArr3;
        gx1 gx1Var3;
        short s2;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i7 = 0;
        while (true) {
            byte[] bArr5 = p;
            if (i7 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i7] != bArr5[i7]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i8 = 0; i8 < bytes.length; i8++) {
                    byte b = bArr4[i8];
                    ?? r7 = bytes[i8];
                    if (b != r7) {
                        ?? r4 = 0;
                        gx1 gx1Var4 = null;
                        gx1 gx1Var5 = null;
                        gx1 gx1Var6 = null;
                        try {
                            try {
                                gx1Var = new gx1(bArr4);
                                try {
                                    long j2 = gx1Var.readInt();
                                    byte[] bArr6 = new byte[4];
                                    gx1Var.readFully(bArr6);
                                    try {
                                        try {
                                            if (Arrays.equals(bArr6, q)) {
                                                if (j2 == 1) {
                                                    j2 = gx1Var.readLong();
                                                    j = 16;
                                                    if (j2 < 16) {
                                                    }
                                                } else {
                                                    j = 8;
                                                }
                                                if (j2 > SabrMediaStream.RETRY_MAX_DELAY_MS) {
                                                    j2 = 5000;
                                                }
                                                long j3 = j2 - j;
                                                if (j3 >= 8) {
                                                    byte[] bArr7 = new byte[4];
                                                    boolean z2 = false;
                                                    boolean z3 = false;
                                                    for (long j4 = 0; j4 < j3 / 4; j4++) {
                                                        try {
                                                            gx1Var.readFully(bArr7);
                                                            if (j4 != 1) {
                                                                i = 0;
                                                                try {
                                                                    if (Arrays.equals(bArr7, r)) {
                                                                        z2 = true;
                                                                    } else if (Arrays.equals(bArr7, s)) {
                                                                        z3 = true;
                                                                    }
                                                                    if (z2 && z3) {
                                                                        gx1Var.close();
                                                                        return 12;
                                                                    }
                                                                } catch (Exception e) {
                                                                    e = e;
                                                                }
                                                            }
                                                        } catch (EOFException unused) {
                                                        }
                                                    }
                                                    i = 0;
                                                    gx1Var.close();
                                                    gx1Var2 = new gx1(bArr4);
                                                    ByteOrder byteOrderQ = q(gx1Var2);
                                                    this.e = byteOrderQ;
                                                    gx1Var2.n = byteOrderQ;
                                                    s2 = gx1Var2.readShort();
                                                    if (s2 != 20306 || s2 == 21330) {
                                                        i2 = 1;
                                                    } else {
                                                        i2 = i;
                                                    }
                                                    gx1Var2.close();
                                                    if (i2 != 0) {
                                                        return 7;
                                                    }
                                                    try {
                                                        gx1Var3 = new gx1(bArr4);
                                                        try {
                                                            ByteOrder byteOrderQ2 = q(gx1Var3);
                                                            this.e = byteOrderQ2;
                                                            gx1Var3.n = byteOrderQ2;
                                                            i3 = gx1Var3.readShort() != 85 ? i : 1;
                                                            gx1Var3.close();
                                                        } catch (Exception unused2) {
                                                            gx1Var4 = gx1Var3;
                                                            if (gx1Var4 != null) {
                                                                gx1Var4.close();
                                                            }
                                                            i3 = i;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            gx1Var5 = gx1Var3;
                                                            if (gx1Var5 != null) {
                                                                gx1Var5.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception unused3) {
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                    }
                                                    if (i3 != 0) {
                                                        return 10;
                                                    }
                                                    i4 = i;
                                                    while (true) {
                                                        bArr = v;
                                                        if (i4 >= bArr.length) {
                                                            return 13;
                                                        }
                                                        if (bArr4[i4] != bArr[i4]) {
                                                            i5 = i;
                                                            while (true) {
                                                                bArr2 = z;
                                                                if (i5 >= bArr2.length) {
                                                                    i6 = i;
                                                                    while (true) {
                                                                        bArr3 = A;
                                                                        if (i6 >= bArr3.length) {
                                                                            return 14;
                                                                        }
                                                                        if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                                            break;
                                                                        }
                                                                        i6++;
                                                                    }
                                                                } else {
                                                                    if (bArr4[i5] != bArr2[i5]) {
                                                                        break;
                                                                    }
                                                                    i5++;
                                                                }
                                                            }
                                                            return i;
                                                        }
                                                        i4++;
                                                    }
                                                }
                                                if (k) {
                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                }
                                                if (gx1Var != null) {
                                                    gx1Var.close();
                                                }
                                                gx1Var2 = new gx1(bArr4);
                                                ByteOrder byteOrderQ3 = q(gx1Var2);
                                                this.e = byteOrderQ3;
                                                gx1Var2.n = byteOrderQ3;
                                                s2 = gx1Var2.readShort();
                                                if (s2 != 20306) {
                                                    i2 = 1;
                                                } else {
                                                    i2 = 1;
                                                }
                                                gx1Var2.close();
                                                if (i2 != 0) {
                                                    return 7;
                                                }
                                                gx1Var3 = new gx1(bArr4);
                                                ByteOrder byteOrderQ4 = q(gx1Var3);
                                                this.e = byteOrderQ4;
                                                gx1Var3.n = byteOrderQ4;
                                                if (gx1Var3.readShort() != 85) {
                                                }
                                                gx1Var3.close();
                                                if (i3 != 0) {
                                                    return 10;
                                                }
                                                i4 = i;
                                                while (true) {
                                                    bArr = v;
                                                    if (i4 >= bArr.length) {
                                                        return 13;
                                                    }
                                                    if (bArr4[i4] != bArr[i4]) {
                                                        i5 = i;
                                                        while (true) {
                                                            bArr2 = z;
                                                            if (i5 >= bArr2.length) {
                                                                i6 = i;
                                                                while (true) {
                                                                    bArr3 = A;
                                                                    if (i6 >= bArr3.length) {
                                                                        return 14;
                                                                    }
                                                                    if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i6++;
                                                                }
                                                            } else {
                                                                if (bArr4[i5] != bArr2[i5]) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i5++;
                                                            }
                                                        }
                                                        return i;
                                                    }
                                                    i4++;
                                                }
                                            }
                                            ByteOrder byteOrderQ5 = q(gx1Var2);
                                            this.e = byteOrderQ5;
                                            gx1Var2.n = byteOrderQ5;
                                            s2 = gx1Var2.readShort();
                                            if (s2 != 20306) {
                                                i2 = 1;
                                            } else {
                                                i2 = 1;
                                            }
                                            gx1Var2.close();
                                        } catch (Exception unused4) {
                                            if (gx1Var2 != null) {
                                                gx1Var2.close();
                                            }
                                            i2 = i;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            gx1Var6 = gx1Var2;
                                            if (gx1Var6 != null) {
                                                gx1Var6.close();
                                            }
                                            throw th;
                                        }
                                        gx1Var2 = new gx1(bArr4);
                                    } catch (Exception unused5) {
                                        gx1Var2 = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                    gx1Var.close();
                                    i = 0;
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 0;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                r4 = r7;
                                if (r4 != 0) {
                                    r4.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                            gx1Var = null;
                        } catch (Throwable th6) {
                            th = th6;
                            if (r4 != 0) {
                                r4.close();
                            }
                            throw th;
                        }
                        if (i2 != 0) {
                            return 7;
                        }
                        gx1Var3 = new gx1(bArr4);
                        ByteOrder byteOrderQ6 = q(gx1Var3);
                        this.e = byteOrderQ6;
                        gx1Var3.n = byteOrderQ6;
                        if (gx1Var3.readShort() != 85) {
                        }
                        gx1Var3.close();
                        if (i3 != 0) {
                            return 10;
                        }
                        i4 = i;
                        while (true) {
                            bArr = v;
                            if (i4 >= bArr.length) {
                                return 13;
                            }
                            if (bArr4[i4] != bArr[i4]) {
                                i5 = i;
                                while (true) {
                                    bArr2 = z;
                                    if (i5 >= bArr2.length) {
                                        i6 = i;
                                        while (true) {
                                            bArr3 = A;
                                            if (i6 >= bArr3.length) {
                                                return 14;
                                            }
                                            if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                break;
                                                break;
                                            }
                                            i6++;
                                        }
                                    } else {
                                        if (bArr4[i5] != bArr2[i5]) {
                                            break;
                                            break;
                                        }
                                        i5++;
                                    }
                                }
                                return i;
                            }
                            i4++;
                        }
                    }
                }
                return 9;
            }
            i7++;
        }
    }

    public final void g(kx1 kx1Var) throws Throwable {
        int i;
        int i2;
        j(kx1Var);
        HashMap[] mapArr = this.c;
        hx1 hx1Var = (hx1) mapArr[1].get("MakerNote");
        if (hx1Var != null) {
            kx1 kx1Var2 = new kx1(hx1Var.d);
            kx1Var2.n = this.e;
            byte[] bArr = t;
            byte[] bArr2 = new byte[bArr.length];
            kx1Var2.readFully(bArr2);
            kx1Var2.e(0L);
            byte[] bArr3 = u;
            byte[] bArr4 = new byte[bArr3.length];
            kx1Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                kx1Var2.e(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                kx1Var2.e(12L);
            }
            s(kx1Var2, 6);
            hx1 hx1Var2 = (hx1) mapArr[7].get("PreviewImageStart");
            hx1 hx1Var3 = (hx1) mapArr[7].get("PreviewImageLength");
            if (hx1Var2 != null && hx1Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", hx1Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", hx1Var3);
            }
            hx1 hx1Var4 = (hx1) mapArr[8].get("AspectFrame");
            if (hx1Var4 != null) {
                int[] iArr = (int[]) hx1Var4.g(this.e);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                hx1 hx1VarC = hx1.c(i5, this.e);
                hx1 hx1VarC2 = hx1.c(i6, this.e);
                mapArr[0].put("ImageWidth", hx1VarC);
                mapArr[0].put("ImageLength", hx1VarC2);
            }
        }
    }

    public final void h(gx1 gx1Var) throws Throwable {
        if (k) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + gx1Var);
        }
        gx1Var.n = ByteOrder.BIG_ENDIAN;
        byte[] bArr = v;
        gx1Var.c(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = gx1Var.readInt();
                byte[] bArr2 = new byte[4];
                gx1Var.readFully(bArr2);
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, x)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, y)) {
                    return;
                }
                if (Arrays.equals(bArr2, w)) {
                    byte[] bArr3 = new byte[i];
                    gx1Var.readFully(bArr3);
                    int i3 = gx1Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.g = i2;
                        r(0, bArr3);
                        x();
                        u(new gx1(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                gx1Var.c(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                gc2.k("Encountered corrupt PNG file.");
                return;
            }
        }
    }

    public final void i(gx1 gx1Var) throws Throwable {
        boolean z2 = k;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + gx1Var);
        }
        gx1Var.c(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        gx1Var.readFully(bArr);
        gx1Var.readFully(bArr2);
        gx1Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        gx1Var.c(i - gx1Var.m);
        gx1Var.readFully(bArr4);
        e(new gx1(bArr4), i, 5);
        gx1Var.c(i3 - gx1Var.m);
        gx1Var.n = ByteOrder.BIG_ENDIAN;
        int i4 = gx1Var.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = gx1Var.readUnsignedShort();
            int unsignedShort2 = gx1Var.readUnsignedShort();
            if (unsignedShort == F.a) {
                short s2 = gx1Var.readShort();
                short s3 = gx1Var.readShort();
                hx1 hx1VarC = hx1.c(s2, this.e);
                hx1 hx1VarC2 = hx1.c(s3, this.e);
                HashMap[] mapArr = this.c;
                mapArr[0].put("ImageLength", hx1VarC);
                mapArr[0].put("ImageWidth", hx1VarC2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s2) + ", width: " + ((int) s3));
                    return;
                }
                return;
            }
            gx1Var.c(unsignedShort2);
        }
    }

    public final void j(kx1 kx1Var) throws Throwable {
        o(kx1Var);
        s(kx1Var, 0);
        w(kx1Var, 0);
        w(kx1Var, 5);
        w(kx1Var, 4);
        x();
        if (this.b == 8) {
            HashMap[] mapArr = this.c;
            hx1 hx1Var = (hx1) mapArr[1].get("MakerNote");
            if (hx1Var != null) {
                kx1 kx1Var2 = new kx1(hx1Var.d);
                kx1Var2.n = this.e;
                kx1Var2.c(6);
                s(kx1Var2, 9);
                hx1 hx1Var2 = (hx1) mapArr[9].get("ColorSpace");
                if (hx1Var2 != null) {
                    mapArr[1].put("ColorSpace", hx1Var2);
                }
            }
        }
    }

    public final void k(kx1 kx1Var) throws Throwable {
        if (k) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + kx1Var);
        }
        j(kx1Var);
        HashMap[] mapArr = this.c;
        hx1 hx1Var = (hx1) mapArr[0].get("JpgFromRaw");
        if (hx1Var != null) {
            e(new gx1(hx1Var.d), (int) hx1Var.c, 5);
        }
        hx1 hx1Var2 = (hx1) mapArr[0].get("ISO");
        hx1 hx1Var3 = (hx1) mapArr[1].get("PhotographicSensitivity");
        if (hx1Var2 == null || hx1Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", hx1Var2);
    }

    public final void l(gx1 gx1Var) throws Throwable {
        if (k) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + gx1Var);
        }
        gx1Var.n = ByteOrder.LITTLE_ENDIAN;
        gx1Var.c(z.length);
        int i = gx1Var.readInt() + 8;
        byte[] bArr = A;
        gx1Var.c(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                gx1Var.readFully(bArr2);
                int i2 = gx1Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(B, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    gx1Var.readFully(bArr3);
                    this.g = i3;
                    r(0, bArr3);
                    u(new gx1(bArr3));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                gx1Var.c(i2);
            } catch (EOFException unused) {
                gc2.k("Encountered corrupt WebP file.");
                return;
            }
        }
    }

    public final void m(gx1 gx1Var, HashMap map) throws Throwable {
        hx1 hx1Var = (hx1) map.get("JPEGInterchangeFormat");
        hx1 hx1Var2 = (hx1) map.get("JPEGInterchangeFormatLength");
        if (hx1Var == null || hx1Var2 == null) {
            return;
        }
        int iE = hx1Var.e(this.e);
        int iE2 = hx1Var2.e(this.e);
        if (this.b == 7) {
            iE += this.h;
        }
        if (iE > 0 && iE2 > 0 && this.a == null) {
            gx1Var.c(iE);
            gx1Var.readFully(new byte[iE2]);
        }
        if (k) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iE + ", length: " + iE2);
        }
    }

    public final boolean n(HashMap map) {
        hx1 hx1Var = (hx1) map.get("ImageLength");
        hx1 hx1Var2 = (hx1) map.get("ImageWidth");
        if (hx1Var == null || hx1Var2 == null) {
            return false;
        }
        return hx1Var.e(this.e) <= 512 && hx1Var2.e(this.e) <= 512;
    }

    public final void o(kx1 kx1Var) throws IOException {
        ByteOrder byteOrderQ = q(kx1Var);
        this.e = byteOrderQ;
        kx1Var.n = byteOrderQ;
        int unsignedShort = kx1Var.readUnsignedShort();
        int i = this.b;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            gc2.o(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = kx1Var.readInt();
        if (i2 < 8) {
            gc2.k(gn4.l(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            kx1Var.c(i3);
        }
    }

    public final void p() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.c;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbS = gn4.s(i, "The size of tag group[", "]: ");
            sbS.append(mapArr[i].size());
            Log.d("ExifInterface", sbS.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                hx1 hx1Var = (hx1) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + hx1Var.toString() + ", tagValue: '" + hx1Var.f(this.e) + "'");
            }
            i++;
        }
    }

    public final void r(int i, byte[] bArr) throws IOException {
        kx1 kx1Var = new kx1(bArr);
        o(kx1Var);
        s(kx1Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:103:0x0214  */
    /* JADX WARN: Code duplicated, block: B:108:0x0221  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:110:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:115:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:134:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:139:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:148:0x0328  */
    /* JADX WARN: Code duplicated, block: B:175:0x032b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0158  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    /* JADX WARN: Code duplicated, block: B:99:0x020c  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0166, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01eb, please report this as an issue */
    public final void s(kx1 kx1Var, int i) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z2;
        int i2;
        long j3;
        Integer num;
        HashSet hashSet;
        long j4;
        String str;
        int unsignedShort;
        long j5;
        String strL;
        int i3;
        int i4 = kx1Var.m;
        int i5 = kx1Var.p;
        Integer numValueOf = Integer.valueOf(i4);
        HashSet hashSet2 = this.d;
        hashSet2.add(numValueOf);
        short s2 = kx1Var.readShort();
        boolean z3 = k;
        if (z3) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s2));
        }
        if (s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (true) {
            mapArr = this.c;
            if (s3 >= s2) {
                break;
            }
            int unsignedShort2 = kx1Var.readUnsignedShort();
            int unsignedShort3 = kx1Var.readUnsignedShort();
            int i6 = kx1Var.readInt();
            long j6 = ((long) kx1Var.m) + 4;
            short s4 = s2;
            ix1 ix1Var = (ix1) I[i].get(Integer.valueOf(unsignedShort2));
            if (z3) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), ix1Var != null ? ix1Var.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i6)));
            }
            if (ix1Var != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = D;
                    if (unsignedShort3 < iArr.length) {
                        byte b = ix1Var.c;
                        if (b == 7 || unsignedShort3 == 7 || b == unsignedShort3 || (i2 = ix1Var.d) == unsignedShort3 || (((b == 4 || i2 == 4) && unsignedShort3 == 3) || (((b == 9 || i2 == 9) && unsignedShort3 == 8) || ((b == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = b;
                            }
                            j = j6;
                            j2 = ((long) i6) * ((long) iArr[unsignedShort3]);
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z3 != 0) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i6);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + C[unsignedShort3] + ") is unexpected for tag: " + ix1Var.b);
                        }
                    }
                    if (z2) {
                        j3 = j;
                        if (j2 > 4) {
                            i3 = kx1Var.readInt();
                            if (z3 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i3);
                            }
                            if (this.b == 7) {
                                if ("MakerNote".equals(ix1Var.b)) {
                                    this.h = i3;
                                } else if (i != 6 && "ThumbnailImage".equals(ix1Var.b)) {
                                    this.i = i3;
                                    this.j = i6;
                                    hx1 hx1VarC = hx1.c(6, this.e);
                                    hx1 hx1VarA = hx1.a(this.i, this.e);
                                    hx1 hx1VarA2 = hx1.a(this.j, this.e);
                                    mapArr[4].put("Compression", hx1VarC);
                                    mapArr[4].put("JPEGInterchangeFormat", hx1VarA);
                                    mapArr[4].put("JPEGInterchangeFormatLength", hx1VarA2);
                                }
                            }
                            kx1Var.e(i3);
                        } else {
                            j3 = j3;
                            unsignedShort2 = unsignedShort2;
                            ix1Var = ix1Var;
                        }
                        num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                        if (z3 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j5 = ((long) kx1Var.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = kx1Var.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = kx1Var.readInt();
                                } else {
                                    j5 = -1;
                                }
                                if (z3 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ix1Var.b));
                                }
                                if (j5 > 0 || (i5 != -1 && j5 >= i5)) {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strL = strL + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strL);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                        kx1Var.e(j5);
                                        s(kx1Var, num.intValue());
                                    } else if (z3 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                    }
                                }
                                kx1Var.e(j3);
                            } else {
                                unsignedShort = kx1Var.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ix1Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strL = strL + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strL);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strL = strL + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strL);
                                }
                            }
                            kx1Var.e(j3);
                        } else {
                            hashSet = hashSet2;
                            j4 = j3;
                            int i7 = kx1Var.m + this.g;
                            byte[] bArr = new byte[(int) j2];
                            kx1Var.readFully(bArr);
                            hx1 hx1Var = new hx1(i7, bArr, unsignedShort3, i6);
                            HashMap map = mapArr[i];
                            str = ix1Var.b;
                            map.put(str, hx1Var);
                            if ("DNGVersion".equals(str)) {
                                this.b = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && hx1Var.f(this.e).contains("PENTAX")) || ("Compression".equals(str) && hx1Var.e(this.e) == 65535)) {
                                this.b = 8;
                            }
                            if (kx1Var.m != j4) {
                                kx1Var.e(j4);
                            }
                        }
                    } else {
                        kx1Var.e(j);
                        hashSet = hashSet2;
                    }
                    s3 = (short) (s3 + 1);
                    hashSet2 = hashSet;
                    s2 = s4;
                    z3 = z3;
                }
                j = j6;
                if (z3 != 0) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j2 = 0;
                z2 = false;
                if (z2) {
                    kx1Var.e(j);
                    hashSet = hashSet2;
                } else {
                    j3 = j;
                    if (j2 > 4) {
                        i3 = kx1Var.readInt();
                        if (z3 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i3);
                        }
                        if (this.b == 7) {
                            if ("MakerNote".equals(ix1Var.b)) {
                                this.h = i3;
                            } else if (i != 6) {
                            }
                        }
                        kx1Var.e(i3);
                    } else {
                        j3 = j3;
                        unsignedShort2 = unsignedShort2;
                        ix1Var = ix1Var;
                    }
                    num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                    if (z3 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j5 = ((long) kx1Var.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = kx1Var.readInt();
                            } else {
                                unsignedShort = kx1Var.readShort();
                            }
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ix1Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strL = strL + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strL);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strL = strL + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strL);
                                }
                            }
                            kx1Var.e(j3);
                        } else {
                            unsignedShort = kx1Var.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ix1Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strL = strL + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strL);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strL = strL + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strL);
                            }
                        }
                        kx1Var.e(j3);
                    } else {
                        hashSet = hashSet2;
                        j4 = j3;
                        int i8 = kx1Var.m + this.g;
                        byte[] bArr2 = new byte[(int) j2];
                        kx1Var.readFully(bArr2);
                        hx1 hx1Var2 = new hx1(i8, bArr2, unsignedShort3, i6);
                        HashMap map2 = mapArr[i];
                        str = ix1Var.b;
                        map2.put(str, hx1Var2);
                        if ("DNGVersion".equals(str)) {
                            this.b = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.b = 8;
                        if (kx1Var.m != j4) {
                            kx1Var.e(j4);
                        }
                    }
                }
                s3 = (short) (s3 + 1);
                hashSet2 = hashSet;
                s2 = s4;
                z3 = z3;
            } else if (z3) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j = j6;
            j2 = 0;
            z2 = false;
            if (z2) {
                kx1Var.e(j);
                hashSet = hashSet2;
            } else {
                j3 = j;
                if (j2 > 4) {
                    i3 = kx1Var.readInt();
                    if (z3 != 0) {
                        Log.d("ExifInterface", "seek to data offset: " + i3);
                    }
                    if (this.b == 7) {
                        if ("MakerNote".equals(ix1Var.b)) {
                            this.h = i3;
                        } else if (i != 6) {
                        }
                    }
                    kx1Var.e(i3);
                } else {
                    j3 = j3;
                    unsignedShort2 = unsignedShort2;
                    ix1Var = ix1Var;
                }
                num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                if (z3 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j5 = ((long) kx1Var.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = kx1Var.readInt();
                        } else {
                            unsignedShort = kx1Var.readShort();
                        }
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ix1Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strL = strL + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strL);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strL = strL + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strL);
                            }
                        }
                        kx1Var.e(j3);
                    } else {
                        unsignedShort = kx1Var.readUnsignedShort();
                    }
                    j5 = unsignedShort;
                    if (z3 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), ix1Var.b));
                    }
                    if (j5 > 0) {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strL = strL + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strL);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strL = g21.l(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strL = strL + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strL);
                        }
                    }
                    kx1Var.e(j3);
                } else {
                    hashSet = hashSet2;
                    j4 = j3;
                    int i9 = kx1Var.m + this.g;
                    byte[] bArr3 = new byte[(int) j2];
                    kx1Var.readFully(bArr3);
                    hx1 hx1Var3 = new hx1(i9, bArr3, unsignedShort3, i6);
                    HashMap map3 = mapArr[i];
                    str = ix1Var.b;
                    map3.put(str, hx1Var3);
                    if ("DNGVersion".equals(str)) {
                        this.b = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.b = 8;
                    if (kx1Var.m != j4) {
                        kx1Var.e(j4);
                    }
                }
            }
            s3 = (short) (s3 + 1);
            hashSet2 = hashSet;
            s2 = s4;
            z3 = z3;
        }
        HashSet hashSet3 = hashSet2;
        boolean z4 = z3;
        int i10 = kx1Var.readInt();
        if (z4) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i10)));
        }
        long j7 = i10;
        if (j7 <= 0) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i10);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i10))) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i10);
                return;
            }
            return;
        }
        kx1Var.e(j7);
        if (mapArr[4].isEmpty()) {
            s(kx1Var, 4);
        } else if (mapArr[5].isEmpty()) {
            s(kx1Var, 5);
        }
    }

    public final void t(int i, String str, String str2) {
        HashMap[] mapArr = this.c;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, map.get(str));
        mapArr[i].remove(str);
    }

    public final void u(gx1 gx1Var) throws Throwable {
        hx1 hx1Var;
        int iE;
        HashMap map = this.c[4];
        hx1 hx1Var2 = (hx1) map.get("Compression");
        if (hx1Var2 == null) {
            m(gx1Var, map);
            return;
        }
        int iE2 = hx1Var2.e(this.e);
        if (iE2 != 1) {
            if (iE2 == 6) {
                m(gx1Var, map);
                return;
            } else if (iE2 != 7) {
                return;
            }
        }
        hx1 hx1Var3 = (hx1) map.get("BitsPerSample");
        if (hx1Var3 != null) {
            int[] iArr = (int[]) hx1Var3.g(this.e);
            int[] iArr2 = n;
            if (Arrays.equals(iArr2, iArr) || (this.b == 3 && (hx1Var = (hx1) map.get("PhotometricInterpretation")) != null && (((iE = hx1Var.e(this.e)) == 1 && Arrays.equals(iArr, o)) || (iE == 6 && Arrays.equals(iArr, iArr2))))) {
                hx1 hx1Var4 = (hx1) map.get("StripOffsets");
                hx1 hx1Var5 = (hx1) map.get("StripByteCounts");
                if (hx1Var4 == null || hx1Var5 == null) {
                    return;
                }
                long[] jArrR = zc1.r(hx1Var4.g(this.e));
                long[] jArrR2 = zc1.r(hx1Var5.g(this.e));
                if (jArrR == null || jArrR.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrR2 == null || jArrR2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrR.length != jArrR2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrR2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.f = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < jArrR.length; i3++) {
                    int i4 = (int) jArrR[i3];
                    int i5 = (int) jArrR2[i3];
                    if (i3 < jArrR.length - 1 && i4 + i5 != jArrR[i3 + 1]) {
                        this.f = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        gx1Var.c(i6);
                        int i7 = i + i6;
                        byte[] bArr2 = new byte[i5];
                        try {
                            gx1Var.readFully(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                }
                if (this.f) {
                    long j3 = jArrR[0];
                    return;
                }
                return;
            }
        }
        if (k) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void v(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.c;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z2 = k;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        hx1 hx1Var = (hx1) mapArr[i].get("ImageLength");
        hx1 hx1Var2 = (hx1) mapArr[i].get("ImageWidth");
        hx1 hx1Var3 = (hx1) mapArr[i2].get("ImageLength");
        hx1 hx1Var4 = (hx1) mapArr[i2].get("ImageWidth");
        if (hx1Var == null || hx1Var2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (hx1Var3 == null || hx1Var4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iE = hx1Var.e(this.e);
        int iE2 = hx1Var2.e(this.e);
        int iE3 = hx1Var3.e(this.e);
        int iE4 = hx1Var4.e(this.e);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void w(kx1 kx1Var, int i) throws Throwable {
        hx1 hx1VarC;
        hx1 hx1VarC2;
        HashMap[] mapArr = this.c;
        hx1 hx1Var = (hx1) mapArr[i].get("DefaultCropSize");
        hx1 hx1Var2 = (hx1) mapArr[i].get("SensorTopBorder");
        hx1 hx1Var3 = (hx1) mapArr[i].get("SensorLeftBorder");
        hx1 hx1Var4 = (hx1) mapArr[i].get("SensorBottomBorder");
        hx1 hx1Var5 = (hx1) mapArr[i].get("SensorRightBorder");
        if (hx1Var != null) {
            int i2 = hx1Var.a;
            ByteOrder byteOrder = this.e;
            if (i2 == 5) {
                jx1[] jx1VarArr = (jx1[]) hx1Var.g(byteOrder);
                if (jx1VarArr == null || jx1VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(jx1VarArr));
                    return;
                }
                hx1VarC = hx1.b(jx1VarArr[0], this.e);
                hx1VarC2 = hx1.b(jx1VarArr[1], this.e);
            } else {
                int[] iArr = (int[]) hx1Var.g(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                hx1VarC = hx1.c(iArr[0], this.e);
                hx1VarC2 = hx1.c(iArr[1], this.e);
            }
            mapArr[i].put("ImageWidth", hx1VarC);
            mapArr[i].put("ImageLength", hx1VarC2);
            return;
        }
        if (hx1Var2 != null && hx1Var3 != null && hx1Var4 != null && hx1Var5 != null) {
            int iE = hx1Var2.e(this.e);
            int iE2 = hx1Var4.e(this.e);
            int iE3 = hx1Var5.e(this.e);
            int iE4 = hx1Var3.e(this.e);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            hx1 hx1VarC3 = hx1.c(iE2 - iE, this.e);
            hx1 hx1VarC4 = hx1.c(iE3 - iE4, this.e);
            mapArr[i].put("ImageLength", hx1VarC3);
            mapArr[i].put("ImageWidth", hx1VarC4);
            return;
        }
        hx1 hx1Var6 = (hx1) mapArr[i].get("ImageLength");
        hx1 hx1Var7 = (hx1) mapArr[i].get("ImageWidth");
        if (hx1Var6 == null || hx1Var7 == null) {
            hx1 hx1Var8 = (hx1) mapArr[i].get("JPEGInterchangeFormat");
            hx1 hx1Var9 = (hx1) mapArr[i].get("JPEGInterchangeFormatLength");
            if (hx1Var8 == null || hx1Var9 == null) {
                return;
            }
            int iE5 = hx1Var8.e(this.e);
            int iE6 = hx1Var8.e(this.e);
            kx1Var.e(iE5);
            byte[] bArr = new byte[iE6];
            kx1Var.readFully(bArr);
            e(new gx1(bArr), iE5, i);
        }
    }

    public final void x() throws Throwable {
        v(0, 5);
        v(0, 4);
        v(5, 4);
        HashMap[] mapArr = this.c;
        hx1 hx1Var = (hx1) mapArr[1].get("PixelXDimension");
        hx1 hx1Var2 = (hx1) mapArr[1].get("PixelYDimension");
        if (hx1Var != null && hx1Var2 != null) {
            mapArr[0].put("ImageWidth", hx1Var);
            mapArr[0].put("ImageLength", hx1Var2);
        }
        if (mapArr[4].isEmpty() && n(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!n(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        t(0, "ThumbnailOrientation", "Orientation");
        t(0, "ThumbnailImageLength", "ImageLength");
        t(0, "ThumbnailImageWidth", "ImageWidth");
        t(5, "ThumbnailOrientation", "Orientation");
        t(5, "ThumbnailImageLength", "ImageLength");
        t(5, "ThumbnailImageWidth", "ImageWidth");
        t(4, "Orientation", "ThumbnailOrientation");
        t(4, "ImageLength", "ThumbnailImageLength");
        t(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
