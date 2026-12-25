package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TutorialAnimationKt$$ExternalSyntheticLambda1 implements Function4 {
    public /* synthetic */ TutorialScreenConfig f$0;
    public /* synthetic */ TutorialActionState f$1;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        TutorialScreenConfig tutorialScreenConfig = this.f$0;
        TutorialActionState tutorialActionState = this.f$1;
        KClass kClass = (KClass) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1158864656, iIntValue, -1, "com.android.systemui.inputdevice.tutorial.ui.composable.TutorialAnimation.<anonymous>.<anonymous> (TutorialAnimation.kt:76)");
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(TutorialActionState.NotStarted.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(TutorialActionState.PartialSuccess.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(TutorialActionState.Error.class))) {
            composer.startReplaceGroup(1272410154);
            TutorialAnimationKt.EducationAnimation(tutorialScreenConfig.getAnimations().getEducationResId(), tutorialScreenConfig.getColors().getAnimationColors(), composer, 64);
            composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(TutorialActionState.InProgress.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(TutorialActionState.InProgressAfterError.class))) {
            composer.startReplaceGroup(1272418583);
            TutorialAnimationKt.InProgressAnimation(tutorialActionState instanceof Progress ? (Progress) tutorialActionState : null, tutorialScreenConfig.getAnimations().getEducationResId(), tutorialScreenConfig.getColors().getAnimationColors(), composer, 512);
            composer.endReplaceGroup();
        } else {
            if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(TutorialActionState.Finished.class))) {
                composer.startReplaceGroup(1272437752);
                TutorialAnimationKt.SuccessAnimation((TutorialActionState.Finished) tutorialActionState, tutorialScreenConfig.getColors().getAnimationColors(), composer, 64);
            } else {
                composer.startReplaceGroup(786294258);
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
