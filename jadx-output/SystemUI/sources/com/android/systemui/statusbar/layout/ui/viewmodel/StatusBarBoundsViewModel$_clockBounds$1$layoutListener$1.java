package com.android.systemui.statusbar.layout.ui.viewmodel;

import android.view.View;
import com.android.systemui.util.ConvenienceExtensionsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarBoundsViewModel$_clockBounds$1$layoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarBoundsViewModel this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.$r8$classId) {
            case 0:
                this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.clockView));
                break;
            default:
                this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.startSideContainerView));
                break;
        }
    }
}
