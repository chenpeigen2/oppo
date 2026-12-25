package com.oplus.systemui.keyguard.clockstyle;

import android.os.Handler;
import android.view.View;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardStyleClockControllerImpl$screenObserver$1 implements ScreenLifecycle.Observer {
    public KeyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1 hidePluginTask;
    public boolean isScreenOn;
    public boolean pluginVisible;
    public KeyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1 showPluginTask;
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    /* renamed from: $r8$lambda$TIysncDRbXW_CU6SpMweL19-xO0, reason: not valid java name */
    public static Unit m10242$r8$lambda$TIysncDRbXW_CU6SpMweL19xO0(KeyguardStyleClockControllerImpl$screenObserver$1 keyguardStyleClockControllerImpl$screenObserver$1) {
        View keyguardViewRoot;
        if (keyguardStyleClockControllerImpl$screenObserver$1.isScreenOn && (keyguardViewRoot = keyguardStyleClockControllerImpl$screenObserver$1.getKeyguardViewRoot()) != null && keyguardViewRoot.getVisibility() != 0) {
            keyguardStyleClockControllerImpl$screenObserver$1.changePluginVisibility(20L, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getKeyguardViewRoot() {
        return this.this$0.keyguardPlugin.getView(0);
    }

    public final void changePluginVisibility(long j, boolean z) {
        Boolean boolValueOf;
        KeyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1 keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1 = this.showPluginTask;
        KeyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1 keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$12 = this.hidePluginTask;
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        Handler handler = keyguardStyleClockControllerImpl.mainHandler;
        if (z) {
            handler.removeCallbacks(keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$12);
        } else {
            handler.removeCallbacks(keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1);
        }
        View keyguardViewRoot = getKeyguardViewRoot();
        if (keyguardViewRoot != null) {
            if (z == (keyguardViewRoot.getVisibility() == 0)) {
                return;
            }
        }
        View keyguardViewRoot2 = getKeyguardViewRoot();
        if (keyguardViewRoot2 != null) {
            boolValueOf = Boolean.valueOf(keyguardViewRoot2.getVisibility() == 0);
        } else {
            boolValueOf = null;
        }
        KgdLogUtil.i("KeyguardStyleClockController", "changePluginVisibility:" + z + "==" + boolValueOf + " " + j);
        if (j == 0) {
            if (z) {
                keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1.run();
                return;
            } else {
                keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$12.run();
                return;
            }
        }
        if (z) {
            keyguardStyleClockControllerImpl.mainHandler.postDelayed(keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1, j);
        } else {
            keyguardStyleClockControllerImpl.mainHandler.postDelayed(keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$12, j);
        }
    }

    public final boolean dynamicMixColorMightFlicker() {
        FeatureOption.INSTANCE.getClass();
        boolean z = FeatureOption.isDragonfly() && this.this$0.pendingUnfoldScreenOn;
        if (z) {
            this.this$0.pendingUnfoldScreenOn = false;
        }
        AodData aodData = AodData.getInstance(this.this$0.context);
        int i = this.this$0.lastAodStyleType;
        return (!(i == 1 || i == 2) || ((aodData.mAodOptionsMgr.isCurrentAodSwitchEnable() && aodData.mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(this.this$0.context)) || z)) && this.this$0.lastDynamicMixColorState;
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        this.isScreenOn = false;
        this.this$0.pendingUnfoldScreenOn = false;
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        this.isScreenOn = true;
        if (dynamicMixColorMightFlicker() || !this.pluginVisible) {
            KeyguardStyleClockControllerImpl.Companion.getClass();
            FeatureOption.INSTANCE.getClass();
            changePluginVisibility(FeatureOption.isDragonfly() ? 700L : 400L, true);
            this.pluginVisible = true;
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOff() {
        this.isScreenOn = false;
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        this.isScreenOn = true;
        if (dynamicMixColorMightFlicker()) {
            this.pluginVisible = false;
            changePluginVisibility(0L, false);
        }
    }
}
