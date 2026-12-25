package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import com.android.systemui.plugins.qs.IHostAbility;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes3.dex */
public final class PanelBuildInfo {
    private final Integer forcePanelMode;
    private final IHostAbility hostAbility;

    public /* synthetic */ PanelBuildInfo(Integer num, IHostAbility iHostAbility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, iHostAbility);
    }

    public static /* synthetic */ PanelBuildInfo copy$default(PanelBuildInfo panelBuildInfo, Integer num, IHostAbility iHostAbility, int i, Object obj) {
        if ((i & 1) != 0) {
            num = panelBuildInfo.forcePanelMode;
        }
        if ((i & 2) != 0) {
            iHostAbility = panelBuildInfo.hostAbility;
        }
        return panelBuildInfo.copy(num, iHostAbility);
    }

    public final Integer component1() {
        return this.forcePanelMode;
    }

    public final IHostAbility component2() {
        return this.hostAbility;
    }

    public final PanelBuildInfo copy(Integer num, IHostAbility iHostAbility) {
        return new PanelBuildInfo(num, iHostAbility);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelBuildInfo)) {
            return false;
        }
        PanelBuildInfo panelBuildInfo = (PanelBuildInfo) obj;
        return Intrinsics.areEqual(this.forcePanelMode, panelBuildInfo.forcePanelMode) && Intrinsics.areEqual(this.hostAbility, panelBuildInfo.hostAbility);
    }

    public final Integer getForcePanelMode() {
        return this.forcePanelMode;
    }

    public final IHostAbility getHostAbility() {
        return this.hostAbility;
    }

    public int hashCode() {
        Integer num = this.forcePanelMode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        IHostAbility iHostAbility = this.hostAbility;
        return iHashCode + (iHostAbility != null ? iHostAbility.hashCode() : 0);
    }

    public String toString() {
        return "PanelBuildInfo(forcePanelMode=" + this.forcePanelMode + ", hostAbility=" + this.hostAbility + ")";
    }

    public PanelBuildInfo(Integer num, IHostAbility iHostAbility) {
        this.forcePanelMode = num;
        this.hostAbility = iHostAbility;
    }
}
