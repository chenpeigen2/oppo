package com.android.systemui.keyguard.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ui.viewmodel.BurnInParameters;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BurnInTracker {
    private final Function1 onSmallClockTopChanged;
    private final Function1 onSmartspaceTopChanged;
    private final BurnInParameters parameters;

    public BurnInTracker(BurnInParameters burnInParameters, Function1 function1, Function1 function12) {
        this.parameters = burnInParameters;
        this.onSmartspaceTopChanged = function1;
        this.onSmallClockTopChanged = function12;
    }

    public final BurnInParameters component1() {
        return this.parameters;
    }

    public final Function1 component2() {
        return this.onSmartspaceTopChanged;
    }

    public final Function1 component3() {
        return this.onSmallClockTopChanged;
    }

    public final BurnInTracker copy(BurnInParameters burnInParameters, Function1 function1, Function1 function12) {
        return new BurnInTracker(burnInParameters, function1, function12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BurnInTracker)) {
            return false;
        }
        BurnInTracker burnInTracker = (BurnInTracker) obj;
        return Intrinsics.areEqual(this.parameters, burnInTracker.parameters) && Intrinsics.areEqual(this.onSmartspaceTopChanged, burnInTracker.onSmartspaceTopChanged) && Intrinsics.areEqual(this.onSmallClockTopChanged, burnInTracker.onSmallClockTopChanged);
    }

    public final Function1 getOnSmallClockTopChanged() {
        return this.onSmallClockTopChanged;
    }

    public final Function1 getOnSmartspaceTopChanged() {
        return this.onSmartspaceTopChanged;
    }

    public final BurnInParameters getParameters() {
        return this.parameters;
    }

    public final int hashCode() {
        return this.onSmallClockTopChanged.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.parameters.hashCode() * 31, 31, this.onSmartspaceTopChanged);
    }

    public String toString() {
        return "BurnInTracker(parameters=" + this.parameters + ", onSmartspaceTopChanged=" + this.onSmartspaceTopChanged + ", onSmallClockTopChanged=" + this.onSmallClockTopChanged + ")";
    }
}
