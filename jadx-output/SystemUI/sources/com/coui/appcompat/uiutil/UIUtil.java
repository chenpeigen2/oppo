package com.coui.appcompat.uiutil;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.view.OplusView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class UIUtil {
    public static int sCurrentAnimLevel = -1;

    public static float[] colorToFloats(int i) {
        return new float[]{((i >> 16) & 255) / 255.0f, ((i >> 8) & 255) / 255.0f, (i & 255) / 255.0f, ((i >> 24) & 255) / 255.0f};
    }

    public static boolean confirmLevelAnim(AnimLevel animLevel) {
        if (sCurrentAnimLevel == -1) {
            sCurrentAnimLevel = getAnimLevelVersion();
        }
        return sCurrentAnimLevel <= animLevel.getIntValue() && sCurrentAnimLevel != -1;
    }

    public static Activity contextToActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static int getAdjustmentPointerIndex(MotionEvent motionEvent, int i) {
        return Math.min(Math.max(0, i), motionEvent.getPointerCount() - 1);
    }

    public static int getAnimLevel() {
        if (sCurrentAnimLevel == -1) {
            sCurrentAnimLevel = getAnimLevelVersion();
        }
        return sCurrentAnimLevel;
    }

    public static int getAnimLevelVersion() {
        try {
            String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str.trim());
        } catch (Exception e) {
            COUILog.e("UIUtil", "getAnimLevelVersion e: " + e);
            return -1;
        }
    }

    public static final float getConvertedFraction(float f, float f2, float f3) {
        return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f, f3, f);
    }

    public static int getScreenHeightMetrics(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static Point getScreenSize(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        Point point = new Point();
        if (context != null && (windowManager = (WindowManager) context.getSystemService("window")) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealSize(point);
        }
        return point;
    }

    public static int getScreenWidthMetrics(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static boolean isInFreeFormModeWindowMode(Context context) {
        Activity activityContextToActivity = contextToActivity(context);
        return activityContextToActivity != null && COUIVersionUtil.checkOPlusViewSubSDK(34, 12) && FlexibleWindowManager.getInstance().getFlexibleWindowState(activityContextToActivity) == 1;
    }

    public static int px2dip(int i, Context context) {
        return Math.round(i / context.getResources().getDisplayMetrics().density);
    }

    public static void setViewClipExpandSize(View view, int i, int i2, int i3, int i4) {
        if (COUIVersionUtil.checkOPlusViewSubSDK(40, 2)) {
            try {
                OplusView.setClipExpandSize(view, i, i2, i3, i4);
            } catch (NoClassDefFoundError | NoSuchMethodError unused) {
            }
        }
    }

    public static void setViewShadowClippingEnabled(View view, boolean z) {
        if (COUIVersionUtil.checkOPlusViewSubSDK(40, 2)) {
            try {
                OplusView.setShadowClippingEnabled(view, z);
            } catch (NoClassDefFoundError | NoSuchMethodError unused) {
            }
        }
    }
}
