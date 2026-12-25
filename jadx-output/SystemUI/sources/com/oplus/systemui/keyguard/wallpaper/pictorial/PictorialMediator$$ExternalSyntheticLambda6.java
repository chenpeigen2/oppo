package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Trace;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class PictorialMediator$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PictorialMediator f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ PictorialMediator$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PictorialMediator pictorialMediator = this.f$0;
                String str = this.f$1;
                Bundle bundle = (Bundle) this.f$2;
                AtomicBoolean atomicBoolean = PictorialMediator.sPictorialFestivalWallpaperUsed;
                Trace.traceBegin(8L, "reportStatisticData");
                try {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("PictorialMediator", "reportStatisticData eventName = " + str);
                    }
                    pictorialMediator.mPictorialCursorHelper.reportStatisticData(pictorialMediator.mContentResolver, pictorialMediator.mPictorialAppDataImpl.getStatisticUri(), pictorialMediator.mPictorialAppDataImpl.getStatisticMethod(), bundle);
                } catch (Exception e) {
                    KgdLogUtil.w("PictorialMediator", "e = " + e.toString());
                }
                Trace.traceEnd(8L);
                break;
            default:
                PictorialMediator pictorialMediator2 = this.f$0;
                String str2 = this.f$1;
                PackageManager packageManager = (PackageManager) this.f$2;
                AtomicBoolean atomicBoolean2 = PictorialMediator.sPictorialFestivalWallpaperUsed;
                Trace.traceBegin(8L, "checkIsSupportSwipeLeft");
                Intent intent = new Intent();
                intent.setClassName("com.heytap.pictorial", str2);
                if (packageManager != null) {
                    List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
                    if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
                        pictorialMediator2.setIsSupportLeftSwipe(false);
                    } else {
                        pictorialMediator2.setIsSupportLeftSwipe(true);
                    }
                }
                Trace.traceEnd(8L);
                break;
        }
    }
}
