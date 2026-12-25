package com.android.systemui.statusbar;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.IndentingPrintWriter;
import android.util.Pair;
import android.view.MotionEvent;
import android.widget.RemoteViews;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.notification.RemoteInputControllerLogger;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.RemoteInputEntryAdapter;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.stack.shared.NotificationLocationHelperKt;
import com.android.systemui.statusbar.policy.RemoteInputUriController;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationRemoteInputManager implements CoreStartable {
    public static final boolean ENABLE_REMOTE_INPUT = SystemProperties.getBoolean("debug.enable_remote_input", true);
    public static final boolean FORCE_REMOTE_INPUT_HISTORY = SystemProperties.getBoolean("debug.force_remoteinput_history", true);
    public final IStatusBarService mBarService;
    public Callback mCallback;
    public final NotificationClickNotifier mClickNotifier;
    public final List mControllerCallbacks = new ArrayList();
    public final NotificationRemoteInputManagerEx mEx;
    public final AnonymousClass1 mInteractionHandler;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardManager mKeyguardManager;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final ActionClickLogger mLogger;
    public final PowerInteractor mPowerInteractor;
    public RemoteInputController mRemoteInputController;
    public final RemoteInputControllerLogger mRemoteInputControllerLogger;
    public RemoteInputListener mRemoteInputListener;
    public final RemoteInputUriController mRemoteInputUriController;
    public final ShadeInteractor mShadeInteractor;
    public final SmartReplyController mSmartReplyController;
    public final StatusBarStateController mStatusBarStateController;
    public final UserManager mUserManager;
    public final NotificationVisibilityProvider mVisibilityProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationRemoteInputManager$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements RemoteViews.InteractionHandler {
        public /* synthetic */ NotificationRemoteInputManager this$0;

        /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean onInteraction(android.view.View r20, android.app.PendingIntent r21, android.widget.RemoteViews.RemoteResponse r22) {
            /*
                Method dump skipped, instructions count: 403
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.NotificationRemoteInputManager.AnonymousClass1.onInteraction(android.view.View, android.app.PendingIntent, android.widget.RemoteViews$RemoteResponse):boolean");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.NotificationRemoteInputManager$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements RemoteInputController.Callback {
        public /* synthetic */ NotificationRemoteInputManager this$0;

        @Override // com.android.systemui.statusbar.RemoteInputController.Callback
        public final void onRemoteInputSent(NotificationEntry notificationEntry) {
            NotificationRemoteInputManager notificationRemoteInputManager = this.this$0;
            RemoteInputListener remoteInputListener = notificationRemoteInputManager.mRemoteInputListener;
            if (remoteInputListener != null) {
                remoteInputListener.onRemoteInputSent(notificationEntry);
            }
            try {
                notificationRemoteInputManager.mBarService.onNotificationDirectReplied(notificationEntry.getSbn().getKey());
                NotificationEntry.EditedSuggestionInfo editedSuggestionInfo = notificationEntry.editedSuggestionInfo;
                if (editedSuggestionInfo != null) {
                    boolean z = !TextUtils.equals(notificationEntry.remoteInputText, editedSuggestionInfo.originalText);
                    IStatusBarService iStatusBarService = notificationRemoteInputManager.mBarService;
                    String key = notificationEntry.getSbn().getKey();
                    NotificationEntry.EditedSuggestionInfo editedSuggestionInfo2 = notificationEntry.editedSuggestionInfo;
                    iStatusBarService.onNotificationSmartReplySent(key, editedSuggestionInfo2.index, editedSuggestionInfo2.originalText, NotificationLocationHelperKt.getNotificationLocation(notificationEntry).toMetricsEventEnum(), z);
                }
            } catch (RemoteException unused) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface BouncerChecker {
        boolean showBouncerIfNecessary();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface RemoteInputListener {
        void onRemoteInputSent(NotificationEntry notificationEntry);

        void releaseNotificationIfKeptForRemoteInputHistory(String str);

        void setRemoteInputController(RemoteInputController remoteInputController);
    }

    public NotificationRemoteInputManager(Context context, NotificationLockscreenUserManager notificationLockscreenUserManager, SmartReplyController smartReplyController, NotificationVisibilityProvider notificationVisibilityProvider, PowerInteractor powerInteractor, StatusBarStateController statusBarStateController, RemoteInputUriController remoteInputUriController, RemoteInputControllerLogger remoteInputControllerLogger, NotificationClickNotifier notificationClickNotifier, ActionClickLogger actionClickLogger, JavaAdapter javaAdapter, ShadeInteractor shadeInteractor) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInteractionHandler = anonymousClass1;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mSmartReplyController = smartReplyController;
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mPowerInteractor = powerInteractor;
        this.mLogger = actionClickLogger;
        this.mJavaAdapter = javaAdapter;
        this.mShadeInteractor = shadeInteractor;
        this.mBarService = IStatusBarService.Stub.asInterface(ServiceManager.getService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR));
        this.mUserManager = (UserManager) context.getSystemService("user");
        this.mKeyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        this.mStatusBarStateController = statusBarStateController;
        this.mRemoteInputUriController = remoteInputUriController;
        this.mRemoteInputControllerLogger = remoteInputControllerLogger;
        this.mClickNotifier = notificationClickNotifier;
        this.mEx = (NotificationRemoteInputManagerEx) DependencyEx.sDependency.getDependency(NotificationRemoteInputManagerEx.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean activateRemoteInput(android.view.View r10, android.app.RemoteInput[] r11, android.app.RemoteInput r12, android.app.PendingIntent r13, com.android.systemui.statusbar.notification.collection.NotificationEntry.EditedSuggestionInfo r14) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.NotificationRemoteInputManager.activateRemoteInput(android.view.View, android.app.RemoteInput[], android.app.RemoteInput, android.app.PendingIntent, com.android.systemui.statusbar.notification.collection.NotificationEntry$EditedSuggestionInfo):boolean");
    }

    public final void checkRemoteInputOutside(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 4 && motionEvent.getX() == 0.0f && motionEvent.getY() == 0.0f && isRemoteInputActive()) {
            closeRemoteInputs();
        }
    }

    public final void closeRemoteInputs() {
        RemoteInputController remoteInputController = this.mRemoteInputController;
        if (remoteInputController == null || remoteInputController.mOpen.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(remoteInputController.mOpen.size());
        for (int size = remoteInputController.mOpen.size() - 1; size >= 0; size--) {
            RemoteInputEntryAdapter remoteInputEntryAdapter = (RemoteInputEntryAdapter) ((WeakReference) ((Pair) remoteInputController.mOpen.get(size)).first).get();
            if (remoteInputEntryAdapter != null && remoteInputEntryAdapter.getRowExists()) {
                arrayList.add(remoteInputEntryAdapter);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            RemoteInputEntryAdapter remoteInputEntryAdapter2 = (RemoteInputEntryAdapter) arrayList.get(size2);
            if (remoteInputEntryAdapter2.getRowExists()) {
                remoteInputEntryAdapter2.closeRemoteInput();
            }
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        if (this.mRemoteInputController != null) {
            printWriterAsIndenting.println("mRemoteInputController: " + this.mRemoteInputController);
            printWriterAsIndenting.increaseIndent();
            RemoteInputController remoteInputController = this.mRemoteInputController;
            remoteInputController.getClass();
            printWriterAsIndenting.print("mLastAppliedRemoteInputActive: ");
            printWriterAsIndenting.println(remoteInputController.mLastAppliedRemoteInputActive);
            printWriterAsIndenting.print("isRemoteInputActive: ");
            printWriterAsIndenting.println(remoteInputController.isRemoteInputActive$2());
            printWriterAsIndenting.println("mOpen: " + remoteInputController.mOpen.size());
            RemoteInputController$$ExternalSyntheticLambda0 remoteInputController$$ExternalSyntheticLambda0 = new RemoteInputController$$ExternalSyntheticLambda0(0);
            remoteInputController$$ExternalSyntheticLambda0.f$0 = remoteInputController;
            remoteInputController$$ExternalSyntheticLambda0.f$1 = printWriterAsIndenting;
            VarHandle.storeStoreFence();
            DumpUtilsKt.withIncreasedIndent((IndentingPrintWriter) printWriterAsIndenting, (Runnable) remoteInputController$$ExternalSyntheticLambda0);
            printWriterAsIndenting.println("mSpinning: " + remoteInputController.mSpinning.size());
            RemoteInputController$$ExternalSyntheticLambda0 remoteInputController$$ExternalSyntheticLambda02 = new RemoteInputController$$ExternalSyntheticLambda0(1);
            remoteInputController$$ExternalSyntheticLambda02.f$0 = remoteInputController;
            remoteInputController$$ExternalSyntheticLambda02.f$1 = printWriterAsIndenting;
            VarHandle.storeStoreFence();
            DumpUtilsKt.withIncreasedIndent((IndentingPrintWriter) printWriterAsIndenting, (Runnable) remoteInputController$$ExternalSyntheticLambda02);
            printWriterAsIndenting.println(remoteInputController.mSpinning);
            printWriterAsIndenting.print("mDelegate: ");
            printWriterAsIndenting.println(remoteInputController.mDelegate);
            printWriterAsIndenting.decreaseIndent();
        }
        RemoteInputListener remoteInputListener = this.mRemoteInputListener;
        if (remoteInputListener instanceof Dumpable) {
            printWriterAsIndenting.println("mRemoteInputListener: ".concat(remoteInputListener.getClass().getSimpleName()));
            printWriterAsIndenting.increaseIndent();
            ((Dumpable) this.mRemoteInputListener).dump(printWriterAsIndenting, strArr);
            printWriterAsIndenting.decreaseIndent();
        }
    }

    public RemoteViews.InteractionHandler getRemoteViewsOnClickHandler() {
        return this.mInteractionHandler;
    }

    public final boolean isRemoteInputActive() {
        RemoteInputController remoteInputController = this.mRemoteInputController;
        return remoteInputController != null && remoteInputController.isRemoteInputActive$2();
    }

    public void setRemoteInputListener(RemoteInputListener remoteInputListener) {
        if (this.mRemoteInputListener != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("mRemoteInputListener is already set");
            return;
        }
        this.mRemoteInputListener = remoteInputListener;
        RemoteInputController remoteInputController = this.mRemoteInputController;
        if (remoteInputController != null) {
            remoteInputListener.setRemoteInputController(remoteInputController);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        StateFlow stateFlowIsAnyExpanded = this.mShadeInteractor.isAnyExpanded();
        NotificationRemoteInputManager$$ExternalSyntheticLambda1 notificationRemoteInputManager$$ExternalSyntheticLambda1 = new NotificationRemoteInputManager$$ExternalSyntheticLambda1();
        notificationRemoteInputManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.alwaysCollectFlow(stateFlowIsAnyExpanded, notificationRemoteInputManager$$ExternalSyntheticLambda1);
    }
}
