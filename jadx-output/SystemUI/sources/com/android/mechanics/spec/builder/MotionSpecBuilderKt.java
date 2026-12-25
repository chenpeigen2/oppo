package com.android.mechanics.spec.builder;

import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SemanticValue;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MotionSpecBuilderKt {
    /* renamed from: effectsMotionSpec-4OEwqks, reason: not valid java name */
    public static final MotionSpec m5268effectsMotionSpec4OEwqks(MotionBuilderContext motionBuilderContext, Mapping mapping, long j, long j2, List<? extends SemanticValue> list, Function1 function1) {
        return m5273motionSpec4OEwqks(motionBuilderContext, mapping, j, j2, list, function1);
    }

    /* renamed from: fixedEffectsValueSpec-sSCGfME, reason: not valid java name */
    public static final MotionSpec m5269fixedEffectsValueSpecsSCGfME(MotionBuilderContext motionBuilderContext, float f, long j, List<? extends SemanticValue> list) {
        return m5272fixedValueSpecsSCGfME(motionBuilderContext, f, j, list);
    }

    /* renamed from: fixedSpatialValueSpec-sSCGfME, reason: not valid java name */
    public static final MotionSpec m5270fixedSpatialValueSpecsSCGfME(MotionBuilderContext motionBuilderContext, float f, long j, List<? extends SemanticValue> list) {
        return m5272fixedValueSpecsSCGfME(motionBuilderContext, f, j, list);
    }

    /* renamed from: fixedSpatialValueSpec-sSCGfME$default, reason: not valid java name */
    public static /* synthetic */ MotionSpec m5271fixedSpatialValueSpecsSCGfME$default(ComposeMotionBuilderContext composeMotionBuilderContext, float f, long j, int i) {
        if ((i & 2) != 0) {
            j = composeMotionBuilderContext.getSpatial().m5256getDefaultXm82nJY();
        }
        return m5270fixedSpatialValueSpecsSCGfME(composeMotionBuilderContext, f, j, CollectionsKt__CollectionsKt.emptyList());
    }

    /* renamed from: fixedValueSpec-sSCGfME, reason: not valid java name */
    public static final MotionSpec m5272fixedValueSpecsSCGfME(MotionBuilderContext motionBuilderContext, float f, long j, List<? extends SemanticValue> list) {
        return new MotionSpec(DirectionalSpecBuilderKt.directionalMotionSpec(new Mapping.Fixed(f), SegmentHaptics.None.INSTANCE, CollectionsKt__CollectionsKt.emptyList()), null, j, null, list, 10);
    }

    /* renamed from: motionSpec-4OEwqks, reason: not valid java name */
    public static final MotionSpec m5273motionSpec4OEwqks(MotionBuilderContext motionBuilderContext, Mapping mapping, long j, long j2, List<? extends SemanticValue> list, Function1 function1) {
        MotionSpecBuilderImpl motionSpecBuilderImpl = new MotionSpecBuilderImpl(mapping, j, j2, list, motionBuilderContext);
        function1.invoke(motionSpecBuilderImpl);
        return motionSpecBuilderImpl.build();
    }

    /* renamed from: spatialMotionSpec-4OEwqks, reason: not valid java name */
    public static final MotionSpec m5274spatialMotionSpec4OEwqks(MotionBuilderContext motionBuilderContext, Mapping mapping, long j, long j2, List<? extends SemanticValue> list, Function1 function1) {
        return m5273motionSpec4OEwqks(motionBuilderContext, mapping, j, j2, list, function1);
    }

    /* renamed from: spatialMotionSpec-4OEwqks$default, reason: not valid java name */
    public static /* synthetic */ MotionSpec m5275spatialMotionSpec4OEwqks$default(ComposeMotionBuilderContext composeMotionBuilderContext, Mapping.Fixed fixed, Function1 function1, int i) {
        Mapping mapping = fixed;
        if ((i & 1) != 0) {
            mapping = Mapping.Identity.INSTANCE;
        }
        Mapping mapping2 = mapping;
        long jM5256getDefaultXm82nJY = composeMotionBuilderContext.getSpatial().m5256getDefaultXm82nJY();
        return m5274spatialMotionSpec4OEwqks(composeMotionBuilderContext, mapping2, jM5256getDefaultXm82nJY, jM5256getDefaultXm82nJY, CollectionsKt__CollectionsKt.emptyList(), function1);
    }
}
