package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusHotspotTile$$ExternalSyntheticLambda1 implements IReceiverListener {
    public /* synthetic */ OplusHotspotTile f$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        OplusHotspotTile oplusHotspotTile = this.f$0;
        int intExtra = intent.getIntExtra("wifi_state", 14);
        int intExtra2 = intent.getIntExtra("android.net.wifi.extra.WIFI_AP_MODE", -1);
        oplusHotspotTile.mIsLocalHotspotRunning = intExtra2 == 2 && (intExtra == 12 || intExtra == 13 || intExtra == 10);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, oplusHotspotTile.TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(intExtra, intExtra2, "state=", ",mode="));
        }
        if (intExtra == 11 || intExtra == 14) {
            Settings.Global.putInt(oplusHotspotTile.mContext.getContentResolver(), "wifi_ap_state", 0);
        }
    }
}
