package com.android.systemui.statusbar.pipeline.shared.data.model;

import android.content.Context;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ConnectivitySlots {
    private final String airplaneSlot;
    private final String ethernetSlot;
    private final String mobileSlot;
    private final Map<String, ConnectivitySlot> slotByName;
    private final String wifiSlot;

    public ConnectivitySlots(Context context) {
        String string = context.getString(17042133);
        this.airplaneSlot = string;
        String string2 = context.getString(17042152);
        this.mobileSlot = string2;
        String string3 = context.getString(17042170);
        this.wifiSlot = string3;
        String string4 = context.getString(17042145);
        this.ethernetSlot = string4;
        this.slotByName = MapsKt__MapsKt.mapOf(TuplesKt.to(string, ConnectivitySlot.AIRPLANE), TuplesKt.to(string2, ConnectivitySlot.MOBILE), TuplesKt.to(string3, ConnectivitySlot.WIFI), TuplesKt.to(string4, ConnectivitySlot.ETHERNET));
    }

    public final ConnectivitySlot getSlotFromName(String str) {
        return this.slotByName.get(str);
    }
}
