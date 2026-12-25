package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.TextFieldLabelPosition;
import androidx.compose.material3.internal.FloatProducer;
import androidx.compose.material3.internal.LayoutUtilKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.tokens.MotionTokens;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldMeasurePolicy implements MeasurePolicy {
    private final FloatProducer affixAlpha;
    private final TextFieldLabelPosition labelPosition;
    private final FloatProducer labelProgress;
    public final float minimizedLabelHalfHeight;
    private final PaddingValues paddingValues;
    private final FloatProducer placeholderAlpha;
    public final boolean singleLine;

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit $r8$lambda$u6KlpIBLHghujXTyOxtyRvgPcqk(Ref$ObjectRef ref$ObjectRef, boolean z, TextFieldMeasurePolicy textFieldMeasurePolicy, int i, int i2, int i3, int i4, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, Placeable placeable6, Placeable placeable7, Placeable placeable8, float f, MeasureScope measureScope, Placeable.PlacementScope placementScope) {
        int iAlign;
        FloatProducer floatProducer;
        FloatProducer floatProducer2;
        LayoutDirection layoutDirection;
        int i5;
        Placeable placeable9;
        int i6;
        FloatProducer floatProducer3;
        if (ref$ObjectRef.element != 0) {
            if (z) {
                iAlign = 0;
            } else {
                iAlign = textFieldMeasurePolicy.singleLine ? Alignment.Companion.getCenterVertically().align(((Placeable) ref$ObjectRef.element).getHeight(), i) : placementScope.mo233roundToPx0680j_4(textFieldMeasurePolicy.minimizedLabelHalfHeight) + i2;
            }
            int i7 = z ? 0 : i2;
            Placeable placeable10 = (Placeable) ref$ObjectRef.element;
            FloatProducer floatProducer4 = textFieldMeasurePolicy.placeholderAlpha;
            FloatProducer floatProducer5 = textFieldMeasurePolicy.affixAlpha;
            int height = i2 + (z ? 0 : placeable10.getHeight());
            LayoutDirection layoutDirection2 = measureScope.getLayoutDirection();
            int height2 = z ? placeable10.getHeight() : 0;
            placementScope.place(placeable7, 0, height2, 0.0f);
            int heightOrZero = (i4 - LayoutUtilKt.getHeightOrZero(placeable8)) - (z ? placeable10.getHeight() : 0);
            if (placeable3 != null) {
                i5 = height2;
                floatProducer = floatProducer4;
                layoutDirection = layoutDirection2;
                floatProducer2 = floatProducer5;
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, 0, Alignment.Companion.getCenterVertically().align(placeable3.getHeight(), heightOrZero) + height2, 0.0f, 4, null);
            } else {
                floatProducer = floatProducer4;
                floatProducer2 = floatProducer5;
                layoutDirection = layoutDirection2;
                i5 = height2;
            }
            int iLerp = MathHelpersKt.lerp(f, iAlign, i7);
            if (z) {
                placementScope.place(placeable10, TextFieldImplKt.getMinimizedAlignment(textFieldMeasurePolicy.labelPosition).align(placeable10.getWidth(), i3, layoutDirection), iLerp, 0.0f);
            } else {
                int widthOrZero = layoutDirection == LayoutDirection.Ltr ? LayoutUtilKt.getWidthOrZero(placeable3) : LayoutUtilKt.getWidthOrZero(placeable4);
                placementScope.place(placeable10, MathHelpersKt.lerp(f, TextFieldImplKt.getExpandedAlignment(textFieldMeasurePolicy.labelPosition).align(placeable10.getWidth(), (i3 - LayoutUtilKt.getWidthOrZero(placeable3)) - LayoutUtilKt.getWidthOrZero(placeable4), layoutDirection) + widthOrZero, TextFieldImplKt.getMinimizedAlignment(textFieldMeasurePolicy.labelPosition).align(placeable10.getWidth(), (i3 - LayoutUtilKt.getWidthOrZero(placeable3)) - LayoutUtilKt.getWidthOrZero(placeable4), layoutDirection) + widthOrZero), iLerp, 0.0f);
            }
            if (placeable5 != null) {
                TextFieldMeasurePolicy$$ExternalSyntheticLambda5 textFieldMeasurePolicy$$ExternalSyntheticLambda5 = new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(0);
                floatProducer3 = floatProducer2;
                textFieldMeasurePolicy$$ExternalSyntheticLambda5.f$0 = floatProducer3;
                VarHandle.storeStoreFence();
                i6 = heightOrZero;
                Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable5, LayoutUtilKt.getWidthOrZero(placeable3), i5 + height, 0.0f, textFieldMeasurePolicy$$ExternalSyntheticLambda5, 4, (Object) null);
                placeable9 = placeable5;
            } else {
                placeable9 = placeable5;
                i6 = heightOrZero;
                floatProducer3 = floatProducer2;
            }
            int widthOrZero2 = LayoutUtilKt.getWidthOrZero(placeable9) + LayoutUtilKt.getWidthOrZero(placeable3);
            int i8 = i5 + height;
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, widthOrZero2, i8, 0.0f, 4, null);
            if (placeable2 != null) {
                TextFieldMeasurePolicy$$ExternalSyntheticLambda5 textFieldMeasurePolicy$$ExternalSyntheticLambda52 = new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(2);
                textFieldMeasurePolicy$$ExternalSyntheticLambda52.f$0 = floatProducer;
                VarHandle.storeStoreFence();
                Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable2, widthOrZero2, i8, 0.0f, textFieldMeasurePolicy$$ExternalSyntheticLambda52, 4, (Object) null);
            }
            if (placeable6 != null) {
                int widthOrZero3 = (i3 - LayoutUtilKt.getWidthOrZero(placeable4)) - placeable6.getWidth();
                TextFieldMeasurePolicy$$ExternalSyntheticLambda5 textFieldMeasurePolicy$$ExternalSyntheticLambda53 = new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(3);
                textFieldMeasurePolicy$$ExternalSyntheticLambda53.f$0 = floatProducer3;
                VarHandle.storeStoreFence();
                Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable6, widthOrZero3, i8, 0.0f, textFieldMeasurePolicy$$ExternalSyntheticLambda53, 4, (Object) null);
            }
            if (placeable4 != null) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, i3 - placeable4.getWidth(), Alignment.Companion.getCenterVertically().align(placeable4.getHeight(), i6) + i5, 0.0f, 4, null);
            }
            if (placeable8 != null) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable8, 0, i5 + i6, 0.0f, 4, null);
            }
        } else {
            FloatProducer floatProducer6 = textFieldMeasurePolicy.placeholderAlpha;
            FloatProducer floatProducer7 = textFieldMeasurePolicy.affixAlpha;
            float density = placementScope.getDensity();
            placementScope.m3854place70tqf50(placeable7, IntOffset.Companion.m4554getZeronOccac(), 0.0f);
            int heightOrZero2 = i4 - LayoutUtilKt.getHeightOrZero(placeable8);
            int iRoundToInt = MathKt.roundToInt(textFieldMeasurePolicy.paddingValues.mo431calculateTopPaddingD9Ej5fM() * density);
            if (placeable3 != null) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, 0, Alignment.Companion.getCenterVertically().align(placeable3.getHeight(), heightOrZero2), 0.0f, 4, null);
            }
            if (placeable5 != null) {
                int widthOrZero4 = LayoutUtilKt.getWidthOrZero(placeable3);
                int iPlaceWithoutLabel$calculateVerticalPosition = placeWithoutLabel$calculateVerticalPosition(textFieldMeasurePolicy, heightOrZero2, iRoundToInt, placeable5);
                TextFieldMeasurePolicy$$ExternalSyntheticLambda5 textFieldMeasurePolicy$$ExternalSyntheticLambda54 = new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(4);
                textFieldMeasurePolicy$$ExternalSyntheticLambda54.f$0 = floatProducer7;
                VarHandle.storeStoreFence();
                Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable5, widthOrZero4, iPlaceWithoutLabel$calculateVerticalPosition, 0.0f, textFieldMeasurePolicy$$ExternalSyntheticLambda54, 4, (Object) null);
            }
            int widthOrZero5 = LayoutUtilKt.getWidthOrZero(placeable5) + LayoutUtilKt.getWidthOrZero(placeable3);
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, widthOrZero5, placeWithoutLabel$calculateVerticalPosition(textFieldMeasurePolicy, heightOrZero2, iRoundToInt, placeable), 0.0f, 4, null);
            if (placeable2 != null) {
                int iPlaceWithoutLabel$calculateVerticalPosition2 = placeWithoutLabel$calculateVerticalPosition(textFieldMeasurePolicy, heightOrZero2, iRoundToInt, placeable2);
                TextFieldMeasurePolicy$$ExternalSyntheticLambda5 textFieldMeasurePolicy$$ExternalSyntheticLambda55 = new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(5);
                textFieldMeasurePolicy$$ExternalSyntheticLambda55.f$0 = floatProducer6;
                VarHandle.storeStoreFence();
                Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable2, widthOrZero5, iPlaceWithoutLabel$calculateVerticalPosition2, 0.0f, textFieldMeasurePolicy$$ExternalSyntheticLambda55, 4, (Object) null);
            }
            if (placeable6 != null) {
                int widthOrZero6 = (i3 - LayoutUtilKt.getWidthOrZero(placeable4)) - placeable6.getWidth();
                int iPlaceWithoutLabel$calculateVerticalPosition3 = placeWithoutLabel$calculateVerticalPosition(textFieldMeasurePolicy, heightOrZero2, iRoundToInt, placeable6);
                TextFieldMeasurePolicy$$ExternalSyntheticLambda5 textFieldMeasurePolicy$$ExternalSyntheticLambda56 = new TextFieldMeasurePolicy$$ExternalSyntheticLambda5(1);
                textFieldMeasurePolicy$$ExternalSyntheticLambda56.f$0 = floatProducer7;
                VarHandle.storeStoreFence();
                Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable6, widthOrZero6, iPlaceWithoutLabel$calculateVerticalPosition3, 0.0f, textFieldMeasurePolicy$$ExternalSyntheticLambda56, 4, (Object) null);
            }
            if (placeable4 != null) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, i3 - placeable4.getWidth(), Alignment.Companion.getCenterVertically().align(placeable4.getHeight(), heightOrZero2), 0.0f, 4, null);
            }
            if (placeable8 != null) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable8, 0, heightOrZero2, 0.0f, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public TextFieldMeasurePolicy(boolean z, TextFieldLabelPosition textFieldLabelPosition, FloatProducer floatProducer, FloatProducer floatProducer2, FloatProducer floatProducer3, PaddingValues paddingValues, float f) {
        this.singleLine = z;
        this.labelPosition = textFieldLabelPosition;
        this.labelProgress = floatProducer;
        this.placeholderAlpha = floatProducer2;
        this.affixAlpha = floatProducer3;
        this.paddingValues = paddingValues;
        this.minimizedLabelHalfHeight = f;
    }

    public static int intrinsicWidth(List list, int i, Function2 function2) {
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
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj4), TextFieldImplKt.PrefixId)) {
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
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj5), TextFieldImplKt.SuffixId)) {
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
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj6), TextFieldImplKt.LeadingId)) {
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
                int i9 = iIntValue4 + iIntValue5;
                return ConstraintsKt.m4509constrainWidthK40F9xA(Math.max(iIntValue + i9, Math.max((intrinsicMeasurable6 != null ? ((Number) function2.invoke(intrinsicMeasurable6, Integer.valueOf(i))).intValue() : 0) + i9, iIntValue2)) + iIntValue6 + iIntValue3, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15));
            }
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    public static final int placeWithoutLabel$calculateVerticalPosition(TextFieldMeasurePolicy textFieldMeasurePolicy, int i, int i2, Placeable placeable) {
        return textFieldMeasurePolicy.singleLine ? Alignment.Companion.getCenterVertically().align(placeable.getHeight(), i) : i2;
    }

    /* renamed from: calculateHeight-mKXJcVc$1, reason: not valid java name */
    public final int m1732calculateHeightmKXJcVc$1(IntrinsicMeasureScope intrinsicMeasureScope, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, boolean z, float f) {
        int iMo233roundToPx0680j_4 = intrinsicMeasureScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl(this.paddingValues.mo428calculateBottomPaddingD9Ej5fM() + this.paddingValues.mo431calculateTopPaddingD9Ej5fM())) + ((i2 <= 0 || z) ? 0 : Math.max(intrinsicMeasureScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl(this.minimizedLabelHalfHeight * 2.0f)), MathHelpersKt.lerp(MotionTokens.INSTANCE.getEasingEmphasizedAccelerateCubicBezier().transform(f), 0, i2))) + ComparisonsKt___ComparisonsJvmKt.maxOf(i, i7, i5, i6, z ? 0 : MathHelpersKt.lerp(f, i2, 0));
        if (!z) {
            i2 = 0;
        }
        return ConstraintsKt.m4508constrainHeightK40F9xA(Math.max(i3, Math.max(i4, iMo233roundToPx0680j_4)) + i2 + i8, j);
    }

    public final int intrinsicHeight$1(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        int i2;
        int iSubtractConstraintSafely;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        int i3;
        Object obj6;
        Object obj7;
        TextFieldMeasurePolicy textFieldMeasurePolicy = this;
        List list2 = list;
        int size = list2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj), TextFieldImplKt.LeadingId)) {
                break;
            }
            i4++;
        }
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) obj;
        if (intrinsicMeasurable != null) {
            i2 = i;
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(i2, intrinsicMeasurable.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i2))).intValue();
        } else {
            i2 = i;
            iSubtractConstraintSafely = i2;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i5);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj2), TextFieldImplKt.TrailingId)) {
                break;
            }
            i5++;
        }
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) obj2;
        if (intrinsicMeasurable2 != null) {
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, intrinsicMeasurable2.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i2))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i6);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj3), TextFieldImplKt.LabelId)) {
                break;
            }
            i6++;
        }
        Object obj8 = (IntrinsicMeasurable) obj3;
        int iIntValue5 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
        int size4 = list2.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i7);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj4), TextFieldImplKt.PrefixId)) {
                break;
            }
            i7++;
        }
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) obj4;
        if (intrinsicMeasurable3 != null) {
            iIntValue3 = ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, intrinsicMeasurable3.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list2.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i8);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj5), TextFieldImplKt.SuffixId)) {
                break;
            }
            i8++;
        }
        IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) obj5;
        if (intrinsicMeasurable4 != null) {
            iIntValue4 = ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, intrinsicMeasurable4.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list2.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj9 = list.get(i9);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj9), TextFieldImplKt.TextFieldId)) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iSubtractConstraintSafely))).intValue();
                List list3 = list;
                int size7 = list3.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size7) {
                        i3 = iIntValue6;
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i10);
                    i3 = iIntValue6;
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj6), TextFieldImplKt.PlaceholderId)) {
                        break;
                    }
                    i10++;
                    iIntValue6 = i3;
                }
                Object obj10 = (IntrinsicMeasurable) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
                int size8 = list3.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i11);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((IntrinsicMeasurable) obj7), TextFieldImplKt.SupportingId)) {
                        break;
                    }
                    i11++;
                }
                Object obj11 = (IntrinsicMeasurable) obj7;
                return textFieldMeasurePolicy.m1732calculateHeightmKXJcVc$1(intrinsicMeasureScope, i3, iIntValue5, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue7, obj11 != null ? ((Number) function2.invoke(obj11, Integer.valueOf(i2))).intValue() : 0, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), textFieldMeasurePolicy.labelPosition instanceof TextFieldLabelPosition.Above, textFieldMeasurePolicy.labelProgress.invoke());
            }
            i9++;
            textFieldMeasurePolicy = this;
            iIntValue4 = iIntValue4;
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return intrinsicHeight$1(intrinsicMeasureScope, list, i, new TextFieldMeasurePolicy$$ExternalSyntheticLambda0(3));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return intrinsicWidth(list, i, new TextFieldMeasurePolicy$$ExternalSyntheticLambda0(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f6  */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.ui.layout.MeasureResult mo33measure3p2s80s(androidx.compose.ui.layout.MeasureScope r50, java.util.List<? extends androidx.compose.ui.layout.Measurable> r51, long r52) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldMeasurePolicy.mo33measure3p2s80s(androidx.compose.ui.layout.MeasureScope, java.util.List, long):androidx.compose.ui.layout.MeasureResult");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return intrinsicHeight$1(intrinsicMeasureScope, list, i, new TextFieldMeasurePolicy$$ExternalSyntheticLambda0(2));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return intrinsicWidth(list, i, new TextFieldMeasurePolicy$$ExternalSyntheticLambda0(0));
    }
}
