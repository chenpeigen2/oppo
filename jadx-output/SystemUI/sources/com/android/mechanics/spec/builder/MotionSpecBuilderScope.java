package com.android.mechanics.spec.builder;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.DpRect;
import com.android.mechanics.spec.builder.Effect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface MotionSpecBuilderScope extends MotionBuilderContext {
    /* renamed from: after-_X4nJt0 */
    int mo5260after_X4nJt0(float f, Effect.PlaceableAfter placeableAfter);

    /* renamed from: after-nUw37Xg */
    int mo5261afternUw37Xg(int i, Effect.PlaceableAfter placeableAfter);

    /* renamed from: at-_X4nJt0 */
    int mo5263at_X4nJt0(float f, Effect.PlaceableAt placeableAt);

    /* renamed from: before-_X4nJt0 */
    int mo5264before_X4nJt0(float f, Effect.PlaceableBefore placeableBefore);

    /* renamed from: before-nUw37Xg */
    int mo5265beforenUw37Xg(int i, Effect.PlaceableBefore placeableBefore);

    /* renamed from: between-pty0mFM */
    int mo5266betweenpty0mFM(float f, float f2, Effect.PlaceableBetween placeableBetween);

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density
    /* synthetic */ float getDensity();

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext
    /* synthetic */ MaterialSprings getEffects();

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    /* synthetic */ float getFontScale();

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext
    /* synthetic */ MaterialSprings getSpatial();

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density
    /* bridge */ /* synthetic */ default Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }
}
