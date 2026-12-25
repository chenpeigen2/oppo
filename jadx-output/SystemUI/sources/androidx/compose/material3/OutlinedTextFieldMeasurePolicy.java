package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.TextFieldLabelPosition;
import androidx.compose.material3.internal.FloatProducer;
import androidx.compose.material3.internal.LayoutUtilKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OutlinedTextFieldMeasurePolicy implements MeasurePolicy {
    private final FloatProducer affixAlpha;
    public final float horizontalIconPadding;
    private final TextFieldLabelPosition labelPosition;
    private final FloatProducer labelProgress;
    private final Function1 onLabelMeasured;
    private final PaddingValues paddingValues;
    private final FloatProducer placeholderAlpha;
    public final boolean singleLine;

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit $r8$lambda$EhGFzQjX68ePliptxi4j5lGZMvM(OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy, int i, int i2, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, Ref$ObjectRef ref$ObjectRef, Placeable placeable6, Placeable placeable7, Placeable placeable8, MeasureScope measureScope, boolean z, float f, Placeable.PlacementScope placementScope) {
        float f2;
        int i3;
        int i4;
        FloatProducer floatProducer;
        float f3;
        FloatProducer floatProducer2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f4;
        float f5;
        Placeable placeable9 = (Placeable) ref$ObjectRef.element;
        FloatProducer floatProducer3 = outlinedTextFieldMeasurePolicy.placeholderAlpha;
        FloatProducer floatProducer4 = outlinedTextFieldMeasurePolicy.affixAlpha;
        float density = placementScope.getDensity();
        LayoutDirection layoutDirection = measureScope.getLayoutDirection();
        float density2 = outlinedTextFieldMeasurePolicy.horizontalIconPadding * placementScope.getDensity();
        int heightOrZero = z ? LayoutUtilKt.getHeightOrZero(placeable9) : 0;
        placementScope.place(placeable7, 0, heightOrZero, 0.0f);
        int heightOrZero2 = (i - LayoutUtilKt.getHeightOrZero(placeable8)) - (z ? LayoutUtilKt.getHeightOrZero(placeable9) : 0);
        int iRoundToInt = MathKt.roundToInt(outlinedTextFieldMeasurePolicy.paddingValues.mo431calculateTopPaddingD9Ej5fM() * density);
        if (placeable != null) {
            i3 = heightOrZero;
            f2 = density;
            i4 = heightOrZero2;
            floatProducer = floatProducer3;
            f3 = 0.0f;
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, Alignment.Companion.getCenterVertically().align(placeable.getHeight(), heightOrZero2) + heightOrZero, 0.0f, 4, null);
        } else {
            f2 = density;
            i3 = heightOrZero;
            i4 = heightOrZero2;
            floatProducer = floatProducer3;
            f3 = 0.0f;
        }
        if (placeable9 != null) {
            int iLerp = MathHelpersKt.lerp(f, z ? 0 : outlinedTextFieldMeasurePolicy.singleLine ? Alignment.Companion.getCenterVertically().align(placeable9.getHeight(), i4) : iRoundToInt, z ? 0 : -(placeable9.getHeight() / 2));
            if (z) {
                placementScope.place(placeable9, TextFieldImplKt.getMinimizedAlignment(outlinedTextFieldMeasurePolicy.labelPosition).align(placeable9.getWidth(), i2, layoutDirection), iLerp, f3);
            } else {
                float fCalculateStartPadding = PaddingKt.calculateStartPadding(outlinedTextFieldMeasurePolicy.paddingValues, layoutDirection) * f2;
                float fCalculateEndPadding = PaddingKt.calculateEndPadding(outlinedTextFieldMeasurePolicy.paddingValues, layoutDirection) * f2;
                if (placeable == null) {
                    f4 = fCalculateStartPadding;
                } else {
                    float width = placeable.getWidth();
                    float f6 = fCalculateStartPadding - density2;
                    if (f6 < f3) {
                        f6 = f3;
                    }
                    f4 = width + f6;
                }
                if (placeable2 == null) {
                    f5 = fCalculateEndPadding;
                } else {
                    float width2 = placeable2.getWidth();
                    float f7 = fCalculateEndPadding - density2;
                    if (f7 < f3) {
                        f7 = f3;
                    }
                    f5 = width2 + f7;
                }
                LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
                placementScope.place(placeable9, MathKt.roundToInt(MathHelpersKt.lerp(TextFieldImplKt.getExpandedAlignment(outlinedTextFieldMeasurePolicy.labelPosition).align(placeable9.getWidth(), i2 - MathKt.roundToInt(f4 + f5), layoutDirection) + (layoutDirection == layoutDirection2 ? f4 : f5), TextFieldImplKt.getMinimizedAlignment(outlinedTextFieldMeasurePolicy.labelPosition).align(placeable9.getWidth(), i2 - MathKt.roundToInt(fCalculateStartPadding + fCalculateEndPadding), layoutDirection) + (layoutDirection == layoutDirection2 ? fCalculateStartPadding : fCalculateEndPadding), f)), iLerp, 0.0f);
            }
        }
        if (placeable3 != null) {
            int widthOrZero = LayoutUtilKt.getWidthOrZero(placeable);
            i5 = iRoundToInt;
            i6 = i3;
            int iPlace$calculateVerticalPosition = place$calculateVerticalPosition(i6, outlinedTextFieldMeasurePolicy, i4, i5, placeable9, placeable3);
            OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda5 outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda5 = new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda5(0);
            outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda5.f$0 = floatProducer4;
            VarHandle.storeStoreFence();
            floatProducer2 = floatProducer4;
            i7 = 2;
            Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable3, widthOrZero, iPlace$calculateVerticalPosition, 0.0f, outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda5, 4, (Object) null);
        } else {
            floatProducer2 = floatProducer4;
            i5 = iRoundToInt;
            i6 = i3;
            i7 = 2;
        }
        int widthOrZero2 = LayoutUtilKt.getWidthOrZero(placeable3) + LayoutUtilKt.getWidthOrZero(placeable);
        int i12 = i7;
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, widthOrZero2, place$calculateVerticalPosition(i6, outlinedTextFieldMeasurePolicy, i4, i5, placeable9, placeable5), 0.0f, 4, null);
        if (placeable6 != null) {
            int iPlace$calculateVerticalPosition2 = place$calculateVerticalPosition(i6, outlinedTextFieldMeasurePolicy, i4, i5, placeable9, placeable6);
            OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda5 outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda52 = new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda5(1);
            outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda52.f$0 = floatProducer;
            VarHandle.storeStoreFence();
            i8 = i12;
            Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable6, widthOrZero2, iPlace$calculateVerticalPosition2, 0.0f, outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda52, 4, (Object) null);
        } else {
            i8 = i12;
        }
        if (placeable4 != null) {
            int widthOrZero3 = (i2 - LayoutUtilKt.getWidthOrZero(placeable2)) - placeable4.getWidth();
            int iPlace$calculateVerticalPosition3 = place$calculateVerticalPosition(i6, outlinedTextFieldMeasurePolicy, i4, i5, placeable9, placeable4);
            i9 = i6;
            i10 = i4;
            OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda5 outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda53 = new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda5(i8);
            outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda53.f$0 = floatProducer2;
            VarHandle.storeStoreFence();
            Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable4, widthOrZero3, iPlace$calculateVerticalPosition3, 0.0f, outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda53, 4, (Object) null);
        } else {
            i9 = i6;
            i10 = i4;
        }
        if (placeable2 != null) {
            i11 = i10;
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i2 - placeable2.getWidth(), Alignment.Companion.getCenterVertically().align(placeable2.getHeight(), i10) + i9, 0.0f, 4, null);
        } else {
            i11 = i10;
        }
        if (placeable8 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable8, 0, i9 + i11, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }

    public OutlinedTextFieldMeasurePolicy(Function1 function1, boolean z, TextFieldLabelPosition textFieldLabelPosition, FloatProducer floatProducer, FloatProducer floatProducer2, FloatProducer floatProducer3, PaddingValues paddingValues, float f) {
        this.onLabelMeasured = function1;
        this.singleLine = z;
        this.labelPosition = textFieldLabelPosition;
        this.labelProgress = floatProducer;
        this.placeholderAlpha = floatProducer2;
        this.affixAlpha = floatProducer3;
        this.paddingValues = paddingValues;
        this.horizontalIconPadding = f;
    }

    public static final int place$calculateVerticalPosition(int i, OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy, int i2, int i3, Placeable placeable, Placeable placeable2) {
        if (outlinedTextFieldMeasurePolicy.singleLine) {
            i3 = Alignment.Companion.getCenterVertically().align(placeable2.getHeight(), i2);
        }
        int i4 = i + i3;
        return outlinedTextFieldMeasurePolicy.labelPosition instanceof TextFieldLabelPosition.Above ? i4 : Math.max(i4, LayoutUtilKt.getHeightOrZero(placeable) / 2);
    }

    /* renamed from: calculateHeight-mKXJcVc, reason: not valid java name */
    public final int m1519calculateHeightmKXJcVc(IntrinsicMeasureScope intrinsicMeasureScope, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, boolean z, float f) {
        int iMaxOf = ComparisonsKt___ComparisonsJvmKt.maxOf(i5, i7, i3, i4, z ? 0 : MathHelpersKt.lerp(f, i6, 0));
        float fMo239toPx0680j_4 = intrinsicMeasureScope.mo239toPx0680j_4(this.paddingValues.mo431calculateTopPaddingD9Ej5fM());
        if (!z) {
            fMo239toPx0680j_4 = MathHelpersKt.lerp(fMo239toPx0680j_4, Math.max(fMo239toPx0680j_4, i6 / 2.0f), f);
        }
        float fMo239toPx0680j_42 = fMo239toPx0680j_4 + iMaxOf + intrinsicMeasureScope.mo239toPx0680j_4(this.paddingValues.mo428calculateBottomPaddingD9Ej5fM());
        if (!z) {
            i6 = 0;
        }
        return ConstraintsKt.m4508constrainHeightK40F9xA(Math.max(i, Math.max(i2, MathKt.roundToInt(fMo239toPx0680j_42))) + i6 + i8, j);
    }

    /* renamed from: calculateWidth-IzADHW4, reason: not valid java name */
    public final int m1520calculateWidthIzADHW4(IntrinsicMeasureScope intrinsicMeasureScope, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, float f) {
        int i8 = i3 + i4;
        int iMax = Math.max(i5 + i8, Math.max(i7 + i8, MathHelpersKt.lerp(f, i6, 0))) + i + i2;
        PaddingValues paddingValues = this.paddingValues;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        return ConstraintsKt.m4509constrainWidthK40F9xA(Math.max(iMax, MathKt.roundToInt((i6 + intrinsicMeasureScope.mo239toPx0680j_4(Dp.m4514constructorimpl(this.paddingValues.mo430calculateRightPaddingu2uoSUM(layoutDirection) + paddingValues.mo429calculateLeftPaddingu2uoSUM(layoutDirection)))) * f)), j);
    }

    public final int intrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        int iSubtractConstraintSafely;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        int i2;
        Object obj6;
        Object obj7;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = this;
        float fInvoke = outlinedTextFieldMeasurePolicy.labelProgress.invoke();
        List list2 = list;
        int size = list2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i3);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj), TextFieldImplKt.LeadingId)) {
                break;
            }
            i3++;
        }
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) obj;
        if (intrinsicMeasurable != null) {
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(i, intrinsicMeasurable.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue();
        } else {
            iSubtractConstraintSafely = i;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i4);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj2), TextFieldImplKt.TrailingId)) {
                break;
            }
            i4++;
        }
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) obj2;
        if (intrinsicMeasurable2 != null) {
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, intrinsicMeasurable2.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i5);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj3), TextFieldImplKt.LabelId)) {
                break;
            }
            i5++;
        }
        Object obj8 = (IntrinsicMeasurable) obj3;
        int iIntValue5 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(MathHelpersKt.lerp(fInvoke, iSubtractConstraintSafely, i)))).intValue() : 0;
        int size4 = list2.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i6);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj4), TextFieldImplKt.PrefixId)) {
                break;
            }
            i6++;
        }
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) obj4;
        if (intrinsicMeasurable3 != null) {
            iIntValue3 = ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, intrinsicMeasurable3.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list2.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i7);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj5), TextFieldImplKt.SuffixId)) {
                break;
            }
            i7++;
        }
        IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) obj5;
        if (intrinsicMeasurable4 != null) {
            iIntValue4 = ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, intrinsicMeasurable4.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list2.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj9 = list.get(i8);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj9), TextFieldImplKt.TextFieldId)) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iSubtractConstraintSafely))).intValue();
                List list3 = list;
                int size7 = list3.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size7) {
                        i2 = iIntValue6;
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i9);
                    i2 = iIntValue6;
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj6), TextFieldImplKt.PlaceholderId)) {
                        break;
                    }
                    i9++;
                    iIntValue6 = i2;
                }
                Object obj10 = (IntrinsicMeasurable) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
                int size8 = list3.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i10);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj7), TextFieldImplKt.SupportingId)) {
                        break;
                    }
                    i10++;
                }
                Object obj11 = (IntrinsicMeasurable) obj7;
                return outlinedTextFieldMeasurePolicy.m1519calculateHeightmKXJcVc(intrinsicMeasureScope, iIntValue, iIntValue2, iIntValue3, iIntValue4, i2, iIntValue5, iIntValue7, obj11 != null ? ((Number) function2.invoke(obj11, Integer.valueOf(i))).intValue() : 0, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), outlinedTextFieldMeasurePolicy.labelPosition instanceof TextFieldLabelPosition.Above, fInvoke);
            }
            i8++;
            outlinedTextFieldMeasurePolicy = this;
            iIntValue3 = iIntValue3;
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    public final int intrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj7), TextFieldImplKt.TextFieldId)) {
                int iIntValue = ((Number) function2.invoke(obj7, Integer.valueOf(i))).intValue();
                List list2 = list;
                int size2 = list2.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj2), TextFieldImplKt.LabelId)) {
                        break;
                    }
                    i3++;
                }
                IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) obj2;
                int iIntValue2 = intrinsicMeasurable != null ? ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue() : 0;
                int size3 = list2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj3), TextFieldImplKt.TrailingId)) {
                        break;
                    }
                    i4++;
                }
                IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) obj3;
                int iIntValue3 = intrinsicMeasurable2 != null ? ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list2.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj4), TextFieldImplKt.LeadingId)) {
                        break;
                    }
                    i5++;
                }
                IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) obj4;
                int iIntValue4 = intrinsicMeasurable3 != null ? ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj5), TextFieldImplKt.PrefixId)) {
                        break;
                    }
                    i6++;
                }
                IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) obj5;
                int iIntValue5 = intrinsicMeasurable4 != null ? ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj6), TextFieldImplKt.SuffixId)) {
                        break;
                    }
                    i7++;
                }
                IntrinsicMeasurable intrinsicMeasurable5 = (IntrinsicMeasurable) obj6;
                int iIntValue6 = intrinsicMeasurable5 != null ? ((Number) function2.invoke(intrinsicMeasurable5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list2.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(i8);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj8), TextFieldImplKt.PlaceholderId)) {
                        obj = obj8;
                        break;
                    }
                    i8++;
                }
                IntrinsicMeasurable intrinsicMeasurable6 = (IntrinsicMeasurable) obj;
                return m1520calculateWidthIzADHW4(intrinsicMeasureScope, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, intrinsicMeasurable6 != null ? ((Number) function2.invoke(intrinsicMeasurable6, Integer.valueOf(i))).intValue() : 0, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), this.labelProgress.invoke());
            }
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return intrinsicHeight(intrinsicMeasureScope, list, i, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda0(2));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return intrinsicWidth(intrinsicMeasureScope, list, i, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda0(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [T, androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37, types: [T, androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r7v58 */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        Measurable measurable;
        Measurable measurable2;
        List<? extends Measurable> list2;
        Placeable placeable;
        Placeable placeableMo3825measureBRTryo0;
        Measurable measurable3;
        Placeable placeable2;
        int i;
        Placeable placeableMo3825measureBRTryo02;
        Placeable placeable3;
        Measurable measurable4;
        int i2;
        int i3;
        Placeable placeableMo3825measureBRTryo03;
        Placeable placeable4;
        Measurable measurable5;
        boolean z;
        Placeable placeable5;
        int iMinIntrinsicHeight;
        Measurable measurable6;
        Measurable measurable7;
        Measurable measurable8;
        long j2;
        Placeable placeable6;
        int i4;
        long jM2879getZeroNHjbRc;
        List<? extends Measurable> list3 = list;
        float fInvoke = this.labelProgress.invoke();
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(this.paddingValues.mo428calculateBottomPaddingD9Ej5fM());
        long jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        List<? extends Measurable> list4 = list3;
        int size = list4.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                measurable = null;
                break;
            }
            measurable = list3.get(i5);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), TextFieldImplKt.LeadingId)) {
                break;
            }
            i5++;
        }
        Measurable measurable9 = measurable;
        Placeable placeableMo3825measureBRTryo04 = measurable9 != null ? measurable9.mo3825measureBRTryo0(jM4491copyZbe2FdA$default) : null;
        int widthOrZero = LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo04);
        int iMax = Math.max(0, LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo04));
        int size2 = list4.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                measurable2 = null;
                break;
            }
            measurable2 = list3.get(i6);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), TextFieldImplKt.TrailingId)) {
                break;
            }
            i6++;
        }
        Measurable measurable10 = measurable2;
        if (measurable10 != null) {
            list2 = list4;
            placeable = placeableMo3825measureBRTryo04;
            placeableMo3825measureBRTryo0 = measurable10.mo3825measureBRTryo0(ConstraintsKt.m4511offsetNN6EwU$default(-widthOrZero, 0, 2, jM4491copyZbe2FdA$default));
        } else {
            list2 = list4;
            placeable = placeableMo3825measureBRTryo04;
            placeableMo3825measureBRTryo0 = null;
        }
        int widthOrZero2 = LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo0) + widthOrZero;
        int iMax2 = Math.max(iMax, LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo0));
        int size3 = list2.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                measurable3 = null;
                break;
            }
            measurable3 = list3.get(i7);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), TextFieldImplKt.PrefixId)) {
                break;
            }
            i7++;
        }
        Measurable measurable11 = measurable3;
        if (measurable11 != null) {
            placeable2 = placeableMo3825measureBRTryo0;
            i = widthOrZero2;
            placeableMo3825measureBRTryo02 = measurable11.mo3825measureBRTryo0(ConstraintsKt.m4511offsetNN6EwU$default(-widthOrZero2, 0, 2, jM4491copyZbe2FdA$default));
        } else {
            placeable2 = placeableMo3825measureBRTryo0;
            i = widthOrZero2;
            placeableMo3825measureBRTryo02 = null;
        }
        int widthOrZero3 = LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo02) + i;
        int iMax3 = Math.max(iMax2, LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo02));
        int size4 = list2.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                placeable3 = placeableMo3825measureBRTryo02;
                measurable4 = null;
                break;
            }
            measurable4 = list3.get(i8);
            placeable3 = placeableMo3825measureBRTryo02;
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable4), TextFieldImplKt.SuffixId)) {
                break;
            }
            i8++;
            placeableMo3825measureBRTryo02 = placeable3;
        }
        Measurable measurable12 = measurable4;
        if (measurable12 != null) {
            i2 = widthOrZero3;
            i3 = 0;
            placeableMo3825measureBRTryo03 = measurable12.mo3825measureBRTryo0(ConstraintsKt.m4511offsetNN6EwU$default(-widthOrZero3, 0, 2, jM4491copyZbe2FdA$default));
        } else {
            i2 = widthOrZero3;
            i3 = 0;
            placeableMo3825measureBRTryo03 = null;
        }
        int widthOrZero4 = LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo03) + i2;
        int iMax4 = Math.max(iMax3, LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo03));
        boolean z2 = this.labelPosition instanceof TextFieldLabelPosition.Above;
        int size5 = list2.size();
        int i9 = i3;
        while (true) {
            if (i9 >= size5) {
                placeable4 = placeableMo3825measureBRTryo03;
                measurable5 = null;
                break;
            }
            measurable5 = list3.get(i9);
            placeable4 = placeableMo3825measureBRTryo03;
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable5), TextFieldImplKt.LabelId)) {
                break;
            }
            i9++;
            placeableMo3825measureBRTryo03 = placeable4;
        }
        Measurable measurable13 = measurable5;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (z2) {
            z = z2;
            placeable5 = placeable2;
            iMinIntrinsicHeight = measurable13 != null ? measurable13.minIntrinsicHeight(Constraints.m4500getMinWidthimpl(j)) : 0;
        } else {
            z = z2;
            int iMo233roundToPx0680j_42 = measureScope.mo233roundToPx0680j_4(this.paddingValues.mo430calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection())) + measureScope.mo233roundToPx0680j_4(this.paddingValues.mo429calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection()));
            ?? Mo3825measureBRTryo0 = measurable13 != null ? measurable13.mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(-MathHelpersKt.lerp(fInvoke, widthOrZero4 + iMo233roundToPx0680j_42, iMo233roundToPx0680j_42), -iMo233roundToPx0680j_4, jM4491copyZbe2FdA$default)) : 0;
            ref$ObjectRef.element = Mo3825measureBRTryo0;
            if (Mo3825measureBRTryo0 != 0) {
                placeable5 = placeable2;
                jM2879getZeroNHjbRc = (Float.floatToRawIntBits(Mo3825measureBRTryo0.getHeight()) & 4294967295L) | (Float.floatToRawIntBits(Mo3825measureBRTryo0.getWidth()) << 32);
            } else {
                placeable5 = placeable2;
                jM2879getZeroNHjbRc = Size.Companion.m2879getZeroNHjbRc();
            }
            this.onLabelMeasured.invoke(Size.m2871boximpl(jM2879getZeroNHjbRc));
            iMinIntrinsicHeight = 0;
        }
        int size6 = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size6) {
                measurable6 = measurable13;
                measurable7 = null;
                break;
            }
            measurable7 = list3.get(i10);
            measurable6 = measurable13;
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable7), TextFieldImplKt.SupportingId)) {
                break;
            }
            i10++;
            measurable13 = measurable6;
        }
        Measurable measurable14 = measurable7;
        int iMinIntrinsicHeight2 = measurable14 != null ? measurable14.minIntrinsicHeight(Constraints.m4500getMinWidthimpl(j)) : 0;
        int iMo233roundToPx0680j_43 = z ? measureScope.mo233roundToPx0680j_4(this.paddingValues.mo431calculateTopPaddingD9Ej5fM()) : Math.max(LayoutUtilKt.getHeightOrZero((Placeable) ref$ObjectRef.element) / 2, measureScope.mo233roundToPx0680j_4(this.paddingValues.mo431calculateTopPaddingD9Ej5fM()));
        long j3 = j;
        long jM4491copyZbe2FdA$default2 = Constraints.m4491copyZbe2FdA$default(ConstraintsKt.m4510offsetNN6EwU(-widthOrZero4, (((-iMo233roundToPx0680j_4) - iMo233roundToPx0680j_43) - iMinIntrinsicHeight) - iMinIntrinsicHeight2, j3), 0, 0, 0, 0, 11, null);
        int size7 = list2.size();
        int i11 = 0;
        while (i11 < size7) {
            Measurable measurable15 = list3.get(i11);
            int i12 = iMo233roundToPx0680j_4;
            Measurable measurable16 = measurable14;
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable15), TextFieldImplKt.TextFieldId)) {
                Placeable placeableMo3825measureBRTryo05 = measurable15.mo3825measureBRTryo0(jM4491copyZbe2FdA$default2);
                long jM4491copyZbe2FdA$default3 = Constraints.m4491copyZbe2FdA$default(jM4491copyZbe2FdA$default2, 0, 0, 0, 0, 14, null);
                List<? extends Measurable> list5 = list3;
                int size8 = list5.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size8) {
                        measurable8 = null;
                        break;
                    }
                    measurable8 = list3.get(i13);
                    int i14 = size8;
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable8), TextFieldImplKt.PlaceholderId)) {
                        break;
                    }
                    i13++;
                    size8 = i14;
                }
                Measurable measurable17 = measurable8;
                Placeable placeableMo3825measureBRTryo06 = measurable17 != null ? measurable17.mo3825measureBRTryo0(jM4491copyZbe2FdA$default3) : null;
                int iMax5 = Math.max(iMax4, Math.max(LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo05), LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo06)) + iMo233roundToPx0680j_43 + i12);
                Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                Placeable placeable7 = placeableMo3825measureBRTryo06;
                boolean z3 = z;
                Placeable placeable8 = placeable;
                Placeable placeable9 = placeable4;
                Placeable placeable10 = placeable3;
                long j4 = jM4491copyZbe2FdA$default;
                Measurable measurable18 = measurable6;
                Placeable placeable11 = placeable5;
                int iM1520calculateWidthIzADHW4 = m1520calculateWidthIzADHW4(measureScope, LayoutUtilKt.getWidthOrZero(placeable), LayoutUtilKt.getWidthOrZero(placeable5), LayoutUtilKt.getWidthOrZero(placeable3), LayoutUtilKt.getWidthOrZero(placeable4), placeableMo3825measureBRTryo05.getWidth(), LayoutUtilKt.getWidthOrZero((Placeable) ref$ObjectRef.element), LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo06), j3, fInvoke);
                if (z3) {
                    placeable6 = placeableMo3825measureBRTryo05;
                    i4 = 0;
                    j2 = j4;
                    ?? Mo3825measureBRTryo02 = measurable18 != null ? measurable18.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j4, 0, iM1520calculateWidthIzADHW4, 0, iMinIntrinsicHeight, 5, null)) : 0;
                    ref$ObjectRef2.element = Mo3825measureBRTryo02;
                    this.onLabelMeasured.invoke(Size.m2871boximpl(Mo3825measureBRTryo02 != 0 ? (Float.floatToRawIntBits(Mo3825measureBRTryo02.getWidth()) << 32) | (Float.floatToRawIntBits(Mo3825measureBRTryo02.getHeight()) & 4294967295L) : Size.Companion.m2879getZeroNHjbRc()));
                } else {
                    j2 = j4;
                    placeable6 = placeableMo3825measureBRTryo05;
                    i4 = 0;
                }
                Placeable placeableMo3825measureBRTryo07 = measurable16 != null ? measurable16.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(ConstraintsKt.m4511offsetNN6EwU$default(i4, -iMax5, 1, j2), 0, iM1520calculateWidthIzADHW4, 0, 0, 9, null)) : null;
                int heightOrZero = LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo07);
                Placeable placeable12 = placeable6;
                int i15 = i4;
                Placeable placeable13 = placeableMo3825measureBRTryo07;
                MeasureScope measureScope2 = measureScope;
                int iM1519calculateHeightmKXJcVc = m1519calculateHeightmKXJcVc(measureScope2, LayoutUtilKt.getHeightOrZero(placeable8), LayoutUtilKt.getHeightOrZero(placeable11), LayoutUtilKt.getHeightOrZero(placeable10), LayoutUtilKt.getHeightOrZero(placeable9), placeable12.getHeight(), LayoutUtilKt.getHeightOrZero((Placeable) ref$ObjectRef2.element), LayoutUtilKt.getHeightOrZero(placeable7), LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo07), j, z3, fInvoke);
                int heightOrZero2 = (iM1519calculateHeightmKXJcVc - heightOrZero) - (z3 ? LayoutUtilKt.getHeightOrZero((Placeable) ref$ObjectRef2.element) : i15);
                int size9 = list5.size();
                int i16 = i15;
                while (i16 < size9) {
                    Measurable measurable19 = list.get(i16);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable19), TextFieldImplKt.ContainerId)) {
                        Placeable placeableMo3825measureBRTryo08 = measurable19.mo3825measureBRTryo0(ConstraintsKt.Constraints(iM1520calculateWidthIzADHW4 != Integer.MAX_VALUE ? iM1520calculateWidthIzADHW4 : i15, iM1520calculateWidthIzADHW4, heightOrZero2 != Integer.MAX_VALUE ? heightOrZero2 : i15, heightOrZero2));
                        OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2 outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2 = new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2();
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$0 = this;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$1 = iM1519calculateHeightmKXJcVc;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$2 = iM1520calculateWidthIzADHW4;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$3 = placeable8;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$4 = placeable11;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$5 = placeable10;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$6 = placeable9;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$7 = placeable12;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$8 = ref$ObjectRef2;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$9 = placeable7;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$10 = placeableMo3825measureBRTryo08;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$11 = placeable13;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$12 = measureScope2;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$13 = z3;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2.f$14 = fInvoke;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope2, iM1520calculateWidthIzADHW4, iM1519calculateHeightmKXJcVc, null, outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2, 4, null);
                    }
                    i16++;
                    measureScope2 = measureScope;
                }
                throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
            i11++;
            measurable14 = measurable16;
            ref$ObjectRef = ref$ObjectRef;
            iMo233roundToPx0680j_4 = i12;
            placeable4 = placeable4;
            jM4491copyZbe2FdA$default2 = jM4491copyZbe2FdA$default2;
            list3 = list;
            measurable6 = measurable6;
            jM4491copyZbe2FdA$default = jM4491copyZbe2FdA$default;
            j3 = j;
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return intrinsicHeight(intrinsicMeasureScope, list, i, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda0(0));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return intrinsicWidth(intrinsicMeasureScope, list, i, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda0(3));
    }
}
