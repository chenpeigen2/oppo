package com.oplus.systemui.keyguard.wallpaper.pictorial;

import androidx.lifecycle.Observer;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PictorialMediator$$ExternalSyntheticLambda5 implements Observer {
    public /* synthetic */ PictorialMediator f$0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        PictorialMediator pictorialMediator = this.f$0;
        PictorialMediator.AnonymousClass1 anonymousClass1 = pictorialMediator.mWaitingPictorialOvertimeRunnable;
        PictorialMediator.AnonymousClass3 anonymousClass3 = pictorialMediator.mHandler;
        if (((Boolean) obj).booleanValue() || !anonymousClass3.hasCallbacks(anonymousClass1)) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialMediator", "waitingPictorialData trigger doLiveCheck");
        }
        anonymousClass3.removeCallbacks(anonymousClass1);
        pictorialMediator.doLiveCheck();
    }
}
