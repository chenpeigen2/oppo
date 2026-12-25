package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.FloatProducer;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TopAppBarMeasurePolicy implements MeasurePolicy {
    private final PaddingValues contentPadding;
    public final float height;
    private final FloatProducer scrolledOffset;
    public final int titleBottomPadding;
    private final Alignment.Horizontal titleHorizontalAlignment;
    private final Arrangement.Vertical titleVerticalArrangement;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$Sd1cUmFe8y8iBU3RBY7sT2Ul7EE(androidx.compose.ui.layout.Placeable r10, int r11, int r12, androidx.compose.ui.layout.Placeable r13, androidx.compose.ui.layout.Placeable r14, long r15, int r17, androidx.compose.material3.TopAppBarMeasurePolicy r18, int r19, int r20, androidx.compose.ui.layout.Placeable.PlacementScope r21) {
        /*
            r0 = r18
            r1 = r20
            r2 = 2
            int r6 = androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(r10, r12, r2)
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r10
            r5 = r11
            r3 = r21
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r3, r4, r5, r6, r7, r8, r9)
            float r3 = androidx.compose.material3.AppBarKt.TopAppBarTitleInset
            r4 = r21
            int r3 = r4.mo233roundToPx0680j_4(r3)
            int r10 = r10.getWidth()
            int r10 = java.lang.Math.max(r3, r10)
            int r3 = r14.getWidth()
            androidx.compose.ui.Alignment$Horizontal r5 = r0.titleHorizontalAlignment
            int r6 = r13.getWidth()
            int r7 = androidx.compose.ui.unit.Constraints.m4498getMaxWidthimpl(r15)
            androidx.compose.ui.unit.LayoutDirection r8 = androidx.compose.ui.unit.LayoutDirection.Ltr
            int r5 = r5.align(r6, r7, r8)
            if (r5 >= r10) goto L3d
            int r10 = r10 - r5
        L3a:
            int r10 = r10 + r11
            int r5 = r5 + r10
            goto L55
        L3d:
            int r10 = r13.getWidth()
            int r10 = r10 + r5
            int r6 = androidx.compose.ui.unit.Constraints.m4498getMaxWidthimpl(r15)
            int r6 = r6 - r3
            if (r10 <= r6) goto L55
            int r10 = androidx.compose.ui.unit.Constraints.m4498getMaxWidthimpl(r15)
            int r10 = r10 - r3
            int r3 = r13.getWidth()
            int r3 = r3 + r5
            int r10 = r10 - r3
            goto L3a
        L55:
            androidx.compose.foundation.layout.Arrangement$Vertical r10 = r0.titleVerticalArrangement
            androidx.compose.foundation.layout.Arrangement r11 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r3 = r11.getCenter()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r3)
            if (r3 == 0) goto L69
            int r10 = androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(r13, r12, r2)
        L67:
            r6 = r10
            goto L9d
        L69:
            androidx.compose.foundation.layout.Arrangement$Vertical r11 = r11.getBottom()
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)
            r11 = 0
            if (r10 == 0) goto L9c
            int r10 = r0.titleBottomPadding
            if (r10 != 0) goto L7f
            int r10 = r13.getHeight()
            int r10 = r12 - r10
            goto L67
        L7f:
            int r0 = r13.getHeight()
            int r0 = r0 - r19
            int r10 = r10 - r0
            int r0 = r13.getHeight()
            int r0 = r0 + r10
            if (r0 <= r1) goto L8f
            int r0 = r0 - r1
            int r10 = r10 - r0
        L8f:
            int r0 = r13.getHeight()
            int r0 = r12 - r0
            int r10 = java.lang.Math.max(r11, r10)
            int r10 = r0 - r10
            goto L67
        L9c:
            r6 = r11
        L9d:
            r8 = 4
            r9 = 0
            r7 = 0
            r3 = r4
            r4 = r13
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r3, r4, r5, r6, r7, r8, r9)
            int r10 = androidx.compose.ui.unit.Constraints.m4498getMaxWidthimpl(r15)
            int r11 = r14.getWidth()
            int r10 = r10 - r11
            int r5 = r10 - r17
            int r6 = androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(r14, r12, r2)
            r4 = r14
            r3 = r21
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TopAppBarMeasurePolicy.$r8$lambda$Sd1cUmFe8y8iBU3RBY7sT2Ul7EE(androidx.compose.ui.layout.Placeable, int, int, androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.Placeable, long, int, androidx.compose.material3.TopAppBarMeasurePolicy, int, int, androidx.compose.ui.layout.Placeable$PlacementScope):kotlin.Unit");
    }

    public TopAppBarMeasurePolicy(FloatProducer floatProducer, Arrangement.Vertical vertical, Alignment.Horizontal horizontal, int i, float f, PaddingValues paddingValues) {
        this.scrolledOffset = floatProducer;
        this.titleVerticalArrangement = vertical;
        this.titleHorizontalAlignment = horizontal;
        this.titleBottomPadding = i;
        this.height = f;
        this.contentPadding = paddingValues;
    }

    public final PaddingValues getContentPadding() {
        return this.contentPadding;
    }

    /* renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public final float m1886getHeightD9Ej5fM() {
        return this.height;
    }

    public final FloatProducer getScrolledOffset() {
        return this.scrolledOffset;
    }

    public final int getTitleBottomPadding() {
        return this.titleBottomPadding;
    }

    public final Alignment.Horizontal getTitleHorizontalAlignment() {
        return this.titleHorizontalAlignment;
    }

    public final Arrangement.Vertical getTitleVerticalArrangement() {
        return this.titleVerticalArrangement;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        Integer numValueOf;
        int iMo233roundToPx0680j_4 = intrinsicMeasureScope.mo233roundToPx0680j_4(this.height);
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).maxIntrinsicHeight(i));
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i2).maxIntrinsicHeight(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return Math.max(iMo233roundToPx0680j_4, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        int size = list.size();
        int iMaxIntrinsicWidth = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iMaxIntrinsicWidth += list.get(i2).maxIntrinsicWidth(i);
        }
        return iMaxIntrinsicWidth;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        int iM4498getMaxWidthimpl;
        MeasureScope measureScope2 = measureScope;
        int size = list.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Measurable measurable = list.get(i2);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "navigationIcon")) {
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                List<? extends Measurable> list2 = list;
                int size2 = list2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Measurable measurable2 = list.get(i3);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "actionIcons")) {
                        Placeable placeableMo3825measureBRTryo02 = measurable2.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                        float fCalculateStartPadding = PaddingKt.calculateStartPadding(this.contentPadding, measureScope2.getLayoutDirection());
                        float fCalculateEndPadding = PaddingKt.calculateEndPadding(this.contentPadding, measureScope2.getLayoutDirection());
                        int iMax = Math.max(measureScope2.mo233roundToPx0680j_4(AppBarKt.TopAppBarTitleInset), placeableMo3825measureBRTryo0.getWidth());
                        if (Constraints.m4498getMaxWidthimpl(j) == Integer.MAX_VALUE) {
                            iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
                        } else {
                            int iM4498getMaxWidthimpl2 = (((Constraints.m4498getMaxWidthimpl(j) - iMax) - placeableMo3825measureBRTryo02.getWidth()) - measureScope2.mo233roundToPx0680j_4(fCalculateStartPadding)) - measureScope2.mo233roundToPx0680j_4(fCalculateEndPadding);
                            iM4498getMaxWidthimpl = iM4498getMaxWidthimpl2 < 0 ? 0 : iM4498getMaxWidthimpl2;
                        }
                        int i4 = iM4498getMaxWidthimpl;
                        int size3 = list2.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Measurable measurable3 = list.get(i5);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), ItemInfo.KEY_TITLE)) {
                                Placeable placeableMo3825measureBRTryo03 = measurable3.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, i4, 0, 0, 12, null));
                                int i6 = placeableMo3825measureBRTryo03.get(AlignmentLineKt.getLastBaseline()) != Integer.MIN_VALUE ? placeableMo3825measureBRTryo03.get(AlignmentLineKt.getLastBaseline()) : 0;
                                float fInvoke = this.scrolledOffset.invoke();
                                int iRoundToInt = Float.isNaN(fInvoke) ? 0 : MathKt.roundToInt(fInvoke);
                                int iMax2 = Math.max(measureScope2.mo233roundToPx0680j_4(this.height), placeableMo3825measureBRTryo03.getHeight()) + measureScope2.mo233roundToPx0680j_4(this.contentPadding.mo431calculateTopPaddingD9Ej5fM()) + measureScope2.mo233roundToPx0680j_4(this.contentPadding.mo428calculateBottomPaddingD9Ej5fM());
                                if (Constraints.m4497getMaxHeightimpl(j) == Integer.MAX_VALUE) {
                                    i = iMax2;
                                } else {
                                    int i7 = iRoundToInt + iMax2;
                                    if (i7 >= 0) {
                                        i = i7;
                                    }
                                }
                                PaddingValues paddingValues = this.contentPadding;
                                int iMo233roundToPx0680j_4 = measureScope2.mo233roundToPx0680j_4(paddingValues.mo431calculateTopPaddingD9Ej5fM());
                                int iMo233roundToPx0680j_42 = measureScope2.mo233roundToPx0680j_4(paddingValues.mo428calculateBottomPaddingD9Ej5fM());
                                int iMo233roundToPx0680j_43 = measureScope2.mo233roundToPx0680j_4(PaddingKt.calculateStartPadding(paddingValues, measureScope2.getLayoutDirection()));
                                int iMo233roundToPx0680j_44 = measureScope2.mo233roundToPx0680j_4(PaddingKt.calculateEndPadding(paddingValues, measureScope2.getLayoutDirection()));
                                int i8 = (iMo233roundToPx0680j_4 + i) - iMo233roundToPx0680j_42;
                                int iM4498getMaxWidthimpl3 = Constraints.m4498getMaxWidthimpl(j);
                                int i9 = i;
                                TopAppBarMeasurePolicy$$ExternalSyntheticLambda0 topAppBarMeasurePolicy$$ExternalSyntheticLambda0 = new TopAppBarMeasurePolicy$$ExternalSyntheticLambda0();
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$1 = iMo233roundToPx0680j_43;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$2 = i8;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$3 = placeableMo3825measureBRTryo03;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$4 = placeableMo3825measureBRTryo02;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$5 = j;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$6 = iMo233roundToPx0680j_44;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$7 = this;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$8 = i6;
                                topAppBarMeasurePolicy$$ExternalSyntheticLambda0.f$9 = iMax2;
                                VarHandle.storeStoreFence();
                                return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl3, i9, null, topAppBarMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
                            }
                            i5++;
                            measureScope2 = measureScope;
                        }
                        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
                    }
                    i3++;
                    measureScope2 = measureScope;
                }
                throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
            i2++;
            measureScope2 = measureScope;
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        Integer numValueOf;
        int iMo233roundToPx0680j_4 = intrinsicMeasureScope.mo233roundToPx0680j_4(this.height);
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).minIntrinsicHeight(i));
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i2).minIntrinsicHeight(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return Math.max(iMo233roundToPx0680j_4, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        int size = list.size();
        int iMinIntrinsicWidth = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iMinIntrinsicWidth += list.get(i2).minIntrinsicWidth(i);
        }
        return iMinIntrinsicWidth;
    }
}
