package com.oplus.systemui.keyguard.clockstyle;

import android.os.Handler;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockControllerImpl$aodStyleTypeChangedListener$1 implements IObserverListener, DeviceStateController.StateChangedListener {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        Handler handler = keyguardStyleClockControllerImpl.mainHandler;
        KeyguardStyleClockControllerImpl.AnonymousClass5 anonymousClass5 = new KeyguardStyleClockControllerImpl.AnonymousClass5(2);
        anonymousClass5.this$0 = keyguardStyleClockControllerImpl;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass5);
    }

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isDragonfly() && i == 3) {
            this.this$0.pendingUnfoldScreenOn = true;
            KgdLogUtil.i("KeyguardStyleClockController", "[onStateChanged] armed pendingUnfoldScreenOn");
        }
        Handler handler = this.this$0.mainHandler;
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        KeyguardStyleClockControllerImpl.AnonymousClass5 anonymousClass5 = new KeyguardStyleClockControllerImpl.AnonymousClass5(3);
        anonymousClass5.this$0 = keyguardStyleClockControllerImpl;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass5);
    }
}
