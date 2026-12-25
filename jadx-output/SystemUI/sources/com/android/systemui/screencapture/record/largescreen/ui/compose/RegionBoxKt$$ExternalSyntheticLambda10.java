package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ RegionBoxKt$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                RegionBoxState regionBoxState = (RegionBoxState) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                regionBoxState.m6595adjustZoneUv8p0NA(ResizeZone.Corner.TopLeft.INSTANCE, ((Offset) obj).packedValue);
                RegionBoxKt.RegionBox$notifyRegionSelected(regionBoxState, function1);
                break;
            case 1:
                RegionBoxState regionBoxState2 = (RegionBoxState) this.f$0;
                Function1 function12 = (Function1) this.f$1;
                regionBoxState2.m6595adjustZoneUv8p0NA(ResizeZone.Corner.TopRight.INSTANCE, ((Offset) obj).packedValue);
                RegionBoxKt.RegionBox$notifyRegionSelected(regionBoxState2, function12);
                break;
            case 2:
                RegionBoxState regionBoxState3 = (RegionBoxState) this.f$0;
                Function1 function13 = (Function1) this.f$1;
                regionBoxState3.m6595adjustZoneUv8p0NA(ResizeZone.Corner.BottomLeft.INSTANCE, ((Offset) obj).packedValue);
                RegionBoxKt.RegionBox$notifyRegionSelected(regionBoxState3, function13);
                break;
            case 3:
                RegionBoxState regionBoxState4 = (RegionBoxState) this.f$0;
                Function1 function14 = (Function1) this.f$1;
                regionBoxState4.m6595adjustZoneUv8p0NA(ResizeZone.Corner.BottomRight.INSTANCE, ((Offset) obj).packedValue);
                RegionBoxKt.RegionBox$notifyRegionSelected(regionBoxState4, function14);
                break;
            case 4:
                RegionBoxState regionBoxState5 = (RegionBoxState) this.f$0;
                Function1 function15 = (Function1) this.f$1;
                regionBoxState5.dragEnd();
                RegionBoxKt.RegionBox$notifyRegionSelected(regionBoxState5, function15);
                break;
            default:
                State state = (State) this.f$0;
                State state2 = (State) this.f$1;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                reusableGraphicsLayerScope.setTranslationX(((Number) state.getValue()).floatValue());
                reusableGraphicsLayerScope.setTranslationY(((Number) state2.getValue()).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
