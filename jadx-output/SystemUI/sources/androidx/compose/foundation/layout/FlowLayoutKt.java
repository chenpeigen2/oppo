package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.collection.IntObjectMapKt;
import androidx.collection.IntSetKt;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.CrossAxisAlignment;
import androidx.compose.foundation.layout.FlowLayoutBuildingBlocks;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FlowLayoutKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final CrossAxisAlignment CROSS_AXIS_ALIGNMENT_START;
    private static final CrossAxisAlignment CROSS_AXIS_ALIGNMENT_TOP;

    static {
        CrossAxisAlignment.Companion companion = CrossAxisAlignment.Companion;
        Alignment.Companion companion2 = Alignment.Companion;
        CROSS_AXIS_ALIGNMENT_TOP = companion.vertical$foundation_layout(companion2.getTop());
        CROSS_AXIS_ALIGNMENT_START = companion.horizontal$foundation_layout(companion2.getStart());
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FlowColumn(androidx.compose.ui.Modifier r23, androidx.compose.foundation.layout.Arrangement.Vertical r24, androidx.compose.foundation.layout.Arrangement.Horizontal r25, androidx.compose.ui.Alignment.Horizontal r26, int r27, int r28, androidx.compose.foundation.layout.FlowColumnOverflow r29, kotlin.jvm.functions.Function3 r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.FlowColumn(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.ui.Alignment$Horizontal, int, int, androidx.compose.foundation.layout.FlowColumnOverflow, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FlowRow(androidx.compose.ui.Modifier r23, androidx.compose.foundation.layout.Arrangement.Horizontal r24, androidx.compose.foundation.layout.Arrangement.Vertical r25, androidx.compose.ui.Alignment.Vertical r26, int r27, int r28, androidx.compose.foundation.layout.FlowRowOverflow r29, kotlin.jvm.functions.Function3 r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.FlowRow(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.ui.Alignment$Vertical, int, int, androidx.compose.foundation.layout.FlowRowOverflow, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: breakDownItems-di9J0FM, reason: not valid java name */
    public static final MeasureResult m409breakDownItemsdi9J0FM(MeasureScope measureScope, FlowLineMeasurePolicy flowLineMeasurePolicy, Iterator<? extends Measurable> it, float f, float f2, long j, int i, int i2, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i3;
        int i4;
        FlowLineInfo flowLineInfo;
        Measurable next;
        MutableVector mutableVector;
        IntIntPair intIntPairM27boximpl;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfo;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo;
        MutableIntObjectMap mutableIntObjectMap;
        int i5;
        int i6;
        MeasureScope measureScope2;
        FlowLineMeasurePolicy flowLineMeasurePolicy2;
        int[] iArr;
        int[] iArr2;
        long j2;
        int i7;
        int height;
        int width;
        int i8;
        MutableIntObjectMap mutableIntObjectMap2;
        Measurable next2;
        IntIntPair intIntPairM27boximpl2;
        Integer num;
        IntIntPair intIntPairM27boximpl3;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfo2;
        int i9;
        MutableIntList mutableIntList;
        MutableIntList mutableIntList2;
        int i10;
        MutableIntSet mutableIntSet;
        int i11;
        int i12;
        int i13;
        FlowLayoutData flowLayoutData;
        MeasureScope measureScope3 = measureScope;
        FlowLineMeasurePolicy flowLineMeasurePolicy3 = flowLineMeasurePolicy;
        Iterator<? extends Measurable> it2 = it;
        MutableVector mutableVector2 = new MutableVector(new MeasureResult[16], 0);
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        int iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        MutableIntObjectMap mutableIntObjectMapMutableIntObjectMapOf = IntObjectMapKt.mutableIntObjectMapOf();
        ArrayList arrayList = new ArrayList();
        int iCeil = (int) Math.ceil(measureScope3.mo239toPx0680j_4(f));
        int iCeil2 = (int) Math.ceil(measureScope3.mo239toPx0680j_4(f2));
        long jConstraints = ConstraintsKt.Constraints(0, iM4498getMaxWidthimpl, 0, iM4497getMaxHeightimpl);
        long jM448toBoxConstraintsOenEA2s = OrientationIndependentConstraints.m448toBoxConstraintsOenEA2s(ConstraintsKt.Constraints(0, Constraints.m4498getMaxWidthimpl(jConstraints), (14 & 4) != 0 ? Constraints.m4499getMinHeightimpl(jConstraints) : 0, Constraints.m4497getMaxHeightimpl(jConstraints)), ((FlowMeasurePolicy) flowLineMeasurePolicy3).isHorizontal ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (it2 instanceof ContextualFlowItemIterator) {
            i3 = iCeil;
            i4 = iCeil2;
            flowLineInfo = new FlowLineInfo(measureScope3.mo236toDpu2uoSUM(iM4498getMaxWidthimpl), measureScope3.mo236toDpu2uoSUM(iM4497getMaxHeightimpl));
        } else {
            i3 = iCeil;
            i4 = iCeil2;
            flowLineInfo = null;
        }
        if (it2.hasNext()) {
            try {
                if (it2 instanceof ContextualFlowItemIterator) {
                    flowLineInfo.getClass();
                    next = ((ContextualFlowItemIterator) it2).getNext$foundation_layout(flowLineInfo);
                } else {
                    next = it2.next();
                }
            } catch (IndexOutOfBoundsException unused) {
            }
        } else {
            next = null;
        }
        if (next != null) {
            mutableVector = mutableVector2;
            FlowLayoutKt$$ExternalSyntheticLambda5 flowLayoutKt$$ExternalSyntheticLambda5 = new FlowLayoutKt$$ExternalSyntheticLambda5(0);
            flowLayoutKt$$ExternalSyntheticLambda5.f$0 = ref$ObjectRef;
            VarHandle.storeStoreFence();
            intIntPairM27boximpl = IntIntPair.m27boximpl(m410measureAndCacherqJ1uqs(next, flowLineMeasurePolicy3, jM448toBoxConstraintsOenEA2s, flowLayoutKt$$ExternalSyntheticLambda5));
        } else {
            mutableVector = mutableVector2;
            intIntPairM27boximpl = null;
        }
        Integer numValueOf = intIntPairM27boximpl != null ? Integer.valueOf((int) (intIntPairM27boximpl.packedValue >> 32)) : null;
        Integer numValueOf2 = intIntPairM27boximpl != null ? Integer.valueOf((int) (intIntPairM27boximpl.packedValue & 4294967295L)) : null;
        MutableIntList mutableIntList3 = new MutableIntList();
        Integer num2 = numValueOf;
        MutableIntList mutableIntList4 = new MutableIntList();
        Integer num3 = numValueOf2;
        MutableIntSet mutableIntSetMutableIntSetOf = IntSetKt.mutableIntSetOf();
        Measurable measurable = next;
        IntIntPair intIntPair = intIntPairM27boximpl;
        FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = new FlowLayoutBuildingBlocks(i, flowLayoutOverflowState, j, i2, i3, i4);
        int i14 = i3;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfoM407getWrapInfoOpUlnko = flowLayoutBuildingBlocks.m407getWrapInfoOpUlnko(it2.hasNext(), 0, IntIntPair.m28constructorimpl(iM4498getMaxWidthimpl, iM4497getMaxHeightimpl), intIntPair, 0, 0, 0, false, false);
        if (wrapInfoM407getWrapInfoOpUlnko.isLastItemInContainer) {
            wrapInfo = wrapInfoM407getWrapInfoOpUlnko;
            wrapEllipsisInfo = flowLayoutBuildingBlocks.getWrapEllipsisInfo(wrapInfo, intIntPair != null, -1, 0, iM4498getMaxWidthimpl, 0);
        } else {
            wrapInfo = wrapInfoM407getWrapInfoOpUlnko;
            wrapEllipsisInfo = null;
        }
        int i15 = iM4498getMaxWidthimpl;
        MutableIntSet mutableIntSet2 = mutableIntSetMutableIntSetOf;
        FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo2 = wrapEllipsisInfo;
        int i16 = iM4500getMinWidthimpl;
        Measurable measurable2 = measurable;
        int i17 = 0;
        boolean z = false;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = iM4497getMaxHeightimpl;
        MutableIntList mutableIntList5 = mutableIntList3;
        FlowLayoutBuildingBlocks.WrapInfo wrapInfo3 = wrapInfo;
        int i23 = 0;
        int i24 = i15;
        while (!wrapInfo3.isLastItemInContainer && measurable2 != null) {
            num2.getClass();
            int iIntValue = num2.intValue();
            num3.getClass();
            MutableIntList mutableIntList6 = mutableIntList4;
            int i25 = i18 + iIntValue;
            int iMax = Math.max(i17, num3.intValue());
            int i26 = i24 - iIntValue;
            int i27 = i23 + 1;
            int i28 = i15;
            flowLayoutOverflowState.setItemShown$foundation_layout(i27);
            arrayList.add(measurable2);
            mutableIntObjectMapMutableIntObjectMapOf.set(i23, ref$ObjectRef.element);
            Object parentData = measurable2.getParentData();
            RowColumnParentData rowColumnParentData = parentData instanceof RowColumnParentData ? (RowColumnParentData) parentData : null;
            if (((rowColumnParentData == null || (flowLayoutData = rowColumnParentData.getFlowLayoutData()) == null) ? null : Float.valueOf(flowLayoutData.getFillCrossAxisFraction())) != null) {
                z = true;
            }
            int i29 = i27 - i21;
            boolean z2 = i29 < i;
            if (flowLineInfo != null) {
                if (z2) {
                    i8 = i29;
                    i11 = i19;
                } else {
                    i8 = i29;
                    i11 = i19 + 1;
                }
                int i30 = z2 ? i8 : 0;
                if (z2) {
                    int i31 = i26 - i14;
                    i12 = i31 < 0 ? 0 : i31;
                } else {
                    i12 = i28;
                }
                float fMo236toDpu2uoSUM = measureScope3.mo236toDpu2uoSUM(i12);
                if (z2) {
                    mutableIntObjectMap2 = mutableIntObjectMapMutableIntObjectMapOf;
                    i13 = i22;
                } else {
                    int i32 = (i22 - iMax) - i4;
                    mutableIntObjectMap2 = mutableIntObjectMapMutableIntObjectMapOf;
                    i13 = i32 < 0 ? 0 : i32;
                }
                float fMo236toDpu2uoSUM2 = measureScope3.mo236toDpu2uoSUM(i13);
                flowLineInfo.lineIndex = i11;
                flowLineInfo.positionInLine = i30;
                flowLineInfo.maxMainAxisSize = fMo236toDpu2uoSUM;
                flowLineInfo.maxCrossAxisSize = fMo236toDpu2uoSUM2;
            } else {
                i8 = i29;
                mutableIntObjectMap2 = mutableIntObjectMapMutableIntObjectMapOf;
            }
            if (it2.hasNext()) {
                try {
                    if (it2 instanceof ContextualFlowItemIterator) {
                        flowLineInfo.getClass();
                        next2 = ((ContextualFlowItemIterator) it2).getNext$foundation_layout(flowLineInfo);
                    } else {
                        next2 = it2.next();
                    }
                } catch (IndexOutOfBoundsException unused2) {
                }
            } else {
                next2 = null;
            }
            ref$ObjectRef.element = null;
            if (next2 != null) {
                FlowLayoutKt$$ExternalSyntheticLambda5 flowLayoutKt$$ExternalSyntheticLambda52 = new FlowLayoutKt$$ExternalSyntheticLambda5(1);
                flowLayoutKt$$ExternalSyntheticLambda52.f$0 = ref$ObjectRef;
                VarHandle.storeStoreFence();
                intIntPairM27boximpl2 = IntIntPair.m27boximpl(m410measureAndCacherqJ1uqs(next2, flowLineMeasurePolicy3, jM448toBoxConstraintsOenEA2s, flowLayoutKt$$ExternalSyntheticLambda52));
            } else {
                intIntPairM27boximpl2 = null;
            }
            ArrayList arrayList2 = arrayList;
            Integer numValueOf3 = intIntPairM27boximpl2 != null ? Integer.valueOf(((int) (intIntPairM27boximpl2.packedValue >> 32)) + i14) : null;
            Measurable measurable3 = next2;
            Integer numValueOf4 = intIntPairM27boximpl2 != null ? Integer.valueOf((int) (intIntPairM27boximpl2.packedValue & 4294967295L)) : null;
            boolean zHasNext = it.hasNext();
            int i33 = i19;
            long jM28constructorimpl = IntIntPair.m28constructorimpl(i26, i22);
            if (intIntPairM27boximpl2 == null) {
                num = numValueOf4;
                intIntPairM27boximpl3 = null;
            } else {
                numValueOf3.getClass();
                int iIntValue2 = numValueOf3.intValue();
                numValueOf4.getClass();
                num = numValueOf4;
                intIntPairM27boximpl3 = IntIntPair.m27boximpl(IntIntPair.m28constructorimpl(iIntValue2, num.intValue()));
            }
            FlowLayoutBuildingBlocks.WrapInfo wrapInfoM407getWrapInfoOpUlnko2 = flowLayoutBuildingBlocks.m407getWrapInfoOpUlnko(zHasNext, i8, jM28constructorimpl, intIntPairM27boximpl3, i33, i20, iMax, false, false);
            int i34 = iMax;
            FlowLineInfo flowLineInfo2 = flowLineInfo;
            if (wrapInfoM407getWrapInfoOpUlnko2.isLastItemInLine) {
                int iMin = Math.min(Math.max(i16, i25), i28);
                int i35 = i20 + i34;
                wrapInfo2 = wrapInfoM407getWrapInfoOpUlnko2;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo3 = flowLayoutBuildingBlocks.getWrapEllipsisInfo(wrapInfo2, intIntPairM27boximpl2 != null, i33, i35, i26, i8);
                mutableIntList2 = mutableIntList6;
                mutableIntList2.add(i34);
                MutableIntSet mutableIntSet3 = mutableIntSet2;
                if (z) {
                    mutableIntSet3.plusAssign(i33);
                }
                i22 = (iM4497getMaxHeightimpl - i35) - i4;
                wrapEllipsisInfo2 = wrapEllipsisInfo3;
                mutableIntList = mutableIntList5;
                mutableIntList.add(i27);
                numValueOf3 = numValueOf3 != null ? Integer.valueOf(numValueOf3.intValue() - i14) : null;
                i19 = i33 + 1;
                i20 = i35 + i4;
                i21 = i27;
                i28 = i28;
                i9 = i28;
                z = false;
                i10 = 0;
                mutableIntSet = mutableIntSet3;
                i34 = 0;
                i16 = iMin;
            } else {
                wrapInfo2 = wrapInfoM407getWrapInfoOpUlnko2;
                i9 = i26;
                mutableIntList = mutableIntList5;
                mutableIntList2 = mutableIntList6;
                i10 = i25;
                mutableIntSet = mutableIntSet2;
                i19 = i33;
            }
            num2 = numValueOf3;
            mutableIntSet2 = mutableIntSet;
            wrapInfo3 = wrapInfo2;
            flowLineInfo = flowLineInfo2;
            mutableIntObjectMapMutableIntObjectMapOf = mutableIntObjectMap2;
            mutableIntList4 = mutableIntList2;
            i23 = i27;
            num3 = num;
            i24 = i9;
            i17 = i34;
            measurable2 = measurable3;
            arrayList = arrayList2;
            i15 = i28;
            i18 = i10;
            mutableIntList5 = mutableIntList;
            it2 = it;
        }
        MutableIntObjectMap mutableIntObjectMap3 = mutableIntObjectMapMutableIntObjectMapOf;
        ArrayList arrayList3 = arrayList;
        MutableIntList mutableIntList7 = mutableIntList4;
        MutableIntList mutableIntList8 = mutableIntList5;
        int i36 = i16;
        MutableIntSet mutableIntSet4 = mutableIntSet2;
        if (wrapEllipsisInfo2 != null) {
            arrayList3.add(wrapEllipsisInfo2.getEllipsis());
            mutableIntObjectMap = mutableIntObjectMap3;
            mutableIntObjectMap.set(arrayList3.size() - 1, wrapEllipsisInfo2.getPlaceable());
            int i37 = mutableIntList8._size - 1;
            if (wrapEllipsisInfo2.getPlaceEllipsisOnLastContentLine()) {
                int i38 = mutableIntList8._size - 1;
                mutableIntList7.set(i37, Math.max(mutableIntList7.get(i37), (int) (wrapEllipsisInfo2.m408getEllipsisSizeOO21N7I() & 4294967295L)));
                mutableIntList8.set(i38, mutableIntList8.last() + 1);
            } else {
                mutableIntList7.add((int) (wrapEllipsisInfo2.m408getEllipsisSizeOO21N7I() & 4294967295L));
                mutableIntList8.add(mutableIntList8.last() + 1);
            }
        } else {
            mutableIntObjectMap = mutableIntObjectMap3;
        }
        int size = arrayList3.size();
        Placeable[] placeableArr = new Placeable[size];
        for (int i39 = 0; i39 < size; i39++) {
            placeableArr[i39] = mutableIntObjectMap.get(i39);
        }
        int i40 = mutableIntList8._size;
        int[] iArr3 = new int[i40];
        int[] iArr4 = new int[i40];
        int[] iArr5 = mutableIntList8.content;
        int iMax2 = i36;
        int i41 = 0;
        int i42 = 0;
        int i43 = 0;
        while (i42 < i40) {
            int i44 = iArr5[i42];
            int iM4497getMaxHeightimpl2 = mutableIntList7.get(i42);
            if (mutableIntSet4.contains(i42)) {
                i7 = iM4497getMaxHeightimpl2;
            } else {
                i7 = Integer.MAX_VALUE;
                if (Constraints.m4497getMaxHeightimpl(jConstraints) != Integer.MAX_VALUE) {
                    iM4497getMaxHeightimpl2 = Constraints.m4497getMaxHeightimpl(jConstraints) - i43;
                    i7 = iM4497getMaxHeightimpl2;
                }
            }
            MutableIntList mutableIntList9 = mutableIntList7;
            int[] iArr6 = iArr5;
            FlowLineMeasurePolicy flowLineMeasurePolicy4 = flowLineMeasurePolicy3;
            ArrayList arrayList4 = arrayList3;
            int[] iArr7 = iArr4;
            int i45 = iMax2;
            MeasureResult measureResultMeasure = RowColumnMeasurePolicyKt.measure(flowLineMeasurePolicy4, i45, Constraints.m4499getMinHeightimpl(jConstraints), Constraints.m4498getMaxWidthimpl(jConstraints), i7, i14, measureScope3, arrayList4, placeableArr, i41, i44, iArr3, i42);
            if (((FlowMeasurePolicy) flowLineMeasurePolicy).isHorizontal) {
                height = measureResultMeasure.getWidth();
                width = measureResultMeasure.getHeight();
            } else {
                height = measureResultMeasure.getHeight();
                width = measureResultMeasure.getWidth();
            }
            iArr7[i42] = width;
            i43 += width;
            iMax2 = Math.max(i45, height);
            mutableVector.add(measureResultMeasure);
            i42++;
            i41 = i44;
            iArr4 = iArr7;
            iArr5 = iArr6;
            mutableIntList7 = mutableIntList9;
            measureScope3 = measureScope;
            arrayList3 = arrayList4;
            flowLineMeasurePolicy3 = flowLineMeasurePolicy;
        }
        int[] iArr8 = iArr4;
        MutableVector mutableVector3 = mutableVector;
        int i46 = iMax2;
        if (mutableVector3.getSize() == 0) {
            i5 = 0;
            i6 = 0;
            measureScope2 = measureScope;
            flowLineMeasurePolicy2 = flowLineMeasurePolicy;
            j2 = j;
            iArr = iArr3;
            iArr2 = iArr8;
        } else {
            i5 = i46;
            i6 = i43;
            measureScope2 = measureScope;
            flowLineMeasurePolicy2 = flowLineMeasurePolicy;
            iArr = iArr3;
            iArr2 = iArr8;
            j2 = j;
        }
        return m411placeHelperBmaY500(measureScope2, j2, i5, i6, iArr2, mutableVector3, flowLineMeasurePolicy2, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.layout.MeasurePolicy columnMeasurementHelper(androidx.compose.foundation.layout.Arrangement.Vertical r11, androidx.compose.foundation.layout.Arrangement.Horizontal r12, int r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.columnMeasurementHelper (FlowLayout.kt:500)"
            r2 = -2013098357(0xffffffff88028e8b, float:-3.928801E-34)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r15, r0, r1)
        Lf:
            r0 = r15 & 14
            r0 = r0 ^ 6
            r1 = 4
            r2 = 0
            r3 = 1
            if (r0 <= r1) goto L1e
            boolean r0 = r14.changed(r11)
            if (r0 != 0) goto L22
        L1e:
            r0 = r15 & 6
            if (r0 != r1) goto L24
        L22:
            r0 = r3
            goto L25
        L24:
            r0 = r2
        L25:
            r1 = r15 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r4 = 32
            if (r1 <= r4) goto L33
            boolean r1 = r14.changed(r12)
            if (r1 != 0) goto L37
        L33:
            r1 = r15 & 48
            if (r1 != r4) goto L39
        L37:
            r1 = r3
            goto L3a
        L39:
            r1 = r2
        L3a:
            r0 = r0 | r1
            r1 = r15 & 896(0x380, float:1.256E-42)
            r1 = r1 ^ 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r1 <= r4) goto L49
            boolean r1 = r14.changed(r13)
            if (r1 != 0) goto L4d
        L49:
            r15 = r15 & 384(0x180, float:5.38E-43)
            if (r15 != r4) goto L4e
        L4d:
            r2 = r3
        L4e:
            r15 = r0 | r2
            java.lang.Object r0 = r14.rememberedValue()
            if (r15 != 0) goto L5e
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            if (r0 != r15) goto L8b
        L5e:
            float r5 = r11.mo390getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.CrossAxisAlignment r6 = androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_START
            float r7 = r12.mo390getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.FlowRowOverflow$Companion r15 = androidx.compose.foundation.layout.FlowRowOverflow.Companion
            androidx.compose.foundation.layout.FlowRowOverflow r15 = r15.getVisible()
            androidx.compose.foundation.layout.FlowLayoutOverflowState r10 = r15.createOverflowState$foundation_layout()
            androidx.compose.foundation.layout.FlowMeasurePolicy r1 = new androidx.compose.foundation.layout.FlowMeasurePolicy
            r2 = 0
            r9 = 2147483647(0x7fffffff, float:NaN)
            r4 = r11
            r3 = r12
            r8 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1 r0 = new androidx.compose.foundation.layout.FlowLayoutKt$columnMeasurementHelper$1$1
            r0.<init>()
            r0.$measurePolicy = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r14.updateRememberedValue(r0)
        L8b:
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L96
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L96:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.columnMeasurementHelper(androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, int, androidx.compose.runtime.Composer, int):androidx.compose.ui.layout.MeasurePolicy");
    }

    public static final MultiContentMeasurePolicy columnMeasurementMultiContentHelper(Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, Alignment.Horizontal horizontal2, int i, int i2, FlowLayoutOverflowState flowLayoutOverflowState, Composer composer, int i3) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-308635847, i3, -1, "androidx.compose.foundation.layout.columnMeasurementMultiContentHelper (FlowLayout.kt:528)");
        }
        boolean zChanged = ((((i3 & 14) ^ 6) > 4 && composer.changed(vertical)) || (i3 & 6) == 4) | ((((i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(horizontal)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.changed(horizontal2)) || (i3 & 384) == 256) | ((((i3 & 7168) ^ 3072) > 2048 && composer.changed(i)) || (i3 & 3072) == 2048) | ((((57344 & i3) ^ 24576) > 16384 && composer.changed(i2)) || (i3 & 24576) == 16384) | composer.changed(flowLayoutOverflowState);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            FlowMeasurePolicy flowMeasurePolicy = new FlowMeasurePolicy(false, horizontal, vertical, vertical.mo390getSpacingD9Ej5fM(), CrossAxisAlignment.Companion.horizontal$foundation_layout(horizontal2), horizontal.mo390getSpacingD9Ej5fM(), i, i2, flowLayoutOverflowState);
            composer.updateRememberedValue(flowMeasurePolicy);
            objRememberedValue = flowMeasurePolicy;
        }
        FlowMeasurePolicy flowMeasurePolicy2 = (FlowMeasurePolicy) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return flowMeasurePolicy2;
    }

    public static final int crossAxisMin(IntrinsicMeasurable intrinsicMeasurable, boolean z, int i) {
        return z ? intrinsicMeasurable.minIntrinsicHeight(i) : intrinsicMeasurable.minIntrinsicWidth(i);
    }

    public static final CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_START() {
        return CROSS_AXIS_ALIGNMENT_START;
    }

    public static final CrossAxisAlignment getCROSS_AXIS_ALIGNMENT_TOP() {
        return CROSS_AXIS_ALIGNMENT_TOP;
    }

    public static final int mainAxisMin(IntrinsicMeasurable intrinsicMeasurable, boolean z, int i) {
        return z ? intrinsicMeasurable.minIntrinsicWidth(i) : intrinsicMeasurable.minIntrinsicHeight(i);
    }

    /* renamed from: measureAndCache-rqJ1uqs, reason: not valid java name */
    public static final long m410measureAndCacherqJ1uqs(Measurable measurable, FlowLineMeasurePolicy flowLineMeasurePolicy, long j, Function1 function1) {
        FlowLayoutData flowLayoutData;
        if (RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(measurable)) == 0.0f) {
            RowColumnParentData rowColumnParentData = RowColumnImplKt.getRowColumnParentData(measurable);
            if (((rowColumnParentData == null || (flowLayoutData = rowColumnParentData.getFlowLayoutData()) == null) ? null : Float.valueOf(flowLayoutData.getFillCrossAxisFraction())) == null) {
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
                function1.invoke(placeableMo3825measureBRTryo0);
                FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) flowLineMeasurePolicy;
                return IntIntPair.m28constructorimpl(flowMeasurePolicy.mainAxisSize(placeableMo3825measureBRTryo0), flowMeasurePolicy.crossAxisSize(placeableMo3825measureBRTryo0));
            }
        }
        int iMainAxisMin = mainAxisMin(measurable, ((FlowMeasurePolicy) flowLineMeasurePolicy).isHorizontal, Integer.MAX_VALUE);
        return IntIntPair.m28constructorimpl(iMainAxisMin, crossAxisMin(measurable, ((FlowMeasurePolicy) flowLineMeasurePolicy).isHorizontal, iMainAxisMin));
    }

    /* renamed from: placeHelper-BmaY500, reason: not valid java name */
    public static final MeasureResult m411placeHelperBmaY500(MeasureScope measureScope, long j, int i, int i2, int[] iArr, MutableVector mutableVector, FlowLineMeasurePolicy flowLineMeasurePolicy, int[] iArr2) {
        int iM4497getMaxHeightimpl;
        int i3;
        int i4;
        boolean z = ((FlowMeasurePolicy) flowLineMeasurePolicy).isHorizontal;
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) flowLineMeasurePolicy;
        Arrangement.Vertical verticalArrangement = flowMeasurePolicy.getVerticalArrangement();
        Arrangement.Horizontal horizontalArrangement = flowMeasurePolicy.getHorizontalArrangement();
        if (z) {
            int size = ((mutableVector.getSize() - 1) * measureScope.mo233roundToPx0680j_4(verticalArrangement.mo390getSpacingD9Ej5fM())) + i2;
            int iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
            iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
            if (size < iM4499getMinHeightimpl) {
                size = iM4499getMinHeightimpl;
            }
            if (size <= iM4497getMaxHeightimpl) {
                iM4497getMaxHeightimpl = size;
            }
            verticalArrangement.arrange(measureScope, iM4497getMaxHeightimpl, iArr, iArr2);
        } else {
            int size2 = ((mutableVector.getSize() - 1) * measureScope.mo233roundToPx0680j_4(horizontalArrangement.mo390getSpacingD9Ej5fM())) + i2;
            int iM4499getMinHeightimpl2 = Constraints.m4499getMinHeightimpl(j);
            int iM4497getMaxHeightimpl2 = Constraints.m4497getMaxHeightimpl(j);
            if (size2 < iM4499getMinHeightimpl2) {
                size2 = iM4499getMinHeightimpl2;
            }
            int i5 = size2 > iM4497getMaxHeightimpl2 ? iM4497getMaxHeightimpl2 : size2;
            horizontalArrangement.arrange(measureScope, i5, iArr, measureScope.getLayoutDirection(), iArr2);
            iM4497getMaxHeightimpl = i5;
        }
        int iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        if (i < iM4500getMinWidthimpl) {
            i = iM4500getMinWidthimpl;
        }
        if (i <= iM4498getMaxWidthimpl) {
            iM4498getMaxWidthimpl = i;
        }
        if (z) {
            i4 = iM4498getMaxWidthimpl;
            i3 = iM4497getMaxHeightimpl;
        } else {
            i3 = iM4498getMaxWidthimpl;
            i4 = iM4497getMaxHeightimpl;
        }
        FlowLayoutKt$$ExternalSyntheticLambda5 flowLayoutKt$$ExternalSyntheticLambda5 = new FlowLayoutKt$$ExternalSyntheticLambda5(2);
        flowLayoutKt$$ExternalSyntheticLambda5.f$0 = mutableVector;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i4, i3, null, flowLayoutKt$$ExternalSyntheticLambda5, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.layout.MeasurePolicy rowMeasurementHelper(androidx.compose.foundation.layout.Arrangement.Horizontal r11, androidx.compose.foundation.layout.Arrangement.Vertical r12, int r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.rowMeasurementHelper (FlowLayout.kt:439)"
            r2 = 1479255111(0x582ba447, float:7.548882E14)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r15, r0, r1)
        Lf:
            r0 = r15 & 14
            r0 = r0 ^ 6
            r1 = 4
            r2 = 0
            r3 = 1
            if (r0 <= r1) goto L1e
            boolean r0 = r14.changed(r11)
            if (r0 != 0) goto L22
        L1e:
            r0 = r15 & 6
            if (r0 != r1) goto L24
        L22:
            r0 = r3
            goto L25
        L24:
            r0 = r2
        L25:
            r1 = r15 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r4 = 32
            if (r1 <= r4) goto L33
            boolean r1 = r14.changed(r12)
            if (r1 != 0) goto L37
        L33:
            r1 = r15 & 48
            if (r1 != r4) goto L39
        L37:
            r1 = r3
            goto L3a
        L39:
            r1 = r2
        L3a:
            r0 = r0 | r1
            r1 = r15 & 896(0x380, float:1.256E-42)
            r1 = r1 ^ 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r1 <= r4) goto L49
            boolean r1 = r14.changed(r13)
            if (r1 != 0) goto L4d
        L49:
            r15 = r15 & 384(0x180, float:5.38E-43)
            if (r15 != r4) goto L4e
        L4d:
            r2 = r3
        L4e:
            r15 = r0 | r2
            java.lang.Object r0 = r14.rememberedValue()
            if (r15 != 0) goto L5e
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            if (r0 != r15) goto L8b
        L5e:
            float r5 = r11.mo390getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.CrossAxisAlignment r6 = androidx.compose.foundation.layout.FlowLayoutKt.CROSS_AXIS_ALIGNMENT_TOP
            float r7 = r12.mo390getSpacingD9Ej5fM()
            androidx.compose.foundation.layout.FlowRowOverflow$Companion r15 = androidx.compose.foundation.layout.FlowRowOverflow.Companion
            androidx.compose.foundation.layout.FlowRowOverflow r15 = r15.getVisible()
            androidx.compose.foundation.layout.FlowLayoutOverflowState r10 = r15.createOverflowState$foundation_layout()
            androidx.compose.foundation.layout.FlowMeasurePolicy r1 = new androidx.compose.foundation.layout.FlowMeasurePolicy
            r2 = 1
            r9 = 2147483647(0x7fffffff, float:NaN)
            r3 = r11
            r4 = r12
            r8 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1 r0 = new androidx.compose.foundation.layout.FlowLayoutKt$rowMeasurementHelper$1$1
            r0.<init>()
            r0.$measurePolicy = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r14.updateRememberedValue(r0)
        L8b:
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L96
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L96:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.rowMeasurementHelper(androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.layout.Arrangement$Vertical, int, androidx.compose.runtime.Composer, int):androidx.compose.ui.layout.MeasurePolicy");
    }

    public static final MultiContentMeasurePolicy rowMeasurementMultiContentHelper(Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, Alignment.Vertical vertical2, int i, int i2, FlowLayoutOverflowState flowLayoutOverflowState, Composer composer, int i3) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2010142641, i3, -1, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:470)");
        }
        boolean zChanged = ((((i3 & 14) ^ 6) > 4 && composer.changed(horizontal)) || (i3 & 6) == 4) | ((((i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(vertical)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.changed(vertical2)) || (i3 & 384) == 256) | ((((i3 & 7168) ^ 3072) > 2048 && composer.changed(i)) || (i3 & 3072) == 2048) | ((((57344 & i3) ^ 24576) > 16384 && composer.changed(i2)) || (i3 & 24576) == 16384) | composer.changed(flowLayoutOverflowState);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            FlowMeasurePolicy flowMeasurePolicy = new FlowMeasurePolicy(true, horizontal, vertical, horizontal.mo390getSpacingD9Ej5fM(), CrossAxisAlignment.Companion.vertical$foundation_layout(vertical2), vertical.mo390getSpacingD9Ej5fM(), i, i2, flowLayoutOverflowState);
            composer.updateRememberedValue(flowMeasurePolicy);
            objRememberedValue = flowMeasurePolicy;
        }
        FlowMeasurePolicy flowMeasurePolicy2 = (FlowMeasurePolicy) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return flowMeasurePolicy2;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FlowRow(androidx.compose.ui.Modifier r20, androidx.compose.foundation.layout.Arrangement.Horizontal r21, androidx.compose.foundation.layout.Arrangement.Vertical r22, androidx.compose.ui.Alignment.Vertical r23, int r24, int r25, kotlin.jvm.functions.Function3 r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.FlowRow(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.ui.Alignment$Vertical, int, int, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FlowColumn(androidx.compose.ui.Modifier r20, androidx.compose.foundation.layout.Arrangement.Vertical r21, androidx.compose.foundation.layout.Arrangement.Horizontal r22, androidx.compose.ui.Alignment.Horizontal r23, int r24, int r25, kotlin.jvm.functions.Function3 r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutKt.FlowColumn(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.Arrangement$Vertical, androidx.compose.foundation.layout.Arrangement$Horizontal, androidx.compose.ui.Alignment$Horizontal, int, int, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }
}
