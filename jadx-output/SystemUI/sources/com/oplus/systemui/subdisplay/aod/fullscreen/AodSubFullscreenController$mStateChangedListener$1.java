package com.oplus.systemui.subdisplay.aod.fullscreen;

import android.os.Handler;
import android.os.Trace;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.OplusDozeServiceExImpl;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodSubFullscreenController$mStateChangedListener$1 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ AodSubFullscreenController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.aod.fullscreen.AodSubFullscreenController$mStateChangedListener$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AodSubFullscreenController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    Trace.traceBegin(8L, "AODFullscreenDeviceClose");
                    ((OplusDozeServiceExImpl) ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService()).removeDreamWindow();
                    LogUtil.i$default(LogUtil.TAG_AOD, "AodSubFullscreenController", "display change state", null, 8);
                    AODDisplayUtil aODDisplayUtil = this.this$0.mAODDisplayUtil;
                    if (aODDisplayUtil == null) {
                        aODDisplayUtil = null;
                    }
                    aODDisplayUtil.setBlockRequestState(false);
                    AODDisplayUtil aODDisplayUtil2 = this.this$0.mAODDisplayUtil;
                    (aODDisplayUtil2 != null ? aODDisplayUtil2 : null).requestScreenState(1, 1000, "AodSubFullscreenController");
                    this.this$0.mLastState = 1;
                    this.this$0.onDreamingStarted();
                    Trace.traceEnd(8L);
                    break;
                default:
                    Trace.traceBegin(8L, "AODFullscreenDeviceOpen");
                    this.this$0.onDreamingStopped();
                    Trace.traceEnd(8L);
                    break;
            }
        }
    }

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        LogUtil.i$default(LogUtil.TAG_AOD, "AodSubFullscreenController", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "device state changed: "), null, 8);
        if (DeviceStateController.getInstance().getLastState() == 101) {
            LogUtil.i$default(LogUtil.TAG_AOD, "AodSubFullscreenController", "device state changed, last state is sub screen open only", null, 8);
            return;
        }
        Trace.traceBegin(8L, "AODFullscreenDeviceStateChange");
        if (i == 0) {
            this.this$0.deviceState = 0;
            Handler handler = this.this$0.mHandler;
            AodSubFullscreenController aodSubFullscreenController = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = aodSubFullscreenController;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(anonymousClass1);
        } else if (3 == i) {
            this.this$0.deviceState = 3;
            Handler handler2 = this.this$0.mHandler;
            AodSubFullscreenController aodSubFullscreenController2 = this.this$0;
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.this$0 = aodSubFullscreenController2;
            VarHandle.storeStoreFence();
            handler2.postAtFrontOfQueue(anonymousClass12);
        }
        Trace.traceEnd(8L);
    }
}
