package com.oplus.systemui.aod.aodclock.util;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.Context;
import android.graphics.Bitmap;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AodFileUtils {
    /* JADX WARN: Removed duplicated region for block: B:66:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void copy(java.lang.String r5, java.lang.String r6) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            r6 = 8192(0x2000, float:1.148E-41)
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1f
        Lf:
            int r0 = r1.read(r6)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1f
            r2 = -1
            if (r0 == r2) goto L22
            r2 = 0
            r5.write(r6, r2, r0)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1f
            goto Lf
        L1b:
            r6 = move-exception
        L1c:
            r0 = r1
            goto L7b
        L1f:
            r6 = move-exception
        L20:
            r0 = r1
            goto L3e
        L22:
            r1.close()     // Catch: java.io.IOException -> L26
            goto L2a
        L26:
            r6 = move-exception
            r6.printStackTrace()
        L2a:
            r5.close()     // Catch: java.io.IOException -> L2e
            goto L32
        L2e:
            r5 = move-exception
            r5.printStackTrace()
        L32:
            return
        L33:
            r6 = move-exception
            r5 = r0
            goto L1c
        L36:
            r6 = move-exception
            r5 = r0
            goto L20
        L39:
            r6 = move-exception
            r5 = r0
            goto L7b
        L3c:
            r6 = move-exception
            r5 = r0
        L3e:
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L61
            if (r1 == 0) goto L63
            java.lang.String r1 = "Aod"
            java.lang.String r2 = "AodFileUtils"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r3.<init>()     // Catch: java.lang.Throwable -> L61
            java.lang.String r4 = "copy error-->"
            r3.append(r4)     // Catch: java.lang.Throwable -> L61
            java.lang.String r4 = r6.getMessage()     // Catch: java.lang.Throwable -> L61
            r3.append(r4)     // Catch: java.lang.Throwable -> L61
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L61
            com.oplusos.systemui.common.util.LogUtil.d(r1, r2, r3)     // Catch: java.lang.Throwable -> L61
            goto L63
        L61:
            r6 = move-exception
            goto L7b
        L63:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L70
            r0.close()     // Catch: java.io.IOException -> L6c
            goto L70
        L6c:
            r6 = move-exception
            r6.printStackTrace()
        L70:
            if (r5 == 0) goto L7a
            r5.close()     // Catch: java.io.IOException -> L76
            goto L7a
        L76:
            r5 = move-exception
            r5.printStackTrace()
        L7a:
            return
        L7b:
            if (r0 == 0) goto L85
            r0.close()     // Catch: java.io.IOException -> L81
            goto L85
        L81:
            r0 = move-exception
            r0.printStackTrace()
        L85:
            if (r5 == 0) goto L8f
            r5.close()     // Catch: java.io.IOException -> L8b
            goto L8f
        L8b:
            r5 = move-exception
            r5.printStackTrace()
        L8f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.util.AodFileUtils.copy(java.lang.String, java.lang.String):void");
    }

    public static void deleteFolder(File file) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                file.delete();
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    deleteFolder(file2);
                } else if (file2.exists()) {
                    file2.delete();
                }
            }
            file.delete();
        }
    }

    public static String getDynamicProviderFilePath(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(context.getFilesDir().getAbsolutePath());
        String str2 = File.separator;
        String strM = DebugInfo$$ExternalSyntheticOutline0.m(sbM, str2, "aod");
        File file = new File(strM);
        String absolutePath = null;
        if (!file.exists() && !file.mkdirs()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodFileUtils", "getCacheFolderPath mkdirs failed.file path-->" + file.getAbsolutePath());
            }
            strM = null;
        }
        if (!TextUtils.isEmpty(strM)) {
            File file2 = new File(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(strM, str2, "dynamic"));
            if (!file2.exists()) {
                file2.mkdirs();
            }
            absolutePath = file2.getAbsolutePath();
        }
        return Fragment$5$$ExternalSyntheticOutline0.m(absolutePath, str2, str, sb);
    }

    public static boolean saveBitmap(Bitmap bitmap, String str) throws Throwable {
        if (bitmap != null && !TextUtils.isEmpty(str)) {
            File file = new File(str);
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    if (!file.exists() || file.delete()) {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2)) {
                                fileOutputStream2.flush();
                            }
                            try {
                                fileOutputStream2.close();
                                return true;
                            } catch (IOException e) {
                                if (LogUtil.getNormalDebug()) {
                                    LogUtil.d(LogUtil.TAG_AOD, "AodFileUtils", "saveBitmap finally, e=" + e.toString());
                                }
                                return true;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileOutputStream = fileOutputStream2;
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_AOD, "AodFileUtils", "saveBitmap(), e=" + e.toString());
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e3) {
                                    if (LogUtil.getNormalDebug()) {
                                        LogUtil.d(LogUtil.TAG_AOD, "AodFileUtils", "saveBitmap finally, e=" + e3.toString());
                                    }
                                }
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e4) {
                                    if (LogUtil.getNormalDebug()) {
                                        LogUtil.d(LogUtil.TAG_AOD, "AodFileUtils", "saveBitmap finally, e=" + e4.toString());
                                    }
                                }
                            }
                            throw th;
                        }
                    }
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "AodFileUtils", "saveBitmap(), file delete error.");
                        return false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } else if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AodFileUtils", "saveBitmap(), bitmap null.");
        }
        return false;
    }
}
