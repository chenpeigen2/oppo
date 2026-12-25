package com.android.systemui.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Slog;
import android.view.OplusScreenDragUtil;
import com.android.wm.shell.fullscreen.FullscreenTaskOperations;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HeadsUpToZoomUtils {
    public static final String KEY_ZOOM_CURRENT_SPEED_Y = "key_zoom_current_speed_y";
    private static final String TAG = "HeadsUpToZoomUtils";
    public static final String TAG_HEADSUP_ZOOM = "headsup_zoom";
    public static boolean isOneHandedEnable;
    public static final HeadsUpToZoomUtils INSTANCE = new HeadsUpToZoomUtils();
    private static final String[] SMALL_REPLY_LIST = {"com.tencent.mm", "com.tencent.mobileqq", "com.android.mms", "com.tencent.wework", "cn.xuexi.android", "com.teamtalk.im", "com.alibaba.android.rimet", "com.immomo.momo", "com.ss.android.article.search", "com.taobao.qianniu", "com.dreamer.notificationtoolkit", "com.dreamer.notificationkit"};
    private static final Lazy isExpRegion$delegate = LazyKt__LazyJVMKt.lazy(new HeadsUpToZoomUtils$$ExternalSyntheticLambda0());

    public static final Bundle calculateFlexibleWindowBounds(Intent intent, Context context, int i) {
        if (intent == null) {
            Slog.e(TAG, "calculateFlexibleWindowBounds intent null");
            return null;
        }
        intent.putExtra("android.intent.extra.USER_ID", i);
        intent.putExtra(FullscreenTaskOperations.KEY_ZOOM_LAUNCH_FLAGS, 5);
        intent.putExtra("extra_window_mode", 100);
        intent.putExtra(FlexibleUtils.KEY_LAUNCH_TASK_SCENARIO, 1);
        Bundle bundleCalculateFlexibleWindowBounds = FlexibleWindowManager.getInstance().calculateFlexibleWindowBounds(intent, -2, context.getDisplayId());
        Slog.d(TAG, "calculateFlexibleWindowBounds isSupport:" + (bundleCalculateFlexibleWindowBounds != null && bundleCalculateFlexibleWindowBounds.getInt("androidx.flexible.ResizeMode", 0) == 4) + " finalRect:" + (bundleCalculateFlexibleWindowBounds != null ? (Rect) bundleCalculateFlexibleWindowBounds.getParcelable("androidx.flexible.LaunchBounds", Rect.class) : null) + " scale:" + (bundleCalculateFlexibleWindowBounds != null ? Float.valueOf(bundleCalculateFlexibleWindowBounds.getFloat(FlexibleUtils.KEY_LAUNCH_TASK_SCALE, 1.0f)) : null) + " radius:" + (bundleCalculateFlexibleWindowBounds != null ? Integer.valueOf(bundleCalculateFlexibleWindowBounds.getInt("androidx.activity.LaunchCornerRadius", 0)) : null) + " supportBundle:" + bundleCalculateFlexibleWindowBounds + " intent:" + intent);
        return bundleCalculateFlexibleWindowBounds;
    }

    public static final Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        Bitmap bitmapCreateBitmap = (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) ? Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static final Drawable getApplicationIcon(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationIcon(packageManager.getApplicationInfo(str, 0));
        } catch (PackageManager.NameNotFoundException unused) {
            Slog.e(TAG, "getApplicationIcon() NameNotFoundException packageName: " + str);
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            Slog.e(TAG, "getApplicationIcon() OutOfMemoryError packageName: " + str);
            return null;
        } catch (UnsupportedOperationException unused3) {
            Slog.e(TAG, "getApplicationIcon() UnsupportedOperationException packageName: " + str);
            return null;
        }
    }

    public static final boolean isZoomOneHandMode(Context context) {
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "HeadsUpToZoomUtils-->".concat("isOneHandedEnable:" + isOneHandedEnable));
            }
            if (OplusScreenDragUtil.isOffsetState()) {
                return true;
            }
            return isOneHandedEnable;
        } catch (RemoteException unused) {
            Slog.d(TAG, "isZoomOneHandMode wrong RemoteException");
            return false;
        } catch (SecurityException unused2) {
            Slog.d(TAG, "isZoomOneHandMode wrong SecurityException");
            return false;
        }
    }

    public final void setOneHandedEnable(boolean z) {
        isOneHandedEnable = z;
    }
}
