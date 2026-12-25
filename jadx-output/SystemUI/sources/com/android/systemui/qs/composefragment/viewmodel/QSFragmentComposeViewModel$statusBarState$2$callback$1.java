package com.android.systemui.qs.composefragment.viewmodel;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSFragmentComposeViewModel$statusBarState$2$callback$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Integer.valueOf(i));
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onUpcomingStateChanged(int i) {
        if (i == 1) {
            this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Integer.valueOf(i));
        }
    }
}
