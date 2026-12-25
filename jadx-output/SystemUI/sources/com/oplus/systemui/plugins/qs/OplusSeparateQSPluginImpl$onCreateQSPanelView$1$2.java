package com.oplus.systemui.plugins.qs;

import android.view.View;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusSeparateQSPluginImpl$onCreateQSPanelView$1$2 implements View.OnAttachStateChangeListener {
    public /* synthetic */ OplusSeparateQSPluginImpl this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (Intrinsics.areEqual(this.this$0.qsPanelView, view)) {
            this.this$0.qsPanelView = null;
            this.this$0.qsPanelViewController = null;
        }
        LogUtil.i$default(LogUtil.TAG_QS, "OplusSeparateQSPluginImpl", "qsPanelView detach", null, 8);
    }
}
