package com.oplus.systemui.statusbar.policy;

import android.os.Looper;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBrightnessMirrorController$primaryBouncerShowingChangedCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ OplusBrightnessMirrorController this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onPrimaryBouncerShowingChanged() {
        OplusBrightnessMirrorController oplusBrightnessMirrorController = this.this$0;
        KeyguardStateController keyguardStateController = oplusBrightnessMirrorController.keyguardStateController;
        boolean z = ((KeyguardStateControllerImpl) keyguardStateController).mPrimaryBouncerShowing;
        oplusBrightnessMirrorController.isPrimaryBouncerShowing = z;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusBrightnessMirrorController", KeyguardLogger$$ExternalSyntheticOutline0.m("onPrimaryBouncerShowingChanged: isPrimaryBouncerShowing = ", z), null, 8);
        if (!oplusBrightnessMirrorController.isPrimaryBouncerShowing) {
            ((KeyguardStateControllerImpl) keyguardStateController).removeCallback(this);
        } else if (Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            oplusBrightnessMirrorController.handleMirrorInvisible();
        }
        oplusBrightnessMirrorController.hideMirrorInner(!oplusBrightnessMirrorController.isPrimaryBouncerShowing, false);
    }
}
