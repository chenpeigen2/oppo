package com.oplus.wallpaper.sdk;

import android.app.WallpaperManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.oplus.multiuser.OplusMultiUserManager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
class Utils {
    protected static final int ANDROID_N = 24;
    protected static final int ANDROID_O = 27;
    protected static final int ANDROID_R = 30;
    private static final String CLASS_BUILD = "Y29tLmNvbG9yLm9zLkNvbG9yQnVpbGQ=";
    private static final String CLASS_SYSTEM_PROPERTIES_NATIVE = "Y29tLmhleXRhcC5jb21wYXQub3MuU3lzdGVtUHJvcGVydGllc05hdGl2ZQ==";
    protected static final boolean DEBUG = LogUtils.DEBUG;
    protected static final String HEAD_TAG = "WS.";
    private static final String METHOD_GET_BIGBALL_DIR_S = "getMyBigballDirectory";
    private static final String METHOD_GET_OS_VERSION = "Z2V0Q29sb3JPU1ZFUlNJT04=";
    protected static final int OplusOS_11_3 = 22;
    protected static final int OplusOS_12_1 = 24;
    private static final String TAG = "WS.Utils";

    public static void copyFile(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[32768];
        int i = inputStream.read(bArr);
        if (DEBUG) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "copyFile start amt = ", TAG);
        }
        if (i <= 0) {
            Log.w(TAG, "copyFile not process because no files");
        }
        while (i > 0) {
            fileOutputStream.write(bArr, 0, i);
            i = inputStream.read(bArr);
        }
        if (DEBUG) {
            Log.d(TAG, "copyFile amt end");
        }
    }

    public static String decodeBase64(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new String(Base64.decode(str, 0));
        } catch (Exception e) {
            LogUtils.debugE(TAG, "decodeBase64 e" + e);
            return null;
        }
    }

    public static Bitmap generateCroppedBmp(Context context, Bitmap bitmap, int i) {
        int desiredMinimumWidth;
        int desiredMinimumHeight;
        if (bitmap == null) {
            Log.d(TAG, "generateCroppedBmp return bmp = null");
            return null;
        }
        if (i != 1 && i != 2) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "generateCroppedBmp,which wallpaper is not available. which = ", TAG);
            return bitmap;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        bitmap.setDensity(displayMetrics.noncompatDensityDpi);
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(context);
        if (wallpaperManager != null) {
            desiredMinimumWidth = wallpaperManager.getDesiredMinimumWidth();
            desiredMinimumHeight = wallpaperManager.getDesiredMinimumHeight();
        } else {
            desiredMinimumWidth = 0;
            desiredMinimumHeight = 0;
        }
        if (desiredMinimumHeight > 0) {
            if (DEBUG) {
                Log.i(TAG, "generateCroppedBmp desiredMinimumWidth = " + desiredMinimumWidth + " ,desiredMinimumHeight = " + desiredMinimumHeight);
            }
            iMax = desiredMinimumHeight;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (i != 2) {
            if ((height < iMax ? iMax / height : 1.0f) * width > iMin) {
                iMin *= 2;
            }
        }
        if (iMin > 0 && iMax > 0 && (bitmap.getWidth() != iMin || bitmap.getHeight() != iMax)) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("generateCroppedBmp desiredWidth = ", iMin, iMax, " desiredHeight = ", " bmWidth = ");
            sbM.append(width);
            sbM.append(" bmHeight = ");
            sbM.append(height);
            Log.d(TAG, sbM.toString());
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMax, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.setDensity(displayMetrics.noncompatDensityDpi);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Rect rect = new Rect();
                rect.right = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                rect.bottom = height2;
                int i2 = rect.right;
                int i3 = iMin - i2;
                int i4 = iMax - height2;
                if (i3 > 0 || i4 > 0) {
                    float f = iMin / i2;
                    float f2 = iMax / height2;
                    if (f <= f2) {
                        f = f2;
                    }
                    int i5 = (int) (i2 * f);
                    rect.right = i5;
                    int i6 = (int) (height2 * f);
                    rect.bottom = i6;
                    i3 = iMin - i5;
                    i4 = iMax - i6;
                }
                rect.offset(i3 / 2, i4 / 2);
                Paint paint = new Paint();
                paint.setFilterBitmap(true);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
                canvas.setBitmap(null);
                return bitmapCreateBitmap;
            } catch (Exception e) {
                Log.w(TAG, "generateCroppedBmp Can't generate default bitmap", e);
            }
        }
        return bitmap;
    }

    public static File getBigBallDirectory() {
        LogUtils.debugD(TAG, "VersionCode = " + getOSVersionCode());
        if (isAboveOS121()) {
            return invokeEnvironmentGetMethod(METHOD_GET_BIGBALL_DIR_S);
        }
        return null;
    }

    public static String getBigBallDirectoryPath() {
        File bigBallDirectory = getBigBallDirectory();
        return bigBallDirectory != null ? bigBallDirectory.getAbsolutePath() : "";
    }

    public static int getOSVersionCode() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("com.oplus.os.OplusBuild");
            Class[] clsArr = new Class[0];
            return ((Integer) cls.getDeclaredMethod("getOplusOSVERSION", null).invoke(cls, null)).intValue();
        } catch (Exception e) {
            LogUtils.debugE(TAG, "getOSVersionCode failed. error = " + e.getMessage());
            return 0;
        }
    }

    public static Context getRemoteContext(Context context, String str) {
        try {
            return context.createPackageContext(str, 3);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "getRemoteContext NameNotFoundException = " + e);
            if (!DEBUG) {
                return null;
            }
            e.printStackTrace();
            return null;
        }
    }

    public static int getRemoteDimensionRes(Context context, String str) {
        if (context == null) {
            return -1;
        }
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str, "dimen", context.getPackageName());
        if (DEBUG) {
            Log.d(TAG, "getRemoteDimensionRes, resName = " + str + ", resID = " + identifier);
        }
        if (identifier != 0) {
            return (int) resources.getDimension(identifier);
        }
        return -1;
    }

    public static int getRemoteIntegerRes(Context context, String str) {
        if (context == null) {
            return -1;
        }
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str, "integer", context.getPackageName());
        if (DEBUG) {
            Log.d(TAG, "getRemoteIntegerRes, resName = " + str + ", resID = " + identifier);
        }
        if (identifier != 0) {
            return resources.getInteger(identifier);
        }
        return -1;
    }

    public static int getSystemIntSettings(Context context, String str, int i) {
        try {
            return Settings.System.getInt(context.getContentResolver(), str);
        } catch (Settings.SettingNotFoundException unused) {
            return i;
        }
    }

    public static String getSystemPropties(String str) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Method declaredMethod = cls.getDeclaredMethod("get", String.class);
            return declaredMethod != null ? (String) declaredMethod.invoke(cls, str) : "";
        } catch (Exception e) {
            try {
                Class<?> cls2 = Class.forName(decodeBase64(CLASS_SYSTEM_PROPERTIES_NATIVE));
                Method declaredMethod2 = cls2.getDeclaredMethod("get", String.class);
                return declaredMethod2 != null ? (String) declaredMethod2.invoke(cls2, str) : "";
            } catch (Exception unused) {
                Log.e(TAG, "getSystemPropties SystemPropertiesNative e" + e);
                e.printStackTrace();
                return "";
            }
        }
    }

    public static File invokeEnvironmentGetMethod(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LogUtils.debugD(TAG, "methodName:" + str);
        try {
            Class[] clsArr = new Class[0];
            Method method = Environment.class.getMethod(str, null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            if (objInvoke instanceof File) {
                LogUtils.debugD(TAG, "result path:" + ((File) objInvoke).getAbsolutePath());
                return (File) objInvoke;
            }
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("invokeEnvironmentGetMethod: e = ", TAG, e);
        }
        return null;
    }

    public static boolean isAboveOS113() {
        return getOSVersionCode() >= 22;
    }

    public static boolean isAboveOS121() {
        return getOSVersionCode() >= 24;
    }

    public static boolean isMultiSystem(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return OplusMultiUserManager.getInstance().isMultiSystemUserId(context.getUserId());
        } catch (Throwable th) {
            Log.e(TAG, "isMultiSystem: error " + th);
            return false;
        }
    }

    public static void putSystemIntSettings(Context context, String str, int i) {
        Settings.System.putInt(context.getContentResolver(), str, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f A[PHI: r8
  0x004f: PHI (r8v9 'e' java.lang.Exception) = (r8v8 'e' java.lang.Exception), (r8v14 'e' java.lang.Exception) binds: [B:35:0x007d, B:22:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readFile(java.lang.String r8) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "readFile finally colse catch exception = "
            java.lang.String r1 = "WS.Utils"
            java.io.File r2 = new java.io.File
            r2.<init>(r8)
            boolean r8 = r2.exists()
            r3 = 0
            if (r8 == 0) goto L97
            long r4 = r2.length()
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L1c
            goto L97
        L1c:
            long r4 = r2.length()
            int r8 = (int) r4
            java.lang.StringBuffer r4 = new java.lang.StringBuffer
            r4.<init>()
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L55
            byte[] r8 = new byte[r8]     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
        L2d:
            int r2 = r5.read(r8)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            r3 = -1
            if (r2 == r3) goto L43
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            r4.append(r2)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L40
            goto L2d
        L3d:
            r8 = move-exception
            r3 = r5
            goto L85
        L40:
            r8 = move-exception
            r3 = r5
            goto L56
        L43:
            r5.close()     // Catch: java.lang.Exception -> L47
            goto L80
        L47:
            r8 = move-exception
            com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m(r0, r1, r8)
            boolean r0 = com.oplus.wallpaper.sdk.Utils.DEBUG
            if (r0 == 0) goto L80
        L4f:
            r8.printStackTrace()
            goto L80
        L53:
            r8 = move-exception
            goto L85
        L55:
            r8 = move-exception
        L56:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L53
            r2.<init>()     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = "readFile catch exception = "
            r2.append(r5)     // Catch: java.lang.Throwable -> L53
            r2.append(r8)     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L53
            android.util.Log.e(r1, r2)     // Catch: java.lang.Throwable -> L53
            boolean r2 = com.oplus.wallpaper.sdk.Utils.DEBUG     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L71
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L53
        L71:
            if (r3 == 0) goto L80
            r3.close()     // Catch: java.lang.Exception -> L77
            goto L80
        L77:
            r8 = move-exception
            com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m(r0, r1, r8)
            boolean r0 = com.oplus.wallpaper.sdk.Utils.DEBUG
            if (r0 == 0) goto L80
            goto L4f
        L80:
            java.lang.String r8 = r4.toString()
            return r8
        L85:
            if (r3 == 0) goto L96
            r3.close()     // Catch: java.lang.Exception -> L8b
            goto L96
        L8b:
            r2 = move-exception
            com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m(r0, r1, r2)
            boolean r0 = com.oplus.wallpaper.sdk.Utils.DEBUG
            if (r0 == 0) goto L96
            r2.printStackTrace()
        L96:
            throw r8
        L97:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.Utils.readFile(java.lang.String):java.lang.String");
    }

    public static void writeFile(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(str2.getBytes("utf-8"));
            try {
                fileOutputStream.close();
            } catch (Exception e2) {
                e = e2;
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("writeFile finally catch Exception = ", TAG, e);
                if (!DEBUG) {
                    return;
                }
                e.printStackTrace();
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            Log.e(TAG, "writeFile catch Exception = " + e);
            if (DEBUG) {
                e.printStackTrace();
            }
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception e4) {
                    e = e4;
                    PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("writeFile finally catch Exception = ", TAG, e);
                    if (!DEBUG) {
                        return;
                    }
                    e.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception e5) {
                    PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("writeFile finally catch Exception = ", TAG, e5);
                    if (DEBUG) {
                        e5.printStackTrace();
                    }
                }
            }
            throw th;
        }
    }
}
