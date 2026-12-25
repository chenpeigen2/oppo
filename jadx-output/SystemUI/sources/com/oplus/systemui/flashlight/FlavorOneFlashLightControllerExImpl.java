package com.oplus.systemui.flashlight;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.ViewGroup;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.OplusFlashLightControllerEx;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import com.oplus.systemui.flashlight.colortemerature.OplusColorTemperatureController;
import com.oplus.systemui.flashlight.nightlight.OplusNightLightController;
import com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlavorOneFlashLightControllerExImpl extends OplusFlashLightControllerEx implements OplusColorTemperatureController.ColorTemperatureCallBack, OplusNightLightController.OplusNightLightCallBack {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FlavorOneFlashLightControllerExImpl";
    private final ActivityStarter activityStarter;
    private final OplusColorTemperatureController colorTemperatureController;
    private final Context context;
    public int memoryFlashLightLevel;
    private final OplusNightLightController nightLightController;
    private final Runnable resetRunnable;
    private OplusQSFlashlightDetailView secondaryView;
    public boolean secondaryViewShowed;
    private final UserFileManager userFileManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static Unit $r8$lambda$YjAN5kg7_DBZL0xvbFyMm_pkcMs(FlavorOneFlashLightControllerExImpl flavorOneFlashLightControllerExImpl, int i) {
        OplusQSFlashlightDetailView oplusQSFlashlightDetailView = flavorOneFlashLightControllerExImpl.secondaryView;
        if (oplusQSFlashlightDetailView != null) {
            oplusQSFlashlightDetailView.updateLiteEffectColorTemperature(i);
        }
        return Unit.INSTANCE;
    }

    public FlavorOneFlashLightControllerExImpl(Context context, ActivityStarter activityStarter, UserTracker userTracker, UserFileManager userFileManager) {
        super(context, activityStarter);
        this.context = context;
        this.activityStarter = activityStarter;
        this.userTracker = userTracker;
        this.userFileManager = userFileManager;
        this.colorTemperatureController = new OplusColorTemperatureController(context, this);
        this.nightLightController = new OplusNightLightController(context, this);
        FlavorOneFlashLightControllerExImpl$resetRunnable$1 flavorOneFlashLightControllerExImpl$resetRunnable$1 = new FlavorOneFlashLightControllerExImpl$resetRunnable$1(0);
        flavorOneFlashLightControllerExImpl$resetRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.resetRunnable = flavorOneFlashLightControllerExImpl$resetRunnable$1;
    }

    private final boolean getUserAction() {
        return this.memoryFlashLightLevel != 0 || this.colorTemperatureController.getSeekBarDragged();
    }

    private final void setFlashlightColorTemperature(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            FlashlightController flashLightContrller = getFlashLightContrller();
            boolean nightLightOpen = this.nightLightController.getNightLightOpen();
            StringBuilder sb = new StringBuilder("flashLightContrller:");
            sb.append(flashLightContrller);
            sb.append(" value:");
            sb.append(i);
            sb.append(" nightlight state:");
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("FlavorOneFlashLightControllerExImpl-->", "SystemUi--QuickSettings", sb, nightLightOpen);
        }
        FlashlightController flashLightContrller2 = getFlashLightContrller();
        if (flashLightContrller2 != null) {
            flashLightContrller2.setFlashlightColorTemperature(i);
        }
    }

    @Override // com.android.systemui.qs.OplusFlashLightControllerEx
    public final void collectQsFlashlightStatusEvent(int i, boolean z) {
        FlashlightStatisticUtil.collectQsFlashlightStatusEvent(this.context, i, z);
    }

    @Override // com.android.systemui.qs.OplusFlashLightControllerEx
    public int getColorTemperatureColor() {
        return this.colorTemperatureController.getColorTemperatureColor();
    }

    @Override // com.android.systemui.qs.OplusFlashLightControllerEx, com.oplus.systemui.flashlight.colortemerature.OplusColorTemperatureController.ColorTemperatureCallBack
    public boolean getNightLightOpened() {
        return this.nightLightController.getNightLightOpen();
    }

    public final void onColorTemperatureChanged(int i, boolean z) {
        FlashlightController flashLightContrller = getFlashLightContrller();
        if (flashLightContrller != null) {
            if (((FlashlightControllerImpl) flashLightContrller).isEnabled()) {
                setFlashlightColorTemperature(i);
            }
            if (z) {
                this.nightLightController.isNightLightOpen = false;
                FlashlightController flashLightContrller2 = getFlashLightContrller();
                if (flashLightContrller2 != null) {
                    ((FlashlightControllerImpl) flashLightContrller2).notifyNightLightStateChanged(false);
                }
            }
        }
    }

    @Override // com.android.systemui.qs.OplusFlashLightControllerEx
    public final void onFlashlightLevelChanged(int i) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isThreeFlashSupport()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                KeyguardService$$ExternalSyntheticOutline0.m(i, "onFlashlightLevelChanged:", "FlavorOneFlashLightControllerExImpl-->", "SystemUi--QuickSettings");
            }
            if (i == 0) {
                resetDelayed(false);
            }
            Handler mainThreadHandler = this.context.getMainThreadHandler();
            FlavorOneFlashLightControllerExImpl$resetRunnable$1 flavorOneFlashLightControllerExImpl$resetRunnable$1 = new FlavorOneFlashLightControllerExImpl$resetRunnable$1(1);
            flavorOneFlashLightControllerExImpl$resetRunnable$1.this$0 = this;
            VarHandle.storeStoreFence();
            mainThreadHandler.post(flavorOneFlashLightControllerExImpl$resetRunnable$1);
        }
    }

    public final void onNightStateChanged(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onNightStateChanged:", "  user action:", "FlavorOneFlashLightControllerExImpl-->", z, getUserAction()));
        }
        FlashlightController flashLightContrller = getFlashLightContrller();
        if (flashLightContrller != null) {
            ((FlashlightControllerImpl) flashLightContrller).setFlashlight(true, true);
        }
        if (z) {
            this.resetRunnable.run();
            this.context.getMainThreadHandler().removeCallbacks(this.resetRunnable);
            this.memoryFlashLightLevel = 1;
            this.colorTemperatureController.onNightLightOpened(true);
            setFlashlightColorTemperature(this.colorTemperatureController.getNightLightColorTemperatureAfterOffset() + 1);
            FlashlightStatisticUtil.collectNightLightOpenedEvent(this.context, "1");
        } else {
            setFlashLightInternal();
        }
        FlashlightController flashLightContrller2 = getFlashLightContrller();
        if (flashLightContrller2 != null) {
            ((FlashlightControllerImpl) flashLightContrller2).notifyNightLightStateChanged(z);
        }
    }

    @Override // com.android.systemui.qs.OplusFlashLightControllerEx
    public final void onSecondaryViewDismissed() {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isThreeFlashSupport()) {
            this.colorTemperatureController.setLiteEffectColorTemperatureListener(null);
            this.secondaryViewShowed = false;
            this.secondaryView = null;
            this.colorTemperatureController.destroy();
        }
    }

    @Override // com.android.systemui.qs.OplusFlashLightControllerEx
    public void onSecondaryViewShowed(ViewGroup viewGroup) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isThreeFlashSupport() && viewGroup != null) {
            this.secondaryViewShowed = true;
            if (viewGroup instanceof OplusQSFlashlightDetailView) {
                this.secondaryView = (OplusQSFlashlightDetailView) viewGroup;
            }
            this.colorTemperatureController.init(viewGroup);
            OplusColorTemperatureController oplusColorTemperatureController = this.colorTemperatureController;
            FlavorOneFlashLightControllerExImpl$$ExternalSyntheticLambda0 flavorOneFlashLightControllerExImpl$$ExternalSyntheticLambda0 = new FlavorOneFlashLightControllerExImpl$$ExternalSyntheticLambda0();
            flavorOneFlashLightControllerExImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            oplusColorTemperatureController.setLiteEffectColorTemperatureListener(flavorOneFlashLightControllerExImpl$$ExternalSyntheticLambda0);
            OplusQSFlashlightDetailView oplusQSFlashlightDetailView = this.secondaryView;
            if (oplusQSFlashlightDetailView != null) {
                oplusQSFlashlightDetailView.updateLiteEffectColorTemperature(this.colorTemperatureController.getMemoryColorTemperature());
            }
        }
    }

    public final void resetDelayed(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("send reset delay message:", "FlavorOneFlashLightControllerExImpl-->", "SystemUi--QuickSettings", z);
        }
        if (z) {
            this.context.getMainThreadHandler().removeCallbacks(this.resetRunnable);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "FlavorOneFlashLightControllerExImpl-->send reset delay message");
        }
        this.context.getMainThreadHandler().removeCallbacks(this.resetRunnable);
        this.context.getMainThreadHandler().postDelayed(this.resetRunnable, 300000L);
    }

    @Override // com.android.systemui.qs.OplusFlashLightControllerEx
    public void setFlashLightEnabled(boolean z) {
        if (getFlashLightContrller() != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                int i = this.memoryFlashLightLevel;
                Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" seekBarDragged:", "FlavorOneFlashLightControllerExImpl-->", OplusLockIconView$$ExternalSyntheticOutline0.m("setFlashLightEnabled: enabled:", i, " memoryFlashLightLevel:", " secondaryViewShowed:", z), this.secondaryViewShowed, this.colorTemperatureController.getSeekBarDragged()));
            }
            if (z) {
                if (this.nightLightController.getNightLightOpen()) {
                    this.memoryFlashLightLevel = 2;
                    this.colorTemperatureController.onNightLightOpened(false);
                    this.nightLightController.isNightLightOpen = false;
                }
                if (this.secondaryViewShowed || !this.nightLightController.isNightLightEnabled()) {
                    FlashlightController flashLightContrller = getFlashLightContrller();
                    if (flashLightContrller != null) {
                        ((FlashlightControllerImpl) flashLightContrller).setFlashlight(true, true);
                    }
                    setFlashLightInternal();
                } else {
                    this.nightLightController.checkingNightLightOpen();
                }
            } else {
                FlashlightController flashLightContrller2 = getFlashLightContrller();
                if (flashLightContrller2 != null) {
                    ((FlashlightControllerImpl) flashLightContrller2).setFlashlight(false, true);
                }
            }
            resetDelayed(z);
        }
    }

    public final void setFlashLightInternal() {
        if (getFlashLightContrller() != null) {
            if (!getUserAction()) {
                setFlashlightColorTemperature(this.colorTemperatureController.getDefaultColorTemperatureAfterOffset() + 2);
            } else {
                setFlashlightColorTemperature(this.colorTemperatureController.getMemoryColorTemperatureAfterOffset() + this.memoryFlashLightLevel);
            }
        }
    }

    @Override // com.android.systemui.qs.OplusFlashLightControllerEx
    public void setFlashLightLevel(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            FlashlightController flashLightContrller = getFlashLightContrller();
            Boolean boolValueOf = flashLightContrller != null ? Boolean.valueOf(((FlashlightControllerImpl) flashLightContrller).isEnabled()) : null;
            int i2 = this.memoryFlashLightLevel;
            boolean nightLightOpen = this.nightLightController.getNightLightOpen();
            int memoryColorTemperatureAfterOffset = this.colorTemperatureController.getMemoryColorTemperatureAfterOffset();
            StringBuilder sb = new StringBuilder("setFlashLightLevel: ");
            sb.append(i);
            sb.append(" flashlight enabled:");
            sb.append(boolValueOf);
            sb.append("  memoryLevel:");
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i2, "  nightlight enabled:", "  memoryColorTemperature:", sb, nightLightOpen);
            MobileInputLogger$$ExternalSyntheticOutline0.m(memoryColorTemperatureAfterOffset, "FlavorOneFlashLightControllerExImpl-->", "SystemUi--QuickSettings", sb);
        }
        if (getFlashLightContrller() != null) {
            setFlashlightColorTemperature(this.colorTemperatureController.getMemoryColorTemperatureAfterOffset() + i);
            this.memoryFlashLightLevel = i;
            this.nightLightController.isNightLightOpen = false;
            FlashlightController flashLightContrller2 = getFlashLightContrller();
            if (flashLightContrller2 != null) {
                ((FlashlightControllerImpl) flashLightContrller2).notifyNightLightStateChanged(false);
            }
        }
    }
}
