package com.android.systemui.statusbar.ui.viewmodel;

import android.graphics.Rect;
import android.view.View;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import com.android.systemui.util.ConvenienceExtensionsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarRegionSamplingViewModel this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.$r8$classId) {
            case 0:
                ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
                View view2 = this.this$0.endSideContainerView;
                View view3 = this.this$0.endSideIconView;
                Rect boundsOnScreen = ConvenienceExtensionsKt.getBoundsOnScreen(view2);
                boundsOnScreen.top = ConvenienceExtensionsKt.getBoundsOnScreen(view3).bottom;
                Rect boundsOnScreen2 = ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.endSideContainerView);
                boundsOnScreen2.top = 0;
                producerScope.mo11133trySendJP2dKIU(new StatusBarRegionSamplingViewModel.Bounds(boundsOnScreen, boundsOnScreen2));
                break;
            default:
                ProducerScope producerScope2 = this.$$this$conflatedCallbackFlow;
                View view4 = this.this$0.startSideContainerView;
                View view5 = this.this$0.startSideIconView;
                Rect boundsOnScreen3 = ConvenienceExtensionsKt.getBoundsOnScreen(view4);
                boundsOnScreen3.top = ConvenienceExtensionsKt.getBoundsOnScreen(view5).bottom;
                Rect boundsOnScreen4 = ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.startSideContainerView);
                boundsOnScreen4.top = 0;
                producerScope2.mo11133trySendJP2dKIU(new StatusBarRegionSamplingViewModel.Bounds(boundsOnScreen3, boundsOnScreen4));
                break;
        }
    }
}
