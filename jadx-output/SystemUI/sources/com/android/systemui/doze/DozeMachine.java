package com.android.systemui.doze;

import android.annotation.Nullable;
import android.hardware.display.AmbientDisplayConfiguration;
import android.util.Log;
import com.android.internal.util.Preconditions;
import com.android.systemui.dock.DockManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.minmode.MinModeManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.Assert;
import com.android.systemui.util.wakelock.WakeLock;
import java.util.ArrayList;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DozeMachine {
    public static final boolean DEBUG = DozeService.DEBUG;
    public final AmbientDisplayConfiguration mAmbientDisplayConfig;
    public final DockManager mDockManager;
    public final DozeHost mDozeHost;
    public final DozeLog mDozeLog;
    public final Service mDozeService;
    public final Optional mMinModeManager;
    public final Part[] mParts;
    public int mPulseReason;
    public final UserTracker mUserTracker;
    public final WakeLock mWakeLock;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final ArrayList mQueuedRequests = new ArrayList();
    public State mState = State.UNINITIALIZED;
    public boolean mWakeLockHeldForCurrentState = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Part {
        default void setDozeMachine(DozeMachine dozeMachine) {
        }

        void transitionTo(State state, State state2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Service {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public abstract class Delegate implements Service {
            public final Service mDelegate;

            public Delegate(Service service) {
                this.mDelegate = service;
            }

            @Override // com.android.systemui.doze.DozeMachine.Service
            public final void finish() {
                this.mDelegate.finish();
            }

            @Override // com.android.systemui.doze.DozeMachine.Service
            public final void requestWakeUp(int i) {
                this.mDelegate.requestWakeUp(i);
            }

            @Override // com.android.systemui.doze.DozeMachine.Service
            public void setDozeScreenBrightness(float f) {
                this.mDelegate.setDozeScreenBrightness(f);
            }

            @Override // com.android.systemui.doze.DozeMachine.Service
            public void setDozeScreenState(int i) {
                this.mDelegate.setDozeScreenState(i);
            }
        }

        void finish();

        void requestWakeUp(int i);

        void setDozeScreenBrightness(float f);

        void setDozeScreenState(int i);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class State {
        public static final /* synthetic */ State[] $VALUES;
        public static final State DOZE;
        public static final State DOZE_AOD;
        public static final State DOZE_AOD_DOCKED;
        public static final State DOZE_AOD_MINMODE;
        public static final State DOZE_AOD_PAUSED;
        public static final State DOZE_AOD_PAUSING;
        public static final State DOZE_PULSE_DONE;
        public static final State DOZE_PULSING;
        public static final State DOZE_PULSING_AUTH_UI;
        public static final State DOZE_PULSING_BRIGHT;
        public static final State DOZE_PULSING_WITHOUT_UI;
        public static final State DOZE_REQUEST_PULSE;
        public static final State DOZE_SUSPEND_TRIGGERS;
        public static final State FINISH;
        public static final State INITIALIZED;
        public static final State UNINITIALIZED;

        static {
            State state = new State("UNINITIALIZED", 0);
            UNINITIALIZED = state;
            State state2 = new State("INITIALIZED", 1);
            INITIALIZED = state2;
            State state3 = new State("DOZE", 2);
            DOZE = state3;
            State state4 = new State("DOZE_SUSPEND_TRIGGERS", 3);
            DOZE_SUSPEND_TRIGGERS = state4;
            State state5 = new State("DOZE_AOD", 4);
            DOZE_AOD = state5;
            State state6 = new State("DOZE_REQUEST_PULSE", 5);
            DOZE_REQUEST_PULSE = state6;
            State state7 = new State("DOZE_PULSING", 6);
            DOZE_PULSING = state7;
            State state8 = new State("DOZE_PULSING_BRIGHT", 7);
            DOZE_PULSING_BRIGHT = state8;
            State state9 = new State("DOZE_PULSING_WITHOUT_UI", 8);
            DOZE_PULSING_WITHOUT_UI = state9;
            State state10 = new State("DOZE_PULSING_AUTH_UI", 9);
            DOZE_PULSING_AUTH_UI = state10;
            State state11 = new State("DOZE_PULSE_DONE", 10);
            DOZE_PULSE_DONE = state11;
            State state12 = new State("FINISH", 11);
            FINISH = state12;
            State state13 = new State("DOZE_AOD_PAUSED", 12);
            DOZE_AOD_PAUSED = state13;
            State state14 = new State("DOZE_AOD_PAUSING", 13);
            DOZE_AOD_PAUSING = state14;
            State state15 = new State("DOZE_AOD_DOCKED", 14);
            DOZE_AOD_DOCKED = state15;
            State state16 = new State("DOZE_AOD_MINMODE", 15);
            DOZE_AOD_MINMODE = state16;
            $VALUES = new State[]{state, state2, state3, state4, state5, state6, state7, state8, state9, state10, state11, state12, state13, state14, state15, state16};
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final boolean isAlwaysOn() {
            return this == DOZE_AOD || this == DOZE_AOD_DOCKED || this == DOZE_AOD_MINMODE;
        }
    }

    public DozeMachine(Service service, AmbientDisplayConfiguration ambientDisplayConfiguration, WakeLock wakeLock, WakefulnessLifecycle wakefulnessLifecycle, DozeLog dozeLog, DockManager dockManager, Optional<MinModeManager> optional, DozeHost dozeHost, Part[] partArr, UserTracker userTracker) {
        this.mDozeService = service;
        this.mAmbientDisplayConfig = ambientDisplayConfiguration;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mWakeLock = wakeLock;
        this.mDozeLog = dozeLog;
        this.mDockManager = dockManager;
        this.mMinModeManager = optional;
        this.mDozeHost = dozeHost;
        this.mParts = partArr;
        this.mUserTracker = userTracker;
        for (Part part : partArr) {
            part.setDozeMachine(this);
        }
    }

    public int getPulseReason() {
        Assert.isMainThread();
        State state = this.mState;
        Preconditions.checkState(state == State.DOZE_REQUEST_PULSE || state == State.DOZE_PULSING || state == State.DOZE_PULSING_BRIGHT || state == State.DOZE_PULSE_DONE, "must be in pulsing state, but is " + this.mState);
        return this.mPulseReason;
    }

    @Nullable
    public State getState() {
        Assert.isMainThread();
        if (this.mQueuedRequests.isEmpty()) {
            return this.mState;
        }
        Log.w("DozeMachine", "Returning null for DozeMachine.getState because there were pending transitions: " + this.mQueuedRequests);
        return null;
    }

    public final void requestState(State state, int i) {
        Assert.isMainThread();
        if (DEBUG) {
            Log.i("DozeMachine", "request: current=" + this.mState + " req=" + state, new Throwable("here"));
        }
        boolean zIsEmpty = this.mQueuedRequests.isEmpty();
        this.mQueuedRequests.add(state);
        if (!zIsEmpty) {
            return;
        }
        WakeLock wakeLock = this.mWakeLock;
        wakeLock.acquire("DozeMachine#requestState");
        int i2 = 0;
        while (true) {
            int size = this.mQueuedRequests.size();
            ArrayList arrayList = this.mQueuedRequests;
            if (i2 >= size) {
                arrayList.clear();
                wakeLock.release("DozeMachine#requestState");
                return;
            } else {
                transitionTo((State) arrayList.get(i2), i);
                i2++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void transitionTo(com.android.systemui.doze.DozeMachine.State r17, int r18) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeMachine.transitionTo(com.android.systemui.doze.DozeMachine$State, int):void");
    }

    public final void requestState(State state) {
        Preconditions.checkArgument(state != State.DOZE_REQUEST_PULSE);
        requestState(state, -1);
    }
}
