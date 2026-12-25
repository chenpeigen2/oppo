package com.oplus.sysuiinlineview.host.view;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.SurfaceControlViewHost;
import com.oplus.sysuiinlineview.ISysUiInlineCallback;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SysUiInlineHostView$inlineViewCallback$1 extends ISysUiInlineCallback.Stub {
    final /* synthetic */ SysUiInlineHostView this$0;

    public SysUiInlineHostView$inlineViewCallback$1(SysUiInlineHostView sysUiInlineHostView) {
        this.this$0 = sysUiInlineHostView;
    }

    @Override // com.oplus.sysuiinlineview.ISysUiInlineCallback
    public void onInlineViewCreate(SurfaceControlViewHost.SurfacePackage surfacePackage) {
        SysUiInlineHostView sysUiInlineHostView = this.this$0;
        SysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0 sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0 = new SysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0(0);
        sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0.f$0 = sysUiInlineHostView;
        sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0.f$1 = surfacePackage;
        VarHandle.storeStoreFence();
        sysUiInlineHostView.post(sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.sysuiinlineview.ISysUiInlineCallback
    public void onInlineViewKeyEvent(int i, KeyEvent keyEvent) {
        SysUiInlineHostView sysUiInlineHostView = this.this$0;
        SysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda1 sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda1 = new SysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda1();
        sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda1.f$0 = sysUiInlineHostView;
        sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda1.f$1 = i;
        sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda1.f$2 = keyEvent;
        VarHandle.storeStoreFence();
        sysUiInlineHostView.post(sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda1);
    }

    @Override // com.oplus.sysuiinlineview.ISysUiInlineCallback
    public void onInlineViewRequest(Bundle bundle) {
        SysUiInlineHostView sysUiInlineHostView = this.this$0;
        SysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0 sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0 = new SysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0(1);
        sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0.f$0 = sysUiInlineHostView;
        sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0.f$1 = bundle;
        VarHandle.storeStoreFence();
        sysUiInlineHostView.post(sysUiInlineHostView$inlineViewCallback$1$$ExternalSyntheticLambda0);
    }
}
