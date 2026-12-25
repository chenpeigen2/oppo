package com.oplus.pantanal.seedling.util;

import android.util.Base64;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import java.io.ByteArrayOutputStream;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import kotlin.text.Charsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StringCompressor {
    public static final StringCompressor INSTANCE = new StringCompressor();
    private static final String TAG = "StringCompressor";

    public final String decompress(String str) {
        Logger.INSTANCE.d(TAG, "+ deCompress src size is " + str.length());
        byte[] bArrDecode = Base64.decode(str, 1);
        Inflater inflater = new Inflater();
        inflater.setInput(bArrDecode);
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        while (!inflater.finished()) {
            try {
                byteArrayOutputStream.write(bArr, 0, inflater.inflate(bArr));
            } catch (Throwable th) {
                Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
                if (thM == null) {
                    return null;
                }
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("deCompress has error: ", thM.getMessage(), Logger.INSTANCE, TAG);
                return null;
            }
        }
        inflater.end();
        return byteArrayOutputStream.toString();
    }

    public final String encompress(String str) {
        Logger.INSTANCE.d(TAG, "- enCompress source size is " + str.length());
        Deflater deflater = new Deflater(9);
        deflater.setInput(str.getBytes(Charsets.UTF_8));
        deflater.finish();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        byte[] bArr = new byte[512];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr, 0, deflater.deflate(bArr));
        }
        deflater.end();
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 1);
    }
}
