package io.ktor.http;

import defpackage.ed0;
import defpackage.gn4;
import defpackage.gy0;
import defpackage.lz6;
import defpackage.m81;
import defpackage.on0;
import defpackage.p56;
import defpackage.pt1;
import defpackage.qc1;
import defpackage.qf2;
import defpackage.ta6;
import defpackage.ua3;
import defpackage.un0;
import defpackage.wv6;
import io.ktor.http.Url;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6(with = UrlSerializer.class)
public final class Url implements Serializable {
    public static final Companion Companion = new Companion();
    private final Lazy encodedFragment$delegate;
    private final Lazy encodedPassword$delegate;
    private final Lazy encodedPath$delegate;
    private final Lazy encodedPathAndQuery$delegate;
    private final Lazy encodedQuery$delegate;
    private final Lazy encodedUser$delegate;
    private final String fragment;
    private final String host;
    private final Parameters parameters;
    private final String password;
    private final List<String> pathSegments;
    private final URLProtocol protocol;
    private final URLProtocol protocolOrNull;
    private final List<String> rawSegments;
    private final Lazy segments$delegate;
    private final int specifiedPort;
    private final boolean trailingQuery;
    private final String urlString;
    private final String user;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return UrlSerializer.INSTANCE;
        }
    }

    public Url(URLProtocol uRLProtocol, String str, int i, List<String> list, Parameters parameters, String str2, String str3, String str4, boolean z, String str5) {
        str.getClass();
        list.getClass();
        parameters.getClass();
        str2.getClass();
        str5.getClass();
        this.host = str;
        this.specifiedPort = i;
        this.parameters = parameters;
        this.fragment = str2;
        this.user = str3;
        this.password = str4;
        this.trailingQuery = z;
        this.urlString = str5;
        if (i < 0 || i >= 65536) {
            ed0.d(gn4.l(i, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
            throw null;
        }
        this.pathSegments = list;
        this.rawSegments = list;
        final byte b = 2;
        this.segments$delegate = new lz6(new un0(list, b));
        this.protocolOrNull = uRLProtocol;
        this.protocol = uRLProtocol == null ? URLProtocol.n : uRLProtocol;
        this.encodedPath$delegate = new lz6(new p56((Object) list, (Object) this, (byte) 8));
        final byte b2 = 0;
        this.encodedQuery$delegate = new lz6(new qf2(this) { // from class: mk7
            public final /* synthetic */ Url m;

            {
                this.m = this;
            }

            @Override // defpackage.qf2
            public final Object b() {
                byte b3 = b2;
                Url url = this.m;
                switch (b3) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$0(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$0(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$0(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$0(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$0(url);
                }
            }
        });
        final byte b3 = 1;
        this.encodedPathAndQuery$delegate = new lz6(new qf2(this) { // from class: mk7
            public final /* synthetic */ Url m;

            {
                this.m = this;
            }

            @Override // defpackage.qf2
            public final Object b() {
                byte b4 = b3;
                Url url = this.m;
                switch (b4) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$0(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$0(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$0(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$0(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$0(url);
                }
            }
        });
        this.encodedUser$delegate = new lz6(new qf2(this) { // from class: mk7
            public final /* synthetic */ Url m;

            {
                this.m = this;
            }

            @Override // defpackage.qf2
            public final Object b() {
                byte b4 = b;
                Url url = this.m;
                switch (b4) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$0(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$0(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$0(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$0(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$0(url);
                }
            }
        });
        final byte b4 = 3;
        this.encodedPassword$delegate = new lz6(new qf2(this) { // from class: mk7
            public final /* synthetic */ Url m;

            {
                this.m = this;
            }

            @Override // defpackage.qf2
            public final Object b() {
                byte b5 = b4;
                Url url = this.m;
                switch (b5) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$0(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$0(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$0(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$0(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$0(url);
                }
            }
        });
        final byte b5 = 4;
        this.encodedFragment$delegate = new lz6(new qf2(this) { // from class: mk7
            public final /* synthetic */ Url m;

            {
                this.m = this;
            }

            @Override // defpackage.qf2
            public final Object b() {
                byte b6 = b5;
                Url url = this.m;
                switch (b6) {
                    case 0:
                        return Url.encodedQuery_delegate$lambda$0(url);
                    case 1:
                        return Url.encodedPathAndQuery_delegate$lambda$0(url);
                    case 2:
                        return Url.encodedUser_delegate$lambda$0(url);
                    case 3:
                        return Url.encodedPassword_delegate$lambda$0(url);
                    default:
                        return Url.encodedFragment_delegate$lambda$0(url);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedFragment_delegate$lambda$0(Url url) {
        int iC0 = wv6.c0(url.urlString, '#', 0, 6) + 1;
        return iC0 == 0 ? VideoStream.RESOLUTION_UNKNOWN : url.urlString.substring(iC0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPassword_delegate$lambda$0(Url url) {
        String str = url.password;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        return url.urlString.substring(wv6.c0(url.urlString, ':', url.protocol.i.length() + 3, 4) + 1, wv6.c0(url.urlString, '@', 0, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPathAndQuery_delegate$lambda$0(Url url) {
        int iC0 = wv6.c0(url.urlString, '/', url.protocol.i.length() + 3, 4);
        if (iC0 == -1) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        int iC1 = wv6.c0(url.urlString, '#', iC0, 4);
        String str = url.urlString;
        return iC1 == -1 ? str.substring(iC0) : str.substring(iC0, iC1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedPath_delegate$lambda$0(List list, Url url) {
        int iC0;
        if (list.isEmpty() || (iC0 = wv6.c0(url.urlString, '/', url.protocol.i.length() + 3, 4)) == -1) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        int iE0 = wv6.e0(url.urlString, new char[]{'?', '#'}, iC0, false);
        String str = url.urlString;
        return iE0 == -1 ? str.substring(iC0) : str.substring(iC0, iE0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedQuery_delegate$lambda$0(Url url) {
        int iC0 = wv6.c0(url.urlString, '?', 0, 6) + 1;
        if (iC0 == 0) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        int iC1 = wv6.c0(url.urlString, '#', iC0, 4);
        String str = url.urlString;
        return iC1 == -1 ? str.substring(iC0) : str.substring(iC0, iC1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String encodedUser_delegate$lambda$0(Url url) {
        String str = url.user;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        int length = url.protocol.i.length() + 3;
        return url.urlString.substring(length, wv6.e0(url.urlString, new char[]{':', '@'}, length, false));
    }

    @qc1
    public static /* synthetic */ void getPathSegments$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List segments_delegate$lambda$0(List list) {
        if (list.isEmpty()) {
            return pt1.i;
        }
        return list.subList((((CharSequence) on0.k0(list)).length() != 0 || list.size() <= 1) ? 0 : 1, ((CharSequence) on0.t0(list)).length() == 0 ? list.size() - 1 : list.size());
    }

    private final Object writeReplace() {
        gy0 gy0Var = gy0.n;
        m81 m81Var = new m81();
        m81Var.i = gy0Var;
        m81Var.m = this;
        return m81Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Url.class != obj.getClass()) {
            return false;
        }
        return ua3.m(this.urlString, ((Url) obj).urlString);
    }

    public final String getEncodedFragment() {
        return (String) this.encodedFragment$delegate.getValue();
    }

    public final String getEncodedPassword() {
        return (String) this.encodedPassword$delegate.getValue();
    }

    public final String getEncodedPath() {
        return (String) this.encodedPath$delegate.getValue();
    }

    public final String getEncodedPathAndQuery() {
        return (String) this.encodedPathAndQuery$delegate.getValue();
    }

    public final String getEncodedQuery() {
        return (String) this.encodedQuery$delegate.getValue();
    }

    public final String getEncodedUser() {
        return (String) this.encodedUser$delegate.getValue();
    }

    public final String getFragment() {
        return this.fragment;
    }

    public final String getHost() {
        return this.host;
    }

    public final Parameters getParameters() {
        return this.parameters;
    }

    public final String getPassword() {
        return this.password;
    }

    public final List<String> getPathSegments() {
        return this.pathSegments;
    }

    public final int getPort() {
        int i = this.specifiedPort;
        Integer numValueOf = Integer.valueOf(i);
        if (i == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.protocol.m;
    }

    public final URLProtocol getProtocol() {
        return this.protocol;
    }

    public final URLProtocol getProtocolOrNull() {
        return this.protocolOrNull;
    }

    public final List<String> getRawSegments() {
        return this.rawSegments;
    }

    public final List<String> getSegments() {
        return (List) this.segments$delegate.getValue();
    }

    public final int getSpecifiedPort() {
        return this.specifiedPort;
    }

    public final boolean getTrailingQuery() {
        return this.trailingQuery;
    }

    public final String getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.urlString.hashCode();
    }

    public String toString() {
        return this.urlString;
    }
}
