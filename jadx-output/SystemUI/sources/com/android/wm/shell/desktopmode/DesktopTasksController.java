package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.AppCompatTaskInfo;
import android.app.AppOpsManager;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.TaskInfo;
import android.app.WindowConfiguration;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.Display;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.widget.Toast;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.DisplayAreaInfo;
import android.window.RemoteTransition;
import android.window.TaskSnapshotManager;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.util.LatencyTracker;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.common.transition.TransitionStateHolder;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.api.IDesktopMode;
import com.android.wm.shell.desktopmode.clientfullscreenrequest.DesktopFullscreenRequestHandler;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopDisplay;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer;
import com.android.wm.shell.desktopmode.data.TopTransparentFullscreenTaskData;
import com.android.wm.shell.desktopmode.data.persistence.DesktopTaskTilingState;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityUtils;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DeskTransition;
import com.android.wm.shell.desktopmode.multidesks.DesksController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.OnDeskRemovedListener;
import com.android.wm.shell.desktopmode.multidesks.PreserveDisplayRequestHandler;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.recents.RecentsTransitionStateListener;
import com.android.wm.shell.shared.ShellSharedConstants;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.annotations.ShellDesktopThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.annotations.ShellMainThreadImmediate;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopTaskToFrontReason;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.OverviewVisibilityChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.OneShotRemoteHandler;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.MoveToDesktopAnimator;
import com.android.wm.shell.windowdecor.OnTaskRepositionAnimationListener;
import com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import kotlin.Deprecated;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.jvm.optionals.OptionalsKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopTasksController implements RemoteCallable<DesktopTasksController>, DragAndDropController.DragAndDropListener, UserChangeListener {
    private static final String TAG = "DesktopTasksController";
    private final Optional<BubbleController> bubbleController;
    private final Context context;
    private final DeskDeactivationFromOverviewScheduler deskDeactivationFromOverviewScheduler;
    private final DeskSwitchTransitionHandler deskSwitchTransitionHandler;
    private final DesksController desksController;
    private final DesksOrganizer desksOrganizer;
    private final DesksTransitionObserver desksTransitionObserver;
    private final DesktopAnimationConfiguration desktopAnimationConfiguration;
    private final DesktopConfig desktopConfig;
    private final ShellExecutor desktopExecutor;
    private final DesktopFullscreenRequestHandler desktopFullscreenRequestHandler;
    private final DesktopImmersiveController desktopImmersiveController;
    private final DesktopMixedTransitionHandler desktopMixedTransitionHandler;
    private final DesktopModeCompatPolicy desktopModeCompatPolicy;
    private final DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler;
    private final DesktopModeEventLogger desktopModeEventLogger;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final DesktopRemoteListener desktopRemoteListener;
    private final DesktopScrimController desktopScrimController;
    private final ShellDesktopState desktopState;
    private final Optional<DesktopTasksLimiter> desktopTasksLimiter;
    private final DesktopTasksTransitionObserver desktopTasksTransitionObserver;
    private final DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    private final DesktopWallpaperActivityUtils desktopWallpaperActivityUtils;
    private final DisplayController displayController;
    private final DragAndDropController dragAndDropController;
    private Binder dragAndDropFullscreenCookie;
    private final DesktopTasksController$dragToDesktopStateListener$1 dragToDesktopStateListener;
    private final DragToDesktopTransitionHandler dragToDesktopTransitionHandler;
    private final EnterDesktopTaskTransitionHandler enterDesktopTaskTransitionHandler;
    private final ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandler;
    private final FocusTransitionObserver focusTransitionObserver;
    public FreeformTaskTransitionStarter freeformTaskTransitionStarter;
    private final Handler handler;
    private final HomeIntentProvider homeIntentProvider;
    private final InteractionJankMonitor interactionJankMonitor;
    private final KeyguardManager keyguardManager;
    private final LatencyTracker latencyTracker;
    private final LauncherApps launcherApps;
    private final DesktopTasksController$launcherAppsCallback$1 launcherAppsCallback;
    private final LockTaskChangeListener lockTaskChangeListener;
    private final Function0 mOnAnimationFinishedCallback;
    private PipScheduler mPipScheduler;
    private final ShellExecutor mainExecutor;
    private final CoroutineScope mainScope;
    private final CoroutineScope mainScopeImmediate;
    private final DesktopModeMoveToDisplayTransitionHandler moveToDisplayTransitionHandler;
    private final MultiInstanceHelper multiInstanceHelper;
    private OnDeskRemovedListener onDeskRemovedListener;
    private final OverviewToDesktopTransitionObserver overviewToDesktopTransitionObserver;
    private final Optional<PipTransitionState> pipTransitionState;
    private PreserveDisplayRequestHandler preserveDisplayRequestHandler;
    private final RecentTasksController recentTasksController;
    private final RecentsTransitionHandler recentsTransitionHandler;
    private int recentsTransitionState;
    private final ReturnToDragStartAnimator returnToDragStartAnimator;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final ShellCommandHandler shellCommandHandler;
    private final ShellController shellController;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final SnapController snapController;
    private SplitScreenController splitScreenController;
    private final SyncTransactionQueue syncQueue;
    private final TaskSnapshotManager taskSnapshotManager;
    private final ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler;
    private final TransactionPool transactionPool;
    private final TransitionStateHolder transitionStateHolder;
    private final Transitions transitions;
    private final UserProfileContexts userProfileContexts;
    private final DesktopUserRepositories userRepositories;
    private DesktopModeVisualIndicator visualIndicator;
    private final VisualIndicatorUpdateScheduler visualIndicatorUpdateScheduler;
    private final DesktopTasksController$wallpaperTouchReceiver$1 wallpaperTouchReceiver = new BroadcastReceiver() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$wallpaperTouchReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra;
            if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, DesktopWallpaperActivity.ACTION_WALLPAPER_TOUCH) || (intExtra = intent.getIntExtra(DesktopWallpaperActivity.WALLPAPER_TOUCH_EXTRA_DISPLAY_ID, -1)) == -1) {
                return;
            }
            this.this$0.onWallpaperTouch(intExtra);
        }
    };
    private final WindowDragTransitionHandler windowDragTransitionHandler;
    public static final Companion Companion = new Companion(null);
    private static final long APP_HANDLE_DRAG_CUJ_TIMEOUT_MS = 10000;
    public static final IBinder SYNTHETIC_TRANSITION = new Binder();
    private static final DesktopExperienceFlags.DesktopExperienceFlag enableAltTabKqsFlatenning = new DesktopExperienceFlags.DesktopExperienceFlag(new BooleanSupplier() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$Companion$enableAltTabKqsFlatenning$1
        @Override // java.util.function.BooleanSupplier
        public final boolean getAsBoolean() {
            return true;
        }
    }, true, "com.android.launcher3.enable_alt_tab_kqs_flatenning");

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class CloseTaskResult {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CloseTaskResult[] $VALUES;
        public static final CloseTaskResult NOT_CLOSED_TASK_LOCKED = new CloseTaskResult("NOT_CLOSED_TASK_LOCKED", 0);
        public static final CloseTaskResult NOT_CLOESD_MINIMIZED = new CloseTaskResult("NOT_CLOESD_MINIMIZED", 1);
        public static final CloseTaskResult NOT_CLOSED_DIVIDER_FLINGING = new CloseTaskResult("NOT_CLOSED_DIVIDER_FLINGING", 2);
        public static final CloseTaskResult NOT_CLOSED_NO_OTHER_TASK = new CloseTaskResult("NOT_CLOSED_NO_OTHER_TASK", 3);
        public static final CloseTaskResult NOT_CLOSED_UNKNOWN_TASK = new CloseTaskResult("NOT_CLOSED_UNKNOWN_TASK", 4);
        public static final CloseTaskResult CLOSE_REQUESTED_SPLIT_SCREEN = new CloseTaskResult("CLOSE_REQUESTED_SPLIT_SCREEN", 5);
        public static final CloseTaskResult CLOSED_FULLSCREEN = new CloseTaskResult("CLOSED_FULLSCREEN", 6);
        public static final CloseTaskResult CLOSED_DESKTOP = new CloseTaskResult("CLOSED_DESKTOP", 7);

        private static final /* synthetic */ CloseTaskResult[] $values() {
            return new CloseTaskResult[]{NOT_CLOSED_TASK_LOCKED, NOT_CLOESD_MINIMIZED, NOT_CLOSED_DIVIDER_FLINGING, NOT_CLOSED_NO_OTHER_TASK, NOT_CLOSED_UNKNOWN_TASK, CLOSE_REQUESTED_SPLIT_SCREEN, CLOSED_FULLSCREEN, CLOSED_DESKTOP};
        }

        static {
            CloseTaskResult[] closeTaskResultArr$values = $values();
            $VALUES = closeTaskResultArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(closeTaskResultArr$values);
        }

        private CloseTaskResult(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static CloseTaskResult valueOf(String str) {
            return (CloseTaskResult) Enum.valueOf(CloseTaskResult.class, str);
        }

        public static CloseTaskResult[] values() {
            return (CloseTaskResult[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class DeskDeactivationFromOverviewScheduler {
        private final DesktopTasksController controller;
        private final DisplayController displayController;
        private final Map<Integer, List<Request>> displayIdToScheduledDeactivations = new LinkedHashMap();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Request {
            private final int deskId;
            private final int userId;

            public Request(int i, int i2) {
                this.deskId = i;
                this.userId = i2;
            }

            public static /* synthetic */ Request copy$default(Request request, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = request.deskId;
                }
                if ((i3 & 2) != 0) {
                    i2 = request.userId;
                }
                return request.copy(i, i2);
            }

            public final int component1() {
                return this.deskId;
            }

            public final int component2() {
                return this.userId;
            }

            public final Request copy(int i, int i2) {
                return new Request(i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Request)) {
                    return false;
                }
                Request request = (Request) obj;
                return this.deskId == request.deskId && this.userId == request.userId;
            }

            public final int getDeskId() {
                return this.deskId;
            }

            public final int getUserId() {
                return this.userId;
            }

            public int hashCode() {
                return Integer.hashCode(this.userId) + (Integer.hashCode(this.deskId) * 31);
            }

            public String toString() {
                return MutableVectorKt$$ExternalSyntheticOutline0.m("Request(deskId=", this.deskId, this.userId, ", userId=", ")");
            }
        }

        public DeskDeactivationFromOverviewScheduler(ShellController shellController, DesktopTasksController desktopTasksController, DisplayController displayController) {
            this.controller = desktopTasksController;
            this.displayController = displayController;
            shellController.addOverviewVisibilityChangeListener(new OverviewVisibilityChangeListener() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.DeskDeactivationFromOverviewScheduler.1
                @Override // com.android.wm.shell.sysui.OverviewVisibilityChangeListener
                public void onOverviewHidden(int i) {
                    Display display = DeskDeactivationFromOverviewScheduler.this.displayController.getDisplay(i);
                    DeskDeactivationFromOverviewScheduler deskDeactivationFromOverviewScheduler = DeskDeactivationFromOverviewScheduler.this;
                    if (display == null) {
                        deskDeactivationFromOverviewScheduler.logI("onOverviewHidden: deactivation request for displayId=%dignored because display does not exist", Integer.valueOf(i));
                        List list = (List) DeskDeactivationFromOverviewScheduler.this.displayIdToScheduledDeactivations.get(Integer.valueOf(i));
                        if (list != null) {
                            list.clear();
                            return;
                        }
                        return;
                    }
                    List<Request> list2 = (List) deskDeactivationFromOverviewScheduler.displayIdToScheduledDeactivations.get(Integer.valueOf(i));
                    if (list2 != null) {
                        DeskDeactivationFromOverviewScheduler deskDeactivationFromOverviewScheduler2 = DeskDeactivationFromOverviewScheduler.this;
                        for (Request request : list2) {
                            deskDeactivationFromOverviewScheduler2.logV("onOverviewHidden: deactivating desk request=%s", request);
                            deskDeactivationFromOverviewScheduler2.controller.deactivateDesk(request.getDeskId(), request.getUserId(), true, DesktopModeEventLogger.Companion.ExitReason.RETURN_HOME_OR_OVERVIEW);
                        }
                    }
                    List list3 = (List) DeskDeactivationFromOverviewScheduler.this.displayIdToScheduledDeactivations.get(Integer.valueOf(i));
                    if (list3 != null) {
                        list3.clear();
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logI(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, DesktopTasksController.TAG, objArr);
            ProtoLog.i(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logV(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, DesktopTasksController.TAG, objArr);
            ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        public final void cancel(final int i, int i2, final int i3) {
            List<Request> list = this.displayIdToScheduledDeactivations.get(Integer.valueOf(i2));
            if (list != null) {
                list.removeIf(new Predicate() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$DeskDeactivationFromOverviewScheduler$cancel$1
                    @Override // java.util.function.Predicate
                    public final boolean test(DesktopTasksController.DeskDeactivationFromOverviewScheduler.Request request) {
                        return request.getDeskId() == i && request.getUserId() == i3;
                    }
                });
            }
        }

        public final void schedule(int i, int i2, int i3) {
            if (!this.displayIdToScheduledDeactivations.containsKey(Integer.valueOf(i2))) {
                this.displayIdToScheduledDeactivations.put(Integer.valueOf(i2), new ArrayList());
            }
            List<Request> list = this.displayIdToScheduledDeactivations.get(Integer.valueOf(i2));
            if (list != null) {
                list.add(new Request(i, i3));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class EntriesMappings {
        public static final /* synthetic */ EnumEntries entries$0 = EnumEntriesKt.enumEntries((Enum[]) DesktopExperienceFlags.values());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class IDesktopModeImpl extends IDesktopMode.Stub implements ExternalInterfaceBinder {
        private DesktopTasksController controller;
        private final DesktopRemoteListener desktopRemoteListener;
        private SingleInstanceRemoteListener<DesktopTasksController, IDesktopTaskListener> remoteListener;
        private ShellController shellController;
        private TransitionStateHolder transitionStateHolder;

        public IDesktopModeImpl(ShellController shellController, TransitionStateHolder transitionStateHolder, DesktopTasksController desktopTasksController, DesktopRemoteListener desktopRemoteListener) {
            this.shellController = shellController;
            this.transitionStateHolder = transitionStateHolder;
            this.controller = desktopTasksController;
            this.desktopRemoteListener = desktopRemoteListener;
            this.remoteListener = new SingleInstanceRemoteListener<>(desktopTasksController, new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.IDesktopModeImpl.1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController2) {
                    IDesktopModeImpl iDesktopModeImpl = IDesktopModeImpl.this;
                    desktopTasksController2.getClass();
                    iDesktopModeImpl.syncInitialState(desktopTasksController2);
                    iDesktopModeImpl.registerListeners(desktopTasksController2);
                }
            }, new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.IDesktopModeImpl.2
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController2) {
                    IDesktopModeImpl iDesktopModeImpl = IDesktopModeImpl.this;
                    desktopTasksController2.getClass();
                    iDesktopModeImpl.unregisterListeners(desktopTasksController2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void registerListeners(DesktopTasksController desktopTasksController) {
            DesktopRemoteListener desktopRemoteListener = this.desktopRemoteListener;
            SingleInstanceRemoteListener<DesktopTasksController, IDesktopTaskListener> singleInstanceRemoteListener = this.remoteListener;
            if (singleInstanceRemoteListener == null) {
                singleInstanceRemoteListener = null;
            }
            desktopRemoteListener.register(singleInstanceRemoteListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void syncInitialState(final DesktopTasksController desktopTasksController) {
            SingleInstanceRemoteListener<DesktopTasksController, IDesktopTaskListener> singleInstanceRemoteListener = this.remoteListener;
            if (singleInstanceRemoteListener == null) {
                singleInstanceRemoteListener = null;
            }
            singleInstanceRemoteListener.call(new SingleInstanceRemoteListener.RemoteCall() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$syncInitialState$1
                @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
                public final void accept(IDesktopTaskListener iDesktopTaskListener) {
                    iDesktopTaskListener.onListenerConnected(desktopTasksController.userRepositories.getCurrent().getDeskDisplayStateForRemote(), DesktopTasksController.canCreateDesks$default(desktopTasksController, 0, 1, null));
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void unregisterListeners(DesktopTasksController desktopTasksController) {
            this.desktopRemoteListener.unregister();
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void activateDesk(final int i, final RemoteTransition remoteTransition, final int i2, final DesktopModeTransitionSource desktopModeTransitionSource) {
            executeRemoteCallWithTaskPermission(this.controller, "activateDesk", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$activateDesk$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    int i3 = i;
                    RemoteTransition remoteTransition2 = remoteTransition;
                    int i4 = i2;
                    DesktopTasksController.activateDesk$default(desktopTasksController, i3, 0, remoteTransition2, i4 != -1 ? Integer.valueOf(i4) : null, DesktopModeEventLogger.Companion.getEnterReason(desktopModeTransitionSource), 2, null);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void createDesk(final int i) {
            executeRemoteCallWithTaskPermission(this.controller, "createDesk", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$createDesk$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    DesktopTasksController.createDesk$default(desktopTasksController, i, 0, false, false, null, null, 62, null);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void hideStashedDesktopApps(int i) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: hideStashedDesktopApps is deprecated", new Object[0]);
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            SingleInstanceRemoteListener<DesktopTasksController, IDesktopTaskListener> singleInstanceRemoteListener = this.remoteListener;
            if (singleInstanceRemoteListener == null) {
                singleInstanceRemoteListener = null;
            }
            singleInstanceRemoteListener.unregister();
            this.controller = null;
            this.shellController = null;
            this.transitionStateHolder = null;
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void minimizeDesktopApp(final int i) {
            executeRemoteCallWithTaskPermission(this.controller, "minimizeDesktopApp", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$minimizeDesktopApp$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    ActivityManager.RunningTaskInfo runningTaskInfo = desktopTasksController.shellTaskOrganizer.getRunningTaskInfo(i);
                    if (runningTaskInfo != null) {
                        desktopTasksController.minimizeTask(runningTaskInfo, DesktopModeEventLogger.Companion.MinimizeReason.TASKBAR_ICON_TAP);
                    }
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void moveToDesktop(final int i, final DesktopModeTransitionSource desktopModeTransitionSource, final RemoteTransition remoteTransition, final IMoveToDesktopCallback iMoveToDesktopCallback) {
            executeRemoteCallWithTaskPermission(this.controller, "moveTaskToDesktop", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$moveToDesktop$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    DesktopTasksController.moveTaskToDefaultDeskAndActivate$default(desktopTasksController, i, null, desktopModeTransitionSource, remoteTransition, iMoveToDesktopCallback, null, 34, null);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void moveToExternalDisplay(final int i, final DesktopModeTransitionSource desktopModeTransitionSource) {
            executeRemoteCallWithTaskPermission(this.controller, "moveTaskToExternalDisplay", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$moveToExternalDisplay$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    DesktopTasksController.moveToNextDisplay$default(desktopTasksController, i, DesktopModeEventLogger.Companion.getEnterReason(desktopModeTransitionSource), null, 4, null);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void moveToFullscreen(final int i, final DesktopModeTransitionSource desktopModeTransitionSource, final RemoteTransition remoteTransition) {
            executeRemoteCallWithTaskPermission(this.controller, "moveToFullscreen", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$moveToFullscreen$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    desktopTasksController.moveToFullscreen(i, desktopModeTransitionSource, remoteTransition);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void onDesktopSplitSelectChoice(final ActivityManager.RunningTaskInfo runningTaskInfo) {
            executeRemoteCallWithTaskPermission(this.controller, "onDesktopSplitSelectChoice", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$onDesktopSplitSelectChoice$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    desktopTasksController.onDesktopSplitSelectChoice(runningTaskInfo);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void onSplitSelectAnimationStarted(final int i) {
            executeRemoteCallWithTaskPermission(this.controller, "onSplitSelectAnimationStarted", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$onSplitSelectAnimationStarted$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    desktopTasksController.onSplitSelectAnimationStarted(i);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void removeAllDesks(final DesktopModeTransitionSource desktopModeTransitionSource) {
            executeRemoteCallWithTaskPermission(this.controller, "removeAllDesks", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$removeAllDesks$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    DesktopTasksController.removeAllDesks$default(desktopTasksController, 0, DesktopModeEventLogger.Companion.getExitReason(desktopModeTransitionSource), false, true, 1, null);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void removeDefaultDeskInDisplay(final int i, final DesktopModeTransitionSource desktopModeTransitionSource) {
            executeRemoteCallWithTaskPermission(this.controller, "removeDefaultDeskInDisplay", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$removeDefaultDeskInDisplay$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    DesktopTasksController.removeDefaultDeskInDisplay$default(desktopTasksController, i, 0, DesktopModeEventLogger.Companion.getExitReason(desktopModeTransitionSource), 2, null);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void removeDesk(final int i, final DesktopModeTransitionSource desktopModeTransitionSource) {
            executeRemoteCallWithTaskPermission(this.controller, "removeDesk", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$removeDesk$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    DesktopTasksController.removeDesk$default(desktopTasksController, i, 0, DesktopModeEventLogger.Companion.getExitReason(desktopModeTransitionSource), false, true, false, 34, null);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void setTaskListener(final IDesktopTaskListener iDesktopTaskListener) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: set task listener=%s", new Object[]{iDesktopTaskListener});
            executeRemoteCallWithTaskPermission(this.controller, "setTaskListener", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$setTaskListener$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    IDesktopTaskListener iDesktopTaskListener2 = iDesktopTaskListener;
                    SingleInstanceRemoteListener singleInstanceRemoteListener = this.remoteListener;
                    if (iDesktopTaskListener2 != null) {
                        (singleInstanceRemoteListener != null ? singleInstanceRemoteListener : null).register(iDesktopTaskListener2);
                    } else {
                        (singleInstanceRemoteListener != null ? singleInstanceRemoteListener : null).unregister();
                    }
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void showDesktopApp(final int i, final RemoteTransition remoteTransition, final DesktopTaskToFrontReason desktopTaskToFrontReason) {
            executeRemoteCallWithTaskPermission(this.controller, "showDesktopApp", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$showDesktopApp$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    DesktopTasksController.moveTaskToFront$default(desktopTasksController, i, 0, remoteTransition, DesktopTasksController.Companion.toUnminimizeReason(desktopTaskToFrontReason), 2, null);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void showDesktopApps(final int i, final RemoteTransition remoteTransition, final int i2, final DesktopModeTransitionSource desktopModeTransitionSource) {
            executeRemoteCallWithTaskPermission(this.controller, "showDesktopApps", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$showDesktopApps$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    int i3 = i;
                    RemoteTransition remoteTransition2 = remoteTransition;
                    int i4 = i2;
                    DesktopTasksController.showDesktopApps$default(desktopTasksController, i3, 0, remoteTransition2, i4 != -1 ? Integer.valueOf(i4) : null, desktopModeTransitionSource, 2, null);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void startLaunchIntentTransition(final PendingIntent pendingIntent, final Bundle bundle, final int i) {
            executeRemoteCallWithTaskPermission(this.controller, "startLaunchIntentTransition", new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$startLaunchIntentTransition$1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksController desktopTasksController) {
                    DesktopTasksController.startLaunchIntentTransition$default(desktopTasksController, pendingIntent, bundle, i, 0, 8, null);
                }
            });
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void stashDesktopApps(int i) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "IDesktopModeImpl: stashDesktopApps is deprecated", new Object[0]);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class SnapPosition {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SnapPosition[] $VALUES;
        public static final SnapPosition RIGHT = new SnapPosition("RIGHT", 0);
        public static final SnapPosition LEFT = new SnapPosition("LEFT", 1);

        private static final /* synthetic */ SnapPosition[] $values() {
            return new SnapPosition[]{RIGHT, LEFT};
        }

        static {
            SnapPosition[] snapPositionArr$values = $values();
            $VALUES = snapPositionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(snapPositionArr$values);
        }

        private SnapPosition(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SnapPosition valueOf(String str) {
            return (SnapPosition) Enum.valueOf(SnapPosition.class, str);
        }

        public static SnapPosition[] values() {
            return (SnapPosition[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[DesktopTaskTilingState.values().length];
            try {
                iArr[DesktopTaskTilingState.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopTaskTilingState.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SnapPosition.values().length];
            try {
                iArr2[SnapPosition.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[SnapPosition.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DesktopModeVisualIndicator.IndicatorType.values().length];
            try {
                iArr3[DesktopModeVisualIndicator.IndicatorType.TO_FULLSCREEN_INDICATOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[DesktopModeVisualIndicator.IndicatorType.TO_SPLIT_LEFT_INDICATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[DesktopModeVisualIndicator.IndicatorType.TO_SPLIT_RIGHT_INDICATOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[DesktopModeVisualIndicator.IndicatorType.NO_INDICATOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[DesktopModeVisualIndicator.IndicatorType.TO_BUBBLE_LEFT_INDICATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[DesktopModeVisualIndicator.IndicatorType.TO_BUBBLE_RIGHT_INDICATOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[DesktopModeVisualIndicator.IndicatorType.TO_DESKTOP_INDICATOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$addDeskActivationChanges$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass3 implements RunOnTransitStart {
        final /* synthetic */ RunOnTransitStart $deactivationRunnable;
        final /* synthetic */ int $deskId;
        final /* synthetic */ int $displayId;
        final /* synthetic */ DesktopModeEventLogger.Companion.EnterReason $enterReason;
        final /* synthetic */ TaskInfo $newTask;
        final /* synthetic */ Integer $newTaskIdInFront;
        final /* synthetic */ Integer $taskIdToMinimize;
        final /* synthetic */ int $userId;
        final /* synthetic */ DesktopTasksController this$0;

        public AnonymousClass3(Integer num, int i, int i2, int i3, DesktopModeEventLogger.Companion.EnterReason enterReason, DesktopTasksController desktopTasksController, Integer num2, TaskInfo taskInfo, RunOnTransitStart runOnTransitStart) {
            this.$newTaskIdInFront = num;
            this.$userId = i;
            this.$displayId = i2;
            this.$deskId = i3;
            this.$enterReason = enterReason;
            this.this$0 = desktopTasksController;
            this.$taskIdToMinimize = num2;
            this.$newTask = taskInfo;
            this.$deactivationRunnable = runOnTransitStart;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$0(DesktopTasksController desktopTasksController, int i, int i2) {
            desktopTasksController.snapController.onDeskActivated(i, i2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1(DesktopTasksController desktopTasksController, int i, int i2) {
            desktopTasksController.snapController.onDeskActivated(i, i2);
            return Unit.INSTANCE;
        }

        @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
        public final void invoke(IBinder iBinder) {
            IBinder iBinder2;
            DeskTransition activateDesk;
            Integer num = this.$newTaskIdInFront;
            int i = this.$userId;
            if (num != null) {
                int i2 = this.$displayId;
                int i3 = this.$deskId;
                int iIntValue = num.intValue();
                DesktopModeEventLogger.Companion.EnterReason enterReason = this.$enterReason;
                DesktopTasksController desktopTasksController = this.this$0;
                int i4 = this.$deskId;
                int i5 = this.$displayId;
                DesktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda0 desktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda0 = new DesktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda0(0);
                desktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda0.f$0 = desktopTasksController;
                desktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda0.f$1 = i4;
                desktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda0.f$2 = i5;
                VarHandle.storeStoreFence();
                iBinder2 = iBinder;
                activateDesk = new DeskTransition.ActivateDeskWithTask(iBinder2, i, i2, i3, iIntValue, enterReason, desktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda0);
            } else {
                iBinder2 = iBinder;
                int i6 = this.$displayId;
                int i7 = this.$deskId;
                DesktopModeEventLogger.Companion.EnterReason enterReason2 = this.$enterReason;
                DesktopTasksController desktopTasksController2 = this.this$0;
                DesktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda0 desktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda02 = new DesktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda0(1);
                desktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda02.f$0 = desktopTasksController2;
                desktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda02.f$1 = i7;
                desktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda02.f$2 = i6;
                VarHandle.storeStoreFence();
                activateDesk = new DeskTransition.ActivateDesk(iBinder2, i, i6, i7, enterReason2, desktopTasksController$addDeskActivationChanges$3$$ExternalSyntheticLambda02);
            }
            this.this$0.desksTransitionObserver.addPendingTransition(activateDesk);
            Integer num2 = this.$taskIdToMinimize;
            if (num2 != null) {
                this.this$0.addPendingMinimizeTransition(iBinder2, num2.intValue(), DesktopModeEventLogger.Companion.MinimizeReason.TASK_LIMIT);
            }
            DesktopTasksController desktopTasksController3 = this.this$0;
            int i8 = this.$deskId;
            TaskInfo taskInfo = this.$newTask;
            desktopTasksController3.addPendingTaskLimitTransition(iBinder2, i8, taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null);
            RunOnTransitStart runOnTransitStart = this.$deactivationRunnable;
            if (runOnTransitStart != null) {
                runOnTransitStart.invoke(iBinder2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$addDeskDeactivationChanges$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18171 implements RunOnTransitStart {
        final /* synthetic */ Integer $deskId;
        final /* synthetic */ int $displayId;
        final /* synthetic */ DesktopModeEventLogger.Companion.ExitReason $exitReason;
        final /* synthetic */ boolean $switchingUser;
        final /* synthetic */ int $userId;

        public C18171(int i, Integer num, int i2, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason) {
            this.$userId = i;
            this.$deskId = num;
            this.$displayId = i2;
            this.$switchingUser = z;
            this.$exitReason = exitReason;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$0(DesktopTasksController desktopTasksController, Integer num) {
            desktopTasksController.snapController.onDeskDeactivated(num.intValue());
            return Unit.INSTANCE;
        }

        @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
        public final void invoke(IBinder iBinder) {
            DesksTransitionObserver desksTransitionObserver = DesktopTasksController.this.desksTransitionObserver;
            int i = this.$userId;
            int iIntValue = this.$deskId.intValue();
            int i2 = this.$displayId;
            boolean z = this.$switchingUser;
            DesktopModeEventLogger.Companion.ExitReason exitReason = this.$exitReason;
            DesktopTasksController desktopTasksController = DesktopTasksController.this;
            Integer num = this.$deskId;
            DesktopTasksController$$ExternalSyntheticLambda0 desktopTasksController$$ExternalSyntheticLambda0 = new DesktopTasksController$$ExternalSyntheticLambda0(1);
            desktopTasksController$$ExternalSyntheticLambda0.f$0 = desktopTasksController;
            desktopTasksController$$ExternalSyntheticLambda0.f$1 = num;
            VarHandle.storeStoreFence();
            desksTransitionObserver.addPendingTransition(new DeskTransition.DeactivateDesk(iBinder, i, iIntValue, i2, z, exitReason, desktopTasksController$$ExternalSyntheticLambda0));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$addDeskRemovalChanges$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 implements RunOnTransitStart {
        final /* synthetic */ Integer $deskId;
        final /* synthetic */ int $displayId;
        final /* synthetic */ DesktopModeEventLogger.Companion.ExitReason $exitReason;
        final /* synthetic */ Set<Integer> $tasksToRemove;
        final /* synthetic */ int $userId;

        public AnonymousClass2(int i, int i2, Integer num, Set<Integer> set, DesktopModeEventLogger.Companion.ExitReason exitReason) {
            this.$userId = i;
            this.$displayId = i2;
            this.$deskId = num;
            this.$tasksToRemove = set;
            this.$exitReason = exitReason;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$0(DesktopTasksController desktopTasksController, Integer num) {
            desktopTasksController.snapController.onDeskRemoved(num.intValue());
            return Unit.INSTANCE;
        }

        @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
        public final void invoke(IBinder iBinder) {
            DesksTransitionObserver desksTransitionObserver = DesktopTasksController.this.desksTransitionObserver;
            int i = this.$userId;
            int i2 = this.$displayId;
            int iIntValue = this.$deskId.intValue();
            Set<Integer> set = this.$tasksToRemove;
            OnDeskRemovedListener onDeskRemovedListener = DesktopTasksController.this.getOnDeskRemovedListener();
            DesktopModeEventLogger.Companion.ExitReason exitReason = this.$exitReason;
            DesktopTasksController desktopTasksController = DesktopTasksController.this;
            Integer num = this.$deskId;
            DesktopTasksController$$ExternalSyntheticLambda0 desktopTasksController$$ExternalSyntheticLambda0 = new DesktopTasksController$$ExternalSyntheticLambda0(2);
            desktopTasksController$$ExternalSyntheticLambda0.f$0 = desktopTasksController;
            desktopTasksController$$ExternalSyntheticLambda0.f$1 = num;
            VarHandle.storeStoreFence();
            desksTransitionObserver.addPendingTransition(new DeskTransition.RemoveDesk(iBinder, i, i2, iIntValue, set, onDeskRemovedListener, exitReason, desktopTasksController$$ExternalSyntheticLambda0));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$handleExtendedModeDisconnect$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18251 implements RunOnTransitStart {
        final /* synthetic */ int $deskId;
        final /* synthetic */ int $disconnectedDisplayId;
        final /* synthetic */ int $userId;

        public C18251(int i, int i2, int i3) {
            this.$userId = i;
            this.$disconnectedDisplayId = i2;
            this.$deskId = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$0(DesktopTasksController desktopTasksController, int i) {
            desktopTasksController.snapController.onDeskRemoved(i);
            return Unit.INSTANCE;
        }

        @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
        public final void invoke(IBinder iBinder) {
            DesksTransitionObserver desksTransitionObserver = DesktopTasksController.this.desksTransitionObserver;
            int i = this.$userId;
            int i2 = this.$disconnectedDisplayId;
            int i3 = this.$deskId;
            Set setEmptySet = SetsKt__SetsKt.emptySet();
            OnDeskRemovedListener onDeskRemovedListener = DesktopTasksController.this.getOnDeskRemovedListener();
            DesktopModeEventLogger.Companion.ExitReason exitReason = DesktopModeEventLogger.Companion.ExitReason.DISPLAY_DISCONNECTED;
            DesktopTasksController desktopTasksController = DesktopTasksController.this;
            int i4 = this.$deskId;
            DesktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0 desktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0 = new DesktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0(0);
            desktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0.f$0 = desktopTasksController;
            desktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0.f$1 = i4;
            VarHandle.storeStoreFence();
            desksTransitionObserver.addPendingTransition(new DeskTransition.RemoveDesk(iBinder, i, i2, i3, setEmptySet, onDeskRemovedListener, exitReason, desktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$handleProjectedModeDisconnect$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18271 implements RunOnTransitStart {
        final /* synthetic */ int $deskId;
        final /* synthetic */ int $disconnectedDisplayId;
        final /* synthetic */ int $userId;

        public C18271(int i, int i2, int i3) {
            this.$userId = i;
            this.$disconnectedDisplayId = i2;
            this.$deskId = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$0(DesktopTasksController desktopTasksController, int i) {
            desktopTasksController.snapController.onDeskRemoved(i);
            return Unit.INSTANCE;
        }

        @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
        public final void invoke(IBinder iBinder) {
            DesksTransitionObserver desksTransitionObserver = DesktopTasksController.this.desksTransitionObserver;
            int i = this.$userId;
            int i2 = this.$disconnectedDisplayId;
            int i3 = this.$deskId;
            Set setEmptySet = SetsKt__SetsKt.emptySet();
            OnDeskRemovedListener onDeskRemovedListener = DesktopTasksController.this.getOnDeskRemovedListener();
            DesktopModeEventLogger.Companion.ExitReason exitReason = DesktopModeEventLogger.Companion.ExitReason.DISPLAY_DISCONNECTED;
            DesktopTasksController desktopTasksController = DesktopTasksController.this;
            int i4 = this.$deskId;
            DesktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0 desktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0 = new DesktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0(1);
            desktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0.f$0 = desktopTasksController;
            desktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0.f$1 = i4;
            VarHandle.storeStoreFence();
            desksTransitionObserver.addPendingTransition(new DeskTransition.RemoveDesk(iBinder, i, i2, i3, setEmptySet, onDeskRemovedListener, exitReason, desktopTasksController$handleExtendedModeDisconnect$1$$ExternalSyntheticLambda0));
            DesktopTasksController.this.desksTransitionObserver.addPendingTransition(new DeskTransition.RemoveDisplay(iBinder, this.$userId, this.$disconnectedDisplayId));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$moveTaskToDefaultDeskAndActivate$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18301 extends SuspendLambda implements Function2 {
        final /* synthetic */ IMoveToDesktopCallback $callback;
        final /* synthetic */ RemoteTransition $remoteTransition;
        final /* synthetic */ IBinder $targetTransition;
        final /* synthetic */ int $taskId;
        final /* synthetic */ DesktopModeTransitionSource $transitionSource;
        final /* synthetic */ WindowContainerTransaction $wct;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18301(int i, DesktopModeTransitionSource desktopModeTransitionSource, WindowContainerTransaction windowContainerTransaction, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, IBinder iBinder, Continuation continuation) {
            super(2, continuation);
            this.$taskId = i;
            this.$transitionSource = desktopModeTransitionSource;
            this.$wct = windowContainerTransaction;
            this.$remoteTransition = remoteTransition;
            this.$callback = iMoveToDesktopCallback;
            this.$targetTransition = iBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopTasksController.this.new C18301(this.$taskId, this.$transitionSource, this.$wct, this.$remoteTransition, this.$callback, this.$targetTransition, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C18301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            DesktopTasksController desktopTasksController;
            int i2;
            DesktopModeTransitionSource desktopModeTransitionSource;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            TaskInfo taskInfoFindTaskInBackground = null;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    TaskInfo runningTaskInfo = DesktopTasksController.this.shellTaskOrganizer.getRunningTaskInfo(this.$taskId);
                    if (runningTaskInfo == null) {
                        RecentTasksController recentTasksController = DesktopTasksController.this.recentTasksController;
                        if (recentTasksController != null) {
                            taskInfoFindTaskInBackground = recentTasksController.findTaskInBackground(this.$taskId);
                        }
                    } else {
                        taskInfoFindTaskInBackground = runningTaskInfo;
                    }
                    DesktopTasksController desktopTasksController2 = DesktopTasksController.this;
                    if (taskInfoFindTaskInBackground == null) {
                        desktopTasksController2.logW("moveTaskToDefaultDeskAndActivate taskId=%d not found", Boxing.boxInt(this.$taskId));
                        return Boxing.boxBoolean(false);
                    }
                    int displayIdForTaskOrDefault = desktopTasksController2.getDisplayIdForTaskOrDefault(taskInfoFindTaskInBackground);
                    i = taskInfoFindTaskInBackground.userId;
                    if (DesktopExperienceFlags.ENABLE_PROJECTED_DISPLAY_DESKTOP_MODE.isTrue() && !DesktopTasksController.this.desktopState.isDesktopModeSupportedOnDisplay(displayIdForTaskOrDefault) && (desktopModeTransitionSource = this.$transitionSource) != DesktopModeTransitionSource.ADB_COMMAND && desktopModeTransitionSource != DesktopModeTransitionSource.OVERVIEW_TASK_MENU) {
                        DesktopTasksController.this.logW("moveTaskToDefaultDeskAndActivate display=%d does not support desk", Boxing.boxInt(displayIdForTaskOrDefault));
                        return Boxing.boxBoolean(false);
                    }
                    boolean zIsTrue = DesktopExperienceFlags.ENABLE_DEFAULT_DESK_WITHOUT_WARMUP_MIGRATION.isTrue();
                    DesktopTasksController desktopTasksController3 = DesktopTasksController.this;
                    if (!zIsTrue) {
                        Integer orCreateDefaultDeskId = desktopTasksController3.getOrCreateDefaultDeskId(displayIdForTaskOrDefault, i);
                        return orCreateDefaultDeskId != null ? Boxing.boxBoolean(DesktopTasksController.this.moveTaskToDesk(this.$taskId, orCreateDefaultDeskId.intValue(), i, this.$wct, this.$transitionSource, this.$remoteTransition, this.$callback, this.$targetTransition)) : Boxing.boxBoolean(false);
                    }
                    int i4 = this.$taskId;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(taskInfoFindTaskInBackground);
                    this.L$1 = desktopTasksController3;
                    this.I$0 = displayIdForTaskOrDefault;
                    this.I$1 = i;
                    this.I$2 = i4;
                    this.label = 1;
                    obj = desktopTasksController3.getOrCreateDefaultDeskIdSuspending(displayIdForTaskOrDefault, i, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    desktopTasksController = desktopTasksController3;
                    i2 = i4;
                } else {
                    if (i3 != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i5 = this.I$2;
                    int i6 = this.I$1;
                    DesktopTasksController desktopTasksController4 = (DesktopTasksController) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    i2 = i5;
                    i = i6;
                    desktopTasksController = desktopTasksController4;
                }
                desktopTasksController.moveTaskToDesk(i2, ((Number) obj).intValue(), i, this.$wct, this.$transitionSource, this.$remoteTransition, this.$callback, this.$targetTransition);
            } catch (Throwable th) {
                DesktopTasksController.this.logE("Failed to move task to default desk: %s", th.getMessage());
            }
            return Boxing.boxBoolean(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$onWallpaperTouch$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18331 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18331(int i, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopTasksController.this.new C18331(this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C18331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActivityManager.RunningTaskInfo runningTaskInfo;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int focusedTaskIdOnDisplay = DesktopTasksController.this.focusTransitionObserver.getFocusedTaskIdOnDisplay(this.$displayId);
            if (focusedTaskIdOnDisplay != -1 && (runningTaskInfo = DesktopTasksController.this.shellTaskOrganizer.getRunningTaskInfo(focusedTaskIdOnDisplay)) != null) {
                DesktopTasksController.this.logV("onWallpaperTouch: reordering focused task to front, displayId=%d", Boxing.boxInt(this.$displayId));
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.reorder(runningTaskInfo.token, true, true);
                DesktopTasksController.this.transitions.startTransition(3, windowContainerTransaction, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.DesktopTasksController$restoreDisplay$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18351 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        final /* synthetic */ DesktopDisplay $preservedDisplay;
        final /* synthetic */ int $userId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18351(int i, DesktopDisplay desktopDisplay, int i2, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$preservedDisplay = desktopDisplay;
            this.$displayId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopTasksController.this.new C18351(this.$userId, this.$preservedDisplay, this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C18351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:29:0x0205, B:26:0x01fd], limit reached: 91 */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0156  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0208  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0224  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0232  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x023a  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0251  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x032b  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x033e  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x035f  */
        /* JADX WARN: Type inference failed for: r2v24, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v14, types: [android.app.TaskInfo] */
        /* JADX WARN: Type inference failed for: r4v18 */
        /* JADX WARN: Type inference failed for: r4v31 */
        /* JADX WARN: Type inference failed for: r6v14, types: [com.android.wm.shell.pip2.phone.PipScheduler] */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x01c4 -> B:23:0x01e1). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r37) {
            /*
                Method dump skipped, instructions count: 921
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.C18351.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [com.android.wm.shell.desktopmode.DesktopTasksController$dragToDesktopStateListener$1] */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.android.wm.shell.desktopmode.DesktopTasksController$launcherAppsCallback$1] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.android.wm.shell.desktopmode.DesktopTasksController$wallpaperTouchReceiver$1] */
    public DesktopTasksController(Context context, DesktopAnimationConfiguration desktopAnimationConfiguration, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DragAndDropController dragAndDropController, Transitions transitions, KeyguardManager keyguardManager, ReturnToDragStartAnimator returnToDragStartAnimator, DesktopMixedTransitionHandler desktopMixedTransitionHandler, EnterDesktopTaskTransitionHandler enterDesktopTaskTransitionHandler, ExitDesktopTaskTransitionHandler exitDesktopTaskTransitionHandler, DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, DragToDesktopTransitionHandler dragToDesktopTransitionHandler, DesktopImmersiveController desktopImmersiveController, DesktopFullscreenRequestHandler desktopFullscreenRequestHandler, DesktopUserRepositories desktopUserRepositories, DesktopRepositoryInitializer desktopRepositoryInitializer, RecentsTransitionHandler recentsTransitionHandler, MultiInstanceHelper multiInstanceHelper, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellDesktopThread ShellExecutor shellExecutor2, Optional<DesktopTasksLimiter> optional, RecentTasksController recentTasksController, InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler, FocusTransitionObserver focusTransitionObserver, DesktopModeEventLogger desktopModeEventLogger, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, Optional<BubbleController> optional2, OverviewToDesktopTransitionObserver overviewToDesktopTransitionObserver, DesksOrganizer desksOrganizer, DesksTransitionObserver desksTransitionObserver, UserProfileContexts userProfileContexts, DesktopModeCompatPolicy desktopModeCompatPolicy, WindowDragTransitionHandler windowDragTransitionHandler, DeskSwitchTransitionHandler deskSwitchTransitionHandler, DesktopModeMoveToDisplayTransitionHandler desktopModeMoveToDisplayTransitionHandler, HomeIntentProvider homeIntentProvider, ShellDesktopState shellDesktopState, DesktopConfig desktopConfig, VisualIndicatorUpdateScheduler visualIndicatorUpdateScheduler, TaskSnapshotManager taskSnapshotManager, TransactionPool transactionPool, Optional<PipTransitionState> optional3, LockTaskChangeListener lockTaskChangeListener, LauncherApps launcherApps, TransitionStateHolder transitionStateHolder, DesksController desksController, DesktopTasksTransitionObserver desktopTasksTransitionObserver, SnapController snapController, DesktopRemoteListener desktopRemoteListener, DesktopWallpaperActivityUtils desktopWallpaperActivityUtils) {
        this.context = context;
        this.desktopAnimationConfiguration = desktopAnimationConfiguration;
        this.shellCommandHandler = shellCommandHandler;
        this.shellController = shellController;
        this.displayController = displayController;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.syncQueue = syncTransactionQueue;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.dragAndDropController = dragAndDropController;
        this.transitions = transitions;
        this.keyguardManager = keyguardManager;
        this.returnToDragStartAnimator = returnToDragStartAnimator;
        this.desktopMixedTransitionHandler = desktopMixedTransitionHandler;
        this.enterDesktopTaskTransitionHandler = enterDesktopTaskTransitionHandler;
        this.exitDesktopTaskTransitionHandler = exitDesktopTaskTransitionHandler;
        this.desktopModeDragAndDropTransitionHandler = desktopModeDragAndDropTransitionHandler;
        this.toggleResizeDesktopTaskTransitionHandler = toggleResizeDesktopTaskTransitionHandler;
        this.dragToDesktopTransitionHandler = dragToDesktopTransitionHandler;
        this.desktopImmersiveController = desktopImmersiveController;
        this.desktopFullscreenRequestHandler = desktopFullscreenRequestHandler;
        this.userRepositories = desktopUserRepositories;
        this.recentsTransitionHandler = recentsTransitionHandler;
        this.multiInstanceHelper = multiInstanceHelper;
        this.mainExecutor = shellExecutor;
        this.mainScope = coroutineScope;
        this.mainScopeImmediate = coroutineScope2;
        this.desktopExecutor = shellExecutor2;
        this.desktopTasksLimiter = optional;
        this.recentTasksController = recentTasksController;
        this.interactionJankMonitor = interactionJankMonitor;
        this.handler = handler;
        this.focusTransitionObserver = focusTransitionObserver;
        this.desktopModeEventLogger = desktopModeEventLogger;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
        this.bubbleController = optional2;
        this.overviewToDesktopTransitionObserver = overviewToDesktopTransitionObserver;
        this.desksOrganizer = desksOrganizer;
        this.desksTransitionObserver = desksTransitionObserver;
        this.userProfileContexts = userProfileContexts;
        this.desktopModeCompatPolicy = desktopModeCompatPolicy;
        this.windowDragTransitionHandler = windowDragTransitionHandler;
        this.deskSwitchTransitionHandler = deskSwitchTransitionHandler;
        this.moveToDisplayTransitionHandler = desktopModeMoveToDisplayTransitionHandler;
        this.homeIntentProvider = homeIntentProvider;
        this.desktopState = shellDesktopState;
        this.desktopConfig = desktopConfig;
        this.visualIndicatorUpdateScheduler = visualIndicatorUpdateScheduler;
        this.taskSnapshotManager = taskSnapshotManager;
        this.transactionPool = transactionPool;
        this.pipTransitionState = optional3;
        this.lockTaskChangeListener = lockTaskChangeListener;
        this.launcherApps = launcherApps;
        this.transitionStateHolder = transitionStateHolder;
        this.desksController = desksController;
        this.desktopTasksTransitionObserver = desktopTasksTransitionObserver;
        this.snapController = snapController;
        this.desktopRemoteListener = desktopRemoteListener;
        this.desktopWallpaperActivityUtils = desktopWallpaperActivityUtils;
        this.desktopScrimController = new DesktopScrimController(desktopRemoteListener, this, shellController, rootTaskDisplayAreaOrganizer, keyguardManager, shellExecutor);
        DesktopTasksController$$ExternalSyntheticLambda3 desktopTasksController$$ExternalSyntheticLambda3 = new DesktopTasksController$$ExternalSyntheticLambda3();
        desktopTasksController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnAnimationFinishedCallback = desktopTasksController$$ExternalSyntheticLambda3;
        this.dragToDesktopStateListener = new DragToDesktopTransitionHandler.DragToDesktopStateListener() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$dragToDesktopStateListener$1
            private final void removeVisualIndicator() {
                DesktopModeVisualIndicator desktopModeVisualIndicator = this.this$0.visualIndicator;
                if (desktopModeVisualIndicator != null) {
                    final DesktopTasksController desktopTasksController = this.this$0;
                    desktopModeVisualIndicator.fadeOutIndicator(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$dragToDesktopStateListener$1$removeVisualIndicator$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            desktopTasksController.releaseVisualIndicator();
                        }
                    });
                }
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.DragToDesktopStateListener
            public void onCancelToDesktopAnimationEnd() {
                removeVisualIndicator();
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.DragToDesktopStateListener
            public void onCommitToDesktopAnimationStart() {
                removeVisualIndicator();
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.DragToDesktopStateListener
            public void onTransitionInterrupted() {
                removeVisualIndicator();
            }
        };
        this.launcherAppsCallback = new LauncherApps.Callback() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$launcherAppsCallback$1
            @Override // android.content.pm.LauncherApps.Callback
            public void onPackageAdded(String str, UserHandle userHandle) {
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackageChanged(String str, UserHandle userHandle) {
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackageRemoved(String str, UserHandle userHandle) {
                this.this$0.userRepositories.getProfile(userHandle.getIdentifier()).clearRememberedBoundsRatio(str);
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackagesAvailable(String[] strArr, UserHandle userHandle, boolean z) {
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackagesUnavailable(String[] strArr, UserHandle userHandle, boolean z) {
                if (z) {
                    return;
                }
                DesktopRepository profile = this.this$0.userRepositories.getProfile(userHandle.getIdentifier());
                for (String str : strArr) {
                    profile.clearRememberedBoundsRatio(str);
                }
            }
        };
        this.recentsTransitionState = 1;
        this.deskDeactivationFromOverviewScheduler = new DeskDeactivationFromOverviewScheduler(shellController, this, displayController);
        if (shellDesktopState.canEnterDesktopMode()) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.1
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopTasksController.this.onInit();
                }
            }, this);
        }
        this.latencyTracker = LatencyTracker.getInstance(context);
        desktopRepositoryInitializer.setDeskRootHelper(desksController);
    }

    private final void activateDefaultDeskInDisplay(int i, int i2, RemoteTransition remoteTransition, Integer num, DesktopModeTransitionSource desktopModeTransitionSource) {
        Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(i, i2);
        if (orCreateDefaultDeskId != null) {
            activateDesk(orCreateDefaultDeskId.intValue(), i2, remoteTransition, num, DesktopModeEventLogger.Companion.getEnterReason(desktopModeTransitionSource));
        }
    }

    public static /* synthetic */ void activateDefaultDeskInDisplay$default(DesktopTasksController desktopTasksController, int i, int i2, RemoteTransition remoteTransition, Integer num, DesktopModeTransitionSource desktopModeTransitionSource, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            remoteTransition = null;
        }
        if ((i3 & 8) != 0) {
            num = null;
        }
        desktopTasksController.activateDefaultDeskInDisplay(i, i2, remoteTransition, num, desktopModeTransitionSource);
    }

    public static /* synthetic */ void activateDesk$default(DesktopTasksController desktopTasksController, int i, int i2, RemoteTransition remoteTransition, Integer num, DesktopModeEventLogger.Companion.EnterReason enterReason, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        desktopTasksController.activateDesk(i, i2, (i3 & 4) != 0 ? null : remoteTransition, (i3 & 8) != 0 ? null : num, enterReason);
    }

    public static /* synthetic */ RunOnTransitStart addDeskActivationChanges$default(DesktopTasksController desktopTasksController, int i, WindowContainerTransaction windowContainerTransaction, TaskInfo taskInfo, boolean z, int i2, boolean z2, int i3, DesktopModeEventLogger.Companion.EnterReason enterReason, boolean z3, int i4, Object obj) {
        boolean z4;
        DesktopTasksController desktopTasksController2;
        int i5;
        WindowContainerTransaction windowContainerTransaction2;
        int i6;
        DesktopModeEventLogger.Companion.EnterReason enterReason2;
        if ((i4 & 4) != 0) {
            taskInfo = null;
        }
        TaskInfo taskInfo2 = taskInfo;
        boolean z5 = (i4 & 8) != 0 ? false : z;
        boolean z6 = (i4 & 32) != 0 ? false : z2;
        int displayForDesk = (i4 & 64) != 0 ? desktopTasksController.userRepositories.getProfile(i2).getDisplayForDesk(i) : i3;
        if ((i4 & 256) != 0) {
            z4 = false;
            desktopTasksController2 = desktopTasksController;
            windowContainerTransaction2 = windowContainerTransaction;
            i6 = i2;
            enterReason2 = enterReason;
            i5 = i;
        } else {
            z4 = z3;
            desktopTasksController2 = desktopTasksController;
            i5 = i;
            windowContainerTransaction2 = windowContainerTransaction;
            i6 = i2;
            enterReason2 = enterReason;
        }
        return desktopTasksController2.addDeskActivationChanges(i5, windowContainerTransaction2, taskInfo2, z5, i6, z6, displayForDesk, enterReason2, z4);
    }

    private final RunOnTransitStart addDeskActivationWithMovingTaskChanges(int i, WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, DesktopModeTransitionSource desktopModeTransitionSource) {
        RunOnTransitStart runOnTransitStartAddDeskActivationChanges$default = addDeskActivationChanges$default(this, i, windowContainerTransaction, runningTaskInfo, false, runningTaskInfo.userId, false, 0, DesktopModeEventLogger.Companion.getEnterReason(desktopModeTransitionSource), false, 360, null);
        Rect rectAddMoveToDeskTaskChanges = addMoveToDeskTaskChanges(windowContainerTransaction, runningTaskInfo, i);
        if (rectAddMoveToDeskTaskChanges != null) {
            this.desktopScrimController.updateDesktopScrimIfNeeded(this.userRepositories.getProfile(runningTaskInfo.userId).getDisplayForDesk(i), runningTaskInfo.userId, Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i), rectAddMoveToDeskTaskChanges);
        }
        return runOnTransitStartAddDeskActivationChanges$default;
    }

    private final RunOnTransitStart addDeskDeactivationChanges(WindowContainerTransaction windowContainerTransaction, Integer num, int i, int i2, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason) {
        if (num == null) {
            return null;
        }
        this.deskDeactivationFromOverviewScheduler.cancel(num.intValue(), i2, i);
        DesksOrganizer.deactivateDesk$default(this.desksOrganizer, windowContainerTransaction, num.intValue(), false, 4, null);
        return new C18171(i, num, i2, z, exitReason);
    }

    public static /* synthetic */ RunOnTransitStart addDeskDeactivationChanges$default(DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, Integer num, int i, int i2, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z = false;
        }
        return desktopTasksController.addDeskDeactivationChanges(windowContainerTransaction, num, i, i2, z, exitReason);
    }

    private final RunOnTransitStart addDeskRemovalChanges(WindowContainerTransaction windowContainerTransaction, Integer num, int i, int i2, Integer num2, DesktopModeEventLogger.Companion.ExitReason exitReason, boolean z) {
        Set set;
        if (num == null) {
            return null;
        }
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        if (z) {
            Set<Integer> activeTaskIdsInDesk = profile.getActiveTaskIdsInDesk(num.intValue());
            ArrayList arrayList = new ArrayList();
            for (Object obj : activeTaskIdsInDesk) {
                int iIntValue = ((Number) obj).intValue();
                if (num2 == null || iIntValue != num2.intValue()) {
                    arrayList.add(obj);
                }
            }
            set = CollectionsKt___CollectionsKt.toSet(arrayList);
        } else {
            set = SetsKt__SetsKt.emptySet();
        }
        Set set2 = set;
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(iIntValue2);
            if (runningTaskInfo != null) {
                windowContainerTransaction.removeTask(runningTaskInfo.token);
            } else {
                RecentTasksController recentTasksController = this.recentTasksController;
                if (recentTasksController != null) {
                    recentTasksController.removeBackgroundTask(iIntValue2);
                }
            }
        }
        this.desksOrganizer.removeDesk(windowContainerTransaction, num.intValue(), i2);
        return new AnonymousClass2(i2, i, num, set2, exitReason);
    }

    public static /* synthetic */ RunOnTransitStart addDeskRemovalChanges$default(DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, Integer num, int i, int i2, Integer num2, DesktopModeEventLogger.Companion.ExitReason exitReason, boolean z, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            num2 = null;
        }
        return desktopTasksController.addDeskRemovalChanges(windowContainerTransaction, num, i, i2, num2, exitReason, (i3 & 64) != 0 ? true : z);
    }

    private final void addLaunchHomePendingIntent(WindowContainerTransaction windowContainerTransaction, int i, int i2) {
        logV("addLaunchHomePendingIntent displayId=%d userId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        this.homeIntentProvider.addLaunchHomePendingIntent(windowContainerTransaction, i, Integer.valueOf(i2));
    }

    public static /* synthetic */ RunOnTransitStart addMoveToDisplayChanges$default(DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, DesktopModeEventLogger.Companion.EnterReason enterReason, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            rect = null;
        }
        Rect rect2 = rect;
        if ((i3 & 32) != 0) {
            i2 = 0;
        }
        return desktopTasksController.addMoveToDisplayChanges(windowContainerTransaction, runningTaskInfo, i, rect2, enterReason, i2);
    }

    public static /* synthetic */ RunOnTransitStart addMoveToFullscreenChanges$default(DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, TaskInfo taskInfo, boolean z, int i, boolean z2, DesktopModeEventLogger.Companion.ExitReason exitReason, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = taskInfo.displayId;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        boolean z3 = z2;
        if ((i2 & 32) != 0) {
            exitReason = DesktopModeEventLogger.Companion.ExitReason.FULLSCREEN_LAUNCH;
        }
        return desktopTasksController.addMoveToFullscreenChanges(windowContainerTransaction, taskInfo, z, i3, z3, exitReason);
    }

    private final void addMoveToSplitChanges(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.desktopConfig.useDesktopOverrideDensity()) {
            windowContainerTransaction.setDensityDpi(runningTaskInfo.token, getDefaultDensityDpi());
        }
    }

    private final RunOnTransitStart addOnDisplayDisconnectChanges(WindowContainerTransaction windowContainerTransaction, int i, int i2) {
        logD("addOnDisplayDisconnectChanges: disconnectedDisplayId=%d, destinationDisplayId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        final ArrayList arrayList = new ArrayList();
        PreserveDisplayRequestHandler preserveDisplayRequestHandler = this.preserveDisplayRequestHandler;
        if (preserveDisplayRequestHandler != null) {
            preserveDisplayRequestHandler.requestPreserveDisplay(i);
        }
        boolean zIsDesktopModeSupportedOnDisplay = this.desktopState.isDesktopModeSupportedOnDisplay(i2);
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i2);
        if (displayLayout == null) {
            logE("addOnDisplayDisconnectChanges: no display layout found for destinationDisplayId=%d", Integer.valueOf(i2));
        }
        this.snapController.onDisplayDisconnected(i);
        removeHomeTask(windowContainerTransaction, i);
        DesktopUserRepositories desktopUserRepositories = this.userRepositories;
        DesktopTasksController$$ExternalSyntheticLambda8 desktopTasksController$$ExternalSyntheticLambda8 = new DesktopTasksController$$ExternalSyntheticLambda8();
        desktopTasksController$$ExternalSyntheticLambda8.f$0 = i;
        desktopTasksController$$ExternalSyntheticLambda8.f$1 = zIsDesktopModeSupportedOnDisplay;
        desktopTasksController$$ExternalSyntheticLambda8.f$2 = this;
        desktopTasksController$$ExternalSyntheticLambda8.f$3 = windowContainerTransaction;
        desktopTasksController$$ExternalSyntheticLambda8.f$4 = arrayList;
        desktopTasksController$$ExternalSyntheticLambda8.f$5 = i2;
        desktopTasksController$$ExternalSyntheticLambda8.f$6 = displayLayout;
        VarHandle.storeStoreFence();
        desktopUserRepositories.forAllRepositories(desktopTasksController$$ExternalSyntheticLambda8);
        return new RunOnTransitStart() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.addOnDisplayDisconnectChanges.2
            @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
            public final void invoke(IBinder iBinder) {
                Iterator<RunOnTransitStart> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().invoke(iBinder);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addOnDisplayDisconnectChanges$lambda$9(int i, boolean z, DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, List list, int i2, DisplayLayout displayLayout, DesktopRepository desktopRepository) {
        int userId = desktopRepository.getUserId();
        List<Integer> list2 = CollectionsKt___CollectionsKt.toList(desktopRepository.getDeskIds(i));
        if (z) {
            desktopTasksController.handleExtendedModeDisconnect(desktopRepository, windowContainerTransaction, list, list2, i, i2, displayLayout, userId);
        } else {
            desktopTasksController.handleProjectedModeDisconnect(desktopRepository, windowContainerTransaction, list, list2, i, i2, userId);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPendingAppLaunchTransition(IBinder iBinder, int i, Integer num) {
        this.desktopMixedTransitionHandler.addPendingMixedTransition(new DesktopMixedTransitionHandler.PendingMixedTransition.Launch(iBinder, Integer.valueOf(i), num, null, null, 16, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPendingClientEnterFullscreenFromDesktopTransition(IBinder iBinder, int i) {
        this.desktopMixedTransitionHandler.addPendingMixedTransition(new DesktopMixedTransitionHandler.PendingMixedTransition.ClientEnterFullscreenFromDesktop(iBinder, i));
    }

    private final void addPendingClientExitFullscreenToDesktopTransition(IBinder iBinder, int i, Integer num) {
        this.desktopMixedTransitionHandler.addPendingMixedTransition(new DesktopMixedTransitionHandler.PendingMixedTransition.ClientExitFullscreenToDesktop(iBinder, i, num));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPendingMinimizeTransition(final IBinder iBinder, final int i, final DesktopModeEventLogger.Companion.MinimizeReason minimizeReason) {
        final ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        this.desktopTasksLimiter.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.addPendingMinimizeTransition.1
            @Override // java.util.function.Consumer
            public final void accept(DesktopTasksLimiter desktopTasksLimiter) {
                IBinder iBinder2 = iBinder;
                ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
                desktopTasksLimiter.addPendingMinimizeChange(iBinder2, runningTaskInfo2 != null ? runningTaskInfo2.displayId : 0, i, minimizeReason);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPendingTaskLimitTransition(final IBinder iBinder, final int i, final Integer num) {
        this.desktopTasksLimiter.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.addPendingTaskLimitTransition.1
            @Override // java.util.function.Consumer
            public final void accept(DesktopTasksLimiter desktopTasksLimiter) {
                desktopTasksLimiter.addPendingTaskLimitTransition(iBinder, i, num);
            }
        });
    }

    private final void addPendingUnminimizeTransition(final IBinder iBinder, final int i, final int i2, final DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason) {
        this.desktopTasksLimiter.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.addPendingUnminimizeTransition.1
            @Override // java.util.function.Consumer
            public final void accept(DesktopTasksLimiter desktopTasksLimiter) {
                desktopTasksLimiter.addPendingUnminimizeChange(iBinder, i, i2, unminimizeReason);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RunOnTransitStart addRestoreTaskToDeskChanges(WindowContainerTransaction windowContainerTransaction, final int i, final int i2, final int i3, final int i4, DesktopDisplay desktopDisplay, final Rect rect) {
        logD("addRestoreTaskToDeskChanges: taskId=%d; deskId=%d; userId=%d; taskBounds=%s.", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(i3), rect);
        Set<Desk> orderedDesks = desktopDisplay.getOrderedDesks();
        boolean z = false;
        if (!(orderedDesks instanceof Collection) || !orderedDesks.isEmpty()) {
            Iterator<T> it = orderedDesks.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((Desk) it.next()).getMinimizedTasks().contains(Integer.valueOf(i2))) {
                    z = true;
                    break;
                }
            }
        }
        TaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i2);
        if (runningTaskInfo == null) {
            RecentTasksController recentTasksController = this.recentTasksController;
            runningTaskInfo = recentTasksController != null ? recentTasksController.findTaskInBackground(i2) : null;
        }
        if (runningTaskInfo == null) {
            logE("restoreDisplay: Could not find running task info for taskId=%d.", Integer.valueOf(i2));
            return null;
        }
        this.desksOrganizer.moveTaskToDesk(windowContainerTransaction, i, runningTaskInfo, z);
        if (rect != null) {
            windowContainerTransaction.setBounds(runningTaskInfo.token, rect);
        }
        final boolean z2 = z;
        return new RunOnTransitStart() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.addRestoreTaskToDeskChanges.2
            @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
            public final void invoke(IBinder iBinder) {
                DesktopTasksController.this.desksTransitionObserver.addPendingTransition(new DeskTransition.AddTaskToDesk(iBinder, i3, i4, i, i2, rect, z2));
            }
        };
    }

    private final void addWallpaperActivity(int i, WindowContainerTransaction windowContainerTransaction) {
        logV("addWallpaperActivity", new Object[0]);
        if (DesktopModeFlags.ENABLE_DESKTOP_WALLPAPER_ACTIVITY_FOR_SYSTEM_USER.isTrue()) {
            WindowContainerToken token = this.desktopWallpaperActivityTokenProvider.getToken(i);
            if (token != null) {
                windowContainerTransaction.reorder(token, true);
                return;
            }
            Intent intent = new Intent(this.context, (Class<?>) DesktopWallpaperActivity.class);
            DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY;
            if (desktopExperienceFlags.isTrue()) {
                intent.addFlags(268435456);
                intent.addFlags(134217728);
            }
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchWindowingMode(1);
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
            if (desktopExperienceFlags.isTrue()) {
                activityOptionsMakeBasic.setLaunchDisplayId(i);
            }
            windowContainerTransaction.sendPendingIntent(PendingIntent.getActivity(this.context, 0, intent, 67108864), intent, activityOptionsMakeBasic.toBundle());
            return;
        }
        int currentUserId = this.shellController.getCurrentUserId();
        UserHandle userHandleOf = UserHandle.of(currentUserId);
        Context contextCreateContextAsUser = this.context.createContextAsUser(userHandleOf, 0);
        Intent intent2 = new Intent(contextCreateContextAsUser, (Class<?>) DesktopWallpaperActivity.class);
        if (this.desktopWallpaperActivityTokenProvider.getToken(i) == null && DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY.isTrue()) {
            intent2.addFlags(268435456);
            intent2.addFlags(134217728);
        }
        intent2.putExtra("android.intent.extra.user_handle", currentUserId);
        ActivityOptions activityOptionsMakeBasic2 = ActivityOptions.makeBasic();
        activityOptionsMakeBasic2.setLaunchWindowingMode(1);
        activityOptionsMakeBasic2.setPendingIntentBackgroundActivityStartMode(3);
        if (DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY.isTrue()) {
            activityOptionsMakeBasic2.setLaunchDisplayId(i);
        }
        windowContainerTransaction.sendPendingIntent(PendingIntent.getActivityAsUser(contextCreateContextAsUser, 0, intent2, 67108864, null, userHandleOf), intent2, activityOptionsMakeBasic2.toBundle());
    }

    private final void applyFreeformDisplayChange(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, DisplayLayout displayLayout, DisplayLayout displayLayout2, DesktopTaskTilingState desktopTaskTilingState, int i, Rect rect) {
        double d;
        double d2;
        Rect rect2;
        double d3;
        Rect rectCalculateMaximizeBounds;
        if (displayLayout2 == null || displayLayout == null) {
            return;
        }
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        double dDensityDpi = displayLayout.densityDpi() / displayLayout2.densityDpi();
        double dWidth = bounds.width() * dDensityDpi;
        double dHeight = bounds.height() * dDensityDpi;
        int iWidth = displayLayout2.width() - bounds.width();
        int iHeight = displayLayout2.height() - bounds.height();
        double dWidth2 = displayLayout.width() - dWidth;
        double dHeight2 = displayLayout.height() - dHeight;
        if (iWidth != 0) {
            d = 2.0d;
            d2 = (bounds.left * dWidth2) / iWidth;
        } else {
            d = 2.0d;
            d2 = dWidth2 / 2.0d;
        }
        if (iHeight != 0) {
            rect2 = bounds;
            d3 = (bounds.top * dHeight2) / iHeight;
        } else {
            rect2 = bounds;
            d3 = dHeight2 / d;
        }
        double d4 = d3;
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        displayLayout2.getStableBounds(rect3);
        displayLayout.getStableBounds(rect4);
        if (desktopTaskTilingState == DesktopTaskTilingState.LEFT) {
            rectCalculateMaximizeBounds = new Rect(rect4.left, rect4.top, (rect == null ? this.snapController.getDividerBounds(i) : rect).left, rect4.bottom);
        } else if (desktopTaskTilingState == DesktopTaskTilingState.RIGHT) {
            rectCalculateMaximizeBounds = new Rect((rect == null ? this.snapController.getDividerBounds(i) : rect).right, rect4.top, rect4.right, rect4.bottom);
        } else if (dWidth2 < 0.0d || dHeight2 < 0.0d || (rect2.width() >= rect3.width() && rect2.height() >= rect3.height())) {
            rectCalculateMaximizeBounds = DesktopModeUtils.calculateMaximizeBounds(displayLayout, runningTaskInfo);
        } else {
            rectCalculateMaximizeBounds = new Rect(0, 0, (int) dWidth, (int) dHeight);
            rectCalculateMaximizeBounds.offsetTo((int) RangesKt___RangesKt.coerceIn(d2, 0.0d, dWidth2), (int) RangesKt___RangesKt.coerceIn(d4, 0.0d, dHeight2));
        }
        windowContainerTransaction.setBounds(runningTaskInfo.token, rectCalculateMaximizeBounds);
    }

    public static /* synthetic */ void applyFreeformDisplayChange$default(DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, DisplayLayout displayLayout, DisplayLayout displayLayout2, DesktopTaskTilingState desktopTaskTilingState, int i, Rect rect, int i2, Object obj) {
        desktopTasksController.applyFreeformDisplayChange(windowContainerTransaction, runningTaskInfo, displayLayout, displayLayout2, desktopTaskTilingState, i, (i2 & 64) != 0 ? null : rect);
    }

    @Deprecated
    private final void bringDesktopAppsToFront(int i, int i2, WindowContainerTransaction windowContainerTransaction, Integer num) {
        logV("bringDesktopAppsToFront, newTaskId=%d", num);
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        prepareForDeskActivation(i, windowContainerTransaction);
        Iterator it = CollectionsKt___CollectionsKt.reversed(profile.getExpandedTasksOrdered(i)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(iIntValue);
            if (runningTaskInfo != null) {
                windowContainerTransaction.reorder(runningTaskInfo.token, true);
            } else if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
                Integer defaultDeskId = profile.getDefaultDeskId(i);
                windowContainerTransaction.startTask(iIntValue, DesktopModeUtils.createActivityOptionsForStartTask(defaultDeskId != null ? defaultDeskId.intValue() : -1, this.desksOrganizer).toBundle());
            }
        }
        DesktopScrimController.updateDesktopScrimIfNeeded$default(this.desktopScrimController, i, i2, null, null, null, 28, null);
    }

    public static /* synthetic */ void bringDesktopAppsToFront$default(DesktopTasksController desktopTasksController, int i, int i2, WindowContainerTransaction windowContainerTransaction, Integer num, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            num = null;
        }
        desktopTasksController.bringDesktopAppsToFront(i, i2, windowContainerTransaction, num);
    }

    private final Rect calculateRememberedBounds(DesktopRepository desktopRepository, ComponentName componentName, DisplayLayout displayLayout, TaskInfo taskInfo) {
        String packageName;
        AppCompatTaskInfo appCompatTaskInfo;
        if (taskInfo != null && taskInfo.leafTaskBoundsFromOptions) {
            logV("calculateRememberedBounds: Not using remembered bounds for task#%d because leafTaskBoundsFromOptions is true.", Integer.valueOf(taskInfo.taskId));
            return null;
        }
        if (componentName == null || (packageName = componentName.getPackageName()) == null) {
            return null;
        }
        ArrayList<ActivityManager.RunningTaskInfo> runningTasks = this.shellTaskOrganizer.getRunningTasks();
        if (runningTasks == null || !runningTasks.isEmpty()) {
            int size = runningTasks.size();
            int i = 0;
            while (i < size) {
                ActivityManager.RunningTaskInfo runningTaskInfo = runningTasks.get(i);
                i++;
                ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
                ComponentName componentName2 = runningTaskInfo2.baseActivity;
                if (Intrinsics.areEqual(componentName2 != null ? componentName2.getPackageName() : null, packageName) && (taskInfo == null || runningTaskInfo2.taskId != taskInfo.taskId)) {
                    logV("calculateRememberedBounds: Not using remembered bounds for task#%d because another instance of the same package (%s) is active.", taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null, packageName);
                    return null;
                }
            }
        }
        if (taskInfo != null && !taskInfo.isResizeable) {
            logV("calculateRememberedBounds: Not using remembered bounds for task#%d (%s) because  the task is unresizable.", Integer.valueOf(taskInfo.taskId), packageName);
            return null;
        }
        if (taskInfo != null && (appCompatTaskInfo = taskInfo.appCompatTaskInfo) != null && appCompatTaskInfo.hasIsExcludeCaptionInsets()) {
            logV("calculateRememberedBounds: Not using remembered bounds for task#%d (%s) because  the task has isExcludeCaptionInsets.", Integer.valueOf(taskInfo.taskId), packageName);
            return null;
        }
        RectF rememberedBoundsRatio = desktopRepository.getRememberedBoundsRatio(packageName);
        if (rememberedBoundsRatio == null) {
            return null;
        }
        logV("calculateRememberedBounds: Use ratio=%s for %s (task#%d)", rememberedBoundsRatio, packageName, taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null);
        displayLayout.getStableBoundsForDesktopMode(new Rect());
        Rect rect = new Rect();
        rect.left = (int) ((r7.width() * rememberedBoundsRatio.left) + r7.left);
        rect.top = (int) ((r7.height() * rememberedBoundsRatio.top) + r7.top);
        rect.right = (int) ((r7.width() * rememberedBoundsRatio.right) + r7.left);
        rect.bottom = (int) ((r7.height() * rememberedBoundsRatio.bottom) + r7.top);
        return rect;
    }

    public static /* synthetic */ boolean canCreateDesks$default(DesktopTasksController desktopTasksController, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = desktopTasksController.shellController.getCurrentUserId();
        }
        return desktopTasksController.canCreateDesks(i);
    }

    public static /* synthetic */ CloseTaskResult closeTask$default(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return desktopTasksController.closeTask(runningTaskInfo, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer closeTopTransparentFullscreenTask(WindowContainerTransaction windowContainerTransaction, int i, Integer num, int i2) {
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        TopTransparentFullscreenTaskData topTransparentFullscreenTaskData = profile.getTopTransparentFullscreenTaskData(i);
        if (topTransparentFullscreenTaskData == null) {
            return null;
        }
        if (num == null || topTransparentFullscreenTaskData.getTaskId() != num.intValue()) {
            logD("closeTopTransparentFullscreenTask: taskId=%d, deskId=%d", Integer.valueOf(topTransparentFullscreenTaskData.getTaskId()), Integer.valueOf(i));
            windowContainerTransaction.removeTask(topTransparentFullscreenTaskData.getToken());
            return Integer.valueOf(topTransparentFullscreenTaskData.getTaskId());
        }
        logD("closeTopTransparentFullscreenTask: task relaunching as freeform, not closing, taskId=%d, deskId=%d", Integer.valueOf(topTransparentFullscreenTaskData.getTaskId()), Integer.valueOf(i));
        profile.clearTopTransparentFullscreenTaskData(i);
        return null;
    }

    public static /* synthetic */ void createDesk$default(DesktopTasksController desktopTasksController, int i, int i2, boolean z, boolean z2, DesktopModeEventLogger.Companion.EnterReason enterReason, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        boolean z4 = z2;
        if ((i3 & 16) != 0) {
            enterReason = DesktopModeEventLogger.Companion.EnterReason.UNKNOWN_ENTER;
        }
        DesktopModeEventLogger.Companion.EnterReason enterReason2 = enterReason;
        if ((i3 & 32) != 0) {
            function1 = new DesktopTasksController$$ExternalSyntheticLambda2(0);
        }
        desktopTasksController.createDesk(i, i4, z3, z4, enterReason2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDesk$lambda$6(int i) {
        return Unit.INSTANCE;
    }

    @Deprecated
    private final Integer createDeskImmediate(int i, int i2) {
        logV("createDeskImmediate displayId=%d, userId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        Integer numCreateDeskRootImmediate = createDeskRootImmediate(i, i2);
        if (numCreateDeskRootImmediate == null) {
            logW("Failed to add desk in displayId=%d for userId=%d", Integer.valueOf(i), Integer.valueOf(i2));
            return null;
        }
        DesktopRepository.addDesk$default(profile, i, numCreateDeskRootImmediate.intValue(), this.displayController.getDisplayUniqueId(i), false, 8, null);
        return numCreateDeskRootImmediate;
    }

    @Deprecated
    private final Integer createDeskRootImmediate(int i, int i2) {
        if (i == -1) {
            logW("createDeskRootImmediate attempt with invalid displayId=%d", Integer.valueOf(i));
            return null;
        }
        if (!UserManager.isHeadlessSystemUserMode() || i2 != 0) {
            return this.desksOrganizer.createDeskImmediate(i, i2);
        }
        logW("createDeskRootImmediate ignoring attempt for system user", new Object[0]);
        return null;
    }

    public static /* synthetic */ Object createDeskSuspending$default(DesktopTasksController desktopTasksController, int i, int i2, boolean z, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        return desktopTasksController.createDeskSuspending(i, i2, z, continuation);
    }

    private final ActivityOptions createNewWindowOptions(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        int i2;
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        Rect initialBounds = null;
        if (runningTaskInfo.isFreeform()) {
            i2 = 5;
        } else {
            if (!TaskInfoKt.isFullscreen(runningTaskInfo) && !TaskInfoKt.isMultiWindow(runningTaskInfo)) {
                Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(runningTaskInfo.getWindowingMode(), "Invalid windowing mode: "));
                return null;
            }
            i2 = 6;
        }
        if (i2 == 5) {
            DisplayLayout displayLayout = this.displayController.getDisplayLayout(runningTaskInfo.displayId);
            if (displayLayout != null) {
                initialBounds = getInitialBounds(displayLayout, runningTaskInfo, i);
            }
        } else {
            if (i2 != 6) {
                Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i2, "Invalid windowing mode: "));
                return null;
            }
            initialBounds = new Rect();
        }
        int displayForDesk = DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue() ? profile.getDisplayForDesk(i) : 0;
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchWindowingMode(i2);
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
        activityOptionsMakeBasic.setLaunchBounds(initialBounds);
        activityOptionsMakeBasic.setLaunchDisplayId(displayForDesk);
        return activityOptionsMakeBasic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deactivateDesk(int i, int i2, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason) {
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        if (!profile.getAllDeskIds().contains(Integer.valueOf(i))) {
            logD("deactivateDesk deskId=%d not found, skipping", Integer.valueOf(i));
            return;
        }
        int displayForDesk = profile.getDisplayForDesk(i);
        logD("deactivateDesk deskId=%d displayId=%d userId=%d", Integer.valueOf(i), Integer.valueOf(displayForDesk), Integer.valueOf(i2));
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(this, windowContainerTransaction, Integer.valueOf(i), displayForDesk, i2, true, null, false, false, z, false, exitReason, 704, null);
        IBinder iBinderStartTransition = this.transitions.startTransition(4, windowContainerTransaction, null);
        if (runOnTransitStartPerformDesktopExitCleanUp$default != null) {
            iBinderStartTransition.getClass();
            runOnTransitStartPerformDesktopExitCleanUp$default.invoke(iBinderStartTransition);
        }
    }

    private final void dragToMaximizeDesktopTask(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Rect rect, MotionEvent motionEvent) {
        int i = runningTaskInfo.displayId;
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        if (displayLayout == null) {
            logW("Display %d is not found, task displayId might be stale", Integer.valueOf(i));
            return;
        }
        if (!DesktopModeUtils.isTaskMaximized(runningTaskInfo, displayLayout)) {
            toggleDesktopTaskSize(runningTaskInfo, new ToggleTaskSizeInteraction(ToggleTaskSizeInteraction.Direction.MAXIMIZE, ToggleTaskSizeInteraction.Source.HEADER_DRAG_TO_TOP, DesktopModeEventLogger.Companion.getInputMethodFromMotionEvent(motionEvent), rect));
            return;
        }
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        if (Intrinsics.areEqual(bounds, rect)) {
            return;
        }
        ReturnToDragStartAnimator.start$default(this.returnToDragStartAnimator, runningTaskInfo.taskId, surfaceControl, rect, bounds, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + TAG);
        this.desktopConfig.dump(printWriter, strM);
        this.userRepositories.dump(printWriter, strM);
        dumpFlags(printWriter, str);
    }

    private final void dumpFlags(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "DesktopExperienceFlags");
        printWriter.println(str + "  Status: " + (DesktopExperienceFlags.getToggleOverride() ? FrameLayoutTouchPassthrough.COL_CLIP_ENABLED : "disabled"));
        Iterator<E> it = EntriesMappings.entries$0.iterator();
        if (!it.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return;
        }
        int length = ((DesktopExperienceFlags) it.next()).getFlagName().length();
        while (it.hasNext()) {
            int length2 = ((DesktopExperienceFlags) it.next()).getFlagName().length();
            if (length < length2) {
                length = length2;
            }
        }
        Iterator it2 = EntriesMappings.entries$0.iterator();
        while (it2.hasNext()) {
            dumpFlags$dumpFlag$102(printWriter, strM, (DesktopExperienceFlags) it2.next(), length + 1);
        }
        List<DesktopExperienceFlags.DesktopExperienceFlag> registeredFlags = DesktopExperienceFlags.getRegisteredFlags();
        registeredFlags.getClass();
        Iterator it3 = registeredFlags.iterator();
        if (!it3.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return;
        }
        int length3 = ((DesktopExperienceFlags.DesktopExperienceFlag) it3.next()).getFlagName().length();
        while (it3.hasNext()) {
            int length4 = ((DesktopExperienceFlags.DesktopExperienceFlag) it3.next()).getFlagName().length();
            if (length3 < length4) {
                length3 = length4;
            }
        }
        printWriter.println(str + "DesktopExperienceFlags.DesktopExperienceFlag");
        for (DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag : registeredFlags) {
            desktopExperienceFlag.getClass();
            dumpFlags$dumpFlag$103(printWriter, strM, desktopExperienceFlag, length3 + 1);
        }
    }

    private static final void dumpFlags$dumpFlag(PrintWriter printWriter, String str, String str2, int i, boolean z, boolean z2, boolean z3) {
        StringBuilder sbM = FontRequest$$ExternalSyntheticOutline0.m(str, "Flag ", str2, StringsKt__StringsJVMKt.repeat(" ", i - str2.length()), " - ");
        KeyguardLogger$$ExternalSyntheticOutline0.m(" (default: ", ", overridable: ", sbM, z, z2);
        sbM.append(z3);
        sbM.append(")");
        printWriter.println(sbM.toString());
    }

    private static final void dumpFlags$dumpFlag$102(PrintWriter printWriter, String str, DesktopExperienceFlags desktopExperienceFlags, int i) {
        dumpFlags$dumpFlag(printWriter, str, desktopExperienceFlags.getFlagName(), i, desktopExperienceFlags.isTrue(), desktopExperienceFlags.getFlagValue(), desktopExperienceFlags.isOverridable());
    }

    private static final void dumpFlags$dumpFlag$103(PrintWriter printWriter, String str, DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag, int i) {
        dumpFlags$dumpFlag(printWriter, str, desktopExperienceFlag.getFlagName(), i, desktopExperienceFlag.isTrue(), desktopExperienceFlag.getFlagValue(), desktopExperienceFlag.isOverridable());
    }

    public static /* synthetic */ void enterFullscreen$default(DesktopTasksController desktopTasksController, int i, int i2, DesktopModeTransitionSource desktopModeTransitionSource, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        desktopTasksController.enterFullscreen(i, i2, desktopModeTransitionSource);
    }

    public static /* synthetic */ void enterSplit$default(DesktopTasksController desktopTasksController, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        desktopTasksController.enterSplit(i, i2, z);
    }

    private final void exitSplitIfApplicable(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo) {
        SplitScreenController splitScreenController = this.splitScreenController;
        if (splitScreenController == null) {
            splitScreenController = null;
        }
        if (splitScreenController.isTaskInSplitScreen(runningTaskInfo.taskId)) {
            SplitScreenController splitScreenController2 = this.splitScreenController;
            (splitScreenController2 == null ? null : splitScreenController2).prepareExitSplitScreen(windowContainerTransaction, (splitScreenController2 != null ? splitScreenController2 : null).getStageOfTask(runningTaskInfo.taskId), 12);
        }
    }

    private final void finalizeDragToDesktop(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Function1 runOnTransitionStart;
        Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(runningTaskInfo.displayId, runningTaskInfo.userId);
        if (orCreateDefaultDeskId != null) {
            int iIntValue = orCreateDefaultDeskId.intValue();
            logV("finalizeDragToDesktop taskId=%d deskId=%d userId=%d", Integer.valueOf(runningTaskInfo.taskId), orCreateDefaultDeskId, Integer.valueOf(runningTaskInfo.userId));
            this.userRepositories.getProfile(runningTaskInfo.userId);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            exitSplitIfApplicable(windowContainerTransaction, runningTaskInfo);
            RunOnTransitStart runOnTransitStartAddDeskActivationWithMovingTaskChanges = addDeskActivationWithMovingTaskChanges(iIntValue, windowContainerTransaction, runningTaskInfo, DesktopModeTransitionSource.TASK_DRAG);
            DesktopImmersiveController.ExitResult exitResultExitImmersiveIfApplicable = this.desktopImmersiveController.exitImmersiveIfApplicable(windowContainerTransaction, runningTaskInfo.displayId, (Integer) null, DesktopImmersiveController.ExitReason.TASK_LAUNCH);
            IBinder iBinderFinishDragToDesktopTransition = this.dragToDesktopTransitionHandler.finishDragToDesktopTransition(windowContainerTransaction);
            if (!this.desktopState.enableMultipleDesktops()) {
                this.desktopRemoteListener.onEnterDesktopModeTransitionStarted(336);
            }
            if (iBinderFinishDragToDesktopTransition == null) {
                this.latencyTracker.onActionCancel(30);
                return;
            }
            if (runOnTransitStartAddDeskActivationWithMovingTaskChanges != null) {
                runOnTransitStartAddDeskActivationWithMovingTaskChanges.invoke(iBinderFinishDragToDesktopTransition);
            }
            DesktopImmersiveController.ExitResult.Exit exitAsExit = exitResultExitImmersiveIfApplicable.asExit();
            if (exitAsExit == null || (runOnTransitionStart = exitAsExit.getRunOnTransitionStart()) == null) {
                return;
            }
            runOnTransitionStart.invoke(iBinderFinishDragToDesktopTransition);
        }
    }

    public static /* synthetic */ Integer getActiveDeskId$default(DesktopTasksController desktopTasksController, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        return desktopTasksController.getActiveDeskId(i, i2);
    }

    private final int getDefaultDensityDpi() {
        return this.context.getResources().getDisplayMetrics().densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDisplayIdForTaskOrDefault(TaskInfo taskInfo) {
        Integer numValueOf;
        int i;
        if (taskInfo != null && (i = taskInfo.displayId) != -1 && this.desktopState.isDesktopModeSupportedOnDisplay(i)) {
            return taskInfo.displayId;
        }
        int globallyFocusedDisplayId = this.focusTransitionObserver.getGloballyFocusedDisplayId();
        if (globallyFocusedDisplayId != -1 && this.desktopState.isDesktopModeSupportedOnDisplay(globallyFocusedDisplayId)) {
            return globallyFocusedDisplayId;
        }
        int[] displayIds = this.rootTaskDisplayAreaOrganizer.getDisplayIds();
        int length = displayIds.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                numValueOf = null;
                break;
            }
            int i3 = displayIds[i2];
            if (this.desktopState.isDesktopModeSupportedOnDisplay(i3)) {
                numValueOf = Integer.valueOf(i3);
                break;
            }
            i2++;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    private final ActivityManager.RunningTaskInfo getFocusedDesktopTask(int i, int i2) {
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        Integer activeDeskId = profile.getActiveDeskId(i);
        ActivityManager.RunningTaskInfo runningTaskInfo = null;
        if (activeDeskId == null) {
            return null;
        }
        int iIntValue = activeDeskId.intValue();
        ArrayList<ActivityManager.RunningTaskInfo> runningTasks = this.shellTaskOrganizer.getRunningTasks(i);
        int size = runningTasks.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTasks.get(i3);
            i3++;
            ActivityManager.RunningTaskInfo runningTaskInfo3 = runningTaskInfo2;
            if (runningTaskInfo3.isFocused && profile.isActiveTaskInDesk(runningTaskInfo3.taskId, iIntValue)) {
                runningTaskInfo = runningTaskInfo2;
                break;
            }
        }
        return runningTaskInfo;
    }

    private final ActivityManager.RunningTaskInfo getHomeTask(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ArrayList<ActivityManager.RunningTaskInfo> runningTasks = this.shellTaskOrganizer.getRunningTasks(i);
        int size = runningTasks.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                runningTaskInfo = null;
                break;
            }
            runningTaskInfo = runningTasks.get(i2);
            i2++;
            if (runningTaskInfo.getActivityType() == 2) {
                break;
            }
        }
        return runningTaskInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public final Integer getOrCreateDefaultDeskId(int i, int i2) {
        Integer defaultDeskId = this.userRepositories.getProfile(i2).getDefaultDeskId(i);
        if (defaultDeskId != null) {
            return defaultDeskId;
        }
        Integer numCreateDeskImmediate = createDeskImmediate(i, i2);
        if (numCreateDeskImmediate == null) {
            logE("Failed to create immediate desk in displayId=%d for userId=%d:\n%s", Integer.valueOf(i), Integer.valueOf(i2), ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable()));
        }
        return numCreateDeskImmediate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getOrCreateDefaultDeskIdSuspending(int i, int i2, Continuation continuation) {
        Integer defaultDeskId = this.userRepositories.getProfile(i2).getDefaultDeskId(i);
        return defaultDeskId != null ? Boxing.boxInt(defaultDeskId.intValue()) : createDeskSuspending(i, i2, false, continuation);
    }

    private static /* synthetic */ void getRecentsTransitionState$annotations() {
    }

    private final Rect getSnapBounds(int i, SnapPosition snapPosition) {
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        if (displayLayout == null) {
            return new Rect();
        }
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        int iWidth = rect.width() / 2;
        int i2 = WhenMappings.$EnumSwitchMapping$1[snapPosition.ordinal()];
        if (i2 == 1) {
            int i3 = rect.left;
            return new Rect(i3, rect.top, iWidth + i3, rect.bottom);
        }
        if (i2 == 2) {
            int i4 = rect.right;
            return new Rect(i4 - iWidth, rect.top, i4, rect.bottom);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    private final Integer getTaskIdToMinimize(List<Integer> list, Integer num, boolean z) {
        DesktopTasksLimiter desktopTasksLimiter;
        if (z && (desktopTasksLimiter = (DesktopTasksLimiter) OptionalsKt.getOrNull(this.desktopTasksLimiter)) != null) {
            return DesktopTasksLimiter.getTaskIdToMinimize$default(desktopTasksLimiter, list, num, false, 4, null);
        }
        return null;
    }

    public static /* synthetic */ Integer getTaskIdToMinimize$default(DesktopTasksController desktopTasksController, List list, Integer num, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return desktopTasksController.getTaskIdToMinimize(list, num, z);
    }

    public static /* synthetic */ int getTopTask$default(DesktopTasksController desktopTasksController, int i, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        return desktopTasksController.getTopTask(i, i2, num);
    }

    private final void handleExtendedModeDisconnect(DesktopRepository desktopRepository, WindowContainerTransaction windowContainerTransaction, List<RunOnTransitStart> list, List<Integer> list2, int i, int i2, DisplayLayout displayLayout, int i3) {
        DesktopTaskTilingState desktopTaskTilingState;
        DesktopTasksController desktopTasksController = this;
        WindowContainerTransaction windowContainerTransaction2 = windowContainerTransaction;
        final int i4 = i2;
        DisplayLayout displayLayout2 = displayLayout;
        final int i5 = i3;
        Iterator<Integer> it = list2.iterator();
        while (it.hasNext()) {
            final int iIntValue = it.next().intValue();
            Set<Integer> activeTaskIdsInDesk = desktopRepository.getActiveTaskIdsInDesk(iIntValue);
            if (activeTaskIdsInDesk.isEmpty()) {
                desktopTasksController.logD("handleExtendedModeDisconnect: removing empty desk=%d of user=%d", Integer.valueOf(iIntValue), Integer.valueOf(i5));
                desktopTasksController.desksOrganizer.removeDesk(windowContainerTransaction2, iIntValue, i5);
                list.add(desktopTasksController.new C18251(i5, i, iIntValue));
            } else {
                desktopTasksController.logD("handleExtendedModeDisconnect: reparenting desk=%d to display=%d for user=%d", Integer.valueOf(iIntValue), Integer.valueOf(i4), Integer.valueOf(i5));
                boolean zContains = activeTaskIdsInDesk.contains(Integer.valueOf(desktopTasksController.focusTransitionObserver.getGloballyFocusedTaskId()));
                desktopTasksController.desksOrganizer.moveDeskToDisplay(windowContainerTransaction2, iIntValue, i4, zContains);
                Iterator<Integer> it2 = desktopRepository.getActiveTaskIdsInDesk(iIntValue).iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = it2.next().intValue();
                    ActivityManager.RunningTaskInfo runningTaskInfo = desktopTasksController.shellTaskOrganizer.getRunningTaskInfo(iIntValue2);
                    if (runningTaskInfo != null) {
                        Integer leftTiledTask = desktopRepository.getLeftTiledTask(iIntValue);
                        if (leftTiledTask != null && iIntValue2 == leftTiledTask.intValue()) {
                            desktopTaskTilingState = DesktopTaskTilingState.LEFT;
                        } else {
                            Integer rightTiledTask = desktopRepository.getRightTiledTask(iIntValue);
                            desktopTaskTilingState = (rightTiledTask != null && iIntValue2 == rightTiledTask.intValue()) ? DesktopTaskTilingState.RIGHT : DesktopTaskTilingState.NONE;
                        }
                        DesktopTaskTilingState desktopTaskTilingState2 = desktopTaskTilingState;
                        Rect rect = new Rect();
                        Rect rect2 = new Rect();
                        DisplayLayout displayLayout3 = desktopTasksController.displayController.getDisplayLayout(runningTaskInfo.displayId);
                        if (displayLayout3 == null || displayLayout2 == null) {
                            return;
                        }
                        displayLayout2.getStableBounds(rect);
                        displayLayout3.getStableBounds(rect2);
                        Context displayContext = desktopTasksController.displayController.getDisplayContext(i4);
                        if (displayContext == null) {
                            return;
                        }
                        double dDensityDpi = displayLayout2.densityDpi() / displayLayout3.densityDpi();
                        int i6 = WhenMappings.$EnumSwitchMapping$0[desktopTaskTilingState2.ordinal()];
                        desktopTasksController.applyFreeformDisplayChange(windowContainerTransaction, runningTaskInfo, displayLayout2, desktopTasksController.displayController.getDisplayLayout(runningTaskInfo.displayId), desktopTaskTilingState2, iIntValue, i6 != 1 ? i6 != 2 ? null : DesktopTilingWindowDecoration.Companion.getDividerBoundsForZombieSession(null, runningTaskInfo.configuration.windowConfiguration.getBounds(), rect, rect2, dDensityDpi, displayContext) : DesktopTilingWindowDecoration.Companion.getDividerBoundsForZombieSession(runningTaskInfo.configuration.windowConfiguration.getBounds(), null, rect, rect2, dDensityDpi, displayContext));
                        displayLayout2 = displayLayout;
                    }
                }
                list.add(new RunOnTransitStart() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.handleExtendedModeDisconnect.2
                    @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
                    public final void invoke(IBinder iBinder) {
                        DesktopTasksController.this.desksTransitionObserver.addPendingTransition(new DeskTransition.ChangeDeskDisplay(iBinder, i5, iIntValue, i4, DesktopTasksController.this.displayController.getDisplayUniqueId(i4)));
                    }
                });
                RunOnTransitStart runOnTransitStartUpdateDesksActivationOnDisconnection = desktopTasksController.updateDesksActivationOnDisconnection(iIntValue, i4, i5, windowContainerTransaction, zContains);
                if (runOnTransitStartUpdateDesksActivationOnDisconnection != null) {
                    list.add(runOnTransitStartUpdateDesksActivationOnDisconnection);
                }
                desktopTasksController = this;
                windowContainerTransaction2 = windowContainerTransaction;
                i4 = i2;
                displayLayout2 = displayLayout;
                i5 = i3;
            }
        }
    }

    private final WindowContainerTransaction handleFreeformTaskLaunch(ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder, int i) {
        logV("handleFreeformTaskLaunch taskId=%d displayId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId));
        if (this.keyguardManager.isKeyguardLocked()) {
            logV("skip keyguard is locked", new Object[0]);
            return null;
        }
        Rect rectCalculateRememberedBounds = null;
        int i2 = runningTaskInfo.displayId;
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i2);
        if (displayLayout != null) {
            rectCalculateRememberedBounds = calculateRememberedBounds(this.userRepositories.getProfile(runningTaskInfo.userId), DesktopModeUtils.getComponentNameForRememberedBounds(runningTaskInfo), displayLayout, runningTaskInfo);
        }
        return handleFreeformTaskPlacement$default(this, runningTaskInfo, iBinder, i2, null, rectCalculateRememberedBounds, i, DesktopModeEventLogger.Companion.EnterReason.TASK_LAUNCH, true, 8, null);
    }

    public static /* synthetic */ WindowContainerTransaction handleFreeformTaskPlacement$default(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder, int i, Integer num, Rect rect, int i2, DesktopModeEventLogger.Companion.EnterReason enterReason, boolean z, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            num = null;
        }
        return desktopTasksController.handleFreeformTaskPlacement(runningTaskInfo, iBinder, i, num, rect, i2, enterReason, (i3 & 128) != 0 ? false : z);
    }

    private final WindowContainerTransaction handleFullscreenTaskLaunch(final ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder, int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo2;
        RunOnTransitStart runOnTransitStartAddDeskActivationChanges$default;
        logV("handleFullscreenTaskLaunch", new Object[0]);
        final int i2 = runningTaskInfo.userId;
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        boolean zShouldFullscreenTaskLaunchSwitchToDesktop = shouldFullscreenTaskLaunchSwitchToDesktop(runningTaskInfo, i);
        int i3 = runningTaskInfo.taskId;
        if (!zShouldFullscreenTaskLaunchSwitchToDesktop) {
            if (!profile.isActiveTask(i3)) {
                return null;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            RunOnTransitStart runOnTransitStartAddMoveToFullscreenChanges$default = addMoveToFullscreenChanges$default(this, windowContainerTransaction, runningTaskInfo, willExitDesktop(runningTaskInfo.taskId, runningTaskInfo.displayId, i2, true), 0, false, null, 56, null);
            if (runOnTransitStartAddMoveToFullscreenChanges$default != null) {
                runOnTransitStartAddMoveToFullscreenChanges$default.invoke(iBinder);
            }
            return windowContainerTransaction;
        }
        logD("Switch fullscreen task to freeform on transition: taskId=%d", Integer.valueOf(i3));
        final WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(runningTaskInfo.displayId, i2);
        if (orCreateDefaultDeskId != null) {
            final int iIntValue = orCreateDefaultDeskId.intValue();
            addMoveToDeskTaskChanges(windowContainerTransaction2, runningTaskInfo, iIntValue);
            if ((runningTaskInfo.baseIntent.getFlags() & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) == 0 && profile.isAnyDeskActive(runningTaskInfo.displayId)) {
                runningTaskInfo2 = runningTaskInfo;
                runOnTransitStartAddDeskActivationChanges$default = new RunOnTransitStart() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$handleFullscreenTaskLaunch$1$runOnTransitStart$1
                    @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
                    public final void invoke(IBinder iBinder2) {
                        this.this$0.addPendingTaskLimitTransition(iBinder2, iIntValue, Integer.valueOf(runningTaskInfo.taskId));
                        this.this$0.addPendingAppLaunchTransition(iBinder2, runningTaskInfo.taskId, this.this$0.closeTopTransparentFullscreenTask(windowContainerTransaction2, iIntValue, Integer.valueOf(runningTaskInfo.taskId), i2));
                    }
                };
                windowContainerTransaction2 = windowContainerTransaction2;
            } else {
                runningTaskInfo2 = runningTaskInfo;
                runOnTransitStartAddDeskActivationChanges$default = addDeskActivationChanges$default(this, iIntValue, windowContainerTransaction2, runningTaskInfo2, true, i2, false, 0, DesktopModeEventLogger.Companion.EnterReason.APP_FREEFORM_INTENT, false, 352, null);
                windowContainerTransaction2.reorder(runningTaskInfo2.token, true);
            }
            if (runOnTransitStartAddDeskActivationChanges$default != null) {
                runOnTransitStartAddDeskActivationChanges$default.invoke(iBinder);
            }
            this.desktopImmersiveController.exitImmersiveIfApplicable(iBinder, windowContainerTransaction2, runningTaskInfo2.displayId, DesktopImmersiveController.ExitReason.TASK_LAUNCH);
        }
        return windowContainerTransaction2;
    }

    private final WindowContainerTransaction handleHomeTaskLaunch(ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder) {
        logV("DesktopTasksController: handleHomeTaskLaunch taskId=%d userId=%d currentUserId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.userId), Integer.valueOf(this.shellController.getCurrentUserId()));
        Integer activeDeskId = this.userRepositories.getProfile(runningTaskInfo.userId).getActiveDeskId(runningTaskInfo.displayId);
        if (activeDeskId == null) {
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(this, windowContainerTransaction, activeDeskId, runningTaskInfo.displayId, runningTaskInfo.userId, true, null, false, true, true, false, DesktopModeEventLogger.Companion.ExitReason.RETURN_HOME_OR_OVERVIEW, 576, null);
        if (runOnTransitStartPerformDesktopExitCleanUp$default != null) {
            runOnTransitStartPerformDesktopExitCleanUp$default.invoke(iBinder);
        }
        return windowContainerTransaction;
    }

    private final WindowContainerTransaction handleIncompatibleTaskLaunch(ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder) {
        Integer activeDeskId;
        int i = runningTaskInfo.taskId;
        int i2 = runningTaskInfo.displayId;
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        boolean zIsAnyDeskActive = profile.isAnyDeskActive(i2);
        boolean zIsTransparentTask = this.desktopModeCompatPolicy.isTransparentTask(runningTaskInfo);
        boolean zIsFreeform = runningTaskInfo.isFreeform();
        logV("handleIncompatibleTaskLaunch taskId=%d displayId=%d isTransparent=%b inDesktop=%b isFreeform=%b", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(zIsTransparentTask), Boolean.valueOf(zIsAnyDeskActive), Boolean.valueOf(zIsFreeform));
        if (!zIsAnyDeskActive && !zIsFreeform) {
            logD("handleIncompatibleTaskLaunch not in desktop, not a freeform task, nothing to do", new Object[0]);
            return null;
        }
        if (zIsTransparentTask && (activeDeskId = profile.getActiveDeskId(i2)) != null) {
            profile.setTopTransparentFullscreenTaskData(activeDeskId.intValue(), runningTaskInfo);
        }
        boolean z = zIsAnyDeskActive && !zIsTransparentTask;
        if (z) {
            logD("handleIncompatibleTaskLaunch forcing task to fullscreen and exiting desktop", new Object[0]);
        } else {
            logD("handleIncompatibleTaskLaunch forcing task to fullscreen and staying in desktop", new Object[0]);
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        RunOnTransitStart runOnTransitStartAddMoveToFullscreenChanges$default = addMoveToFullscreenChanges$default(this, windowContainerTransaction, runningTaskInfo, z, 0, false, null, 56, null);
        if (runOnTransitStartAddMoveToFullscreenChanges$default != null) {
            runOnTransitStartAddMoveToFullscreenChanges$default.invoke(iBinder);
        }
        return windowContainerTransaction;
    }

    private final WindowContainerTransaction handleLockTask(ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder) {
        logV("handleLockTask taskId=%d", Integer.valueOf(runningTaskInfo.taskId));
        if (!runningTaskInfo.isFreeform()) {
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        RunOnTransitStart runOnTransitStartAddMoveToFullscreenChanges$default = addMoveToFullscreenChanges$default(this, windowContainerTransaction, runningTaskInfo, willExitDesktop(runningTaskInfo.taskId, runningTaskInfo.displayId, runningTaskInfo.userId, true), 0, false, null, 56, null);
        moveHomeTaskToTop(0, windowContainerTransaction);
        windowContainerTransaction.reorder(runningTaskInfo.token, true);
        if (runOnTransitStartAddMoveToFullscreenChanges$default != null) {
            runOnTransitStartAddMoveToFullscreenChanges$default.invoke(iBinder);
        }
        return windowContainerTransaction;
    }

    private final void handleProjectedModeDisconnect(DesktopRepository desktopRepository, WindowContainerTransaction windowContainerTransaction, List<RunOnTransitStart> list, List<Integer> list2, int i, int i2, int i3) {
        logD("handleProjectedModeDisconnect: moving tasks to non-desktop display", new Object[0]);
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i2);
        if (displayAreaInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Expected to find displayAreaInfo for displayId="));
            return;
        }
        Iterator<Integer> it = list2.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            Iterator<Integer> it2 = desktopRepository.getActiveTaskIdsInDesk(iIntValue).iterator();
            while (it2.hasNext()) {
                ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(it2.next().intValue());
                if (runningTaskInfo != null) {
                    windowContainerTransaction.reparent(runningTaskInfo.token, displayAreaInfo.token, false);
                }
            }
            this.desksOrganizer.removeDesk(windowContainerTransaction, iIntValue, i3);
            list.add(new C18271(i3, i, iIntValue));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSnapResizingTaskOnDrag$lambda$59(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo) {
        Context displayContext = desktopTasksController.displayController.getDisplayContext(runningTaskInfo.displayId);
        if (displayContext == null) {
            displayContext = desktopTasksController.context;
        }
        Toast.makeText(displayContext, R.string.desktop_mode_non_resizable_snap_text, 0).show();
        return Unit.INSTANCE;
    }

    private final WindowContainerTransaction handleTaskClosing(ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder, int i) {
        Integer deskIdForTask;
        logV("handleTaskClosing taskId=%d closingType=%s", Integer.valueOf(runningTaskInfo.taskId), WindowManager.transitTypeToString(i));
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        if (!profile.isAnyDeskActive(runningTaskInfo.displayId) || (deskIdForTask = profile.getDeskIdForTask(runningTaskInfo.taskId)) == null) {
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        boolean zIsOnlyTaskInDesk = profile.isOnlyTaskInDesk(runningTaskInfo.taskId, runningTaskInfo.displayId);
        if (i == 4) {
            logV("Handling to-back of taskId=%d (isLast=%b) as minimize in deskId=%d", Integer.valueOf(runningTaskInfo.taskId), Boolean.valueOf(zIsOnlyTaskInDesk), deskIdForTask);
            this.desksOrganizer.minimizeTask(windowContainerTransaction, deskIdForTask.intValue(), runningTaskInfo);
        }
        if (!DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue()) {
            profile.addClosingTask(runningTaskInfo.displayId, deskIdForTask, runningTaskInfo.taskId);
            this.snapController.removeTaskIfTiled(runningTaskInfo.displayId, runningTaskInfo.taskId);
        }
        DesktopScrimController.updateDesktopScrimIfNeeded$default(this.desktopScrimController, runningTaskInfo.displayId, runningTaskInfo.userId, Integer.valueOf(runningTaskInfo.taskId), null, null, 24, null);
        if (windowContainerTransaction.isEmpty()) {
            return null;
        }
        return windowContainerTransaction;
    }

    private final WindowContainerTransaction handleTaskLocationRequest(ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder, int i, Rect rect) {
        logV("handleTaskLocationRequest taskId=%d requestedDisplayId=%d requestedTaskBounds=%s", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i), rect);
        Integer deskIdForTask = this.userRepositories.getProfile(runningTaskInfo.userId).getDeskIdForTask(runningTaskInfo.taskId);
        if (deskIdForTask != null) {
            return handleFreeformTaskPlacement$default(this, runningTaskInfo, iBinder, i, i == runningTaskInfo.displayId ? deskIdForTask : null, rect, 6, DesktopModeEventLogger.Companion.EnterReason.APP_SELF_REPOSITION, false, 128, null);
        }
        logV("handleTaskLocationRequest taskId=%d is not hosted by any desk, dropping the request", Integer.valueOf(runningTaskInfo.taskId));
        return null;
    }

    private final WindowContainerTransaction handleUserChangeTransitionRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        DesktopTasksController desktopTasksController = this;
        TransitionRequestInfo.UserChange userChange = transitionRequestInfo.getUserChange();
        if (userChange == null) {
            return null;
        }
        DesktopRepository profile = desktopTasksController.userRepositories.getProfile(userChange.getPreviousUserId());
        DesktopRepository profile2 = desktopTasksController.userRepositories.getProfile(userChange.getNewUserId());
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        List<Integer> list = ArraysKt___ArraysKt.toList(desktopTasksController.rootTaskDisplayAreaOrganizer.getDisplayIds());
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Integer activeDeskId = profile.getActiveDeskId(iIntValue);
            RunOnTransitStart runOnTransitStartAddDeskDeactivationChanges = activeDeskId != null ? desktopTasksController.addDeskDeactivationChanges(windowContainerTransaction, activeDeskId, userChange.getPreviousUserId(), iIntValue, true, DesktopModeEventLogger.Companion.ExitReason.UNKNOWN_EXIT) : null;
            if (runOnTransitStartAddDeskDeactivationChanges != null) {
                arrayList.add(runOnTransitStartAddDeskDeactivationChanges);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((RunOnTransitStart) obj).invoke(iBinder);
        }
        List<Integer> list2 = ArraysKt___ArraysKt.toList(desktopTasksController.rootTaskDisplayAreaOrganizer.getDisplayIds());
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            Integer activeDeskId2 = profile2.getActiveDeskId(((Number) it2.next()).intValue());
            if (activeDeskId2 != null) {
                arrayList2.add(activeDeskId2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        int i2 = 0;
        for (int size2 = arrayList2.size(); i2 < size2; size2 = size2) {
            ArrayList arrayList4 = arrayList3;
            WindowContainerTransaction windowContainerTransaction2 = windowContainerTransaction;
            arrayList4.add(addDeskActivationChanges$default(desktopTasksController, ((Number) arrayList2.get(i2)).intValue(), windowContainerTransaction2, null, false, userChange.getNewUserId(), true, 0, DesktopModeEventLogger.Companion.EnterReason.UNKNOWN_ENTER, false, 332, null));
            desktopTasksController = this;
            windowContainerTransaction = windowContainerTransaction2;
            arrayList3 = arrayList4;
            i2++;
        }
        ArrayList arrayList5 = arrayList3;
        WindowContainerTransaction windowContainerTransaction3 = windowContainerTransaction;
        int size3 = arrayList5.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj2 = arrayList5.get(i3);
            i3++;
            ((RunOnTransitStart) obj2).invoke(iBinder);
        }
        return windowContainerTransaction3;
    }

    private final void invokeCallbackToOverview(IBinder iBinder, IMoveToDesktopCallback iMoveToDesktopCallback) {
        if (iMoveToDesktopCallback != null) {
            this.overviewToDesktopTransitionObserver.addPendingOverviewTransition(iBinder, iMoveToDesktopCallback);
        }
    }

    public static /* synthetic */ boolean isAnyDeskActive$default(DesktopTasksController desktopTasksController, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        return desktopTasksController.isAnyDeskActive(i, i2);
    }

    private final boolean isAnyTaskMaximizedAndVisible(int i, int i2, Integer num, Integer num2, Rect rect) {
        int iIntValue;
        if (rect != null && isMaximizedToStableBoundsEdges(i, rect)) {
            return true;
        }
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        if (num2 == null) {
            Integer activeDeskId = profile.getActiveDeskId(i);
            if (activeDeskId != null) {
                iIntValue = activeDeskId.intValue();
            }
            return false;
        }
        if (!profile.getDeskIds(i).contains(num2)) {
            logW("isAnyTaskMaximizedAndVisible: target desk %d does not belong to display %d", num2, Integer.valueOf(i));
            return false;
        }
        iIntValue = num2.intValue();
        List<Integer> expandedTasksIdsInDeskOrdered = profile.getExpandedTasksIdsInDeskOrdered(iIntValue);
        ArrayList arrayList = new ArrayList();
        for (Object obj : expandedTasksIdsInDeskOrdered) {
            int iIntValue2 = ((Number) obj).intValue();
            if (num == null || iIntValue2 != num.intValue()) {
                if (profile.isVisibleTaskInDesk(iIntValue2, iIntValue) && !profile.isClosingTaskInDesk(iIntValue2, iIntValue)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(((Number) obj2).intValue());
            if (runningTaskInfo == null) {
                return false;
            }
            if (isMaximizedToStableBoundsEdges(i, runningTaskInfo.configuration.windowConfiguration.getBounds())) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean isAnyTaskMaximizedAndVisible$default(DesktopTasksController desktopTasksController, int i, int i2, Integer num, Integer num2, Rect rect, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        if ((i3 & 8) != 0) {
            num2 = null;
        }
        if ((i3 & 16) != 0) {
            rect = null;
        }
        return desktopTasksController.isAnyTaskMaximizedAndVisible(i, i2, num, num2, rect);
    }

    public static /* synthetic */ boolean isAnyTaskMaximizedOrDoubleTiled$default(DesktopTasksController desktopTasksController, int i, int i2, Integer num, Integer num2, Rect rect, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        if ((i3 & 8) != 0) {
            num2 = null;
        }
        if ((i3 & 16) != 0) {
            rect = null;
        }
        return desktopTasksController.isAnyTaskMaximizedOrDoubleTiled(i, i2, num, num2, rect);
    }

    public static /* synthetic */ boolean isAnyTaskMaximizedOrSnapped$default(DesktopTasksController desktopTasksController, int i, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        return desktopTasksController.isAnyTaskMaximizedOrSnapped(i, i2, num);
    }

    public static /* synthetic */ boolean isAnyTaskTiledAndVisible$default(DesktopTasksController desktopTasksController, int i, int i2, SnapPosition snapPosition, Integer num, Integer num2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            num = null;
        }
        if ((i3 & 16) != 0) {
            num2 = null;
        }
        return desktopTasksController.isAnyTaskTiledAndVisible(i, i2, snapPosition, num, num2);
    }

    @Deprecated
    private final boolean isDesktopFirstLegacy(int i) {
        if (DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_BASED_DEFAULT_TO_DESKTOP_BUGFIX.isTrue()) {
            return DesktopFirstUtilsKt.isDisplayDesktopFirst(this.rootTaskDisplayAreaOrganizer, i);
        }
        if (!this.desktopState.enterDesktopByDefaultOnFreeformDisplay()) {
            return false;
        }
        if (i != 0) {
            return true;
        }
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
        if (displayAreaInfo != null) {
            return displayAreaInfo.configuration.windowConfiguration.getWindowingMode() == 5;
        }
        logW("isDesktopFirstLegacy cannot find DisplayAreaInfo for displayId=%d. This could happen when the display is a non-trusted virtual display.", Integer.valueOf(i));
        return false;
    }

    private final boolean isFullscreenRelaunch(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo2;
        return !this.userRepositories.getProfile(runningTaskInfo.userId).isActiveTask(runningTaskInfo.taskId) && (runningTaskInfo2 = this.shellTaskOrganizer.getRunningTaskInfo(runningTaskInfo.taskId)) != null && TaskInfoKt.isFullscreen(runningTaskInfo) && TransitionUtil.isOpeningType(i) && TaskInfoKt.isFullscreen(runningTaskInfo2) && runningTaskInfo2.displayId == runningTaskInfo.displayId;
    }

    private final boolean isIncompatibleTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return this.desktopModeCompatPolicy.isTopActivityExemptFromDesktopWindowing(runningTaskInfo);
    }

    private final boolean isOnlyVisibleNonClosingTask(int i, int i2, int i3) {
        DesktopRepository profile = this.userRepositories.getProfile(i3);
        return DesktopExperienceFlags.ENABLE_PER_DISPLAY_DESKTOP_WALLPAPER_ACTIVITY.isTrue() ? profile.isOnlyVisibleNonClosingTask(i, i2) : DesktopRepository.isOnlyVisibleNonClosingTask$default(profile, i, 0, 2, null);
    }

    private final boolean isPipAllowedInAppOps(ActivityManager.RunningTaskInfo runningTaskInfo) {
        String packageName;
        ComponentName componentName = runningTaskInfo.baseActivity;
        if (componentName == null || (packageName = componentName.getPackageName()) == null) {
            ComponentName componentName2 = runningTaskInfo.topActivity;
            packageName = componentName2 != null ? componentName2.getPackageName() : null;
            if (packageName == null) {
                ComponentName componentName3 = runningTaskInfo.origActivity;
                packageName = componentName3 != null ? componentName3.getPackageName() : null;
                if (packageName == null) {
                    ComponentName componentName4 = runningTaskInfo.realActivity;
                    packageName = componentName4 != null ? componentName4.getPackageName() : null;
                    if (packageName == null) {
                        return false;
                    }
                }
            }
        }
        try {
            return ((AppOpsManager) this.context.getSystemService("appops")).checkOpNoThrow(67, this.context.getPackageManager().getApplicationInfoAsUser(packageName, 0, runningTaskInfo.userId).uid, packageName) == 0;
        } catch (PackageManager.NameNotFoundException unused) {
            this.logW("isPipAllowedInAppOps: Failed to find applicationInfo for packageName=%s and userId=%d", packageName, Integer.valueOf(runningTaskInfo.userId));
            return false;
        }
    }

    private final boolean isTaskSnappedToHalfScreen(int i, Rect rect) {
        return Intrinsics.areEqual(getSnapBounds(i, SnapPosition.LEFT), rect) || Intrinsics.areEqual(getSnapBounds(i, SnapPosition.RIGHT), rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logI(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.i(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mOnAnimationFinishedCallback$lambda$0(DesktopTasksController desktopTasksController) {
        desktopTasksController.releaseVisualIndicator();
        return Unit.INSTANCE;
    }

    private final boolean moveBackgroundTaskToDesktop(int i, int i2, int i3, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, IBinder iBinder) {
        IBinder iBinderMoveToDesktop;
        Function1 runOnTransitionStart;
        int displayForDesk = this.userRepositories.getProfile(i3).getDisplayForDesk(i2);
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(displayForDesk);
        if (displayLayout == null) {
            return false;
        }
        RecentTasksController recentTasksController = this.recentTasksController;
        ActivityManager.RecentTaskInfo recentTaskInfoFindTaskInBackground = recentTasksController != null ? recentTasksController.findTaskInBackground(i) : null;
        if (recentTaskInfoFindTaskInBackground == null) {
            logW("moveBackgroundTaskToDesktop taskId=%d not found", Integer.valueOf(i));
            return false;
        }
        logV("moveBackgroundTaskToDesktop with taskId=%d to deskId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        ActivityManager.RecentTaskInfo recentTaskInfo = recentTaskInfoFindTaskInBackground;
        RunOnTransitStart runOnTransitStartAddDeskActivationChanges$default = addDeskActivationChanges$default(this, i2, windowContainerTransaction, recentTaskInfo, false, i3, false, 0, DesktopModeEventLogger.Companion.getEnterReason(desktopModeTransitionSource), false, 360, null);
        DesktopImmersiveController.ExitResult exitResultExitImmersiveIfApplicable = this.desktopImmersiveController.exitImmersiveIfApplicable(windowContainerTransaction, 0, Integer.valueOf(i), DesktopImmersiveController.ExitReason.TASK_LAUNCH);
        Rect initialBounds = getInitialBounds(displayLayout, recentTaskInfo, i2);
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchWindowingMode(5);
        activityOptionsMakeBasic.setLaunchBounds(initialBounds);
        activityOptionsMakeBasic.setLaunchDisplayId(displayForDesk);
        windowContainerTransaction.startTask(i, activityOptionsMakeBasic.toBundle());
        this.desktopScrimController.updateDesktopScrimIfNeeded(displayForDesk, i3, Integer.valueOf(i), Integer.valueOf(i2), initialBounds);
        if (iBinder != null) {
            iBinderMoveToDesktop = iBinder;
            invokeCallbackToOverview(iBinderMoveToDesktop, iMoveToDesktopCallback);
        } else if (remoteTransition != null) {
            int toFrontTransitionTypeOrNone = DesktopTransitionUtils.INSTANCE.getToFrontTransitionTypeOrNone(remoteTransition);
            OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(this.mainExecutor, this.transitions.getLeashManager(), remoteTransition);
            iBinderMoveToDesktop = this.transitions.startTransition(toFrontTransitionTypeOrNone, windowContainerTransaction, oneShotRemoteHandler);
            oneShotRemoteHandler.setTransition(iBinderMoveToDesktop);
        } else {
            iBinderMoveToDesktop = this.enterDesktopTaskTransitionHandler.moveToDesktop(windowContainerTransaction, desktopModeTransitionSource);
            invokeCallbackToOverview(iBinderMoveToDesktop, iMoveToDesktopCallback);
        }
        if (!this.desktopState.enableMultipleDesktops()) {
            this.desktopRemoteListener.onEnterDesktopModeTransitionStarted(this.desktopAnimationConfiguration.getToDesktopAnimationDurationMs());
        }
        if (runOnTransitStartAddDeskActivationChanges$default != null) {
            runOnTransitStartAddDeskActivationChanges$default.invoke(iBinderMoveToDesktop);
        }
        DesktopImmersiveController.ExitResult.Exit exitAsExit = exitResultExitImmersiveIfApplicable.asExit();
        if (exitAsExit == null || (runOnTransitionStart = exitAsExit.getRunOnTransitionStart()) == null) {
            return true;
        }
        runOnTransitionStart.invoke(iBinderMoveToDesktop);
        return true;
    }

    public static /* synthetic */ boolean moveBackgroundTaskToDesktop$default(DesktopTasksController desktopTasksController, int i, int i2, int i3, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, IBinder iBinder, int i4, Object obj) {
        if ((i4 & 32) != 0) {
            remoteTransition = null;
        }
        if ((i4 & 64) != 0) {
            iMoveToDesktopCallback = null;
        }
        if ((i4 & 128) != 0) {
            iBinder = null;
        }
        return desktopTasksController.moveBackgroundTaskToDesktop(i, i2, i3, windowContainerTransaction, desktopModeTransitionSource, remoteTransition, iMoveToDesktopCallback, iBinder);
    }

    private final void moveBackgroundTaskToFront(int i, int i2, RemoteTransition remoteTransition, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason) {
        int iIntValue;
        logV("moveBackgroundTaskToFront taskId=%d unminimizeReason=%s", Integer.valueOf(i), unminimizeReason);
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Integer deskIdForTask = profile.getDeskIdForTask(i);
        if (deskIdForTask != null) {
            iIntValue = deskIdForTask.intValue();
        } else {
            RecentTasksController recentTasksController = this.recentTasksController;
            int displayIdForTaskOrDefault = getDisplayIdForTaskOrDefault(recentTasksController != null ? recentTasksController.findTaskInBackground(i) : null);
            logV("background taskId=%d did not have desk associated, using default desk of displayId=%d", Integer.valueOf(i), Integer.valueOf(displayIdForTaskOrDefault));
            Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(displayIdForTaskOrDefault, i2);
            if (orCreateDefaultDeskId == null) {
                return;
            } else {
                iIntValue = orCreateDefaultDeskId.intValue();
            }
        }
        int displayForDesk = DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue() ? profile.getDisplayForDesk(iIntValue) : 0;
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchWindowingMode(5);
        activityOptionsMakeBasic.setLaunchDisplayId(displayForDesk);
        windowContainerTransaction.startTask(i, activityOptionsMakeBasic.toBundle());
        startLaunchTransition$default(this, 1, windowContainerTransaction, Integer.valueOf(i), remoteTransition, Integer.valueOf(iIntValue), displayForDesk, i2, unminimizeReason, null, activityOptionsMakeBasic.getLaunchBounds(), activityOptionsMakeBasic.getFlexibleLaunchSize(), 256, null);
    }

    private final void moveDesktopTaskToFullscreen(ActivityManager.RunningTaskInfo runningTaskInfo, int i, DesktopModeTransitionSource desktopModeTransitionSource) {
        this.snapController.removeTaskIfTiled(i, runningTaskInfo.taskId);
        moveToFullscreenWithAnimation$default(this, runningTaskInfo, runningTaskInfo.positionInParent, desktopModeTransitionSource, null, 8, null);
    }

    public static /* synthetic */ void moveFocusedTaskToDesktop$default(DesktopTasksController desktopTasksController, int i, int i2, DesktopModeTransitionSource desktopModeTransitionSource, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        desktopTasksController.moveFocusedTaskToDesktop(i, i2, desktopModeTransitionSource);
    }

    private final void moveFullscreenTaskToDesktop(ActivityManager.RunningTaskInfo runningTaskInfo, DesktopModeTransitionSource desktopModeTransitionSource) {
        if (this.desktopModeCompatPolicy.shouldDisableDesktopEntryPoints(runningTaskInfo)) {
            return;
        }
        moveTaskToDefaultDeskAndActivate$default(this, runningTaskInfo.taskId, null, desktopModeTransitionSource, null, null, null, 58, null);
    }

    private final void moveHomeTaskToTop(int i, WindowContainerTransaction windowContainerTransaction) {
        logV("moveHomeTaskToTop in displayId=%d", Integer.valueOf(i));
        ActivityManager.RunningTaskInfo homeTask = getHomeTask(i);
        if (homeTask != null) {
            windowContainerTransaction.reorder(homeTask.getToken(), true);
        }
    }

    private final boolean moveRunningTaskToDesk(ActivityManager.RunningTaskInfo runningTaskInfo, int i, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, IBinder iBinder) {
        Function1 runOnTransitionStart;
        int displayForDesk = this.userRepositories.getProfile(runningTaskInfo.userId).getDisplayForDesk(i);
        logV("moveRunningTaskToDesk taskId=%d deskId=%d displayId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i), Integer.valueOf(displayForDesk));
        exitSplitIfApplicable(windowContainerTransaction, runningTaskInfo);
        DesktopImmersiveController.ExitResult exitResultExitImmersiveIfApplicable = this.desktopImmersiveController.exitImmersiveIfApplicable(windowContainerTransaction, displayForDesk, Integer.valueOf(runningTaskInfo.taskId), DesktopImmersiveController.ExitReason.TASK_LAUNCH);
        RunOnTransitStart runOnTransitStartAddDeskActivationWithMovingTaskChanges = addDeskActivationWithMovingTaskChanges(i, windowContainerTransaction, runningTaskInfo, desktopModeTransitionSource);
        if (iBinder != null) {
            invokeCallbackToOverview(iBinder, iMoveToDesktopCallback);
        } else if (remoteTransition != null) {
            int toFrontTransitionTypeOrNone = DesktopTransitionUtils.INSTANCE.getToFrontTransitionTypeOrNone(remoteTransition);
            OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(this.mainExecutor, this.transitions.getLeashManager(), remoteTransition);
            iBinder = this.transitions.startTransition(toFrontTransitionTypeOrNone, windowContainerTransaction, oneShotRemoteHandler);
            oneShotRemoteHandler.setTransition(iBinder);
        } else {
            iBinder = this.enterDesktopTaskTransitionHandler.moveToDesktop(windowContainerTransaction, desktopModeTransitionSource);
            invokeCallbackToOverview(iBinder, iMoveToDesktopCallback);
        }
        if (!this.desktopState.enableMultipleDesktops()) {
            this.desktopRemoteListener.onEnterDesktopModeTransitionStarted(this.desktopAnimationConfiguration.getToDesktopAnimationDurationMs());
        }
        if (runOnTransitStartAddDeskActivationWithMovingTaskChanges != null) {
            runOnTransitStartAddDeskActivationWithMovingTaskChanges.invoke(iBinder);
        }
        DesktopImmersiveController.ExitResult.Exit exitAsExit = exitResultExitImmersiveIfApplicable.asExit();
        if (exitAsExit == null || (runOnTransitionStart = exitAsExit.getRunOnTransitionStart()) == null) {
            return true;
        }
        runOnTransitionStart.invoke(iBinder);
        return true;
    }

    public static /* synthetic */ boolean moveRunningTaskToDesk$default(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo, int i, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, IBinder iBinder, int i2, Object obj) {
        IBinder iBinder2;
        DesktopTasksController desktopTasksController2;
        ActivityManager.RunningTaskInfo runningTaskInfo2;
        int i3;
        DesktopModeTransitionSource desktopModeTransitionSource2;
        if ((i2 & 4) != 0) {
            windowContainerTransaction = new WindowContainerTransaction();
        }
        WindowContainerTransaction windowContainerTransaction2 = windowContainerTransaction;
        RemoteTransition remoteTransition2 = (i2 & 16) != 0 ? null : remoteTransition;
        IMoveToDesktopCallback iMoveToDesktopCallback2 = (i2 & 32) != 0 ? null : iMoveToDesktopCallback;
        if ((i2 & 64) != 0) {
            iBinder2 = null;
            runningTaskInfo2 = runningTaskInfo;
            i3 = i;
            desktopModeTransitionSource2 = desktopModeTransitionSource;
            desktopTasksController2 = desktopTasksController;
        } else {
            iBinder2 = iBinder;
            desktopTasksController2 = desktopTasksController;
            runningTaskInfo2 = runningTaskInfo;
            i3 = i;
            desktopModeTransitionSource2 = desktopModeTransitionSource;
        }
        return desktopTasksController2.moveRunningTaskToDesk(runningTaskInfo2, i3, windowContainerTransaction2, desktopModeTransitionSource2, remoteTransition2, iMoveToDesktopCallback2, iBinder2);
    }

    private final void moveSplitPairToDisplay(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        WindowContainerTransaction windowContainerTransaction;
        RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default;
        if (DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue()) {
            SplitScreenController splitScreenController = this.splitScreenController;
            if (splitScreenController == null) {
                splitScreenController = null;
            }
            if (splitScreenController.isTaskInSplitScreen(runningTaskInfo.taskId)) {
                WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                SplitScreenController splitScreenController2 = this.splitScreenController;
                if (splitScreenController2 == null) {
                    splitScreenController2 = null;
                }
                splitScreenController2.getMultiDisplayProvider().addMoveSplitPairToDisplayChanges(runningTaskInfo.displayId, i, windowContainerTransaction2, true);
                if (windowContainerTransaction2.isEmpty()) {
                    return;
                }
                int i2 = runningTaskInfo.userId;
                Integer activeDeskId = this.userRepositories.getProfile(i2).getActiveDeskId(i);
                logV("moveSplitPairToDisplay: moving split root to displayId=%d", Integer.valueOf(i));
                if (activeDeskId != null) {
                    windowContainerTransaction = windowContainerTransaction2;
                    runOnTransitStartPerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(this, windowContainerTransaction, activeDeskId, i, i2, true, null, false, false, false, false, DesktopModeEventLogger.Companion.ExitReason.TASK_MOVED_FROM_DESK, 832, null);
                } else {
                    windowContainerTransaction = windowContainerTransaction2;
                    runOnTransitStartPerformDesktopExitCleanUp$default = null;
                }
                IBinder iBinderStartTransition = this.transitions.startTransition(6, windowContainerTransaction, null);
                if (runOnTransitStartPerformDesktopExitCleanUp$default != null) {
                    iBinderStartTransition.getClass();
                    runOnTransitStartPerformDesktopExitCleanUp$default.invoke(iBinderStartTransition);
                }
            }
        }
    }

    public static /* synthetic */ boolean moveTaskToDefaultDeskAndActivate$default(DesktopTasksController desktopTasksController, int i, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, IBinder iBinder, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            windowContainerTransaction = new WindowContainerTransaction();
        }
        return desktopTasksController.moveTaskToDefaultDeskAndActivate(i, windowContainerTransaction, desktopModeTransitionSource, (i2 & 8) != 0 ? null : remoteTransition, (i2 & 16) != 0 ? null : iMoveToDesktopCallback, (i2 & 32) != 0 ? null : iBinder);
    }

    public static /* synthetic */ boolean moveTaskToDesk$default(DesktopTasksController desktopTasksController, int i, int i2, int i3, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, IBinder iBinder, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = desktopTasksController.shellController.getCurrentUserId();
        }
        int i5 = i3;
        if ((i4 & 8) != 0) {
            windowContainerTransaction = new WindowContainerTransaction();
        }
        return desktopTasksController.moveTaskToDesk(i, i2, i5, windowContainerTransaction, desktopModeTransitionSource, (i4 & 32) != 0 ? null : remoteTransition, (i4 & 64) != 0 ? null : iMoveToDesktopCallback, (i4 & 128) != 0 ? null : iBinder);
    }

    public static /* synthetic */ void moveTaskToFront$default(DesktopTasksController desktopTasksController, int i, int i2, RemoteTransition remoteTransition, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        if ((i3 & 4) != 0) {
            remoteTransition = null;
        }
        desktopTasksController.moveTaskToFront(i, i2, remoteTransition, unminimizeReason);
    }

    public static /* synthetic */ IBinder moveToDisplay$default(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, Transitions.TransitionHandler transitionHandler, DesktopModeEventLogger.Companion.EnterReason enterReason, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            rect = null;
        }
        if ((i3 & 8) != 0) {
            transitionHandler = null;
        }
        if ((i3 & 32) != 0) {
            i2 = 0;
        }
        return desktopTasksController.moveToDisplay(runningTaskInfo, i, rect, transitionHandler, enterReason, i2);
    }

    public static /* synthetic */ void moveToFullscreen$default(DesktopTasksController desktopTasksController, int i, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            remoteTransition = null;
        }
        desktopTasksController.moveToFullscreen(i, desktopModeTransitionSource, remoteTransition);
    }

    private final void moveToFullscreenWithAnimation(TaskInfo taskInfo, Point point, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition) {
        IBinder iBinderStartTransition;
        int globallyFocusedDisplayId = taskInfo.displayId;
        if (globallyFocusedDisplayId == -1) {
            globallyFocusedDisplayId = this.focusTransitionObserver.getGloballyFocusedDisplayId() != -1 ? this.focusTransitionObserver.getGloballyFocusedDisplayId() : 0;
        }
        int i = globallyFocusedDisplayId;
        logV("moveToFullscreenWithAnimation taskId=%d displayId=%d source=%s remoteTransition=%s", Integer.valueOf(taskInfo.taskId), Integer.valueOf(i), desktopModeTransitionSource, remoteTransition);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (enableAltTabKqsFlatenning.isTrue() && this.shellTaskOrganizer.getRunningTaskInfo(taskInfo.taskId) == null && (taskInfo instanceof ActivityManager.RecentTaskInfo)) {
            logV("moveToFullscreenWithAnimation taskId=%d is in background, adding start WCT", Integer.valueOf(taskInfo.taskId));
            int i2 = taskInfo.taskId;
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchWindowingMode(1);
            activityOptionsMakeBasic.setLaunchDisplayId(i);
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
            windowContainerTransaction.startTask(i2, activityOptionsMakeBasic.toBundle());
        }
        RunOnTransitStart runOnTransitStartAddMoveToFullscreenChanges$default = addMoveToFullscreenChanges$default(this, windowContainerTransaction, taskInfo, willExitDesktop(taskInfo.taskId, i, taskInfo.userId, true), i, false, null, 48, null);
        if (!isDesktopFirstLegacy(i)) {
            moveHomeTaskToTop(i, windowContainerTransaction);
            windowContainerTransaction.reorder(taskInfo.token, true);
        }
        if (remoteTransition != null) {
            int toFrontTransitionTypeOrNone = DesktopTransitionUtils.INSTANCE.getToFrontTransitionTypeOrNone(remoteTransition);
            OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(this.mainExecutor, this.transitions.getLeashManager(), remoteTransition);
            iBinderStartTransition = this.transitions.startTransition(toFrontTransitionTypeOrNone, windowContainerTransaction, oneShotRemoteHandler);
            oneShotRemoteHandler.setTransition(iBinderStartTransition);
        } else {
            iBinderStartTransition = this.exitDesktopTaskTransitionHandler.startTransition(desktopModeTransitionSource, windowContainerTransaction, point, this.mOnAnimationFinishedCallback);
        }
        if (runOnTransitStartAddMoveToFullscreenChanges$default != null) {
            iBinderStartTransition.getClass();
            runOnTransitStartAddMoveToFullscreenChanges$default.invoke(iBinderStartTransition);
        }
    }

    public static /* synthetic */ void moveToFullscreenWithAnimation$default(DesktopTasksController desktopTasksController, TaskInfo taskInfo, Point point, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, int i, Object obj) {
        if ((i & 8) != 0) {
            remoteTransition = null;
        }
        desktopTasksController.moveToFullscreenWithAnimation(taskInfo, point, desktopModeTransitionSource, remoteTransition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean moveToNextDesktopDisplay$lambda$43(DesktopTasksController desktopTasksController, int i, int i2) {
        if (desktopTasksController.desktopState.isProjectedMode() && i2 == 0) {
            desktopTasksController.logD("moveToNextDesktopDisplay: Moving to default display during projected mode.", new Object[0]);
            return true;
        }
        if (!desktopTasksController.desktopState.isDesktopModeSupportedOnDisplay(i2)) {
            desktopTasksController.logD("moveToNextDesktopDisplay: Skip displayId=%d as desktop mode is not supported.", Integer.valueOf(i2));
            return false;
        }
        List<ActivityManager.RunningTaskInfo> focusedNonDesktopTasks = desktopTasksController.getFocusedNonDesktopTasks(i2, i);
        ArrayList arrayList = new ArrayList();
        for (Object obj : focusedNonDesktopTasks) {
            if (!DesktopWallpaperActivity.Companion.isWallpaperTask((ActivityManager.RunningTaskInfo) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            desktopTasksController.logD("moveToNextDesktopDisplay: Choose displayId=%d for the next display.", Integer.valueOf(i2));
            return true;
        }
        desktopTasksController.logD("moveToNextDesktopDisplay: Skip displayId=%d as it has focused non desktop tasks %s", Integer.valueOf(i2), CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, null, 63));
        return false;
    }

    public static /* synthetic */ void moveToNextDisplay$default(DesktopTasksController desktopTasksController, int i, DesktopModeEventLogger.Companion.EnterReason enterReason, Function1 function1, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function1 = new DesktopTasksController$$ExternalSyntheticLambda2(1);
        }
        desktopTasksController.moveToNextDisplay(i, enterReason, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean moveToNextDisplay$lambda$40(int i) {
        return true;
    }

    private final void moveWallpaperActivityToBack(WindowContainerTransaction windowContainerTransaction, int i) {
        WindowContainerToken token = this.desktopWallpaperActivityTokenProvider.getToken(i);
        if (token != null) {
            logV("moveWallpaperActivityToBack", new Object[0]);
            windowContainerTransaction.reorder(token, false);
        }
    }

    public static /* synthetic */ Function1 onDesktopWindowClose$default(DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, int i, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        return desktopTasksController.onDesktopWindowClose(windowContainerTransaction, i, runningTaskInfo, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDesktopWindowClose$lambda$24(Function1 function1, RunOnTransitStart runOnTransitStart, IBinder iBinder) {
        if (function1 != null) {
            function1.invoke(iBinder);
        }
        if (runOnTransitStart != null) {
            runOnTransitStart.invoke(iBinder);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDisplayResolutionOrSizeChanging$lambda$11(int i, int i2, DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, DisplayLayout displayLayout, DisplayLayout displayLayout2, DesktopRepository desktopRepository) {
        DesktopTaskTilingState desktopTaskTilingState;
        if (i == desktopRepository.getUserId()) {
            Iterator it = CollectionsKt___CollectionsKt.toList(desktopRepository.getDeskIds(i2)).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                Set<Integer> activeTaskIdsInDesk = desktopRepository.getActiveTaskIdsInDesk(iIntValue);
                if (!activeTaskIdsInDesk.isEmpty()) {
                    Iterator<Integer> it2 = activeTaskIdsInDesk.iterator();
                    while (it2.hasNext()) {
                        int iIntValue2 = it2.next().intValue();
                        ActivityManager.RunningTaskInfo runningTaskInfo = desktopTasksController.shellTaskOrganizer.getRunningTaskInfo(iIntValue2);
                        if (runningTaskInfo != null) {
                            Integer leftTiledTask = desktopRepository.getLeftTiledTask(iIntValue);
                            if (leftTiledTask != null && iIntValue2 == leftTiledTask.intValue()) {
                                desktopTaskTilingState = DesktopTaskTilingState.LEFT;
                            } else {
                                Integer rightTiledTask = desktopRepository.getRightTiledTask(iIntValue);
                                desktopTaskTilingState = (rightTiledTask != null && iIntValue2 == rightTiledTask.intValue()) ? DesktopTaskTilingState.RIGHT : DesktopTaskTilingState.NONE;
                            }
                            applyFreeformDisplayChange$default(desktopTasksController, windowContainerTransaction, runningTaskInfo, displayLayout, displayLayout2, desktopTaskTilingState, iIntValue, null, 64, null);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        logD("onInit", new Object[0]);
        this.desksController.setBackDependency(this);
        this.launcherApps.registerCallback(this.launcherAppsCallback);
        this.shellCommandHandler.addDumpCallback(new BiConsumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.onInit.1
            @Override // java.util.function.BiConsumer
            public final void accept(PrintWriter printWriter, String str) {
                DesktopTasksController.this.dump(printWriter, str);
            }
        }, this);
        this.shellController.addUserChangeListener(this);
        this.context.registerReceiver(this.wallpaperTouchReceiver, new IntentFilter(DesktopWallpaperActivity.ACTION_WALLPAPER_TOUCH), 2);
        updateCurrentUser(ActivityManager.getCurrentUser());
        this.desktopFullscreenRequestHandler.setDesktopTasksController(this);
        this.dragToDesktopTransitionHandler.setDragToDesktopStateListener(this.dragToDesktopStateListener);
        this.recentsTransitionHandler.addTransitionStateListener(new RecentsTransitionStateListener() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.onInit.2
            @Override // com.android.wm.shell.recents.RecentsTransitionStateListener
            public void onTransitionStateChanged(int i, int i2) {
                DesktopTasksController.this.logV("Recents transition state changed: %s", RecentsTransitionStateListener.stateToString(i));
                DesktopTasksController.this.recentsTransitionState = i;
            }
        });
        this.dragAndDropController.addListener(this);
        DesksOrganizer desksOrganizer = this.desksOrganizer;
        DesktopTasksController$$ExternalSyntheticLambda5 desktopTasksController$$ExternalSyntheticLambda5 = new DesktopTasksController$$ExternalSyntheticLambda5(0);
        desktopTasksController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        desksOrganizer.addOnDesktopTaskInfoChangedListener(desktopTasksController$$ExternalSyntheticLambda5);
        DesksOrganizer desksOrganizer2 = this.desksOrganizer;
        DesktopTasksController$$ExternalSyntheticLambda5 desktopTasksController$$ExternalSyntheticLambda52 = new DesktopTasksController$$ExternalSyntheticLambda5(1);
        desktopTasksController$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        desksOrganizer2.setBackPressOnDeskListener(desktopTasksController$$ExternalSyntheticLambda52);
        this.desktopScrimController.onInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onInit$lambda$1(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo) {
        desktopTasksController.onTaskInfoChanged(runningTaskInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onInit$lambda$2(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo) {
        desktopTasksController.minimizeTask(runningTaskInfo, DesktopModeEventLogger.Companion.MinimizeReason.KEY_GESTURE);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void onRecentsInDesktopAnimationFinishing$default(DesktopTasksController desktopTasksController, IBinder iBinder, WindowContainerTransaction windowContainerTransaction, boolean z, int i, Integer num, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = desktopTasksController.shellController.getCurrentUserId();
        }
        desktopTasksController.onRecentsInDesktopAnimationFinishing(iBinder, windowContainerTransaction, z, i, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWallpaperTouch(int i) {
        logD("onWallpaperTouch: displayId=%d", Integer.valueOf(i));
        BuildersKt.launch$default(this.mainScopeImmediate, null, null, new C18331(i, null), 3);
    }

    public static /* synthetic */ RunOnTransitStart performDesktopExitCleanUp$default(DesktopTasksController desktopTasksController, WindowContainerTransaction windowContainerTransaction, Integer num, int i, int i2, boolean z, Integer num2, boolean z2, boolean z3, boolean z4, boolean z5, DesktopModeEventLogger.Companion.ExitReason exitReason, int i3, Object obj) {
        if ((i3 & 64) != 0) {
            z2 = false;
        }
        if ((i3 & 128) != 0) {
            z3 = true;
        }
        if ((i3 & 256) != 0) {
            z4 = false;
        }
        if ((i3 & 512) != 0) {
            z5 = false;
        }
        return desktopTasksController.performDesktopExitCleanUp(windowContainerTransaction, num, i, i2, z, num2, z2, z3, z4, z5, exitReason);
    }

    private final RunOnTransitStart performDesktopExitCleanupIfNeeded(int i, Integer num, int i2, int i3, WindowContainerTransaction windowContainerTransaction, Integer num2, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason) {
        if (willExitDesktop(i, i2, i3, z)) {
            return performDesktopExitCleanUp$default(this, windowContainerTransaction, num, i2, i3, true, num2, false, true, false, false, exitReason, 832, null);
        }
        return null;
    }

    public static /* synthetic */ RunOnTransitStart performDesktopExitCleanupIfNeeded$default(DesktopTasksController desktopTasksController, int i, Integer num, int i2, int i3, WindowContainerTransaction windowContainerTransaction, Integer num2, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            num = null;
        }
        return desktopTasksController.performDesktopExitCleanupIfNeeded(i, num, i2, i3, windowContainerTransaction, num2, z, exitReason);
    }

    private final void prepareForDeskActivation(int i, WindowContainerTransaction windowContainerTransaction) {
        logD("prepareForDeskActivation displayId=%d shouldShowHomeBehindDesktop=%b", Integer.valueOf(i), Boolean.valueOf(this.desktopState.getShouldShowHomeBehindDesktop()));
        moveHomeTaskToTop(i, windowContainerTransaction);
        if (this.desktopWallpaperActivityUtils.hasDesktopWallpaperActivityEnabled(i)) {
            addWallpaperActivity(i, windowContainerTransaction);
        }
    }

    public static /* synthetic */ void removeAllDesks$default(DesktopTasksController desktopTasksController, int i, DesktopModeEventLogger.Companion.ExitReason exitReason, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = desktopTasksController.shellController.getCurrentUserId();
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        desktopTasksController.removeAllDesks(i, exitReason, z, z2);
    }

    public static /* synthetic */ void removeDefaultDeskInDisplay$default(DesktopTasksController desktopTasksController, int i, int i2, DesktopModeEventLogger.Companion.ExitReason exitReason, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        desktopTasksController.removeDefaultDeskInDisplay(i, i2, exitReason);
    }

    private final void removeDesk(int i, int i2, int i3, DesktopModeEventLogger.Companion.ExitReason exitReason, boolean z, boolean z2, boolean z3) {
        WindowContainerTransaction windowContainerTransaction;
        RunOnTransitStart runOnTransitStartAddDeskRemovalChanges$default;
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue()) {
            logV("removeDesk deskId=%d from displayId=%d of userId=%d shouldEndUpAtHome=%b skipWallpaperAndHomeOrdering=%b", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(i3), Boolean.valueOf(z), Boolean.valueOf(z2));
            DesktopRepository profile = this.userRepositories.getProfile(i3);
            WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
            if (profile.isDeskActive(i2)) {
                windowContainerTransaction = windowContainerTransaction2;
                runOnTransitStartAddDeskRemovalChanges$default = performDesktopExitCleanUp$default(this, windowContainerTransaction, Integer.valueOf(i2), i, i3, true, null, true, z, z2, false, exitReason, 512, null);
            } else {
                windowContainerTransaction = windowContainerTransaction2;
                runOnTransitStartAddDeskRemovalChanges$default = addDeskRemovalChanges$default(this, windowContainerTransaction, Integer.valueOf(i2), i, i3, null, exitReason, z3, 16, null);
            }
            IBinder iBinderStartTransition = this.transitions.startTransition(2, windowContainerTransaction, null);
            if (runOnTransitStartAddDeskRemovalChanges$default != null) {
                iBinderStartTransition.getClass();
                runOnTransitStartAddDeskRemovalChanges$default.invoke(iBinderStartTransition);
            }
        }
    }

    public static /* synthetic */ void removeDesk$default(DesktopTasksController desktopTasksController, int i, int i2, DesktopModeEventLogger.Companion.ExitReason exitReason, boolean z, boolean z2, boolean z3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        int i4 = i2;
        boolean z4 = (i3 & 8) != 0 ? false : z;
        boolean z5 = (i3 & 16) != 0 ? false : z2;
        if ((i3 & 32) != 0) {
            z3 = true;
        }
        desktopTasksController.removeDesk(i, i4, exitReason, z4, z5, z3);
    }

    private final void removeHomeTask(WindowContainerTransaction windowContainerTransaction, int i) {
        logV("removeHomeTask in displayId=%d", Integer.valueOf(i));
        ActivityManager.RunningTaskInfo homeTask = getHomeTask(i);
        if (homeTask != null) {
            windowContainerTransaction.removeRootTask(homeTask.getToken());
        }
    }

    private final void removeWallpaperTask(WindowContainerTransaction windowContainerTransaction, int i) {
        WindowContainerToken token = this.desktopWallpaperActivityTokenProvider.getToken(i);
        if (token != null) {
            logV("removeWallpaperTask", new Object[0]);
            windowContainerTransaction.removeTask(token);
        }
    }

    public static /* synthetic */ void requestFloat$default(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        desktopTasksController.requestFloat(runningTaskInfo, bool);
    }

    public static /* synthetic */ void requestSplit$default(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        desktopTasksController.requestSplit(runningTaskInfo, z);
    }

    private final boolean shouldForceEnterDesktopByDesktopFirstPolicy(ActivityManager.RunningTaskInfo runningTaskInfo, int i, int i2) {
        if (!DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_BASED_DEFAULT_TO_DESKTOP_BUGFIX.isTrue()) {
            return isDesktopFirstLegacy(i2);
        }
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        boolean zIsDisplayDesktopFirst = DesktopFirstUtilsKt.isDisplayDesktopFirst(this.rootTaskDisplayAreaOrganizer, i2);
        if (DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_POLICY_IN_LPM.isTrue() && zIsDisplayDesktopFirst) {
            return false;
        }
        if (DesktopExperienceFlags.ENABLE_DESKTOP_FIRST_TOP_FULLSCREEN_BUGFIX.isTrue()) {
            boolean zIsAnyDeskActive = profile.isAnyDeskActive(i2);
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.shellTaskOrganizer.getRunningTaskInfo(this.focusTransitionObserver.getFocusedTaskIdOnDisplay(i2));
            boolean z = runningTaskInfo2 != null && TaskInfoKt.isFullscreen(runningTaskInfo2);
            boolean z2 = runningTaskInfo2 != null && runningTaskInfo2.getActivityType() == 2;
            logV("shouldForceEnterDesktopByDesktopFirstPolicy: anyDeskActive=%b isFullscreenFocused=%b isNonHomeFocused=%b", Boolean.valueOf(zIsAnyDeskActive), Boolean.valueOf(z), Boolean.valueOf(!z2));
            if (zIsDisplayDesktopFirst && !zIsAnyDeskActive && z && !z2) {
                logV("shouldForceEnterDesktopByDesktopFirstPolicy: no switch as the other fullscreen task is focused on desktop-first display#%d", Integer.valueOf(i2));
                return false;
            }
        }
        if (!zIsDisplayDesktopFirst || !isFullscreenRelaunch(runningTaskInfo, i)) {
            return zIsDisplayDesktopFirst;
        }
        logV("shouldForceEnterDesktopByDesktopFirstPolicy: no switch as fullscreen relaunch on desktop-first display#%d", Integer.valueOf(i2));
        return false;
    }

    public static /* synthetic */ boolean shouldForceEnterDesktopByDesktopFirstPolicy$default(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = runningTaskInfo.displayId;
        }
        return desktopTasksController.shouldForceEnterDesktopByDesktopFirstPolicy(runningTaskInfo, i, i2);
    }

    private final boolean shouldFreeformTaskLaunchSwitchToFullscreen(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return !isAnyDeskActive(runningTaskInfo.displayId, runningTaskInfo.userId);
    }

    private final boolean shouldFullscreenTaskLaunchSwitchToDesktop(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        if (isDesktopFirstLegacy(runningTaskInfo.displayId)) {
            boolean zShouldForceEnterDesktopByDesktopFirstPolicy$default = shouldForceEnterDesktopByDesktopFirstPolicy$default(this, runningTaskInfo, i, 0, 4, null);
            logV("shouldFullscreenTaskLaunchSwitchToDesktop, forceEnterDesktop=%b", Boolean.valueOf(zShouldForceEnterDesktopByDesktopFirstPolicy$default));
            return zShouldForceEnterDesktopByDesktopFirstPolicy$default;
        }
        boolean zIsAnyDeskActive = isAnyDeskActive(runningTaskInfo.displayId, runningTaskInfo.userId);
        logV("shouldFullscreenTaskLaunchSwitchToDesktop, isAnyDeskActive=%b", Boolean.valueOf(zIsAnyDeskActive));
        return zIsAnyDeskActive;
    }

    private final boolean shouldHandleTaskClosing(TransitionRequestInfo transitionRequestInfo) {
        if (!DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_WALLPAPER_ACTIVITY.isTrue() || !TransitionUtil.isClosingType(transitionRequestInfo.getType()) || transitionRequestInfo.getTriggerTask() == null) {
            return false;
        }
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        return triggerTask == null || triggerTask.getActivityType() != 2;
    }

    public static /* synthetic */ void showDesktopApps$default(DesktopTasksController desktopTasksController, int i, int i2, RemoteTransition remoteTransition, Integer num, DesktopModeTransitionSource desktopModeTransitionSource, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        desktopTasksController.showDesktopApps(i, i2, (i3 & 4) != 0 ? null : remoteTransition, (i3 & 8) != 0 ? null : num, desktopModeTransitionSource);
    }

    public static /* synthetic */ void startLaunchIntentTransition$default(DesktopTasksController desktopTasksController, PendingIntent pendingIntent, Bundle bundle, int i, int i2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        desktopTasksController.startLaunchIntentTransition(pendingIntent, bundle, i, i2);
    }

    public static /* synthetic */ IBinder startLaunchTransition$default(DesktopTasksController desktopTasksController, int i, WindowContainerTransaction windowContainerTransaction, Integer num, RemoteTransition remoteTransition, Integer num2, int i2, int i3, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason, DragEvent dragEvent, Rect rect, boolean z, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            remoteTransition = null;
        }
        if ((i4 & 128) != 0) {
            unminimizeReason = DesktopModeEventLogger.Companion.UnminimizeReason.UNKNOWN;
        }
        if ((i4 & 256) != 0) {
            dragEvent = null;
        }
        if ((i4 & 512) != 0) {
            rect = null;
        }
        if ((i4 & 1024) != 0) {
            z = false;
        }
        return desktopTasksController.startLaunchTransition(i, windowContainerTransaction, num, remoteTransition, num2, i2, i3, unminimizeReason, dragEvent, rect, z);
    }

    private final boolean taskContainsDragAndDropCookie(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ArrayList arrayList = runningTaskInfo.launchCookies;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (Intrinsics.areEqual((IBinder) obj, this.dragAndDropFullscreenCookie)) {
                return true;
            }
        }
        return false;
    }

    private final boolean taskDisplaySupportDesktopMode(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return this.desktopState.isDesktopModeSupportedOnDisplay(runningTaskInfo.displayId);
    }

    public static /* synthetic */ void toggleFocusedTaskFullscreenState$default(DesktopTasksController desktopTasksController, int i, int i2, DesktopModeTransitionSource desktopModeTransitionSource, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = desktopTasksController.shellController.getCurrentUserId();
        }
        desktopTasksController.toggleFocusedTaskFullscreenState(i, i2, desktopModeTransitionSource);
    }

    private final void updateCurrentUser(int i) {
        this.snapController.onUserChange(i);
    }

    private final boolean willExitDesktop(int i, int i2, int i3, boolean z) {
        if (z) {
            return true;
        }
        return isOnlyVisibleNonClosingTask(i, i2, i3) && i2 == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void activateDesk(int r19, int r20, android.window.RemoteTransition r21, java.lang.Integer r22, com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.EnterReason r23) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.activateDesk(int, int, android.window.RemoteTransition, java.lang.Integer, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason):void");
    }

    public final void activateNextDesk(int i, int i2, DesktopModeEventLogger.Companion.EnterReason enterReason) {
        int globallyFocusedDisplayId;
        if (i != -1) {
            globallyFocusedDisplayId = i;
        } else {
            if (this.focusTransitionObserver.getGloballyFocusedDisplayId() == -1) {
                logW("activateNextDesk no valid display found", new Object[0]);
                return;
            }
            globallyFocusedDisplayId = this.focusTransitionObserver.getGloballyFocusedDisplayId();
        }
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        Integer activeDeskId = profile.getActiveDeskId(globallyFocusedDisplayId);
        if (activeDeskId == null) {
            logV("activateNextDesk no active desk in display=%d", Integer.valueOf(globallyFocusedDisplayId));
            return;
        }
        Integer nextDeskId = profile.getNextDeskId(activeDeskId.intValue());
        if (nextDeskId == null) {
            logV("activateNextDesk no next desk before deskId=%d in display=%d", activeDeskId, Integer.valueOf(globallyFocusedDisplayId));
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        RunOnTransitStart runOnTransitStartAddDeskActivationChanges$default = addDeskActivationChanges$default(this, nextDeskId.intValue(), windowContainerTransaction, null, false, i2, false, 0, enterReason, false, 364, null);
        logV("activateNextDesk from deskId=%d to deskId=%d", activeDeskId, nextDeskId);
        runOnTransitStartAddDeskActivationChanges$default.invoke(this.deskSwitchTransitionHandler.startTransition(windowContainerTransaction, i2, i, activeDeskId.intValue(), nextDeskId.intValue()));
    }

    public final void activatePreviousDesk(int i, int i2, DesktopModeEventLogger.Companion.EnterReason enterReason) {
        int globallyFocusedDisplayId;
        if (i != -1) {
            globallyFocusedDisplayId = i;
        } else {
            if (this.focusTransitionObserver.getGloballyFocusedDisplayId() == -1) {
                logW("activatePreviousDesk no valid display found", new Object[0]);
                return;
            }
            globallyFocusedDisplayId = this.focusTransitionObserver.getGloballyFocusedDisplayId();
        }
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        Integer activeDeskId = profile.getActiveDeskId(globallyFocusedDisplayId);
        if (activeDeskId == null) {
            logV("activatePreviousDesk no active desk in display=%d", Integer.valueOf(globallyFocusedDisplayId));
            return;
        }
        Integer previousDeskId = profile.getPreviousDeskId(activeDeskId.intValue());
        if (previousDeskId == null) {
            logV("activatePreviousDesk no previous desk before deskId=%d in display=%d", activeDeskId, Integer.valueOf(globallyFocusedDisplayId));
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        RunOnTransitStart runOnTransitStartAddDeskActivationChanges$default = addDeskActivationChanges$default(this, previousDeskId.intValue(), windowContainerTransaction, null, false, i2, false, 0, enterReason, false, 364, null);
        logV("activatePreviousDesk from deskId=%d to deskId=%d", activeDeskId, previousDeskId);
        runOnTransitStartAddDeskActivationChanges$default.invoke(this.deskSwitchTransitionHandler.startTransition(windowContainerTransaction, i2, i, activeDeskId.intValue(), previousDeskId.intValue()));
    }

    public final RunOnTransitStart addDeskActivationChanges(int i, WindowContainerTransaction windowContainerTransaction, TaskInfo taskInfo, boolean z, int i2, boolean z2, int i3, DesktopModeEventLogger.Companion.EnterReason enterReason, boolean z3) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        Integer num = null;
        Integer numValueOf = taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null;
        logV("addDeskActivationChanges newTaskId=%d deskId=%d displayId=%d userId=%d", taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null, Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(i2));
        prepareForDeskActivation(i3, windowContainerTransaction);
        this.deskDeactivationFromOverviewScheduler.cancel(i, i3, i2);
        DesksOrganizer.activateDesk$default(this.desksOrganizer, windowContainerTransaction, i, false, 4, null);
        Integer num2 = numValueOf;
        DesktopScrimController.updateDesktopScrimIfNeeded$default(this.desktopScrimController, i3, i2, null, Integer.valueOf(i), null, 20, null);
        List<Integer> expandedTasksIdsInDeskOrdered = profile.getExpandedTasksIdsInDeskOrdered(i);
        Integer taskIdToMinimize = getTaskIdToMinimize(expandedTasksIdsInDeskOrdered, num2, z3);
        if (taskIdToMinimize != null && (runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(taskIdToMinimize.intValue())) != null) {
            this.desksOrganizer.minimizeTask(windowContainerTransaction, i, runningTaskInfo);
        }
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : expandedTasksIdsInDeskOrdered) {
                int iIntValue = ((Number) obj).intValue();
                if (taskIdToMinimize == null || iIntValue != taskIdToMinimize.intValue()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = CollectionsKt___CollectionsKt.reversed(arrayList).iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                ActivityManager.RunningTaskInfo runningTaskInfo2 = this.shellTaskOrganizer.getRunningTaskInfo(iIntValue2);
                DesksOrganizer desksOrganizer = this.desksOrganizer;
                if (runningTaskInfo2 == null) {
                    windowContainerTransaction.startTask(iIntValue2, DesktopModeUtils.createActivityOptionsForStartTask(i, desksOrganizer).toBundle());
                } else {
                    desksOrganizer.reorderTaskToFront(windowContainerTransaction, i, runningTaskInfo2);
                }
            }
        }
        Integer activeDeskId = profile.getActiveDeskId(i3);
        if (activeDeskId != null && activeDeskId.intValue() != i) {
            num = activeDeskId;
        }
        return new AnonymousClass3(num2, i2, i3, i, enterReason, this, taskIdToMinimize, taskInfo, addDeskDeactivationChanges(windowContainerTransaction, num, i2, i3, z2, DesktopModeEventLogger.Companion.ExitReason.RETURN_HOME_OR_OVERVIEW));
    }

    public final void addDeskChangeListener(DesktopRepository.DeskChangeListener deskChangeListener, Executor executor) {
        this.userRepositories.getCurrent().addDeskChangeListener(deskChangeListener, executor);
    }

    public final void addMoveTaskToFrontChanges(WindowContainerTransaction windowContainerTransaction, Integer num, ActivityManager.RunningTaskInfo runningTaskInfo) {
        logV("addMoveTaskToFrontChanges taskId=%d deskId=%s", Integer.valueOf(runningTaskInfo.taskId), num != null ? num.toString() : null);
        if (this.snapController.moveTaskToFrontIfTiled(runningTaskInfo)) {
            return;
        }
        if (num == null) {
            windowContainerTransaction.reorder(runningTaskInfo.token, true, true).getClass();
        } else {
            this.desksOrganizer.reorderTaskToFront(windowContainerTransaction, num.intValue(), runningTaskInfo);
        }
    }

    public final void addMoveToBubbleFromDesktopChange(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder) {
        int i = runningTaskInfo.taskId;
        int i2 = runningTaskInfo.displayId;
        this.snapController.removeTaskIfTiled(i2, i);
        if (this.desktopConfig.useDesktopOverrideDensity()) {
            windowContainerTransaction.setDensityDpi(runningTaskInfo.token, getDefaultDensityDpi());
        }
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i2);
        displayAreaInfo.getClass();
        if (!BubbleFlagHelper.enableRootTaskForBubble()) {
            windowContainerTransaction.reparent(runningTaskInfo.token, displayAreaInfo.token, true);
        } else if (enableAltTabKqsFlatenning.isTrue()) {
            windowContainerTransaction.reorder(runningTaskInfo.token, true);
        }
        int i3 = runningTaskInfo.userId;
        DesktopRepository profile = this.userRepositories.getProfile(i3);
        Integer deskIdForTask = profile.getDeskIdForTask(runningTaskInfo.taskId);
        if (deskIdForTask == null) {
            deskIdForTask = enableAltTabKqsFlatenning.isTrue() ? profile.getActiveDeskId(i2) : null;
        }
        if (willExitDesktop(runningTaskInfo.taskId, i2, runningTaskInfo.userId, false)) {
            RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(this, windowContainerTransaction, deskIdForTask, i2, i3, true, deskIdForTask != null ? profile.isOnlyTaskInDesk(runningTaskInfo.taskId, deskIdForTask.intValue()) : false ? Integer.valueOf(runningTaskInfo.taskId) : null, false, false, false, false, DesktopModeEventLogger.Companion.ExitReason.ENTER_BUBBLE, 832, null);
            if (runOnTransitStartPerformDesktopExitCleanUp$default != null) {
                runOnTransitStartPerformDesktopExitCleanUp$default.invoke(iBinder);
            }
        }
    }

    public final Rect addMoveToDeskTaskChanges(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        int displayForDesk = profile.getDisplayForDesk(i);
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(displayForDesk);
        if (displayLayout == null) {
            return null;
        }
        logV("addMoveToDeskTaskChanges taskId=%d deskId=%d displayId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i), Integer.valueOf(displayForDesk));
        Rect inheritedExistingTaskBounds = DesktopModeUtils.getInheritedExistingTaskBounds(profile, this.shellTaskOrganizer, runningTaskInfo, i);
        if (inheritedExistingTaskBounds == null) {
            inheritedExistingTaskBounds = getInitialBounds(displayLayout, runningTaskInfo, i);
        }
        windowContainerTransaction.setBounds(runningTaskInfo.token, inheritedExistingTaskBounds);
        DesksOrganizer.moveTaskToDesk$default(this.desksOrganizer, windowContainerTransaction, i, runningTaskInfo, false, 8, null);
        if (this.desktopConfig.useDesktopOverrideDensity()) {
            windowContainerTransaction.setDensityDpi(runningTaskInfo.token, this.desktopConfig.getDesktopDensityOverride());
        }
        return inheritedExistingTaskBounds;
    }

    public final RunOnTransitStart addMoveToDisplayChanges(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, DesktopModeEventLogger.Companion.EnterReason enterReason, int i2) {
        ActivityManager.RunningTaskInfo runningTaskInfo2;
        WindowContainerTransaction windowContainerTransaction2;
        final RunOnTransitStart runOnTransitStartAddMoveToFullscreenChanges$default;
        logV("addMoveToDisplayChanges: taskId=%d displayId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i));
        RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default = null;
        final RunOnTransitStart runOnTransitStart = null;
        if (runningTaskInfo.displayId == i) {
            logD("addMoveToDisplayChanges: task already on display %d", Integer.valueOf(i));
            return null;
        }
        SplitScreenController splitScreenController = this.splitScreenController;
        if (splitScreenController == null) {
            splitScreenController = null;
        }
        if (splitScreenController.isTaskInSplitScreen(runningTaskInfo.taskId)) {
            moveSplitPairToDisplay(runningTaskInfo, i);
            return null;
        }
        if (this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i) == null) {
            logW("addMoveToDisplayChanges: display not found", new Object[0]);
            return null;
        }
        int i3 = runningTaskInfo.userId;
        DesktopRepository profile = this.userRepositories.getProfile(i3);
        if (this.desktopState.isProjectedMode() && i == 0) {
            logV("addMoveToDisplayChanges: moving task to default display during projected mode", new Object[0]);
            windowContainerTransaction2 = windowContainerTransaction;
            runOnTransitStartAddMoveToFullscreenChanges$default = addMoveToFullscreenChanges$default(this, windowContainerTransaction2, runningTaskInfo, willExitDesktop(runningTaskInfo.taskId, runningTaskInfo.displayId, i3, false), i, false, null, 48, null);
            runningTaskInfo2 = runningTaskInfo;
        } else {
            Integer defaultDeskId = profile.getDefaultDeskId(i);
            if (defaultDeskId == null) {
                logW("addMoveToDisplayChanges: desk not found for display: %d", Integer.valueOf(i));
                return null;
            }
            this.snapController.removeTaskIfTiled(runningTaskInfo.displayId, runningTaskInfo.taskId);
            if (runningTaskInfo.isFreeform()) {
                DesksOrganizer.moveTaskToDesk$default(this.desksOrganizer, windowContainerTransaction, defaultDeskId.intValue(), runningTaskInfo, false, 8, null);
                if (rect != null) {
                    windowContainerTransaction.setBounds(runningTaskInfo.token, rect);
                } else {
                    applyFreeformDisplayChange$default(this, windowContainerTransaction, runningTaskInfo, this.displayController.getDisplayLayout(i), this.displayController.getDisplayLayout(runningTaskInfo.displayId), DesktopTaskTilingState.NONE, defaultDeskId.intValue(), null, 64, null);
                }
            } else {
                if (this.desktopModeCompatPolicy.shouldDisableDesktopEntryPoints(runningTaskInfo)) {
                    logW("addMoveToDisplayChanges: do nothing because the desktop entry points should be disabled for the focused task", new Object[0]);
                    return null;
                }
                addMoveToDeskTaskChanges(windowContainerTransaction, runningTaskInfo, defaultDeskId.intValue());
            }
            RunOnTransitStart runOnTransitStartAddDeskActivationChanges$default = addDeskActivationChanges$default(this, defaultDeskId.intValue(), windowContainerTransaction, runningTaskInfo, false, i3, false, 0, enterReason, false, 360, null);
            int i4 = runningTaskInfo.displayId;
            Integer deskIdForTask = profile.getDeskIdForTask(runningTaskInfo.taskId);
            boolean zIsOnlyTaskInDesk = deskIdForTask != null ? profile.isOnlyTaskInDesk(runningTaskInfo.taskId, deskIdForTask.intValue()) : false;
            if (willExitDesktop(runningTaskInfo.taskId, i4, i3, false)) {
                runningTaskInfo2 = runningTaskInfo;
                windowContainerTransaction2 = windowContainerTransaction;
                runOnTransitStartPerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(this, windowContainerTransaction2, deskIdForTask, i4, i3, true, zIsOnlyTaskInDesk ? Integer.valueOf(runningTaskInfo.taskId) : null, false, true, false, false, DesktopModeEventLogger.Companion.ExitReason.TASK_MOVED_FROM_DESK, 832, null);
            } else {
                runningTaskInfo2 = runningTaskInfo;
                windowContainerTransaction2 = windowContainerTransaction;
            }
            runOnTransitStartAddMoveToFullscreenChanges$default = runOnTransitStartPerformDesktopExitCleanUp$default;
            runOnTransitStart = runOnTransitStartAddDeskActivationChanges$default;
        }
        windowContainerTransaction2.reorder(runningTaskInfo2.token, true, true);
        return new RunOnTransitStart() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.addMoveToDisplayChanges.1
            @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
            public final void invoke(IBinder iBinder) {
                RunOnTransitStart runOnTransitStart2 = runOnTransitStartAddMoveToFullscreenChanges$default;
                if (runOnTransitStart2 != null) {
                    runOnTransitStart2.invoke(iBinder);
                }
                RunOnTransitStart runOnTransitStart3 = runOnTransitStart;
                if (runOnTransitStart3 != null) {
                    runOnTransitStart3.invoke(iBinder);
                }
            }
        };
    }

    public final RunOnTransitStart addMoveToFullscreenChanges(WindowContainerTransaction windowContainerTransaction, final TaskInfo taskInfo, boolean z, int i, boolean z2, final DesktopModeEventLogger.Companion.ExitReason exitReason) {
        int displayForDesk = taskInfo.displayId;
        if (displayForDesk == -1) {
            displayForDesk = i;
        }
        logV("addMoveToFullscreenChanges taskId=%d sourceDisplayId=%d destinationDisplayId=%d willExitDesktop=%b", Integer.valueOf(taskInfo.taskId), Integer.valueOf(displayForDesk), Integer.valueOf(i), Boolean.valueOf(z));
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(i);
        displayAreaInfo.getClass();
        if (!z2) {
            windowContainerTransaction.setWindowingMode(taskInfo.token, displayAreaInfo.configuration.windowConfiguration.getWindowingMode() == 1 ? 0 : 1);
        }
        windowContainerTransaction.setBounds(taskInfo.token, new Rect());
        if (this.desktopConfig.useDesktopOverrideDensity()) {
            windowContainerTransaction.setDensityDpi(taskInfo.token, getDefaultDensityDpi());
        }
        windowContainerTransaction.reparent(taskInfo.token, displayAreaInfo.token, true);
        if (displayForDesk != i) {
            windowContainerTransaction.reorder(taskInfo.token, true, true);
        }
        int i2 = taskInfo.userId;
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        Integer deskIdForTask = profile.getDeskIdForTask(taskInfo.taskId);
        final RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default = null;
        if (deskIdForTask == null) {
            deskIdForTask = enableAltTabKqsFlatenning.isTrue() ? profile.getActiveDeskId(i) : null;
        }
        if (z) {
            if (deskIdForTask != null) {
                displayForDesk = profile.getDisplayForDesk(deskIdForTask.intValue());
            }
            runOnTransitStartPerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(this, windowContainerTransaction, deskIdForTask, displayForDesk, i2, true, deskIdForTask != null ? profile.isOnlyTaskInDesk(taskInfo.taskId, deskIdForTask.intValue()) : false ? Integer.valueOf(taskInfo.taskId) : null, false, i != taskInfo.displayId, false, false, exitReason, 832, null);
        }
        return new RunOnTransitStart() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.addMoveToFullscreenChanges.1
            @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
            public final void invoke(IBinder iBinder) {
                RunOnTransitStart runOnTransitStart = runOnTransitStartPerformDesktopExitCleanUp$default;
                if (runOnTransitStart != null) {
                    runOnTransitStart.invoke(iBinder);
                }
                if (exitReason == DesktopModeEventLogger.Companion.ExitReason.CLIENT_REQUEST_ENTER_FULLSCREEN) {
                    this.addPendingClientEnterFullscreenFromDesktopTransition(iBinder, taskInfo.taskId);
                }
            }
        };
    }

    public final void addVisibleTasksListener(DesktopRepository.VisibleTasksListener visibleTasksListener, Executor executor) {
        this.userRepositories.getCurrent().addVisibleTasksListener(visibleTasksListener, executor);
    }

    public final void animateDesktopChange(IBinder iBinder, TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (this.desktopImmersiveController.isImmersiveChange(iBinder, change)) {
            this.desktopImmersiveController.animateResizeChange(change, transaction, transaction2, transitionFinishCallback);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Only immersive changes support desktop mixed transitions");
        }
    }

    @Deprecated
    public final boolean canCreateDesks() {
        return canCreateDesks$default(this, 0, 1, null);
    }

    public final void cancelDragToDesktop(ActivityManager.RunningTaskInfo runningTaskInfo) {
        logV("cancelDragToDesktop taskId=%d", Integer.valueOf(runningTaskInfo.taskId));
        SplitScreenController splitScreenController = this.splitScreenController;
        if (splitScreenController == null) {
            splitScreenController = null;
        }
        this.dragToDesktopTransitionHandler.cancelDragToDesktopTransition(splitScreenController.isTaskInSplitScreen(runningTaskInfo.taskId) ? DragToDesktopTransitionHandler.CancelState.CANCEL_SPLIT_TO_FULLSCREEN : DragToDesktopTransitionHandler.CancelState.STANDARD_CANCEL);
    }

    public final CloseTaskResult closeTask(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        int i = runningTaskInfo.taskId;
        DesktopExperienceFlags desktopExperienceFlags = DesktopExperienceFlags.CLOSE_FULLSCREEN_AND_SPLITSCREEN_KEYBOARD_SHORTCUT;
        if (desktopExperienceFlags.isTrue() && this.lockTaskChangeListener.isTaskLocked()) {
            Integer numValueOf = Integer.valueOf(i);
            CloseTaskResult closeTaskResult = CloseTaskResult.NOT_CLOSED_TASK_LOCKED;
            logW("closeTask(taskId=%d): %s", numValueOf, closeTaskResult);
            return closeTaskResult;
        }
        SplitScreenController splitScreenController = this.splitScreenController;
        if (splitScreenController == null) {
            splitScreenController = null;
        }
        if (splitScreenController.isTaskInSplitScreen(i)) {
            SplitScreenController splitScreenController2 = this.splitScreenController;
            (splitScreenController2 != null ? splitScreenController2 : null).closeTask(i);
            Integer numValueOf2 = Integer.valueOf(i);
            CloseTaskResult closeTaskResult2 = CloseTaskResult.CLOSE_REQUESTED_SPLIT_SCREEN;
            logI("closeTask(taskId=%d): %s", numValueOf2, closeTaskResult2);
            return closeTaskResult2;
        }
        if (!isDesktopTask(runningTaskInfo)) {
            if (!desktopExperienceFlags.isTrue() || runningTaskInfo.getWindowingMode() != 1) {
                Integer numValueOf3 = Integer.valueOf(i);
                CloseTaskResult closeTaskResult3 = CloseTaskResult.NOT_CLOSED_UNKNOWN_TASK;
                logW("closeTask(taskId=%d): %s", numValueOf3, closeTaskResult3);
                return closeTaskResult3;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.removeTask(runningTaskInfo.token);
            this.transitions.startTransition(2, windowContainerTransaction, null);
            Integer numValueOf4 = Integer.valueOf(i);
            CloseTaskResult closeTaskResult4 = CloseTaskResult.CLOSED_FULLSCREEN;
            logI("closeTask(taskId=%d): %s", numValueOf4, closeTaskResult4);
            return closeTaskResult4;
        }
        if (this.userRepositories.getProfile(runningTaskInfo.userId).isMinimizedTask(runningTaskInfo.taskId)) {
            Integer numValueOf5 = Integer.valueOf(i);
            CloseTaskResult closeTaskResult5 = CloseTaskResult.NOT_CLOESD_MINIMIZED;
            logW("closeTask(taskId=%d): %s", numValueOf5, closeTaskResult5);
            return closeTaskResult5;
        }
        WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        Function1 function1OnDesktopWindowClose = onDesktopWindowClose(windowContainerTransaction2, runningTaskInfo.displayId, runningTaskInfo, z);
        windowContainerTransaction2.removeTask(runningTaskInfo.token);
        IBinder iBinderStartRemoveTransition = getFreeformTaskTransitionStarter().startRemoveTransition(windowContainerTransaction2);
        if (iBinderStartRemoveTransition != null && function1OnDesktopWindowClose != null) {
            function1OnDesktopWindowClose.invoke(iBinderStartRemoveTransition);
        }
        Integer numValueOf6 = Integer.valueOf(i);
        CloseTaskResult closeTaskResult6 = CloseTaskResult.CLOSED_DESKTOP;
        logI("closeTask(taskId=%d): %s", numValueOf6, closeTaskResult6);
        return closeTaskResult6;
    }

    @Deprecated
    public final void createDesk(int i, int i2, boolean z, boolean z2, DesktopModeEventLogger.Companion.EnterReason enterReason, Function1 function1) {
        this.desksController.createDesk(i, i2, z, z2, enterReason, function1);
    }

    public final Object createDeskSuspending(int i, int i2, boolean z, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        createDesk$default(this, i, i2, z, false, null, new Function1() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$createDeskSuspending$2$1
            public final void invoke(int i3) {
                safeContinuation.resumeWith(Result.m10817constructorimpl(Integer.valueOf(i3)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return Unit.INSTANCE;
            }
        }, 24, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final ExternalInterfaceBinder createExternalInterface() {
        return new IDesktopModeImpl(this.shellController, this.transitionStateHolder, this, this.desktopRemoteListener);
    }

    public final boolean doesTaskMaximizedOrSnapped(int i, Rect rect) {
        boolean zIsTaskSnappedToHalfScreen = isTaskSnappedToHalfScreen(i, rect);
        boolean zIsMaximizedToStableBoundsEdges = isMaximizedToStableBoundsEdges(i, rect);
        logD("isTaskSnappedToHalfScreen(taskInfo) = %b", Boolean.valueOf(zIsTaskSnappedToHalfScreen));
        logD("isMaximizedToStableBoundsEdges(taskInfo, stableBounds) = %b", Boolean.valueOf(zIsMaximizedToStableBoundsEdges));
        return zIsTaskSnappedToHalfScreen || zIsMaximizedToStableBoundsEdges;
    }

    public final void enterFullscreen(int i, int i2, DesktopModeTransitionSource desktopModeTransitionSource) {
        ActivityManager.RunningTaskInfo focusedDesktopTask = getFocusedDesktopTask(i, i2);
        if (focusedDesktopTask != null) {
            moveDesktopTaskToFullscreen(focusedDesktopTask, i, desktopModeTransitionSource);
        }
    }

    public final void enterSplit(int i, int i2, boolean z) {
        ActivityManager.RunningTaskInfo focusedDesktopTask = getFocusedDesktopTask(i, i2);
        if (focusedDesktopTask != null) {
            requestSplit(focusedDesktopTask, z);
        }
    }

    @Deprecated
    public final Integer getActiveDeskId(int i) {
        return getActiveDeskId$default(this, i, 0, 2, null);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.context;
    }

    public final DesktopScrimController getDesktopScrimController() {
        return this.desktopScrimController;
    }

    public final int getDraggingTaskId() {
        return this.dragToDesktopTransitionHandler.getDraggingTaskId();
    }

    public final List<ActivityManager.RunningTaskInfo> getExcludedFromProjectedRestoreTasks(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getFocusedNonDesktopTasks(i, i2));
        TaskInfo pipTaskInfo = this.pipTransitionState.get().getPipTaskInfo();
        if (pipTaskInfo != null && (pipTaskInfo instanceof ActivityManager.RunningTaskInfo)) {
            arrayList.add(pipTaskInfo);
        }
        return arrayList;
    }

    public final List<ActivityManager.RunningTaskInfo> getFocusedNonDesktopTasks(int i, int i2) {
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        ArrayList<ActivityManager.RunningTaskInfo> runningTasks = this.shellTaskOrganizer.getRunningTasks(i);
        ArrayList arrayList = new ArrayList();
        int size = runningTasks.size();
        int i3 = 0;
        while (i3 < size) {
            ActivityManager.RunningTaskInfo runningTaskInfo = runningTasks.get(i3);
            i3++;
            ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
            boolean z = runningTaskInfo2.isFocused;
            boolean z2 = (profile.isActiveTask(runningTaskInfo2.taskId) || profile.getAllDeskIds().contains(Integer.valueOf(runningTaskInfo2.taskId))) ? false : true;
            boolean z3 = runningTaskInfo2.getActivityType() == 2;
            if (z && z2 && !z3) {
                arrayList.add(runningTaskInfo);
            }
        }
        return arrayList;
    }

    public final FreeformTaskTransitionStarter getFreeformTaskTransitionStarter() {
        FreeformTaskTransitionStarter freeformTaskTransitionStarter = this.freeformTaskTransitionStarter;
        if (freeformTaskTransitionStarter != null) {
            return freeformTaskTransitionStarter;
        }
        return null;
    }

    @VisibleForTesting
    public final Rect getInitialBounds(DisplayLayout displayLayout, TaskInfo taskInfo, int i) {
        boolean zApplyLayoutGravityIfNeeded;
        DesktopRepository profile = this.userRepositories.getProfile(taskInfo.userId);
        this.displayController.getDisplayContext(profile.getDisplayForDesk(i));
        int iFreeformCaptionInsets = DesktopModeUtils.freeformCaptionInsets(taskInfo, displayLayout);
        Rect rectCalculateRememberedBounds = calculateRememberedBounds(profile, DesktopModeUtils.getComponentNameForRememberedBounds(taskInfo), displayLayout, taskInfo);
        Rect rectCalculateInitialBounds$default = rectCalculateRememberedBounds == null ? DesktopModeUtils.calculateInitialBounds$default(displayLayout, taskInfo, 0.0f, iFreeformCaptionInsets, null, 20, null) : rectCalculateRememberedBounds;
        if (profile.isActiveTask(taskInfo.taskId)) {
            zApplyLayoutGravityIfNeeded = false;
        } else {
            Rect rect = new Rect();
            displayLayout.getStableBoundsForDesktopMode(rect);
            zApplyLayoutGravityIfNeeded = DesktopTaskPositionKt.applyLayoutGravityIfNeeded(taskInfo, rectCalculateInitialBounds$default, rect);
        }
        if (!zApplyLayoutGravityIfNeeded) {
            DesktopModeUtils.cascadeWindow$default(this.context, this.recentTasksController, profile, this.shellTaskOrganizer, rectCalculateInitialBounds$default, displayLayout, i, null, rectCalculateRememberedBounds != null, 128, null);
        }
        return rectCalculateInitialBounds$default;
    }

    public final OnDeskRemovedListener getOnDeskRemovedListener() {
        return this.onDeskRemovedListener;
    }

    @VisibleForTesting
    public final DesktopModeVisualIndicator getOrCreateVisualIndicator(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, int i, DesktopModeVisualIndicator.DragStartState dragStartState) {
        DesktopModeVisualIndicator.DragStartState dragStartState2;
        int i2;
        Context displayContext;
        DesktopModeVisualIndicator desktopModeVisualIndicator = this.visualIndicator;
        if (desktopModeVisualIndicator != null) {
            dragStartState2 = dragStartState;
            if ((desktopModeVisualIndicator != null ? desktopModeVisualIndicator.getDragStartState() : null) != dragStartState2) {
                logE("Visual indicator from previous motion event was never released", new Object[0]);
                releaseVisualIndicator();
            }
        } else {
            dragStartState2 = dragStartState;
        }
        DesktopModeVisualIndicator desktopModeVisualIndicator2 = this.visualIndicator;
        if (desktopModeVisualIndicator2 == null) {
            ShellExecutor shellExecutor = this.desktopExecutor;
            ShellExecutor shellExecutor2 = this.mainExecutor;
            SyncTransactionQueue syncTransactionQueue = this.syncQueue;
            DisplayController displayController = this.displayController;
            if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue()) {
                i2 = i;
                displayContext = this.displayController.getDisplayContext(i2);
            } else {
                i2 = i;
                displayContext = this.context;
            }
            Context context = displayContext;
            RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
            BubbleController bubbleController = (BubbleController) OptionalsKt.getOrNull(this.bubbleController);
            desktopModeVisualIndicator2 = new DesktopModeVisualIndicator(shellExecutor, shellExecutor2, syncTransactionQueue, runningTaskInfo, displayController, context, surfaceControl, rootTaskDisplayAreaOrganizer, dragStartState2, bubbleController != null ? bubbleController.getBubbleDropTargetBoundsProvider() : null, this.snapController, i2);
        }
        if (this.visualIndicator == null) {
            this.visualIndicator = desktopModeVisualIndicator2;
        }
        return desktopModeVisualIndicator2;
    }

    public final PreserveDisplayRequestHandler getPreserveDisplayRequestHandler() {
        return this.preserveDisplayRequestHandler;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mainExecutor;
    }

    public final int getTaskWindowingMode(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo != null) {
            return runningTaskInfo.getWindowingMode();
        }
        return 0;
    }

    public final int getTopTask(int i, int i2, Integer num) {
        Object obj;
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        Integer activeDeskId = profile.getActiveDeskId(i);
        if (activeDeskId != null) {
            List<Integer> expandedTasksIdsInDeskOrdered = profile.getExpandedTasksIdsInDeskOrdered(activeDeskId.intValue());
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : expandedTasksIdsInDeskOrdered) {
                int iIntValue = ((Number) obj2).intValue();
                if (num == null || iIntValue != num.intValue()) {
                    arrayList.add(obj2);
                }
            }
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i3);
                i3++;
                if (!profile.isClosingTask(((Number) obj).intValue())) {
                    break;
                }
            }
            Integer num2 = (Integer) obj;
            if (num2 != null) {
                return num2.intValue();
            }
        }
        return -1;
    }

    @VisibleForTesting
    public final DesktopModeVisualIndicator getVisualIndicator() {
        return this.visualIndicator;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.window.WindowContainerTransaction handleFreeformTaskPlacement(android.app.ActivityManager.RunningTaskInfo r33, android.os.IBinder r34, int r35, java.lang.Integer r36, android.graphics.Rect r37, int r38, com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.EnterReason r39, boolean r40) {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.handleFreeformTaskPlacement(android.app.ActivityManager$RunningTaskInfo, android.os.IBinder, int, java.lang.Integer, android.graphics.Rect, int, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason, boolean):android.window.WindowContainerTransaction");
    }

    public final void handleInstantSnapResizingTask(ActivityManager.RunningTaskInfo runningTaskInfo, SnapPosition snapPosition, DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger, DesktopModeEventLogger.Companion.InputMethod inputMethod) throws Resources.NotFoundException {
        if (runningTaskInfo.isResizeable) {
            snapToHalfScreen(runningTaskInfo, null, runningTaskInfo.configuration.windowConfiguration.getBounds(), snapPosition, resizeTrigger, inputMethod);
            return;
        }
        Context displayContext = this.displayController.getDisplayContext(runningTaskInfo.displayId);
        if (displayContext == null) {
            displayContext = this.context;
        }
        Toast.makeText(displayContext, R.string.desktop_mode_non_resizable_snap_text, 0).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.window.WindowContainerTransaction handleRequest(android.os.IBinder r12, android.window.TransitionRequestInfo r13) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.handleRequest(android.os.IBinder, android.window.TransitionRequestInfo):android.window.WindowContainerTransaction");
    }

    @VisibleForTesting
    public final void handleSnapResizingTaskOnDrag(ActivityManager.RunningTaskInfo runningTaskInfo, SnapPosition snapPosition, SurfaceControl surfaceControl, Rect rect, Rect rect2, MotionEvent motionEvent) {
        releaseVisualIndicator();
        if (runningTaskInfo.isResizeable) {
            DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger = snapPosition == SnapPosition.LEFT ? DesktopModeEventLogger.Companion.ResizeTrigger.DRAG_LEFT : DesktopModeEventLogger.Companion.ResizeTrigger.DRAG_RIGHT;
            this.interactionJankMonitor.begin(surfaceControl, this.context, this.handler, 118, "drag_resizable");
            snapToHalfScreen(runningTaskInfo, surfaceControl, rect, snapPosition, resizeTrigger, DesktopModeEventLogger.Companion.getInputMethodFromMotionEvent(motionEvent));
            return;
        }
        this.interactionJankMonitor.begin(surfaceControl, this.context, this.handler, 118, "drag_non_resizable");
        ReturnToDragStartAnimator returnToDragStartAnimator = this.returnToDragStartAnimator;
        int i = runningTaskInfo.taskId;
        DesktopTasksController$$ExternalSyntheticLambda0 desktopTasksController$$ExternalSyntheticLambda0 = new DesktopTasksController$$ExternalSyntheticLambda0(0);
        desktopTasksController$$ExternalSyntheticLambda0.f$0 = this;
        desktopTasksController$$ExternalSyntheticLambda0.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        returnToDragStartAnimator.start(i, surfaceControl, rect, rect2, desktopTasksController$$ExternalSyntheticLambda0);
    }

    @Deprecated
    public final boolean isAnyDeskActive(int i) {
        return isAnyDeskActive$default(this, i, 0, 2, null);
    }

    public final boolean isAnyTaskMaximizedOrDoubleTiled(int i, int i2, Integer num, Integer num2, Rect rect) {
        return (isAnyTaskTiledAndVisible(i, i2, SnapPosition.LEFT, num, num2) && isAnyTaskTiledAndVisible(i, i2, SnapPosition.RIGHT, num, num2)) || isAnyTaskMaximizedAndVisible(i, i2, num, num2, rect);
    }

    public final boolean isAnyTaskMaximizedOrSnapped(int i, int i2, Integer num) {
        List<Integer> expandedTasksOrdered = this.userRepositories.getProfile(i2).getExpandedTasksOrdered(i);
        ArrayList arrayList = new ArrayList();
        for (Object obj : expandedTasksOrdered) {
            int iIntValue = ((Number) obj).intValue();
            if (num == null || iIntValue != num.intValue()) {
                arrayList.add(obj);
            }
        }
        boolean z = false;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj2 = arrayList.get(i3);
                i3++;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(((Number) obj2).intValue());
                if (runningTaskInfo == null) {
                    return false;
                }
                logD("taskInfo = %s", runningTaskInfo);
                if (doesTaskMaximizedOrSnapped(i, runningTaskInfo.configuration.windowConfiguration.getBounds())) {
                    z = true;
                    break;
                }
            }
        }
        logD("doesAnyTaskMaximizedOrSnapped = %b", Boolean.valueOf(z));
        return z;
    }

    public final boolean isAnyTaskTiledAndVisible(int i, int i2, SnapPosition snapPosition, Integer num, Integer num2) {
        int iIntValue;
        Integer leftTiledTask;
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        if (num2 == null) {
            Integer activeDeskId = profile.getActiveDeskId(i);
            if (activeDeskId != null) {
                iIntValue = activeDeskId.intValue();
            }
            return false;
        }
        if (!profile.getDeskIds(i).contains(num2)) {
            logW("isAnyTaskTiledAndVisible: target desk %d does not belong to display %d", num2, Integer.valueOf(i));
            return false;
        }
        iIntValue = num2.intValue();
        int i3 = WhenMappings.$EnumSwitchMapping$1[snapPosition.ordinal()];
        if (i3 == 1) {
            leftTiledTask = profile.getLeftTiledTask(iIntValue);
        } else {
            if (i3 != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            leftTiledTask = profile.getRightTiledTask(iIntValue);
        }
        if (leftTiledTask != null) {
            int iIntValue2 = leftTiledTask.intValue();
            if ((num == null || iIntValue2 != num.intValue()) && profile.isVisibleTaskInDesk(iIntValue2, iIntValue) && !profile.isClosingTaskInDesk(iIntValue2, iIntValue) && !profile.isMinimizedTaskInDesk(iIntValue2, iIntValue)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isDesktopChange(IBinder iBinder, TransitionInfo.Change change) {
        return this.desktopImmersiveController.isImmersiveChange(iBinder, change);
    }

    public final boolean isDesktopTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return this.userRepositories.getProfile(runningTaskInfo.userId).isActiveTask(runningTaskInfo.taskId);
    }

    public final boolean isDisplayInDesktopMode(int i) {
        if (this.desktopState.isDesktopModeSupportedOnDisplay(i)) {
            for (DisplayDeskState displayDeskState : this.userRepositories.getCurrent().getDeskDisplayStateForRemote()) {
                if (displayDeskState.displayId == i && displayDeskState.activeDeskId != -1) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isMaximizedToStableBoundsEdges(int i, Rect rect) {
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        if (displayLayout == null) {
            return false;
        }
        Rect rect2 = new Rect();
        displayLayout.getStableBounds(rect2);
        return DesktopModeUtils.isTaskBoundsEqual(rect, rect2);
    }

    public final RunOnTransitStart minimizeMultiActivityPipTask(WindowContainerTransaction windowContainerTransaction, Integer num, final ActivityManager.RunningTaskInfo runningTaskInfo) {
        logD("minimizeMultiActivityPipTask taskId=%d deskId=%d displayId=%d", Integer.valueOf(runningTaskInfo.taskId), num, Integer.valueOf(runningTaskInfo.displayId));
        DesksOrganizer desksOrganizer = this.desksOrganizer;
        if (num != null) {
            desksOrganizer.minimizeTask(windowContainerTransaction, num.intValue(), runningTaskInfo);
            return new RunOnTransitStart() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.minimizeMultiActivityPipTask.2
                @Override // com.android.wm.shell.desktopmode.RunOnTransitStart
                public final void invoke(final IBinder iBinder) {
                    Optional optional = DesktopTasksController.this.desktopTasksLimiter;
                    final ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
                    optional.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.minimizeMultiActivityPipTask.2.1
                        @Override // java.util.function.Consumer
                        public final void accept(DesktopTasksLimiter desktopTasksLimiter) {
                            IBinder iBinder2 = iBinder;
                            ActivityManager.RunningTaskInfo runningTaskInfo3 = runningTaskInfo2;
                            desktopTasksLimiter.addPendingMinimizeChange(iBinder2, runningTaskInfo3.displayId, runningTaskInfo3.taskId, DesktopModeEventLogger.Companion.MinimizeReason.MULTI_ACTIVITY_PIP);
                        }
                    });
                }
            };
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null deskId");
        return null;
    }

    public final void minimizeTask(ActivityManager.RunningTaskInfo runningTaskInfo, final DesktopModeEventLogger.Companion.MinimizeReason minimizeReason) {
        final int i;
        int i2;
        final int i3;
        Function1 runOnTransitionStart;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        int i4 = runningTaskInfo.taskId;
        int i5 = runningTaskInfo.displayId;
        int i6 = runningTaskInfo.userId;
        DesktopRepository profile = this.userRepositories.getProfile(i6);
        Integer deskIdForTask = profile.getDeskIdForTask(i4);
        if (deskIdForTask == null) {
            logW("minimizeTask: desk not found for task: %d", Integer.valueOf(i4));
            return;
        }
        int iIntValue = deskIdForTask.intValue();
        boolean zIsOnlyVisibleNonClosingTaskInDesk = profile.isOnlyVisibleNonClosingTaskInDesk(i4, iIntValue, i5);
        this.snapController.removeTaskIfTiled(i5, i4);
        PictureInPictureParams pictureInPictureParams = runningTaskInfo.pictureInPictureParams;
        boolean z = (pictureInPictureParams != null ? pictureInPictureParams.isAutoEnterEnabled() : false) && isPipAllowedInAppOps(runningTaskInfo);
        PictureInPictureParams pictureInPictureParams2 = runningTaskInfo.pictureInPictureParams;
        logD("minimizeTask isMinimizingToPip=%b isAutoEnterEnabled=%b isPipAllowedInAppOps=%b", Boolean.valueOf(z), Boolean.valueOf(pictureInPictureParams2 != null ? pictureInPictureParams2.isAutoEnterEnabled() : false), Boolean.valueOf(isPipAllowedInAppOps(runningTaskInfo)));
        if (z) {
            windowContainerTransaction.merge(this.transitions.dispatchRequest(SYNTHETIC_TRANSITION, new TransitionRequestInfo(10, (ActivityManager.RunningTaskInfo) null, runningTaskInfo, (TransitionRequestInfo.RemoteTransitionInfo) null, (List) null, 0), null).mWct, true);
            RunOnTransitStart runOnTransitStartMinimizeMultiActivityPipTask = runningTaskInfo.numActivities > 1 ? minimizeMultiActivityPipTask(windowContainerTransaction, deskIdForTask, runningTaskInfo) : null;
            IBinder iBinderStartPipTransition = getFreeformTaskTransitionStarter().startPipTransition(windowContainerTransaction);
            if (runOnTransitStartMinimizeMultiActivityPipTask != null) {
                iBinderStartPipTransition.getClass();
                runOnTransitStartMinimizeMultiActivityPipTask.invoke(iBinderStartPipTransition);
            }
            i = i5;
            i2 = i6;
            i3 = i4;
        } else {
            i = i5;
            i2 = i6;
            RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(this, windowContainerTransaction, deskIdForTask, i, i2, false, null, false, false, false, false, DesktopModeEventLogger.Companion.ExitReason.TASK_MINIMIZED, ShellSharedConstants.SMALL_TABLET_MAX_EDGE_DP, null);
            DesktopImmersiveController.ExitResult exitResultExitImmersiveIfApplicable = this.desktopImmersiveController.exitImmersiveIfApplicable(windowContainerTransaction, runningTaskInfo, DesktopImmersiveController.ExitReason.MINIMIZED);
            this.desksOrganizer.minimizeTask(windowContainerTransaction, iIntValue, runningTaskInfo);
            i3 = i4;
            final IBinder iBinderStartMinimizedModeTransition = getFreeformTaskTransitionStarter().startMinimizedModeTransition(windowContainerTransaction, i3, zIsOnlyVisibleNonClosingTaskInDesk);
            this.desktopTasksLimiter.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.minimizeTask.2
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksLimiter desktopTasksLimiter) {
                    IBinder iBinder = iBinderStartMinimizedModeTransition;
                    iBinder.getClass();
                    desktopTasksLimiter.addPendingMinimizeChange(iBinder, i, i3, minimizeReason);
                }
            });
            DesktopImmersiveController.ExitResult.Exit exitAsExit = exitResultExitImmersiveIfApplicable.asExit();
            if (exitAsExit != null && (runOnTransitionStart = exitAsExit.getRunOnTransitionStart()) != null) {
                iBinderStartMinimizedModeTransition.getClass();
                runOnTransitionStart.invoke(iBinderStartMinimizedModeTransition);
            }
            if (runOnTransitStartPerformDesktopExitCleanUp$default != null) {
                iBinderStartMinimizedModeTransition.getClass();
                runOnTransitStartPerformDesktopExitCleanUp$default.invoke(iBinderStartMinimizedModeTransition);
            }
        }
        DesktopScrimController.updateDesktopScrimIfNeeded$default(this.desktopScrimController, i, i2, Integer.valueOf(i3), null, null, 24, null);
    }

    public final void moveFocusedTaskToDesktop(int i, int i2, DesktopModeTransitionSource desktopModeTransitionSource) {
        List<ActivityManager.RunningTaskInfo> focusedNonDesktopTasks = getFocusedNonDesktopTasks(i, i2);
        int size = focusedNonDesktopTasks.size();
        if (size != 0) {
            if (size == 1) {
                moveFullscreenTaskToDesktop((ActivityManager.RunningTaskInfo) CollectionsKt___CollectionsKt.single((List) focusedNonDesktopTasks), desktopModeTransitionSource);
                return;
            }
            if (size != 2) {
                logW("DesktopTasksController: Cannot enter desktop, expected less than 3 focused tasks but found %d", Integer.valueOf(focusedNonDesktopTasks.size()));
                return;
            }
            ActivityManager.RunningTaskInfo splitFocusedTask = Companion.getSplitFocusedTask(focusedNonDesktopTasks.get(0), focusedNonDesktopTasks.get(1));
            if (this.desktopModeCompatPolicy.shouldDisableDesktopEntryPoints(splitFocusedTask)) {
                return;
            }
            moveTaskToDefaultDeskAndActivate$default(this, splitFocusedTask.taskId, null, desktopModeTransitionSource, null, null, null, 58, null);
        }
    }

    public final boolean moveTaskToDefaultDeskAndActivate(int i, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, IBinder iBinder) {
        return ((Boolean) BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new C18301(i, desktopModeTransitionSource, windowContainerTransaction, remoteTransition, iMoveToDesktopCallback, iBinder, null))).booleanValue();
    }

    public final boolean moveTaskToDesk(int i, int i2, int i3, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback, IBinder iBinder) {
        if (this.lockTaskChangeListener.isTaskLocked()) {
            logV("moveTaskToDesk device in lock task mode, not moving", new Object[0]);
            return false;
        }
        logV("moveTaskToDesk taskId=%d deskId=%d source=%s", Integer.valueOf(i), Integer.valueOf(i2), desktopModeTransitionSource);
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo != null) {
            return moveRunningTaskToDesk(runningTaskInfo, i2, windowContainerTransaction, desktopModeTransitionSource, remoteTransition, iMoveToDesktopCallback, iBinder);
        }
        RecentTasksController recentTasksController = this.recentTasksController;
        if ((recentTasksController != null ? recentTasksController.findTaskInBackground(i) : null) != null) {
            return moveBackgroundTaskToDesktop(i, i2, i3, windowContainerTransaction, desktopModeTransitionSource, remoteTransition, iMoveToDesktopCallback, iBinder);
        }
        logW("moveTaskToDesk taskId=%d not found", Integer.valueOf(i));
        return false;
    }

    public final void moveTaskToFront(ActivityManager.RunningTaskInfo runningTaskInfo, RemoteTransition remoteTransition, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason) {
        Integer deskIdForTask = this.userRepositories.getProfile(runningTaskInfo.userId).getDeskIdForTask(runningTaskInfo.taskId);
        logV("moveTaskToFront taskId=%d deskId=%s", Integer.valueOf(runningTaskInfo.taskId), deskIdForTask != null ? deskIdForTask.toString() : null);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        addMoveTaskToFrontChanges(windowContainerTransaction, deskIdForTask, runningTaskInfo);
        startLaunchTransition$default(this, 3, windowContainerTransaction, Integer.valueOf(runningTaskInfo.taskId), remoteTransition, deskIdForTask, runningTaskInfo.displayId, runningTaskInfo.userId, unminimizeReason, null, null, false, 1792, null);
    }

    public final IBinder moveToDisplay(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, Transitions.TransitionHandler transitionHandler, DesktopModeEventLogger.Companion.EnterReason enterReason, int i2) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        RunOnTransitStart runOnTransitStartAddMoveToDisplayChanges = addMoveToDisplayChanges(windowContainerTransaction, runningTaskInfo, i, rect, enterReason, i2);
        if (runOnTransitStartAddMoveToDisplayChanges == null) {
            return null;
        }
        Transitions transitions = this.transitions;
        if (transitionHandler == null) {
            transitionHandler = this.moveToDisplayTransitionHandler;
        }
        IBinder iBinderStartTransition = transitions.startTransition(6, windowContainerTransaction, transitionHandler);
        iBinderStartTransition.getClass();
        runOnTransitStartAddMoveToDisplayChanges.invoke(iBinderStartTransition);
        return iBinderStartTransition;
    }

    public final void moveToFullscreen(int i, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition) {
        RecentTasksController recentTasksController;
        logV("moveToFullscreen taskId=%d transitionSource=%s remoteTransition=%s", Integer.valueOf(i), desktopModeTransitionSource, remoteTransition);
        TaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            runningTaskInfo = (!enableAltTabKqsFlatenning.isTrue() || (recentTasksController = this.recentTasksController) == null) ? null : recentTasksController.findTaskInBackground(i);
        }
        if (runningTaskInfo != null) {
            this.snapController.removeTaskIfTiled(runningTaskInfo.displayId, i);
            moveToFullscreenWithAnimation(runningTaskInfo, runningTaskInfo.positionInParent, desktopModeTransitionSource, remoteTransition);
        }
    }

    public final void moveToNextDesktopDisplay(int i, int i2, DesktopModeEventLogger.Companion.EnterReason enterReason) {
        DesktopTasksController$$ExternalSyntheticLambda1 desktopTasksController$$ExternalSyntheticLambda1 = new DesktopTasksController$$ExternalSyntheticLambda1();
        desktopTasksController$$ExternalSyntheticLambda1.f$0 = this;
        desktopTasksController$$ExternalSyntheticLambda1.f$1 = i2;
        VarHandle.storeStoreFence();
        moveToNextDisplay(i, enterReason, desktopTasksController$$ExternalSyntheticLambda1);
    }

    public final void moveToNextDisplay(int i, DesktopModeEventLogger.Companion.EnterReason enterReason, Function1 function1) {
        Object next;
        final ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            logW("moveToNextDisplay: taskId=%d not found", Integer.valueOf(i));
            return;
        }
        Iterator<T> it = ArraysKt___ArraysKt.sortedWith(this.rootTaskDisplayAreaOrganizer.getDisplayIds(), (Comparator<? super Integer>) new Comparator() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController$moveToNextDisplay$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iIntValue = ((((Number) t).intValue() - runningTaskInfo.displayId) - 1) % Integer.MAX_VALUE;
                int iIntValue2 = ((((Number) t2).intValue() - runningTaskInfo.displayId) - 1) % Integer.MAX_VALUE;
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(iIntValue + ((((iIntValue ^ Integer.MAX_VALUE) & ((-iIntValue) | iIntValue)) >> 31) & Integer.MAX_VALUE)), Integer.valueOf(iIntValue2 + ((((iIntValue2 ^ Integer.MAX_VALUE) & ((-iIntValue2) | iIntValue2)) >> 31) & Integer.MAX_VALUE)));
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Boolean) function1.invoke(next)).booleanValue()) {
                    break;
                }
            }
        }
        Integer num = (Integer) next;
        if (num == null) {
            logW("moveToNextDisplay: next display not found", new Object[0]);
        } else {
            moveToDisplay$default(this, runningTaskInfo, num.intValue(), null, null, enterReason, 0, 44, null);
        }
    }

    public final void onDesktopSplitSelectChoice(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(runningTaskInfo.token, new Rect());
        this.shellTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    public final Function1 onDesktopWindowClose(WindowContainerTransaction windowContainerTransaction, int i, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        DesktopTasksController desktopTasksController;
        DesktopRepository desktopRepository;
        Integer num;
        RunOnTransitStart runOnTransitStart;
        int i2 = i;
        int i3 = runningTaskInfo.taskId;
        int i4 = runningTaskInfo.userId;
        DesktopRepository profile = this.userRepositories.getProfile(i4);
        Integer deskIdForTask = profile.getDeskIdForTask(runningTaskInfo.taskId);
        if (deskIdForTask == null) {
            logW("onDesktopWindowClose: desk not found for task: %d", Integer.valueOf(i3));
            return null;
        }
        this.snapController.removeTaskIfTiled(i2, i3);
        if (!willExitDesktop(i3, i2, i4, false) || z) {
            desktopTasksController = this;
            desktopRepository = profile;
            num = deskIdForTask;
            runOnTransitStart = null;
        } else {
            desktopRepository = profile;
            RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(this, windowContainerTransaction, deskIdForTask, i2, i4, true, profile.isOnlyTaskInDesk(runningTaskInfo.taskId, deskIdForTask.intValue()) ? Integer.valueOf(runningTaskInfo.taskId) : null, false, true, false, false, DesktopModeEventLogger.Companion.ExitReason.TASK_FINISHED, 832, null);
            desktopTasksController = this;
            num = deskIdForTask;
            i2 = i2;
            i4 = i4;
            runOnTransitStart = runOnTransitStartPerformDesktopExitCleanUp$default;
        }
        desktopRepository.addClosingTask(i2, num, i3);
        DesktopScrimController.updateDesktopScrimIfNeeded$default(desktopTasksController.desktopScrimController, i2, i4, Integer.valueOf(i3), null, null, 24, null);
        DesktopImmersiveController.ExitResult.Exit exitAsExit = desktopTasksController.desktopImmersiveController.exitImmersiveIfApplicable(windowContainerTransaction, runningTaskInfo, DesktopImmersiveController.ExitReason.CLOSED).asExit();
        Function1 runOnTransitionStart = exitAsExit != null ? exitAsExit.getRunOnTransitionStart() : null;
        DesktopTasksController$$ExternalSyntheticLambda4 desktopTasksController$$ExternalSyntheticLambda4 = new DesktopTasksController$$ExternalSyntheticLambda4();
        desktopTasksController$$ExternalSyntheticLambda4.f$0 = runOnTransitionStart;
        desktopTasksController$$ExternalSyntheticLambda4.f$1 = runOnTransitStart;
        VarHandle.storeStoreFence();
        return desktopTasksController$$ExternalSyntheticLambda4;
    }

    public final WindowContainerTransaction onDisplayDisconnect(int i, int i2, IBinder iBinder) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        addOnDisplayDisconnectChanges(windowContainerTransaction, i, i2).invoke(iBinder);
        this.focusTransitionObserver.onDisplayDisconnected(i, i2);
        try {
            Iterator<T> it = this.userRepositories.getCurrent().getExpandedTasksOrdered(i).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                logD("addOnDisplayDisconnect: taking a snapshot of=%d before disconnect", Integer.valueOf(iIntValue));
                this.taskSnapshotManager.takeTaskSnapshot(iIntValue, true);
            }
            return windowContainerTransaction;
        } catch (RemoteException e) {
            logE("addOnDisplayDisconnect: failed to take task snapshot: %s", e);
            return windowContainerTransaction;
        }
    }

    public final void onDisplayResolutionOrSizeChanging(int i, Configuration configuration, DisplayLayout displayLayout) {
        DisplayLayout displayLayout2;
        if (!DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue() || (displayLayout2 = this.displayController.getDisplayLayout(i)) == null || displayLayout == null) {
            return;
        }
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        this.snapController.onDisplayLayoutChange(i, configuration, rect, displayLayout2.densityDpi() / displayLayout.densityDpi());
        displayLayout2.getStableBounds(new Rect());
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        int userId = this.userRepositories.getCurrent().getUserId();
        DesktopUserRepositories desktopUserRepositories = this.userRepositories;
        DesktopTasksController$$ExternalSyntheticLambda9 desktopTasksController$$ExternalSyntheticLambda9 = new DesktopTasksController$$ExternalSyntheticLambda9();
        desktopTasksController$$ExternalSyntheticLambda9.f$0 = userId;
        desktopTasksController$$ExternalSyntheticLambda9.f$1 = i;
        desktopTasksController$$ExternalSyntheticLambda9.f$2 = this;
        desktopTasksController$$ExternalSyntheticLambda9.f$3 = windowContainerTransaction;
        desktopTasksController$$ExternalSyntheticLambda9.f$4 = displayLayout2;
        desktopTasksController$$ExternalSyntheticLambda9.f$5 = displayLayout;
        VarHandle.storeStoreFence();
        desktopUserRepositories.forAllRepositories(desktopTasksController$$ExternalSyntheticLambda9);
        this.transitions.startTransition(6, windowContainerTransaction, null);
    }

    public final void onDragPositioningCancelThroughStatusBar(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.interactionJankMonitor.cancel(107);
        cancelDragToDesktop(runningTaskInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onDragPositioningEnd(android.app.ActivityManager.RunningTaskInfo r13, android.view.SurfaceControl r14, android.graphics.PointF r15, android.graphics.Rect r16, android.graphics.Rect r17, android.graphics.Rect r18, android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.onDragPositioningEnd(android.app.ActivityManager$RunningTaskInfo, android.view.SurfaceControl, android.graphics.PointF, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect, android.view.MotionEvent):boolean");
    }

    public final DesktopModeVisualIndicator.IndicatorType onDragPositioningEndThroughStatusBar(int i, PointF pointF, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        this.interactionJankMonitor.end(107);
        DesktopModeVisualIndicator visualIndicator = getVisualIndicator();
        if (visualIndicator == null) {
            return DesktopModeVisualIndicator.IndicatorType.NO_INDICATOR;
        }
        DesktopModeVisualIndicator.IndicatorType indicatorTypeUpdateIndicatorType = visualIndicator.updateIndicatorType(i, pointF);
        switch (WhenMappings.$EnumSwitchMapping$2[indicatorTypeUpdateIndicatorType.ordinal()]) {
            case 1:
            case 4:
                this.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_FULL_SCREEN);
                cancelDragToDesktop(runningTaskInfo);
                return indicatorTypeUpdateIndicatorType;
            case 2:
                this.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_SPLIT_SCREEN);
                requestSplit(runningTaskInfo, true);
                return indicatorTypeUpdateIndicatorType;
            case 3:
                this.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_SPLIT_SCREEN);
                requestSplit(runningTaskInfo, false);
                return indicatorTypeUpdateIndicatorType;
            case 5:
                requestFloat(runningTaskInfo, Boolean.TRUE);
                return indicatorTypeUpdateIndicatorType;
            case 6:
                requestFloat(runningTaskInfo, Boolean.FALSE);
                return indicatorTypeUpdateIndicatorType;
            case 7:
                this.latencyTracker.onActionStart(30);
                if (runningTaskInfo.configuration.windowConfiguration.getWindowingMode() == 6) {
                    this.interactionJankMonitor.begin(surfaceControl, this.context, this.handler, SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
                } else {
                    this.interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withSurface(116, this.context, surfaceControl, this.handler).setTimeout(APP_HANDLE_DRAG_CUJ_TIMEOUT_MS).setTag("to_desktop"));
                }
                this.desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_DRAG_TO_DESKTOP_MODE);
                finalizeDragToDesktop(runningTaskInfo);
                return indicatorTypeUpdateIndicatorType;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }

    public final void onDragPositioningMove(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, int i, float f, float f2, Rect rect) {
        if (runningTaskInfo.getWindowingMode() != 5) {
            return;
        }
        this.snapController.removeTaskIfTiled(runningTaskInfo.displayId, runningTaskInfo.taskId);
        DesktopModeVisualIndicator orCreateVisualIndicator = getOrCreateVisualIndicator(runningTaskInfo, surfaceControl, i, DesktopModeVisualIndicator.DragStartState.FROM_FREEFORM);
        this.visualIndicatorUpdateScheduler.schedule(i, orCreateVisualIndicator.calculateIndicatorType(i, new PointF(f, rect.top)), f, f2, rect, orCreateVisualIndicator);
    }

    public final void onDragResizeTransitionStarted(IBinder iBinder) {
        this.desktopTasksTransitionObserver.addPendingUserBoundsChangeTransition(iBinder);
    }

    public final void onExclusionRegionChanged(int i, Region region) {
        this.userRepositories.getCurrent().updateTaskExclusionRegions(i, region);
    }

    public final void onRecentsInDesktopAnimationFinishing(IBinder iBinder, WindowContainerTransaction windowContainerTransaction, boolean z, int i, Integer num) {
        logV("onRecentsInDesktopAnimationFinishing returnToApp=%b activeDeskIdOnRecentsStart=%d", Boolean.valueOf(z), num);
        if (z) {
            this.snapController.onRecentsAnimationEndedToSameDesk();
            return;
        }
        DesktopRepository profile = this.userRepositories.getProfile(i);
        if (num == null || !profile.isDeskActive(num.intValue())) {
            return;
        }
        int displayForDesk = profile.getDisplayForDesk(num.intValue());
        if (this.displayController.getDisplay(displayForDesk) == null) {
            return;
        }
        if (this.shellController.isOverviewVisible(displayForDesk)) {
            this.deskDeactivationFromOverviewScheduler.schedule(num.intValue(), displayForDesk, i);
            return;
        }
        RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(this, windowContainerTransaction, num, displayForDesk, i, true, null, false, false, true, true, DesktopModeEventLogger.Companion.ExitReason.RETURN_HOME_OR_OVERVIEW, 192, null);
        if (runOnTransitStartPerformDesktopExitCleanUp$default != null) {
            runOnTransitStartPerformDesktopExitCleanUp$default.invoke(iBinder);
        }
    }

    public final void onSplitSelectAnimationStarted(int i) {
        this.dragToDesktopTransitionHandler.onSplitSelectAnimationStarted(i);
    }

    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean zIsTaskInFullImmersiveState = this.userRepositories.getProfile(runningTaskInfo.userId).isTaskInFullImmersiveState(runningTaskInfo.taskId);
        boolean requestingImmersive = TaskInfoKt.getRequestingImmersive(runningTaskInfo);
        if (!zIsTaskInFullImmersiveState || requestingImmersive || RecentsTransitionStateListener.isRunning(this.recentsTransitionState)) {
            return;
        }
        logV("onTaskInfoChanged taskId=%d stopped requesting immersive, breaking out of desktop-immersive mode", Integer.valueOf(runningTaskInfo.taskId));
        this.desktopImmersiveController.moveTaskToNonImmersive(runningTaskInfo, DesktopImmersiveController.ExitReason.APP_NOT_IMMERSIVE);
    }

    @Override // com.android.wm.shell.draganddrop.DragAndDropController.DragAndDropListener
    public boolean onUnhandledDrag(PendingIntent pendingIntent, int i, DragEvent dragEvent, Consumer<Boolean> consumer) {
        int i2;
        int displayId = dragEvent.getDisplayId();
        if (!this.desktopState.isDesktopModeSupportedOnDisplay(displayId) || !getFocusedNonDesktopTasks(displayId, i).isEmpty()) {
            return false;
        }
        if (!this.multiInstanceHelper.supportsMultiInstanceSplit(MultiInstanceHelper.Companion.getComponent(pendingIntent), i)) {
            logV("Dropped intent does not support multi-instance", new Object[0]);
            return false;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(this.focusTransitionObserver.getGloballyFocusedTaskId());
        if (runningTaskInfo == null) {
            return false;
        }
        DesktopModeVisualIndicator.IndicatorType indicatorTypeUpdateVisualIndicator = updateVisualIndicator(runningTaskInfo, dragEvent.getDragSurface(), displayId, dragEvent.getX(), dragEvent.getY(), DesktopModeVisualIndicator.DragStartState.DRAGGED_INTENT);
        releaseVisualIndicator();
        int[] iArr = WhenMappings.$EnumSwitchMapping$2;
        int i3 = iArr[indicatorTypeUpdateVisualIndicator.ordinal()];
        if (i3 == 1) {
            i2 = 1;
        } else {
            if (i3 != 2 && i3 != 3 && i3 != 4 && i3 != 7) {
                JobSupport$$ExternalSyntheticBUOutline0.m(indicatorTypeUpdateVisualIndicator, "Invalid indicator type: ");
                return false;
            }
            i2 = 5;
        }
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(displayId);
        if (displayLayout == null) {
            return false;
        }
        Rect rect = new Rect();
        int i4 = iArr[indicatorTypeUpdateVisualIndicator.ordinal()];
        if (i4 == 2) {
            rect.set(getSnapBounds(displayId, SnapPosition.LEFT));
        } else if (i4 == 3) {
            rect.set(getSnapBounds(displayId, SnapPosition.RIGHT));
        } else if (i4 == 4 || i4 == 7) {
            if (DesktopExperienceFlags.ENABLE_INTERACTION_DEPENDENT_TAB_TEARING_BOUNDS.isTrue()) {
                rect.set(runningTaskInfo.configuration.windowConfiguration.getBounds());
            } else {
                rect.set(DesktopModeUtils.calculateDefaultDesktopTaskBounds(displayLayout));
            }
            DesktopModeUtils.positionDragAndDropBounds(rect, dragEvent);
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchWindowingMode(i2);
        activityOptionsMakeBasic.setLaunchBounds(rect);
        activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
        activityOptionsMakeBasic.setPendingIntentLaunchFlags(402653184);
        activityOptionsMakeBasic.setSplashScreenStyle(1);
        activityOptionsMakeBasic.setLaunchDisplayId(displayId);
        if (i2 == 1) {
            Binder binder = new Binder();
            this.dragAndDropFullscreenCookie = binder;
            activityOptionsMakeBasic.setLaunchCookie(binder);
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.sendPendingIntent(pendingIntent, (Intent) null, activityOptionsMakeBasic.toBundle());
        if (i2 == 5) {
            Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(displayId, i);
            if (orCreateDefaultDeskId == null) {
                return false;
            }
            startLaunchTransition$default(this, 1, windowContainerTransaction, null, null, orCreateDefaultDeskId, displayId, i, null, dragEvent, activityOptionsMakeBasic.getLaunchBounds(), activityOptionsMakeBasic.getFlexibleLaunchSize(), 136, null);
        } else {
            this.transitions.startTransition(1, windowContainerTransaction, null);
        }
        consumer.accept(Boolean.TRUE);
        SurfaceControl.Transaction transactionAcquire = this.transactionPool.acquire();
        transactionAcquire.remove(dragEvent.getDragSurface());
        transactionAcquire.apply();
        this.transactionPool.release(transactionAcquire);
        return true;
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public void onUserChanged(int i, Context context) {
        logV("onUserChanged previousUserId=%d, newUserId=%d", Integer.valueOf(this.shellController.getCurrentUserId()), Integer.valueOf(i));
        updateCurrentUser(i);
    }

    public final void openInstance(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(runningTaskInfo.displayId, runningTaskInfo.userId);
        if (orCreateDefaultDeskId != null) {
            int iIntValue = orCreateDefaultDeskId.intValue();
            if (runningTaskInfo.isFreeform()) {
                ActivityManager.RunningTaskInfo runningTaskInfo2 = this.shellTaskOrganizer.getRunningTaskInfo(i);
                if (runningTaskInfo2 == null || !runningTaskInfo2.isFreeform()) {
                    moveTaskToDesk$default(this, i, iIntValue, runningTaskInfo.userId, new WindowContainerTransaction(), DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON, null, null, null, 224, null);
                    return;
                } else {
                    moveTaskToFront$default(this, i, runningTaskInfo.userId, null, DesktopModeEventLogger.Companion.UnminimizeReason.APP_HANDLE_MENU_BUTTON, 4, null);
                    return;
                }
            }
            ActivityOptions activityOptionsCreateNewWindowOptions = createNewWindowOptions(runningTaskInfo, iIntValue);
            SplitScreenController splitScreenController = this.splitScreenController;
            if (splitScreenController == null) {
                splitScreenController = null;
            }
            int iDetermineNewInstancePosition = splitScreenController.determineNewInstancePosition(runningTaskInfo);
            SplitScreenController splitScreenController2 = this.splitScreenController;
            (splitScreenController2 == null ? null : splitScreenController2).startTask(i, iDetermineNewInstancePosition, activityOptionsCreateNewWindowOptions.toBundle(), null, -1);
        }
    }

    public final void openNewWindow(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = runningTaskInfo.userId;
        ComponentName componentName = runningTaskInfo.baseActivity;
        if (componentName == null) {
            return;
        }
        UserHandle userHandleOf = UserHandle.of(i);
        Intent launchIntentForPackage = this.userProfileContexts.getOrCreate(i).getPackageManager().getLaunchIntentForPackage(componentName.getPackageName());
        if (launchIntentForPackage == null) {
            return;
        }
        launchIntentForPackage.setFlags(402653184);
        PendingIntent activityAsUser = PendingIntent.getActivityAsUser(this.context, 0, launchIntentForPackage, 1140850688, null, userHandleOf);
        Integer deskIdForTask = this.userRepositories.getProfile(i).getDeskIdForTask(runningTaskInfo.taskId);
        if (deskIdForTask == null && (deskIdForTask = getOrCreateDefaultDeskId(runningTaskInfo.displayId, i)) == null) {
            return;
        }
        int iIntValue = deskIdForTask.intValue();
        ActivityOptions activityOptionsCreateNewWindowOptions = createNewWindowOptions(runningTaskInfo, iIntValue);
        int launchWindowingMode = activityOptionsCreateNewWindowOptions.getLaunchWindowingMode();
        if (launchWindowingMode == 5) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.sendPendingIntent(activityAsUser, launchIntentForPackage, activityOptionsCreateNewWindowOptions.toBundle());
            startLaunchTransition$default(this, 1, windowContainerTransaction, null, null, Integer.valueOf(iIntValue), runningTaskInfo.displayId, i, null, null, activityOptionsCreateNewWindowOptions.getLaunchBounds(), activityOptionsCreateNewWindowOptions.getFlexibleLaunchSize(), 392, null);
        } else {
            if (launchWindowingMode != 6) {
                return;
            }
            WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
            windowContainerTransaction2.setWindowingMode(runningTaskInfo.token, 0).setBounds(runningTaskInfo.token, new Rect());
            SplitScreenController splitScreenController = this.splitScreenController;
            if (splitScreenController == null) {
                splitScreenController = null;
            }
            int iDetermineNewInstancePosition = splitScreenController.determineNewInstancePosition(runningTaskInfo);
            SplitScreenController splitScreenController2 = this.splitScreenController;
            (splitScreenController2 == null ? null : splitScreenController2).startIntent(activityAsUser, this.context.getUserId(), launchIntentForPackage, iDetermineNewInstancePosition, activityOptionsCreateNewWindowOptions.toBundle(), null, windowContainerTransaction2, true, -1, DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue() ? runningTaskInfo.displayId : 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.wm.shell.desktopmode.RunOnTransitStart performDesktopExitCleanUp(android.window.WindowContainerTransaction r15, java.lang.Integer r16, int r17, int r18, boolean r19, java.lang.Integer r20, boolean r21, boolean r22, boolean r23, boolean r24, com.android.wm.shell.desktopmode.DesktopModeEventLogger.Companion.ExitReason r25) {
        /*
            r14 = this;
            r4 = r17
            r0 = r22
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r18)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r19)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r23)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r24)
            r5 = r16
            r9 = r20
            r13 = r25
            java.lang.Object[] r1 = new java.lang.Object[]{r5, r6, r7, r8, r9, r10, r11, r12, r13}
            java.lang.String r2 = "performDesktopExitCleanUp deskId=%d displayId=%d userId=%d willExitDesktop=%b removingLastTaskId=%d shouldEndUpAtHome=%b skipWallpaperAndHomeOrdering=%b skipUpdatingExitDesktopListener=%b exitReason=%s"
            r14.logV(r2, r1)
            if (r19 != 0) goto L30
            r14 = 0
            return r14
        L30:
            if (r24 != 0) goto L41
            com.android.wm.shell.desktopmode.ShellDesktopState r1 = r14.desktopState
            boolean r1 = r1.enableMultipleDesktops()
            if (r1 != 0) goto L41
            com.android.wm.shell.desktopmode.DesktopRemoteListener r1 = r14.desktopRemoteListener
            r2 = 336(0x150, float:4.71E-43)
            r1.onExitDesktopModeTransitionStarted(r2, r0)
        L41:
            com.android.wm.shell.desktopmode.DesktopScrimController r1 = r14.desktopScrimController
            r6 = r25
            r1.handleExitCleanUp(r4, r0, r6)
            if (r23 != 0) goto L69
            com.android.wm.shell.desktopmode.ShellDesktopState r1 = r14.desktopState
            boolean r1 = r1.getShouldShowHomeBehindDesktop()
            if (r1 != 0) goto L69
            android.window.DesktopModeFlags r1 = android.window.DesktopModeFlags.ENABLE_DESKTOP_WALLPAPER_ACTIVITY_FOR_SYSTEM_USER
            boolean r1 = r1.isTrue()
            if (r1 == 0) goto L5e
            r14.moveWallpaperActivityToBack(r15, r4)
            goto L61
        L5e:
            r14.removeWallpaperTask(r15, r4)
        L61:
            if (r0 == 0) goto L69
            r3 = r18
            r14.addLaunchHomePendingIntent(r15, r4, r3)
            goto L6b
        L69:
            r3 = r18
        L6b:
            if (r21 != 0) goto L85
            if (r20 == 0) goto L78
            com.android.wm.shell.RootTaskDisplayAreaOrganizer r0 = r14.rootTaskDisplayAreaOrganizer
            boolean r0 = com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt.isDisplayDesktopFirst(r0, r4)
            if (r0 != 0) goto L78
            goto L85
        L78:
            r7 = 16
            r8 = 0
            r5 = 0
            r0 = r14
            r1 = r15
            r2 = r16
            com.android.wm.shell.desktopmode.RunOnTransitStart r14 = addDeskDeactivationChanges$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r14
        L85:
            r8 = 64
            r9 = 0
            r7 = 0
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r20
            r6 = r25
            com.android.wm.shell.desktopmode.RunOnTransitStart r14 = addDeskRemovalChanges$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksController.performDesktopExitCleanUp(android.window.WindowContainerTransaction, java.lang.Integer, int, int, boolean, java.lang.Integer, boolean, boolean, boolean, boolean, com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ExitReason):com.android.wm.shell.desktopmode.RunOnTransitStart");
    }

    public final void releaseVisualIndicator() {
        DesktopModeVisualIndicator desktopModeVisualIndicator = this.visualIndicator;
        if (desktopModeVisualIndicator != null) {
            desktopModeVisualIndicator.releaseVisualIndicator();
        }
        this.visualIndicator = null;
    }

    public final void removeAllDesks(int i, DesktopModeEventLogger.Companion.ExitReason exitReason, boolean z, boolean z2) {
        DesktopTasksController desktopTasksController = this;
        int i2 = i;
        DesktopRepository profile = desktopTasksController.userRepositories.getProfile(i2);
        Set<Integer> allDeskIds = profile.getAllDeskIds();
        Set<Integer> allDeskIds2 = profile.getAllDeskIds();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allDeskIds2) {
            int iIntValue = ((Number) obj).intValue();
            Integer activeDeskId = profile.getActiveDeskId(profile.getDisplayForDesk(iIntValue));
            if (activeDeskId != null && activeDeskId.intValue() == iIntValue) {
                arrayList.add(obj);
            }
        }
        Set setSubtract = CollectionsKt___CollectionsKt.subtract(allDeskIds, arrayList);
        ArrayList arrayList2 = arrayList;
        desktopTasksController.logV("removeAllDesks userId=%d reason=%s deskIds=%s active=%s inactive=%s shouldEndUpAtHome=%b skipWallpaperAndHomeOrdering=%b", Integer.valueOf(i2), exitReason, allDeskIds, arrayList, setSubtract, Boolean.valueOf(z), Boolean.valueOf(z2));
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            int iIntValue2 = ((Number) arrayList2.get(i3)).intValue();
            ArrayList arrayList5 = arrayList4;
            int i5 = size;
            ArrayList arrayList6 = arrayList3;
            DesktopRepository desktopRepository = profile;
            ArrayList arrayList7 = arrayList2;
            RunOnTransitStart runOnTransitStartPerformDesktopExitCleanUp$default = performDesktopExitCleanUp$default(desktopTasksController, windowContainerTransaction, Integer.valueOf(iIntValue2), profile.getDisplayForDesk(iIntValue2), i2, true, null, true, z, z2, false, exitReason, 512, null);
            if (runOnTransitStartPerformDesktopExitCleanUp$default != null) {
                arrayList5.add(runOnTransitStartPerformDesktopExitCleanUp$default);
            }
            desktopTasksController = this;
            i2 = i;
            arrayList4 = arrayList5;
            arrayList3 = arrayList6;
            i3 = i4;
            arrayList2 = arrayList7;
            profile = desktopRepository;
            size = i5;
        }
        ArrayList arrayList8 = arrayList3;
        DesktopRepository desktopRepository2 = profile;
        CollectionsKt___CollectionsKt.toCollection(arrayList4, arrayList8);
        ArrayList arrayList9 = new ArrayList();
        Iterator it = setSubtract.iterator();
        while (it.hasNext()) {
            int iIntValue3 = ((Number) it.next()).intValue();
            DesktopRepository desktopRepository3 = desktopRepository2;
            RunOnTransitStart runOnTransitStartAddDeskRemovalChanges$default = addDeskRemovalChanges$default(this, windowContainerTransaction, Integer.valueOf(iIntValue3), desktopRepository3.getDisplayForDesk(iIntValue3), i, null, exitReason, false, 80, null);
            if (runOnTransitStartAddDeskRemovalChanges$default != null) {
                arrayList9.add(runOnTransitStartAddDeskRemovalChanges$default);
            }
            desktopRepository2 = desktopRepository3;
        }
        CollectionsKt___CollectionsKt.toCollection(arrayList9, arrayList8);
        IBinder iBinderStartTransition = this.transitions.startTransition(2, windowContainerTransaction, null);
        int size2 = arrayList8.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList8.get(i6);
            i6++;
            iBinderStartTransition.getClass();
            ((RunOnTransitStart) obj2).invoke(iBinderStartTransition);
        }
    }

    @Deprecated
    public final void removeDefaultDeskInDisplay(int i, int i2, DesktopModeEventLogger.Companion.ExitReason exitReason) {
        Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(i, i2);
        if (orCreateDefaultDeskId != null) {
            removeDesk$default(this, i, orCreateDefaultDeskId.intValue(), i2, exitReason, false, true, false, 64, null);
        }
    }

    public final void removeDeskChangeListener(DesktopRepository.DeskChangeListener deskChangeListener) {
        this.userRepositories.getCurrent().removeDeskChangeListener(deskChangeListener);
    }

    public final void removeExclusionRegionForTask(int i) {
        this.userRepositories.getCurrent().removeExclusionRegion(i);
    }

    public final void requestFloat(final ActivityManager.RunningTaskInfo runningTaskInfo, Boolean bool) {
        boolean inProgress = this.dragToDesktopTransitionHandler.getInProgress();
        if (TaskInfoKt.isFullscreen(runningTaskInfo) || runningTaskInfo.isFreeform() || inProgress || TaskInfoKt.isMultiWindow(runningTaskInfo)) {
            if (!inProgress) {
                this.bubbleController.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopTasksController.requestFloat.1
                    @Override // java.util.function.Consumer
                    public final void accept(BubbleController bubbleController) {
                        BubbleLog.d$default("DesktopTaskController.requestFloat() DROP taskInfo=%s", new Object[]{runningTaskInfo}, null, 4, null);
                        bubbleController.expandStackAndSelectBubble(runningTaskInfo, null);
                    }
                });
            } else {
                releaseVisualIndicator();
                this.dragToDesktopTransitionHandler.cancelDragToDesktopTransition(Intrinsics.areEqual(bool, Boolean.TRUE) ? DragToDesktopTransitionHandler.CancelState.CANCEL_BUBBLE_LEFT : DragToDesktopTransitionHandler.CancelState.CANCEL_BUBBLE_RIGHT);
            }
        }
    }

    public final void requestSplit(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        boolean inProgress = this.dragToDesktopTransitionHandler.getInProgress();
        if (TaskInfoKt.isFullscreen(runningTaskInfo) || runningTaskInfo.isFreeform() || inProgress) {
            if (inProgress) {
                releaseVisualIndicator();
                this.dragToDesktopTransitionHandler.cancelDragToDesktopTransition(z ? DragToDesktopTransitionHandler.CancelState.CANCEL_SPLIT_LEFT : DragToDesktopTransitionHandler.CancelState.CANCEL_SPLIT_RIGHT);
                return;
            }
            logV("Split requested for task=%d in desk=%d", Integer.valueOf(runningTaskInfo.taskId), profile.getDeskIdForTask(runningTaskInfo.taskId));
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            addMoveToSplitChanges(windowContainerTransaction, runningTaskInfo);
            SplitScreenController splitScreenController = this.splitScreenController;
            if (splitScreenController == null) {
                splitScreenController = null;
            }
            splitScreenController.requestEnterSplitSelect(runningTaskInfo, !z ? 1 : 0, runningTaskInfo.configuration.windowConfiguration.getBounds(), true, windowContainerTransaction);
        }
    }

    public final void restoreDisplay(int i, DesktopDisplay desktopDisplay, int i2) {
        logD("restoreDisplay: displayId=%d former displayId=%d userId=%d", Integer.valueOf(i), Integer.valueOf(desktopDisplay.getDisplayId()), Integer.valueOf(i2));
        BuildersKt.launch$default(this.mainScopeImmediate, null, null, new C18351(i2, desktopDisplay, i, null), 3);
    }

    public final void setFreeformTaskTransitionStarter(FreeformTaskTransitionStarter freeformTaskTransitionStarter) {
        this.freeformTaskTransitionStarter = freeformTaskTransitionStarter;
    }

    public final void setOnDeskRemovedListener(OnDeskRemovedListener onDeskRemovedListener) {
        this.onDeskRemovedListener = onDeskRemovedListener;
    }

    public final void setOnTaskRepositionAnimationListener(OnTaskRepositionAnimationListener onTaskRepositionAnimationListener) {
        this.returnToDragStartAnimator.setTaskRepositionAnimationListener(onTaskRepositionAnimationListener);
    }

    public final void setOnTaskResizeAnimationListener(OnTaskResizeAnimationListener onTaskResizeAnimationListener) {
        this.toggleResizeDesktopTaskTransitionHandler.setOnTaskResizeAnimationListener(onTaskResizeAnimationListener);
        this.enterDesktopTaskTransitionHandler.setOnTaskResizeAnimationListener(onTaskResizeAnimationListener);
        this.exitDesktopTaskTransitionHandler.setOnTaskResizeAnimationListener(onTaskResizeAnimationListener);
        this.dragToDesktopTransitionHandler.setOnTaskResizeAnimationListener(onTaskResizeAnimationListener);
        this.desktopImmersiveController.setOnTaskResizeAnimationListener(onTaskResizeAnimationListener);
        this.desktopFullscreenRequestHandler.setOnTaskResizeAnimationListener(onTaskResizeAnimationListener);
    }

    public final void setPipScheduler(PipScheduler pipScheduler) {
        this.mPipScheduler = pipScheduler;
    }

    public final void setPreserveDisplayRequestHandler(PreserveDisplayRequestHandler preserveDisplayRequestHandler) {
        this.preserveDisplayRequestHandler = preserveDisplayRequestHandler;
    }

    public final void setSplitScreenController(SplitScreenController splitScreenController) {
        this.splitScreenController = splitScreenController;
        this.dragToDesktopTransitionHandler.setSplitScreenController(splitScreenController);
    }

    public final void setTaskRegionListener(Consumer<Region> consumer, Executor executor) {
        this.userRepositories.getCurrent().setExclusionRegionListener(consumer, executor);
    }

    public final boolean shouldPlayDesktopAnimation(TransitionRequestInfo transitionRequestInfo) {
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        if (triggerTask == null) {
            return false;
        }
        DesktopRepository profile = this.userRepositories.getProfile(triggerTask.userId);
        if (profile.isAnyDeskActive(triggerTask.displayId) && TransitionUtil.isOpeningType(transitionRequestInfo.getType()) && profile.getTaskInFullImmersiveState(triggerTask.displayId) != null) {
            if (TaskInfoKt.isFullscreen(triggerTask)) {
                return shouldFullscreenTaskLaunchSwitchToDesktop(triggerTask, transitionRequestInfo.getType());
            }
            if (triggerTask.isFreeform() && !shouldFreeformTaskLaunchSwitchToFullscreen(triggerTask)) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public final void showDesktopApps(int i, int i2, RemoteTransition remoteTransition, Integer num, DesktopModeTransitionSource desktopModeTransitionSource) {
        logV("showDesktopApps", new Object[0]);
        activateDefaultDeskInDisplay(i, i2, remoteTransition, num, desktopModeTransitionSource);
    }

    public final void snapToHalfScreen(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Rect rect, SnapPosition snapPosition, DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger, DesktopModeEventLogger.Companion.InputMethod inputMethod) {
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo.userId);
        Integer deskIdForTask = profile.getDeskIdForTask(runningTaskInfo.taskId);
        this.desktopModeEventLogger.logTaskResizingStarted(resizeTrigger, inputMethod, runningTaskInfo, Integer.valueOf(rect.width()), Integer.valueOf(rect.height()), this.displayController, deskIdForTask);
        Rect snapBounds = getSnapBounds(runningTaskInfo.displayId, snapPosition);
        this.desktopModeEventLogger.logTaskResizingEnded(resizeTrigger, inputMethod, runningTaskInfo, Integer.valueOf(snapBounds.width()), Integer.valueOf(snapBounds.height()), this.displayController, deskIdForTask);
        if (DesktopExperienceFlags.ENABLE_BOUNDS_RESTORING_ON_DRAG_EXIT.isTrue()) {
            profile.saveBoundsBeforeSnapOrMaximize(runningTaskInfo.taskId, runningTaskInfo.configuration.windowConfiguration.getBounds());
        }
        this.desktopScrimController.handleOnSnapped(this.snapController.snapToHalfScreen(runningTaskInfo, rect, snapPosition), runningTaskInfo, snapPosition);
    }

    public final void startDragToDesktop(ActivityManager.RunningTaskInfo runningTaskInfo, MoveToDesktopAnimator moveToDesktopAnimator, SurfaceControl surfaceControl, Runnable runnable) {
        logV("startDragToDesktop taskId=%d", Integer.valueOf(runningTaskInfo.taskId));
        this.interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withSurface(107, this.context, surfaceControl, this.handler).setTimeout(APP_HANDLE_DRAG_CUJ_TIMEOUT_MS));
        this.dragToDesktopTransitionHandler.startDragToDesktopTransition(runningTaskInfo, moveToDesktopAnimator, this.visualIndicator, runnable);
    }

    public final void startLaunchIntentTransition(PendingIntent pendingIntent, Bundle bundle, int i, int i2) {
        logV("startLaunchIntentTransition: displayId=%d userId=%d pendingIntent=%s options=%s", Integer.valueOf(i), Integer.valueOf(i2), pendingIntent, bundle);
        if (this.lockTaskChangeListener.isTaskLocked()) {
            if (isAnyDeskActive$default(this, i, 0, 2, null)) {
                Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i, "Device is in locked task mode, but a desk is active on displayId="));
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            ActivityOptions activityOptionsFromBundle = ActivityOptions.fromBundle(bundle);
            activityOptionsFromBundle.setPendingIntentBackgroundActivityStartMode(3);
            activityOptionsFromBundle.setLaunchWindowingMode(1);
            activityOptionsFromBundle.setLaunchDisplayId(i);
            windowContainerTransaction.sendPendingIntent(pendingIntent, (Intent) null, activityOptionsFromBundle.toBundle());
            this.transitions.startTransition(1, windowContainerTransaction, null);
            return;
        }
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        if (displayLayout == null) {
            return;
        }
        Rect rectCalculateRememberedBounds = calculateRememberedBounds(profile, pendingIntent.getIntent().resolveActivity(this.userProfileContexts.getOrCreate(i2).getPackageManager()), displayLayout, null);
        Rect rectCalculateDefaultDesktopTaskBounds = rectCalculateRememberedBounds == null ? DesktopModeUtils.calculateDefaultDesktopTaskBounds(displayLayout) : rectCalculateRememberedBounds;
        Integer orCreateDefaultDeskId = getOrCreateDefaultDeskId(i, i2);
        if (orCreateDefaultDeskId != null) {
            int iIntValue = orCreateDefaultDeskId.intValue();
            Rect rect = new Rect();
            displayLayout.getStableBounds(rect);
            DesktopModeUtils.cascadeWindow(this.context, this.recentTasksController, profile, this.shellTaskOrganizer, rectCalculateDefaultDesktopTaskBounds, displayLayout, iIntValue, rect, rectCalculateRememberedBounds != null);
            ActivityOptions activityOptionsFromBundle2 = ActivityOptions.fromBundle(bundle);
            activityOptionsFromBundle2.setLaunchWindowingMode(5);
            activityOptionsFromBundle2.setPendingIntentBackgroundActivityStartMode(3);
            activityOptionsFromBundle2.setLaunchBounds(rectCalculateDefaultDesktopTaskBounds);
            activityOptionsFromBundle2.setLaunchDisplayId(i);
            activityOptionsFromBundle2.setFlexibleLaunchSize(rectCalculateRememberedBounds == null);
            windowContainerTransaction2.sendPendingIntent(pendingIntent, (Intent) null, activityOptionsFromBundle2.toBundle());
            startLaunchTransition$default(this, 1, windowContainerTransaction2, null, null, orCreateDefaultDeskId, i, i2, null, null, activityOptionsFromBundle2.getLaunchBounds(), activityOptionsFromBundle2.getFlexibleLaunchSize(), 392, null);
        }
    }

    @VisibleForTesting
    public final IBinder startLaunchTransition(int i, WindowContainerTransaction windowContainerTransaction, Integer num, RemoteTransition remoteTransition, Integer num2, int i2, int i3, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason, DragEvent dragEvent, Rect rect, boolean z) {
        DesktopRepository desktopRepository;
        Integer num3;
        boolean z2;
        int i4;
        DesktopTasksController desktopTasksController;
        WindowContainerTransaction windowContainerTransaction2;
        RunOnTransitStart runOnTransitStart;
        Integer num4;
        IBinder iBinderStartSwitchDeskTransition;
        Function1 runOnTransitionStart;
        Rect bounds;
        Configuration configuration;
        WindowConfiguration windowConfiguration;
        Intent intent;
        Intent intent2;
        this.snapController.onTaskLaunchStarted();
        logV("startLaunchTransition type=%s launchingTaskId=%d deskId=%d displayId=%d requestedTaskBounds=%s flexibleLaunchSize=%b", WindowManager.transitTypeToString(i), num, num2, Integer.valueOf(i2), rect, Boolean.valueOf(z));
        DesktopRepository profile = this.userRepositories.getProfile(i3);
        DesktopImmersiveController.ExitResult exitResultExitImmersiveIfApplicable = this.desktopImmersiveController.exitImmersiveIfApplicable(windowContainerTransaction, i2, num, DesktopImmersiveController.ExitReason.TASK_LAUNCH);
        boolean z3 = (num2 == null || profile.isDeskActive(num2.intValue())) ? false : true;
        if (z3) {
            windowContainerTransaction2 = new WindowContainerTransaction();
            if (num2 == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Desk id must be non-null when activating");
                return null;
            }
            desktopRepository = profile;
            num3 = num;
            z2 = true;
            RunOnTransitStart runOnTransitStartAddDeskActivationChanges$default = addDeskActivationChanges$default(this, num2.intValue(), windowContainerTransaction2, null, false, i3, false, 0, DesktopModeEventLogger.Companion.EnterReason.APP_FREEFORM_INTENT, profile.isAnyDeskActive(i2), 108, null);
            desktopTasksController = this;
            i4 = i3;
            windowContainerTransaction2.merge(windowContainerTransaction, true);
            if (!desktopTasksController.desktopState.enableMultipleDesktops()) {
                desktopTasksController.desktopRemoteListener.onEnterDesktopModeTransitionStarted(desktopTasksController.desktopAnimationConfiguration.getToDesktopAnimationDurationMs());
            }
            runOnTransitStart = runOnTransitStartAddDeskActivationChanges$default;
        } else {
            desktopRepository = profile;
            num3 = num;
            z2 = true;
            i4 = i3;
            desktopTasksController = this;
            windowContainerTransaction2 = windowContainerTransaction;
            runOnTransitStart = null;
        }
        PipTransitionState pipTransitionState = (PipTransitionState) OptionalsKt.getOrNull(desktopTasksController.pipTransitionState);
        TaskInfo pipTaskInfo = pipTransitionState != null ? pipTransitionState.getPipTaskInfo() : null;
        ComponentName component = (pipTaskInfo == null || (intent2 = pipTaskInfo.baseIntent) == null) ? null : intent2.getComponent();
        if (pipTaskInfo != null && component != null) {
            for (WindowContainerTransaction.HierarchyOp hierarchyOp : windowContainerTransaction.getHierarchyOps()) {
                if (hierarchyOp.getType() == 7) {
                    PendingIntent pendingIntent = hierarchyOp.getPendingIntent();
                    if (Intrinsics.areEqual((pendingIntent == null || (intent = pendingIntent.getIntent()) == null) ? null : intent.getComponent(), component)) {
                        desktopTasksController.logV("Scheduling exit PiP via expand on app launch for %s", component);
                        PipScheduler pipScheduler = desktopTasksController.mPipScheduler;
                        if (pipScheduler == null) {
                            pipScheduler = null;
                        }
                        pipScheduler.scheduleExitPipViaExpand(z2, i2);
                        return new Binder();
                    }
                }
            }
        }
        Integer numCloseTopTransparentFullscreenTask = num2 != null ? desktopTasksController.closeTopTransparentFullscreenTask(windowContainerTransaction2, num2.intValue(), num3, i4) : null;
        DesktopRepository desktopRepository2 = desktopRepository;
        if (desktopRepository2.isAnyDeskActive(i2) && z3) {
            iBinderStartSwitchDeskTransition = desktopTasksController.desktopMixedTransitionHandler.startSwitchDeskTransition(i, windowContainerTransaction2);
            num4 = num3;
        } else if (remoteTransition == null) {
            desktopTasksController.logV("startLaunchTransition -- no remoteTransition -- wct = %s", windowContainerTransaction2);
            DesktopMixedTransitionHandler desktopMixedTransitionHandler = desktopTasksController.desktopMixedTransitionHandler;
            DesktopImmersiveController.ExitResult.Exit exitAsExit = exitResultExitImmersiveIfApplicable.asExit();
            Integer num5 = num3;
            IBinder iBinderStartLaunchTransition = desktopMixedTransitionHandler.startLaunchTransition(i, windowContainerTransaction2, num5, numCloseTopTransparentFullscreenTask, exitAsExit != null ? Integer.valueOf(exitAsExit.getExitingTask()) : null, dragEvent);
            num4 = num5;
            iBinderStartSwitchDeskTransition = iBinderStartLaunchTransition;
        } else {
            WindowContainerTransaction windowContainerTransaction3 = windowContainerTransaction2;
            num4 = num3;
            OneShotRemoteHandler oneShotRemoteHandler = new OneShotRemoteHandler(desktopTasksController.mainExecutor, desktopTasksController.transitions.getLeashManager(), remoteTransition);
            IBinder iBinderStartTransition = desktopTasksController.transitions.startTransition(i, windowContainerTransaction3, oneShotRemoteHandler);
            oneShotRemoteHandler.setTransition(iBinderStartTransition);
            iBinderStartSwitchDeskTransition = iBinderStartTransition;
        }
        if (num2 != null) {
            iBinderStartSwitchDeskTransition.getClass();
            desktopTasksController.addPendingTaskLimitTransition(iBinderStartSwitchDeskTransition, num2.intValue(), num4);
            if (!z) {
                if (rect != null && !rect.isEmpty()) {
                    bounds = rect;
                } else if (num4 != null) {
                    ActivityManager.RunningTaskInfo runningTaskInfo = desktopTasksController.shellTaskOrganizer.getRunningTaskInfo(num4.intValue());
                    bounds = (runningTaskInfo == null || (configuration = runningTaskInfo.configuration) == null || (windowConfiguration = configuration.windowConfiguration) == null) ? null : windowConfiguration.getBounds();
                } else {
                    bounds = null;
                }
                if (bounds != null) {
                    desktopTasksController.desktopScrimController.updateDesktopScrimIfNeeded(i2, i4, num4, num2, bounds);
                }
            }
        }
        if (num != null && desktopRepository2.isMinimizedTask(num.intValue())) {
            iBinderStartSwitchDeskTransition.getClass();
            desktopTasksController.addPendingUnminimizeTransition(iBinderStartSwitchDeskTransition, i2, num.intValue(), unminimizeReason);
        }
        if (runOnTransitStart != null) {
            iBinderStartSwitchDeskTransition.getClass();
            runOnTransitStart.invoke(iBinderStartSwitchDeskTransition);
        }
        DesktopImmersiveController.ExitResult.Exit exitAsExit2 = exitResultExitImmersiveIfApplicable.asExit();
        if (exitAsExit2 != null && (runOnTransitionStart = exitAsExit2.getRunOnTransitionStart()) != null) {
            iBinderStartSwitchDeskTransition.getClass();
            runOnTransitionStart.invoke(iBinderStartSwitchDeskTransition);
        }
        iBinderStartSwitchDeskTransition.getClass();
        return iBinderStartSwitchDeskTransition;
    }

    public final void syncSurfaceState(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        if (this.desktopConfig.useRoundedCorners()) {
            float dimensionPixelSize = this.context.getResources().getDimensionPixelSize(com.android.wm.shell.shared.R.dimen.desktop_windowing_freeform_rounded_corner_radius);
            List changes = transitionInfo.getChanges();
            ArrayList arrayList = new ArrayList();
            for (Object obj : changes) {
                ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) obj).getTaskInfo();
                if (taskInfo != null && taskInfo.getWindowingMode() == 5) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                transaction.setCornerRadius(((TransitionInfo.Change) obj2).getLeash(), dimensionPixelSize);
            }
        }
    }

    public final void toggleDesktopTaskSize(ActivityManager.RunningTaskInfo runningTaskInfo, ToggleTaskSizeInteraction toggleTaskSizeInteraction) {
        ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
        DesktopRepository profile = this.userRepositories.getProfile(runningTaskInfo2.userId);
        Rect bounds = runningTaskInfo2.configuration.windowConfiguration.getBounds();
        Integer deskIdForTask = profile.getDeskIdForTask(runningTaskInfo2.taskId);
        this.desktopModeEventLogger.logTaskResizingStarted(toggleTaskSizeInteraction.getResizeTrigger(), toggleTaskSizeInteraction.getInputMethod(), runningTaskInfo2, Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height()), this.displayController, deskIdForTask);
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(runningTaskInfo2.displayId);
        if (displayLayout == null) {
            return;
        }
        Rect rect = new Rect();
        boolean z = false;
        boolean z2 = toggleTaskSizeInteraction.getDirection() == ToggleTaskSizeInteraction.Direction.RESTORE;
        boolean z3 = toggleTaskSizeInteraction.getDirection() == ToggleTaskSizeInteraction.Direction.MAXIMIZE;
        if (z2) {
            Rect rectRemoveBoundsBeforeSnapOrMaximize = profile.removeBoundsBeforeSnapOrMaximize(runningTaskInfo2.taskId);
            if (rectRemoveBoundsBeforeSnapOrMaximize != null) {
                rect.set(rectRemoveBoundsBeforeSnapOrMaximize);
            } else {
                runningTaskInfo2 = runningTaskInfo;
                rect.set(DesktopModeUtils.calculateInitialBounds$default(displayLayout, runningTaskInfo, 0.0f, 0, null, 28, null));
            }
        } else {
            this.snapController.removeTaskIfTiled(runningTaskInfo2.displayId, runningTaskInfo2.taskId);
            profile.saveBoundsBeforeSnapOrMaximize(runningTaskInfo2.taskId, bounds);
            rect.set(DesktopModeUtils.calculateMaximizeBounds(displayLayout, runningTaskInfo2));
        }
        if (z2 && isTaskSnappedToHalfScreen(runningTaskInfo2.displayId, rect)) {
            z = true;
        }
        logD("willMaximize = %b", Boolean.valueOf(z3));
        logD("shouldRestoreToSnap = %b", Boolean.valueOf(z));
        this.desktopScrimController.handleToggleTaskSize(z3, runningTaskInfo2, z);
        WindowContainerTransaction bounds2 = new WindowContainerTransaction().setBounds(runningTaskInfo2.token, rect);
        DesktopModeUiEventLogger.DesktopUiEventEnum uiEvent = toggleTaskSizeInteraction.getUiEvent();
        if (uiEvent != null) {
            this.desktopModeUiEventLogger.log(runningTaskInfo2, uiEvent);
        }
        this.desktopModeEventLogger.logTaskResizingEnded(toggleTaskSizeInteraction.getResizeTrigger(), toggleTaskSizeInteraction.getInputMethod(), runningTaskInfo2, Integer.valueOf(rect.width()), Integer.valueOf(rect.height()), this.displayController, deskIdForTask);
        ToggleResizeDesktopTaskTransitionHandler.startTransition$default(this.toggleResizeDesktopTaskTransitionHandler, bounds2, toggleTaskSizeInteraction.getAnimationStartBounds(), null, true, 4, null);
    }

    public final void toggleFocusedTaskFullscreenState(int i, int i2, DesktopModeTransitionSource desktopModeTransitionSource) {
        ActivityManager.RunningTaskInfo focusedDesktopTask = getFocusedDesktopTask(i, i2);
        if (focusedDesktopTask != null) {
            moveDesktopTaskToFullscreen(focusedDesktopTask, i, desktopModeTransitionSource);
            return;
        }
        List<ActivityManager.RunningTaskInfo> focusedNonDesktopTasks = getFocusedNonDesktopTasks(i, i2);
        int size = focusedNonDesktopTasks.size();
        if (size != 0) {
            if (size != 1) {
                if (size != 2) {
                    logW("DesktopTasksController: Cannot toggle fullscreen state, expected less than 3 focused tasks but found %d", Integer.valueOf(focusedNonDesktopTasks.size()));
                    return;
                }
                SplitScreenController splitScreenController = this.splitScreenController;
                if (splitScreenController == null) {
                    splitScreenController = null;
                }
                splitScreenController.goToFullscreenFromSplit();
                return;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) CollectionsKt___CollectionsKt.single((List) focusedNonDesktopTasks);
            if (desktopModeTransitionSource == DesktopModeTransitionSource.KEYBOARD_SHORTCUT && runningTaskInfo.taskId == getDraggingTaskId()) {
                logW("DesktopTasksController: Abandon keyboard shortcut attempt to toggle from fullscreen to Desktop because task with id=%d is mid-drag", Integer.valueOf(runningTaskInfo.taskId));
            } else if (runningTaskInfo.getWindowingMode() != 1) {
                logW("DesktopTasksController: Abandon keyboard shortcut attempt to toggle fullscreen as the task with id=%d is not in fullscreen nor a Desktop task", Integer.valueOf(runningTaskInfo.taskId));
            } else {
                moveFullscreenTaskToDesktop(runningTaskInfo, desktopModeTransitionSource);
            }
        }
    }

    @VisibleForTesting
    public final RunOnTransitStart updateDesksActivationOnDisconnection(int i, int i2, int i3, WindowContainerTransaction windowContainerTransaction, boolean z) {
        return z ? addDeskActivationChanges$default(this, i, windowContainerTransaction, null, false, i3, false, i2, DesktopModeEventLogger.Companion.EnterReason.DESK_REPARENT, false, 300, null) : addDeskDeactivationChanges$default(this, windowContainerTransaction, Integer.valueOf(i), i3, i2, false, DesktopModeEventLogger.Companion.ExitReason.DISPLAY_DISCONNECTED, 16, null);
    }

    public final DesktopModeVisualIndicator.IndicatorType updateVisualIndicator(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, int i, float f, float f2, DesktopModeVisualIndicator.DragStartState dragStartState) {
        return getOrCreateVisualIndicator(runningTaskInfo, surfaceControl, i, dragStartState).updateIndicatorType(i, new PointF(f, f2));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DesktopTaskToFrontReason.values().length];
                try {
                    iArr[DesktopTaskToFrontReason.UNKNOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DesktopTaskToFrontReason.TASKBAR_TAP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DesktopTaskToFrontReason.ALT_TAB.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DesktopTaskToFrontReason.TASKBAR_MANAGE_WINDOW.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DesktopModeEventLogger.Companion.UnminimizeReason toUnminimizeReason(DesktopTaskToFrontReason desktopTaskToFrontReason) {
            int i = WhenMappings.$EnumSwitchMapping$0[desktopTaskToFrontReason.ordinal()];
            if (i == 1) {
                return DesktopModeEventLogger.Companion.UnminimizeReason.UNKNOWN;
            }
            if (i == 2) {
                return DesktopModeEventLogger.Companion.UnminimizeReason.TASKBAR_TAP;
            }
            if (i == 3) {
                return DesktopModeEventLogger.Companion.UnminimizeReason.ALT_TAB;
            }
            if (i == 4) {
                return DesktopModeEventLogger.Companion.UnminimizeReason.TASKBAR_MANAGE_WINDOW;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }

        public final ActivityManager.RunningTaskInfo getSplitFocusedTask(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
            return runningTaskInfo.taskId == runningTaskInfo2.parentTaskId ? runningTaskInfo2 : runningTaskInfo;
        }

        private Companion() {
        }
    }

    @Deprecated
    public final boolean canCreateDesks(int i) {
        return this.desksController.canCreateDesks(i);
    }

    @Deprecated
    public final Integer getActiveDeskId(int i, int i2) {
        return this.desksController.getActiveDeskId(i, i2);
    }

    @Deprecated
    public final boolean isAnyDeskActive(int i, int i2) {
        return this.desksController.isAnyDeskActive(i, i2);
    }

    public static /* synthetic */ void moveTaskToFront$default(DesktopTasksController desktopTasksController, ActivityManager.RunningTaskInfo runningTaskInfo, RemoteTransition remoteTransition, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason, int i, Object obj) {
        if ((i & 2) != 0) {
            remoteTransition = null;
        }
        if ((i & 4) != 0) {
            unminimizeReason = DesktopModeEventLogger.Companion.UnminimizeReason.UNKNOWN;
        }
        desktopTasksController.moveTaskToFront(runningTaskInfo, remoteTransition, unminimizeReason);
    }

    public final boolean moveTaskToDefaultDeskAndActivate(int i, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition) {
        return moveTaskToDefaultDeskAndActivate$default(this, i, windowContainerTransaction, desktopModeTransitionSource, remoteTransition, null, null, 48, null);
    }

    public final boolean moveTaskToDefaultDeskAndActivate(int i, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback) {
        return moveTaskToDefaultDeskAndActivate$default(this, i, windowContainerTransaction, desktopModeTransitionSource, remoteTransition, iMoveToDesktopCallback, null, 32, null);
    }

    public final boolean moveTaskToDefaultDeskAndActivate(int i, DesktopModeTransitionSource desktopModeTransitionSource) {
        return moveTaskToDefaultDeskAndActivate$default(this, i, null, desktopModeTransitionSource, null, null, null, 58, null);
    }

    public final boolean moveTaskToDefaultDeskAndActivate(int i, WindowContainerTransaction windowContainerTransaction, DesktopModeTransitionSource desktopModeTransitionSource) {
        return moveTaskToDefaultDeskAndActivate$default(this, i, windowContainerTransaction, desktopModeTransitionSource, null, null, null, 56, null);
    }

    public static /* synthetic */ void removeDesk$default(DesktopTasksController desktopTasksController, int i, int i2, int i3, DesktopModeEventLogger.Companion.ExitReason exitReason, boolean z, boolean z2, boolean z3, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            z = false;
        }
        if ((i4 & 32) != 0) {
            z2 = false;
        }
        if ((i4 & 64) != 0) {
            z3 = true;
        }
        desktopTasksController.removeDesk(i, i2, i3, exitReason, z, z2, z3);
    }

    public final void moveToFullscreen(int i, DesktopModeTransitionSource desktopModeTransitionSource) {
        moveToFullscreen$default(this, i, desktopModeTransitionSource, null, 4, null);
    }

    public final void requestFloat(ActivityManager.RunningTaskInfo runningTaskInfo) {
        requestFloat$default(this, runningTaskInfo, null, 2, null);
    }

    public final void moveTaskToFront(int i, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason) {
        moveTaskToFront$default(this, i, 0, null, unminimizeReason, 6, null);
    }

    public final void moveTaskToFront(int i, int i2, RemoteTransition remoteTransition, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            moveBackgroundTaskToFront(i, i2, remoteTransition, unminimizeReason);
            this.shellTaskOrganizer.getRunningTaskInfo(i);
        } else {
            moveTaskToFront(runningTaskInfo, remoteTransition, unminimizeReason);
        }
    }

    public final void moveTaskToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        moveTaskToFront$default(this, runningTaskInfo, null, null, 4, null);
    }

    public final void moveTaskToFront(int i, int i2, DesktopModeEventLogger.Companion.UnminimizeReason unminimizeReason) {
        moveTaskToFront$default(this, i, i2, null, unminimizeReason, 4, null);
    }

    public final void requestSplit(ActivityManager.RunningTaskInfo runningTaskInfo) {
        requestSplit$default(this, runningTaskInfo, false, 2, null);
    }

    public final void onRecentsInDesktopAnimationFinishing(IBinder iBinder, WindowContainerTransaction windowContainerTransaction, boolean z, Integer num) {
        onRecentsInDesktopAnimationFinishing$default(this, iBinder, windowContainerTransaction, z, 0, num, 8, null);
    }

    public final void removeDesk(int i, int i2, DesktopModeEventLogger.Companion.ExitReason exitReason, boolean z, boolean z2, boolean z3) {
        DesktopRepository profile = this.userRepositories.getProfile(i2);
        if (!profile.getAllDeskIds().contains(Integer.valueOf(i))) {
            logW("Request to remove desk=%d but desk not found for user=%d", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            removeDesk(profile.getDisplayForDesk(i), i, i2, exitReason, z, z2, z3);
        }
    }
}
