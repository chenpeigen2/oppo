package com.oplus.systemui.aod.display;

import com.oplus.systemui.aod.display.BaseDisplayUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BaseDisplayUtil$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BaseDisplayUtil$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                BaseDisplayUtil baseDisplayUtil = (BaseDisplayUtil) obj;
                synchronized (baseDisplayUtil) {
                    try {
                        if (baseDisplayUtil.mWakelock.isHeld()) {
                            baseDisplayUtil.mWakelock.release();
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "WakeLock Release");
                            }
                        }
                        baseDisplayUtil.mReleaseTimeByCaller.replaceAll(new BaseDisplayUtil$$ExternalSyntheticLambda4());
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                SmoothTransitionController.getInstance(((BaseDisplayUtil.AnonymousClass1) obj).this$0.mContext).setDisplayStateByCurrentAodStyleType();
                return;
            default:
                SmoothTransitionController.getInstance(((BaseDisplayUtil.AnonymousClass1) obj).this$0.mContext).setDisplayStateByCurrentAodStyleType();
                return;
        }
    }
}
