package com.oplus.systemui.keyguard.helper;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Debug;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.Trace;
import android.util.Size;
import android.view.Display;
import android.view.IWindowManager;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.view.WindowMetrics;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScreenSizeHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ScreenSizeHelper";
    private static volatile ScreenSizeHelper instance;
    private Point baseDisplaySizePoint;
    private final Context ctx;
    private final DisplayManager displayManager;
    private IWindowManager iWindowManager;
    private WindowManager windowManager;
    public int stableScreenWidth = -1;
    public int stableScreenHeight = -1;
    private Size screenSize = new Size(0, 0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ScreenSizeHelper getInstance(Context context) {
            ScreenSizeHelper screenSizeHelper;
            ScreenSizeHelper screenSizeHelper2 = ScreenSizeHelper.instance;
            if (screenSizeHelper2 != null) {
                return screenSizeHelper2;
            }
            synchronized (ScreenSizeHelper.class) {
                screenSizeHelper = ScreenSizeHelper.instance;
                if (screenSizeHelper == null) {
                    screenSizeHelper = new ScreenSizeHelper(context);
                    ScreenSizeHelper.instance = screenSizeHelper;
                }
            }
            return screenSizeHelper;
        }
    }

    public ScreenSizeHelper(Context context) {
        this.ctx = context;
        Object systemService = context.getSystemService("display");
        this.displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        Object systemService2 = context.getSystemService("window");
        this.windowManager = systemService2 instanceof WindowManager ? (WindowManager) systemService2 : null;
        this.iWindowManager = WindowManagerGlobal.getWindowManagerService();
    }

    public static final ScreenSizeHelper getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final int getBaseDisplayDensity() {
        try {
            IWindowManager iWindowManager = this.iWindowManager;
            return iWindowManager != null ? iWindowManager.getBaseDisplayDensity(0) : ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP;
        } catch (RemoteException e) {
            KgdLogUtil.e(TAG, "getBaseDisplayWidthSize: " + e.getMessage(), e);
            return ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP;
        }
    }

    public final int getBaseDisplayHeightSize() {
        Point point = this.baseDisplaySizePoint;
        if (point != null) {
            return point.y;
        }
        Point baseDisplaySizePoint = getBaseDisplaySizePoint();
        if (baseDisplaySizePoint != null) {
            return baseDisplaySizePoint.y;
        }
        return -1;
    }

    public final Point getBaseDisplaySizePoint() {
        Point point = new Point(-1, -1);
        try {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isScreenResolutionSwitchSupport()) {
                IWindowManager.Stub.asInterface(ServiceManager.getService("window")).getBaseDisplaySize(this.ctx.getDisplayId(), point);
            } else {
                Display.Mode mode = this.ctx.getDisplay().getMode();
                point.x = mode.getPhysicalWidth();
                point.y = mode.getPhysicalHeight();
            }
            this.baseDisplaySizePoint = point;
            Integer numValueOf = Integer.valueOf(point.x);
            Point point2 = this.baseDisplaySizePoint;
            KgdLogUtil.i(TAG, "getBaseDisplaySizePoint; x: " + numValueOf + ", y: " + (point2 != null ? Integer.valueOf(point2.y) : null));
            return point;
        } catch (RemoteException e) {
            KgdLogUtil.e(TAG, "getBaseDisplaySizePoint: " + e.getMessage(), e);
            return point;
        }
    }

    public final int getBaseDisplayWidthSize() {
        Point point = this.baseDisplaySizePoint;
        if (point != null) {
            return point.x;
        }
        Point baseDisplaySizePoint = getBaseDisplaySizePoint();
        if (baseDisplaySizePoint != null) {
            return baseDisplaySizePoint.x;
        }
        return -1;
    }

    public final Context getCtx() {
        return this.ctx;
    }

    public final float getDisplayChangeProportion(Context context) {
        return getBaseDisplayWidthSize() / getStableDisplayWidthSize(context);
    }

    public final Rect getScreenRect(Context context) {
        Rect rect;
        WindowMetrics currentWindowMetrics;
        Trace.traceBegin(8L, "getScreenRect");
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isSupportWmSizeResolutionSwitch()) {
            KgdLogUtil.i(TAG, "isSupportWmSizeResolutionSwitch = true");
            WindowManager windowManager = this.windowManager;
            Rect bounds = (windowManager == null || (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) == null) ? null : currentWindowMetrics.getBounds();
            rect = new Rect(0, 0, bounds != null ? bounds.width() : -1, bounds != null ? bounds.height() : -1);
        } else {
            rect = new Rect(0, 0, context.getDisplay().getMode().getPhysicalWidth(), context.getDisplay().getMode().getPhysicalHeight());
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        int rotation = context.getDisplay().getRotation();
        String caller = Debug.getCaller();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getScreenRect: ", iWidth, iHeight, SurfaceAnimValueHolder.PROPERTY_X, ", rotation: ");
        sbM.append(rotation);
        sbM.append(", stack: ");
        sbM.append(caller);
        KgdLogUtil.i(TAG, sbM.toString());
        Trace.traceEnd(8L);
        return rect;
    }

    public final Size getScreenSize() {
        return this.screenSize;
    }

    public final int getStableDisplayDensity() {
        return KeyguardUtils.Companion.getInitialDisplayDensity();
    }

    public final int getStableDisplayHeightSize(Context context) {
        int i = this.stableScreenHeight;
        if (i > 0) {
            return i;
        }
        updateStableDisplayHeightSize(context);
        return this.stableScreenHeight;
    }

    public final int getStableDisplayWidthSize(Context context) {
        int i = this.stableScreenWidth;
        if (i > 0) {
            return i;
        }
        updateStableDisplayWidthSize(context);
        return this.stableScreenWidth;
    }

    public final boolean isTablet(Context context) {
        Rect screenRect = getScreenRect(context);
        return ((float) Math.min(screenRect.width(), screenRect.height())) / (((float) context.getResources().getConfiguration().densityDpi) / 160.0f) >= 550.0f;
    }

    public final void setScreenSize(Size size) {
        this.screenSize = size;
    }

    public final void updateScreenSize(Context context) {
        Display display;
        Point point = new Point();
        DisplayManager displayManager = this.displayManager;
        if (displayManager != null && (display = displayManager.getDisplay(context.getDisplayId())) != null) {
            display.getRealSize(point);
        }
        setScreenSize(new Size(point.x, point.y));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateStableDisplayHeightSize(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.String r0 = "ScreenSizeHelper"
            if (r5 == 0) goto L2f
            android.content.res.Resources r1 = r5.getResources()
            r2 = 17695081(0x10e0169, float:2.6082293E-38)
            int r1 = r1.getInteger(r2)     // Catch: java.lang.Throwable -> L17
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L15
            kotlin.Result.m10817constructorimpl(r2)     // Catch: java.lang.Throwable -> L15
            goto L20
        L15:
            r2 = move-exception
            goto L19
        L17:
            r2 = move-exception
            r1 = -1
        L19:
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            kotlin.Result.m10817constructorimpl(r2)
        L20:
            if (r1 <= 0) goto L2a
            java.lang.String r5 = " StableDisplayHeightSize = config_stableDeviceDisplayHeight: "
            com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r1, r5, r0)
            r4.stableScreenHeight = r1
            return
        L2a:
            java.lang.String r1 = " can't get config_stableDeviceDisplayHeight resource"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r1)
        L2f:
            android.hardware.display.DisplayManager r1 = r4.displayManager
            if (r1 != 0) goto L39
            java.lang.String r4 = "displayManager == null, StableDisplayHeightSize: -1"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r4)
            return
        L39:
            android.graphics.Point r1 = r1.getStableDisplaySize()
            com.oplusos.systemui.common.feature.FeatureOption r2 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r2.getClass()
            boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.isFoldDevice()
            if (r2 == 0) goto L66
            android.view.DisplayInfo r2 = new android.view.DisplayInfo
            r2.<init>()
            if (r5 == 0) goto L57
            java.lang.String r3 = "window"
            java.lang.Object r5 = r5.getSystemService(r3)
            goto L58
        L57:
            r5 = 0
        L58:
            android.view.WindowManager r5 = (android.view.WindowManager) r5
            android.view.Display r5 = r5.getDefaultDisplay()
            r5.getDisplayInfo(r2)
            int r5 = r2.getNaturalHeight()
            goto L68
        L66:
            int r5 = r1.y
        L68:
            r4.stableScreenHeight = r5
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "StableDisplayHeightSize = displayManager.stableDisplaySize: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.helper.ScreenSizeHelper.updateStableDisplayHeightSize(android.content.Context):void");
    }

    public final void updateStableDisplaySize(Context context) {
        updateStableDisplayWidthSize(context);
        updateStableDisplayHeightSize(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateStableDisplayWidthSize(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.String r0 = "ScreenSizeHelper"
            if (r5 == 0) goto L2f
            android.content.res.Resources r1 = r5.getResources()
            r2 = 17695082(0x10e016a, float:2.6082295E-38)
            int r1 = r1.getInteger(r2)     // Catch: java.lang.Throwable -> L17
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L15
            kotlin.Result.m10817constructorimpl(r2)     // Catch: java.lang.Throwable -> L15
            goto L20
        L15:
            r2 = move-exception
            goto L19
        L17:
            r2 = move-exception
            r1 = -1
        L19:
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            kotlin.Result.m10817constructorimpl(r2)
        L20:
            if (r1 <= 0) goto L2a
            java.lang.String r5 = " StableDisplayWidthSize = config_stableDeviceDisplayWidth: "
            com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r1, r5, r0)
            r4.stableScreenWidth = r1
            return
        L2a:
            java.lang.String r1 = " can't get config_stableDeviceDisplayWidth resource"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r1)
        L2f:
            android.hardware.display.DisplayManager r1 = r4.displayManager
            if (r1 != 0) goto L39
            java.lang.String r4 = "displayManager == null, StableDisplayWidthSize: -1"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r4)
            return
        L39:
            android.graphics.Point r1 = r1.getStableDisplaySize()
            com.oplusos.systemui.common.feature.FeatureOption r2 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r2.getClass()
            boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.isFoldDevice()
            if (r2 == 0) goto L66
            android.view.DisplayInfo r2 = new android.view.DisplayInfo
            r2.<init>()
            if (r5 == 0) goto L57
            java.lang.String r3 = "window"
            java.lang.Object r5 = r5.getSystemService(r3)
            goto L58
        L57:
            r5 = 0
        L58:
            android.view.WindowManager r5 = (android.view.WindowManager) r5
            android.view.Display r5 = r5.getDefaultDisplay()
            r5.getDisplayInfo(r2)
            int r5 = r2.getNaturalWidth()
            goto L68
        L66:
            int r5 = r1.x
        L68:
            r4.stableScreenWidth = r5
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "StableDisplayWidthSize = displayManager.stableDisplaySize: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.helper.ScreenSizeHelper.updateStableDisplayWidthSize(android.content.Context):void");
    }
}
