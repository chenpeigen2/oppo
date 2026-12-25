package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RippleNodeFactory implements IndicationNodeFactory {
    public final boolean bounded;
    public final long color;
    private final ColorProducer colorProducer;
    public final float radius;

    public RippleNodeFactory(boolean z, float f, ColorProducer colorProducer, long j) {
        this.bounded = z;
        this.radius = f;
        this.colorProducer = colorProducer;
        this.color = j;
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public DelegatableNode create(InteractionSource interactionSource) {
        ColorProducer colorProducer = this.colorProducer;
        ColorProducer colorProducer2 = colorProducer;
        if (colorProducer == null) {
            RippleNodeFactory$create$colorProducer$1 rippleNodeFactory$create$colorProducer$1 = new RippleNodeFactory$create$colorProducer$1();
            rippleNodeFactory$create$colorProducer$1.this$0 = this;
            VarHandle.storeStoreFence();
            colorProducer2 = rippleNodeFactory$create$colorProducer$1;
        }
        return new DelegatingThemeAwareRippleNode(interactionSource, this.bounded, this.radius, colorProducer2);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RippleNodeFactory)) {
            return false;
        }
        RippleNodeFactory rippleNodeFactory = (RippleNodeFactory) obj;
        if (this.bounded != rippleNodeFactory.bounded || !Dp.m4515equalsimpl0(this.radius, rippleNodeFactory.radius) || !Intrinsics.areEqual(this.colorProducer, rippleNodeFactory.colorProducer)) {
            return false;
        }
        long j = rippleNodeFactory.color;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.color, j);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.bounded) * 31;
        Dp.Companion companion = Dp.Companion;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.radius, iHashCode, 31);
        ColorProducer colorProducer = this.colorProducer;
        int iHashCode2 = colorProducer != null ? colorProducer.hashCode() : 0;
        Color.Companion companion2 = Color.Companion;
        return Long.hashCode(this.color) + ((iM + iHashCode2) * 31);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory, androidx.compose.foundation.Indication
    @Deprecated
    public /* bridge */ /* synthetic */ IndicationInstance rememberUpdatedInstance(InteractionSource interactionSource, Composer composer, int i) {
        return super.rememberUpdatedInstance(interactionSource, composer, i);
    }
}
