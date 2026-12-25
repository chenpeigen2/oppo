package com.oplus.anim.network;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplus.anim.L;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NetworkCache {
    public EffectiveNetworkCacheProvider cacheProvider;

    public static String filenameForUrl(String str, FileExtension fileExtension, boolean z) {
        StringBuilder sb = new StringBuilder("effective_anim_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        String strM = fileExtension.extension;
        if (z) {
            strM = FileProvider$$ExternalSyntheticOutline0.m(".temp", strM);
        }
        sb.append(strM);
        return sb.toString();
    }

    public final File parentDir() {
        File cacheDir = ((L.AnonymousClass1) this.cacheProvider).getCacheDir();
        if (cacheDir.isFile()) {
            cacheDir.delete();
        }
        if (!cacheDir.exists()) {
            cacheDir.mkdirs();
        }
        return cacheDir;
    }

    public final File writeTempCacheFile(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(parentDir(), filenameForUrl(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }
}
