package com.oplus.systemui.keyguard.wallpaper.pictorial.factory;

import android.content.IntentFilter;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.keyguard.wallpaper.pictorial.observer.FingerprintTipsBackgroundChange;
import com.oplus.systemui.keyguard.wallpaper.pictorial.observer.PictorialScreenConfigChange;
import com.oplus.systemui.keyguard.wallpaper.pictorial.observer.RmPicBroadcastReceiver;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class RmPictorialFactory extends PictorialFactory {
    public FingerprintTipsBackgroundChange mFingerprintTipsBackgroundChange;
    public boolean mHasRegisterReceiver;
    public final RmPicBroadcastReceiver mPicBroadcastReceiver;
    public final PictorialScreenConfigChange mPictorialScreenConfigChange;
    public final ScreenLifecycle mScreenLifecycle;

    public RmPictorialFactory() {
        this.mHasRegisterReceiver = false;
        RmPicBroadcastReceiver rmPicBroadcastReceiver = new RmPicBroadcastReceiver();
        this.mPicBroadcastReceiver = rmPicBroadcastReceiver;
        if (!this.mHasRegisterReceiver) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_DATA_CLEARED");
            intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter.addDataScheme("package");
            ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).registerReceiver(rmPicBroadcastReceiver, intentFilter, null, null, 4, "oplus.permission.OPLUS_COMPONENT_SAFE");
            this.mHasRegisterReceiver = true;
            KgdLogUtil.i("RmPictorialFactory", "onReceive initTbEventObserver");
        }
        if (this.mPictorialScreenConfigChange == null) {
            this.mPictorialScreenConfigChange = new PictorialScreenConfigChange();
        }
        ScreenLifecycle screenLifecycle = (ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class);
        this.mScreenLifecycle = screenLifecycle;
        screenLifecycle.addObserver(this.mPictorialScreenConfigChange);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public void destory() {
        PictorialBottomViewHelper pictorialBottomViewHelper = getPictorialBottomViewHelper();
        if (pictorialBottomViewHelper != null) {
            pictorialBottomViewHelper.destory();
        }
        RmPicBroadcastReceiver rmPicBroadcastReceiver = this.mPicBroadcastReceiver;
        if (rmPicBroadcastReceiver != null && this.mHasRegisterReceiver) {
            ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).unregisterReceiver(rmPicBroadcastReceiver);
            this.mHasRegisterReceiver = false;
            KgdLogUtil.i("RmPictorialFactory", "onReceive destory");
        }
        if (this.mFingerprintTipsBackgroundChange != null) {
            KgdLogUtil.i("RmPictorialFactory", "removeKeyguardTipsCallback");
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().removeKeyguardTipsCallback(this.mFingerprintTipsBackgroundChange);
        }
        PictorialScreenConfigChange pictorialScreenConfigChange = this.mPictorialScreenConfigChange;
        if (pictorialScreenConfigChange != null) {
            KgdLogUtil.i("RmPictorialFactory", "mPictorialScreenConfigChange destroy");
            this.mScreenLifecycle.removeObserver(pictorialScreenConfigChange);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final void registerFingerprintTipsShowCallback() {
        if (this.mFingerprintTipsBackgroundChange == null) {
            this.mFingerprintTipsBackgroundChange = new FingerprintTipsBackgroundChange();
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().registerKeyguardTipsCallback(this.mFingerprintTipsBackgroundChange);
        }
    }
}
