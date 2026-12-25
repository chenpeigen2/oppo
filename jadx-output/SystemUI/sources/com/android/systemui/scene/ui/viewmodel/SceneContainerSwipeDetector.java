package com.android.systemui.scene.ui.viewmodel;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.Density;
import com.android.compose.animation.scene.DynamicSizeEdgeDetector;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.SwipeSourceDetector;
import com.android.systemui.scene.ui.viewmodel.SceneContainerArea;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneContainerSwipeDetector implements SwipeSourceDetector {
    private final DynamicSizeEdgeDetector dynamicSizeEdgeDetector;
    public final float invocationGestureSplitRatio;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Edge.Resolved.values().length];
            try {
                Edge.Resolved resolved = Edge.Resolved.Left;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Edge.Resolved resolved2 = Edge.Resolved.Left;
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Edge.Resolved resolved3 = Edge.Resolved.Left;
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                Edge.Resolved resolved4 = Edge.Resolved.Left;
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SceneContainerSwipeDetector(DynamicSizeEdgeDetector dynamicSizeEdgeDetector, float f) {
        this.dynamicSizeEdgeDetector = dynamicSizeEdgeDetector;
        this.invocationGestureSplitRatio = f;
        if (f <= 0.0f || f >= 1.0f) {
            Path$$ExternalSyntheticBUOutline0.m("invocationGestureSplitRatio must be in the range (0..1.0)");
            throw null;
        }
    }

    @Override // com.android.compose.animation.scene.SwipeSourceDetector
    /* renamed from: source-NDhlJko */
    public SceneContainerArea.Resolved mo4873sourceNDhlJko(long j, long j2, Density density, Orientation orientation) {
        Edge.Resolved resolvedMo4873sourceNDhlJko = this.dynamicSizeEdgeDetector.mo4873sourceNDhlJko(j, j2, density, orientation);
        int i = resolvedMo4873sourceNDhlJko == null ? -1 : WhenMappings.$EnumSwitchMapping$0[resolvedMo4873sourceNDhlJko.ordinal()];
        float f = this.invocationGestureSplitRatio;
        if (i == -1) {
            return ((float) ((int) (j2 >> 32))) < ((float) ((int) (j >> 32))) * f ? SceneContainerArea.Resolved.LeftHalf.INSTANCE : SceneContainerArea.Resolved.RightHalf.INSTANCE;
        }
        if (i == 1) {
            return SceneContainerArea.Resolved.LeftEdge.INSTANCE;
        }
        if (i == 2) {
            return SceneContainerArea.Resolved.BottomEdge.INSTANCE;
        }
        if (i == 3) {
            return SceneContainerArea.Resolved.RightEdge.INSTANCE;
        }
        if (i == 4) {
            return ((float) ((int) (j2 >> 32))) < ((float) ((int) (j >> 32))) * f ? SceneContainerArea.Resolved.TopEdgeLeftHalf.INSTANCE : SceneContainerArea.Resolved.TopEdgeRightHalf.INSTANCE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
