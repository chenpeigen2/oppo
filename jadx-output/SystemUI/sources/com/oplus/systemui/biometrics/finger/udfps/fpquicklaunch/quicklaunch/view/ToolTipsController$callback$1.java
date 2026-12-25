package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import com.android.systemui.keyguard.tips.IOplusKeyguardTipsShowCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ToolTipsController$callback$1 implements IOplusKeyguardTipsShowCallback {
    public /* synthetic */ ToolTipsController this$0;

    @Override // com.android.systemui.keyguard.tips.IOplusKeyguardTipsShowCallback
    public final void onStartTipsShow() {
        this.this$0.dismissTips();
    }
}
