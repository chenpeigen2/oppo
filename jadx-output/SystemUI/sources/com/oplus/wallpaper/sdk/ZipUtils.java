package com.oplus.wallpaper.sdk;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZipUtils {
    private static final String FILE_SUFFIX_ZIP = ".zip";
    private static final String TAG = "ZipUtils";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnGetZipWebpDataListener {
        void onGetWebpDataSuccess(ZipFile zipFile, InputStream inputStream);
    }

    public static int calculateFileCount(String str, String str2, String str3) throws IOException {
        int i = 0;
        try {
            if (!isZip(str)) {
                File file = new File(str + "/" + str2);
                if (!file.isDirectory()) {
                    LogUtils.debugE(TAG, "calculateFileCount: can't find videoDirPath.");
                    return 0;
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    LogUtils.debugE(TAG, "calculateFileCount: videoDirPath is empty.");
                    return 0;
                }
                int length = fileArrListFiles.length;
                int i2 = 0;
                while (i < length) {
                    try {
                        File file2 = fileArrListFiles[i];
                        LogUtils.debugD(TAG, "calculateFileCount: " + file2.getName());
                        if (file2.isFile() && file2.getName().endsWith(str3)) {
                            i2++;
                        }
                        i++;
                    } catch (IOException e) {
                        e = e;
                        i = i2;
                        LogUtils.debugE(TAG, "calculateFileCount() fail. e = " + e.getMessage());
                        return i;
                    }
                }
                return i2;
            }
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return i;
                }
                LogUtils.debugD(TAG, "calculateFileCount: " + nextEntry.getName());
                if (!nextEntry.isDirectory()) {
                    if (nextEntry.getName().startsWith(str2 + "/") && nextEntry.getName().endsWith(str3)) {
                        i++;
                    }
                }
                zipInputStream.closeEntry();
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0196 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.oplus.wallpaper.sdk.ZipUtils$OnGetZipWebpDataListener] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void getZipFileInputStream(java.lang.String r11, int r12, java.lang.String r13, com.oplus.wallpaper.sdk.ZipUtils.OnGetZipWebpDataListener r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.ZipUtils.getZipFileInputStream(java.lang.String, int, java.lang.String, com.oplus.wallpaper.sdk.ZipUtils$OnGetZipWebpDataListener):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0144 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.oplus.wallpaper.sdk.ZipUtils$OnGetZipWebpDataListener] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void getZipFileStream(java.lang.String r8, java.lang.String r9, com.oplus.wallpaper.sdk.ZipUtils.OnGetZipWebpDataListener r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.ZipUtils.getZipFileStream(java.lang.String, java.lang.String, com.oplus.wallpaper.sdk.ZipUtils$OnGetZipWebpDataListener):void");
    }

    private static boolean isZip(String str) {
        return !TextUtils.isEmpty(str) && str.endsWith(FILE_SUFFIX_ZIP);
    }
}
