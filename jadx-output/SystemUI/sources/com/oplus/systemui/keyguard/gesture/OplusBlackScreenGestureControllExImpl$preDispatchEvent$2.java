package com.oplus.systemui.keyguard.gesture;

import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.OplusBlackScreenGestureCallback;
import com.android.systemui.keyguard.OplusBlackScreenGestureEvent;
import com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl;
import com.oplus.systemui.subdisplay.OplusPuttUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBlackScreenGestureControllExImpl$preDispatchEvent$2 implements Runnable {
    public /* synthetic */ OplusBlackScreenGestureCallback $callback;
    public /* synthetic */ OplusBlackScreenGestureEvent $event;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusBlackScreenGestureControllExImpl this$0;

    public /* synthetic */ OplusBlackScreenGestureControllExImpl$preDispatchEvent$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (Intrinsics.areEqual(this.this$0.lastSingleTapEvent, this.$event)) {
                    this.this$0.dispatchEvent(this.$event, this.$callback);
                    this.this$0.lastSingleTapEvent = null;
                    break;
                }
                break;
            default:
                KgdLogUtil.i("OplusBlackScreenGestureControllExImpl", "dispatchEvent looping search callback, event = " + this.$event + ", switchTargetThread = true, callback = " + this.$callback);
                if (this.$callback == null) {
                    OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController = this.this$0.doubleTapController;
                    if (oplusBlackScreenGestureDoubleTapController == null) {
                        oplusBlackScreenGestureDoubleTapController = null;
                    }
                    oplusBlackScreenGestureDoubleTapController.getClass();
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("logEnableState: isSupportDoubleClick=", " inPuttMode=", "OplusBlackScreenGestureDoubleTapController-->", oplusBlackScreenGestureDoubleTapController.isSupportDoubleClick, OplusPuttUtils.INSTANCE.getInPuttMode()));
                        break;
                    }
                } else {
                    KgdLogUtil.i("OplusBlackScreenGestureControllExImpl", "dispatchEvent hit callback");
                    this.$callback.onGesture(this.$event);
                    if (this.$event.getGesture() != 23) {
                        OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl = this.this$0;
                        OplusBlackScreenGestureControllExImpl.AnonymousClass1 anonymousClass1 = new OplusBlackScreenGestureControllExImpl.AnonymousClass1(2);
                        anonymousClass1.this$0 = oplusBlackScreenGestureControllExImpl;
                        VarHandle.storeStoreFence();
                        oplusBlackScreenGestureControllExImpl.getHandlerWrapper().post(anonymousClass1);
                        break;
                    }
                }
                break;
        }
    }
}
