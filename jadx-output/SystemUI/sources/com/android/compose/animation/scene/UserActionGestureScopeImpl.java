package com.android.compose.animation.scene;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.mechanics.UserActionGestureScope;
import com.android.mechanics.spec.builder.ComposeMotionBuilderContext;
import com.android.mechanics.spec.builder.MaterialSprings;
import com.android.mechanics.spec.builder.MotionBuilderContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class UserActionGestureScopeImpl implements UserActionGestureScope, ElementStateScope, MotionBuilderContext {
    public final /* synthetic */ ElementStateScopeImpl $$delegate_0;
    public final /* synthetic */ ComposeMotionBuilderContext $$delegate_1;
    private final SceneTransitionLayoutImpl layoutImpl;

    public UserActionGestureScopeImpl(SceneTransitionLayoutImpl sceneTransitionLayoutImpl) {
        this.$$delegate_0 = sceneTransitionLayoutImpl.getElementStateScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        this.$$delegate_1 = new ComposeMotionBuilderContext(sceneTransitionLayoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getMotionScheme(), sceneTransitionLayoutImpl.getDensity$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        this.layoutImpl = sceneTransitionLayoutImpl;
    }

    @Override // com.android.compose.animation.scene.mechanics.UserActionGestureScope, com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density
    public float getDensity() {
        return this.$$delegate_1.getDensity();
    }

    @Override // com.android.compose.animation.scene.mechanics.UserActionGestureScope, com.android.mechanics.spec.builder.MotionBuilderContext
    public MaterialSprings getEffects() {
        return this.$$delegate_1.getEffects();
    }

    @Override // com.android.compose.animation.scene.mechanics.UserActionGestureScope, com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return this.$$delegate_1.getFontScale();
    }

    @Override // com.android.compose.animation.scene.mechanics.UserActionGestureScope, com.android.mechanics.spec.builder.MotionBuilderContext
    public MaterialSprings getSpatial() {
        return this.$$delegate_1.getSpatial();
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx--R2X_6o */
    public final int mo232roundToPxR2X_6o(long j) {
        return this.$$delegate_1.$$delegate_0.mo232roundToPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx-0680j_4 */
    public final int mo233roundToPx0680j_4(float f) {
        return this.$$delegate_1.$$delegate_0.mo233roundToPx0680j_4(f);
    }

    @Override // com.android.compose.animation.scene.mechanics.UserActionGestureScope, com.android.compose.animation.scene.UserActionDistanceScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetOffset-GcwITfU */
    public Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey) {
        return this.$$delegate_0.mo4860targetOffsetGcwITfU(elementKey, contentKey);
    }

    @Override // com.android.compose.animation.scene.mechanics.UserActionGestureScope, com.android.compose.animation.scene.UserActionDistanceScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-GG5KONw */
    public IntSize mo4861targetSizeGG5KONw(ContentKey contentKey) {
        return this.$$delegate_0.mo4861targetSizeGG5KONw(contentKey);
    }

    @Override // com.android.compose.animation.scene.mechanics.UserActionGestureScope, com.android.compose.animation.scene.UserActionDistanceScope, com.android.compose.animation.scene.ElementStateScope
    /* renamed from: targetSize-MVAzaBE */
    public IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey) {
        return this.$$delegate_0.mo4862targetSizeMVAzaBE(elementKey, contentKey);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    public final float mo234toDpGaN1DYA(long j) {
        return this.$$delegate_1.$$delegate_0.mo234toDpGaN1DYA(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public final float mo235toDpu2uoSUM(float f) {
        return this.$$delegate_1.$$delegate_0.mo235toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM */
    public final long mo237toDpSizekrfVVM(long j) {
        return this.$$delegate_1.$$delegate_0.mo237toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx--R2X_6o */
    public final float mo238toPxR2X_6o(long j) {
        return this.$$delegate_1.$$delegate_0.mo238toPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx-0680j_4 */
    public final float mo239toPx0680j_4(float f) {
        return this.$$delegate_1.$$delegate_0.mo239toPx0680j_4(f);
    }

    @Override // com.android.compose.animation.scene.mechanics.UserActionGestureScope, com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density
    public Rect toRect(DpRect dpRect) {
        return this.$$delegate_1.toRect(dpRect);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ */
    public final long mo240toSizeXkaWNTQ(long j) {
        return this.$$delegate_1.$$delegate_0.mo240toSizeXkaWNTQ(j);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    public final long mo241toSp0xMU5do(float f) {
        return this.$$delegate_1.$$delegate_0.mo241toSp0xMU5do(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public final long mo242toSpkPz2Gy4(float f) {
        return this.$$delegate_1.$$delegate_0.mo242toSpkPz2Gy4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public final float mo236toDpu2uoSUM(int i) {
        return this.$$delegate_1.$$delegate_0.mo236toDpu2uoSUM(i);
    }
}
