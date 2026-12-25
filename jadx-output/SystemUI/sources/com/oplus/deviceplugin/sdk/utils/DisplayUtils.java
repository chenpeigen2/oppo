package com.oplus.deviceplugin.sdk.utils;

import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.entity.PanelStyle;
import com.oplus.wrapper.os.ServiceManager;
import com.oplus.wrapper.view.IWindowManager;
import com.oplus.zoom.common.ZoomParameterHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DisplayUtils {
    private static final String TAG = "DisplayUtils";
    public static final DisplayUtils INSTANCE = new DisplayUtils();
    private static final Lazy iWindowManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.deviceplugin.sdk.utils.DisplayUtils$iWindowManager$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return IWindowManager.Stub.asInterface(ServiceManager.getService("window"));
        }
    });

    public static final int getDefaultHeightDp(Context context) {
        int initialDisplayDensity = getInitialDisplayDensity(context);
        WindowMetrics currentWindowMetrics = ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics();
        int iWidth = currentWindowMetrics.getBounds().width();
        int iHeight = currentWindowMetrics.getBounds().height();
        if (iWidth < iHeight) {
            iWidth = iHeight;
        }
        PluginLog.INSTANCE.d(TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(iWidth, initialDisplayDensity, "heightPixels:", "; defaultDpi:"));
        return (iWidth * 160) / initialDisplayDensity;
    }

    public static final int getDevicePanelHeight(Context context) {
        Resources resources;
        int i;
        int defaultHeightDp = getDefaultHeightDp(context);
        PluginLog.INSTANCE.d(TAG, "defaultHeightDp:" + defaultHeightDp);
        if (!isFoldClose(context) ? defaultHeightDp >= 700 : defaultHeightDp >= 760) {
            resources = context.getResources();
            i = R.dimen.flat_panel_height;
        } else {
            resources = context.getResources();
            i = R.dimen.panel_height;
        }
        return resources.getDimensionPixelSize(i);
    }

    private final IWindowManager getIWindowManager() {
        return (IWindowManager) iWindowManager$delegate.getValue();
    }

    public static final int getInitialDisplayDensity(Context context) {
        try {
            return INSTANCE.getIWindowManager().getInitialDisplayDensity(0);
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, "getInitialDisplayDensity failed: " + e.getMessage());
            return context.getResources().getConfiguration().densityDpi;
        }
    }

    public static final PanelStyle getMediumFoldDevicePanelStyle(Context context) {
        int defaultHeightDp = getDefaultHeightDp(context);
        PluginLog.INSTANCE.d(TAG, "defaultHeightDp:" + defaultHeightDp);
        return (!isFoldClose(context) ? defaultHeightDp >= 700 : defaultHeightDp >= 760) ? PanelStyle.FLAT : PanelStyle.GENERIC;
    }

    public static final int getOplusInitialDisplayDensity(Context context) {
        try {
            int getInitDensity = SystemPropertiesUtils.INSTANCE.getGetInitDensity();
            return getInitDensity == 0 ? getInitialDisplayDensity(context) : getInitDensity;
        } catch (Exception unused) {
            return ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP;
        }
    }

    public static final boolean isFoldClose(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1) == 0;
    }

    public static final boolean isFoldOpen(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1) == 1;
    }

    public static final boolean isLandScape(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static final boolean isPortrait(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }

    public static final int lockDpi(float f, Context context, int i) {
        float f2 = context.getResources().getDisplayMetrics().density;
        return (int) ((i / (f2 * 160.0f)) * f * f2);
    }

    public static final int lockDpi(float f, Context context) {
        return lockDpi(f, context, getOplusInitialDisplayDensity(context));
    }
}
