package com.auditive.app.island;

import android.content.Context;
import android.net.Uri;
import com.auditive.app.playback.PlayableTrack;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class M3u {
    static String baseDir(Uri uri) {
        int iIndexOf;
        String str;
        int iLastIndexOf;
        try {
            if ("file".equals(uri.getScheme())) {
                String path = uri.getPath();
                if (path != null && (iLastIndexOf = path.lastIndexOf(47)) >= 0) {
                    return path.substring(0, iLastIndexOf);
                }
            } else {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null && (iIndexOf = lastPathSegment.indexOf(58)) >= 0) {
                    String strSubstring = lastPathSegment.substring(0, iIndexOf);
                    String strSubstring2 = lastPathSegment.substring(iIndexOf + 1);
                    if ("primary".equals(strSubstring)) {
                        str = "/storage/emulated/0";
                    } else {
                        str = "/storage/" + strSubstring;
                    }
                    int iLastIndexOf2 = strSubstring2.lastIndexOf(47);
                    if (iLastIndexOf2 < 0) {
                        return str;
                    }
                    return str + "/" + strSubstring2.substring(0, iLastIndexOf2);
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    static String nameOf(String str) {
        int iIndexOf = str.indexOf(63);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf >= 0) {
            str = str.substring(iLastIndexOf + 1);
        }
        int iLastIndexOf2 = str.lastIndexOf(46);
        if (iLastIndexOf2 > 0) {
            str = str.substring(0, iLastIndexOf2);
        }
        String strDecode = Uri.decode(str);
        return strDecode.length() == 0 ? "Track" : strDecode;
    }

    public static ArrayList parse(Context context, Uri uri) throws IOException {
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getContentResolver().openInputStream(uri), "UTF-8"));
        String strBaseDir = baseDir(uri);
        String strSubstring = null;
        String strSubstring2 = null;
        Long lValueOf = null;
        int i = 0;
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return arrayList;
            }
            String strTrim = line.trim();
            if (strTrim.length() != 0) {
                if (strTrim.startsWith("#EXTINF:")) {
                    String strSubstring3 = strTrim.substring(8);
                    int iIndexOf = strSubstring3.indexOf(44);
                    if (iIndexOf >= 0) {
                        String strSubstring4 = strSubstring3.substring(0, iIndexOf);
                        String strTrim2 = strSubstring3.substring(iIndexOf + 1).trim();
                        lValueOf = null;
                        try {
                            String strTrim3 = strSubstring4.trim();
                            int iIndexOf2 = strTrim3.indexOf(32);
                            if (iIndexOf2 >= 0) {
                                strTrim3 = strTrim3.substring(0, iIndexOf2);
                            }
                            long j = (long) (Double.parseDouble(strTrim3) * 1000.0d);
                            if (j > 0) {
                                lValueOf = Long.valueOf(j);
                            }
                        } catch (Throwable unused) {
                        }
                        int iIndexOf3 = strTrim2.indexOf(" - ");
                        if (iIndexOf3 >= 0) {
                            strSubstring2 = strTrim2.substring(0, iIndexOf3);
                            strSubstring = strTrim2.substring(iIndexOf3 + 3);
                        } else {
                            strSubstring = strTrim2;
                            strSubstring2 = null;
                        }
                    }
                } else if (!strTrim.startsWith("#")) {
                    String strResolve = resolve(strTrim.replace('\\', '/'), strBaseDir);
                    if (strSubstring == null) {
                        strSubstring = nameOf(strResolve);
                    }
                    if (strSubstring2 == null) {
                        strSubstring2 = "Unknown artist";
                    }
                    arrayList.add(new PlayableTrack(strSubstring, strSubstring2, null, null, null, "local:m3u:" + i + ":" + strResolve.hashCode(), strResolve, null, lValueOf));
                    strSubstring = null;
                    strSubstring2 = null;
                    lValueOf = null;
                    i++;
                }
            }
        }
    }

    static String resolve(String str, String str2) {
        if (str.startsWith("/") || str.indexOf("://") >= 0 || str2 == null) {
            return str;
        }
        if (str.startsWith("./")) {
            str = str.substring(2);
        }
        return str2 + "/" + str;
    }
}
