package com.oplus.anim.network;

import android.content.Context;
import com.oplus.anim.EffectiveAnimationResult;
import com.oplus.anim.EffectiveCompositionFactory;
import com.oplus.anim.utils.Logger;
import com.oplus.anim.utils.Utils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NetworkFetcher {
    public EffectiveNetworkFetcher fetcher;
    public NetworkCache networkCache;

    public final EffectiveAnimationResult fromInputStream(Context context, String str, InputStream inputStream, String str2, String str3) {
        EffectiveAnimationResult effectiveAnimationResultFromZipStreamSync;
        FileExtension fileExtension;
        NetworkCache networkCache = this.networkCache;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || Utils.safetyEndsWith(str.split("\\?")[0], ".lottie")) {
            Logger.debug();
            FileExtension fileExtension2 = FileExtension.ZIP;
            effectiveAnimationResultFromZipStreamSync = (str3 == null || networkCache == null) ? EffectiveCompositionFactory.fromZipStreamSync(context, new ZipInputStream(inputStream), null) : EffectiveCompositionFactory.fromZipStreamSync(context, new ZipInputStream(new FileInputStream(networkCache.writeTempCacheFile(str, inputStream, fileExtension2))), str);
            fileExtension = fileExtension2;
        } else {
            Logger.debug();
            fileExtension = FileExtension.JSON;
            effectiveAnimationResultFromZipStreamSync = (str3 == null || networkCache == null) ? EffectiveCompositionFactory.fromJsonInputStreamSync(inputStream, null) : EffectiveCompositionFactory.fromJsonInputStreamSync(new FileInputStream(networkCache.writeTempCacheFile(str, inputStream, fileExtension).getAbsolutePath()), str);
        }
        if (str3 != null && effectiveAnimationResultFromZipStreamSync.getValue() != null && networkCache != null) {
            File file = new File(networkCache.parentDir(), NetworkCache.filenameForUrl(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            Logger.debug();
            if (!zRenameTo) {
                Logger.warning("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return effectiveAnimationResultFromZipStreamSync;
    }
}
