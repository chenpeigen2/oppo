package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.node.Ref;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.compose.LottieAnimatableImpl;
import com.airbnb.lottie.compose.LottieAnimationState;
import com.airbnb.lottie.compose.LottieCompositionResultImpl;
import com.airbnb.lottie.model.Marker;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TutorialAnimationKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String startMarker;
        Marker marker;
        Marker marker2;
        float f = 0.0f;
        switch (this.$r8$classId) {
            case 0:
                return Float.valueOf(((Boolean) ((MutableState) this.f$0).getValue()).booleanValue() ? 1.0f : ((Number) ((LottieAnimatableImpl) ((LottieAnimationState) this.f$1)).getValue()).floatValue());
            case 1:
                Ref ref = (Ref) this.f$0;
                LottieComposition lottieComposition = (LottieComposition) ((LottieCompositionResultImpl) this.f$1).getValue();
                Progress progress = (Progress) ref.getValue();
                startMarker = progress != null ? progress.getStartMarker() : null;
                if (startMarker != null) {
                    float f2 = (lottieComposition == null || (marker = lottieComposition.getMarker(startMarker)) == null) ? 0.0f : marker.startFrame;
                    if (lottieComposition != null) {
                        float f3 = lottieComposition.startFrame;
                        f = (f2 - f3) / (lottieComposition.endFrame - f3);
                    }
                }
                return Float.valueOf(f);
            default:
                Ref ref2 = (Ref) this.f$0;
                LottieComposition lottieComposition2 = (LottieComposition) ((LottieCompositionResultImpl) this.f$1).getValue();
                Progress progress2 = (Progress) ref2.getValue();
                startMarker = progress2 != null ? progress2.getEndMarker() : null;
                if (startMarker != null) {
                    float f4 = (lottieComposition2 == null || (marker2 = lottieComposition2.getMarker(startMarker)) == null) ? 0.0f : marker2.startFrame;
                    if (lottieComposition2 != null) {
                        float f5 = lottieComposition2.startFrame;
                        f = (f4 - f5) / (lottieComposition2.endFrame - f5);
                    }
                }
                return Float.valueOf(f);
        }
    }
}
