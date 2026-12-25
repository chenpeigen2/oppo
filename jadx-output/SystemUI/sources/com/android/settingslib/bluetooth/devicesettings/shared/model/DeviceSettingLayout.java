package com.android.settingslib.bluetooth.devicesettings.shared.model;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingLayout {
    private final List<Object> nodes;

    public DeviceSettingLayout(List<Object> list) {
        this.nodes = list;
    }

    public final List<Object> component1() {
        return this.nodes;
    }

    public final DeviceSettingLayout copy(List<Object> list) {
        return new DeviceSettingLayout(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DeviceSettingLayout) && Intrinsics.areEqual(this.nodes, ((DeviceSettingLayout) obj).nodes);
    }

    public final List<Object> getNodes() {
        return this.nodes;
    }

    public final int hashCode() {
        return this.nodes.hashCode();
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("DeviceSettingLayout(nodes=", this.nodes, ")");
    }
}
