package com.oplus.systemui.palmunlock.helper;

import android.os.PowerManager;
import androidx.lifecycle.Lifecycle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class HandUpGestureHelper$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ HandUpGestureHelper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) obj2;
                if (wakeLock.isHeld()) {
                    wakeLock.release();
                }
                break;
            case 1:
                ((HandUpGestureHelper) obj2).handUpSensorLifecycle.getLifecycleRegistry().setCurrentState(Lifecycle.State.STARTED);
                break;
            case 2:
                ((HandUpGestureHelper) obj2).screenTurnOnStateLifecycle.getLifecycleRegistry().setCurrentState(Lifecycle.State.STARTED);
                break;
            default:
                HandUpGestureHelper handUpGestureHelper = (HandUpGestureHelper) obj2;
                HandUpGestureHelper.access$removePalmDetectTimeout(handUpGestureHelper);
                handUpGestureHelper.palmUnlockRunningLifecycle.getLifecycleRegistry().setCurrentState(Lifecycle.State.STARTED);
                break;
        }
        return Unit.INSTANCE;
    }
}
