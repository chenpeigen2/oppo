package com.android.systemui.keyguard.domain.interactor;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyEvent;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.R;
import com.android.systemui.back.domain.interactor.BackActionInteractor;
import com.android.systemui.bouncer.ui.BouncerView;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$delegate$1;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyevent.domain.interactor.SysUIKeyEventHandler;
import com.android.systemui.media.controls.util.MediaSessionLegacyHelperWrapper;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardKeyEventInteractor {
    public static final Companion Companion = new Companion();
    public static final String TAG = "KeyguardKeyEventInteractor";
    private final BackActionInteractor backActionInteractor;
    private final Context context;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final OplusKeyguardKeyEventInteractorEx keyguardKeyEventInteractorEx;
    private final KeyguardMediaKeyInteractor keyguardMediaKeyInteractor;
    private final MediaSessionLegacyHelperWrapper mediaSessionLegacyHelperWrapper;
    private final PowerInteractor powerInteractor;
    private final ShadeController shadeController;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final StatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public KeyguardKeyEventInteractor(Context context, StatusBarStateController statusBarStateController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, ShadeController shadeController, MediaSessionLegacyHelperWrapper mediaSessionLegacyHelperWrapper, BackActionInteractor backActionInteractor, DeviceEntryInteractor deviceEntryInteractor, PowerInteractor powerInteractor, KeyguardMediaKeyInteractor keyguardMediaKeyInteractor, OplusKeyguardKeyEventInteractorEx oplusKeyguardKeyEventInteractorEx) {
        this.context = context;
        this.statusBarStateController = statusBarStateController;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.shadeController = shadeController;
        this.mediaSessionLegacyHelperWrapper = mediaSessionLegacyHelperWrapper;
        this.backActionInteractor = backActionInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.powerInteractor = powerInteractor;
        this.keyguardMediaKeyInteractor = keyguardMediaKeyInteractor;
        this.keyguardKeyEventInteractorEx = oplusKeyguardKeyEventInteractorEx;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) throws Resources.NotFoundException {
        int keyCode;
        if (this.statusBarStateController.isDozing() && ((keyCode = keyEvent.getKeyCode()) == 24 || keyCode == 25)) {
            this.mediaSessionLegacyHelperWrapper.getHelper(this.context).sendVolumeKeyEvent(keyEvent, Integer.MIN_VALUE, true);
            return true;
        }
        if (SysUIKeyEventHandler.Companion.handleAction(keyEvent)) {
            if (KeyEvent.isConfirmKey(keyEvent.getKeyCode()) && ((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).isAwake()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardKeyEventInteractor-->".concat("collapseShadeLockedOrShowPrimaryBouncer statusBarStateController.state=".concat(StatusBarState.toString(this.statusBarStateController.getState()))));
                }
                int state = this.statusBarStateController.getState();
                if (state == 1) {
                    this.statusBarKeyguardViewManager.showPrimaryBouncer("KeyguardKeyEventInteractor#collapseShadeLockedOrShowPrimaryBouncer", true);
                    return true;
                }
                if (state == 2) {
                    this.shadeController.animateCollapseShade(1.0f, 0, true, false);
                    return true;
                }
            } else if (keyEvent.getKeyCode() == 82 && ((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).isAwake() && this.statusBarStateController.getState() != 0) {
                BouncerView bouncerView = this.statusBarKeyguardViewManager.mPrimaryBouncerView;
                if (bouncerView.getDelegate() != null) {
                    boolean z = ((KeyguardSecurityContainer) ((KeyguardBouncerViewBinder$bind$delegate$1) bouncerView.getDelegate()).$securityContainerController.mView).getResources().getBoolean(R.bool.config_disableMenuKeyInLockScreen);
                    boolean zIsRunningInTestHarness = ActivityManager.isRunningInTestHarness();
                    boolean zExists = new File("/data/local/enable_menu_key").exists();
                    if (!z || zIsRunningInTestHarness || zExists) {
                        this.keyguardKeyEventInteractorEx.onMenuKeyUnlock();
                        this.statusBarKeyguardViewManager.dismissWithAction(new KeyguardKeyEventInteractor$dispatchMenuKeyEvent$1(), null, false, null);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        InputDevice device;
        if (keyEvent.getAction() == 0 && (device = keyEvent.getDevice()) != null && device.isFullKeyboard() && device.isExternal()) {
            ((PowerRepositoryImpl) this.powerInteractor.repository).userTouch();
        }
        if (keyEvent.getKeyCode() != 4 || this.statusBarStateController.getState() != 1) {
            return false;
        }
        BouncerView bouncerView = this.statusBarKeyguardViewManager.mPrimaryBouncerView;
        if (bouncerView.getDelegate() == null || ((KeyguardBouncerViewBinder$bind$delegate$1) bouncerView.getDelegate()).$securityContainerController.getCurrentSecurityMode() != KeyguardSecurityModel.SecurityMode.Password) {
            return false;
        }
        return this.backActionInteractor.onBackRequested();
    }

    public final boolean interceptMediaKey(KeyEvent keyEvent) {
        if (this.statusBarStateController.getState() != 1) {
            return false;
        }
        BouncerView bouncerView = this.statusBarKeyguardViewManager.mPrimaryBouncerView;
        return bouncerView.getDelegate() != null && ((KeyguardBouncerViewBinder$bind$delegate$1) bouncerView.getDelegate()).$securityContainerController.interceptMediaKey(keyEvent);
    }
}
