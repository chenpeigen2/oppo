package com.android.systemui.media.controls.domain.pipeline;

import android.app.PendingIntent;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaActionsKt$getNotificationActions$1$runnable$1$1 implements Runnable {
    public /* synthetic */ MediaNotificationAction $action;
    public /* synthetic */ PendingIntent $actionIntent;
    public /* synthetic */ ActivityStarter $activityStarter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaActionsKt$getNotificationActions$1$runnable$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ MediaNotificationAction $action;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            return MediaActionsKt.access$sendPendingIntent(this.$action.getActionIntent());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaActionsKt$getNotificationActions$1$runnable$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws PendingIntent.CanceledException {
        if (this.$actionIntent.isActivity()) {
            this.$activityStarter.startPendingIntentDismissingKeyguard(this.$action.getActionIntent());
            return;
        }
        MediaNotificationAction mediaNotificationAction = this.$action;
        if (!mediaNotificationAction.isAuthenticationRequired) {
            MediaActionsKt.access$sendPendingIntent(this.$actionIntent);
            return;
        }
        ActivityStarter activityStarter = this.$activityStarter;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$action = mediaNotificationAction;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(anonymousClass1, AnonymousClass2.INSTANCE, true);
    }
}
