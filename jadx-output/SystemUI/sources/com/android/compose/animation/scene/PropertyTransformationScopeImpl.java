package com.android.compose.animation.scene;

import androidx.compose.material3.MotionScheme;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PropertyTransformationScopeImpl implements PropertyTransformationScope, ElementStateScope {
    public final /* synthetic */ ElementStateScopeImpl $$delegate_0;
    private final SceneTransitionLayoutImpl layoutImpl;

    public PropertyTransformationScopeImpl(SceneTransitionLayoutImpl sceneTransitionLayoutImpl) {
        this.$$delegate_0 = sceneTransitionLayoutImpl.getElementStateScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        this.layoutImpl = sceneTransitionLayoutImpl;
    }

    public static /* synthetic */ void getMotionScheme$annotations() {
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformationScope, androidx.compose.ui.unit.Density
    public float getDensity() {
        return this.layoutImpl.getDensity$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getDensity();
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformationScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return this.layoutImpl.getDensity$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getFontScale();
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformationScope
    public LayoutDirection getLayoutDirection() {
        return this.layoutImpl.getLayoutDirection$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformationScope
    public MotionScheme getMotionScheme() {
        return this.layoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getMotionScheme();
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformationScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetOffset-GcwITfU */
    public Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey) {
        return this.$$delegate_0.mo4860targetOffsetGcwITfU(elementKey, contentKey);
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformationScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-GG5KONw */
    public IntSize mo4861targetSizeGG5KONw(ContentKey contentKey) {
        return this.$$delegate_0.mo4861targetSizeGG5KONw(contentKey);
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformationScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-MVAzaBE */
    public IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey) {
        return this.$$delegate_0.mo4862targetSizeMVAzaBE(elementKey, contentKey);
    }

    @Override // com.android.compose.animation.scene.transformation.PropertyTransformationScope, androidx.compose.ui.unit.Density
    public /* bridge */ /* synthetic */ Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }
}
