package com.oplus.systemui.keyguard.clockstyle;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertCard;
import com.oplus.systemui.statusbar.notification.helper.DndAlertHelper;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardClockSizeChangeWrapper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardClockSizeChangeWrapper";
    private final Function1 clockSizeChangeFunction;
    private final Context context;
    private ClockSize currentClockSize = ClockSize.SMALL;
    private final Lazy defaultKeyguardInSettingsObserver;
    private final Lazy dndAlertHelper;
    private final Handler handler;
    private final KeyguardStyleClockControllerImpl keyguardStyleClockController;
    private final Lazy keyguardViewMediator;
    private final Lazy oneShotAnimState;
    public boolean suppressSmallSizeDeliver;
    public boolean tmpUpdateClockSizeImmediate;
    public boolean useLauncherClockSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public KeyguardClockSizeChangeWrapper(Context context, KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Lazy lazy, Lazy lazy2, Lazy lazy3, Function1 function1, Lazy lazy4) {
        this.context = context;
        this.keyguardStyleClockController = keyguardStyleClockControllerImpl;
        this.keyguardViewMediator = lazy;
        this.dndAlertHelper = lazy2;
        this.defaultKeyguardInSettingsObserver = lazy3;
        this.clockSizeChangeFunction = function1;
        this.oneShotAnimState = lazy4;
        final Looper mainLooper = Looper.getMainLooper();
        Handler handler = new Handler(mainLooper) { // from class: com.oplus.systemui.keyguard.clockstyle.KeyguardClockSizeChangeWrapper$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                KeyguardClockSizeChangeWrapper keyguardClockSizeChangeWrapper = this.this$0;
                if (i == 1) {
                    keyguardClockSizeChangeWrapper.invokeClockSizeChangeFunction();
                } else {
                    if (i != 2) {
                        return;
                    }
                    keyguardClockSizeChangeWrapper.setTmpUpdateClockSizeImmediate(false);
                }
            }
        };
        this.handler = handler;
        handler.sendEmptyMessage(1);
    }

    public final ClockSize getCurrentClockSize() {
        return this.currentClockSize;
    }

    public final int getLauncherClockSize() {
        return 0;
    }

    public final boolean getUseLauncherClockSize() {
        return this.useLauncherClockSize;
    }

    public final void invokeClockSizeChangeFunction() {
        int iPluginClockSize = pluginClockSize(this.useLauncherClockSize);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", KeyguardSettingProvider$$ExternalSyntheticOutline0.m("invokeClockSizeChangeFunction: clockSize=", iPluginClockSize != 0 ? iPluginClockSize != 1 ? iPluginClockSize != 2 ? "UNKNOWN" : "IMMERSED" : "BIG" : FlashlightLiveAlertCard.SIZE_SMALL, " suppressSmallSizeDeliver=", this.suppressSmallSizeDeliver, "KeyguardClockSizeChangeWrapper-->"));
        }
        this.clockSizeChangeFunction.invoke(Integer.valueOf(iPluginClockSize));
    }

    public final int pluginClockSize(boolean z) {
        int clockSize = ((OneShotAnimState) this.oneShotAnimState.get()).getLauncherClockStatusData().getClockSize();
        if (z && clockSize != -1) {
            return clockSize;
        }
        if (!((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard) {
            return 2;
        }
        ClockSize clockSize2 = this.currentClockSize;
        if (clockSize2 == ClockSize.LARGE) {
            return 1;
        }
        if (clockSize2 == ClockSize.IMMERSED) {
            return 2;
        }
        return (clockSize2 == ClockSize.SMALL && this.suppressSmallSizeDeliver) ? 1 : 0;
    }

    public final void setClockSize(ClockSize clockSize, boolean z, boolean z2) {
        ClockSize clockSize2;
        int realUiState = this.keyguardStyleClockController.getRealUiState();
        boolean z3 = false;
        boolean z4 = realUiState == 5;
        boolean z5 = realUiState == 4;
        boolean z6 = ((DndAlertHelper) this.dndAlertHelper.get()).getZenMode() == 1;
        boolean z7 = AodData.getInstance(this.context).mAodIsInShow;
        boolean z8 = z4 && !z7 && z6 && clockSize == ClockSize.LARGE;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            ClockSize clockSize3 = this.currentClockSize;
            StringBuilder sb = new StringBuilder("setClockSize: clockSize=");
            sb.append(clockSize);
            sb.append(", currentClockSize=");
            sb.append(clockSize3);
            sb.append(", isNormalAod=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isPanoramicAod=", ", isAodIsInShow=", sb, z5, z4);
            PromptIconState$$ExternalSyntheticOutline0.m(realUiState, ", realUiState=", ", isZenMode=", sb, z7);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", blockStateHandle=", ", isStable=", sb, z6, z8);
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", notifyPlugin=", "KeyguardClockSizeChangeWrapper-->", sb, z, z2));
        }
        if (z8) {
            if (this.handler.hasMessages(1)) {
                this.handler.removeMessages(1);
                return;
            }
            return;
        }
        ClockSize clockSize4 = this.currentClockSize;
        boolean z9 = z7 && z4 && (clockSize != clockSize4) && (clockSize == (clockSize2 = ClockSize.IMMERSED) || clockSize4 == clockSize2);
        if (!z && this.keyguardStyleClockController.isFullyAwake && ((KeyguardViewMediator) this.keyguardViewMediator.get()).isShowingAndNotOccluded() && !this.tmpUpdateClockSizeImmediate) {
            z3 = true;
        }
        this.currentClockSize = clockSize;
        if (z9) {
            AODDisplayUtil.getInstance(this.context).requestScreenState(1, 1000, "ClockSizeChange");
        }
        Handler handler = this.handler;
        if (!z2) {
            handler.removeMessages(1);
            return;
        }
        if (z3) {
            handler.removeMessages(1);
            this.handler.sendEmptyMessageDelayed(1, 100L);
        } else if (!handler.hasMessages(1)) {
            invokeClockSizeChangeFunction();
        } else {
            this.handler.removeMessages(1);
            invokeClockSizeChangeFunction();
        }
    }

    public final void setTmpUpdateClockSizeImmediate(boolean z) {
        if (this.tmpUpdateClockSizeImmediate != z) {
            this.tmpUpdateClockSizeImmediate = z;
            if (this.handler.hasMessages(2)) {
                this.handler.removeMessages(2);
            }
            setClockSize(this.currentClockSize, true, true);
            if (z) {
                this.handler.sendEmptyMessageDelayed(2, 200L);
            }
        }
    }

    public final void setClockSize(OplusKeyguardClockViewModel.ClockSizeState clockSizeState, boolean z) {
        this.suppressSmallSizeDeliver = clockSizeState.getSuppressSmallSizeDeliver();
        setClockSize(clockSizeState.getClockSize(), clockSizeState.isStable, z);
    }
}
