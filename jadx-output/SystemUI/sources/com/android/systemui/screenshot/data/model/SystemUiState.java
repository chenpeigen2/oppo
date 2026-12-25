package com.android.systemui.screenshot.data.model;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SystemUiState {
    public final boolean shadeExpanded;

    public SystemUiState(boolean z) {
        this.shadeExpanded = z;
    }

    public final SystemUiState copy(boolean z) {
        return new SystemUiState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SystemUiState) && this.shadeExpanded == ((SystemUiState) obj).shadeExpanded;
    }

    public final boolean getShadeExpanded() {
        return this.shadeExpanded;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shadeExpanded);
    }

    public String toString() {
        return OplusLockIconView$$ExternalSyntheticOutline0.m("SystemUiState(shadeExpanded=", ")", this.shadeExpanded);
    }
}
