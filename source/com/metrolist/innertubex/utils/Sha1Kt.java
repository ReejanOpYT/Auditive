package com.metrolist.innertubex.utils;

import defpackage.cj0;
import defpackage.qr;
import defpackage.z56;
import java.security.MessageDigest;
import java.util.Arrays;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class Sha1Kt {
    public static final String sha1(String str) {
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        byte[] bytes = str.getBytes(cj0.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return qr.c0(bArrDigest, VideoStream.RESOLUTION_UNKNOWN, new z56((byte) 27), 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sha1$lambda$0(byte b) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
    }
}
