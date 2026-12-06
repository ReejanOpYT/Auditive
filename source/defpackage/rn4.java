package defpackage;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.logging.Level;
import javax.net.ssl.SSLException;
import org.jsoup.internal.SharedConstants;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rn4 {
    public final o11 a;
    public final OutputStream b;
    public final BufferedInputStream c;
    public int d;
    public int e;
    public String f;
    public int g;
    public HashMap h;
    public final HashMap i;
    public qn4 j;
    public final String k;
    public String l;
    public final /* synthetic */ xn4 m;

    public rn4(xn4 xn4Var, o11 o11Var, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
        this.m = xn4Var;
        this.a = o11Var;
        this.c = new BufferedInputStream(inputStream, SharedConstants.DefaultBufferSize);
        this.b = outputStream;
        this.k = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
            inetAddress.getHostName().getClass();
        }
        this.i = new HashMap();
    }

    public static void b(String str, Map map) {
        String strTrim;
        String strA;
        StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(61);
            if (iIndexOf >= 0) {
                strTrim = xn4.a(strNextToken.substring(0, iIndexOf)).trim();
                strA = xn4.a(strNextToken.substring(iIndexOf + 1));
            } else {
                strTrim = xn4.a(strNextToken).trim();
                strA = VideoStream.RESOLUTION_UNKNOWN;
            }
            List arrayList = (List) map.get(strTrim);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(strTrim, arrayList);
            }
            arrayList.add(strA);
        }
    }

    public static int d(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i) {
                return 0;
            }
            byte b = bArr[i3];
            if (b == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                return i3 + 4;
            }
            if (b == 10 && bArr[i4] == 10) {
                return i3 + 2;
            }
            i3 = i4;
        }
    }

    public final void a(BufferedReader bufferedReader, HashMap map, HashMap map2, HashMap map3) throws vn4 {
        String strA;
        try {
            String line = bufferedReader.readLine();
            if (line == null) {
                return;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(line);
            if (!stringTokenizer.hasMoreTokens()) {
                throw new vn4("BAD REQUEST: Syntax error. Usage: GET /example/file.html");
            }
            map.put("method", stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreTokens()) {
                throw new vn4("BAD REQUEST: Missing URI. Usage: GET /example/file.html");
            }
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(63);
            if (iIndexOf >= 0) {
                b(strNextToken.substring(iIndexOf + 1), map2);
                strA = xn4.a(strNextToken.substring(0, iIndexOf));
            } else {
                strA = xn4.a(strNextToken);
            }
            if (stringTokenizer.hasMoreTokens()) {
                this.l = stringTokenizer.nextToken();
            } else {
                this.l = "HTTP/1.1";
                xn4.e.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
            }
            String line2 = bufferedReader.readLine();
            while (line2 != null && !line2.trim().isEmpty()) {
                int iIndexOf2 = line2.indexOf(58);
                if (iIndexOf2 >= 0) {
                    map3.put(line2.substring(0, iIndexOf2).trim().toLowerCase(Locale.US), line2.substring(iIndexOf2 + 1).trim());
                }
                line2 = bufferedReader.readLine();
            }
            map.put("uri", strA);
        } catch (IOException e) {
            throw new vn4("SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
        }
    }

    public final void c() {
        int iD;
        HashMap map = this.i;
        xn4 xn4Var = this.m;
        o11 o11Var = this.a;
        BufferedInputStream bufferedInputStream = this.c;
        OutputStream outputStream = this.b;
        try {
            try {
                try {
                    try {
                        byte[] bArr = new byte[SharedConstants.DefaultBufferSize];
                        boolean z = false;
                        this.d = 0;
                        this.e = 0;
                        bufferedInputStream.mark(SharedConstants.DefaultBufferSize);
                        try {
                            int i = bufferedInputStream.read(bArr, 0, SharedConstants.DefaultBufferSize);
                            if (i == -1) {
                                xn4.c(bufferedInputStream);
                                xn4.c(outputStream);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                            while (i > 0) {
                                int i2 = this.e + i;
                                this.e = i2;
                                int iD2 = d(i2, bArr);
                                this.d = iD2;
                                if (iD2 > 0) {
                                    break;
                                }
                                int i3 = this.e;
                                i = bufferedInputStream.read(bArr, i3, 8192 - i3);
                            }
                            if (this.d < this.e) {
                                bufferedInputStream.reset();
                                bufferedInputStream.skip(this.d);
                            }
                            this.h = new HashMap();
                            map.clear();
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.e)));
                            HashMap map2 = new HashMap();
                            a(bufferedReader, map2, this.h, map);
                            String str = this.k;
                            if (str != null) {
                                map.put("remote-addr", str);
                                map.put("http-client-ip", str);
                            }
                            String str2 = (String) map2.get("method");
                            if (str2 == null) {
                                iD = 0;
                            } else {
                                try {
                                    iD = gn4.D(str2);
                                } catch (IllegalArgumentException unused) {
                                    iD = 0;
                                }
                            }
                            this.g = iD;
                            if (iD == 0) {
                                throw new vn4("BAD REQUEST: Syntax error. HTTP verb " + ((String) map2.get("method")) + " unhandled.");
                            }
                            this.f = (String) map2.get("uri");
                            this.j = new qn4(map);
                            String str3 = (String) map.get("connection");
                            boolean z2 = "HTTP/1.1".equals(this.l) && (str3 == null || !str3.matches("(?i).*close.*"));
                            un4 un4VarD = xn4Var.d(this);
                            String str4 = (String) map.get("accept-encoding");
                            this.j.a();
                            un4VarD.r = this.g;
                            if (xn4.g(un4VarD) && str4 != null && str4.contains("gzip")) {
                                z = true;
                            }
                            un4VarD.t = z;
                            un4VarD.u = z2;
                            un4VarD.n(outputStream);
                            if (!z2 || un4VarD.h()) {
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                            xn4.c(un4VarD);
                            o11Var.clear();
                        } catch (SSLException e) {
                            throw e;
                        } catch (IOException unused2) {
                            xn4.c(bufferedInputStream);
                            xn4.c(outputStream);
                            throw new SocketException("NanoHttpd Shutdown");
                        }
                    } catch (vn4 e2) {
                        xn4.b(e2.i, "text/plain", e2.getMessage()).n(outputStream);
                        xn4.c(outputStream);
                        xn4.c(null);
                        o11Var.clear();
                    }
                } catch (SSLException e3) {
                    xn4.b(29, "text/plain", "SSL PROTOCOL FAILURE: " + e3.getMessage()).n(outputStream);
                    xn4.c(outputStream);
                    xn4.c(null);
                    o11Var.clear();
                } catch (IOException e4) {
                    xn4.b(29, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e4.getMessage()).n(outputStream);
                    xn4.c(outputStream);
                    xn4.c(null);
                    o11Var.clear();
                }
            } catch (SocketException e5) {
                throw e5;
            } catch (SocketTimeoutException e6) {
                throw e6;
            }
        } catch (Throwable th) {
            xn4.c(null);
            o11Var.clear();
            throw th;
        }
    }
}
