package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.LayoutDirection;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface MeasureScope extends IntrinsicMeasureScope {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.layout.MeasureScope$layout$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements MeasureResult {
        public /* synthetic */ Function1 $placementBlock;
        public /* synthetic */ int $width;
        public Map alignmentLines;
        public int height;
        public Function1 rulers;
        public /* synthetic */ MeasureScope this$0;
        public int width;

        @Override // androidx.compose.ui.layout.MeasureResult
        public Map<AlignmentLine, Integer> getAlignmentLines() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public int getHeight() {
            return this.height;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public Function1 getRulers() {
            return this.rulers;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public int getWidth() {
            return this.width;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final void placeChildren() {
            MeasureScope measureScope = this.this$0;
            boolean z = measureScope instanceof LookaheadCapablePlaceable;
            Function1 function1 = this.$placementBlock;
            if (z) {
                function1.invoke(((LookaheadCapablePlaceable) measureScope).getPlacementScope());
            } else {
                function1.invoke(new SimplePlacementScope(this.$width, measureScope.getLayoutDirection(), measureScope.getDensity(), measureScope.getFontScale()));
            }
        }
    }

    static /* synthetic */ MeasureResult layout$default(MeasureScope measureScope, int i, int i2, Map map, Function1 function1, Function1 function12, int i3, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: layout");
            return null;
        }
        if ((i3 & 4) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        Map map2 = map;
        if ((i3 & 8) != 0) {
            function1 = null;
        }
        return measureScope.layout(i, i2, map2, function1, function12);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
    /* synthetic */ float getDensity();

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    /* synthetic */ float getFontScale();

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    /* synthetic */ LayoutDirection getLayoutDirection();

    default MeasureResult layout(int i, int i2, Map<AlignmentLine, Integer> map, Function1 function1, Function1 function12) {
        if (!((i & (-16777216)) == 0 && ((-16777216) & i2) == 0)) {
            InlineClassHelperKt.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$width = i;
        anonymousClass1.this$0 = this;
        anonymousClass1.$placementBlock = function12;
        anonymousClass1.width = i;
        anonymousClass1.height = i2;
        anonymousClass1.alignmentLines = map;
        anonymousClass1.rulers = function1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
    /* bridge */ /* synthetic */ default Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ MeasureResult layout$default(MeasureScope measureScope, int i, int i2, Map map, Function1 function1, int i3, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: layout");
            return null;
        }
        if ((i3 & 4) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        return measureScope.layout(i, i2, map, function1);
    }

    default MeasureResult layout(int i, int i2, Map<AlignmentLine, Integer> map, Function1 function1) {
        return layout(i, i2, map, null, function1);
    }
}
