package com.android.systemui.scene.ui.composable.transitions;

import android.os.Build;
import android.util.Log;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.gestures.Orientation;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.UserActionDistance;
import com.android.compose.animation.scene.UserActionDistanceScope;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.systemui.bouncer.ui.composable.Bouncer$Elements;
import com.android.systemui.scene.ui.viewmodel.ToBouncerTransitionViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.time.Duration;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ToBouncerTransitionKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final String TAG = "ToBouncerTransition";
    private static final TwoWayConverter YOffsetVectorConverter = VectorConvertersKt.TwoWayConverter(new ToBouncerTransitionKt$$ExternalSyntheticLambda0(0), new ToBouncerTransitionKt$$ExternalSyntheticLambda0(1));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.composable.transitions.ToBouncerTransitionKt$toBouncerTransition$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserActionDistance {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // com.android.compose.animation.scene.UserActionDistance
        public final float absoluteDistance(UserActionDistanceScope userActionDistanceScope, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
            if (userActionDistanceScope.mo4861targetSizeGG5KONw(contentKey) != null) {
                return ((int) (r0.packedValue & 4294967295L)) * 0.5f;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getCanLog() {
        return Log.isLoggable(TAG, 3) || Build.IS_ENG;
    }

    public static final void toBouncerTransition(TransitionBuilder transitionBuilder, ToBouncerTransitionViewModel toBouncerTransitionViewModel) {
        int i = 0;
        transitionBuilder.setSpec(AnimationSpecKt.tween$default(250, 0, null, 6));
        transitionBuilder.setDistance(AnonymousClass1.INSTANCE);
        Bouncer$Elements bouncer$Elements = Bouncer$Elements.INSTANCE;
        transitionBuilder.fade(bouncer$Elements.getBackground());
        float fM11083getInWholeMillisecondsimpl = Duration.m11083getInWholeMillisecondsimpl(toBouncerTransitionViewModel.m6575getDelayForPassiveAuthUwyO8pc()) / (Duration.m11083getInWholeMillisecondsimpl(toBouncerTransitionViewModel.m6575getDelayForPassiveAuthUwyO8pc()) + 250);
        int i2 = 2;
        if (!toBouncerTransitionViewModel.shouldDelayBouncerContent()) {
            PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, bouncer$Elements.getContent(), 0.0f, FromBouncerTransitionKt.getBOUNCER_INITIAL_TRANSLATION(), 2);
            transitionBuilder.fade(bouncer$Elements.getContent());
            return;
        }
        ElementKey content = bouncer$Elements.getContent();
        long jM6575getDelayForPassiveAuthUwyO8pc = toBouncerTransitionViewModel.m6575getDelayForPassiveAuthUwyO8pc();
        PropertyTransformation.Property.Alpha alpha = PropertyTransformation.Property.Alpha.INSTANCE;
        ToBouncerTransitionKt$$ExternalSyntheticLambda0 toBouncerTransitionKt$$ExternalSyntheticLambda0 = new ToBouncerTransitionKt$$ExternalSyntheticLambda0(i2);
        ToBouncerTransitionKt$$ExternalSyntheticLambda0 toBouncerTransitionKt$$ExternalSyntheticLambda02 = new ToBouncerTransitionKt$$ExternalSyntheticLambda0(3);
        TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ToBouncerTransitionKt$$ExternalSyntheticLambda4 toBouncerTransitionKt$$ExternalSyntheticLambda4 = new ToBouncerTransitionKt$$ExternalSyntheticLambda4(i);
        toBouncerTransitionKt$$ExternalSyntheticLambda4.f$0 = fM11083getInWholeMillisecondsimpl;
        VarHandle.storeStoreFence();
        transitionBuilder.transformation(content, new PassiveAuthDelayPropertyTransformationFactory(jM6575getDelayForPassiveAuthUwyO8pc, alpha, toBouncerTransitionKt$$ExternalSyntheticLambda0, toBouncerTransitionKt$$ExternalSyntheticLambda02, vectorConverter, toBouncerTransitionKt$$ExternalSyntheticLambda4));
        ElementKey content2 = bouncer$Elements.getContent();
        long jM6575getDelayForPassiveAuthUwyO8pc2 = toBouncerTransitionViewModel.m6575getDelayForPassiveAuthUwyO8pc();
        PropertyTransformation.Property.Offset offset = PropertyTransformation.Property.Offset.INSTANCE;
        ToBouncerTransitionKt$$ExternalSyntheticLambda0 toBouncerTransitionKt$$ExternalSyntheticLambda03 = new ToBouncerTransitionKt$$ExternalSyntheticLambda0(4);
        ToBouncerTransitionKt$$ExternalSyntheticLambda0 toBouncerTransitionKt$$ExternalSyntheticLambda04 = new ToBouncerTransitionKt$$ExternalSyntheticLambda0(5);
        TwoWayConverter twoWayConverter = YOffsetVectorConverter;
        ToBouncerTransitionKt$$ExternalSyntheticLambda4 toBouncerTransitionKt$$ExternalSyntheticLambda42 = new ToBouncerTransitionKt$$ExternalSyntheticLambda4(1);
        toBouncerTransitionKt$$ExternalSyntheticLambda42.f$0 = fM11083getInWholeMillisecondsimpl;
        VarHandle.storeStoreFence();
        transitionBuilder.transformation(content2, new PassiveAuthDelayPropertyTransformationFactory(jM6575getDelayForPassiveAuthUwyO8pc2, offset, toBouncerTransitionKt$$ExternalSyntheticLambda03, toBouncerTransitionKt$$ExternalSyntheticLambda04, twoWayConverter, toBouncerTransitionKt$$ExternalSyntheticLambda42));
    }
}
