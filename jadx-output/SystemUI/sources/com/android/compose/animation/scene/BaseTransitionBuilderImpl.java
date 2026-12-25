package com.android.compose.animation.scene;

import androidx.compose.animation.core.Easing;
import com.android.compose.animation.scene.transformation.AnchoredSize;
import com.android.compose.animation.scene.transformation.AnchoredTranslate;
import com.android.compose.animation.scene.transformation.DrawScale;
import com.android.compose.animation.scene.transformation.EdgeTranslate;
import com.android.compose.animation.scene.transformation.Fade;
import com.android.compose.animation.scene.transformation.ScaleSize;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.compose.animation.scene.transformation.TransformationMatcher;
import com.android.compose.animation.scene.transformation.TransformationRange;
import com.android.compose.animation.scene.transformation.Translate;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BaseTransitionBuilderImpl implements BaseTransitionBuilder {
    private UserActionDistance distance;
    private SwipeDirection intrinsicDirection;
    private TransformationRange range;
    public boolean reversed;
    private final List<TransformationMatcher> transformationMatchers = new ArrayList();

    public final void addTransformation(ElementMatcher elementMatcher, Transformation.Factory factory) {
        List<TransformationMatcher> list = this.transformationMatchers;
        TransformationRange transformationRangeReversed$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = this.range;
        if (transformationRangeReversed$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout == null) {
            transformationRangeReversed$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = null;
        } else if (this.reversed) {
            transformationRangeReversed$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = transformationRangeReversed$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.reversed$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        }
        list.add(new TransformationMatcher(elementMatcher, factory, transformationRangeReversed$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout));
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    public void anchoredSize(ElementMatcher elementMatcher, ElementKey elementKey, boolean z, boolean z2) {
        addTransformation(elementMatcher, new AnchoredSize.Factory(elementKey, z, z2));
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    public void anchoredTranslate(ElementMatcher elementMatcher, ElementKey elementKey) {
        addTransformation(elementMatcher, new AnchoredTranslate.Factory(elementKey));
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    public void fade(ElementMatcher elementMatcher) {
        addTransformation(elementMatcher, Fade.Factory.INSTANCE);
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder
    public void fractionRange(Float f, Float f2, Easing easing, Function1 function1) {
        this.range = new TransformationRange(f, f2, easing);
        function1.invoke(this);
        this.range = null;
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder
    public UserActionDistance getDistance() {
        return this.distance;
    }

    public final SwipeDirection getIntrinsicDirection() {
        return this.intrinsicDirection;
    }

    public final TransformationRange getRange() {
        return this.range;
    }

    public final boolean getReversed() {
        return this.reversed;
    }

    public final List<TransformationMatcher> getTransformationMatchers() {
        return this.transformationMatchers;
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    /* renamed from: scaleDraw-moWRBKg */
    public void mo4863scaleDrawmoWRBKg(ElementMatcher elementMatcher, float f, float f2, long j) {
        DrawScale.Factory factory = new DrawScale.Factory();
        factory.scaleX = f;
        factory.scaleY = f2;
        factory.pivot = j;
        VarHandle.storeStoreFence();
        addTransformation(elementMatcher, factory);
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    public void scaleSize(ElementMatcher elementMatcher, float f, float f2) {
        ScaleSize.Factory factory = new ScaleSize.Factory();
        factory.width = f;
        factory.height = f2;
        VarHandle.storeStoreFence();
        addTransformation(elementMatcher, factory);
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder
    public void setDistance(UserActionDistance userActionDistance) {
        this.distance = userActionDistance;
    }

    public final void setIntrinsicDirection(SwipeDirection swipeDirection) {
        this.intrinsicDirection = swipeDirection;
    }

    public final void setRange(TransformationRange transformationRange) {
        this.range = transformationRange;
    }

    public final void setReversed(boolean z) {
        this.reversed = z;
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    public void transformation(ElementMatcher elementMatcher, Transformation.Factory factory) {
        if (this.range == null) {
            addTransformation(elementMatcher, factory);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Custom transformations can not be applied inside a range");
        }
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    public void translate(ElementMatcher elementMatcher, Edge edge, boolean z) {
        addTransformation(elementMatcher, new EdgeTranslate.Factory(edge, z));
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    /* renamed from: translate-VpY3zN4 */
    public void mo4864translateVpY3zN4(ElementMatcher elementMatcher, float f, float f2) {
        Translate.Factory factory = new Translate.Factory();
        factory.x = f;
        factory.y = f2;
        VarHandle.storeStoreFence();
        addTransformation(elementMatcher, factory);
    }
}
