package com.oplus.keyguard.security.view;

import com.android.systemui.statusbar.OlockStateUtil;
import com.oplus.keyguard.security.view.OplusKeyguardInputView;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardInputView$olockStateCallback$1 implements OlockStateUtil.IOlockStateChangedCallback {
    public /* synthetic */ OplusKeyguardInputView this$0;

    @Override // com.android.systemui.statusbar.OlockStateUtil.IOlockStateChangedCallback
    public final void onOlockStateChanged(boolean z) {
        if (z) {
            return;
        }
        OplusKeyguardInputView oplusKeyguardInputView = this.this$0;
        OplusKeyguardInputView.AnonymousClass1 anonymousClass1 = new OplusKeyguardInputView.AnonymousClass1(1);
        anonymousClass1.this$0 = oplusKeyguardInputView;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }
}
