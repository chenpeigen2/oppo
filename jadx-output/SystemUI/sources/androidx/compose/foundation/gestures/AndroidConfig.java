package androidx.compose.foundation.gestures;

import android.view.ViewConfiguration;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Density;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidConfig implements ScrollConfig {
    private final ViewConfiguration viewConfiguration;

    public AndroidConfig(ViewConfiguration viewConfiguration) {
        this.viewConfiguration = viewConfiguration;
    }

    @Override // androidx.compose.foundation.gestures.ScrollConfig
    /* renamed from: calculateMouseWheelScroll-8xgXZGE, reason: not valid java name */
    public long mo249calculateMouseWheelScroll8xgXZGE(Density density, PointerEvent pointerEvent, long j) {
        float f = -getVerticalScrollFactor$foundation(density);
        float f2 = -getHorizontalScrollFactor$foundation(density);
        List<PointerInputChange> changes = pointerEvent.getChanges();
        Offset offsetM2828boximpl = Offset.m2828boximpl(Offset.Companion.m2843getZeroF1C5BW0());
        int size = changes.size();
        int i = 0;
        while (true) {
            long j2 = offsetM2828boximpl.packedValue;
            if (i >= size) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * f2;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f;
                return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
            }
            offsetM2828boximpl = Offset.m2828boximpl(Offset.m2835plusMKHz9U(j2, changes.get(i).m3778getScrollDeltaF1C5BW0()));
            i++;
        }
    }

    public final float getHorizontalScrollFactor$foundation(Density density) {
        return ViewConfigurationApi26Impl.INSTANCE.getHorizontalScrollFactor(this.viewConfiguration);
    }

    public final float getVerticalScrollFactor$foundation(Density density) {
        return ViewConfigurationApi26Impl.INSTANCE.getVerticalScrollFactor(this.viewConfiguration);
    }

    public final ViewConfiguration getViewConfiguration() {
        return this.viewConfiguration;
    }

    @Override // androidx.compose.foundation.gestures.ScrollConfig
    public /* bridge */ /* synthetic */ boolean isPreciseWheelScroll(PointerEvent pointerEvent) {
        return super.isPreciseWheelScroll(pointerEvent);
    }
}
