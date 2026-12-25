package com.oplus.systemui.notification.extbutton.mcs;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.extbutton.mcs.NotificationExtButtonMcsBridge;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationExtButtonMcsBridge$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ NotificationExtButtonMcsBridge.PendingGroupFlush f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ List f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ boolean f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str = this.f$0;
        NotificationExtButtonMcsBridge.PendingGroupFlush pendingGroupFlush = this.f$1;
        String str2 = this.f$2;
        List list = this.f$3;
        String str3 = this.f$4;
        boolean z = this.f$5;
        String triggerKey = pendingGroupFlush.getTriggerKey();
        boolean z2 = pendingGroupFlush.isAdd;
        int size = list.size();
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda8(), 31);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("phase=bridge.groupFlush flushReason=", str, " triggerKey=", triggerKey, " groupExtButtonKey=");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str2, " isAdd=", " memberSize=", sbM, z2);
        BluetoothUtils$$ExternalSyntheticOutline0.m(size, " channelName=", str3, " isSilent=", sbM);
        sbM.append(z);
        sbM.append(" memberChannels=");
        sbM.append(strJoinToString$default);
        return sbM.toString();
    }
}
