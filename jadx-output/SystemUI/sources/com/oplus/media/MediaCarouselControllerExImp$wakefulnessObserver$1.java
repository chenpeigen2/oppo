package com.oplus.media;

import android.util.Log;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaCarouselControllerExImp$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ MediaCarouselControllerExImp this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        MediaCarouselControllerExImp mediaCarouselControllerExImp = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "MediaCarouselController-->onFinishedGoingToSleep");
        }
        mediaCarouselControllerExImp.isScreenOn = false;
        Function1 function1 = mediaCarouselControllerExImp.updateScreenState;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(mediaCarouselControllerExImp.isScreenOn));
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        MediaCarouselControllerExImp mediaCarouselControllerExImp = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "MediaCarouselController-->onStartedWakingUp");
        }
        mediaCarouselControllerExImp.isScreenOn = true;
        Function1 function1 = mediaCarouselControllerExImp.updateScreenState;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(mediaCarouselControllerExImp.isScreenOn));
        }
    }
}
