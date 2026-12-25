package com.android.systemui.bouncer.shared.model;

import com.android.systemui.plugins.ActivityStarter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerDismissActionModel {
    private final Runnable onCancel;
    private final ActivityStarter.OnDismissAction onDismissAction;

    public BouncerDismissActionModel(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable) {
        this.onDismissAction = onDismissAction;
        this.onCancel = runnable;
    }

    public final ActivityStarter.OnDismissAction component1() {
        return this.onDismissAction;
    }

    public final Runnable component2() {
        return this.onCancel;
    }

    public final BouncerDismissActionModel copy(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable) {
        return new BouncerDismissActionModel(onDismissAction, runnable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BouncerDismissActionModel)) {
            return false;
        }
        BouncerDismissActionModel bouncerDismissActionModel = (BouncerDismissActionModel) obj;
        return Intrinsics.areEqual(this.onDismissAction, bouncerDismissActionModel.onDismissAction) && Intrinsics.areEqual(this.onCancel, bouncerDismissActionModel.onCancel);
    }

    public final Runnable getOnCancel() {
        return this.onCancel;
    }

    public final ActivityStarter.OnDismissAction getOnDismissAction() {
        return this.onDismissAction;
    }

    public final int hashCode() {
        ActivityStarter.OnDismissAction onDismissAction = this.onDismissAction;
        int iHashCode = (onDismissAction == null ? 0 : onDismissAction.hashCode()) * 31;
        Runnable runnable = this.onCancel;
        return iHashCode + (runnable != null ? runnable.hashCode() : 0);
    }

    public String toString() {
        return "BouncerDismissActionModel(onDismissAction=" + this.onDismissAction + ", onCancel=" + this.onCancel + ")";
    }
}
