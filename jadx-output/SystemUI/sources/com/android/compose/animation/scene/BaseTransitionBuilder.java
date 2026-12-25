package com.android.compose.animation.scene;

import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import com.android.compose.animation.scene.transformation.Transformation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface BaseTransitionBuilder extends PropertyTransformationBuilder {
    static /* synthetic */ void fractionRange$default(BaseTransitionBuilder baseTransitionBuilder, Float f, Float f2, Easing easing, Function1 function1, int i) {
        if ((i & 1) != 0) {
            f = null;
        }
        if ((i & 2) != 0) {
            f2 = null;
        }
        if ((i & 4) != 0) {
            easing = EasingKt.getLinearEasing();
        }
        baseTransitionBuilder.fractionRange(f, f2, easing, function1);
    }

    @Override // com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void anchoredSize(ElementMatcher elementMatcher, ElementKey elementKey, boolean z, boolean z2);

    @Override // com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void anchoredTranslate(ElementMatcher elementMatcher, ElementKey elementKey);

    @Override // com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void fade(ElementMatcher elementMatcher);

    void fractionRange(Float f, Float f2, Easing easing, Function1 function1);

    UserActionDistance getDistance();

    @Override // com.android.compose.animation.scene.PropertyTransformationBuilder
    /* renamed from: scaleDraw-moWRBKg, reason: not valid java name */
    /* synthetic */ void mo4863scaleDrawmoWRBKg(ElementMatcher elementMatcher, float f, float f2, long j);

    @Override // com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void scaleSize(ElementMatcher elementMatcher, float f, float f2);

    void setDistance(UserActionDistance userActionDistance);

    @Override // com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void transformation(ElementMatcher elementMatcher, Transformation.Factory factory);

    @Override // com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void translate(ElementMatcher elementMatcher, Edge edge, boolean z);

    @Override // com.android.compose.animation.scene.PropertyTransformationBuilder
    /* renamed from: translate-VpY3zN4, reason: not valid java name */
    /* synthetic */ void mo4864translateVpY3zN4(ElementMatcher elementMatcher, float f, float f2);
}
