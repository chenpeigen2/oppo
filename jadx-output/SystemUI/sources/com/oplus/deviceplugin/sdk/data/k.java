package com.oplus.deviceplugin.sdk.data;

import com.oplus.deviceplugin.sdk.entity.BaseResponse;
import com.oplus.deviceplugin.sdk.entity.DeviceSpaceInfo;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.entity.PanelInfo;
import com.oplus.deviceplugin.sdk.entity.PanelState;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class k {
    public static PanelInfo a(PanelInfo panelInfo, BaseResponse baseResponse) {
        List<PanelDevice> listEmptyList;
        Integer numValueOf = baseResponse != null ? Integer.valueOf(baseResponse.getCode()) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            return (numValueOf != null && numValueOf.intValue() == 6) ? new PanelInfo(PanelState.PRIVACY, CollectionsKt__CollectionsKt.emptyList()) : (numValueOf != null && numValueOf.intValue() == 30000) ? new PanelInfo(PanelState.ADD_DEVICE, CollectionsKt__CollectionsKt.emptyList()) : (numValueOf != null && numValueOf.intValue() == 30001) ? new PanelInfo(PanelState.DEVICE_HOME, CollectionsKt__CollectionsKt.emptyList()) : j.a[panelInfo.getPanelState().ordinal()] == 1 ? new PanelInfo(PanelState.DEVICE_HOME, CollectionsKt__CollectionsKt.emptyList()) : panelInfo;
        }
        PanelState panelState = PanelState.DEVICE_LIST;
        DeviceSpaceInfo deviceSpaceInfo = (DeviceSpaceInfo) baseResponse.getData();
        if (deviceSpaceInfo == null || (listEmptyList = deviceSpaceInfo.getPanelDevices()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new PanelInfo(panelState, listEmptyList);
    }
}
