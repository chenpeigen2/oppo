package com.oplus.systemui.aod.bitmoji.triggers;

import android.os.Handler;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.aod.bitmoji.triggers.TGIFTrigger;
import java.lang.invoke.VarHandle;
import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TGIFTrigger$mCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ TGIFTrigger this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeChanged() {
        int i;
        TGIFTrigger tGIFTrigger = this.this$0;
        TGIFTrigger.Companion companion = TGIFTrigger.Companion;
        Calendar calendar = Calendar.getInstance();
        boolean z = calendar.get(7) == 6 && (i = calendar.get(11)) >= 18 && i < 24;
        if (tGIFTrigger.mInTGIF != z) {
            tGIFTrigger.mInTGIF = z;
            Handler handler = tGIFTrigger.getHandler();
            TGIFTrigger$mCallback$1$onTimeChanged$1 tGIFTrigger$mCallback$1$onTimeChanged$1 = new TGIFTrigger$mCallback$1$onTimeChanged$1();
            tGIFTrigger$mCallback$1$onTimeChanged$1.this$0 = tGIFTrigger;
            tGIFTrigger$mCallback$1$onTimeChanged$1.$inTGIFTime = z;
            VarHandle.storeStoreFence();
            handler.post(tGIFTrigger$mCallback$1$onTimeChanged$1);
        }
    }
}
