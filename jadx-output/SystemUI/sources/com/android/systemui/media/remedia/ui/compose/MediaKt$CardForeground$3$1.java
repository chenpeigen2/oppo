package com.android.systemui.media.remedia.ui.compose;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import com.oplus.tingle.ipc.SlaveBinder$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaKt$CardForeground$3$1 implements MeasurePolicy {
    public /* synthetic */ Animatable $gutsAlphaAnimatable;
    public /* synthetic */ MediaViewModel$cards$2$1$1 $viewModel;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List list, long j) {
        List list2 = list;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        int i = -1;
        for (Object obj : list2) {
            int i2 = i + 1;
            Object layoutId = LayoutIdKt.getLayoutId((Measurable) obj);
            if (layoutId == null) {
                Path$$ExternalSyntheticBUOutline0.m((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i2, "Measurable at index ", " doesn't have a layoutId modifier!"));
                return null;
            }
            try {
                linkedHashMap.put((Media.LayoutId) layoutId, obj);
                i = i2;
            } catch (ClassCastException e) {
                SlaveBinder$$ExternalSyntheticBUOutline0.m(DebugInfo$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m(i2, "Measurable at index ", " has a layoutId of type ", layoutId.getClass().getSimpleName(), ", but LayoutIdType "), Media.LayoutId.class.getSimpleName(), " was expected."), e);
                return null;
            }
        }
        Object obj2 = linkedHashMap.get(Media.LayoutId.CardForeground);
        obj2.getClass();
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(j);
        Object obj3 = linkedHashMap.get(Media.LayoutId.CardGuts);
        obj3.getClass();
        Constraints.Companion companion = Constraints.Companion;
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        companion.getClass();
        Placeable placeableMo3825measureBRTryo02 = ((Measurable) obj3).mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(width, height));
        int measuredWidth = placeableMo3825measureBRTryo0.getMeasuredWidth();
        int measuredHeight = placeableMo3825measureBRTryo0.getMeasuredHeight();
        MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.$viewModel;
        Animatable animatable = this.$gutsAlphaAnimatable;
        MediaKt$CardForeground$3$1$$ExternalSyntheticLambda0 mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0 = new MediaKt$CardForeground$3$1$$ExternalSyntheticLambda0();
        mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0.f$1 = mediaViewModel$cards$2$1$1;
        mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0.f$2 = animatable;
        mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0.f$3 = placeableMo3825measureBRTryo02;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, measuredWidth, measuredHeight, null, mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }
}
