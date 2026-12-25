package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.material3.MotionScheme;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContent$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SmallScreenCaptureRecordContent$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setAlpha(((Number) ((State) obj2).getValue()).floatValue());
                return Unit.INSTANCE;
            default:
                MotionScheme motionScheme = (MotionScheme) obj2;
                ContentTransform contentTransform = AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(motionScheme.defaultEffectsSpec(), 2), EnterExitTransitionKt.fadeOut$default(motionScheme.defaultEffectsSpec(), 2));
                SmallScreenCaptureRecordContent$$ExternalSyntheticLambda21 smallScreenCaptureRecordContent$$ExternalSyntheticLambda21 = new SmallScreenCaptureRecordContent$$ExternalSyntheticLambda21();
                smallScreenCaptureRecordContent$$ExternalSyntheticLambda21.f$0 = motionScheme;
                VarHandle.storeStoreFence();
                return ((AnimatedContentTransitionScope) obj).using(contentTransform, AnimatedContentKt.SizeTransform$default(smallScreenCaptureRecordContent$$ExternalSyntheticLambda21, 1));
        }
    }
}
