package com.oplus.systemui.subdisplay;

import android.app.ActivityOptions;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.ViewRootImpl;
import android.view.WindowManager;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.aod.aodclock.off.BaseRootLayout;
import com.oplus.systemui.subdisplay.aod.SubDisplayAodRootLayout;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSubDisplayUtils {
    public static final Companion Companion = new Companion();
    private static final String DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED = "android.hardware.display.category.ALL_INCLUDING_DISABLED";
    private static final String TAG = "SubDisplayUtils";
    private static volatile OplusSubDisplayUtils instance;
    public boolean isAdd;
    private final Context mContext;
    private Display mSecondaryDisplay;
    private WindowManager mWindowManager;
    private BaseRootLayout subDisplayAodRoot;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusSubDisplayUtils getInstance(Context context) {
            OplusSubDisplayUtils oplusSubDisplayUtils;
            OplusSubDisplayUtils oplusSubDisplayUtils2 = OplusSubDisplayUtils.instance;
            if (oplusSubDisplayUtils2 != null) {
                return oplusSubDisplayUtils2;
            }
            synchronized (this) {
                oplusSubDisplayUtils = OplusSubDisplayUtils.instance;
                if (oplusSubDisplayUtils == null) {
                    oplusSubDisplayUtils = new OplusSubDisplayUtils(context);
                    OplusSubDisplayUtils.instance = oplusSubDisplayUtils;
                }
            }
            return oplusSubDisplayUtils;
        }
    }

    public OplusSubDisplayUtils(Context context) {
        this.mContext = context;
    }

    public final boolean getBaseSubDisplayShow() {
        return getSupportSubDisplay() && DeviceStateController.getInstance().isFolding();
    }

    public final BaseRootLayout getInitSubDisplayAodRootView() {
        ViewRootImpl viewRootImpl;
        if (getSubDisplayContext() == null) {
            return null;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.subDisplayAodRoot = new SubDisplayAodRootLayout(getSubDisplayContext());
        layoutParams.setTitle(KeyguardRapidUnlockUtils.KEYGUARD_LAYER_NAME);
        layoutParams.type = 2038;
        layoutParams.format = -2;
        layoutParams.screenOrientation = 7;
        Context subDisplayContext = getSubDisplayContext();
        WindowManager windowManager = subDisplayContext != null ? (WindowManager) subDisplayContext.getSystemService(WindowManager.class) : null;
        this.mWindowManager = windowManager;
        if (windowManager != null) {
            windowManager.addView(this.subDisplayAodRoot, layoutParams);
        }
        BaseRootLayout baseRootLayout = this.subDisplayAodRoot;
        if (baseRootLayout != null) {
            baseRootLayout.removeCallbacks(baseRootLayout.mHideRunnable);
        }
        Context context = this.mContext;
        if (context != null) {
            int color = context.getColor(R.color.aod_clock_black);
            BaseRootLayout baseRootLayout2 = this.subDisplayAodRoot;
            if (baseRootLayout2 != null) {
                baseRootLayout2.setBackgroundColor(color);
            }
        }
        BaseRootLayout baseRootLayout3 = this.subDisplayAodRoot;
        if (baseRootLayout3 != null) {
            baseRootLayout3.setVisibility(0);
        }
        BaseRootLayout baseRootLayout4 = this.subDisplayAodRoot;
        if (baseRootLayout4 != null && (viewRootImpl = baseRootLayout4.getViewRootImpl()) != null) {
            viewRootImpl.setReportNextDraw(false, "subaod");
        }
        synchronized (this) {
            this.isAdd = true;
        }
        return this.subDisplayAodRoot;
    }

    public final Display getSecondaryDisplay() {
        Display display = this.mSecondaryDisplay;
        if (display != null) {
            return display;
        }
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display2 = displayManager.getDisplay(0);
        Iterator it = ArrayIteratorKt.iterator(displayManager.getDisplays(DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED));
        while (it.hasNext()) {
            Display display3 = (Display) it.next();
            if (display3.getDisplayId() != 0 && display3.getType() == display2.getType()) {
                this.mSecondaryDisplay = display3;
                return display3;
            }
        }
        return null;
    }

    public final int getSecondaryDisplayHeight(float f) {
        int i = (int) (720.0f * f);
        if (getSecondaryDisplay() == null) {
            return i;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display secondaryDisplay = getSecondaryDisplay();
        if (secondaryDisplay != null) {
            secondaryDisplay.getRealMetrics(displayMetrics);
        }
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("displayMetrics.heightPixels:", displayMetrics.heightPixels, displayMetrics.widthPixels, " displayMetrics.widthPixels:", TAG);
        int i2 = displayMetrics.heightPixels;
        int i3 = displayMetrics.widthPixels;
        return i2 < i3 ? i3 : i2;
    }

    public final int getSecondaryDisplayId() {
        Display secondaryDisplay = getSecondaryDisplay();
        if (secondaryDisplay != null) {
            return secondaryDisplay.getDisplayId();
        }
        return 0;
    }

    public final DisplayInfo getSecondaryDisplayInfo(DisplayInfo displayInfo) {
        Display secondaryDisplay = getSecondaryDisplay();
        if (secondaryDisplay != null) {
            secondaryDisplay.getDisplayInfo(displayInfo);
        }
        return displayInfo;
    }

    public final Integer getSecondaryDisplayState() {
        Display secondaryDisplay = getSecondaryDisplay();
        if (secondaryDisplay != null) {
            return Integer.valueOf(secondaryDisplay.getState());
        }
        return null;
    }

    public final int getSecondaryDisplayWidth(float f) {
        int i = (int) (360.0f * f);
        if (getSecondaryDisplay() == null) {
            return i;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display secondaryDisplay = getSecondaryDisplay();
        if (secondaryDisplay != null) {
            secondaryDisplay.getRealMetrics(displayMetrics);
        }
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("displayMetrics.heightPixels:", displayMetrics.heightPixels, displayMetrics.widthPixels, " displayMetrics.widthPixels:", TAG);
        return displayMetrics.widthPixels;
    }

    public final BaseRootLayout getSubDisplayAodRoot() {
        return this.subDisplayAodRoot;
    }

    public final Context getSubDisplayContext() {
        Display secondaryDisplay;
        Context contextCreateDisplayContext;
        if (this.mContext == null || (secondaryDisplay = getSecondaryDisplay()) == null || (contextCreateDisplayContext = this.mContext.createDisplayContext(secondaryDisplay)) == null) {
            return null;
        }
        return contextCreateDisplayContext.createWindowContext(2038, null);
    }

    public final boolean getSubDisplayShow() {
        return getSupportSubDisplay() && DeviceStateController.getInstance().isFolding();
    }

    public final boolean getSupportSubDisplay() {
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isFoldDevice() && FeatureOption.isFoldRemapDisabled();
    }

    public final void removeRootWindow() {
        BaseRootLayout baseRootLayout = this.subDisplayAodRoot;
        if (baseRootLayout == null || !this.isAdd) {
            return;
        }
        WindowManager windowManager = this.mWindowManager;
        if (windowManager != null) {
            windowManager.removeViewImmediate(baseRootLayout);
        }
        synchronized (this) {
            this.isAdd = false;
        }
    }

    public final void setLaunchDisplayIdIfNeeded(ActivityOptions activityOptions) {
        if (getSupportSubDisplay()) {
            activityOptions.setLaunchDisplayId(0);
        }
    }
}
