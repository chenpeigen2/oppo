package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBarContentInsetsViewModel$contentArea$1$listener$1 implements StatusBarContentInsetsChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ StatusBarContentInsetsViewModel this$0;

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener
    public final void onStatusBarContentInsetsChanged() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(this.this$0.statusBarContentInsetsProvider.getStatusBarContentAreaForCurrentRotation());
    }
}
