package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.unit.Velocity;
import com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda50 implements Function0 {
    public /* synthetic */ VelocityTracker f$0;
    public /* synthetic */ MediaNavigationViewModel f$1;
    public /* synthetic */ MediaKt$Navigation$1$1$sliderDragDelta$1$1 f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ MutableState f$4;
    public /* synthetic */ MutableState f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function2 onScrubFinished;
        VelocityTracker velocityTracker = this.f$0;
        MediaNavigationViewModel mediaNavigationViewModel = this.f$1;
        MediaKt$Navigation$1$1$sliderDragDelta$1$1 mediaKt$Navigation$1$1$sliderDragDelta$1$1 = this.f$2;
        int i = this.f$3;
        MutableState mutableState = this.f$4;
        MutableState mutableState2 = this.f$5;
        float fM4602getXimpl = Velocity.m4602getXimpl(velocityTracker.m3810calculateVelocity9UxMQ8M());
        if ((!((Boolean) mutableState.getValue()).booleanValue() || ((Boolean) mutableState2.getValue()).booleanValue()) && (onScrubFinished = ((MediaNavigationViewModel.Showing) mediaNavigationViewModel).getOnScrubFinished()) != null) {
            onScrubFinished.invoke(Offset.m2828boximpl(mediaKt$Navigation$1$1$sliderDragDelta$1$1.getValue()), Boolean.valueOf(Math.abs(fM4602getXimpl) < ((float) Math.abs(i))));
        }
        Boolean bool = Boolean.FALSE;
        mutableState2.setValue(bool);
        mutableState.setValue(bool);
        return Unit.INSTANCE;
    }
}
