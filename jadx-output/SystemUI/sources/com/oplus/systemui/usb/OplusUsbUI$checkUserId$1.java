package com.oplus.systemui.usb;

import android.content.Context;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusUsbUI$checkUserId$1 implements LogUtil.IDebug {
    public /* synthetic */ Context $context;
    public /* synthetic */ OplusUsbUI this$0;

    @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
    public final String debugInfo() {
        return TextFieldBuffer$$ExternalSyntheticOutline0.m(this.$context.getUserId(), this.this$0.getCurrentUserId(), "Don't start the usb service when the user id of the current service is not the current system user id userId:", "  ,getCurrentUserId:");
    }
}
