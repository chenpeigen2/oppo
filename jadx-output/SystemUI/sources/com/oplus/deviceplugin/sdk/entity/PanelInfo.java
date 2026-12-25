package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes3.dex */
public final class PanelInfo {
    private final List<PanelDevice> panelDevices;
    private final PanelState panelState;

    public PanelInfo(PanelState panelState, List<PanelDevice> list) {
        this.panelState = panelState;
        this.panelDevices = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PanelInfo copy$default(PanelInfo panelInfo, PanelState panelState, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            panelState = panelInfo.panelState;
        }
        if ((i & 2) != 0) {
            list = panelInfo.panelDevices;
        }
        return panelInfo.copy(panelState, list);
    }

    public final PanelState component1() {
        return this.panelState;
    }

    public final List<PanelDevice> component2() {
        return this.panelDevices;
    }

    public final PanelInfo copy(PanelState panelState, List<PanelDevice> list) {
        return new PanelInfo(panelState, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelInfo)) {
            return false;
        }
        PanelInfo panelInfo = (PanelInfo) obj;
        return this.panelState == panelInfo.panelState && Intrinsics.areEqual(this.panelDevices, panelInfo.panelDevices);
    }

    public final List<PanelDevice> getPanelDevices() {
        return this.panelDevices;
    }

    public final PanelState getPanelState() {
        return this.panelState;
    }

    public int hashCode() {
        return this.panelDevices.hashCode() + (this.panelState.hashCode() * 31);
    }

    public String toString() {
        return "PanelInfo(panelState=" + this.panelState + ", panelDevices=" + this.panelDevices + ")";
    }
}
