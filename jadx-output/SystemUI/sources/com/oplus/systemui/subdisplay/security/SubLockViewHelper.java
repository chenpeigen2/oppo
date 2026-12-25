package com.oplus.systemui.subdisplay.security;

import com.oplus.anim.EffectiveAnimationView;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubLockViewHelper {
    public static final Companion Companion = new Companion();
    public static final String TAG = "SubLockViewHelper";
    public int lastState;
    private final EffectiveAnimationView lockLav;
    private final LockViewAnim lockViewAnim;
    private final Lazy mSubKeyguardStateCallback$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SubLockViewHelper(EffectiveAnimationView effectiveAnimationView) {
        this.lockLav = effectiveAnimationView;
        this.lockViewAnim = new LockViewAnim(effectiveAnimationView);
        SubLockViewHelper$$ExternalSyntheticLambda0 subLockViewHelper$$ExternalSyntheticLambda0 = new SubLockViewHelper$$ExternalSyntheticLambda0();
        subLockViewHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSubKeyguardStateCallback$delegate = LazyKt__LazyJVMKt.lazy(subLockViewHelper$$ExternalSyntheticLambda0);
    }

    private final SubLockViewHelper$mSubKeyguardStateCallback$2$1 getMSubKeyguardStateCallback() {
        return (SubLockViewHelper$mSubKeyguardStateCallback$2$1) this.mSubKeyguardStateCallback$delegate.getValue();
    }

    public final int getLastState() {
        return this.lastState;
    }

    public final LockViewAnim getLockViewAnim() {
        return this.lockViewAnim;
    }

    public final void onAttachedToWindow() {
        SubBiometricHelper.getInstance(this.lockLav.getContext()).addCallback(getMSubKeyguardStateCallback());
    }

    public final void onDetachedFromWindow() {
        this.lockLav.cancelAnimation();
        SubBiometricHelper subBiometricHelper = SubBiometricHelper.getInstance(this.lockLav.getContext());
        SubLockViewHelper$mSubKeyguardStateCallback$2$1 mSubKeyguardStateCallback = getMSubKeyguardStateCallback();
        CopyOnWriteArrayList copyOnWriteArrayList = subBiometricHelper.mCallbacks;
        SubBiometricHelper$$ExternalSyntheticLambda0 subBiometricHelper$$ExternalSyntheticLambda0 = new SubBiometricHelper$$ExternalSyntheticLambda0();
        subBiometricHelper$$ExternalSyntheticLambda0.f$0 = mSubKeyguardStateCallback;
        VarHandle.storeStoreFence();
        copyOnWriteArrayList.removeIf(subBiometricHelper$$ExternalSyntheticLambda0);
    }

    public final void setLastState(int i) {
        this.lastState = i;
    }
}
