package com.android.compose.animation.scene.mechanics;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.UserActionDistanceScope;
import com.android.mechanics.spec.builder.MaterialSprings;
import com.android.mechanics.spec.builder.MotionBuilderContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface UserActionGestureScope extends MotionBuilderContext, UserActionDistanceScope {
    @Override // com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density
    /* synthetic */ float getDensity();

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext
    /* synthetic */ MaterialSprings getEffects();

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    /* synthetic */ float getFontScale();

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext
    /* synthetic */ MaterialSprings getSpatial();

    /* renamed from: targetOffset-GcwITfU */
    /* synthetic */ Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey);

    /* renamed from: targetSize-GG5KONw */
    /* synthetic */ IntSize mo4861targetSizeGG5KONw(ContentKey contentKey);

    /* renamed from: targetSize-MVAzaBE */
    /* synthetic */ IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey);

    @Override // com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density
    /* bridge */ /* synthetic */ default Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }
}
