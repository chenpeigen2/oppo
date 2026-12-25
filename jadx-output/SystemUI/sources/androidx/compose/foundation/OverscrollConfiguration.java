package androidx.compose.foundation;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OverscrollConfiguration {
    private final PaddingValues drawPadding;
    public final long glowColor;

    public OverscrollConfiguration() {
        long jColor = ColorKt.Color(4284900966L);
        PaddingValues paddingValuesM460PaddingValuesYgX7TsA$default = PaddingKt.m460PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3);
        this.glowColor = jColor;
        this.drawPadding = paddingValuesM460PaddingValuesYgX7TsA$default;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!OverscrollConfiguration.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) obj;
        long j = overscrollConfiguration.glowColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.glowColor, j) && Intrinsics.areEqual(this.drawPadding, overscrollConfiguration.drawPadding);
    }

    public final PaddingValues getDrawPadding() {
        return this.drawPadding;
    }

    /* renamed from: getGlowColor-0d7_KjU, reason: not valid java name */
    public final long m193getGlowColor0d7_KjU() {
        return this.glowColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return this.drawPadding.hashCode() + (Long.hashCode(this.glowColor) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        ChangeSize$$ExternalSyntheticOutline0.m(this.glowColor, ", drawPadding=", sb);
        sb.append(this.drawPadding);
        sb.append(')');
        return sb.toString();
    }
}
