package com.oplus.systemui.plugins.qs.customize.component;

import com.oplus.systemui.plugins.qs.customize.view.deformation.IDeformStateChanged;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSPersonalComponent$resizeCallBack$2$1 implements IDeformStateChanged {
    public /* synthetic */ OplusQSPersonalComponent this$0;

    @Override // com.oplus.systemui.plugins.qs.customize.view.deformation.IDeformStateChanged
    public final void onDeformEnd() {
        this.this$0.getDragCallbackProxy().exitDragMode();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.deformation.IDeformStateChanged
    public final void onDeformStarted() {
        this.this$0.getDragCallbackProxy().enterDragMode();
    }
}
