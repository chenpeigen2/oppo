package com.android.systemui.shade.ui.composable;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.unit.Constraints;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.ui.compose.windowinsets.CutoutLocation;
import com.android.systemui.common.ui.compose.windowinsets.DisplayCutout;
import com.oplus.tingle.ipc.SlaveBinder$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeHeaderKt$CutoutAwareShadeHeader$1$1 implements MultiContentMeasurePolicy {
    public /* synthetic */ Function0 $cutoutProvider;
    public /* synthetic */ int $statusBarHeightPx;

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo423measure3p2s80s(MeasureScope measureScope, List list, long j) {
        List list2 = (List) list.get(0);
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        int i = -1;
        for (Object obj : list2) {
            i++;
            Object layoutId = LayoutIdKt.getLayoutId((Measurable) obj);
            if (layoutId == null) {
                Path$$ExternalSyntheticBUOutline0.m((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Measurable at index ", " doesn't have a layoutId modifier!"));
                return null;
            }
            try {
                linkedHashMap.put((ShadeHeader$LayoutId) layoutId, obj);
            } catch (ClassCastException e) {
                SlaveBinder$$ExternalSyntheticBUOutline0.m(DebugInfo$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m(i, "Measurable at index ", " has a layoutId of type ", layoutId.getClass().getSimpleName(), ", but LayoutIdType "), ShadeHeader$LayoutId.class.getSimpleName(), " was expected."), e);
                return null;
            }
        }
        List list3 = (List) list.get(1);
        int iMapCapacity2 = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iMapCapacity2 >= 16 ? iMapCapacity2 : 16);
        int i2 = -1;
        for (Object obj2 : list3) {
            int i3 = i2 + 1;
            Object layoutId2 = LayoutIdKt.getLayoutId((Measurable) obj2);
            if (layoutId2 == null) {
                Path$$ExternalSyntheticBUOutline0.m((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i3, "Measurable at index ", " doesn't have a layoutId modifier!"));
                return null;
            }
            try {
                linkedHashMap2.put((ShadeHeader$LayoutId) layoutId2, obj2);
                i2 = i3;
            } catch (ClassCastException e2) {
                SlaveBinder$$ExternalSyntheticBUOutline0.m(DebugInfo$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m(i3, "Measurable at index ", " has a layoutId of type ", layoutId2.getClass().getSimpleName(), ", but LayoutIdType "), ShadeHeader$LayoutId.class.getSimpleName(), " was expected."), e2);
                return null;
            }
        }
        DisplayCutout displayCutout = (DisplayCutout) this.$cutoutProvider.invoke();
        int width = displayCutout.getWidth();
        int height = displayCutout.getHeight();
        int top = displayCutout.getTop();
        CutoutLocation location = displayCutout.getLocation();
        if (!Constraints.m4494getHasBoundedWidthimpl(j)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        int iMax = Math.max((iM4498getMaxWidthimpl - width) / 2, 0);
        int iMax2 = Math.max((top * 2) + height, this.$statusBarHeightPx);
        Constraints.Companion.getClass();
        long jM4504fixedJhjzzOo = Constraints.Companion.m4504fixedJhjzzOo(iMax, iMax2);
        ShadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0 shadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0 = new ShadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0();
        shadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0.f$0 = location;
        shadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0.f$1 = measureScope;
        shadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0.f$2 = iM4498getMaxWidthimpl;
        shadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0.f$3 = width;
        shadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0.f$4 = iMax2;
        shadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0.f$5 = jM4504fixedJhjzzOo;
        shadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0.f$6 = linkedHashMap;
        shadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0.f$7 = linkedHashMap2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iMax2, null, shadeHeaderKt$CutoutAwareShadeHeader$1$1$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }
}
