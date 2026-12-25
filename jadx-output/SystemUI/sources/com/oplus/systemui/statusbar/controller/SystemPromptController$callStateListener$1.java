package com.oplus.systemui.statusbar.controller;

import android.content.res.Resources;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemPromptController$callStateListener$1 implements TelephonyCallback.CallStateListener {
    public /* synthetic */ SystemPromptController this$0;

    @Override // android.telephony.TelephonyCallback.CallStateListener
    public final void onCallStateChanged(int i) throws Resources.NotFoundException {
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "SystemPromptController", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onCallStateChanged callState="), null, 8);
        String str = i == 0 ? TelephonyManager.EXTRA_STATE_IDLE : "";
        SystemPromptController systemPromptController = this.this$0;
        str.getClass();
        SystemPromptController.access$updatePhoneStateIdle(systemPromptController, str);
    }
}
