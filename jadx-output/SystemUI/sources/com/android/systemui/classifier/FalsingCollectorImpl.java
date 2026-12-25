package com.android.systemui.classifier;

import android.hardware.biometrics.BiometricSourceType;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.dock.DockManager;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.sensors.ProximitySensor;
import com.android.systemui.util.sensors.ProximitySensorImpl;
import com.android.systemui.util.sensors.ThresholdSensorEvent;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.heytap.accessory.constant.AFConstants;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FalsingCollectorImpl implements FalsingCollector {
    public static final boolean DEBUG = Log.isLoggable("FalsingCollector", 3);
    public final Set mAcceptedKeycodes = new HashSet(Arrays.asList(66, Integer.valueOf(AFConstants.ACTION_DEVICE_ERROR), 59, 60, 62));
    public boolean mAvoidGesture;
    public final BatteryController mBatteryController;
    public final AnonymousClass4 mBatteryListener;
    public final Lazy mCommunalInteractorLazy;
    public final Lazy mCommunalSceneInteractorLazy;
    public final AnonymousClass5 mDockEventListener;
    public final DockManager mDockManager;
    public final FalsingDataProvider mFalsingDataProvider;
    public final FalsingManager mFalsingManager;
    public final HistoryTracker mHistoryTracker;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardStateController mKeyguardStateController;
    public final AnonymousClass2 mKeyguardStateControllerCallback;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateCallback;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final DelayableExecutor mMainExecutor;
    public MotionEvent mPendingDownEvent;
    public final ProximitySensor mProximitySensor;
    public boolean mScreenOn;
    public final FalsingCollectorImpl$$ExternalSyntheticLambda0 mSensorEventListener;
    public boolean mSessionStarted;
    public final Lazy mShadeInteractorLazy;
    public boolean mShowingAod;
    public boolean mShowingCommunalHub;
    public int mState;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass1 mStatusBarStateListener;
    public final SystemClock mSystemClock;
    public final Lazy mUserInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.classifier.FalsingCollectorImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ FalsingCollectorImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            FalsingCollectorImpl.logDebug("StatusBarState=".concat(StatusBarState.toString(i)));
            FalsingCollectorImpl falsingCollectorImpl = this.this$0;
            falsingCollectorImpl.mState = i;
            falsingCollectorImpl.updateSessionActive();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.classifier.FalsingCollectorImpl$2, reason: invalid class name */
    public final class AnonymousClass2 implements KeyguardStateController.Callback {
        public /* synthetic */ FalsingCollectorImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            FalsingCollectorImpl falsingCollectorImpl = this.this$0;
            boolean z = FalsingCollectorImpl.DEBUG;
            falsingCollectorImpl.updateSensorRegistration();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.classifier.FalsingCollectorImpl$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ FalsingCollectorImpl this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
            FalsingCollectorImpl falsingCollectorImpl = this.this$0;
            if (i == ((SelectedUserInteractor) falsingCollectorImpl.mUserInteractor.get()).getSelectedUserId() && biometricSourceType == BiometricSourceType.FACE) {
                falsingCollectorImpl.mFalsingDataProvider.setJustUnlockedWithFace(true);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.classifier.FalsingCollectorImpl$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass4 implements BatteryController.BatteryStateChangeCallback {
        public /* synthetic */ FalsingCollectorImpl this$0;

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onWirelessChargingChanged(boolean z) {
            FalsingCollectorImpl falsingCollectorImpl = this.this$0;
            ProximitySensor proximitySensor = falsingCollectorImpl.mProximitySensor;
            if (z) {
                ((ProximitySensorImpl) proximitySensor).pause();
            } else {
                falsingCollectorImpl.mDockManager.getClass();
                ((ProximitySensorImpl) proximitySensor).resume();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.classifier.FalsingCollectorImpl$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass5 implements DockManager.DockEventListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class ProximityEventImpl implements FalsingManager.ProximityEvent {
        public ThresholdSensorEvent mThresholdSensorEvent;

        @Override // com.android.systemui.plugins.FalsingManager.ProximityEvent
        public boolean getCovered() {
            return this.mThresholdSensorEvent.getBelow();
        }

        @Override // com.android.systemui.plugins.FalsingManager.ProximityEvent
        public long getTimestampNs() {
            return this.mThresholdSensorEvent.getTimestampNs();
        }
    }

    public FalsingCollectorImpl(FalsingDataProvider falsingDataProvider, FalsingManager falsingManager, KeyguardUpdateMonitor keyguardUpdateMonitor, HistoryTracker historyTracker, ProximitySensor proximitySensor, StatusBarStateController statusBarStateController, KeyguardStateController keyguardStateController, Lazy lazy, BatteryController batteryController, DockManager dockManager, DelayableExecutor delayableExecutor, JavaAdapter javaAdapter, SystemClock systemClock, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7) {
        FalsingCollectorImpl$$ExternalSyntheticLambda0 falsingCollectorImpl$$ExternalSyntheticLambda0 = new FalsingCollectorImpl$$ExternalSyntheticLambda0();
        falsingCollectorImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSensorEventListener = falsingCollectorImpl$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateControllerCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateCallback = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryListener = anonymousClass4;
        this.mDockEventListener = new AnonymousClass5();
        this.mFalsingDataProvider = falsingDataProvider;
        this.mFalsingManager = falsingManager;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mHistoryTracker = historyTracker;
        this.mProximitySensor = proximitySensor;
        this.mStatusBarStateController = statusBarStateController;
        this.mKeyguardStateController = keyguardStateController;
        this.mShadeInteractorLazy = lazy;
        this.mBatteryController = batteryController;
        this.mDockManager = dockManager;
        this.mMainExecutor = delayableExecutor;
        this.mJavaAdapter = javaAdapter;
        this.mSystemClock = systemClock;
        this.mUserInteractor = lazy2;
        this.mCommunalInteractorLazy = lazy3;
        this.mCommunalSceneInteractorLazy = lazy4;
    }

    public static void logDebug(String str) {
        if (DEBUG) {
            Log.d("FalsingCollector", str);
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void avoidGesture() {
        logDebug("REAL: avoidGesture");
        this.mAvoidGesture = true;
        MotionEvent motionEvent = this.mPendingDownEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.mPendingDownEvent = null;
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void init() {
        ProximitySensor proximitySensor = this.mProximitySensor;
        proximitySensor.setTag("FalsingCollector");
        proximitySensor.setDelay(1);
        AnonymousClass1 anonymousClass1 = this.mStatusBarStateListener;
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        statusBarStateController.addCallback(anonymousClass1);
        this.mState = statusBarStateController.getState();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) this.mKeyguardStateControllerCallback);
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateCallback);
        StateFlow stateFlowIsQsExpanded = ((ShadeInteractor) this.mShadeInteractorLazy.get()).isQsExpanded();
        FalsingCollectorImpl$$ExternalSyntheticLambda2 falsingCollectorImpl$$ExternalSyntheticLambda2 = new FalsingCollectorImpl$$ExternalSyntheticLambda2(0);
        falsingCollectorImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapter javaAdapter = this.mJavaAdapter;
        javaAdapter.alwaysCollectFlow(stateFlowIsQsExpanded, falsingCollectorImpl$$ExternalSyntheticLambda2);
        Flow flowAllOf = BooleanFlowOperators.allOf(((CommunalInteractor) this.mCommunalInteractorLazy.get()).isCommunalEnabled(), ((CommunalSceneInteractor) this.mCommunalSceneInteractorLazy.get()).isIdleOnCommunal());
        FalsingCollectorImpl$$ExternalSyntheticLambda2 falsingCollectorImpl$$ExternalSyntheticLambda22 = new FalsingCollectorImpl$$ExternalSyntheticLambda2(1);
        falsingCollectorImpl$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowAllOf, falsingCollectorImpl$$ExternalSyntheticLambda22);
        ((BatteryControllerImpl) this.mBatteryController).addCallback(this.mBatteryListener);
        this.mDockManager.getClass();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onA11yAction() {
        logDebug("REAL: onA11yAction");
        MotionEvent motionEvent = this.mPendingDownEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.mPendingDownEvent = null;
        }
        FalsingDataProvider falsingDataProvider = this.mFalsingDataProvider;
        falsingDataProvider.completePriorGesture();
        falsingDataProvider.mA11YAction = true;
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onBouncerHidden() {
        logDebug("REAL: onBouncerHidden");
        if (this.mSessionStarted) {
            this.mProximitySensor.register(this.mSensorEventListener);
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onBouncerShown() {
        logDebug("REAL: onBouncerShown");
        this.mProximitySensor.unregister(this.mSensorEventListener);
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onKeyEvent(KeyEvent keyEvent) {
        logDebug("REAL: onKeyEvent(" + KeyEvent.actionToString(keyEvent.getAction()) + ")");
        if (keyEvent.getAction() == 1 && this.mAcceptedKeycodes.contains(Integer.valueOf(keyEvent.getKeyCode()))) {
            TimeLimitedInputEventBuffer timeLimitedInputEventBuffer = this.mFalsingDataProvider.mRecentKeyEvents;
            timeLimitedInputEventBuffer.mInputEvents.add(keyEvent);
            timeLimitedInputEventBuffer.ejectOldEvents();
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onMotionEventComplete() {
        logDebug("REAL: onMotionEventComplete");
        FalsingDataProvider falsingDataProvider = this.mFalsingDataProvider;
        Objects.requireNonNull(falsingDataProvider);
        FalsingCollectorImpl$$ExternalSyntheticLambda1 falsingCollectorImpl$$ExternalSyntheticLambda1 = new FalsingCollectorImpl$$ExternalSyntheticLambda1();
        falsingCollectorImpl$$ExternalSyntheticLambda1.f$0 = falsingDataProvider;
        VarHandle.storeStoreFence();
        this.mMainExecutor.executeDelayed(falsingCollectorImpl$$ExternalSyntheticLambda1, 100L);
    }

    public void onQsExpansionChanged(Boolean bool) {
        logDebug("REAL: onQsExpansionChanged(" + bool + ")");
        boolean zBooleanValue = bool.booleanValue();
        FalsingCollectorImpl$$ExternalSyntheticLambda0 falsingCollectorImpl$$ExternalSyntheticLambda0 = this.mSensorEventListener;
        ProximitySensor proximitySensor = this.mProximitySensor;
        if (zBooleanValue) {
            proximitySensor.unregister(falsingCollectorImpl$$ExternalSyntheticLambda0);
        } else if (this.mSessionStarted) {
            proximitySensor.register(falsingCollectorImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onScreenOff() {
        logDebug("REAL: onScreenOff");
        this.mScreenOn = false;
        updateSessionActive();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onScreenOnFromTouch() {
        logDebug("REAL: onScreenOnFromTouch");
        onScreenTurningOn();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onScreenTurningOn() {
        logDebug("REAL: onScreenTurningOn");
        this.mScreenOn = true;
        updateSessionActive();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onSuccessfulUnlock() {
        logDebug("REAL: onSuccessfulUnlock");
        this.mFalsingManager.onSuccessfulUnlock();
        sessionEnd();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onTouchEvent(MotionEvent motionEvent) {
        logDebug("REAL: onTouchEvent(" + MotionEvent.actionToString(motionEvent.getActionMasked()) + ")");
        if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
            avoidGesture();
            return;
        }
        if (motionEvent.getActionMasked() == 4) {
            return;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.mPendingDownEvent = MotionEvent.obtain(motionEvent);
            this.mAvoidGesture = false;
        } else {
            if (this.mAvoidGesture) {
                return;
            }
            MotionEvent motionEvent2 = this.mPendingDownEvent;
            FalsingDataProvider falsingDataProvider = this.mFalsingDataProvider;
            if (motionEvent2 != null) {
                falsingDataProvider.onMotionEvent(motionEvent2);
                this.mPendingDownEvent.recycle();
                this.mPendingDownEvent = null;
            }
            falsingDataProvider.onMotionEvent(motionEvent);
        }
    }

    public final void sessionEnd() {
        if (this.mSessionStarted) {
            logDebug("Ending Session");
            this.mSessionStarted = false;
            FalsingDataProvider falsingDataProvider = this.mFalsingDataProvider;
            Iterator it = falsingDataProvider.mRecentMotionEvents.mInputEvents.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            falsingDataProvider.mRecentMotionEvents.clear();
            TimeLimitedInputEventBuffer timeLimitedInputEventBuffer = falsingDataProvider.mRecentKeyEvents;
            Iterator it2 = timeLimitedInputEventBuffer.mInputEvents.iterator();
            while (it2.hasNext()) {
                ((KeyEvent) it2.next()).recycle();
            }
            timeLimitedInputEventBuffer.clear();
            falsingDataProvider.mDirty = true;
            ((ArrayList) falsingDataProvider.mSessionListeners).forEach(new FalsingDataProvider$$ExternalSyntheticLambda0(1));
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public void setShowingAod(boolean z) {
        logDebug("REAL: setShowingAod(" + z + ")");
        this.mShowingAod = z;
        updateSessionActive();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void updateFalseConfidence(FalsingClassifier.Result result) {
        logDebug("REAL: updateFalseConfidence(" + result.mFalsed + ")");
        Set setSingleton = Collections.singleton(result);
        ((SystemClockImpl) this.mSystemClock).getClass();
        this.mHistoryTracker.addResults(setSingleton, android.os.SystemClock.uptimeMillis());
    }

    public final void updateSensorRegistration() {
        int i = this.mState;
        boolean z = false;
        boolean z2 = i == 1;
        if (i == 0) {
            KeyguardStateController keyguardStateController = this.mKeyguardStateController;
            if (((KeyguardStateControllerImpl) keyguardStateController).mShowing && ((KeyguardStateControllerImpl) keyguardStateController).mOccluded) {
                z = true;
            }
        }
        boolean z3 = this.mScreenOn;
        FalsingCollectorImpl$$ExternalSyntheticLambda0 falsingCollectorImpl$$ExternalSyntheticLambda0 = this.mSensorEventListener;
        ProximitySensor proximitySensor = this.mProximitySensor;
        if (z3 && !this.mShowingAod && (z2 || z)) {
            proximitySensor.register(falsingCollectorImpl$$ExternalSyntheticLambda0);
        } else {
            proximitySensor.unregister(falsingCollectorImpl$$ExternalSyntheticLambda0);
        }
    }

    public final void updateSessionActive() {
        int i;
        boolean z;
        boolean z2;
        boolean z3 = this.mScreenOn;
        if (!z3 || (i = this.mState) != 1 || (z = this.mShowingAod) || (z2 = this.mShowingCommunalHub)) {
            sessionEnd();
        } else if (!this.mSessionStarted && z3 && i == 1 && !z && !z2) {
            logDebug("Starting Session");
            this.mSessionStarted = true;
            FalsingDataProvider falsingDataProvider = this.mFalsingDataProvider;
            falsingDataProvider.setJustUnlockedWithFace(false);
            falsingDataProvider.setUnlockedAndDismissing(false);
            ((ArrayList) falsingDataProvider.mSessionListeners).forEach(new FalsingDataProvider$$ExternalSyntheticLambda0(0));
        }
        updateSensorRegistration();
    }
}
