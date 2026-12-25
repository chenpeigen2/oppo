package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ RegionBoxState f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Pair pair;
        RegionBoxState regionBoxState = this.f$0;
        long jM3776getPositionF1C5BW0 = ((PointerInputChange) obj).m3776getPositionF1C5BW0();
        PointerDevice pointerDevice = regionBoxState.getPointerDevice();
        Rect rect = regionBoxState.getRect();
        if (rect == null) {
            pair = new Pair(DragMode.DRAWING, null);
        } else {
            ResizeZone resizeZoneM6597getResizeZoneUv8p0NA = regionBoxState.m6597getResizeZoneUv8p0NA(pointerDevice, jM3776getPositionF1C5BW0);
            pair = resizeZoneM6597getResizeZoneUv8p0NA != null ? new Pair(DragMode.RESIZING, resizeZoneM6597getResizeZoneUv8p0NA) : rect.m2847containsk4lQ0M(jM3776getPositionF1C5BW0) ? new Pair(DragMode.MOVING, null) : new Pair(DragMode.DRAWING, null);
        }
        DragMode dragMode = (DragMode) pair.component1();
        ResizeZone resizeZone = (ResizeZone) pair.component2();
        regionBoxState.setDragMode(dragMode);
        regionBoxState.setResizeZone(resizeZone);
        if (dragMode == DragMode.DRAWING) {
            regionBoxState.m6598setNewBoxStartOffsetk4lQ0M(jM3776getPositionF1C5BW0);
        }
        return Unit.INSTANCE;
    }
}
