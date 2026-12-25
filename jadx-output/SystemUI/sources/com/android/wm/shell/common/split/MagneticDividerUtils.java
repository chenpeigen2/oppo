package com.android.wm.shell.common.split;

import android.content.res.Resources;
import androidx.compose.ui.unit.Dp;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.SemanticValueKt;
import com.android.mechanics.spec.builder.CanBeLastSegment;
import com.android.mechanics.spec.builder.DirectionalBuilderScope;
import com.android.mechanics.spec.builder.DirectionalSpecBuilderKt;
import com.android.mechanics.spec.builder.MotionBuilderContext;
import com.android.mechanics.spring.SpringParametersKt;
import com.android.mechanics.view.ViewMotionBuilderContextKt;
import com.android.wm.shell.common.split.DividerSnapAlgorithm;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MagneticDividerUtils {
    private static final float ATTACH_DAMPING_RATIO = 0.95f;
    private static final float ATTACH_DETACH_SCALE = 0.5f;
    public static final MagneticDividerUtils INSTANCE = new MagneticDividerUtils();
    private static final float DEFAULT_MAGNETIC_ATTACH_THRESHOLD = Dp.m4514constructorimpl(56.0f);
    private static final float MINIMUM_SPACE_BETWEEN_SNAP_ZONES = Dp.m4514constructorimpl(4.0f);
    private static final float ATTACH_STIFFNESS = 850.0f;
    private static final long MagneticSpring = SpringParametersKt.SpringParameters(ATTACH_STIFFNESS, 0.95f);
    private static final SemanticKey SNAP_POSITION_KEY = new SemanticKey("snapPosition");

    private MagneticDividerUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CanBeLastSegment generateMotionSpec$lambda$3(List list, MotionBuilderContext motionBuilderContext, float f, DirectionalBuilderScope directionalBuilderScope) {
        List listEmptyList;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                arrayList.add(Float.valueOf(((DividerSnapAlgorithm.SnapTarget) next2).position - ((DividerSnapAlgorithm.SnapTarget) next).position));
                next = next2;
            }
            listEmptyList = arrayList;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it2 = listEmptyList.iterator();
        if (!it2.hasNext()) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty collection can't be reduced.");
            return null;
        }
        Object next3 = it2.next();
        while (it2.hasNext()) {
            next3 = Float.valueOf(Math.min(((Number) next3).floatValue(), ((Number) it2.next()).floatValue()));
        }
        float fMin = Math.min(motionBuilderContext.mo239toPx0680j_4(DEFAULT_MAGNETIC_ATTACH_THRESHOLD), (((Number) next3).floatValue() - motionBuilderContext.mo239toPx0680j_4(MINIMUM_SPACE_BETWEEN_SNAP_ZONES)) / 2.0f);
        DirectionalBuilderScope.m5230identityyRiQpYE$default(directionalBuilderScope, f, 0L, null, CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(SNAP_POSITION_KEY, null)), 62);
        int size = list.size() - 1;
        for (int i = 1; i < size; i++) {
            DividerSnapAlgorithm.SnapTarget snapTarget = (DividerSnapAlgorithm.SnapTarget) list.get(i);
            float f2 = snapTarget.position;
            SemanticKey semanticKey = SNAP_POSITION_KEY;
            DirectionalBuilderScope.m5229fractionalInputFromCurrentAc4XoU$default(directionalBuilderScope, f2 - fMin, 0.5f, fMin * 0.5f, null, CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(semanticKey, Integer.valueOf(snapTarget.snapPosition))), 120);
            DirectionalBuilderScope.m5230identityyRiQpYE$default(directionalBuilderScope, f2 + fMin, 0L, null, CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(semanticKey, null)), 62);
        }
        DividerSnapAlgorithm.SnapTarget snapTarget2 = (DividerSnapAlgorithm.SnapTarget) CollectionsKt___CollectionsKt.last(list);
        float f3 = snapTarget2.position;
        return DirectionalBuilderScope.m5227fixedValueyRiQpYE$default(directionalBuilderScope, f3, f3, CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(SNAP_POSITION_KEY, Integer.valueOf(snapTarget2.snapPosition))), 60);
    }

    /* renamed from: getDEFAULT_MAGNETIC_ATTACH_THRESHOLD-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m7440getDEFAULT_MAGNETIC_ATTACH_THRESHOLDD9Ej5fM$annotations() {
    }

    public static final SemanticKey getSNAP_POSITION_KEY() {
        return SNAP_POSITION_KEY;
    }

    public static /* synthetic */ void getSNAP_POSITION_KEY$annotations() {
    }

    public final MotionSpec generateMotionSpec(MotionBuilderContext motionBuilderContext, List<? extends DividerSnapAlgorithm.SnapTarget> list) {
        DividerSnapAlgorithm.SnapTarget snapTarget = (DividerSnapAlgorithm.SnapTarget) CollectionsKt___CollectionsKt.first((List) list);
        float f = snapTarget.position;
        Mapping.Fixed fixed = new Mapping.Fixed(f);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(SNAP_POSITION_KEY, Integer.valueOf(snapTarget.snapPosition)));
        long j = MagneticSpring;
        MagneticDividerUtils$$ExternalSyntheticLambda0 magneticDividerUtils$$ExternalSyntheticLambda0 = new MagneticDividerUtils$$ExternalSyntheticLambda0();
        magneticDividerUtils$$ExternalSyntheticLambda0.f$0 = list;
        magneticDividerUtils$$ExternalSyntheticLambda0.f$1 = motionBuilderContext;
        magneticDividerUtils$$ExternalSyntheticLambda0.f$2 = f;
        VarHandle.storeStoreFence();
        return new MotionSpec(DirectionalSpecBuilderKt.m5242spatialDirectionalMotionSpecsD52YQs(motionBuilderContext, fixed, listListOf, j, magneticDividerUtils$$ExternalSyntheticLambda0), null, 0L, null, null, 30);
    }

    /* renamed from: getDEFAULT_MAGNETIC_ATTACH_THRESHOLD-D9Ej5fM, reason: not valid java name */
    public final float m7441getDEFAULT_MAGNETIC_ATTACH_THRESHOLDD9Ej5fM() {
        return DEFAULT_MAGNETIC_ATTACH_THRESHOLD;
    }

    public static final MotionSpec generateMotionSpec(List<? extends DividerSnapAlgorithm.SnapTarget> list, Resources resources) {
        return INSTANCE.generateMotionSpec(ViewMotionBuilderContextKt.standardViewMotionBuilderContext(resources.getDisplayMetrics().density), list);
    }
}
