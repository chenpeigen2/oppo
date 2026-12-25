package com.oplus.systemui.media.seedling;

import android.content.Context;
import com.android.systemui.settings.UserTracker;
import com.oplus.systemui.media.seedling.OplusMediaSeedlingController;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaSeedlingController$userCallback$1 implements UserTracker.Callback, IMultiUserListener {
    public /* synthetic */ OplusMediaSeedlingController this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
        super.onProfilesChanged(list);
    }

    @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
    public final void onUnlocked() {
        OplusMediaSeedlingController oplusMediaSeedlingController = this.this$0;
        oplusMediaSeedlingController.bgHandler.post(new OplusMediaSeedlingController.AnonymousClass1((Function0) oplusMediaSeedlingController.queryRunnable));
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        super.onUserChanged(i, context);
        OplusNotificationLogger.logMediaSeedling("OplusMediaSeedlingController", "onUserChanged registerMediaDataCallBack: " + i);
        this.this$0.registerMediaDataCallBack();
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
        OplusNotificationLogger.logMediaSeedling("OplusMediaSeedlingController", "onUserChanging unRegisterMediaDataCallBack: " + i);
        this.this$0.unRegisterMediaDataCallBack();
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }
}
