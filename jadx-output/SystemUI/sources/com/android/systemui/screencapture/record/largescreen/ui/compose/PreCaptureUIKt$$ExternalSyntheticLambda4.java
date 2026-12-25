package com.android.systemui.screencapture.record.largescreen.ui.compose;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.compose.ui.geometry.Offset;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PreCaptureUIKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PreCaptureViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        PreCaptureViewModel preCaptureViewModel = this.f$0;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                preCaptureViewModel.updateRegionBoxBounds(rect);
                preCaptureViewModel.getToolbarViewModel().updateOpacityForRegionBox(false, rect);
                break;
            case 1:
                preCaptureViewModel.getToolbarViewModel().updateOpacityForRegionBox(((Boolean) obj).booleanValue(), preCaptureViewModel.getRegionBox());
                break;
            case 2:
                preCaptureViewModel.beginCapture();
                break;
            default:
                Offset offset = (Offset) obj;
                preCaptureViewModel.captureTaskAtPosition(new Point((int) Float.intBitsToFloat((int) (offset.packedValue >> 32)), (int) Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))));
                break;
        }
        return Unit.INSTANCE;
    }
}
