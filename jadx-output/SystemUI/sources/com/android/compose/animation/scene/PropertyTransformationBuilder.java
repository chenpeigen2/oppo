package com.android.compose.animation.scene;

import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.transformation.Transformation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PropertyTransformationBuilder {
    /* renamed from: translate-VpY3zN4$default, reason: not valid java name */
    static /* synthetic */ void m4900translateVpY3zN4$default(PropertyTransformationBuilder propertyTransformationBuilder, ElementKey elementKey, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = Dp.m4514constructorimpl(0.0f);
        }
        if ((i & 4) != 0) {
            f2 = Dp.m4514constructorimpl(0.0f);
        }
        propertyTransformationBuilder.mo4864translateVpY3zN4(elementKey, f, f2);
    }

    void anchoredSize(ElementMatcher elementMatcher, ElementKey elementKey, boolean z, boolean z2);

    void anchoredTranslate(ElementMatcher elementMatcher, ElementKey elementKey);

    void fade(ElementMatcher elementMatcher);

    /* renamed from: scaleDraw-moWRBKg */
    void mo4863scaleDrawmoWRBKg(ElementMatcher elementMatcher, float f, float f2, long j);

    void scaleSize(ElementMatcher elementMatcher, float f, float f2);

    void transformation(ElementMatcher elementMatcher, Transformation.Factory factory);

    void translate(ElementMatcher elementMatcher, Edge edge, boolean z);

    /* renamed from: translate-VpY3zN4 */
    void mo4864translateVpY3zN4(ElementMatcher elementMatcher, float f, float f2);
}
