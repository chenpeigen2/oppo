package com.android.systemui.keyguard;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.TraceNameSupplier;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class KeyguardLifecyclesDispatcher {
    public final KeyguardLifecycleHandler mHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class KeyguardLifecycleHandler extends Handler {
        public ScreenLifecycle mScreenLifecycle;
        public WakefulnessLifecycle mWakefulnessLifecycle;

        public final String getTraceName(Message message) {
            String str;
            if ((message.getCallback() instanceof TraceNameSupplier) || message.getCallback() != null) {
                return super.getTraceName(message);
            }
            switch (message.what) {
                case 0:
                    str = "SCREEN_TURNING_ON";
                    break;
                case 1:
                    str = "SCREEN_TURNED_ON";
                    break;
                case 2:
                    str = "SCREEN_TURNING_OFF";
                    break;
                case 3:
                    str = "SCREEN_TURNED_OFF";
                    break;
                case 4:
                    str = "STARTED_WAKING_UP";
                    break;
                case 5:
                    str = "FINISHED_WAKING_UP";
                    break;
                case 6:
                    str = "STARTED_GOING_TO_SLEEP";
                    break;
                case 7:
                    str = "FINISHED_GOING_TO_SLEEP";
                    break;
                default:
                    str = "UNKNOWN";
                    break;
            }
            return "KeyguardLifecycleHandler#".concat(str);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ScreenLifecycle screenLifecycle = this.mScreenLifecycle;
            WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
            switch (message.what) {
                case 0:
                    screenLifecycle.dispatchScreenTurningOn();
                    break;
                case 1:
                    screenLifecycle.dispatchScreenTurnedOn();
                    break;
                case 2:
                    screenLifecycle.dispatchScreenTurningOff();
                    break;
                case 3:
                    screenLifecycle.dispatchScreenTurnedOff();
                    break;
                case 4:
                    wakefulnessLifecycle.dispatchStartedWakingUp(message.arg1);
                    break;
                case 5:
                    wakefulnessLifecycle.dispatchFinishedWakingUp();
                    break;
                case 6:
                    wakefulnessLifecycle.dispatchStartedGoingToSleep(message.arg1);
                    break;
                case 7:
                    wakefulnessLifecycle.dispatchFinishedGoingToSleep$1();
                    break;
                default:
                    Gson$$ExternalSyntheticBUOutline0.m(message, "Unknown message: ");
                    break;
            }
        }
    }

    public KeyguardLifecyclesDispatcher(Looper looper, ScreenLifecycle screenLifecycle, WakefulnessLifecycle wakefulnessLifecycle) {
        KeyguardLifecycleHandler keyguardLifecycleHandler = new KeyguardLifecycleHandler(looper);
        keyguardLifecycleHandler.mScreenLifecycle = screenLifecycle;
        keyguardLifecycleHandler.mWakefulnessLifecycle = wakefulnessLifecycle;
        VarHandle.storeStoreFence();
        this.mHandler = keyguardLifecycleHandler;
    }
}
