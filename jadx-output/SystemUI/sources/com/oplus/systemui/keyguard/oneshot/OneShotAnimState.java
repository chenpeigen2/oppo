package com.oplus.systemui.keyguard.oneshot;

import android.os.SystemProperties;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.launcher.flag.OplusLauncherFlag;
import com.oplus.systemui.keyguard.oneshot.data.ClockStatusData;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplus.systemui.statusbar.observer.PowerSavingModeObserver;
import dagger.Lazy;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OneShotAnimState {
    private final MutableStateFlow _oneShotState;
    public final int animLevelOverride;
    private final Lazy defaultKeyguardInSettingsObserverLazy;
    public boolean isFaceBouncerClockFade;
    private final ClockStatusData keyguardClockStatusData;
    private final KeyguardPlugin keyguardPlugin;
    private final ClockStatusData launcherClockStatusData;
    private final Lazy oneShotObserverLazy;
    private final StateFlow oneShotStateFlow;
    public volatile int platformGaussianLevel;
    private final SelectedUserInteractor selectedUserInteractor;

    public OneShotAnimState(SelectedUserInteractor selectedUserInteractor, KeyguardPlugin keyguardPlugin, Lazy lazy, Lazy lazy2) {
        this.selectedUserInteractor = selectedUserInteractor;
        this.keyguardPlugin = keyguardPlugin;
        this.defaultKeyguardInSettingsObserverLazy = lazy;
        this.oneShotObserverLazy = lazy2;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(OneShotState.IDLE);
        this._oneShotState = MutableStateFlow;
        this.oneShotStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.platformGaussianLevel = -1;
        this.animLevelOverride = SystemProperties.getInt("persist.sys.oplus.anim_level", -1);
        this.keyguardClockStatusData = new ClockStatusData(ClockStatusData.Source.KEYGUARD);
        this.launcherClockStatusData = new ClockStatusData(ClockStatusData.Source.LAUNCHER);
    }

    public final ClockStatusData getKeyguardClockStatusData() {
        return this.keyguardClockStatusData;
    }

    public final ClockStatusData getLauncherClockStatusData() {
        return this.launcherClockStatusData;
    }

    public final OneShotState getOneShotState() {
        return (OneShotState) this._oneShotState.getValue();
    }

    public final StateFlow getOneShotStateFlow() {
        return this.oneShotStateFlow;
    }

    public final int getPlatformGaussianLevel() {
        return this.platformGaussianLevel;
    }

    public final boolean isDigitalClock() {
        String displayedPackageName = this.keyguardPlugin.getStyleDescriptor().getDisplayedPackageName();
        if (displayedPackageName == null) {
            displayedPackageName = "";
        }
        return displayedPackageName.equals("com.oplus.keyguard.clock.digital");
    }

    public final boolean isInOneShotAnimScene() {
        return getOneShotState().isAnimScene();
    }

    public final boolean isOneShotEnabled() {
        if (!OplusLauncherFlag.isOneShotEnabled() || KeyguardUtils.Companion.getCLASSIC_ANIM_LEVEL() != -1) {
            return false;
        }
        int i = this.animLevelOverride;
        if (i != -1) {
            if (i > 2) {
                return false;
            }
        } else if (this.platformGaussianLevel < 2) {
            return false;
        }
        if (this.selectedUserInteractor.getSelectedUserId() != 0 || PowerSavingModeObserver.Companion.getInstance().batterySavingMode || !isDigitalClock() || !((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserverLazy.get()).isDefaultKeyguard) {
            return false;
        }
        OneShotObserver oneShotObserver = (OneShotObserver) this.oneShotObserverLazy.get();
        if (this.selectedUserInteractor.getSelectedUserId() == 0) {
            return (oneShotObserver.isPictorialAutoPlayOn && oneShotObserver.disableOneShotForPictorial) ? false : true;
        }
        oneShotObserver.getClass();
        return false;
    }

    public final boolean isStaleUnlockEnd(Integer num) {
        return getOneShotState() == OneShotState.LOCK_ANIM_KEYGUARD && num != null && num.intValue() == 1;
    }

    public final boolean isUnlockOrInterruptScene() {
        OneShotState oneShotState = getOneShotState();
        oneShotState.getClass();
        return oneShotState == OneShotState.UNLOCK_ANIM_KEYGUARD || oneShotState == OneShotState.LOCK_ANIM_KEYGUARD;
    }

    public final void setFaceBouncerClockFade(boolean z) {
        this.isFaceBouncerClockFade = z;
    }

    public final void setOneShotState(OneShotState oneShotState) {
        if (this._oneShotState.getValue() == oneShotState) {
            return;
        }
        this._oneShotState.setValue(oneShotState);
    }

    public final void setPlatformGaussianLevel(int i) {
        this.platformGaussianLevel = i;
    }
}
