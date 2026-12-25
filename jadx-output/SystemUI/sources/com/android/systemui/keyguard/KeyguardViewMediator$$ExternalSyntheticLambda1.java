package com.android.systemui.keyguard;

import android.os.SystemClock;
import android.uilatencystats.UiLatencyStatsManager;
import android.util.Log;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((KeyguardViewMediator) obj2).finishUnoccludeAnimation();
                break;
            case 1:
                KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) obj2;
                Float f = (Float) obj;
                RemoteAnimationTarget remoteAnimationTarget = keyguardViewMediator.mRemoteAnimationTarget;
                if (remoteAnimationTarget != null && remoteAnimationTarget.leash.isValid()) {
                    new SyncRtSurfaceTransactionApplier(((KeyguardViewController) keyguardViewMediator.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView()).scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(keyguardViewMediator.mRemoteAnimationTarget.leash).withAlpha(f.floatValue()).build()});
                    break;
                } else {
                    Log.e("KeyguardViewMediator", "Attempting to set alpha on null animation target or invalid leash");
                    break;
                }
            case 2:
                ((KeyguardViewMediator) obj2).setWallpaperSupportsAmbientMode(((Boolean) obj).booleanValue());
                break;
            case 3:
                ((Long) obj).getClass();
                ((KeyguardViewMediator) obj2).mUpdateMonitor.mHandler.sendEmptyMessage(HierarchySnapshot.CHANGED_INSETS);
                break;
            case 4:
                KeyguardViewMediator keyguardViewMediator2 = (KeyguardViewMediator) obj2;
                keyguardViewMediator2.getClass();
                keyguardViewMediator2.mIsKeyguardStateRelevantToDream = ((Boolean) obj).booleanValue();
                break;
            case 5:
                KeyguardViewMediator keyguardViewMediator3 = (KeyguardViewMediator) obj2;
                keyguardViewMediator3.getClass();
                keyguardViewMediator3.mShowCommunalWhenUnoccluding = ((Boolean) obj).booleanValue();
                break;
            default:
                ((SystemClockImpl) ((KeyguardViewMediator.AnonymousClass5) obj2).this$0.mSystemClock).getClass();
                ((UiLatencyStatsManager) obj).reportEvent(2, SystemClock.elapsedRealtime());
                break;
        }
    }
}
