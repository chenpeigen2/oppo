package com.android.systemui.volume.dialog.sliders.ui.compose;

import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.android.systemui.volume.dialog.sliders.ui.compose.Contents;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TrackMeasurePolicy implements MeasurePolicy {
    public final float gapSize;
    public final boolean isVertical;
    private final Map<Contents, MutableState> isVisible = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Contents.Active.TrackStartIcon.INSTANCE, SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy())), TuplesKt.to(Contents.Active.TrackEndIcon.INSTANCE, SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy())), TuplesKt.to(Contents.Inactive.TrackStartIcon.INSTANCE, SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy())), TuplesKt.to(Contents.Inactive.TrackEndIcon.INSTANCE, SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy())));
    public final boolean shouldMirrorIcons;
    private final SliderState sliderState;

    public static Unit $r8$lambda$jB7DEYsDjISdvBpWmidDWAe3PXU(TrackMeasurePolicy trackMeasurePolicy, Map map, Placeable placeable, Placeable.PlacementScope placementScope) {
        float f = trackMeasurePolicy.gapSize;
        boolean z = trackMeasurePolicy.isVertical;
        int iMo233roundToPx0680j_4 = placementScope.mo233roundToPx0680j_4(f);
        boolean z2 = trackMeasurePolicy.shouldMirrorIcons;
        SliderState sliderState = trackMeasurePolicy.sliderState;
        float coercedValueAsFraction = z2 ? 1.0f - sliderState.getCoercedValueAsFraction() : sliderState.getCoercedValueAsFraction();
        for (Contents contents : map.keySet()) {
            Placeable placeable2 = (Placeable) MapsKt__MapsKt.getValue(map, contents);
            if (z) {
                placementScope.place(placeable2, 0, contents.calculatePosition(placeable2.getHeight(), placeable.getHeight(), coercedValueAsFraction, iMo233roundToPx0680j_4), 0.0f);
            } else {
                placementScope.place(placeable2, contents.calculatePosition(placeable2.getWidth(), placeable.getWidth(), coercedValueAsFraction, iMo233roundToPx0680j_4), 0, 0.0f);
            }
            if (!Intrinsics.areEqual(contents, Contents.Track.INSTANCE)) {
                ((MutableState) MapsKt__MapsKt.getValue(trackMeasurePolicy.isVisible, contents)).setValue(Boolean.valueOf(contents.isVisible(z ? placeable2.getHeight() : placeable2.getWidth(), z ? placeable.getHeight() : placeable.getWidth(), coercedValueAsFraction, iMo233roundToPx0680j_4)));
            }
        }
        return Unit.INSTANCE;
    }

    public TrackMeasurePolicy(SliderState sliderState, boolean z, float f, boolean z2) {
        this.sliderState = sliderState;
        this.shouldMirrorIcons = z;
        this.gapSize = f;
        this.isVertical = z2;
    }

    public final Boolean isVisible(Contents contents) {
        Map<Contents, MutableState> map = this.isVisible;
        if (this.shouldMirrorIcons) {
            contents = contents.getMirrored();
        }
        return (Boolean) ((MutableState) MapsKt__MapsKt.getValue(map, contents)).getValue();
    }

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
    public MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = list.get(i);
            Object layoutId = LayoutIdKt.getLayoutId(measurable);
            Contents.Track track = Contents.Track.INSTANCE;
            if (Intrinsics.areEqual(layoutId, track)) {
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
                int iMin = Math.min(placeableMo3825measureBRTryo0.getWidth(), placeableMo3825measureBRTryo0.getHeight());
                long jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(j, 0, iMin, 0, iMin, 5, null);
                Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
                mapCreateMapBuilder.put(track, placeableMo3825measureBRTryo0);
                for (Measurable measurable2 : list) {
                    if (!Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), Contents.Track.INSTANCE)) {
                        Contents mirrored = (Contents) LayoutIdKt.getLayoutId(measurable2);
                        if (this.shouldMirrorIcons) {
                            mirrored = mirrored.getMirrored();
                        }
                        mapCreateMapBuilder.put(mirrored, measurable2.mo3825measureBRTryo0(jM4491copyZbe2FdA$default));
                    }
                }
                Map mapBuild = MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
                int width = placeableMo3825measureBRTryo0.getWidth();
                int height = placeableMo3825measureBRTryo0.getHeight();
                TrackMeasurePolicy$$ExternalSyntheticLambda0 trackMeasurePolicy$$ExternalSyntheticLambda0 = new TrackMeasurePolicy$$ExternalSyntheticLambda0();
                trackMeasurePolicy$$ExternalSyntheticLambda0.f$0 = this;
                trackMeasurePolicy$$ExternalSyntheticLambda0.f$1 = mapBuild;
                trackMeasurePolicy$$ExternalSyntheticLambda0.f$2 = placeableMo3825measureBRTryo0;
                VarHandle.storeStoreFence();
                return MeasureScope.layout$default(measureScope, width, height, null, trackMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
            }
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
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
