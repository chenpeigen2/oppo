package com.android.systemui.statusbar.dagger;

import android.content.Context;
import android.os.Handler;
import android.service.dreams.IDreamManager;
import android.util.ArraySet;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.statusbar.NotificationClickNotifier;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wm.shell.shared.ShellTransitions;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CentralSurfacesDependenciesModule {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.dagger.CentralSurfacesDependenciesModule$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogTransitionAnimator.Callback {
        public /* synthetic */ Lazy val$alternateBouncerInteractor;
        public /* synthetic */ IDreamManager val$dreamManager;
        public /* synthetic */ KeyguardStateController val$keyguardStateController;
    }

    static ActivityTransitionAnimator provideActivityTransitionAnimator(Executor executor, ShellTransitions shellTransitions) {
        return new ActivityTransitionAnimator(executor, shellTransitions);
    }

    static DialogTransitionAnimator provideDialogTransitionAnimator(Executor executor, IDreamManager iDreamManager, KeyguardStateController keyguardStateController, Lazy lazy, InteractionJankMonitor interactionJankMonitor) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$dreamManager = iDreamManager;
        anonymousClass1.val$keyguardStateController = keyguardStateController;
        anonymousClass1.val$alternateBouncerInteractor = lazy;
        VarHandle.storeStoreFence();
        return new DialogTransitionAnimator(executor, anonymousClass1, interactionJankMonitor);
    }

    static NotificationMediaManager provideNotificationMediaManager(Context context, NotificationVisibilityProvider notificationVisibilityProvider, NotifPipeline notifPipeline, NotifCollection notifCollection, MediaDataManager mediaDataManager, DumpManager dumpManager, Executor executor, Handler handler) {
        return new NotificationMediaManager(context, notificationVisibilityProvider, notifPipeline, notifCollection, mediaDataManager, dumpManager, executor, handler);
    }

    static ShadeSurface provideShadeSurface(Provider provider, Provider provider2) {
        return (ShadeSurface) provider2.get();
    }

    static SmartReplyController provideSmartReplyController(DumpManager dumpManager, NotificationVisibilityProvider notificationVisibilityProvider, IStatusBarService iStatusBarService, NotificationClickNotifier notificationClickNotifier) {
        SmartReplyController smartReplyController = new SmartReplyController();
        smartReplyController.mSendingKeys = new ArraySet();
        smartReplyController.mBarService = iStatusBarService;
        smartReplyController.mVisibilityProvider = notificationVisibilityProvider;
        smartReplyController.mClickNotifier = notificationClickNotifier;
        dumpManager.registerDumpable(smartReplyController);
        VarHandle.storeStoreFence();
        return smartReplyController;
    }
}
