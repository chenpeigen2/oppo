package com.android.systemui.statusbar.pipeline.shared.ui.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SystemInfoCombinedVisibilityModel implements Diffable {
    public static final String COL_ANIM = "animState";
    public static final Companion Companion = new Companion();
    private final SystemEventAnimationState animationState;
    private final VisibilityModel baseVisibility;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public SystemInfoCombinedVisibilityModel(VisibilityModel visibilityModel, SystemEventAnimationState systemEventAnimationState) {
        this.baseVisibility = visibilityModel;
        this.animationState = systemEventAnimationState;
    }

    public final VisibilityModel component1() {
        return this.baseVisibility;
    }

    public final SystemEventAnimationState component2() {
        return this.animationState;
    }

    public final SystemInfoCombinedVisibilityModel copy(VisibilityModel visibilityModel, SystemEventAnimationState systemEventAnimationState) {
        return new SystemInfoCombinedVisibilityModel(visibilityModel, systemEventAnimationState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemInfoCombinedVisibilityModel)) {
            return false;
        }
        SystemInfoCombinedVisibilityModel systemInfoCombinedVisibilityModel = (SystemInfoCombinedVisibilityModel) obj;
        return Intrinsics.areEqual(this.baseVisibility, systemInfoCombinedVisibilityModel.baseVisibility) && this.animationState == systemInfoCombinedVisibilityModel.animationState;
    }

    public final SystemEventAnimationState getAnimationState() {
        return this.animationState;
    }

    public final VisibilityModel getBaseVisibility() {
        return this.baseVisibility;
    }

    public final int hashCode() {
        return this.animationState.hashCode() + (this.baseVisibility.hashCode() * 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(SystemInfoCombinedVisibilityModel systemInfoCombinedVisibilityModel, TableRowLogger tableRowLogger) {
        SystemEventAnimationState systemEventAnimationState = this.animationState;
        if (systemEventAnimationState != systemInfoCombinedVisibilityModel.animationState) {
            tableRowLogger.logChange(COL_ANIM, systemEventAnimationState.name());
        }
        this.baseVisibility.logDiffs(systemInfoCombinedVisibilityModel.baseVisibility, tableRowLogger);
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange(COL_ANIM, this.animationState.name());
        this.baseVisibility.logFull(tableRowLogger);
    }

    public String toString() {
        return "SystemInfoCombinedVisibilityModel(baseVisibility=" + this.baseVisibility + ", animationState=" + this.animationState + ")";
    }
}
