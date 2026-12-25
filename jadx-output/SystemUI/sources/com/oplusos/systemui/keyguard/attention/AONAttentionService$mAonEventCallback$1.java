package com.oplusos.systemui.keyguard.attention;

import android.os.Handler;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.aiunit.aon.AON.AONEventCallback;
import com.aiunit.aon.AON.FaceGaze;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.keyguard.attention.AONAttentionService;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AONAttentionService$mAonEventCallback$1 implements AONEventCallback {
    public /* synthetic */ AONAttentionService this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.keyguard.attention.AONAttentionService$mAonEventCallback$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AONAttentionService this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    AONAttentionService aONAttentionService = this.this$0;
                    AONAttentionService.Companion companion = AONAttentionService.Companion;
                    aONAttentionService.unregisterAndStopCamera("cameraError");
                    break;
                case 1:
                    AONAttentionService.access$dealWithResult(this.this$0);
                    break;
                default:
                    AONAttentionService aONAttentionService2 = this.this$0;
                    aONAttentionService2.mIsServiceConnect = false;
                    aONAttentionService2.unregisterAndStopCamera("onUserSwitching");
                    this.this$0.destroyFaceGaze();
                    break;
            }
        }
    }

    @Override // com.aiunit.aon.AON.AONEventCallback
    public final void onAONEvent(int i, int i2) {
        FaceGaze faceGaze;
        Handler handler;
        long jCurrentTimeMillis = System.currentTimeMillis();
        AONAttentionService aONAttentionService = this.this$0;
        long j = jCurrentTimeMillis - aONAttentionService.mStartTime;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onAONEvent, eventType = ", i, i2, ", event = ", ", face registerGaze whole time: ");
        sbM.append(j);
        sbM.append(" ms");
        KgdLogUtil.i("AONAttentionService", sbM.toString());
        if ((i2 >= 24577 && i2 <= 24583) || i2 == 24624 || i2 == 24625) {
            Handler handler2 = aONAttentionService.mAttentionHandler;
            if (handler2 != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.this$0 = aONAttentionService;
                VarHandle.storeStoreFence();
                handler2.post(anonymousClass1);
                return;
            }
            return;
        }
        if (aONAttentionService.mFaceGaze == null || (faceGaze = aONAttentionService.mFaceGaze) == null || i != faceGaze.getEngineType() || i2 != 65537 || (handler = aONAttentionService.mAttentionHandler) == null) {
            return;
        }
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = aONAttentionService;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass12);
    }
}
