package com.android.keyguard;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.ViewGroup;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ViewController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardMessageAreaController extends ViewController {
    public ConfigurationController mConfigurationController;
    public AnonymousClass2 mConfigurationListener;
    public KeyguardUpdateMonitorCallback mInfoCallback;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public Pair mMessageBiometricSource;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardMessageAreaController$1, reason: invalid class name */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardMessageAreaController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onFinishedGoingToSleep(int i) {
            ((KeyguardMessageArea) this.this$0.mView).setSelected(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedWakingUp() {
            ((KeyguardMessageArea) this.this$0.mView).setSelected(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardMessageAreaController$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ KeyguardMessageAreaController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            int statusBarHeight;
            KeyguardMessageArea keyguardMessageArea = (KeyguardMessageArea) this.this$0.mView;
            if (keyguardMessageArea.mContainer == null || keyguardMessageArea.mTopMargin == (statusBarHeight = SystemBarUtils.getStatusBarHeight(keyguardMessageArea.getContext()))) {
                return;
            }
            keyguardMessageArea.mTopMargin = statusBarHeight;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) keyguardMessageArea.mContainer.getLayoutParams();
            marginLayoutParams.topMargin = keyguardMessageArea.mTopMargin;
            keyguardMessageArea.mContainer.setLayoutParams(marginLayoutParams);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() throws Resources.NotFoundException {
            ((KeyguardMessageArea) this.this$0.mView).onDensityOrFontScaleChanged();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            ((KeyguardMessageArea) this.this$0.mView).onThemeChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public class Factory {
        public final ConfigurationController mConfigurationController;
        public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;

        public Factory(KeyguardUpdateMonitor keyguardUpdateMonitor, ConfigurationController configurationController) {
            this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
            this.mConfigurationController = configurationController;
        }

        public final KeyguardMessageAreaController create(KeyguardMessageArea keyguardMessageArea) {
            KeyguardMessageAreaController keyguardMessageAreaController = new KeyguardMessageAreaController(keyguardMessageArea);
            keyguardMessageAreaController.mMessageBiometricSource = null;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = keyguardMessageAreaController;
            VarHandle.storeStoreFence();
            keyguardMessageAreaController.mInfoCallback = anonymousClass1;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = keyguardMessageAreaController;
            VarHandle.storeStoreFence();
            keyguardMessageAreaController.mConfigurationListener = anonymousClass2;
            keyguardMessageAreaController.mKeyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
            keyguardMessageAreaController.mConfigurationController = this.mConfigurationController;
            VarHandle.storeStoreFence();
            return keyguardMessageAreaController;
        }
    }

    public CharSequence getMessage() {
        return ((KeyguardMessageArea) this.mView).getText();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        keyguardUpdateMonitor.registerCallback(this.mInfoCallback);
        ((KeyguardMessageArea) this.mView).setSelected(keyguardUpdateMonitor.mDeviceInteractive);
        ((KeyguardMessageArea) this.mView).onThemeChanged();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        this.mKeyguardUpdateMonitor.removeCallback(this.mInfoCallback);
    }

    public void setIsVisible(boolean z) {
        ((KeyguardMessageArea) this.mView).setIsVisible(z);
    }

    public final void setMessage(CharSequence charSequence, boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Pair pair = this.mMessageBiometricSource;
        if (pair != null && BiometricSourceType.FACE == null && pair.first == BiometricSourceType.FINGERPRINT && jUptimeMillis - ((Long) pair.second).longValue() < 3500) {
            Log.d("KeyguardMessageAreaController", "Skip showing face message \"" + ((Object) charSequence) + "\"");
            return;
        }
        this.mMessageBiometricSource = new Pair(null, Long.valueOf(jUptimeMillis));
        KeyguardMessageArea keyguardMessageArea = (KeyguardMessageArea) this.mView;
        if (keyguardMessageArea.mIsDisabled) {
            return;
        }
        keyguardMessageArea.setMessage(charSequence, z);
    }

    public void setNextMessageColor(ColorStateList colorStateList) {
        ((KeyguardMessageArea) this.mView).setNextMessageColor(colorStateList);
    }

    public final void setOplusBouncerMessage(int i, String str, boolean z) {
        ((KeyguardMessageArea) this.mView).setOplusBouncerMessage(i, str, z);
    }

    public void setMessage(CharSequence charSequence) {
        setMessage(charSequence, true);
    }

    public void setMessage(int i) {
        setMessage(i != 0 ? ((KeyguardMessageArea) this.mView).getResources().getString(i) : null);
    }
}
