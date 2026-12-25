package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.FlowLayoutOverflow;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FlowRowOverflow extends FlowLayoutOverflow {
    public static final Companion Companion = new Companion();
    private static final FlowRowOverflow Visible = new FlowRowOverflow(FlowLayoutOverflow.OverflowType.Visible, null, 30);
    private static final FlowRowOverflow Clip = new FlowRowOverflow(FlowLayoutOverflow.OverflowType.Clip, null, 30);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getClip$annotations() {
        }

        public static /* synthetic */ void getVisible$annotations() {
        }

        public final FlowRowOverflow expandIndicator(Function3 function3) {
            FlowRowOverflow$Companion$$ExternalSyntheticLambda0 flowRowOverflow$Companion$$ExternalSyntheticLambda0 = new FlowRowOverflow$Companion$$ExternalSyntheticLambda0(2);
            flowRowOverflow$Companion$$ExternalSyntheticLambda0.f$0 = function3;
            VarHandle.storeStoreFence();
            return new FlowRowOverflow(FlowLayoutOverflow.OverflowType.ExpandIndicator, flowRowOverflow$Companion$$ExternalSyntheticLambda0, 22);
        }

        /* renamed from: expandOrCollapseIndicator--jt2gSs, reason: not valid java name */
        public final FlowRowOverflow m424expandOrCollapseIndicatorjt2gSs(Function3 function3, Function3 function32, int i, float f, Composer composer, int i2, int i3) {
            int i4 = (i3 & 4) != 0 ? 1 : i;
            if ((i3 & 8) != 0) {
                f = Dp.m4514constructorimpl(0.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1512952504, i2, -1, "androidx.compose.foundation.layout.FlowRowOverflow.Companion.expandOrCollapseIndicator (FlowLayoutOverflow.kt:134)");
            }
            int iMo233roundToPx0680j_4 = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo233roundToPx0680j_4(f);
            boolean zChanged = ((((i2 & 896) ^ 384) > 256 && composer.changed(i4)) || (i2 & 384) == 256) | composer.changed(iMo233roundToPx0680j_4) | ((((i2 & 14) ^ 6) > 4 && composer.changed(function3)) || (i2 & 6) == 4) | ((((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(function32)) || (i2 & 48) == 32);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                FlowRowOverflow$Companion$$ExternalSyntheticLambda0 flowRowOverflow$Companion$$ExternalSyntheticLambda0 = new FlowRowOverflow$Companion$$ExternalSyntheticLambda0(0);
                flowRowOverflow$Companion$$ExternalSyntheticLambda0.f$0 = function3;
                VarHandle.storeStoreFence();
                FlowRowOverflow$Companion$$ExternalSyntheticLambda0 flowRowOverflow$Companion$$ExternalSyntheticLambda02 = new FlowRowOverflow$Companion$$ExternalSyntheticLambda0(1);
                flowRowOverflow$Companion$$ExternalSyntheticLambda02.f$0 = function32;
                VarHandle.storeStoreFence();
                FlowRowOverflow flowRowOverflow = new FlowRowOverflow(FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator, i4, iMo233roundToPx0680j_4, flowRowOverflow$Companion$$ExternalSyntheticLambda0, flowRowOverflow$Companion$$ExternalSyntheticLambda02);
                composer.updateRememberedValue(flowRowOverflow);
                objRememberedValue = flowRowOverflow;
            }
            FlowRowOverflow flowRowOverflow2 = (FlowRowOverflow) objRememberedValue;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return flowRowOverflow2;
        }

        public final FlowRowOverflow getClip() {
            return FlowRowOverflow.Clip;
        }

        public final FlowRowOverflow getVisible() {
            return FlowRowOverflow.Visible;
        }
    }

    public FlowRowOverflow(FlowLayoutOverflow.OverflowType overflowType, FlowRowOverflow$Companion$$ExternalSyntheticLambda0 flowRowOverflow$Companion$$ExternalSyntheticLambda0, int i) {
        super(overflowType, 0, 0, (i & 8) != 0 ? null : flowRowOverflow$Companion$$ExternalSyntheticLambda0, null);
    }
}
