package com.oplus.systemui.qs;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.android.systemui.qs.brightness.BrightnessMirrorController;
import com.android.systemui.qs.brightness.MirrorController;
import com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl;
import com.oplusos.systemui.common.receiver.IReceiverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBrightnessSliderController$mThemeChangeListener$1 implements IReceiverListener {
    public /* synthetic */ OplusBrightnessSliderController this$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) throws Resources.NotFoundException {
        if (OplusKeyguardUpdateMonitorExImpl.ACTION_SKIN_CHANGED.equals(intent.getAction())) {
            MirrorController mirrorController = this.this$0.mMirrorController;
            BrightnessMirrorController brightnessMirrorController = mirrorController instanceof BrightnessMirrorController ? (BrightnessMirrorController) mirrorController : null;
            if (brightnessMirrorController != null) {
                brightnessMirrorController.reinflate();
            }
        }
    }
}
