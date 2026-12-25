package com.android.wm.shell.compatui.api;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUISharedState {
    private final boolean areParentBoundsChanged;
    private final Function0 layoutDirectionFn;
    private final Bundle paramsBundle;
    private final Rect stableBounds;
    private final Function0 taskBoundsFn;
    private final Configuration taskConfiguration;
    private final int taskId;

    public /* synthetic */ CompatUISharedState(int i, Rect rect, boolean z, Configuration configuration, Function0 function0, Function0 function02, Bundle bundle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i2 & 1) != 0 ? -1 : i;
        rect = (i2 & 2) != 0 ? null : rect;
        int i3 = 0;
        z = (i2 & 4) != 0 ? false : z;
        Function0 function03 = function0;
        if ((i2 & 16) != 0) {
            CompatUISharedState$$ExternalSyntheticLambda0 compatUISharedState$$ExternalSyntheticLambda0 = new CompatUISharedState$$ExternalSyntheticLambda0(i3);
            compatUISharedState$$ExternalSyntheticLambda0.f$0 = configuration;
            VarHandle.storeStoreFence();
            function03 = compatUISharedState$$ExternalSyntheticLambda0;
        }
        Function0 function04 = function02;
        if ((i2 & 32) != 0) {
            CompatUISharedState$$ExternalSyntheticLambda0 compatUISharedState$$ExternalSyntheticLambda02 = new CompatUISharedState$$ExternalSyntheticLambda0(1);
            compatUISharedState$$ExternalSyntheticLambda02.f$0 = configuration;
            VarHandle.storeStoreFence();
            function04 = compatUISharedState$$ExternalSyntheticLambda02;
        }
        this(i, rect, z, configuration, function03, function04, (i2 & 64) != 0 ? new Bundle() : bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect _init_$lambda$1(Configuration configuration) {
        return configuration.windowConfiguration.getBounds();
    }

    public static /* synthetic */ CompatUISharedState copy$default(CompatUISharedState compatUISharedState, int i, Rect rect, boolean z, Configuration configuration, Function0 function0, Function0 function02, Bundle bundle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = compatUISharedState.taskId;
        }
        if ((i2 & 2) != 0) {
            rect = compatUISharedState.stableBounds;
        }
        if ((i2 & 4) != 0) {
            z = compatUISharedState.areParentBoundsChanged;
        }
        if ((i2 & 8) != 0) {
            configuration = compatUISharedState.taskConfiguration;
        }
        if ((i2 & 16) != 0) {
            function0 = compatUISharedState.layoutDirectionFn;
        }
        if ((i2 & 32) != 0) {
            function02 = compatUISharedState.taskBoundsFn;
        }
        if ((i2 & 64) != 0) {
            bundle = compatUISharedState.paramsBundle;
        }
        Function0 function03 = function02;
        Bundle bundle2 = bundle;
        Function0 function04 = function0;
        boolean z2 = z;
        return compatUISharedState.copy(i, rect, z2, configuration, function04, function03, bundle2);
    }

    public final int component1() {
        return this.taskId;
    }

    public final Rect component2() {
        return this.stableBounds;
    }

    public final boolean component3() {
        return this.areParentBoundsChanged;
    }

    public final Configuration component4() {
        return this.taskConfiguration;
    }

    public final Function0 component5() {
        return this.layoutDirectionFn;
    }

    public final Function0 component6() {
        return this.taskBoundsFn;
    }

    public final Bundle component7() {
        return this.paramsBundle;
    }

    public final CompatUISharedState copy(int i, Rect rect, boolean z, Configuration configuration, Function0 function0, Function0 function02, Bundle bundle) {
        return new CompatUISharedState(i, rect, z, configuration, function0, function02, bundle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompatUISharedState)) {
            return false;
        }
        CompatUISharedState compatUISharedState = (CompatUISharedState) obj;
        return this.taskId == compatUISharedState.taskId && Intrinsics.areEqual(this.stableBounds, compatUISharedState.stableBounds) && this.areParentBoundsChanged == compatUISharedState.areParentBoundsChanged && Intrinsics.areEqual(this.taskConfiguration, compatUISharedState.taskConfiguration) && Intrinsics.areEqual(this.layoutDirectionFn, compatUISharedState.layoutDirectionFn) && Intrinsics.areEqual(this.taskBoundsFn, compatUISharedState.taskBoundsFn) && Intrinsics.areEqual(this.paramsBundle, compatUISharedState.paramsBundle);
    }

    public final boolean getAreParentBoundsChanged() {
        return this.areParentBoundsChanged;
    }

    public final Function0 getLayoutDirectionFn() {
        return this.layoutDirectionFn;
    }

    public final Bundle getParamsBundle() {
        return this.paramsBundle;
    }

    public final Rect getStableBounds() {
        return this.stableBounds;
    }

    public final Function0 getTaskBoundsFn() {
        return this.taskBoundsFn;
    }

    public final Configuration getTaskConfiguration() {
        return this.taskConfiguration;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.taskId) * 31;
        Rect rect = this.stableBounds;
        return this.paramsBundle.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.taskConfiguration.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (rect == null ? 0 : rect.hashCode())) * 31, 31, this.areParentBoundsChanged)) * 31, 31, this.layoutDirectionFn), 31, this.taskBoundsFn);
    }

    public String toString() {
        return "CompatUISharedState(taskId=" + this.taskId + ", stableBounds=" + this.stableBounds + ", areParentBoundsChanged=" + this.areParentBoundsChanged + ", taskConfiguration=" + this.taskConfiguration + ", layoutDirectionFn=" + this.layoutDirectionFn + ", taskBoundsFn=" + this.taskBoundsFn + ", paramsBundle=" + this.paramsBundle + ")";
    }

    public CompatUISharedState(int i, Rect rect, boolean z, Configuration configuration, Function0 function0, Function0 function02, Bundle bundle) {
        this.taskId = i;
        this.stableBounds = rect;
        this.areParentBoundsChanged = z;
        this.taskConfiguration = configuration;
        this.layoutDirectionFn = function0;
        this.taskBoundsFn = function02;
        this.paramsBundle = bundle;
    }
}
