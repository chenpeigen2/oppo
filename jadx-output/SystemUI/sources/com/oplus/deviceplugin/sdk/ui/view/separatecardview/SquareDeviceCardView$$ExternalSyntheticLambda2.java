package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import com.oplus.deviceplugin.sdk.entity.PanelDevice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SquareDeviceCardView$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ PanelDevice f$0;
    public /* synthetic */ SquareDeviceCardView f$1;

    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            com.oplus.deviceplugin.sdk.entity.PanelDevice r0 = r7.f$0
            com.oplus.deviceplugin.sdk.ui.view.separatecardview.SquareDeviceCardView r7 = r7.f$1
            int r1 = com.oplus.deviceplugin.sdk.ui.view.separatecardview.SquareDeviceCardView.$r8$clinit
            java.util.List r1 = r0.getBatteryList()
            r2 = 1
            if (r1 == 0) goto L87
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L15
            goto L87
        L15:
            int r3 = r0.getDeviceState()
            if (r3 == r2) goto L1d
            goto L87
        L1d:
            java.lang.Boolean r3 = r0.isMultiBattery()
            r4 = 0
            if (r3 != 0) goto L6d
            com.oplus.deviceplugin.sdk.entity.DeviceType r3 = r0.getDeviceType()
            com.oplus.deviceplugin.sdk.entity.DeviceType r5 = com.oplus.deviceplugin.sdk.entity.DeviceType.HEADSET
            if (r3 == r5) goto L57
            com.oplus.deviceplugin.sdk.entity.DeviceType r3 = r0.getDeviceType()
            com.oplus.deviceplugin.sdk.entity.DeviceType r5 = com.oplus.deviceplugin.sdk.entity.DeviceType.BT_AIRPODS
            if (r3 == r5) goto L57
            com.oplus.deviceplugin.sdk.entity.DeviceType r3 = r0.getDeviceType()
            com.oplus.deviceplugin.sdk.entity.DeviceType r5 = com.oplus.deviceplugin.sdk.entity.DeviceType.BT_SONY
            if (r3 == r5) goto L57
            com.oplus.deviceplugin.sdk.entity.DeviceType r3 = r0.getDeviceType()
            com.oplus.deviceplugin.sdk.entity.DeviceType r5 = com.oplus.deviceplugin.sdk.entity.DeviceType.BT_BASEUS
            if (r3 == r5) goto L57
            com.oplus.deviceplugin.sdk.entity.DeviceType r3 = r0.getDeviceType()
            com.oplus.deviceplugin.sdk.entity.DeviceType r5 = com.oplus.deviceplugin.sdk.entity.DeviceType.BT_CLEER
            if (r3 == r5) goto L57
            com.oplus.deviceplugin.sdk.entity.DeviceType r3 = r0.getDeviceType()
            com.oplus.deviceplugin.sdk.entity.DeviceType r5 = com.oplus.deviceplugin.sdk.entity.DeviceType.BT_EDIFIER
            if (r3 != r5) goto L55
            goto L57
        L55:
            r3 = r4
            goto L58
        L57:
            r3 = r2
        L58:
            java.lang.Integer r5 = r0.getSecondaryDeviceType()
            if (r5 != 0) goto L5f
            goto L68
        L5f:
            int r5 = r5.intValue()
            r6 = 1001(0x3e9, float:1.403E-42)
            if (r5 != r6) goto L68
            r4 = r2
        L68:
            com.oplus.deviceplugin.sdk.entity.BatteryInfo r1 = com.oplus.deviceplugin.sdk.entity.BatteryInfoKt.convertSquareBatteryInfoLegacy(r1, r3, r4)
            goto L75
        L6d:
            boolean r3 = r3.booleanValue()
            com.oplus.deviceplugin.sdk.entity.BatteryInfo r1 = com.oplus.deviceplugin.sdk.entity.BatteryInfoKt.convertSquareBatteryInfo(r1, r3, r4)
        L75:
            if (r1 == 0) goto L84
            com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r3 = r7.v
            r3.a(r1)
            com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r1 = r7.v
            r1.d()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L85
        L84:
            r1 = 0
        L85:
            if (r1 != 0) goto L8c
        L87:
            com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r1 = r7.v
            r1.b$1()
        L8c:
            com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r1 = r7.v
            com.oplus.deviceplugin.sdk.utils.ViewExtKt.bindBackGround(r1)
            boolean r1 = r7.b
            if (r1 == 0) goto L9b
            com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r7 = r7.v
            com.oplus.deviceplugin.sdk.utils.ViewExtKt.bindDeviceIconGlobalTheme(r7, r0, r2)
            return
        L9b:
            boolean r1 = r7.a
            if (r1 != 0) goto Laa
            boolean r1 = r7.c
            if (r1 == 0) goto La4
            goto Laa
        La4:
            com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r7 = r7.v
            com.oplus.deviceplugin.sdk.utils.ViewExtKt.bindDeviceIconBlurDisable(r7, r0, r2)
            return
        Laa:
            com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout r7 = r7.v
            com.oplus.deviceplugin.sdk.utils.ViewExtKt.bindDeviceIcon(r7, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.ui.view.separatecardview.SquareDeviceCardView$$ExternalSyntheticLambda2.run():void");
    }
}
