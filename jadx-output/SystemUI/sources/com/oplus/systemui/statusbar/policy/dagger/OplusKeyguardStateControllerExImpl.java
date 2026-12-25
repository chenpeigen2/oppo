package com.oplus.systemui.statusbar.policy.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplusos.systemui.common.feature.FeatureOption;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardStateControllerExImpl extends OplusKeyguardStateControllerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardStateContr";
    private final CopyOnWriteArrayList<OplusKeyguardStateControllerEx.Callback> callbacks;
    private final Context context;
    public boolean isPendingUnOccludeInSuperPowerSwitch;
    public boolean isUnlockAnimationRunning;
    public int keyguardFpSuppressionFlags;
    private final Lazy keyguardStateControllerImpl;
    public boolean mBlockAlphaFlag;
    public boolean mUnOccludeAnimation;
    private volatile Runnable markUnoccludeAnimRunningStateRunnable;
    private final Lazy oplusKeyguardViewMediatorExImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.policy.dagger.OplusKeyguardStateControllerExImpl$clickSuperPowerEnableFromModeTileWhileKgdShowing$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusKeyguardStateControllerExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.setPendingUnOccludeInSuperPowerSwitch(false);
        }
    }

    public OplusKeyguardStateControllerExImpl(Lazy lazy, Context context, Lazy lazy2) {
        super(context);
        this.oplusKeyguardViewMediatorExImpl = lazy;
        this.context = context;
        this.keyguardStateControllerImpl = lazy2;
        this.callbacks = new CopyOnWriteArrayList<>();
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public void addCallback(OplusKeyguardStateControllerEx.Callback callback) {
        if (this.callbacks.contains(callback)) {
            return;
        }
        this.callbacks.add(callback);
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public final void clearKeyguardFpSuppressionFlags(int i) {
        boolean zIsKeyguardFpSuppressed = isKeyguardFpSuppressed();
        this.keyguardFpSuppressionFlags = (~i) & this.keyguardFpSuppressionFlags;
        if (!zIsKeyguardFpSuppressed || isKeyguardFpSuppressed()) {
            return;
        }
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((OplusKeyguardStateControllerEx.Callback) it.next()).onKeyguardFpSuppressStateChanged(false);
        }
    }

    public final void clickSuperPowerEnableFromModeTileWhileKgdShowing() {
        if (!((KeyguardStateControllerImpl) this.keyguardStateControllerImpl.get()).mOccluded || !((KeyguardStateControllerImpl) this.keyguardStateControllerImpl.get()).mShowing) {
            this.isPendingUnOccludeInSuperPowerSwitch = false;
            return;
        }
        this.isPendingUnOccludeInSuperPowerSwitch = true;
        Handler mainThreadHandler = this.context.getMainThreadHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        mainThreadHandler.postDelayed(anonymousClass1, 1000L);
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public void dump(PrintWriter printWriter) {
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  keyguardFpSuppressionFlags: ", this.keyguardFpSuppressionFlags, printWriter);
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public final boolean isBlockAlphaFlag() {
        return this.mBlockAlphaFlag;
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public final boolean isDeviceInteractive() {
        KeyguardViewMediator keyguardViewMediator = ((OplusKeyguardViewMediatorExImpl) this.oplusKeyguardViewMediatorExImpl.get()).getKeyguardViewMediator();
        if (keyguardViewMediator != null) {
            return keyguardViewMediator.mDeviceInteractive;
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public final boolean isKeyguardFpSuppressed() {
        return this.keyguardFpSuppressionFlags != 0;
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public final boolean isKeyguardScreenRotationAllowed() {
        if (this.context.getResources().getBoolean(R.bool.oplus_config_enableLockScreenRotation)) {
            return true;
        }
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isTablet();
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public final boolean isUnOccludeAnimation() {
        return this.mUnOccludeAnimation;
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public final boolean isUnlockAnimationRunning() {
        return this.isUnlockAnimationRunning;
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public final void notifyKeyguardUnOccludeAnimation(boolean z) {
        this.mUnOccludeAnimation = z;
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public void removeCallback(OplusKeyguardStateControllerEx.Callback callback) {
        if (this.callbacks.contains(callback)) {
            this.callbacks.remove(callback);
        }
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public void setBlockAlphaFlag(boolean z) {
        this.mBlockAlphaFlag = z;
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public void setKeyguardFpSuppressionFlags(int i) {
        super.setKeyguardFpSuppressionFlags(i);
        boolean zIsKeyguardFpSuppressed = isKeyguardFpSuppressed();
        this.keyguardFpSuppressionFlags = i | this.keyguardFpSuppressionFlags;
        if (zIsKeyguardFpSuppressed || !isKeyguardFpSuppressed()) {
            return;
        }
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((OplusKeyguardStateControllerEx.Callback) it.next()).onKeyguardFpSuppressStateChanged(true);
        }
    }

    public final void setPendingUnOccludeInSuperPowerSwitch(boolean z) {
        this.isPendingUnOccludeInSuperPowerSwitch = z;
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx
    public void setUnlockAnimationRunning(boolean z) {
        this.isUnlockAnimationRunning = z;
    }
}
