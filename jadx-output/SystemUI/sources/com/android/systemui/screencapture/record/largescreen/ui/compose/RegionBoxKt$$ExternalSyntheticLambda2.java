package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.Icon;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Density f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ RegionBoxState f$3;
    public /* synthetic */ Rect f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Icon f$7;
    public /* synthetic */ FocusRequester f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FocusRequester focusRequester;
        Density density;
        Placeable placeable;
        Function1 function1;
        float f;
        ButtonPlacement buttonPlacement;
        Density density2 = this.f$0;
        float f2 = this.f$1;
        float f3 = this.f$2;
        RegionBoxState regionBoxState = this.f$3;
        Rect rect = this.f$4;
        String str = this.f$5;
        Function0 function0 = this.f$6;
        Icon icon = this.f$7;
        FocusRequester focusRequester2 = this.f$8;
        Function1 function12 = this.f$9;
        SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
        Constraints constraints = (Constraints) obj2;
        float fMo239toPx0680j_4 = density2.mo239toPx0680j_4(Dp.m4514constructorimpl(16.0f));
        RegionBoxKt$$ExternalSyntheticLambda4 regionBoxKt$$ExternalSyntheticLambda4 = new RegionBoxKt$$ExternalSyntheticLambda4();
        regionBoxKt$$ExternalSyntheticLambda4.f$0 = rect;
        regionBoxKt$$ExternalSyntheticLambda4.f$1 = fMo239toPx0680j_4;
        regionBoxKt$$ExternalSyntheticLambda4.f$2 = regionBoxState;
        VarHandle.storeStoreFence();
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) CollectionsKt___CollectionsKt.first((List) subcomposeMeasureScope.subcompose("dimensionPill", ComposableLambdaKt.composableLambdaInstance(-289299761, true, regionBoxKt$$ExternalSyntheticLambda4)))).mo3825measureBRTryo0(constraints.value);
        float fMo239toPx0680j_42 = density2.mo239toPx0680j_4(density2.mo236toDpu2uoSUM(placeableMo3825measureBRTryo0.getHeight()));
        RegionBoxKt$$ExternalSyntheticLambda5 regionBoxKt$$ExternalSyntheticLambda5 = new RegionBoxKt$$ExternalSyntheticLambda5();
        regionBoxKt$$ExternalSyntheticLambda5.f$0 = str;
        regionBoxKt$$ExternalSyntheticLambda5.f$1 = function0;
        regionBoxKt$$ExternalSyntheticLambda5.f$2 = icon;
        VarHandle.storeStoreFence();
        Measurable measurable = (Measurable) CollectionsKt___CollectionsKt.first((List) subcomposeMeasureScope.subcompose("buttonMeasurable", ComposableLambdaKt.composableLambdaInstance(1528768320, true, regionBoxKt$$ExternalSyntheticLambda5)));
        long j = constraints.value;
        Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(j);
        float fMo236toDpu2uoSUM = density2.mo236toDpu2uoSUM(placeableMo3825measureBRTryo02.getWidth());
        float fMo236toDpu2uoSUM2 = density2.mo236toDpu2uoSUM(placeableMo3825measureBRTryo02.getHeight());
        if (Dp.m4513compareTo0680j_4(f2, fMo236toDpu2uoSUM) <= 0 || Dp.m4513compareTo0680j_4(f3, fMo236toDpu2uoSUM2) <= 0) {
            float screenWidth = regionBoxState.getScreenWidth();
            float screenHeight = regionBoxState.getScreenHeight();
            focusRequester = focusRequester2;
            float width = placeableMo3825measureBRTryo02.getWidth();
            float height = placeableMo3825measureBRTryo02.getHeight();
            density = density2;
            placeable = placeableMo3825measureBRTryo0;
            function1 = function12;
            f = f3;
            Rect rect2 = new Rect((((rect.getRight() - rect.getLeft()) - width) / 2.0f) + rect.getLeft(), (rect.getTop() - height) - fMo239toPx0680j_4, (((rect.getRight() - rect.getLeft()) + width) / 2.0f) + rect.getLeft(), rect.getTop() - fMo239toPx0680j_4);
            if (RegionBoxKt.isRectInScreen(rect2, screenWidth, screenHeight)) {
                buttonPlacement = ButtonPlacement.Top;
            } else if (RegionBoxKt.isRectInScreen(new Rect(rect2.getLeft(), rect.getBottom() + fMo239toPx0680j_42 + fMo239toPx0680j_4, rect2.getRight(), rect.getBottom() + fMo239toPx0680j_42 + fMo239toPx0680j_4 + height), screenWidth, screenHeight)) {
                buttonPlacement = ButtonPlacement.Bottom;
            } else {
                buttonPlacement = RegionBoxKt.isRectInScreen(new Rect(rect.getRight() + fMo239toPx0680j_4, (((rect.getBottom() - rect.getTop()) - height) / 2.0f) + rect.getTop(), (rect.getRight() + fMo239toPx0680j_4) + width, (((rect.getBottom() - rect.getTop()) + height) / 2.0f) + rect.getTop()), screenWidth, screenHeight) ? ButtonPlacement.Right : ButtonPlacement.Left;
            }
        } else {
            buttonPlacement = ButtonPlacement.Inside;
            function1 = function12;
            density = density2;
            f = f3;
            placeable = placeableMo3825measureBRTryo0;
            focusRequester = focusRequester2;
        }
        RegionBoxKt$$ExternalSyntheticLambda6 regionBoxKt$$ExternalSyntheticLambda6 = new RegionBoxKt$$ExternalSyntheticLambda6();
        regionBoxKt$$ExternalSyntheticLambda6.f$0 = buttonPlacement;
        regionBoxKt$$ExternalSyntheticLambda6.f$1 = rect;
        regionBoxKt$$ExternalSyntheticLambda6.f$2 = placeableMo3825measureBRTryo02;
        regionBoxKt$$ExternalSyntheticLambda6.f$3 = fMo239toPx0680j_4;
        regionBoxKt$$ExternalSyntheticLambda6.f$4 = fMo239toPx0680j_42;
        regionBoxKt$$ExternalSyntheticLambda6.f$5 = regionBoxState;
        regionBoxKt$$ExternalSyntheticLambda6.f$6 = str;
        regionBoxKt$$ExternalSyntheticLambda6.f$7 = function0;
        regionBoxKt$$ExternalSyntheticLambda6.f$8 = icon;
        VarHandle.storeStoreFence();
        Placeable placeableMo3825measureBRTryo03 = ((Measurable) CollectionsKt___CollectionsKt.first((List) subcomposeMeasureScope.subcompose("captureButton", ComposableLambdaKt.composableLambdaInstance(1628745814, true, regionBoxKt$$ExternalSyntheticLambda6)))).mo3825measureBRTryo0(j);
        RegionBoxKt$$ExternalSyntheticLambda7 regionBoxKt$$ExternalSyntheticLambda7 = new RegionBoxKt$$ExternalSyntheticLambda7();
        regionBoxKt$$ExternalSyntheticLambda7.f$0 = f2;
        regionBoxKt$$ExternalSyntheticLambda7.f$1 = f;
        regionBoxKt$$ExternalSyntheticLambda7.f$2 = focusRequester;
        VarHandle.storeStoreFence();
        Placeable placeableMo3825measureBRTryo04 = ((Measurable) CollectionsKt___CollectionsKt.first((List) subcomposeMeasureScope.subcompose("selectionBox", ComposableLambdaKt.composableLambdaInstance(-1796132437, true, regionBoxKt$$ExternalSyntheticLambda7)))).mo3825measureBRTryo0(j);
        RegionBoxKt$$ExternalSyntheticLambda8 regionBoxKt$$ExternalSyntheticLambda8 = new RegionBoxKt$$ExternalSyntheticLambda8();
        regionBoxKt$$ExternalSyntheticLambda8.f$0 = function1;
        regionBoxKt$$ExternalSyntheticLambda8.f$1 = regionBoxState;
        VarHandle.storeStoreFence();
        List<Measurable> listSubcompose = subcomposeMeasureScope.subcompose("resizeHandles", ComposableLambdaKt.composableLambdaInstance(-2079213774, true, regionBoxKt$$ExternalSyntheticLambda8));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubcompose, 10));
        Iterator<T> it = listSubcompose.iterator();
        while (it.hasNext()) {
            arrayList.add(((Measurable) it.next()).mo3825measureBRTryo0(j));
        }
        Placeable placeable2 = (Placeable) arrayList.get(0);
        Placeable placeable3 = (Placeable) arrayList.get(1);
        Placeable placeable4 = (Placeable) arrayList.get(2);
        Placeable placeable5 = (Placeable) arrayList.get(3);
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        RegionBoxKt$$ExternalSyntheticLambda9 regionBoxKt$$ExternalSyntheticLambda9 = new RegionBoxKt$$ExternalSyntheticLambda9();
        regionBoxKt$$ExternalSyntheticLambda9.f$0 = placeableMo3825measureBRTryo04;
        regionBoxKt$$ExternalSyntheticLambda9.f$1 = regionBoxState;
        regionBoxKt$$ExternalSyntheticLambda9.f$2 = placeable;
        regionBoxKt$$ExternalSyntheticLambda9.f$3 = density;
        regionBoxKt$$ExternalSyntheticLambda9.f$4 = placeable2;
        regionBoxKt$$ExternalSyntheticLambda9.f$5 = placeable3;
        regionBoxKt$$ExternalSyntheticLambda9.f$6 = placeable5;
        regionBoxKt$$ExternalSyntheticLambda9.f$7 = placeable4;
        regionBoxKt$$ExternalSyntheticLambda9.f$8 = placeableMo3825measureBRTryo03;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(subcomposeMeasureScope, iM4498getMaxWidthimpl, iM4497getMaxHeightimpl, null, regionBoxKt$$ExternalSyntheticLambda9, 4, null);
    }
}
