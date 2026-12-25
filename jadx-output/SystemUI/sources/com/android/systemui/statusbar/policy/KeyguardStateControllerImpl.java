package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger;
import com.android.systemui.display.flags.DisplayComponentRepositoryFlag;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardStateControllerImpl implements KeyguardStateController {
    public final ConcurrentHashMap.KeySetView mCallbacks = ConcurrentHashMap.newKeySet();
    public boolean mCanDismissLockScreen;
    public float mDismissAmount;
    public boolean mDismissingFromTouch;
    public boolean mFaceEnrolledAndEnabled;
    public boolean mFlingingToDismissKeyguard;
    public boolean mFlingingToDismissKeyguardDuringSwipeGesture;
    public boolean mKeyguardFadingAway;
    public long mKeyguardFadingAwayDelay;
    public long mKeyguardFadingAwayDuration;
    public boolean mKeyguardGoingAway;
    public final Lazy mKeyguardInteractorLazy;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public boolean mLaunchTransitionFadingAway;
    public final LockPatternUtils mLockPatternUtils;
    public final KeyguardUpdateMonitorLogger mLogger;
    public boolean mOccluded;
    public final OplusKeyguardStateControllerEx mOplusKeyguardStateController;
    public boolean mPrimaryBouncerShowing;
    public boolean mSecure;
    public boolean mShowing;
    public boolean mSnappingKeyguardBackAfterSwipe;
    public boolean mTrustManaged;
    public boolean mTrusted;
    public final Lazy mUnlockAnimationControllerLazy;
    public final SelectedUserInteractor mUserInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UpdateMonitorCallback extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardStateControllerImpl this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
            Trace.beginSection("KeyguardUpdateMonitorCallback#onBiometricAuthenticated");
            KeyguardStateControllerImpl keyguardStateControllerImpl = this.this$0;
            if (keyguardStateControllerImpl.mKeyguardUpdateMonitor.isUnlockingWithBiometricAllowed()) {
                keyguardStateControllerImpl.update(false);
            }
            Trace.endSection();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricEnrollmentStateChanged(BiometricSourceType biometricSourceType) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = this.this$0;
            if (biometricSourceType == BiometricSourceType.FACE) {
                keyguardStateControllerImpl.update(false);
                keyguardStateControllerImpl.invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(6));
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onEnabledTrustAgentsChanged(int i) {
            this.this$0.update(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onFacesCleared() {
            this.this$0.update(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onFingerprintsCleared() {
            this.this$0.update(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onForceIsDismissibleChanged(boolean z) {
            this.this$0.update(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            this.this$0.update(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onLockedOutStateChanged(BiometricSourceType biometricSourceType) {
            this.this$0.update(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedWakingUp() {
            this.this$0.update(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStrongAuthStateChanged(int i) {
            this.this$0.update(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustChanged(int i) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = this.this$0;
            keyguardStateControllerImpl.update(false);
            Trace.beginSection("KeyguardStateController#notifyKeyguardChanged");
            keyguardStateControllerImpl.invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(1));
            Trace.endSection();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustManagedChanged() {
            this.this$0.update(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            this.this$0.update(false);
        }
    }

    public KeyguardStateControllerImpl(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, Lazy lazy, KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger, DumpManager dumpManager, Lazy lazy2, FeatureFlags featureFlags, OplusKeyguardStateControllerEx oplusKeyguardStateControllerEx, SelectedUserInteractor selectedUserInteractor, Executor executor) {
        UpdateMonitorCallback updateMonitorCallback = new UpdateMonitorCallback();
        updateMonitorCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = updateMonitorCallback;
        this.mDismissAmount = 0.0f;
        this.mDismissingFromTouch = false;
        this.mFlingingToDismissKeyguard = false;
        this.mFlingingToDismissKeyguardDuringSwipeGesture = false;
        this.mSnappingKeyguardBackAfterSwipe = false;
        this.mLogger = keyguardUpdateMonitorLogger;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mLockPatternUtils = lockPatternUtils;
        this.mUserInteractor = selectedUserInteractor;
        DisplayComponentRepositoryFlag.INSTANCE.getClass();
        KeyguardStateControllerImpl$$ExternalSyntheticLambda5 keyguardStateControllerImpl$$ExternalSyntheticLambda5 = new KeyguardStateControllerImpl$$ExternalSyntheticLambda5();
        keyguardStateControllerImpl$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(keyguardStateControllerImpl$$ExternalSyntheticLambda5);
        this.mUnlockAnimationControllerLazy = lazy;
        this.mKeyguardInteractorLazy = lazy2;
        dumpManager.registerDumpable(getClass().getSimpleName(), this);
        update(true);
        boolean z = Build.IS_DEBUGGABLE;
        this.mOplusKeyguardStateController = oplusKeyguardStateControllerEx;
    }

    private void setKeyguardFadingAway(boolean z) {
        if (this.mKeyguardFadingAway != z) {
            TrackTracer.instantForGroup(SeparateQSStatisicUtil.VALUE_KEYGUARD, "FadingAway", z ? 1 : 0);
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardStateControllerImpl", "setKeyguardFadingAway: " + z);
            }
            this.mKeyguardFadingAway = z;
            invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(0));
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(KeyguardStateController.Callback callback) {
        Objects.requireNonNull(callback, "Callback must not be null. b/128895449");
        this.mCallbacks.add(callback);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("KeyguardStateController:", "  mShowing: ", printWriter), this.mShowing, printWriter, "  mOccluded: "), this.mOccluded, printWriter, "  mSecure: "), this.mSecure, printWriter, "  mCanDismissLockScreen: "), this.mCanDismissLockScreen, printWriter, "  mTrustManaged: "), this.mTrustManaged, printWriter, "  mTrusted: ");
        sbM.append(this.mTrusted);
        printWriter.println(sbM.toString());
        printWriter.println("  mDebugUnlocked: false");
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mFaceEnrolled: "), this.mFaceEnrolledAndEnabled, printWriter, "  isKeyguardFadingAway: "), this.mKeyguardFadingAway, printWriter, "  isKeyguardGoingAway: "), this.mKeyguardGoingAway, printWriter, "  isLaunchTransitionFadingAway: "), this.mLaunchTransitionFadingAway, printWriter);
        this.mOplusKeyguardStateController.dump(printWriter);
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController
    public float getDismissAmount() {
        return this.mDismissAmount;
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController
    public OplusKeyguardStateControllerEx getEx() {
        return this.mOplusKeyguardStateController;
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController
    public long getKeyguardFadingAwayDelay() {
        return this.mKeyguardFadingAwayDelay;
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController
    public long getKeyguardFadingAwayDuration() {
        return this.mKeyguardFadingAwayDuration;
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController
    public /* bridge */ /* synthetic */ long getShortenedFadingAwayDuration() {
        return super.getShortenedFadingAwayDuration();
    }

    public final void invokeForEachCallback(Consumer consumer) {
        this.mCallbacks.forEach(consumer);
    }

    public final void notifyKeyguardDismissAmountChanged(float f, boolean z) {
        this.mDismissAmount = f;
        this.mDismissingFromTouch = z;
        ArrayList arrayList = new ArrayList(this.mCallbacks);
        for (int i = 0; i < arrayList.size(); i++) {
            KeyguardStateController.Callback callback = (KeyguardStateController.Callback) arrayList.get(i);
            if (callback != null) {
                callback.onKeyguardDismissAmountChanged();
            }
        }
    }

    public final void notifyKeyguardDoneFading() {
        notifyKeyguardGoingAway(false);
        setKeyguardFadingAway(false);
    }

    public final void notifyKeyguardFadingAway(long j, long j2) {
        this.mKeyguardFadingAwayDelay = j;
        this.mKeyguardFadingAwayDuration = j2;
        setKeyguardFadingAway(true);
    }

    public final void notifyKeyguardGoingAway(boolean z) {
        if (this.mKeyguardGoingAway != z) {
            Trace.traceCounter(4096L, "keyguard##GoingAway", z ? 1 : 0);
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardStateControllerImpl", "notifyKeyguardGoingAway: " + z);
            }
            this.mKeyguardGoingAway = z;
            ((KeyguardInteractor) this.mKeyguardInteractorLazy.get()).setIsKeyguardGoingAway(z);
            invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(3));
        }
    }

    public final void notifyKeyguardState(boolean z, boolean z2) {
        if (this.mShowing == z && this.mOccluded == z2) {
            return;
        }
        this.mShowing = z;
        this.mOccluded = z2;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        int i = 1;
        boolean z3 = keyguardUpdateMonitor.mKeyguardOccluded != z2;
        boolean z4 = keyguardUpdateMonitor.mKeyguardShowing != z;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("setKeyguardShowing showing:", " showingChanged:", " occluded:", z, z4);
        sbM.append(z3);
        Log.i("KeyguardUpdateMonitor", sbM.toString());
        if (z3 || z4) {
            if (z3) {
                keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.onKeyguardOccludedChanged(z2);
            }
            if (z4) {
                keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.onKeyguardShowingChanged(z);
            }
            if (z3 || z4) {
                keyguardUpdateMonitor.updateFingerprintListeningState(2);
            }
            boolean zIsKeyguardVisible$1 = keyguardUpdateMonitor.isKeyguardVisible$1();
            keyguardUpdateMonitor.mKeyguardShowing = z;
            keyguardUpdateMonitor.mKeyguardOccluded = z2;
            boolean zIsKeyguardVisible$12 = keyguardUpdateMonitor.isKeyguardVisible$1();
            keyguardUpdateMonitor.mLogger.logKeyguardShowingChanged(z, z2, zIsKeyguardVisible$12);
            if (zIsKeyguardVisible$12 != zIsKeyguardVisible$1) {
                if (zIsKeyguardVisible$12) {
                    keyguardUpdateMonitor.mSecureCameraLaunched = false;
                }
                for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
                    if (keyguardUpdateMonitorCallback != null) {
                        keyguardUpdateMonitorCallback.onKeyguardVisibilityChanged(zIsKeyguardVisible$12);
                    }
                }
            }
        }
        Trace.instantForTrack(4096L, LogBuffer.DEFAULT_LOGBUFFER_TRACK_NAME, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("Keyguard showing: ", " occluded: ", z, z2));
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("KeyguardStateControllerImpl", "notifyKeyguardState, showing=" + z + ", occluded" + z2);
        }
        Trace.beginSection("KeyguardStateController#notifyKeyguardChanged");
        invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(i));
        Trace.endSection();
        notifyKeyguardDismissAmountChanged(z ? 0.0f : 1.0f, false);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        KeyguardStateController.Callback callback = (KeyguardStateController.Callback) obj;
        Objects.requireNonNull(callback, "Callback must not be null. b/128895449");
        this.mCallbacks.remove(callback);
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController
    public void setLaunchTransitionFadingAway(boolean z) {
        this.mLaunchTransitionFadingAway = z;
        invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(4));
    }

    public void update(boolean z) {
        boolean z2;
        Trace.beginSection("KeyguardStateController#update");
        int selectedUserId = this.mUserInteractor.getSelectedUserId();
        boolean zIsSecure = this.mLockPatternUtils.isSecure(selectedUserId);
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (!zIsSecure || keyguardUpdateMonitor.getUserCanSkipBouncer(selectedUserId)) {
            z2 = true;
        } else {
            boolean z3 = Build.IS_DEBUGGABLE;
            z2 = false;
        }
        boolean userTrustIsManaged = keyguardUpdateMonitor.getUserTrustIsManaged(selectedUserId);
        boolean userHasTrust = keyguardUpdateMonitor.getUserHasTrust(selectedUserId);
        boolean zIsFaceEnabledAndEnrolled = keyguardUpdateMonitor.isFaceEnabledAndEnrolled();
        if (zIsSecure != this.mSecure || z2 != this.mCanDismissLockScreen || userTrustIsManaged != this.mTrustManaged || this.mTrusted != userHasTrust || this.mFaceEnrolledAndEnabled != zIsFaceEnabledAndEnrolled || z) {
            this.mSecure = zIsSecure;
            this.mCanDismissLockScreen = z2;
            this.mTrusted = userHasTrust;
            this.mTrustManaged = userTrustIsManaged;
            this.mFaceEnrolledAndEnabled = zIsFaceEnabledAndEnrolled;
            this.mLogger.logKeyguardStateUpdate(zIsSecure, z2, userHasTrust, userTrustIsManaged);
            Trace.beginSection("KeyguardStateController#notifyUnlockedChanged");
            invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(2));
            Trace.endSection();
        }
        Trace.endSection();
    }
}
