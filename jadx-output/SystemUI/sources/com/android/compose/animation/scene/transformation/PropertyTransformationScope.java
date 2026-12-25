package com.android.compose.animation.scene.transformation;

import androidx.compose.material3.MotionScheme;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementStateScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PropertyTransformationScope extends Density, ElementStateScope {
    @Override // androidx.compose.ui.unit.Density
    /* synthetic */ float getDensity();

    @Override // androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    /* synthetic */ float getFontScale();

    LayoutDirection getLayoutDirection();

    MotionScheme getMotionScheme();

    /* renamed from: targetOffset-GcwITfU */
    /* synthetic */ Offset mo4860targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey);

    /* renamed from: targetSize-GG5KONw */
    /* synthetic */ IntSize mo4861targetSizeGG5KONw(ContentKey contentKey);

    /* renamed from: targetSize-MVAzaBE */
    /* synthetic */ IntSize mo4862targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey);

    @Override // androidx.compose.ui.unit.Density
    /* bridge */ /* synthetic */ default Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }
}
