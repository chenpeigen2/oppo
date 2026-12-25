package com.android.mechanics.spec.builder;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.DpRect;
import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SemanticValue;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface EffectApplyScope extends MotionBuilderContext {
    void addSegmentHandler(SegmentKey segmentKey, Function4 function4);

    void backward(Mapping mapping, List<? extends SemanticValue> list);

    void backward(Mapping mapping, List<? extends SemanticValue> list, Function1 function1);

    void forward(Mapping mapping, SegmentHaptics segmentHaptics, List<? extends SemanticValue> list, Function1 function1);

    void forward(Mapping mapping, List<? extends SemanticValue> list);

    Mapping getBaseMapping();

    /* renamed from: getDefaultSpring-Xm82nJY, reason: not valid java name */
    long mo5243getDefaultSpringXm82nJY();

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

    void unidirectional(Mapping mapping, List<? extends SemanticValue> list);

    void unidirectional(Mapping mapping, List<? extends SemanticValue> list, Function1 function1);
}
