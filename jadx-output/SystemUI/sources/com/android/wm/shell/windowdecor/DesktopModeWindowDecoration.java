package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.app.assist.AssistContent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Size;
import android.view.Choreographer;
import android.view.Display;
import android.view.IWindowSession;
import android.view.InsetsState;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.widget.ImageButton;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.TaskSnapshot;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebGenericLinksParser;
import com.android.wm.shell.apptoweb.AppToWebUtils;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.apptoweb.DialogLifecycleListener;
import com.android.wm.shell.apptoweb.OpenByDefaultDialog;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.multiinstance.ManageWindowsViewContainer;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.HandleMenu;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.caption.OccludingElement;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.ExclusionRegionListener;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.viewholder.AppHandleIdentifier;
import com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import com.android.wm.shell.windowdecor.viewholder.util.LargeHeaderDimensions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Deprecated
/* loaded from: classes7.dex */
public class DesktopModeWindowDecoration extends WindowDecoration<WindowDecorLinearLayout> implements HandleMenuController, ManageWindowsMenuController, LayoutMenuController {

    @VisibleForTesting
    static final long CLOSE_LAYOUT_MENU_DELAY_MS = 150;
    private static final String TAG = "DesktopModeWindowDecoration";
    private final AppHandleViewHolder.Factory mAppHandleViewHolderFactory;
    private final AppHeaderViewHolder.Factory mAppHeaderViewHolderFactory;
    private long mAppToWebEducationRequestTimestamp;
    private final AssistContentRequester mAssistContentRequester;
    private CapturedLink mCapturedLink;
    private final Choreographer mChoreographer;
    private final Function0 mCloseHandleMenuFunction;
    private final Function0 mCloseLayoutMenuFunction;
    private final Runnable mCloseLayoutMenuRunnable;
    private final DecorThemeUtil.Factory mDecorThemeUtilFactory;
    private final DesktopConfig mDesktopConfig;
    private final DesktopModeCompatPolicy mDesktopModeCompatPolicy;
    private final DesktopModeUiEventLogger mDesktopModeUiEventLogger;
    private final DesktopState mDesktopState;
    private final DesktopTasksController mDesktopTasksController;
    private final DesktopUserRepositories mDesktopUserRepositories;
    private DragResizeWindowGeometry.DisabledEdge mDisabledResizingEdge;
    private DragPositioningCallback mDragPositioningCallback;
    private DragResizeInputListener mDragResizeListener;
    private ExclusionRegionListener mExclusionRegionListener;
    private final FocusTransitionObserver mFocusTransitionObserver;
    private Uri mGenericLink;
    private final AppToWebGenericLinksParser mGenericLinksParser;
    private WindowDecorLinearLayout.GestureInterceptor mGestureInterceptor;
    private HandleMenu mHandleMenu;
    private final HandleMenu.HandleMenuFactory mHandleMenuFactory;

    @ShellMainThread
    private final Handler mHandler;
    private boolean mInjectingGestureOfInterest;
    private boolean mIsDragging;
    private boolean mIsHeaderMaximizeButtonHovered;
    private boolean mIsLayoutMenuHovered;
    private boolean mIsRecentsTransitionRunning;
    private Rect mLastValidDragArea;
    private LayoutMenu mLayoutMenu;
    private final LayoutMenuFactory mLayoutMenuFactory;
    private final LockTaskChangeListener mLockTaskChangeListener;

    @ShellMainThread
    private final MainCoroutineDispatcher mMainDispatcher;

    @ShellMainThread
    private final ShellExecutor mMainExecutor;

    @ShellMainThread
    private final CoroutineScope mMainScope;
    private ManageWindowsViewContainer mManageWindowsMenu;
    private boolean mMinimumInstancesFound;
    private final MultiInstanceHelper mMultiInstanceHelper;
    private View.OnClickListener mOnCaptionButtonClickListener;
    private View.OnGenericMotionListener mOnCaptionGenericMotionListener;
    private View.OnLongClickListener mOnCaptionLongClickListener;
    private OpenByDefaultDialog mOpenByDefaultDialog;
    private final PinnedLayerController mPinnedLayerController;
    private final Point mPositionInParent;
    private WindowDecoration.RelayoutParams mRelayoutParams;
    private ResizeVeil mResizeVeil;
    private final WindowDecoration.RelayoutResult<WindowDecorLinearLayout> mResult;
    private final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    private final SplitScreenController mSplitScreenController;
    private final SyncTransactionQueue mSyncQueue;

    @NonNull
    private final WindowDecorTaskResourceLoader mTaskResourceLoader;
    private final Transitions mTransitions;
    private Uri mWebUri;
    private final WindowDecorCaptionRepository mWindowDecorCaptionRepository;
    private WindowDecorationViewHolder mWindowDecorViewHolder;
    private final WindowDecorationActions mWindowDecorationActions;
    private final WindowManagerWrapper mWindowManagerWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    class CapturedLink {
        private final long mTimeStamp;
        private final Uri mUri;
        private boolean mUsed;

        public CapturedLink(@NonNull Uri uri, long j) {
            this.mUri = uri;
            this.mTimeStamp = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUsed() {
            this.mUsed = true;
        }
    }

    public DesktopModeWindowDecoration(Context context, @NonNull Context context2, DisplayController displayController, @NonNull WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread ShellExecutor shellExecutor2, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, AppHeaderViewHolder.Factory factory, AppHandleViewHolder.Factory factory2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, AppToWebGenericLinksParser appToWebGenericLinksParser, AssistContentRequester assistContentRequester, Supplier<SurfaceControl.Builder> supplier, Supplier<SurfaceControl.Transaction> supplier2, Supplier<WindowContainerTransaction> supplier3, Supplier<SurfaceControl> supplier4, WindowManagerWrapper windowManagerWrapper, WindowDecoration.SurfaceControlViewHostFactory surfaceControlViewHostFactory, @NonNull WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, LayoutMenuFactory layoutMenuFactory, HandleMenu.HandleMenuFactory handleMenuFactory, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeEventLogger desktopModeEventLogger, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, LockTaskChangeListener lockTaskChangeListener, FocusTransitionObserver focusTransitionObserver, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory3) {
        super(context, handler, transitions, context2, displayController, shellTaskOrganizer, runningTaskInfo, surfaceControl, supplier, supplier2, supplier3, supplier4, surfaceControlViewHostFactory, windowDecorViewHostSupplier, desktopModeEventLogger, shellExecutor2);
        this.mRelayoutParams = new WindowDecoration.RelayoutParams();
        this.mDisabledResizingEdge = DragResizeWindowGeometry.DisabledEdge.NONE;
        this.mResult = new WindowDecoration.RelayoutResult<>();
        this.mPositionInParent = new Point();
        this.mIsHeaderMaximizeButtonHovered = false;
        this.mIsLayoutMenuHovered = false;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda21 desktopModeWindowDecoration$$ExternalSyntheticLambda21 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda21();
        desktopModeWindowDecoration$$ExternalSyntheticLambda21.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCloseLayoutMenuRunnable = desktopModeWindowDecoration$$ExternalSyntheticLambda21;
        this.mIsRecentsTransitionRunning = false;
        this.mIsDragging = false;
        this.mLastValidDragArea = null;
        this.mInjectingGestureOfInterest = false;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda2 desktopModeWindowDecoration$$ExternalSyntheticLambda2 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda2(4);
        desktopModeWindowDecoration$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCloseLayoutMenuFunction = desktopModeWindowDecoration$$ExternalSyntheticLambda2;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda2 desktopModeWindowDecoration$$ExternalSyntheticLambda22 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda2(5);
        desktopModeWindowDecoration$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCloseHandleMenuFunction = desktopModeWindowDecoration$$ExternalSyntheticLambda22;
        this.mSplitScreenController = splitScreenController;
        this.mHandler = handler;
        this.mMainExecutor = shellExecutor;
        this.mMainDispatcher = mainCoroutineDispatcher;
        this.mMainScope = coroutineScope;
        this.mTransitions = transitions;
        this.mChoreographer = choreographer;
        this.mSyncQueue = syncTransactionQueue;
        this.mAppHeaderViewHolderFactory = factory;
        this.mAppHandleViewHolderFactory = factory2;
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.mGenericLinksParser = appToWebGenericLinksParser;
        this.mAssistContentRequester = assistContentRequester;
        this.mLayoutMenuFactory = layoutMenuFactory;
        this.mHandleMenuFactory = handleMenuFactory;
        this.mMultiInstanceHelper = multiInstanceHelper;
        this.mWindowManagerWrapper = windowManagerWrapper;
        this.mWindowDecorCaptionRepository = windowDecorCaptionRepository;
        this.mDesktopUserRepositories = desktopUserRepositories;
        this.mTaskResourceLoader = windowDecorTaskResourceLoader;
        windowDecorTaskResourceLoader.onWindowDecorCreated(runningTaskInfo);
        this.mDesktopModeCompatPolicy = desktopModeCompatPolicy;
        this.mDesktopModeUiEventLogger = desktopModeUiEventLogger;
        this.mDesktopState = desktopState;
        this.mDesktopConfig = desktopConfig;
        this.mWindowDecorationActions = windowDecorationActions;
        this.mLockTaskChangeListener = lockTaskChangeListener;
        this.mFocusTransitionObserver = focusTransitionObserver;
        this.mPinnedLayerController = pinnedLayerController;
        this.mDesktopTasksController = desktopTasksController;
        this.mDecorThemeUtilFactory = factory3;
    }

    @Nullable
    private AppHandleViewHolder asAppHandle(WindowDecorationViewHolder windowDecorationViewHolder) {
        if (windowDecorationViewHolder instanceof AppHandleViewHolder) {
            return (AppHandleViewHolder) windowDecorationViewHolder;
        }
        return null;
    }

    @Nullable
    private AppHeaderViewHolder asAppHeader(WindowDecorationViewHolder windowDecorationViewHolder) {
        if (windowDecorationViewHolder instanceof AppHeaderViewHolder) {
            return (AppHeaderViewHolder) windowDecorationViewHolder;
        }
        return null;
    }

    private Point calculateLayoutMenuPosition(int i, int i2) {
        Point point = new Point();
        this.mContext.getResources();
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(this.mTaskInfo.displayId);
        if (displayLayout == null) {
            return point;
        }
        int iWidth = displayLayout.width();
        int iHeight = displayLayout.height();
        int captionHeight = getCaptionHeight(this.mTaskInfo.getWindowingMode());
        ImageButton imageButton = (ImageButton) ((WindowDecorLinearLayout) this.mResult.mRootView).findViewById(R.id.maximize_window);
        int[] iArr = new int[2];
        imageButton.getLocationInWindow(iArr);
        int width = (this.mPositionInParent.x + iArr[0]) - ((i - imageButton.getWidth()) / 2);
        int i3 = this.mPositionInParent.y + captionHeight;
        int i4 = i3 + i2;
        int i5 = width >= 0 ? width + i > iWidth ? iWidth - i : width : 0;
        if (i4 > iHeight) {
            i3 = iHeight - i2;
        }
        return new Point(i5, i3);
    }

    @Nullable
    private Rect calculateValidDragArea() {
        if (!isAppHeader(this.mWindowDecorViewHolder)) {
            return null;
        }
        int iLoadDimensionPixelSize = WindowDecoration.loadDimensionPixelSize(this.mContext.getResources(), R.dimen.desktop_mode_app_details_width_minus_text) + ((AppHeaderViewHolder) this.mWindowDecorViewHolder).getAppNameTextWidth();
        int iLoadDimensionPixelSize2 = WindowDecoration.loadDimensionPixelSize(this.mContext.getResources(), R.dimen.freeform_required_visible_empty_space_in_header);
        int iLoadDimensionPixelSize3 = WindowDecoration.loadDimensionPixelSize(this.mContext.getResources(), R.dimen.desktop_mode_right_edge_buttons_width);
        int iWidth = this.mTaskInfo.configuration.windowConfiguration.getBounds().width();
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(this.mTaskInfo.displayId);
        int iWidth2 = displayLayout.width();
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        return new Rect(determineMinX(iLoadDimensionPixelSize, iLoadDimensionPixelSize3, iLoadDimensionPixelSize2, iWidth), rect.top, determineMaxX(iLoadDimensionPixelSize, iLoadDimensionPixelSize3, iLoadDimensionPixelSize2, iWidth, iWidth2), determineMaxY(iLoadDimensionPixelSize2, rect));
    }

    private boolean canOpenLayoutMenu(boolean z) {
        return (z || (this.mDesktopUserRepositories.getProfile(this.mTaskInfo.userId).isTaskInFullImmersiveState(this.mTaskInfo.taskId) && TaskInfoKt.getRequestingImmersive(this.mTaskInfo))) ? false : true;
    }

    private void closeDragResizeListener() {
        DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
        if (dragResizeInputListener == null) {
            return;
        }
        dragResizeInputListener.close();
        this.mDragResizeListener = null;
    }

    private void createResizeVeilIfNeeded() {
        if (this.mResizeVeil != null) {
            return;
        }
        this.mResizeVeil = new ResizeVeil(this.mContext, this.mDisplayController, this.mTaskResourceLoader, this.mMainDispatcher, this.mMainScope, getLeash(), this.mSurfaceControlTransactionSupplier, this.mTaskInfo);
    }

    private WindowDecorationViewHolder createViewHolder() {
        int i = this.mRelayoutParams.mLayoutResId;
        if (i == R.layout.desktop_mode_app_handle) {
            return this.mAppHandleViewHolderFactory.create(this.mResult.mRootView, this.mDecorWindowContext, this.mWindowDecorationActions, this.mGestureInterceptor, this.mWindowManagerWrapper, this.mHandler, this.mDesktopModeUiEventLogger, this, this.mFocusTransitionObserver, this.mPinnedLayerController, this.mDesktopTasksController);
        }
        if (i != R.layout.desktop_mode_app_header) {
            Path$$ExternalSyntheticBUOutline0.m("Unexpected layout resource id");
            return null;
        }
        AppHeaderViewHolder.Factory factory = this.mAppHeaderViewHolderFactory;
        View view = this.mResult.mRootView;
        Context context = this.mDecorWindowContext;
        WindowDecorationActions windowDecorationActions = this.mWindowDecorationActions;
        WindowDecorLinearLayout.GestureInterceptor gestureInterceptor = this.mGestureInterceptor;
        View.OnLongClickListener onLongClickListener = this.mOnCaptionLongClickListener;
        View.OnGenericMotionListener onGenericMotionListener = this.mOnCaptionGenericMotionListener;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda2 desktopModeWindowDecoration$$ExternalSyntheticLambda2 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda2(7);
        desktopModeWindowDecoration$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        return factory.create(view, context, windowDecorationActions, gestureInterceptor, onLongClickListener, onGenericMotionListener, desktopModeWindowDecoration$$ExternalSyntheticLambda2, this.mDesktopModeUiEventLogger, new LargeHeaderDimensions(context.getResources()), this.mFocusTransitionObserver, this.mDecorThemeUtilFactory);
    }

    private Point determineHandlePosition() {
        Point point = new Point(this.mResult.mCaptionX, 0);
        if (this.mSplitScreenController.getSplitPosition(this.mTaskInfo.taskId) == 1) {
            if (this.mSplitScreenController.isLeftRightSplit()) {
                Rect rect = new Rect();
                this.mSplitScreenController.getStageBounds(rect, new Rect());
                point.x = rect.width() + point.x;
                return point;
            }
            Rect rect2 = new Rect();
            this.mSplitScreenController.getRefStageBounds(new Rect(), rect2);
            point.y += rect2.top;
        }
        return point;
    }

    private int determineMaxX(int i, int i2, int i3, int i4, int i5) {
        return (i2 + i) + i3 > i4 ? i5 - i4 : (i5 - i3) - i;
    }

    private int determineMaxY(int i, Rect rect) {
        return rect.bottom - i;
    }

    private int determineMinX(int i, int i2, int i3, int i4) {
        if (i + i2 + i3 > i4) {
            return 0;
        }
        return (-i4) + i3 + i2;
    }

    private void disposeResizeVeil() {
        ResizeVeil resizeVeil = this.mResizeVeil;
        if (resizeVeil == null) {
            return;
        }
        resizeVeil.dispose();
        this.mResizeVeil = null;
    }

    private AppHandleIdentifier getAppHandleIdentifier() {
        Rect currentAppHandleBounds = getCurrentAppHandleBounds();
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        return new AppHandleIdentifier(currentAppHandleBounds, runningTaskInfo.displayId, runningTaskInfo.taskId, getAppHandleIdentifierWindowingMode());
    }

    private AppHandleIdentifier.AppHandleWindowingMode getAppHandleIdentifierWindowingMode() {
        if (BubbleFlagHelper.enableBubbleToFullscreen() && !this.mDesktopState.isDesktopModeSupportedOnDisplay(this.mDisplay)) {
            return AppHandleIdentifier.AppHandleWindowingMode.APP_HANDLE_WINDOWING_MODE_BUBBLE;
        }
        if (this.mSplitScreenController.isTaskInSplitScreen(this.mTaskInfo.taskId)) {
            return AppHandleIdentifier.AppHandleWindowingMode.APP_HANDLE_WINDOWING_MODE_SPLIT_SCREEN;
        }
        if (isAppHandle(this.mWindowDecorViewHolder)) {
            return AppHandleIdentifier.AppHandleWindowingMode.APP_HANDLE_WINDOWING_MODE_FULLSCREEN;
        }
        Path$$ExternalSyntheticBUOutline0.m("Attempting to get the AppHandleWindowingMode of a task that does not have an app handle");
        return null;
    }

    @Nullable
    private Intent getAppLink() {
        Uri uri = this.mWebUri;
        if (uri == null) {
            return null;
        }
        return AppToWebUtils.getAppIntent(uri, this.mContext.getPackageManager(), this.mUserContext.getUserId());
    }

    @Nullable
    private Intent getBrowserLink() {
        Uri uri = this.mWebUri;
        if (uri == null) {
            uri = isCapturedLinkAvailable() ? this.mCapturedLink.mUri : this.mGenericLink;
        }
        if (uri == null) {
            return null;
        }
        return AppToWebUtils.getBrowserIntent(uri, this.mContext.getPackageManager(), this.mUserContext.getUserId());
    }

    private static BiFunction<Context, Display, Integer> getCaptionHeightCalculator(int i) {
        DesktopModeWindowDecoration$$ExternalSyntheticLambda11 desktopModeWindowDecoration$$ExternalSyntheticLambda11 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda11();
        desktopModeWindowDecoration$$ExternalSyntheticLambda11.f$0 = i;
        VarHandle.storeStoreFence();
        return desktopModeWindowDecoration$$ExternalSyntheticLambda11;
    }

    private static int getCaptionWidthId(int i) {
        if (i == R.layout.desktop_mode_app_handle) {
            return R.dimen.desktop_mode_fullscreen_decor_caption_width;
        }
        return 0;
    }

    private static int getCornerRadiusId(int i) {
        if (i == R.layout.desktop_mode_app_header) {
            return com.android.wm.shell.shared.R.dimen.desktop_windowing_freeform_rounded_corner_radius;
        }
        return 0;
    }

    private Rect getCurrentAppHandleBounds() {
        if (!isAppHandle(this.mWindowDecorViewHolder) || !isCaptionVisible()) {
            return new Rect();
        }
        WindowDecoration.RelayoutResult<WindowDecorLinearLayout> relayoutResult = this.mResult;
        int i = relayoutResult.mCaptionX;
        int i2 = relayoutResult.mCaptionY;
        Rect rect = new Rect(i, i2, relayoutResult.mCaptionWidth + i, relayoutResult.mCaptionHeight + i2);
        if (this.mSplitScreenController.getSplitPosition(this.mTaskInfo.taskId) == 1) {
            if (this.mSplitScreenController.isLeftRightSplit()) {
                Rect rect2 = new Rect();
                this.mSplitScreenController.getStageBounds(new Rect(), rect2);
                rect.offset(rect2.left, 0);
                return rect;
            }
            Rect rect3 = new Rect();
            this.mSplitScreenController.getRefStageBounds(new Rect(), rect3);
            rect.offset(0, rect3.top);
        }
        return rect;
    }

    private static int getDesktopModeWindowDecorLayoutId(int i) {
        return i == 5 ? R.layout.desktop_mode_app_header : R.layout.desktop_mode_app_handle;
    }

    private Region getGlobalExclusionRegion(boolean z) {
        Region region = (this.mDragResizeListener == null || !isDragResizable(this.mTaskInfo, z)) ? new Region() : this.mDragResizeListener.getCornersRegion();
        if (z) {
            return region;
        }
        region.union(new Rect(0, 0, this.mResult.mWidth, getCaptionHeight(this.mTaskInfo.getWindowingMode())));
        Point point = this.mPositionInParent;
        region.translate(point.x, point.y);
        return region;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getOccludingElements, reason: merged with bridge method [inline-methods] */
    public List<OccludingElement> lambda$relayout$2() {
        AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(this.mWindowDecorViewHolder);
        return appHeaderViewHolderAsAppHeader == null ? Collections.EMPTY_LIST : appHeaderViewHolderAsAppHeader.getOccludingElements();
    }

    private boolean isAppHandle(WindowDecorationViewHolder windowDecorationViewHolder) {
        return windowDecorationViewHolder instanceof AppHandleViewHolder;
    }

    private boolean isAppHeader(WindowDecorationViewHolder windowDecorationViewHolder) {
        return windowDecorationViewHolder instanceof AppHeaderViewHolder;
    }

    private boolean isBrowserApp() {
        ComponentName componentName = this.mTaskInfo.baseActivity;
        return componentName != null && AppToWebUtils.isBrowserApp(this.mContext, componentName.getPackageName(), this.mUserContext.getUserId());
    }

    private boolean isCaptionVisible() {
        return this.mTaskInfo.isVisible && this.mIsCaptionVisible;
    }

    private static boolean isDragResizable(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (z) {
            return false;
        }
        return runningTaskInfo.isFreeform();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$closeLayoutMenu$13() {
        a11yFocusMaximizeButton();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Point lambda$createLayoutMenu$11(Integer num, Integer num2) {
        return calculateLayoutMenuPosition(num.intValue(), num2.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$createLayoutMenu$12(Boolean bool) {
        this.mIsLayoutMenuHovered = bool.booleanValue();
        onLayoutButtonHoverStateChanged();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$createManageWindowsMenu$16(Integer num) {
        closeManageWindowsMenu();
        if (this.mTaskInfo.taskId != num.intValue()) {
            this.mWindowDecorationActions.onOpenInstance(this.mTaskInfo, num.intValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$createManageWindowsMenu$17() {
        closeManageWindowsMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$createManageWindowsMenu$18() {
        closeManageWindowsMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$createViewHolder$10() {
        createLayoutMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getCaptionHeightCalculator$19(int i, Context context, Display display) {
        return i == 1 ? Integer.valueOf(SystemBarUtils.getStatusBarHeight(context.getResources(), display.getCutout())) : Integer.valueOf(WindowDecoration.loadDimensionPixelSize(context.getResources(), SystemBarUtils.getDesktopViewAppHeaderHeightId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$new$0() {
        closeLayoutMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$new$1() {
        closeHandleMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$notifyCaptionStateChanged$9() {
        notifyAppHeaderStateChanged();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onAssistContentReceived$14(Intent intent) {
        this.mWindowDecorationActions.onOpenInBrowser(this.mTaskInfo.taskId, intent);
        onCapturedLinkUsed();
        this.mWindowDecorCaptionRepository.onAppToWebUsage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onAssistContentReceived$15() {
        createOpenByDefaultDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$relayout$3(WindowContainerTransaction windowContainerTransaction) {
        this.mTransitions.startTransition(6, windowContainerTransaction, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$relayout$4(WindowContainerTransaction windowContainerTransaction) {
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$relayout$5(CharSequence charSequence, Bitmap bitmap) {
        AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(this.mWindowDecorViewHolder);
        if (appHeaderViewHolderAsAppHeader != null) {
            appHeaderViewHolderAsAppHeader.setAppName(charSequence);
            appHeaderViewHolderAsAppHeader.setAppIcon(bitmap);
            notifyCaptionStateChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateDragResizeListener$7(MotionEvent motionEvent) {
        boolean z = motionEvent.getAction() == 0;
        boolean z2 = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        T t = this.mResult.mRootView;
        float left = t.getLeft();
        float top = t.getTop();
        motionEvent.offsetLocation(left, top);
        if (z) {
            this.mInjectingGestureOfInterest = x >= 0.0f && y >= 0.0f && x < ((float) t.getWidth()) && y < ((float) t.getHeight());
        }
        if (this.mInjectingGestureOfInterest) {
            t.dispatchTouchEvent(motionEvent);
        }
        if (z2) {
            this.mInjectingGestureOfInterest = false;
        }
        motionEvent.offsetLocation(-left, -top);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateDragResizeListener$8(Consumer consumer, DragResizeInputListener dragResizeInputListener, DragResizeWindowGeometry dragResizeWindowGeometry, int i) {
        consumer.accept(Boolean.valueOf(dragResizeInputListener.setGeometry(dragResizeWindowGeometry, i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateDragResizeListenerIfNeeded$6(boolean z, boolean z2, Boolean bool) {
        if (bool.booleanValue() || z) {
            updateExclusionRegion(z2);
        }
    }

    private void loadTaskNameAndIconInBackground(Function2 function2) {
        WindowDecorationViewHolder windowDecorationViewHolder = this.mWindowDecorViewHolder;
        if (windowDecorationViewHolder == null || asAppHeader(windowDecorationViewHolder) == null) {
            return;
        }
        this.mTaskResourceLoader.getNameAndHeaderIcon(this.mTaskInfo, function2);
    }

    private void notifyAppHeaderStateChanged() {
        AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(this.mWindowDecorViewHolder);
        if (appHeaderViewHolderAsAppHeader == null) {
            return;
        }
        Rect appChipLocationInWindow = appHeaderViewHolderAsAppHeader.getAppChipLocationInWindow();
        Rect bounds = this.mTaskInfo.configuration.windowConfiguration.getBounds();
        int i = bounds.left;
        int i2 = appChipLocationInWindow.left + i;
        int i3 = bounds.top;
        this.mWindowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.AppHeader(this.mTaskInfo, isHandleMenuActive(), new Rect(i2, appChipLocationInWindow.top + i3, i + appChipLocationInWindow.right, i3 + appChipLocationInWindow.bottom), this.mHasGlobalFocus));
    }

    private void notifyCaptionStateChanged() {
        if (!isCaptionVisible()) {
            notifyNoCaptionHandle();
            return;
        }
        if (isAppHandle(this.mWindowDecorViewHolder)) {
            this.mWindowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.AppHandle(this.mTaskInfo, isHandleMenuActive(), getCurrentAppHandleBounds(), getAppHandleIdentifier(), this.mHasGlobalFocus));
            return;
        }
        AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(this.mWindowDecorViewHolder);
        if (appHeaderViewHolderAsAppHeader != null) {
            DesktopModeWindowDecoration$$ExternalSyntheticLambda2 desktopModeWindowDecoration$$ExternalSyntheticLambda2 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda2(6);
            desktopModeWindowDecoration$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            appHeaderViewHolderAsAppHeader.runOnAppChipGlobalLayout(desktopModeWindowDecoration$$ExternalSyntheticLambda2);
        }
    }

    private void notifyNoCaptionHandle() {
        this.mWindowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.NoCaption(this.mTaskInfo.taskId));
    }

    private PointF offsetCaptionLocation(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(this.mTaskInfo.taskId);
        if (runningTaskInfo == null) {
            return pointF;
        }
        Point point = runningTaskInfo.positionInParent;
        pointF.offset(-point.x, -point.y);
        return pointF;
    }

    private void onCapturedLinkUsed() {
        CapturedLink capturedLink = this.mCapturedLink;
        if (capturedLink != null) {
            capturedLink.setUsed();
        }
    }

    private boolean pointInView(View view, float f, float f2) {
        return view != null && ((float) view.getLeft()) <= f && ((float) view.getRight()) >= f && ((float) view.getTop()) <= f2 && ((float) view.getBottom()) >= f2;
    }

    private void setCapturedLink(Uri uri, long j) {
        if (uri != null) {
            CapturedLink capturedLink = this.mCapturedLink;
            if (capturedLink == null || capturedLink.mTimeStamp != j) {
                this.mCapturedLink = new CapturedLink(uri, j);
            }
        }
    }

    private boolean showInputLayer() {
        return isCaptionVisible() && !this.mIsRecentsTransitionRunning;
    }

    private void updateAppHandleViewHolder() {
        if (isAppHandle(this.mWindowDecorViewHolder)) {
            AppHandleViewHolder appHandleViewHolderAsAppHandle = asAppHandle(this.mWindowDecorViewHolder);
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            Point pointDetermineHandlePosition = determineHandlePosition();
            WindowDecoration.RelayoutResult<WindowDecorLinearLayout> relayoutResult = this.mResult;
            appHandleViewHolderAsAppHandle.bindData(new AppHandleViewHolder.HandleData(runningTaskInfo, pointDetermineHandlePosition, relayoutResult.mCaptionWidth, relayoutResult.mCaptionHeight, showInputLayer(), isCaptionVisible()));
        }
    }

    private void updateAppHeaderViewHolder(boolean z, boolean z2) {
        if (isAppHeader(this.mWindowDecorViewHolder)) {
            int i = this.mTaskInfo.displayId;
            DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
            if (displayLayout != null) {
                AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(this.mWindowDecorViewHolder);
                ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
                appHeaderViewHolderAsAppHeader.bindData(new AppHeaderViewHolder.HeaderData(runningTaskInfo, DesktopModeUtils.isTaskMaximized(runningTaskInfo, displayLayout), z, z2, canOpenLayoutMenu(false), isCaptionVisible()));
            } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_DESKTOP_MODE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, -3190133711518154754L, 4L, TAG, Long.valueOf(i));
            }
        }
    }

    private void updateDragResizeListener(@Nullable SurfaceControl surfaceControl, Consumer<Boolean> consumer) {
        boolean z = surfaceControl != this.mDecorationContainerSurface;
        boolean z2 = z || (this.mDragResizeListener == null);
        if (z) {
            closeDragResizeListener();
        }
        if (z2) {
            Context context = this.mContext;
            IWindowSession windowSession = WindowManagerGlobal.getWindowSession();
            ShellExecutor shellExecutor = this.mMainExecutor;
            ShellExecutor shellExecutor2 = this.mBgExecutor;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            Handler handler = this.mHandler;
            Choreographer choreographer = this.mChoreographer;
            int displayId = this.mDisplay.getDisplayId();
            SurfaceControl surfaceControl2 = this.mDecorationContainerSurface;
            DragPositioningCallback dragPositioningCallback = this.mDragPositioningCallback;
            Supplier<SurfaceControl.Builder> supplier = this.mSurfaceControlBuilderSupplier;
            Supplier<SurfaceControl.Transaction> supplier2 = this.mSurfaceControlTransactionSupplier;
            DisplayController displayController = this.mDisplayController;
            DesktopModeWindowDecoration$$ExternalSyntheticLambda9 desktopModeWindowDecoration$$ExternalSyntheticLambda9 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda9();
            desktopModeWindowDecoration$$ExternalSyntheticLambda9.f$0 = this;
            VarHandle.storeStoreFence();
            this.mDragResizeListener = new DragResizeInputListener(context, windowSession, shellExecutor, shellExecutor2, runningTaskInfo, handler, choreographer, displayId, surfaceControl2, dragPositioningCallback, supplier, supplier2, displayController, desktopModeWindowDecoration$$ExternalSyntheticLambda9);
        }
        DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
        int scaledTouchSlop = ViewConfiguration.get(((WindowDecorLinearLayout) this.mResult.mRootView).getContext()).getScaledTouchSlop();
        Resources resources = ((WindowDecorLinearLayout) this.mResult.mRootView).getResources();
        int i = this.mResult.mCornerRadius;
        WindowDecoration.RelayoutResult<WindowDecorLinearLayout> relayoutResult = this.mResult;
        DragResizeWindowGeometry dragResizeWindowGeometry = new DragResizeWindowGeometry(i, new Size(relayoutResult.mWidth, relayoutResult.mHeight), DragResizeWindowGeometry.getResizeEdgeHandleSize(resources), DragResizeWindowGeometry.getResizeHandleEdgeInset(resources), DragResizeWindowGeometry.getFineResizeCornerSize(resources), DragResizeWindowGeometry.getLargeResizeCornerSize(resources), this.mDisabledResizingEdge);
        DesktopModeWindowDecoration$$ExternalSyntheticLambda10 desktopModeWindowDecoration$$ExternalSyntheticLambda10 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda10();
        desktopModeWindowDecoration$$ExternalSyntheticLambda10.f$0 = consumer;
        desktopModeWindowDecoration$$ExternalSyntheticLambda10.f$1 = dragResizeInputListener;
        desktopModeWindowDecoration$$ExternalSyntheticLambda10.f$2 = dragResizeWindowGeometry;
        desktopModeWindowDecoration$$ExternalSyntheticLambda10.f$3 = scaledTouchSlop;
        VarHandle.storeStoreFence();
        dragResizeInputListener.addInitializedCallback(desktopModeWindowDecoration$$ExternalSyntheticLambda10);
    }

    private void updateDragResizeListenerIfNeeded(@Nullable SurfaceControl surfaceControl, boolean z) {
        boolean zEquals = this.mTaskInfo.positionInParent.equals(this.mPositionInParent);
        boolean z2 = !zEquals;
        if (!isDragResizable(this.mTaskInfo, z)) {
            if (!zEquals) {
                updateExclusionRegion(z);
            }
            closeDragResizeListener();
        } else {
            DesktopModeWindowDecoration$$ExternalSyntheticLambda7 desktopModeWindowDecoration$$ExternalSyntheticLambda7 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda7();
            desktopModeWindowDecoration$$ExternalSyntheticLambda7.f$0 = this;
            desktopModeWindowDecoration$$ExternalSyntheticLambda7.f$1 = z2;
            desktopModeWindowDecoration$$ExternalSyntheticLambda7.f$2 = z;
            VarHandle.storeStoreFence();
            updateDragResizeListener(surfaceControl, desktopModeWindowDecoration$$ExternalSyntheticLambda7);
        }
    }

    private void updateExclusionRegion(boolean z) {
        updatePositionInParent();
        this.mExclusionRegionListener.onExclusionRegionChanged(this.mTaskInfo.taskId, getGlobalExclusionRegion(z));
    }

    private void updateGenericLink() {
        ComponentName componentName = this.mTaskInfo.baseActivity;
        if (componentName == null) {
            return;
        }
        String genericLink = this.mGenericLinksParser.getGenericLink(componentName.getPackageName());
        this.mGenericLink = genericLink == null ? null : Uri.parse(genericLink);
    }

    private void updateLayoutMenu(SurfaceControl.Transaction transaction, boolean z) {
        if (isDragResizable(this.mTaskInfo, z) && isLayoutMenuActive()) {
            if (this.mTaskInfo.isVisible()) {
                this.mLayoutMenu.positionMenu(transaction);
            } else {
                closeLayoutMenu();
            }
        }
    }

    private void updatePositionInParent() {
        this.mPositionInParent.set(this.mTaskInfo.positionInParent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void updateRelayoutParams(com.android.wm.shell.windowdecor.WindowDecoration.RelayoutParams r8, android.content.Context r9, android.app.ActivityManager.RunningTaskInfo r10, com.android.wm.shell.splitscreen.SplitScreenController r11, boolean r12, boolean r13, boolean r14, boolean r15, boolean r16, boolean r17, @android.annotation.NonNull android.view.InsetsState r18, boolean r19, @android.annotation.NonNull android.graphics.Region r20, boolean r21, boolean r22, com.android.wm.shell.shared.desktopmode.DesktopConfig r23, boolean r24, boolean r25, java.util.function.Supplier<java.util.List<com.android.wm.shell.windowdecor.caption.OccludingElement>> r26, com.android.wm.shell.windowdecor.common.DecorThemeUtil.Factory r27) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DesktopModeWindowDecoration.updateRelayoutParams(com.android.wm.shell.windowdecor.WindowDecoration$RelayoutParams, android.content.Context, android.app.ActivityManager$RunningTaskInfo, com.android.wm.shell.splitscreen.SplitScreenController, boolean, boolean, boolean, boolean, boolean, boolean, android.view.InsetsState, boolean, android.graphics.Region, boolean, boolean, com.android.wm.shell.shared.desktopmode.DesktopConfig, boolean, boolean, java.util.function.Supplier, com.android.wm.shell.windowdecor.common.DecorThemeUtil$Factory):void");
    }

    public void a11yFocusMaximizeButton() {
        AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(this.mWindowDecorViewHolder);
        if (appHeaderViewHolderAsAppHeader != null) {
            appHeaderViewHolderAsAppHeader.requestAccessibilityFocus();
        }
    }

    public void addDragResizeListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.mTaskDragResizer.addDragEventListener(dragEventListener);
    }

    public void checkTouchEvent(MotionEvent motionEvent) {
        if (this.mResult.mRootView != 0) {
            DesktopModeFlags desktopModeFlags = DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX;
            if (desktopModeFlags.isTrue()) {
                return;
            }
            View viewFindViewById = ((WindowDecorLinearLayout) this.mResult.mRootView).findViewById(R.id.desktop_mode_caption).findViewById(R.id.caption_handle);
            boolean z = !isHandleMenuActive() && checkTouchEventInFocusedCaptionHandle(motionEvent);
            if (motionEvent.getActionMasked() == 1 && z) {
                viewFindViewById.performClick();
            }
            if (isHandleMenuActive() && isAppHandle(this.mWindowDecorViewHolder) && !desktopModeFlags.isTrue()) {
                this.mHandleMenu.checkMotionEvent(motionEvent);
                closeHandleMenuIfNeeded(motionEvent);
            }
        }
    }

    public boolean checkTouchEventInCaption(MotionEvent motionEvent) {
        PointF pointFOffsetCaptionLocation = offsetCaptionLocation(motionEvent);
        float f = pointFOffsetCaptionLocation.x;
        WindowDecoration.RelayoutResult<WindowDecorLinearLayout> relayoutResult = this.mResult;
        if (f < relayoutResult.mCaptionX || f > r1 + relayoutResult.mCaptionWidth) {
            return false;
        }
        float f2 = pointFOffsetCaptionLocation.y;
        return f2 >= 0.0f && f2 <= ((float) relayoutResult.mCaptionHeight);
    }

    public boolean checkTouchEventInCustomizableRegion(MotionEvent motionEvent) {
        return this.mResult.mCustomizableCaptionRegion.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public boolean checkTouchEventInFocusedCaptionHandle(MotionEvent motionEvent) {
        if (isHandleMenuActive() || !isAppHandle(this.mWindowDecorViewHolder)) {
            return false;
        }
        DesktopModeFlags desktopModeFlags = DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX;
        if (desktopModeFlags.isTrue()) {
            return false;
        }
        if (isAppHandle(this.mWindowDecorViewHolder) && desktopModeFlags.isTrue() && isCaptionVisible()) {
            return true;
        }
        return checkTouchEventInCaption(motionEvent);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration, java.lang.AutoCloseable
    public void close() {
        this.mTaskResourceLoader.onWindowDecorClosed(this.mTaskInfo);
        closeDragResizeListener();
        closeHandleMenu();
        closeManageWindowsMenu();
        this.mExclusionRegionListener.onExclusionRegionDismissed(this.mTaskInfo.taskId);
        disposeResizeVeil();
        disposeStatusBarInputLayer();
        WindowDecorationViewHolder windowDecorationViewHolder = this.mWindowDecorViewHolder;
        if (windowDecorationViewHolder != null) {
            windowDecorationViewHolder.close();
            this.mWindowDecorViewHolder = null;
        }
        notifyNoCaptionHandle();
        super.close();
    }

    @VisibleForTesting
    public void closeHandleMenu() {
        if (isHandleMenuActive()) {
            this.mWindowDecorViewHolder.onHandleMenuClosed();
            this.mHandleMenu.close();
            this.mHandleMenu = null;
            notifyCaptionStateChanged();
        }
    }

    public void closeHandleMenuIfNeeded(MotionEvent motionEvent) {
        if (isHandleMenuActive()) {
            PointF pointFOffsetCaptionLocation = offsetCaptionLocation(motionEvent);
            boolean zPointInView = pointInView(((WindowDecorLinearLayout) this.mResult.mRootView).findViewById(R.id.open_menu_button), pointFOffsetCaptionLocation.x, pointFOffsetCaptionLocation.y);
            if (this.mHandleMenu.isValidMenuInput(pointFOffsetCaptionLocation) || zPointInView) {
                return;
            }
            closeHandleMenu();
        }
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void closeLayoutMenu() {
        if (isLayoutMenuActive()) {
            LayoutMenu layoutMenu = this.mLayoutMenu;
            DesktopModeWindowDecoration$$ExternalSyntheticLambda2 desktopModeWindowDecoration$$ExternalSyntheticLambda2 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda2(0);
            desktopModeWindowDecoration$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            layoutMenu.close(desktopModeWindowDecoration$$ExternalSyntheticLambda2);
            this.mLayoutMenu = null;
        }
    }

    public void closeManageWindowsMenu() {
        ManageWindowsViewContainer manageWindowsViewContainer = this.mManageWindowsMenu;
        if (manageWindowsViewContainer != null) {
            manageWindowsViewContainer.animateClose();
        }
        this.mManageWindowsMenu = null;
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public void createHandleMenu(boolean z) {
        if (isHandleMenuActive()) {
            return;
        }
        this.mMinimumInstancesFound = z;
        if (!AppToWebUtils.canShowAppLinks(this.mDisplay, this.mDesktopState)) {
            onAssistContentReceived(null);
            return;
        }
        AssistContentRequester assistContentRequester = this.mAssistContentRequester;
        int i = this.mTaskInfo.taskId;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda8 desktopModeWindowDecoration$$ExternalSyntheticLambda8 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda8();
        desktopModeWindowDecoration$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        assistContentRequester.requestAssistContent(i, desktopModeWindowDecoration$$ExternalSyntheticLambda8);
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void createLayoutMenu() {
        if (isLayoutMenuActive()) {
            return;
        }
        this.mDesktopModeUiEventLogger.log(this.mTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_REVEAL_MENU);
        LayoutMenuFactory layoutMenuFactory = this.mLayoutMenuFactory;
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.mRootTaskDisplayAreaOrganizer;
        DisplayController displayController = this.mDisplayController;
        WindowDecorationActions windowDecorationActions = this.mWindowDecorationActions;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        Context context = this.mDecorWindowContext;
        int i = 0;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda0 desktopModeWindowDecoration$$ExternalSyntheticLambda0 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda0(i);
        desktopModeWindowDecoration$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        LayoutMenu layoutMenuCreate = layoutMenuFactory.create(syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, windowDecorationActions, runningTaskInfo, context, desktopModeWindowDecoration$$ExternalSyntheticLambda0, this.mSurfaceControlTransactionSupplier, this.mDesktopModeUiEventLogger, this.mSplitScreenController);
        this.mLayoutMenu = layoutMenuCreate;
        boolean zIsTaskInFullImmersiveState = this.mDesktopUserRepositories.getProfile(this.mTaskInfo.userId).isTaskInFullImmersiveState(this.mTaskInfo.taskId);
        boolean requestingImmersive = TaskInfoKt.getRequestingImmersive(this.mTaskInfo);
        boolean z = this.mTaskInfo.isResizeable;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda1 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda1(i);
        desktopModeWindowDecoration$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        Function0 function0 = this.mCloseLayoutMenuFunction;
        layoutMenuCreate.show(zIsTaskInFullImmersiveState, requestingImmersive, z, desktopModeWindowDecoration$$ExternalSyntheticLambda1, function0, function0);
    }

    @Override // com.android.wm.shell.windowdecor.ManageWindowsMenuController
    public void createManageWindowsMenu(@NonNull ArrayList<Pair<Integer, TaskSnapshot>> arrayList) {
        int i = 1;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda1 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda1(i);
        desktopModeWindowDecoration$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        if (!this.mTaskInfo.isFreeform()) {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            SplitScreenController splitScreenController = this.mSplitScreenController;
            int captionX = getCaptionX();
            int i2 = this.mResult.mCaptionWidth;
            WindowManagerWrapper windowManagerWrapper = this.mWindowManagerWrapper;
            DesktopState desktopState = this.mDesktopState;
            Context context = this.mContext;
            DesktopModeWindowDecoration$$ExternalSyntheticLambda2 desktopModeWindowDecoration$$ExternalSyntheticLambda2 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda2(2);
            desktopModeWindowDecoration$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            this.mManageWindowsMenu = new DesktopHandleManageWindowsMenu(runningTaskInfo, splitScreenController, captionX, i2, windowManagerWrapper, desktopState, context, arrayList, desktopModeWindowDecoration$$ExternalSyntheticLambda1, desktopModeWindowDecoration$$ExternalSyntheticLambda2);
            return;
        }
        Rect bounds = this.mTaskInfo.configuration.windowConfiguration.getBounds();
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.mTaskInfo;
        int i3 = bounds.left;
        WindowDecoration.RelayoutResult<WindowDecorLinearLayout> relayoutResult = this.mResult;
        int i4 = i3 + relayoutResult.mCaptionX;
        int i5 = bounds.top + relayoutResult.mCaptionY + relayoutResult.mCaptionTopPadding;
        DisplayController displayController = this.mDisplayController;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.mRootTaskDisplayAreaOrganizer;
        Context context2 = this.mContext;
        DesktopUserRepositories desktopUserRepositories = this.mDesktopUserRepositories;
        Supplier<SurfaceControl.Builder> supplier = this.mSurfaceControlBuilderSupplier;
        Supplier<SurfaceControl.Transaction> supplier2 = this.mSurfaceControlTransactionSupplier;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda2 desktopModeWindowDecoration$$ExternalSyntheticLambda22 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda2(i);
        desktopModeWindowDecoration$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mManageWindowsMenu = new DesktopHeaderManageWindowsMenu(runningTaskInfo2, i4, i5, displayController, rootTaskDisplayAreaOrganizer, context2, desktopUserRepositories, supplier, supplier2, arrayList, desktopModeWindowDecoration$$ExternalSyntheticLambda1, desktopModeWindowDecoration$$ExternalSyntheticLambda22);
    }

    public void createOpenByDefaultDialog() {
        if (isOpenByDefaultDialogActive()) {
            return;
        }
        this.mOpenByDefaultDialog = new OpenByDefaultDialog(this.mContext, this.mUserContext, this.mTransitions, this.mTaskInfo, getLeash(), this.mDisplayController, this.mTaskResourceLoader, this.mSurfaceControlTransactionSupplier, this.mMainScope, new DialogLifecycleListener() { // from class: com.android.wm.shell.windowdecor.DesktopModeWindowDecoration.2
            @Override // com.android.wm.shell.apptoweb.DialogLifecycleListener
            public void onDialogCreated() {
                DesktopModeWindowDecoration.this.closeHandleMenu();
            }

            @Override // com.android.wm.shell.apptoweb.DialogLifecycleListener
            public void onDialogDismissed() {
                DesktopModeWindowDecoration.this.mOpenByDefaultDialog = null;
            }
        }, this.mDesktopModeUiEventLogger);
    }

    public void disposeStatusBarInputLayer() {
        if (isAppHandle(this.mWindowDecorViewHolder) && DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
            asAppHandle(this.mWindowDecorViewHolder).disposeStatusBarInputLayer();
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public int getCaptionHeight(int i) {
        return getCaptionHeightCalculator(i).apply(this.mContext, this.mDisplay).intValue();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public int getCaptionViewId() {
        return R.id.desktop_mode_caption;
    }

    public int getCaptionX() {
        return this.mResult.mCaptionX;
    }

    public boolean getIsDragging() {
        return this.mIsDragging;
    }

    public Rect getLastValidDragArea() {
        return this.mLastValidDragArea;
    }

    public UserHandle getUser() {
        return this.mUserContext.getUser();
    }

    public void handleDragInterrupted() {
        T t = this.mResult.mRootView;
        if (t == 0) {
            return;
        }
        View viewFindViewById = ((WindowDecorLinearLayout) t).findViewById(R.id.caption_handle);
        viewFindViewById.setHovered(false);
        viewFindViewById.setPressed(false);
    }

    public void hideResizeVeil() {
        this.mResizeVeil.hideVeil();
    }

    public boolean isBrowserSessionAvailable() {
        if (this.mDecorWindowContext.getPackageManager().getDefaultBrowserPackageNameAsUser(this.mUserContext.getUserId()) == null) {
            return false;
        }
        return (this.mWebUri == null && !isCapturedLinkAvailable() && this.mGenericLink == null) ? false : true;
    }

    public boolean isCapturedLinkAvailable() {
        CapturedLink capturedLink = this.mCapturedLink;
        return (capturedLink == null || capturedLink.mUsed) ? false : true;
    }

    public boolean isFocused() {
        return this.mHasGlobalFocus;
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public boolean isHandleMenuActive() {
        return this.mHandleMenu != null;
    }

    public boolean isHandlingDragResize() {
        DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
        return dragResizeInputListener != null && dragResizeInputListener.isHandlingDragResize();
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public boolean isLayoutMenuActive() {
        return this.mLayoutMenu != null;
    }

    public boolean isOpenByDefaultDialogActive() {
        return this.mOpenByDefaultDialog != null;
    }

    @VisibleForTesting
    public void onAssistContentReceived(@Nullable AssistContent assistContent) {
        Intent appLink;
        boolean zIsBrowserApp;
        this.mWebUri = assistContent == null ? null : AppToWebUtils.getSessionWebUri(assistContent);
        updateGenericLink();
        MultiInstanceHelper multiInstanceHelper = this.mMultiInstanceHelper;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        boolean zSupportsMultiInstanceSplit = multiInstanceHelper.supportsMultiInstanceSplit(runningTaskInfo.baseActivity, runningTaskInfo.userId);
        boolean z = zSupportsMultiInstanceSplit && this.mMinimumInstancesFound;
        HandleMenu.Companion companion = HandleMenu.Companion;
        boolean zShouldShowChangeAspectRatioButton = companion.shouldShowChangeAspectRatioButton(this.mTaskInfo);
        boolean zShouldShowRestartButton = companion.shouldShowRestartButton(this.mTaskInfo);
        boolean zShouldShowGameControlsButton = companion.shouldShowGameControlsButton(this.mContext, this.mTaskInfo);
        boolean zIsTaskInFullImmersiveState = this.mDesktopUserRepositories.getProfile(this.mTaskInfo.userId).isTaskInFullImmersiveState(this.mTaskInfo.taskId);
        if (AppToWebUtils.canShowAppLinks(this.mDisplay, this.mDesktopState)) {
            zIsBrowserApp = isBrowserApp();
            appLink = zIsBrowserApp ? getAppLink() : getBrowserLink();
        } else {
            appLink = null;
            zIsBrowserApp = false;
        }
        boolean zIsAppHandle = isAppHandle(this.mWindowDecorViewHolder);
        WindowDecorationViewHolder windowDecorationViewHolder = this.mWindowDecorViewHolder;
        View captionHandle = zIsAppHandle ? asAppHandle(windowDecorationViewHolder).getCaptionHandle() : asAppHeader(windowDecorationViewHolder).getRootView();
        HandleMenu.HandleMenuFactory handleMenuFactory = this.mHandleMenuFactory;
        MainCoroutineDispatcher mainCoroutineDispatcher = this.mMainDispatcher;
        CoroutineScope coroutineScope = this.mMainScope;
        WindowManagerWrapper windowManagerWrapper = this.mWindowManagerWrapper;
        WindowDecorationActions windowDecorationActions = this.mWindowDecorationActions;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.mTaskResourceLoader;
        int i = this.mRelayoutParams.mLayoutResId;
        SplitScreenController splitScreenController = this.mSplitScreenController;
        boolean zCanEnterDesktopModeOrShowAppHandle = this.mDesktopState.canEnterDesktopModeOrShowAppHandle();
        boolean zIsDesktopModeSupportedOnDisplay = this.mDesktopState.isDesktopModeSupportedOnDisplay(this.mDisplay);
        HandleMenu.AppToWebData appToWebData = new HandleMenu.AppToWebData(zIsBrowserApp, appLink);
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.mDesktopModeUiEventLogger;
        WindowDecoration.RelayoutResult<WindowDecorLinearLayout> relayoutResult = this.mResult;
        this.mHandleMenu = handleMenuFactory.create(mainCoroutineDispatcher, coroutineScope, this, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, zCanEnterDesktopModeOrShowAppHandle, zSupportsMultiInstanceSplit, z, zShouldShowChangeAspectRatioButton, zShouldShowGameControlsButton, zIsDesktopModeSupportedOnDisplay, zShouldShowRestartButton, appToWebData, desktopModeUiEventLogger, captionHandle, relayoutResult.mCaptionWidth, relayoutResult.mCaptionHeight, relayoutResult.mCaptionX, relayoutResult.mCaptionY + relayoutResult.mCaptionTopPadding, this.mDecorThemeUtilFactory);
        this.mWindowDecorViewHolder.onHandleMenuOpened();
        HandleMenu handleMenu = this.mHandleMenu;
        DesktopModeWindowDecoration$$ExternalSyntheticLambda1 desktopModeWindowDecoration$$ExternalSyntheticLambda1 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda1(2);
        desktopModeWindowDecoration$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DesktopModeWindowDecoration$$ExternalSyntheticLambda2 desktopModeWindowDecoration$$ExternalSyntheticLambda2 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda2(3);
        desktopModeWindowDecoration$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        Function0 function0 = this.mCloseHandleMenuFunction;
        handleMenu.show(desktopModeWindowDecoration$$ExternalSyntheticLambda1, desktopModeWindowDecoration$$ExternalSyntheticLambda2, function0, function0, function0, zIsTaskInFullImmersiveState);
        notifyCaptionStateChanged();
        this.mMinimumInstancesFound = false;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public void onExclusionRegionChanged(@NonNull Region region) {
        if (isAppHandle(this.mWindowDecorViewHolder)) {
            return;
        }
        relayout(this.mTaskInfo, this.mHasGlobalFocus, region);
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void onLayoutButtonHoverEnter() {
        if (this.mTaskInfo.isFocused) {
            asAppHeader(this.mWindowDecorViewHolder).onMaximizeWindowHoverEnter();
        }
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void onLayoutButtonHoverExit() {
        AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(this.mWindowDecorViewHolder);
        if (appHeaderViewHolderAsAppHeader != null) {
            appHeaderViewHolderAsAppHeader.onMaximizeWindowHoverExit();
        }
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void onLayoutButtonHoverStateChanged() {
        if (this.mIsLayoutMenuHovered || this.mIsHeaderMaximizeButtonHovered) {
            this.mHandler.removeCallbacks(this.mCloseLayoutMenuRunnable);
        } else if (isLayoutMenuActive()) {
            this.mHandler.postDelayed(this.mCloseLayoutMenuRunnable, 150L);
        }
    }

    public void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z, boolean z2, boolean z3, @NonNull Region region, boolean z4, SurfaceControl surfaceControl) {
        Context displayContext;
        Trace.beginSection("DesktopModeWindowDecoration#relayout");
        setCapturedLink(runningTaskInfo.capturedLink, runningTaskInfo.capturedLinkTimestamp);
        if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue() && (displayContext = this.mDisplayController.getDisplayContext(runningTaskInfo.displayId)) != null) {
            this.mWindowManagerWrapper.updateWindowManager((WindowManager) displayContext.getSystemService(WindowManager.class));
        }
        if (!runningTaskInfo.isFocused && this.mIsHeaderMaximizeButtonHovered) {
            setHeaderMaximizeButtonHovered(false);
            onLayoutButtonHoverExit();
        }
        if (isHandleMenuActive()) {
            HandleMenu handleMenu = this.mHandleMenu;
            Configuration configuration = runningTaskInfo.configuration;
            WindowDecoration.RelayoutResult<WindowDecorLinearLayout> relayoutResult = this.mResult;
            handleMenu.relayout(transaction, configuration, relayoutResult.mCaptionX, relayoutResult.mCaptionY + relayoutResult.mCaptionTopPadding);
        }
        Configuration configuration2 = this.mWindowDecorConfig;
        boolean zIsTaskInFullImmersiveState = this.mDesktopUserRepositories.getProfile(runningTaskInfo.userId).isTaskInFullImmersiveState(runningTaskInfo.taskId);
        WindowDecoration.RelayoutParams relayoutParams = this.mRelayoutParams;
        Context context = this.mContext;
        SplitScreenController splitScreenController = this.mSplitScreenController;
        boolean z5 = this.mIsStatusBarVisible;
        boolean z6 = this.mIsKeyguardVisibleAndOccluded;
        boolean z7 = this.mIsDragging;
        InsetsState insetsState = this.mDisplayController.getInsetsState(runningTaskInfo.displayId);
        boolean z8 = this.mIsRecentsTransitionRunning;
        boolean zShouldExcludeCaptionFromAppBounds = this.mDesktopModeCompatPolicy.shouldExcludeCaptionFromAppBounds(runningTaskInfo);
        DesktopConfig desktopConfig = this.mDesktopConfig;
        boolean zIsTaskLocked = this.mLockTaskChangeListener.isTaskLocked();
        DesktopModeWindowDecoration$$ExternalSyntheticLambda15 desktopModeWindowDecoration$$ExternalSyntheticLambda15 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda15();
        desktopModeWindowDecoration$$ExternalSyntheticLambda15.f$0 = this;
        VarHandle.storeStoreFence();
        updateRelayoutParams(relayoutParams, context, runningTaskInfo, splitScreenController, z, z2, z5, z6, zIsTaskInFullImmersiveState, z7, insetsState, z3, region, z8, zShouldExcludeCaptionFromAppBounds, desktopConfig, z4, zIsTaskLocked, desktopModeWindowDecoration$$ExternalSyntheticLambda15, this.mDecorThemeUtilFactory);
        Configuration configuration3 = this.mRelayoutParams.mWindowDecorConfig;
        int i = 1;
        boolean z9 = (configuration2 == null || configuration3 == null || (configuration3.diff(configuration2) & 1073742340) == 0) ? false : true;
        if (isOpenByDefaultDialogActive()) {
            OpenByDefaultDialog openByDefaultDialog = this.mOpenByDefaultDialog;
            if (z9) {
                openByDefaultDialog.dismiss();
                createOpenByDefaultDialog();
            } else {
                openByDefaultDialog.relayout(runningTaskInfo);
            }
        }
        WindowDecorLinearLayout windowDecorLinearLayout = (WindowDecorLinearLayout) this.mResult.mRootView;
        SurfaceControl surfaceControl2 = this.mDecorationContainerSurface;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        relayout(this.mRelayoutParams, transaction, transaction2, windowContainerTransaction, windowDecorLinearLayout, surfaceControl, this.mResult);
        if (!windowContainerTransaction.isEmpty()) {
            if (this.mRelayoutParams.mShouldSetAppBounds) {
                Trace.beginSection("DesktopModeWindowDecoration#relayout-startTransition");
                Handler handler = this.mHandler;
                DesktopModeWindowDecoration$$ExternalSyntheticLambda16 desktopModeWindowDecoration$$ExternalSyntheticLambda16 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda16(0);
                desktopModeWindowDecoration$$ExternalSyntheticLambda16.f$0 = this;
                desktopModeWindowDecoration$$ExternalSyntheticLambda16.f$1 = windowContainerTransaction;
                VarHandle.storeStoreFence();
                handler.post(desktopModeWindowDecoration$$ExternalSyntheticLambda16);
            } else {
                Trace.beginSection("DesktopModeWindowDecoration#relayout-applyWCT");
                ShellExecutor shellExecutor = this.mBgExecutor;
                DesktopModeWindowDecoration$$ExternalSyntheticLambda16 desktopModeWindowDecoration$$ExternalSyntheticLambda162 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda16(i);
                desktopModeWindowDecoration$$ExternalSyntheticLambda162.f$0 = this;
                desktopModeWindowDecoration$$ExternalSyntheticLambda162.f$1 = windowContainerTransaction;
                VarHandle.storeStoreFence();
                shellExecutor.execute(desktopModeWindowDecoration$$ExternalSyntheticLambda162);
            }
            Trace.endSection();
        }
        T t = this.mResult.mRootView;
        if (t == 0) {
            notifyNoCaptionHandle();
            this.mExclusionRegionListener.onExclusionRegionDismissed(this.mTaskInfo.taskId);
            disposeStatusBarInputLayer();
            Trace.endSection();
            return;
        }
        if (windowDecorLinearLayout != t && runningTaskInfo.isVisibleRequested) {
            disposeStatusBarInputLayer();
            this.mWindowDecorViewHolder = createViewHolder();
            DesktopModeWindowDecoration$$ExternalSyntheticLambda0 desktopModeWindowDecoration$$ExternalSyntheticLambda0 = new DesktopModeWindowDecoration$$ExternalSyntheticLambda0(i);
            desktopModeWindowDecoration$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            loadTaskNameAndIconInBackground(desktopModeWindowDecoration$$ExternalSyntheticLambda0);
        }
        notifyCaptionStateChanged();
        Trace.beginSection("DesktopModeWindowDecoration#relayout-bindData");
        if (isAppHandle(this.mWindowDecorViewHolder)) {
            updateAppHandleViewHolder();
        } else {
            updateAppHeaderViewHolder(zIsTaskInFullImmersiveState, z3);
        }
        Trace.endSection();
        this.mLastValidDragArea = calculateValidDragArea();
        if (!z3) {
            closeHandleMenu();
            closeManageWindowsMenu();
            closeLayoutMenu();
        }
        updateDragResizeListenerIfNeeded(surfaceControl2, zIsTaskInFullImmersiveState);
        updateLayoutMenu(transaction, zIsTaskInFullImmersiveState);
        Trace.endSection();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public void releaseViews(WindowContainerTransaction windowContainerTransaction) {
        closeHandleMenu();
        closeManageWindowsMenu();
        closeLayoutMenu();
        super.releaseViews(windowContainerTransaction);
    }

    public void removeDragResizeListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.mTaskDragResizer.removeDragEventListener(dragEventListener);
    }

    public void setAnimatingTaskResizeOrReposition(boolean z) {
        if (isAppHeader(this.mWindowDecorViewHolder)) {
            int i = this.mTaskInfo.displayId;
            DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
            if (displayLayout == null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_DESKTOP_MODE_enabled[3]) {
                    ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, -3190133711518154754L, 4L, TAG, Long.valueOf(i));
                    return;
                }
                return;
            }
            boolean zIsTaskInFullImmersiveState = this.mDesktopUserRepositories.getProfile(this.mTaskInfo.userId).isTaskInFullImmersiveState(this.mTaskInfo.taskId);
            AppHeaderViewHolder appHeaderViewHolderAsAppHeader = asAppHeader(this.mWindowDecorViewHolder);
            ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
            appHeaderViewHolderAsAppHeader.bindData(new AppHeaderViewHolder.HeaderData(runningTaskInfo, DesktopModeUtils.isTaskMaximized(runningTaskInfo, displayLayout), zIsTaskInFullImmersiveState, isFocused(), canOpenLayoutMenu(z), isCaptionVisible()));
        }
    }

    public void setCaptionListeners(WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener) {
        this.mGestureInterceptor = gestureInterceptor;
        this.mOnCaptionLongClickListener = onLongClickListener;
        this.mOnCaptionGenericMotionListener = onGenericMotionListener;
    }

    public void setDragPositioningCallback(DragPositioningCallback dragPositioningCallback) {
        this.mDragPositioningCallback = dragPositioningCallback;
    }

    public void setExclusionRegionListener(ExclusionRegionListener exclusionRegionListener) {
        this.mExclusionRegionListener = exclusionRegionListener;
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void setHeaderMaximizeButtonHovered(boolean z) {
        this.mIsHeaderMaximizeButtonHovered = z;
        onLayoutButtonHoverStateChanged();
    }

    public void setIsDragging(boolean z) {
        this.mIsDragging = z;
    }

    public void setIsRecentsTransitionRunning(boolean z) {
        this.mIsRecentsTransitionRunning = z;
        if (isAppHandle(this.mWindowDecorViewHolder)) {
            updateAppHandleViewHolder();
        }
    }

    public boolean shouldResizeListenerHandleEvent(@NonNull MotionEvent motionEvent, @NonNull Point point) {
        DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
        return dragResizeInputListener != null && dragResizeInputListener.shouldHandleEvent(motionEvent, point);
    }

    public void showResizeVeil(SurfaceControl.Transaction transaction, Rect rect) {
        createResizeVeilIfNeeded();
        this.mResizeVeil.showVeil(transaction, getLeash(), rect, this.mTaskInfo, false);
    }

    public String toString() {
        return "{mPositionInParent=" + this.mPositionInParent + ", taskId=" + this.mTaskInfo.taskId + ", windowingMode=" + WindowConfiguration.windowingModeToString(this.mTaskInfo.getWindowingMode()) + ", isFocused=" + isFocused() + "}";
    }

    public Boolean updateAppToWebEducationRequestTimestamp(Long l) {
        if (l.longValue() == 0 || l.longValue() == this.mAppToWebEducationRequestTimestamp) {
            return Boolean.FALSE;
        }
        this.mAppToWebEducationRequestTimestamp = l.longValue();
        return Boolean.TRUE;
    }

    public void updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge disabledEdge, boolean z) {
        this.mDisabledResizingEdge = disabledEdge;
        boolean zIsTaskInFullImmersiveState = this.mDesktopUserRepositories.getCurrent().isTaskInFullImmersiveState(this.mTaskInfo.taskId);
        if (z) {
            return;
        }
        updateDragResizeListenerIfNeeded(this.mDecorationContainerSurface, zIsTaskInFullImmersiveState);
    }

    public void updateHoverAndPressStatus(MotionEvent motionEvent) {
        if (this.mResult.mRootView == 0 || DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
            return;
        }
        View viewFindViewById = ((WindowDecorLinearLayout) this.mResult.mRootView).findViewById(R.id.caption_handle);
        boolean z = false;
        boolean z2 = !isHandleMenuActive() && checkTouchEventInFocusedCaptionHandle(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        viewFindViewById.setHovered(z2 && actionMasked != 1);
        if ((z2 && actionMasked == 0) || (viewFindViewById.isPressed() && actionMasked != 1 && actionMasked != 3)) {
            z = true;
        }
        viewFindViewById.setPressed(z);
        if (isHandleMenuActive()) {
            this.mHandleMenu.checkMotionEvent(motionEvent);
        }
    }

    public void updateResizeVeil(Rect rect) {
        this.mResizeVeil.updateResizeVeil(rect);
    }

    public void updateResizeVeil(SurfaceControl.Transaction transaction, Rect rect) {
        this.mResizeVeil.updateResizeVeil(transaction, rect);
    }

    public void showResizeVeil(Rect rect) {
        createResizeVeilIfNeeded();
        this.mResizeVeil.showVeil(getLeash(), rect, this.mTaskInfo);
    }

    public DesktopModeWindowDecoration(Context context, @NonNull Context context2, DisplayController displayController, @NonNull WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread ShellExecutor shellExecutor2, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, AppHeaderViewHolder.Factory factory, AppHandleViewHolder.Factory factory2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, AppToWebGenericLinksParser appToWebGenericLinksParser, AssistContentRequester assistContentRequester, @NonNull WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeEventLogger desktopModeEventLogger, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, LockTaskChangeListener lockTaskChangeListener, FocusTransitionObserver focusTransitionObserver, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory3) {
        this(context, context2, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, shellTaskOrganizer, runningTaskInfo, surfaceControl, handler, shellExecutor, mainCoroutineDispatcher, coroutineScope, shellExecutor2, transitions, choreographer, syncTransactionQueue, factory, factory2, rootTaskDisplayAreaOrganizer, appToWebGenericLinksParser, assistContentRequester, new DesktopModeWindowDecoration$$ExternalSyntheticLambda3(0), new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(), new DesktopModeWindowDecoration$$ExternalSyntheticLambda3(1), new DesktopModeWindowDecoration$$ExternalSyntheticLambda3(2), new WindowManagerWrapper((WindowManager) context.getSystemService(WindowManager.class)), new WindowDecoration.SurfaceControlViewHostFactory() { // from class: com.android.wm.shell.windowdecor.DesktopModeWindowDecoration.1
        }, windowDecorViewHostSupplier, DefaultLayoutMenuFactory.INSTANCE, HandleMenu.HandleMenuFactory.INSTANCE, multiInstanceHelper, windowDecorCaptionRepository, desktopModeEventLogger, desktopModeUiEventLogger, desktopModeCompatPolicy, desktopState, desktopConfig, windowDecorationActions, lockTaskChangeListener, focusTransitionObserver, pinnedLayerController, desktopTasksController, factory3);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, @NonNull Region region) {
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionSupplier.get();
        boolean z2 = !this.mDesktopConfig.isVeiledResizeEnabled() && this.mTaskDragResizer.isResizingOrAnimating();
        boolean zIsFreeform = runningTaskInfo.isFreeform();
        relayout(runningTaskInfo, transaction, transaction, zIsFreeform, z2, z, region, false, getLeash());
        if (zIsFreeform) {
            return;
        }
        transaction.apply();
    }
}
