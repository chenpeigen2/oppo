package com.oplus.sysuiinlineview.host.view;

import androidx.core.view.ViewCompat;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SysUiInlineHostView$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SysUiInlineHostView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SysUiInlineHostView sysUiInlineHostView = this.f$0;
        int i = SysUiInlineHostView.$r8$clinit;
        sysUiInlineHostView.showView(sysUiInlineHostView.getPreviewView());
        sysUiInlineHostView.onHostViewCreate();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (sysUiInlineHostView.isLaidOut() && !sysUiInlineHostView.isLayoutRequested()) {
            sysUiInlineHostView.onHostViewLayout();
            return;
        }
        SysUiInlineHostView$onBinderDied$$inlined$doOnLayout$1 sysUiInlineHostView$onBinderDied$$inlined$doOnLayout$1 = new SysUiInlineHostView$onBinderDied$$inlined$doOnLayout$1();
        sysUiInlineHostView$onBinderDied$$inlined$doOnLayout$1.this$0 = sysUiInlineHostView;
        VarHandle.storeStoreFence();
        sysUiInlineHostView.addOnLayoutChangeListener(sysUiInlineHostView$onBinderDied$$inlined$doOnLayout$1);
    }
}
