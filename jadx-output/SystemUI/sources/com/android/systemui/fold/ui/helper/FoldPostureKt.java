package com.android.systemui.fold.ui.helper;

import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import com.android.mechanics.impl.Computations$$ExternalSyntheticBUOutline0;
import com.android.systemui.compose.ComposeInitializer$$ExternalSyntheticBUOutline0;
import com.android.systemui.fold.ui.helper.FoldPosture;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FoldPostureKt {
    public static final FoldPosture foldPostureInternal(WindowLayoutInfo windowLayoutInfo) {
        FoldingFeature foldingFeature;
        List<DisplayFeature> displayFeatures;
        if (windowLayoutInfo == null || (displayFeatures = windowLayoutInfo.getDisplayFeatures()) == null) {
            foldingFeature = null;
        } else {
            for (DisplayFeature displayFeature : displayFeatures) {
                foldingFeature = displayFeature instanceof FoldingFeature ? (FoldingFeature) displayFeature : null;
                if (foldingFeature != null) {
                    break;
                }
            }
            foldingFeature = null;
        }
        FoldingFeature.State state = foldingFeature != null ? foldingFeature.getState() : null;
        if (state == null) {
            return FoldPosture.Folded.INSTANCE;
        }
        if (state == FoldingFeature.State.HALF_OPENED) {
            return toHalfwayPosture(foldingFeature.getOrientation());
        }
        if (state == FoldingFeature.State.FLAT) {
            return foldingFeature.isSeparating() ? toHalfwayPosture(foldingFeature.getOrientation()) : FoldPosture.FullyUnfolded.INSTANCE;
        }
        Computations$$ExternalSyntheticBUOutline0.m("Unsupported state \"", foldingFeature.getState(), "\"");
        return null;
    }

    public static final FoldPosture toHalfwayPosture(FoldingFeature.Orientation orientation) {
        if (Intrinsics.areEqual(orientation, FoldingFeature.Orientation.HORIZONTAL)) {
            return FoldPosture.Tabletop.INSTANCE;
        }
        if (Intrinsics.areEqual(orientation, FoldingFeature.Orientation.VERTICAL)) {
            return FoldPosture.Book.INSTANCE;
        }
        ComposeInitializer$$ExternalSyntheticBUOutline0.m("Unsupported orientation \"", orientation, "\"");
        return null;
    }
}
