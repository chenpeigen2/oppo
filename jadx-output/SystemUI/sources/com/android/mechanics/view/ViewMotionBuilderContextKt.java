package com.android.mechanics.view;

import android.content.Context;
import androidx.compose.ui.unit.DensityKt;
import com.android.mechanics.spec.builder.MotionBuilderContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ViewMotionBuilderContextKt {
    public static final MotionBuilderContext expressiveViewMotionBuilderContext(float f) {
        ViewMaterialSprings$Expressive viewMaterialSprings$Expressive = ViewMaterialSprings$Expressive.INSTANCE;
        return new ViewMotionBuilderContext(viewMaterialSprings$Expressive.getSpatial(), viewMaterialSprings$Expressive.getEffects(), DensityKt.Density(f, 1.0f));
    }

    public static final MotionBuilderContext standardViewMotionBuilderContext(float f) {
        ViewMaterialSprings$Default viewMaterialSprings$Default = ViewMaterialSprings$Default.INSTANCE;
        return new ViewMotionBuilderContext(viewMaterialSprings$Default.getSpatial(), viewMaterialSprings$Default.getEffects(), DensityKt.Density(f, 1.0f));
    }

    public static final MotionBuilderContext expressiveViewMotionBuilderContext(Context context) {
        return expressiveViewMotionBuilderContext(context.getResources().getDisplayMetrics().density);
    }

    public static final MotionBuilderContext standardViewMotionBuilderContext(Context context) {
        return standardViewMotionBuilderContext(context.getResources().getDisplayMetrics().density);
    }
}
