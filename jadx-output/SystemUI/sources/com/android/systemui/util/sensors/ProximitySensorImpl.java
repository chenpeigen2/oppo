package com.android.systemui.util.sensors;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Build;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.Execution;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.sensors.ThresholdSensor;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ProximitySensorImpl implements ProximitySensor {
    public static final boolean DEBUG;
    public ExecutorImpl.ExecutionToken mCancelSecondaryRunnable;
    public final DelayableExecutor mDelayableExecutor;
    public int mDevicePosture;
    public final Execution mExecution;

    @VisibleForTesting
    ThresholdSensorEvent mLastEvent;
    public ThresholdSensorEvent mLastPrimaryEvent;

    @VisibleForTesting
    protected boolean mPaused;
    public final ProximitySensorImpl$$ExternalSyntheticLambda1 mPrimaryEventListener;
    public ThresholdSensor mPrimaryThresholdSensor;
    public boolean mRegistered;
    public final AnonymousClass1 mSecondaryEventListener;
    public ThresholdSensor mSecondaryThresholdSensor;
    public final Set mListeners = new CopyOnWriteArraySet();
    public String mTag = null;
    public final AtomicBoolean mAlerting = new AtomicBoolean();
    public boolean mInitializedListeners = false;
    public boolean mSecondarySafe = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.sensors.ProximitySensorImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements ThresholdSensor.Listener {
        public /* synthetic */ ProximitySensorImpl this$0;

        @Override // com.android.systemui.util.sensors.ThresholdSensor.Listener
        public final void onThresholdCrossed(ThresholdSensorEvent thresholdSensorEvent) {
            ThresholdSensorEvent thresholdSensorEvent2;
            ProximitySensorImpl proximitySensorImpl = this.this$0;
            if (!proximitySensorImpl.mSecondarySafe && ((thresholdSensorEvent2 = proximitySensorImpl.mLastPrimaryEvent) == null || !thresholdSensorEvent2.getBelow() || !thresholdSensorEvent.getBelow())) {
                proximitySensorImpl.chooseSensor();
                ThresholdSensorEvent thresholdSensorEvent3 = proximitySensorImpl.mLastPrimaryEvent;
                if (thresholdSensorEvent3 == null || !thresholdSensorEvent3.getBelow()) {
                    ExecutorImpl.ExecutionToken executionToken = proximitySensorImpl.mCancelSecondaryRunnable;
                    if (executionToken != null) {
                        executionToken.run();
                        proximitySensorImpl.mCancelSecondaryRunnable = null;
                        return;
                    }
                    return;
                }
                DelayableExecutor delayableExecutor = proximitySensorImpl.mDelayableExecutor;
                ProximitySensorImpl$1$$ExternalSyntheticLambda0 proximitySensorImpl$1$$ExternalSyntheticLambda0 = new ProximitySensorImpl$1$$ExternalSyntheticLambda0();
                proximitySensorImpl$1$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                proximitySensorImpl.mCancelSecondaryRunnable = delayableExecutor.executeDelayed(proximitySensorImpl$1$$ExternalSyntheticLambda0, 5000L);
            }
            proximitySensorImpl.logDebug("Secondary sensor event: " + thresholdSensorEvent.getBelow() + ".");
            if (proximitySensorImpl.mPaused) {
                return;
            }
            proximitySensorImpl.onSensorEvent(thresholdSensorEvent);
        }
    }

    static {
        DEBUG = Log.isLoggable("ProxSensor", 3) || Build.IS_DEBUGGABLE;
    }

    public ProximitySensorImpl(ThresholdSensor thresholdSensor, ThresholdSensor thresholdSensor2, DelayableExecutor delayableExecutor, Execution execution) {
        ProximitySensorImpl$$ExternalSyntheticLambda1 proximitySensorImpl$$ExternalSyntheticLambda1 = new ProximitySensorImpl$$ExternalSyntheticLambda1();
        proximitySensorImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPrimaryEventListener = proximitySensorImpl$$ExternalSyntheticLambda1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSecondaryEventListener = anonymousClass1;
        this.mPrimaryThresholdSensor = thresholdSensor;
        this.mSecondaryThresholdSensor = thresholdSensor2;
        this.mDelayableExecutor = delayableExecutor;
        this.mExecution = execution;
    }

    public final void alertListeners() {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        if (this.mAlerting.getAndSet(true)) {
            return;
        }
        ThresholdSensorEvent thresholdSensorEvent = this.mLastEvent;
        if (thresholdSensorEvent != null) {
            Set set = this.mListeners;
            ProximitySensorImpl$$ExternalSyntheticLambda0 proximitySensorImpl$$ExternalSyntheticLambda0 = new ProximitySensorImpl$$ExternalSyntheticLambda0();
            proximitySensorImpl$$ExternalSyntheticLambda0.f$0 = thresholdSensorEvent;
            VarHandle.storeStoreFence();
            ((CopyOnWriteArraySet) set).forEach(proximitySensorImpl$$ExternalSyntheticLambda0);
        }
        this.mAlerting.set(false);
    }

    public final void chooseSensor() {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        if (!this.mRegistered || this.mPaused || this.mListeners.isEmpty()) {
            return;
        }
        if (this.mSecondarySafe) {
            this.mSecondaryThresholdSensor.resume();
            this.mPrimaryThresholdSensor.pause();
        } else {
            this.mPrimaryThresholdSensor.resume();
            this.mSecondaryThresholdSensor.pause();
        }
    }

    @Override // com.android.systemui.util.sensors.ProximitySensor, com.android.systemui.util.sensors.ThresholdSensor
    public String getName() {
        return this.mPrimaryThresholdSensor.getName();
    }

    @Override // com.android.systemui.util.sensors.ProximitySensor, com.android.systemui.util.sensors.ThresholdSensor
    public String getType() {
        return this.mPrimaryThresholdSensor.getType();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final boolean isLoaded() {
        return this.mPrimaryThresholdSensor.isLoaded();
    }

    public final Boolean isNear() {
        ThresholdSensorEvent thresholdSensorEvent;
        if (!this.mPrimaryThresholdSensor.isLoaded() || (thresholdSensorEvent = this.mLastEvent) == null) {
            return null;
        }
        return Boolean.valueOf(thresholdSensorEvent.getBelow());
    }

    public final void logDebug(String str) {
        if (DEBUG) {
            Log.d("ProxSensor", (this.mTag != null ? DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder("["), this.mTag, "] ") : "").concat(str));
        }
    }

    public final void onSensorEvent(ThresholdSensorEvent thresholdSensorEvent) {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        if (this.mLastEvent == null || thresholdSensorEvent.getBelow() != this.mLastEvent.getBelow()) {
            if (!this.mSecondarySafe && !thresholdSensorEvent.getBelow()) {
                chooseSensor();
            }
            this.mLastEvent = thresholdSensorEvent;
            alertListeners();
        }
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void pause() {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        this.mPaused = true;
        unregisterInternal();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public void register(ThresholdSensor.Listener listener) {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        if (this.mPrimaryThresholdSensor.isLoaded()) {
            if (this.mListeners.contains(listener)) {
                logDebug("ProxListener registered multiple times: " + listener);
            } else {
                this.mListeners.add(listener);
            }
            registerInternal();
        }
    }

    public final void registerInternal() {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        if (this.mRegistered || this.mPaused || this.mListeners.isEmpty()) {
            return;
        }
        if (!this.mInitializedListeners) {
            this.mPrimaryThresholdSensor.pause();
            this.mSecondaryThresholdSensor.pause();
            this.mPrimaryThresholdSensor.register(this.mPrimaryEventListener);
            this.mSecondaryThresholdSensor.register(this.mSecondaryEventListener);
            this.mInitializedListeners = true;
        }
        this.mRegistered = true;
        chooseSensor();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void resume() {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        this.mPaused = false;
        registerInternal();
    }

    @Override // com.android.systemui.util.sensors.ProximitySensor, com.android.systemui.util.sensors.ThresholdSensor
    public void setDelay(int i) {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        this.mPrimaryThresholdSensor.setDelay(i);
        this.mSecondaryThresholdSensor.setDelay(i);
    }

    @Override // com.android.systemui.util.sensors.ProximitySensor
    public void setSecondarySafe(boolean z) {
        this.mSecondarySafe = this.mSecondaryThresholdSensor.isLoaded() && z;
        chooseSensor();
    }

    @Override // com.android.systemui.util.sensors.ProximitySensor, com.android.systemui.util.sensors.ThresholdSensor
    public void setTag(String str) {
        this.mTag = str;
        this.mPrimaryThresholdSensor.setTag(str + ":primary");
        this.mSecondaryThresholdSensor.setTag(str + ":secondary");
    }

    public String toString() {
        return String.format("{registered=%s, paused=%s, near=%s, posture=%s, primarySensor=%s, secondarySensor=%s secondarySafe=%s}", Boolean.valueOf(this.mRegistered), Boolean.valueOf(this.mPaused), isNear(), Integer.valueOf(this.mDevicePosture), this.mPrimaryThresholdSensor, this.mSecondaryThresholdSensor, Boolean.valueOf(this.mSecondarySafe));
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public void unregister(ThresholdSensor.Listener listener) {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        this.mListeners.remove(listener);
        if (this.mListeners.isEmpty()) {
            unregisterInternal();
        }
    }

    public final void unregisterInternal() {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        if (this.mRegistered) {
            logDebug("unregistering sensor listener");
            this.mPrimaryThresholdSensor.pause();
            this.mSecondaryThresholdSensor.pause();
            ExecutorImpl.ExecutionToken executionToken = this.mCancelSecondaryRunnable;
            if (executionToken != null) {
                executionToken.run();
                this.mCancelSecondaryRunnable = null;
            }
            this.mLastPrimaryEvent = null;
            this.mLastEvent = null;
            this.mRegistered = false;
        }
    }
}
