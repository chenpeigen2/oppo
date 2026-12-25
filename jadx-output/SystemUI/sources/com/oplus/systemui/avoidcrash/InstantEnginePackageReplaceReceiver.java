package com.oplus.systemui.avoidcrash;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.avoidcrash.StyleWidgetRemoveCrashAvoid;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleWidgetUIControllerImpl$registerInstantEnginePackageReplaceReceiver$2;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class InstantEnginePackageReplaceReceiver extends BroadcastReceiver {
    public static final Companion Companion = new Companion();
    private static final String INSTANT_PLATFORM_PKG = "com.nearme.instant.platform";
    private static final String TAG = "InstantEnginePackageReplaceReceiver";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Uri data;
        String schemeSpecificPart;
        if (intent == null || (data = intent.getData()) == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null) {
            return;
        }
        if (!schemeSpecificPart.equals("com.nearme.instant.platform")) {
            schemeSpecificPart = null;
        }
        if (schemeSpecificPart != null) {
            StyleWidgetRemoveCrashAvoid.Companion companion = StyleWidgetRemoveCrashAvoid.Companion;
            if (companion.isStyleWidgetDisable(context)) {
                companion.setStyleWidgetDisableState(context, false);
                KeyguardStyleWidgetUIControllerImpl$registerInstantEnginePackageReplaceReceiver$2 keyguardStyleWidgetUIControllerImpl$registerInstantEnginePackageReplaceReceiver$2 = (KeyguardStyleWidgetUIControllerImpl$registerInstantEnginePackageReplaceReceiver$2) this;
                keyguardStyleWidgetUIControllerImpl$registerInstantEnginePackageReplaceReceiver$2.this$0.widgetPlugin.tryLoadWidgetPlugin("instant_platform_update");
                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = keyguardStyleWidgetUIControllerImpl$registerInstantEnginePackageReplaceReceiver$2.this$0.keyguardStyleClockController;
                if (keyguardStyleClockControllerImpl != null && keyguardStyleClockControllerImpl.isPluginLoaded) {
                    keyguardStyleClockControllerImpl.recordCurrentKeyguardClockStyleData();
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("received package:", schemeSpecificPart, " ACTION_PACKAGE_REPLACED, reset settings and reload style widget...", "InstantEnginePackageReplaceReceiver-->", "SystemUi--Common");
                }
            }
        }
    }
}
