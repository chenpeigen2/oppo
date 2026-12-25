package com.oplus.wallpaper.sdk;

import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.provider.Settings;
import android.util.Log;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class WallpaperSetter {
    private static final boolean DEBUG = LogUtils.DEBUG;
    private static final float EXTENSION_FACTOR = 1.5f;
    private static final String KEYGUARDWALLPAPER_BACKUP = "keyguardwallpaper_backup.png";
    private static final String KEYGUARD_COLOR = "KeyguardWallpaperTxtColor";
    private static final String KEYGUARD_PKG_NAME = "com.android.keyguard";
    private static final String KEYGUARD_WALLPAPER = "keyguardwallpaper.png";
    private static final String KEY_WALLPAPER_SET = "current_wallpaper_name";
    private static final String SYSTEMUI_PKG_NAME = "com.android.systemui";
    private static final String TAG = "WS.WallpaperSetter";
    private static final String UNOFFICIAL_WALLPAPER = "unofficial";
    public static final String WALLPAPER_DEFAULT = "default_wallpaper";
    public static final String WALLPAPER_IGNORE = "ignore_wallpaper";
    private static final int WALLPAPER_INDEX_DESKTOP = 0;
    private static final int WALLPAPER_INDEX_KEYGUARD = 1;
    private static final String WALLPAPER_SEPARATOR = ";";
    private static final String WALLPAPER_TEMP_NAME_DESKTOP = "wallpaper_desktop";
    private static final String WALLPAPER_TEMP_NAME_KEYGUARD = "wallpaper_keyguard";
    private static WallpaperSetter sWallpaperSetter;
    private Context mContext;
    private boolean mNeedRecycle = false;
    private WallpaperManager mWallpaperManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum WallpaperType {
        DESKTOP,
        KEYGUARD,
        ALL
    }

    private WallpaperSetter(Context context) {
        this.mContext = null;
        this.mWallpaperManager = null;
        this.mContext = context.getApplicationContext();
        if (context.isDeviceProtectedStorage()) {
            this.mContext = context;
        }
        this.mWallpaperManager = WallpaperManager.getInstance(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a A[Catch: Exception -> 0x006e, PHI: r2 r6
  0x006a: PHI (r2v6 java.io.FileOutputStream) = (r2v5 java.io.FileOutputStream), (r2v7 java.io.FileOutputStream) binds: [B:29:0x0068, B:36:0x007c] A[DONT_GENERATE, DONT_INLINE]
  0x006a: PHI (r6v9 ??) = (r6v8 ??), (r6v10 ??) binds: [B:29:0x0068, B:36:0x007c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {Exception -> 0x006e, blocks: (B:28:0x0065, B:30:0x006a, B:35:0x0079), top: B:48:0x0029 }] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.FileInputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean backupWallpaperFile() throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "backupWallpaperFile Exception"
            java.lang.String r1 = "/keyguardwallpaper.png"
            android.content.Context r8 = r8.getKeyguardManagerContext()
            r2 = 0
            if (r8 == 0) goto L10
            java.io.File r3 = r8.getFilesDir()
            goto L11
        L10:
            r3 = r2
        L11:
            boolean r4 = com.oplus.wallpaper.sdk.WallpaperSetter.DEBUG
            java.lang.String r5 = "WS.WallpaperSetter"
            if (r4 == 0) goto L28
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "backupWallpaperFile file = "
            r4.<init>(r6)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            android.util.Log.d(r5, r4)
        L28:
            r4 = 0
            if (r3 != 0) goto L2c
            return r4
        L2c:
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c java.io.IOException -> L5e
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c java.io.IOException -> L5e
            r7.<init>()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c java.io.IOException -> L5e
            r7.append(r3)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c java.io.IOException -> L5e
            r7.append(r1)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c java.io.IOException -> L5e
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c java.io.IOException -> L5e
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L59 java.lang.Exception -> L5c java.io.IOException -> L5e
            java.lang.String r1 = "keyguardwallpaper_backup.png"
            java.io.FileOutputStream r2 = r8.openFileOutput(r1, r4)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L60 java.io.IOException -> L72
            com.oplus.wallpaper.sdk.Utils.copyFile(r6, r2)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L60 java.io.IOException -> L72
            if (r2 == 0) goto L4e
            r2.close()     // Catch: java.lang.Exception -> L52
        L4e:
            r6.close()     // Catch: java.lang.Exception -> L52
            goto L55
        L52:
            android.util.Log.e(r5, r0)
        L55:
            r4 = 1
            goto L7f
        L57:
            r8 = move-exception
            goto L80
        L59:
            r8 = move-exception
            r6 = r2
            goto L80
        L5c:
            r6 = r2
            goto L60
        L5e:
            r6 = r2
            goto L72
        L60:
            android.util.Log.e(r5, r0)     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto L68
            r2.close()     // Catch: java.lang.Exception -> L6e
        L68:
            if (r6 == 0) goto L7f
        L6a:
            r6.close()     // Catch: java.lang.Exception -> L6e
            goto L7f
        L6e:
            android.util.Log.e(r5, r0)
            goto L7f
        L72:
            java.lang.String r8 = "backupWallpaperFile IOException"
            android.util.Log.e(r5, r8)     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto L7c
            r2.close()     // Catch: java.lang.Exception -> L6e
        L7c:
            if (r6 == 0) goto L7f
            goto L6a
        L7f:
            return r4
        L80:
            if (r2 == 0) goto L85
            r2.close()     // Catch: java.lang.Exception -> L8b
        L85:
            if (r6 == 0) goto L8e
            r6.close()     // Catch: java.lang.Exception -> L8b
            goto L8e
        L8b:
            android.util.Log.e(r5, r0)
        L8e:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.WallpaperSetter.backupWallpaperFile():boolean");
    }

    private boolean deleteWallpaperFile(String str) throws Throwable {
        FileOutputStream fileOutputStreamOpenFileOutput;
        Context keyguardManagerContext = getKeyguardManagerContext();
        FileOutputStream fileOutputStream = null;
        File filesDir = keyguardManagerContext != null ? keyguardManagerContext.getFilesDir() : null;
        if (DEBUG) {
            Log.d(TAG, "deleteWallpaperFile file = " + filesDir + " f = " + str);
        }
        if (filesDir == null) {
            return false;
        }
        try {
            try {
                fileOutputStreamOpenFileOutput = keyguardManagerContext.openFileOutput(str, 0);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStreamOpenFileOutput.write((byte[]) null);
            try {
                fileOutputStreamOpenFileOutput.close();
            } catch (Exception unused2) {
                Log.e(TAG, "deleteWallpaperFile Exception");
            }
            return true;
        } catch (Exception unused3) {
            fileOutputStream = fileOutputStreamOpenFileOutput;
            Log.e(TAG, "deleteWallpaperFile Exception");
            if (fileOutputStream == null) {
                return false;
            }
            try {
                fileOutputStream.close();
                return false;
            } catch (Exception unused4) {
                Log.e(TAG, "deleteWallpaperFile Exception");
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = fileOutputStreamOpenFileOutput;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Exception unused5) {
                    Log.e(TAG, "deleteWallpaperFile Exception");
                }
            }
            throw th;
        }
    }

    private Context getKeyguardManagerContext() {
        return Utils.getRemoteContext(this.mContext, "com.android.systemui");
    }

    public static WallpaperSetter getWallpaperSetter(Context context) {
        if (sWallpaperSetter == null) {
            sWallpaperSetter = new WallpaperSetter(context);
        }
        return sWallpaperSetter;
    }

    private void restoreNormalWallpaper() throws Throwable {
        int i = Settings.System.getInt(this.mContext.getContentResolver(), "festivel", 0);
        if (DEBUG) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "restoreNormalWallpaper isFestvalDay = ", TAG);
        }
        if (1 == i) {
            restoreWallpaperFile();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a A[Catch: Exception -> 0x007e, PHI: r3 r7
  0x007a: PHI (r3v6 java.io.FileOutputStream) = (r3v5 java.io.FileOutputStream), (r3v7 java.io.FileOutputStream) binds: [B:29:0x0078, B:36:0x008c] A[DONT_GENERATE, DONT_INLINE]
  0x007a: PHI (r7v9 ??) = (r7v8 ??), (r7v10 ??) binds: [B:29:0x0078, B:36:0x008c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {Exception -> 0x007e, blocks: (B:28:0x0075, B:30:0x007a, B:35:0x0089), top: B:48:0x0029 }] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.io.FileInputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean restoreWallpaperFile() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = "restoreWallpaperFile Exception"
            java.lang.String r1 = "/keyguardwallpaper_backup.png"
            android.content.Context r2 = r9.getKeyguardManagerContext()
            r3 = 0
            if (r2 == 0) goto L10
            java.io.File r4 = r2.getFilesDir()
            goto L11
        L10:
            r4 = r3
        L11:
            boolean r5 = com.oplus.wallpaper.sdk.WallpaperSetter.DEBUG
            java.lang.String r6 = "WS.WallpaperSetter"
            if (r5 == 0) goto L28
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "restoreWallpaper file = "
            r5.<init>(r7)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            android.util.Log.d(r6, r5)
        L28:
            r5 = 0
            if (r4 != 0) goto L2c
            return r5
        L2c:
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c java.io.IOException -> L6e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c java.io.IOException -> L6e
            r8.<init>()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c java.io.IOException -> L6e
            r8.append(r4)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c java.io.IOException -> L6e
            r8.append(r1)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c java.io.IOException -> L6e
            java.lang.String r1 = r8.toString()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c java.io.IOException -> L6e
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c java.io.IOException -> L6e
            java.lang.String r1 = "keyguardwallpaper.png"
            java.io.FileOutputStream r3 = r2.openFileOutput(r1, r5)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L70 java.io.IOException -> L82
            com.oplus.wallpaper.sdk.Utils.copyFile(r7, r3)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L70 java.io.IOException -> L82
            java.lang.String r1 = "keyguardwallpaper_backup.png"
            r9.deleteWallpaperFile(r1)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L70 java.io.IOException -> L82
            android.content.Context r9 = r9.mContext     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L70 java.io.IOException -> L82
            android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L70 java.io.IOException -> L82
            java.lang.String r1 = "festivel"
            android.provider.Settings.System.putInt(r9, r1, r5)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L70 java.io.IOException -> L82
            if (r3 == 0) goto L5e
            r3.close()     // Catch: java.lang.Exception -> L62
        L5e:
            r7.close()     // Catch: java.lang.Exception -> L62
            goto L65
        L62:
            android.util.Log.e(r6, r0)
        L65:
            r5 = 1
            goto L8f
        L67:
            r9 = move-exception
            goto L90
        L69:
            r9 = move-exception
            r7 = r3
            goto L90
        L6c:
            r7 = r3
            goto L70
        L6e:
            r7 = r3
            goto L82
        L70:
            android.util.Log.e(r6, r0)     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L78
            r3.close()     // Catch: java.lang.Exception -> L7e
        L78:
            if (r7 == 0) goto L8f
        L7a:
            r7.close()     // Catch: java.lang.Exception -> L7e
            goto L8f
        L7e:
            android.util.Log.e(r6, r0)
            goto L8f
        L82:
            java.lang.String r9 = "restoreWallpaperFile IOException"
            android.util.Log.e(r6, r9)     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L8c
            r3.close()     // Catch: java.lang.Exception -> L7e
        L8c:
            if (r7 == 0) goto L8f
            goto L7a
        L8f:
            return r5
        L90:
            if (r3 == 0) goto L95
            r3.close()     // Catch: java.lang.Exception -> L9b
        L95:
            if (r7 == 0) goto L9e
            r7.close()     // Catch: java.lang.Exception -> L9b
            goto L9e
        L9b:
            android.util.Log.e(r6, r0)
        L9e:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.WallpaperSetter.restoreWallpaperFile():boolean");
    }

    private void saveBitmap(Context context, Bitmap bitmap, String str, int i) {
        Bitmap bitmapGenerateCroppedBmp = Utils.generateCroppedBmp(context, bitmap, i);
        if (bitmapGenerateCroppedBmp == null) {
            LogUtils.debugE(TAG, "saveBitmap. croppedBmp is null.");
            return;
        }
        Log.i(TAG, "saveBitmap. croppedBmp.getAllocationByteCount = " + bitmapGenerateCroppedBmp.getAllocationByteCount() + " , which = " + i + " , croppedBmp = " + bitmapGenerateCroppedBmp);
        TraceUtil.getInstance(context).logI(TAG, "saveBitmap. croppedBmp.getAllocationByteCount = " + bitmapGenerateCroppedBmp.getAllocationByteCount() + " , which = " + i + " , croppedBmp = " + bitmapGenerateCroppedBmp);
        boolean zSaveBitmap = ImageProcess.saveBitmap(bitmapGenerateCroppedBmp, str);
        StringBuilder sb = new StringBuilder("saveBitmap. result = ");
        sb.append(zSaveBitmap);
        Log.i(TAG, sb.toString());
        TraceUtil.getInstance(context).logI(TAG, "saveBitmap. result = " + zSaveBitmap);
        if (bitmapGenerateCroppedBmp != bitmap) {
            bitmapGenerateCroppedBmp.recycle();
        }
    }

    private void setKeyguardWallpaperBmp(Bitmap bitmap, boolean z, String str, boolean z2) throws Throwable {
        if (bitmap == null) {
            Log.w(TAG, "setKeyguardWallpaperBmp bitmap = null");
        } else {
            setWallpaper(this.mContext, bitmap, 2);
        }
    }

    private void setWallpaper(Context context, Bitmap bitmap, int i) throws Throwable {
        FileInputStream fileInputStream;
        if (i != 1 && i != 2) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "setWallpaper,which wallpaper is not available. which = ", TAG);
            return;
        }
        File file = new File(context.getFilesDir(), "wallpaper_setter_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, WALLPAPER_TEMP_NAME_KEYGUARD);
        FileInputStream fileInputStream2 = null;
        try {
            try {
                if (file2.exists()) {
                    file2.delete();
                }
                file2.createNewFile();
                Log.i(TAG, "setWallpaper. bmp.getAllocationByteCount = " + bitmap.getAllocationByteCount() + " , which = " + i + " , bmp = " + bitmap);
                TraceUtil.getInstance(context).logI(TAG, "setWallpaper. bmp.getAllocationByteCount = " + bitmap.getAllocationByteCount() + " , which = " + i + " , bmp = " + bitmap);
                saveBitmap(context, bitmap, file2.getPath(), i);
                fileInputStream = new FileInputStream(file2.getPath());
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            Log.i(TAG, "setWallpaper. inputStream.available = " + fileInputStream.available());
            TraceUtil.getInstance(context).logI(TAG, "setWallpaper. inputStream.available = " + fileInputStream.available());
            this.mWallpaperManager.setStream(fileInputStream, null, false, i);
            try {
                fileInputStream.close();
            } catch (IOException e2) {
                Log.e(TAG, "setWallpaper ex = " + e2);
                TraceUtil.getInstance(context).logE(TAG, "setWallpaper ex = " + e2);
            }
            if (i == 2) {
                updateWallpaperName(context, UNOFFICIAL_WALLPAPER);
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            Log.e(TAG, "setWallpaper e = " + e);
            TraceUtil.getInstance(context).logE(TAG, "setWallpaper e = " + e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e4) {
                    Log.e(TAG, "setWallpaper ex = " + e4);
                    TraceUtil.getInstance(context).logE(TAG, "setWallpaper ex = " + e4);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e5) {
                    Log.e(TAG, "setWallpaper ex = " + e5);
                    TraceUtil.getInstance(context).logE(TAG, "setWallpaper ex = " + e5);
                }
            }
            throw th;
        }
    }

    private void updateWallpaperName(Context context, String str) {
        if (DEBUG) {
            Fragment$5$$ExternalSyntheticOutline0.m("updateWallpaperName wallpaperName = ", str, TAG);
        }
        if (str != null) {
            Settings.System.putString(this.mContext.getContentResolver(), "currentwallpaper", str);
        }
    }

    public Rect getKeyguardColorableTextPositionRect() {
        Context keyguardManagerContext = getKeyguardManagerContext();
        int remoteDimensionRes = Utils.getRemoteDimensionRes(keyguardManagerContext, "clock_view_margin_top");
        int remoteDimensionRes2 = Utils.getRemoteDimensionRes(keyguardManagerContext, "clock_view_margin_left");
        return new Rect(remoteDimensionRes2, remoteDimensionRes, Utils.getRemoteDimensionRes(keyguardManagerContext, "clock_time_width_limit") + remoteDimensionRes2, ((int) (Utils.getRemoteDimensionRes(keyguardManagerContext, "clock_time_height_limit") * EXTENSION_FACTOR)) + remoteDimensionRes);
    }

    public void setDeskWallpaper(int i) throws IOException {
        try {
            if (this.mWallpaperManager != null) {
                Log.i(TAG, "setDeskWallpaper. resid = " + i);
                this.mWallpaperManager.setResource(i);
            }
        } catch (IOException unused) {
            Log.e(TAG, "setDeskWallpaper IOException");
        }
    }

    public void setDesktopWallpaper(Context context, Bitmap bitmap) throws Throwable {
        TraceUtil traceUtil;
        StringBuilder sb;
        FileInputStream fileInputStream;
        File file = new File(context.getFilesDir(), "wallpaper_setter_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, WALLPAPER_TEMP_NAME_DESKTOP);
        FileInputStream fileInputStream2 = null;
        try {
            try {
                if (file2.exists()) {
                    file2.delete();
                }
                Log.i(TAG, "setDesktopWallpaper. bmp.getAllocationByteCount = " + bitmap.getAllocationByteCount() + " , bmp = " + bitmap + " createNewFile result = " + file2.createNewFile());
                TraceUtil traceUtil2 = TraceUtil.getInstance(context);
                StringBuilder sb2 = new StringBuilder("setDesktopWallpaper. bmp.getAllocationByteCount = ");
                sb2.append(bitmap.getAllocationByteCount());
                sb2.append(" , bmp = ");
                sb2.append(bitmap);
                traceUtil2.logI(TAG, sb2.toString());
                saveBitmap(context, bitmap, file2.getPath(), 1);
                fileInputStream = new FileInputStream(file2.getPath());
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            Log.i(TAG, "setDesktopWallpaper. inputStream.available = " + fileInputStream.available());
            TraceUtil.getInstance(context).logI(TAG, "setDesktopWallpaper. inputStream.available = " + fileInputStream.available());
            this.mWallpaperManager.setStream(fileInputStream, null, false, 1);
            try {
                fileInputStream.close();
            } catch (IOException e2) {
                e = e2;
                Log.e(TAG, "setDesktopWallpaper ex = " + e);
                traceUtil = TraceUtil.getInstance(context);
                sb = new StringBuilder("setDesktopWallpaper ex = ");
                sb.append(e);
                traceUtil.logE(TAG, sb.toString());
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            Log.e(TAG, "setDesktopWallpaper e = " + e);
            TraceUtil.getInstance(context).logE(TAG, "setDesktopWallpaper e = " + e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e4) {
                    e = e4;
                    Log.e(TAG, "setDesktopWallpaper ex = " + e);
                    traceUtil = TraceUtil.getInstance(context);
                    sb = new StringBuilder("setDesktopWallpaper ex = ");
                    sb.append(e);
                    traceUtil.logE(TAG, sb.toString());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e5) {
                    Log.e(TAG, "setDesktopWallpaper ex = " + e5);
                    TraceUtil.getInstance(context).logE(TAG, "setDesktopWallpaper ex = " + e5);
                }
            }
            throw th;
        }
    }

    public void setFoldDisplayDynamicWallpaper(ComponentName componentName) {
        try {
            boolean zBooleanValue = ((Boolean) Class.forName("android.app.OplusWallpaperManager").getDeclaredMethod("setWallpaperComponent", Context.class, ComponentName.class, Integer.TYPE).invoke(null, this.mContext, componentName, 32)).booleanValue();
            Log.d(TAG, "set wallpaper component result: " + zBooleanValue);
            if (zBooleanValue) {
                Settings.System.putString(this.mContext.getContentResolver(), "settings_live_set_key", "true");
            }
        } catch (Exception e) {
            Log.w(TAG, "Failure setting wallpaper", e);
        }
    }

    public void setKeyguardTextColor(int i) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "setKeyguardTextColor, color = ", TAG);
        Settings.System.putInt(this.mContext.getContentResolver(), KEYGUARD_COLOR, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setKeyguardWallpaper(android.content.Context r10, boolean r11, int r12, java.lang.String r13) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = "setKeyguardWallpaper Exception"
            java.lang.String r1 = "WS.WallpaperSetter"
            if (r10 != 0) goto Le
            java.lang.String r9 = "setKeyguardWallpaper wallpaperResContext = null"
            android.util.Log.w(r1, r9)
            return
        Le:
            android.content.Context r2 = r9.getKeyguardManagerContext()
            android.content.Context r3 = r9.mContext
            android.content.ContentResolver r3 = r3.getContentResolver()
            java.lang.String r4 = "festivel"
            r5 = 0
            int r3 = android.provider.Settings.System.getInt(r3, r4, r5)
            boolean r6 = com.oplus.wallpaper.sdk.WallpaperSetter.DEBUG
            if (r6 == 0) goto L47
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "setKeyguardWallpaper isFestivalDay = "
            r7.<init>(r8)
            r7.append(r3)
            java.lang.String r7 = r7.toString()
            android.util.Log.d(r1, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "setKeyguardWallpaper isFestival = "
            r7.<init>(r8)
            r7.append(r11)
            java.lang.String r7 = r7.toString()
            android.util.Log.d(r1, r7)
        L47:
            if (r3 != 0) goto L4f
            if (r11 == 0) goto L56
            r9.backupWallpaperFile()
            goto L56
        L4f:
            if (r11 != 0) goto L56
            java.lang.String r3 = "keyguardwallpaper_backup.png"
            r9.deleteWallpaperFile(r3)
        L56:
            android.content.Context r3 = r9.mContext
            android.content.ContentResolver r3 = r3.getContentResolver()
            android.provider.Settings.System.putInt(r3, r4, r11)
            r11 = 0
            if (r2 == 0) goto L67
            java.io.File r3 = r2.getFilesDir()
            goto L68
        L67:
            r3 = r11
        L68:
            if (r6 == 0) goto L7c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "setKeyguardWallpaper file = "
            r4.<init>(r6)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            android.util.Log.d(r1, r4)
        L7c:
            if (r3 != 0) goto L7f
            goto Lc6
        L7f:
            android.content.res.Resources r10 = r10.getResources()     // Catch: java.lang.Throwable -> La2 java.lang.Exception -> La5
            java.io.InputStream r10 = r10.openRawResource(r12)     // Catch: java.lang.Throwable -> La2 java.lang.Exception -> La5
            java.lang.String r12 = "keyguardwallpaper.png"
            java.io.FileOutputStream r11 = r2.openFileOutput(r12, r5)     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            com.oplus.wallpaper.sdk.Utils.copyFile(r10, r11)     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            if (r11 == 0) goto L95
            r11.close()     // Catch: java.lang.Exception -> L9b
        L95:
            if (r10 == 0) goto L9e
            r10.close()     // Catch: java.lang.Exception -> L9b
            goto L9e
        L9b:
            android.util.Log.e(r1, r0)
        L9e:
            r5 = 1
            goto Lb7
        La0:
            r9 = move-exception
            goto Lc7
        La2:
            r9 = move-exception
            r10 = r11
            goto Lc7
        La5:
            r10 = r11
        La6:
            android.util.Log.e(r1, r0)     // Catch: java.lang.Throwable -> La0
            if (r11 == 0) goto Lae
            r11.close()     // Catch: java.lang.Exception -> Lb4
        Lae:
            if (r10 == 0) goto Lb7
            r10.close()     // Catch: java.lang.Exception -> Lb4
            goto Lb7
        Lb4:
            android.util.Log.e(r1, r0)
        Lb7:
            boolean r10 = com.oplus.wallpaper.sdk.WallpaperSetter.DEBUG
            if (r10 == 0) goto Lc1
            java.lang.String r10 = "setKeyguardWallpaper isSucess  = "
            com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0.m(r10, r1, r5)
        Lc1:
            if (r5 == 0) goto Lc6
            r9.updateWallpaperName(r2, r13)
        Lc6:
            return
        Lc7:
            if (r11 == 0) goto Lcc
            r11.close()     // Catch: java.lang.Exception -> Ld2
        Lcc:
            if (r10 == 0) goto Ld5
            r10.close()     // Catch: java.lang.Exception -> Ld2
            goto Ld5
        Ld2:
            android.util.Log.e(r1, r0)
        Ld5:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.WallpaperSetter.setKeyguardWallpaper(android.content.Context, boolean, int, java.lang.String):void");
    }

    public void setKeyguardWallpaperRes(int i, boolean z) throws Throwable {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), i);
        this.mNeedRecycle = true;
        setKeyguardWallpaperBmp(bitmapDecodeResource, z, UNOFFICIAL_WALLPAPER);
        this.mNeedRecycle = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setWallpaperName(com.oplus.wallpaper.sdk.WallpaperSetter.WallpaperType r9, java.lang.String r10) {
        /*
            r8 = this;
            boolean r0 = com.oplus.wallpaper.sdk.WallpaperSetter.DEBUG
            java.lang.String r1 = "WS.WallpaperSetter"
            if (r0 == 0) goto L20
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "setWallpaperName. wallpaperType = "
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r3 = " , wallpaperName = "
            r2.append(r3)
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            android.util.Log.d(r1, r2)
        L20:
            boolean r2 = android.text.TextUtils.isEmpty(r10)
            java.lang.String r3 = "ignore_wallpaper"
            if (r2 == 0) goto L2f
            java.lang.String r10 = "setWallpaperName. wallpaperName is empty!"
            android.util.Log.w(r1, r10)
            r10 = r3
        L2f:
            java.lang.String r2 = ";"
            boolean r4 = r10.contains(r2)
            if (r4 == 0) goto L3e
            java.lang.String r10 = "setWallpaperName. wallpaperName contains ;!"
            android.util.Log.w(r1, r10)
            r10 = r3
        L3e:
            android.content.Context r8 = r8.mContext
            android.content.ContentResolver r8 = r8.getContentResolver()
            java.lang.String r4 = "current_wallpaper_name"
            java.lang.String r5 = android.provider.Settings.System.getString(r8, r4)
            if (r0 == 0) goto L52
            java.lang.String r6 = "setWallpaperName. currentSettingString = "
            androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0.m(r6, r5, r1)
        L52:
            if (r5 != 0) goto L58
            java.lang.String r3 = "default_wallpaper"
        L56:
            r5 = r3
            goto L69
        L58:
            java.lang.String[] r5 = r5.split(r2)
            if (r5 == 0) goto L56
            int r6 = r5.length
            r7 = 2
            if (r6 == r7) goto L63
            goto L56
        L63:
            r3 = 0
            r3 = r5[r3]
            r6 = 1
            r5 = r5[r6]
        L69:
            com.oplus.wallpaper.sdk.WallpaperSetter$WallpaperType r6 = com.oplus.wallpaper.sdk.WallpaperSetter.WallpaperType.DESKTOP
            if (r9 != r6) goto L6e
            goto L76
        L6e:
            com.oplus.wallpaper.sdk.WallpaperSetter$WallpaperType r5 = com.oplus.wallpaper.sdk.WallpaperSetter.WallpaperType.KEYGUARD
            if (r9 != r5) goto L75
            r5 = r10
            r10 = r3
            goto L76
        L75:
            r5 = r10
        L76:
            if (r0 == 0) goto L92
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "setWallpaperName. newDesktopWallpaper = "
            r9.<init>(r0)
            r9.append(r10)
            java.lang.String r0 = " , newKeyguardWallpaper = "
            r9.append(r0)
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r1, r9)
        L92:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r10)
            r9.append(r2)
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            android.provider.Settings.System.putString(r8, r4, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.WallpaperSetter.setWallpaperName(com.oplus.wallpaper.sdk.WallpaperSetter$WallpaperType, java.lang.String):void");
    }

    public void setKeyguardWallpaperBmp(Bitmap bitmap, boolean z, String str) throws Throwable {
        setKeyguardWallpaperBmp(bitmap, z, str, true);
    }

    public void setDeskWallpaper(Bitmap bitmap) throws IOException {
        try {
            if (this.mWallpaperManager != null) {
                Log.i(TAG, "setDeskWallpaper. bitmap = " + bitmap);
                this.mWallpaperManager.setBitmap(bitmap);
            }
        } catch (IOException unused) {
            Log.e(TAG, "setDeskWallpaper IOException");
        }
    }

    public void setKeyguardWallpaper(Context context, int i, boolean z) throws Throwable {
        this.mNeedRecycle = true;
        setKeyguardWallpaper(context, z, i, Settings.System.getString(this.mContext.getContentResolver(), "currentwallpaper"));
        this.mNeedRecycle = false;
    }

    public void setKeyguardWallpaper(int i, boolean z, String str) throws Throwable {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), i);
        this.mNeedRecycle = true;
        setKeyguardWallpaperBmp(bitmapDecodeResource, z, str);
        this.mNeedRecycle = false;
    }

    public void setKeyguardWallpaper(Bitmap bitmap, boolean z) throws Throwable {
        setKeyguardWallpaperBmp(bitmap, z, UNOFFICIAL_WALLPAPER);
    }

    public void setKeyguardWallpaper(Bitmap bitmap, boolean z, boolean z2) throws Throwable {
        setKeyguardWallpaperBmp(bitmap, z, UNOFFICIAL_WALLPAPER, z2);
    }

    public void setKeyguardWallpaper(int i, boolean z) throws Throwable {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), i);
        this.mNeedRecycle = true;
        setKeyguardWallpaperBmp(bitmapDecodeResource, z, UNOFFICIAL_WALLPAPER);
        this.mNeedRecycle = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r10v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setKeyguardWallpaper(android.content.Context r9, boolean r10, java.lang.String r11, java.lang.String r12) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "setKeyguardWallpaper Exception"
            java.lang.String r1 = "WS.WallpaperSetter"
            if (r9 != 0) goto Le
            java.lang.String r8 = "setKeyguardWallpaper wallpaperResContext = null"
            android.util.Log.w(r1, r8)
            return
        Le:
            android.content.Context r9 = r8.getKeyguardManagerContext()
            android.content.Context r2 = r8.mContext
            android.content.ContentResolver r2 = r2.getContentResolver()
            java.lang.String r3 = "festivel"
            r4 = 0
            int r2 = android.provider.Settings.System.getInt(r2, r3, r4)
            boolean r5 = com.oplus.wallpaper.sdk.WallpaperSetter.DEBUG
            if (r5 == 0) goto L47
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "setKeyguardWallpaper isFestivalDay = "
            r6.<init>(r7)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            android.util.Log.d(r1, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "setKeyguardWallpaper isFestival = "
            r6.<init>(r7)
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            android.util.Log.d(r1, r6)
        L47:
            if (r2 != 0) goto L4f
            if (r10 == 0) goto L56
            r8.backupWallpaperFile()
            goto L56
        L4f:
            if (r10 != 0) goto L56
            java.lang.String r2 = "keyguardwallpaper_backup.png"
            r8.deleteWallpaperFile(r2)
        L56:
            android.content.Context r2 = r8.mContext
            android.content.ContentResolver r2 = r2.getContentResolver()
            android.provider.Settings.System.putInt(r2, r3, r10)
            r10 = 0
            if (r9 == 0) goto L67
            java.io.File r2 = r9.getFilesDir()
            goto L68
        L67:
            r2 = r10
        L68:
            if (r5 == 0) goto L7c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "setKeyguardWallpaper file = "
            r3.<init>(r5)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r1, r3)
        L7c:
            if (r2 != 0) goto L7f
            return
        L7f:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            r2.<init>(r11)     // Catch: java.lang.Throwable -> L9d java.lang.Exception -> La0
            java.lang.String r11 = "keyguardwallpaper.png"
            java.io.FileOutputStream r10 = r9.openFileOutput(r11, r4)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La1
            com.oplus.wallpaper.sdk.Utils.copyFile(r2, r10)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La1
            if (r10 == 0) goto L92
            r10.close()     // Catch: java.lang.Exception -> L96
        L92:
            r2.close()     // Catch: java.lang.Exception -> L96
            goto L99
        L96:
            android.util.Log.e(r1, r0)
        L99:
            r4 = 1
            goto Lb2
        L9b:
            r8 = move-exception
            goto Lc2
        L9d:
            r8 = move-exception
            r2 = r10
            goto Lc2
        La0:
            r2 = r10
        La1:
            android.util.Log.e(r1, r0)     // Catch: java.lang.Throwable -> L9b
            if (r10 == 0) goto La9
            r10.close()     // Catch: java.lang.Exception -> Laf
        La9:
            if (r2 == 0) goto Lb2
            r2.close()     // Catch: java.lang.Exception -> Laf
            goto Lb2
        Laf:
            android.util.Log.e(r1, r0)
        Lb2:
            boolean r10 = com.oplus.wallpaper.sdk.WallpaperSetter.DEBUG
            if (r10 == 0) goto Lbc
            java.lang.String r10 = "setKeyguardWallpaper isSucess  = "
            com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0.m(r10, r1, r4)
        Lbc:
            if (r4 == 0) goto Lc1
            r8.updateWallpaperName(r9, r12)
        Lc1:
            return
        Lc2:
            if (r10 == 0) goto Lc7
            r10.close()     // Catch: java.lang.Exception -> Lcd
        Lc7:
            if (r2 == 0) goto Ld0
            r2.close()     // Catch: java.lang.Exception -> Lcd
            goto Ld0
        Lcd:
            android.util.Log.e(r1, r0)
        Ld0:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.WallpaperSetter.setKeyguardWallpaper(android.content.Context, boolean, java.lang.String, java.lang.String):void");
    }
}
