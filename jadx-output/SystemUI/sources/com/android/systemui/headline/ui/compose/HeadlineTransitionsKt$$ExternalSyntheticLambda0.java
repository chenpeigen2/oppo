package com.android.systemui.headline.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.compose.animation.scene.ElementMatcherKt;
import com.android.compose.animation.scene.FixedDistance;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.SceneTransitionsBuilderImpl;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModelKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineTransitionsKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ HeadlineTransitionsKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 5;
        int i2 = 4;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i3 = 1;
        switch (this.$r8$classId) {
            case 0:
                ((SceneTransitionsBuilderImpl) ((SceneTransitionsBuilder) obj)).mo4906default(new HeadlineTransitionsKt$$ExternalSyntheticLambda0(i2), new HeadlineTransitionsKt$$ExternalSyntheticLambda0(i));
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
                if (!HeadlineTransitionsKt.isGoneTransition(transitionBuilder.getTransition()) && transitionBuilder.getTransition().isInitiatedByUserInput()) {
                    SceneKey sceneKey = (SceneKey) transitionBuilder.getTransition().getFromContent();
                    SceneKey sceneKey2 = (SceneKey) transitionBuilder.getTransition().getToContent();
                    ElementKey elementKeyDotToPill = HeadlineTransitionsKt.dotToPill(transitionBuilder);
                    ElementKey elementKeyPillToDot = HeadlineTransitionsKt.pillToDot(transitionBuilder);
                    transitionBuilder.transformation(elementKeyDotToPill, HeadlineTransitionsKt$headlineSwipeTransitionPreview$1.INSTANCE);
                    HeadlineTransitionsKt$headlineSwipeTransitionPreview$2 headlineTransitionsKt$headlineSwipeTransitionPreview$2 = new HeadlineTransitionsKt$headlineSwipeTransitionPreview$2(objArr == true ? 1 : 0);
                    headlineTransitionsKt$headlineSwipeTransitionPreview$2.$dotToPill = elementKeyDotToPill;
                    headlineTransitionsKt$headlineSwipeTransitionPreview$2.$toContent = sceneKey2;
                    headlineTransitionsKt$headlineSwipeTransitionPreview$2.$pillToDot = elementKeyPillToDot;
                    headlineTransitionsKt$headlineSwipeTransitionPreview$2.$fromContent = sceneKey;
                    VarHandle.storeStoreFence();
                    transitionBuilder.transformation(elementKeyDotToPill, headlineTransitionsKt$headlineSwipeTransitionPreview$2);
                    HeadlineTransitionsKt$headlineSwipeTransitionPreview$2 headlineTransitionsKt$headlineSwipeTransitionPreview$22 = new HeadlineTransitionsKt$headlineSwipeTransitionPreview$2(i3);
                    headlineTransitionsKt$headlineSwipeTransitionPreview$22.$dotToPill = elementKeyDotToPill;
                    headlineTransitionsKt$headlineSwipeTransitionPreview$22.$toContent = sceneKey;
                    headlineTransitionsKt$headlineSwipeTransitionPreview$22.$pillToDot = elementKeyPillToDot;
                    headlineTransitionsKt$headlineSwipeTransitionPreview$22.$fromContent = sceneKey2;
                    VarHandle.storeStoreFence();
                    transitionBuilder.transformation(elementKeyPillToDot, headlineTransitionsKt$headlineSwipeTransitionPreview$22);
                    HeadlineTransitionsKt$headlineSwipeTransitionPreview$2 headlineTransitionsKt$headlineSwipeTransitionPreview$23 = new HeadlineTransitionsKt$headlineSwipeTransitionPreview$2(2);
                    headlineTransitionsKt$headlineSwipeTransitionPreview$23.$dotToPill = elementKeyPillToDot;
                    headlineTransitionsKt$headlineSwipeTransitionPreview$23.$toContent = sceneKey;
                    headlineTransitionsKt$headlineSwipeTransitionPreview$23.$pillToDot = elementKeyDotToPill;
                    headlineTransitionsKt$headlineSwipeTransitionPreview$23.$fromContent = sceneKey2;
                    VarHandle.storeStoreFence();
                    transitionBuilder.transformation(elementKeyPillToDot, headlineTransitionsKt$headlineSwipeTransitionPreview$23);
                    ElementMatcher elementMatcherAppearingDot = HeadlineTransitionsKt.appearingDot(transitionBuilder);
                    Float fValueOf = Float.valueOf(0.5f);
                    HeadlineTransitionsKt$$ExternalSyntheticLambda3 headlineTransitionsKt$$ExternalSyntheticLambda3 = new HeadlineTransitionsKt$$ExternalSyntheticLambda3(1);
                    headlineTransitionsKt$$ExternalSyntheticLambda3.f$0 = elementMatcherAppearingDot;
                    VarHandle.storeStoreFence();
                    BaseTransitionBuilder.fractionRange$default(transitionBuilder, fValueOf, null, null, headlineTransitionsKt$$ExternalSyntheticLambda3, 6);
                    ElementMatcher elementMatcherDisappearingDot = HeadlineTransitionsKt.disappearingDot(transitionBuilder);
                    transitionBuilder.mo4864translateVpY3zN4(elementMatcherDisappearingDot, Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.0f));
                    HeadlineTransitionsKt$$ExternalSyntheticLambda3 headlineTransitionsKt$$ExternalSyntheticLambda32 = new HeadlineTransitionsKt$$ExternalSyntheticLambda3(2);
                    headlineTransitionsKt$$ExternalSyntheticLambda32.f$0 = elementMatcherDisappearingDot;
                    VarHandle.storeStoreFence();
                    BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, fValueOf, null, headlineTransitionsKt$$ExternalSyntheticLambda32, 5);
                    transitionBuilder.fade(ElementMatcherKt.and(ElementKey.Companion.withIdentity(new HeadlineTransitionsKt$$ExternalSyntheticLambda0(i3)), ElementMatcherKt.inContent(transitionBuilder.getTransition().getFromContent())));
                }
                break;
            default:
                TransitionBuilder transitionBuilder2 = (TransitionBuilder) obj;
                Float fValueOf2 = Float.valueOf(0.5f);
                if (HeadlineTransitionsKt.isGoneTransition(transitionBuilder2.getTransition())) {
                    transitionBuilder2.setSpec(AnimationSpecKt.spring$default(1.0f, 200.0f, null, 4));
                    ElementMatcher elementMatcherOr = ElementMatcherKt.or(HeadlineTransitionsKt.appearingDot(transitionBuilder2), HeadlineTransitionsKt.disappearingDot(transitionBuilder2));
                    transitionBuilder2.fade(elementMatcherOr);
                    transitionBuilder2.mo4863scaleDrawmoWRBKg(elementMatcherOr, 0.0f, 0.0f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                    ElementKey.Companion companion = ElementKey.Companion;
                    ElementMatcher elementMatcherAnd = ElementMatcherKt.and(companion.withIdentity(new HeadlineTransitionsKt$$ExternalSyntheticLambda0(i3)), ElementMatcherKt.inContent(transitionBuilder2.getTransition().getFromContent()));
                    HeadlineTransitionsKt$$ExternalSyntheticLambda3 headlineTransitionsKt$$ExternalSyntheticLambda33 = new HeadlineTransitionsKt$$ExternalSyntheticLambda3(0);
                    headlineTransitionsKt$$ExternalSyntheticLambda33.f$0 = elementMatcherAnd;
                    VarHandle.storeStoreFence();
                    BaseTransitionBuilder.fractionRange$default(transitionBuilder2, null, fValueOf2, null, headlineTransitionsKt$$ExternalSyntheticLambda33, 5);
                    ElementMatcher elementMatcherAnd2 = ElementMatcherKt.and(companion.withIdentity(new HeadlineTransitionsKt$$ExternalSyntheticLambda0(i3)), ElementMatcherKt.inContent(transitionBuilder2.getTransition().getToContent()));
                    HeadlineTransitionsKt$$ExternalSyntheticLambda3 headlineTransitionsKt$$ExternalSyntheticLambda34 = new HeadlineTransitionsKt$$ExternalSyntheticLambda3(3);
                    headlineTransitionsKt$$ExternalSyntheticLambda34.f$0 = elementMatcherAnd2;
                    VarHandle.storeStoreFence();
                    BaseTransitionBuilder.fractionRange$default(transitionBuilder2, fValueOf2, null, null, headlineTransitionsKt$$ExternalSyntheticLambda34, 6);
                } else if (transitionBuilder2.getTransition().isInitiatedByUserInput()) {
                    transitionBuilder2.setSpec(AnimationSpecKt.tween$default(500, 0, null, 6));
                    float fM4514constructorimpl = Dp.m4514constructorimpl(200.0f);
                    FixedDistance fixedDistance = new FixedDistance();
                    fixedDistance.distance = fM4514constructorimpl;
                    VarHandle.storeStoreFence();
                    transitionBuilder2.setDistance(fixedDistance);
                    SceneKey sceneKey3 = (SceneKey) transitionBuilder2.getTransition().getFromContent();
                    ElementKey elementKeyM5791toPillElementKey83vuf1w = HeadlineTransitionsKt.m5791toPillElementKey83vuf1w(HeadlineViewModelKt.toHeadlineItemKey((SceneKey) transitionBuilder2.getTransition().getToContent()));
                    ElementMatcher elementMatcherAppearingDot2 = HeadlineTransitionsKt.appearingDot(transitionBuilder2);
                    HeadlineTransitionsKt$headlineSwipeTransitionAfterRelease$1 headlineTransitionsKt$headlineSwipeTransitionAfterRelease$1 = new HeadlineTransitionsKt$headlineSwipeTransitionAfterRelease$1();
                    headlineTransitionsKt$headlineSwipeTransitionAfterRelease$1.$dotToPill = elementKeyM5791toPillElementKey83vuf1w;
                    headlineTransitionsKt$headlineSwipeTransitionAfterRelease$1.$fromContent = sceneKey3;
                    VarHandle.storeStoreFence();
                    transitionBuilder2.transformation(elementMatcherAppearingDot2, headlineTransitionsKt$headlineSwipeTransitionAfterRelease$1);
                    ElementMatcher elementMatcherAnd3 = ElementMatcherKt.and(ElementKey.Companion.withIdentity(new HeadlineTransitionsKt$$ExternalSyntheticLambda0(i3)), ElementMatcherKt.inContent(transitionBuilder2.getTransition().getToContent()));
                    HeadlineTransitionsKt$$ExternalSyntheticLambda3 headlineTransitionsKt$$ExternalSyntheticLambda35 = new HeadlineTransitionsKt$$ExternalSyntheticLambda3(8);
                    headlineTransitionsKt$$ExternalSyntheticLambda35.f$0 = elementMatcherAnd3;
                    VarHandle.storeStoreFence();
                    BaseTransitionBuilder.fractionRange$default(transitionBuilder2, fValueOf2, null, null, headlineTransitionsKt$$ExternalSyntheticLambda35, 6);
                    HeadlineTransitionsKt.interpolatePillSizeAndOffset(transitionBuilder2, HeadlineTransitionsKt.dotToPill(transitionBuilder2));
                    HeadlineTransitionsKt.interpolatePillSizeAndOffset(transitionBuilder2, HeadlineTransitionsKt.pillToDot(transitionBuilder2));
                } else {
                    transitionBuilder2.setSpec(AnimationSpecKt.tween$default(500, 0, null, 6));
                    ElementKey.Companion companion2 = ElementKey.Companion;
                    ElementMatcher elementMatcherAnd4 = ElementMatcherKt.and(companion2.withIdentity(new HeadlineTransitionsKt$$ExternalSyntheticLambda0(i3)), ElementMatcherKt.inContent(transitionBuilder2.getTransition().getFromContent()));
                    Float fValueOf3 = Float.valueOf(0.35f);
                    HeadlineTransitionsKt$$ExternalSyntheticLambda3 headlineTransitionsKt$$ExternalSyntheticLambda36 = new HeadlineTransitionsKt$$ExternalSyntheticLambda3(4);
                    headlineTransitionsKt$$ExternalSyntheticLambda36.f$0 = elementMatcherAnd4;
                    VarHandle.storeStoreFence();
                    BaseTransitionBuilder.fractionRange$default(transitionBuilder2, null, fValueOf3, null, headlineTransitionsKt$$ExternalSyntheticLambda36, 5);
                    ElementMatcher elementMatcherAnd5 = ElementMatcherKt.and(companion2.withIdentity(new HeadlineTransitionsKt$$ExternalSyntheticLambda0(i3)), ElementMatcherKt.inContent(transitionBuilder2.getTransition().getToContent()));
                    Float fValueOf4 = Float.valueOf(0.65f);
                    HeadlineTransitionsKt$$ExternalSyntheticLambda3 headlineTransitionsKt$$ExternalSyntheticLambda37 = new HeadlineTransitionsKt$$ExternalSyntheticLambda3(5);
                    headlineTransitionsKt$$ExternalSyntheticLambda37.f$0 = elementMatcherAnd5;
                    VarHandle.storeStoreFence();
                    BaseTransitionBuilder.fractionRange$default(transitionBuilder2, fValueOf4, null, null, headlineTransitionsKt$$ExternalSyntheticLambda37, 6);
                    ElementMatcher elementMatcherAppearingDot3 = HeadlineTransitionsKt.appearingDot(transitionBuilder2);
                    HeadlineTransitionsKt$headlineTransition$3 headlineTransitionsKt$headlineTransition$3 = new HeadlineTransitionsKt$headlineTransition$3(objArr2 == true ? 1 : 0);
                    headlineTransitionsKt$headlineTransition$3.$this_headlineTransition = transitionBuilder2;
                    VarHandle.storeStoreFence();
                    transitionBuilder2.transformation(elementMatcherAppearingDot3, headlineTransitionsKt$headlineTransition$3);
                    HeadlineTransitionsKt$$ExternalSyntheticLambda3 headlineTransitionsKt$$ExternalSyntheticLambda38 = new HeadlineTransitionsKt$$ExternalSyntheticLambda3(6);
                    headlineTransitionsKt$$ExternalSyntheticLambda38.f$0 = elementMatcherAppearingDot3;
                    VarHandle.storeStoreFence();
                    BaseTransitionBuilder.fractionRange$default(transitionBuilder2, fValueOf2, null, null, headlineTransitionsKt$$ExternalSyntheticLambda38, 6);
                    ElementMatcher elementMatcherDisappearingDot2 = HeadlineTransitionsKt.disappearingDot(transitionBuilder2);
                    HeadlineTransitionsKt$headlineTransition$3 headlineTransitionsKt$headlineTransition$32 = new HeadlineTransitionsKt$headlineTransition$3(i3);
                    headlineTransitionsKt$headlineTransition$32.$this_headlineTransition = transitionBuilder2;
                    VarHandle.storeStoreFence();
                    transitionBuilder2.transformation(elementMatcherDisappearingDot2, headlineTransitionsKt$headlineTransition$32);
                    HeadlineTransitionsKt$$ExternalSyntheticLambda3 headlineTransitionsKt$$ExternalSyntheticLambda39 = new HeadlineTransitionsKt$$ExternalSyntheticLambda3(7);
                    headlineTransitionsKt$$ExternalSyntheticLambda39.f$0 = elementMatcherDisappearingDot2;
                    VarHandle.storeStoreFence();
                    BaseTransitionBuilder.fractionRange$default(transitionBuilder2, null, fValueOf2, null, headlineTransitionsKt$$ExternalSyntheticLambda39, 5);
                    HeadlineTransitionsKt.interpolatePillSizeAndOffset(transitionBuilder2, HeadlineTransitionsKt.dotToPill(transitionBuilder2));
                    HeadlineTransitionsKt.interpolatePillSizeAndOffset(transitionBuilder2, HeadlineTransitionsKt.pillToDot(transitionBuilder2));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
