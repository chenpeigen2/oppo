package com.oplus.systemui.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.SystemProperties;
import android.view.View;
import android.view.Window;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScreenUtils {
    public static final ScreenUtils INSTANCE = new ScreenUtils();
    private static final String PERSIST_SYS_DISPLAY_DENSITY = "persist.sys.display.density";
    private static final String TAG = "ScreenUtils";

    public static final int dip2px(Context context, float f) {
        return (int) (dip2pxFloat(context, f) + 0.5f);
    }

    public static final float dip2pxFloat(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().density;
    }

    public static final float getFixedDisplayDensity() {
        return getFixedDisplayDensityDpi() / 160.0f;
    }

    public static final int getFixedDisplayDensityDpi() {
        KeyguardUtils.Companion.getClass();
        return KeyguardUtils.Companion.getInitialDisplayDensity(false);
    }

    public static final int getStatusBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static final float getVariableDisplayDensity() {
        int variableDisplayDensityDpi = getVariableDisplayDensityDpi();
        if (variableDisplayDensityDpi == -1) {
            variableDisplayDensityDpi = getFixedDisplayDensityDpi();
        }
        return variableDisplayDensityDpi / 160.0f;
    }

    public static final int getVariableDisplayDensityDpi() {
        return SystemProperties.getInt(PERSIST_SYS_DISPLAY_DENSITY, -1);
    }

    public static final void initCommonBaseWindow(Activity activity) {
        Window window = activity.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.getDecorView().setSystemUiVisibility(1280);
        window.setStatusBarColor(0);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
    }

    public static final int px2dip(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final void setDefaultDisplay(Context context) {
        if (context.equals(context.getApplicationContext())) {
            LogUtil.w$default(LogUtil.TAG_COMMON, TAG, "setDefaultDisplay forbidden, applicationContext can not fixed.......", null, 8);
            return;
        }
        Configuration configuration = context.getResources().getConfiguration();
        int fixedDisplayDensityDpi = getFixedDisplayDensityDpi();
        if (fixedDisplayDensityDpi != -1) {
            configuration.densityDpi = fixedDisplayDensityDpi;
            context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
        }
    }
}
