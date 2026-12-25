package com.oplus.systemui.keyguard.gesture;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBlackScreenGestureDoubleTapController$mMultiUserListener$1 implements IMultiUserListener {
    public /* synthetic */ OplusBlackScreenGestureDoubleTapController this$0;

    @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
    public final void onSwitched(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onSwitched: currentUserId=", "OplusBlackScreenGestureDoubleTapController");
        OplusBlackScreenGestureDoubleTapController.access$adjustDoubleClickEnabled(this.this$0, i);
    }
}
