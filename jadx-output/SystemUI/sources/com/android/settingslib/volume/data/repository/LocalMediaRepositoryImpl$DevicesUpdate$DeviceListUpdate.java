package com.android.settingslib.volume.data.repository;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import com.android.settingslib.media.MediaDevice;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate {
    private final List<MediaDevice> newDevices;

    /* JADX WARN: Multi-variable type inference failed */
    public LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate(List<? extends MediaDevice> list) {
        this.newDevices = list;
    }

    public final List<MediaDevice> component1() {
        return this.newDevices;
    }

    public final LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate copy(List<? extends MediaDevice> list) {
        return new LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate) && Intrinsics.areEqual(this.newDevices, ((LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate) obj).newDevices);
    }

    public final List<MediaDevice> getNewDevices() {
        return this.newDevices;
    }

    public final int hashCode() {
        List<MediaDevice> list = this.newDevices;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("DeviceListUpdate(newDevices=", this.newDevices, ")");
    }
}
