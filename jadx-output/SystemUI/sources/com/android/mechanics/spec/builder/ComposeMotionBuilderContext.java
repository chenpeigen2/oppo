package com.android.mechanics.spec.builder;

import androidx.compose.material3.MotionScheme;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import com.android.mechanics.spring.MaterialSpringParametersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ComposeMotionBuilderContext implements MotionBuilderContext, Density {
    public final /* synthetic */ Density $$delegate_0;
    private final MaterialSprings effects;
    private final MaterialSprings spatial;

    public ComposeMotionBuilderContext(MotionScheme motionScheme, Density density) {
        this.$$delegate_0 = density;
        this.spatial = new MaterialSprings(MaterialSpringParametersKt.SpringParameters(motionScheme.defaultSpatialSpec()), MaterialSpringParametersKt.SpringParameters(motionScheme.fastSpatialSpec()), MaterialSpringParametersKt.SpringParameters(motionScheme.slowSpatialSpec()), 1.0f);
        this.effects = new MaterialSprings(MaterialSpringParametersKt.SpringParameters(motionScheme.defaultEffectsSpec()), MaterialSpringParametersKt.SpringParameters(motionScheme.fastEffectsSpec()), MaterialSpringParametersKt.SpringParameters(motionScheme.slowEffectsSpec()), 0.01f);
    }

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density
    public float getDensity() {
        return this.$$delegate_0.getDensity();
    }

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext
    public MaterialSprings getEffects() {
        return this.effects;
    }

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return this.$$delegate_0.getFontScale();
    }

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext
    public MaterialSprings getSpatial() {
        return this.spatial;
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx--R2X_6o */
    public final int mo232roundToPxR2X_6o(long j) {
        return this.$$delegate_0.mo232roundToPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx-0680j_4 */
    public final int mo233roundToPx0680j_4(float f) {
        return this.$$delegate_0.mo233roundToPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    public final float mo234toDpGaN1DYA(long j) {
        return this.$$delegate_0.mo234toDpGaN1DYA(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public final float mo235toDpu2uoSUM(float f) {
        return this.$$delegate_0.mo235toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM */
    public final long mo237toDpSizekrfVVM(long j) {
        return this.$$delegate_0.mo237toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx--R2X_6o */
    public final float mo238toPxR2X_6o(long j) {
        return this.$$delegate_0.mo238toPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx-0680j_4 */
    public final float mo239toPx0680j_4(float f) {
        return this.$$delegate_0.mo239toPx0680j_4(f);
    }

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density
    public Rect toRect(DpRect dpRect) {
        return this.$$delegate_0.toRect(dpRect);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ */
    public final long mo240toSizeXkaWNTQ(long j) {
        return this.$$delegate_0.mo240toSizeXkaWNTQ(j);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    public final long mo241toSp0xMU5do(float f) {
        return this.$$delegate_0.mo241toSp0xMU5do(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public final long mo242toSpkPz2Gy4(float f) {
        return this.$$delegate_0.mo242toSpkPz2Gy4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public final float mo236toDpu2uoSUM(int i) {
        return this.$$delegate_0.mo236toDpu2uoSUM(i);
    }
}
