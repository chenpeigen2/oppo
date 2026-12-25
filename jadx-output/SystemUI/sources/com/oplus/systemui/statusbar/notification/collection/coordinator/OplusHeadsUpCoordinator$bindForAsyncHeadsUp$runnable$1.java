package com.oplus.systemui.statusbar.notification.collection.coordinator;

import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;
import com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinder;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusHeadsUpCoordinator$bindForAsyncHeadsUp$runnable$1 implements Runnable {
    public /* synthetic */ boolean $isPinnedByUser;
    public /* synthetic */ HeadsUpCoordinator.PostedEntry $posted;
    public /* synthetic */ OplusHeadsUpCoordinator this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.collection.coordinator.OplusHeadsUpCoordinator$bindForAsyncHeadsUp$runnable$1$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final /* synthetic */ class AnonymousClass3 implements HeadsUpViewBinder.HeadsUpBindCallback {
        public /* synthetic */ OplusHeadsUpCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.interruption.HeadsUpViewBinder.HeadsUpBindCallback
        public final void onHeadsUpBindFinished(NotificationEntry notificationEntry, boolean z) {
            this.$tmp0.onHeadsUpViewBound(notificationEntry, z);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((Boolean) this.this$0.oplusPanelViewInteractor.isVisibility().getValue()).booleanValue()) {
            HeadsUpCoordinator.PostedEntry postedEntry = this.$posted;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("skip bindForAsyncHeadsUp runnable, panel expanded, key=", postedEntry.getEntry().getEx().getEncryptionKey(), "HeadsUpCoordinator-->", "SystemUi--Notification");
            }
            this.this$0.oplusAvalanche.endEntry(this.$posted.getEntry());
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "HeadsUpCoordinator-->bindForAsyncHeadsUp:show heads up: run");
        }
        ((FullScreenBannerHelper) this.this$0.getFullScreenBannerHelper().get()).hideBanner(new Runnable[0]);
        this.this$0.getMEntriesBindingUntil().put(this.$posted.getKey(), Long.valueOf(this.this$0.getMNow() + 1000));
        HeadsUpViewBinder headsUpViewBinder = this.this$0.mHeadsUpViewBinder;
        NotificationEntry entry = this.$posted.getEntry();
        boolean z = this.$isPinnedByUser;
        OplusHeadsUpCoordinator oplusHeadsUpCoordinator = this.this$0;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$tmp0 = oplusHeadsUpCoordinator;
        VarHandle.storeStoreFence();
        headsUpViewBinder.bindHeadsUpView(entry, z, anonymousClass3);
    }
}
