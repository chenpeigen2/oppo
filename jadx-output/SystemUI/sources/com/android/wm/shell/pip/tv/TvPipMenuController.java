package com.android.wm.shell.pip.tv;

import android.app.RemoteAction;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Handler;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.window.SurfaceSyncGroup;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.pip.PipMenuController;
import com.android.wm.shell.pip.tv.TvPipMenuView;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.pip.PipFlags;
import java.lang.invoke.VarHandle;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipMenuController implements PipMenuController, TvPipMenuView.Listener {
    private static final String BACKGROUND_WINDOW_TITLE = "PipBackgroundView";
    static final int MODE_ALL_ACTIONS_MENU = 2;
    static final int MODE_MOVE_MENU = 1;
    static final int MODE_NO_MENU = 0;
    private static final int PIP_MENU_FORCE_CLOSE_DELAY_MS = 10000;
    private static final String TAG = "TvPipMenuController";
    private final AccessibilityManager mA11yManager;
    private final Runnable mClosePipMenuRunnable;
    private final Context mContext;

    @TvPipMenuMode
    private int mCurrentMenuMode;
    private Delegate mDelegate;
    private boolean mIsReloading;
    private SurfaceControl mLeash;
    private final Handler mMainHandler;

    @TvPipMenuMode
    private int mMenuModeOnFocus;
    private TvPipBackgroundView mPipBackgroundView;
    private TvPipMenuView mPipMenuView;

    @TvPipMenuMode
    private int mPrevMenuMode;
    private final SystemWindows mSystemWindows;
    private TvPipActionsProvider mTvPipActionsProvider;
    private final TvPipBoundsState mTvPipBoundsState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Delegate {
        void closeEduText();

        void movePip(int i);

        void onInMoveModeChanged();

        void onMenuClosed();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PipMenuSurfaceChangedCallback implements ViewRootImpl.SurfaceChangedCallback {
        private final View mView;
        private final int mZOrder;

        public PipMenuSurfaceChangedCallback(View view, int i) {
            this.mView = view;
            this.mZOrder = i;
        }

        public void surfaceCreated(SurfaceControl.Transaction transaction) {
            SurfaceControl surfaceControl = TvPipMenuController.this.getSurfaceControl(this.mView);
            if (surfaceControl != null) {
                transaction.setRelativeLayer(surfaceControl, TvPipMenuController.this.mLeash, this.mZOrder);
            }
        }

        public void surfaceDestroyed() {
        }

        public void surfaceReplaced(SurfaceControl.Transaction transaction) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public @interface TvPipMenuMode {
    }

    public TvPipMenuController(Context context, TvPipBoundsState tvPipBoundsState, SystemWindows systemWindows, Handler handler) {
        TvPipMenuController$$ExternalSyntheticLambda1 tvPipMenuController$$ExternalSyntheticLambda1 = new TvPipMenuController$$ExternalSyntheticLambda1();
        tvPipMenuController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mClosePipMenuRunnable = tvPipMenuController$$ExternalSyntheticLambda1;
        this.mCurrentMenuMode = 0;
        this.mPrevMenuMode = 0;
        this.mMenuModeOnFocus = 2;
        this.mContext = context;
        this.mTvPipBoundsState = tvPipBoundsState;
        this.mSystemWindows = systemWindows;
        this.mMainHandler = handler;
        this.mA11yManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
        context.registerReceiverForAllUsers(new BroadcastReceiver() { // from class: com.android.wm.shell.pip.tv.TvPipMenuController.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                TvPipMenuController.this.closeMenu();
            }
        }, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), null, handler, 2);
    }

    private void addPipMenuViewToSystemWindows(View view, String str) {
        WindowManager.LayoutParams pipMenuLayoutParams = getPipMenuLayoutParams(this.mContext, str, 0, 0);
        pipMenuLayoutParams.alpha = 0.0f;
        this.mSystemWindows.addView(view, pipMenuLayoutParams, 0, 1);
    }

    private void attachPipBackgroundView() {
        TvPipBackgroundView tvPipBackgroundViewCreateTvPipBackgroundView = createTvPipBackgroundView();
        this.mPipBackgroundView = tvPipBackgroundViewCreateTvPipBackgroundView;
        setUpViewSurfaceZOrder(tvPipBackgroundViewCreateTvPipBackgroundView, -1);
        addPipMenuViewToSystemWindows(this.mPipBackgroundView, BACKGROUND_WINDOW_TITLE);
    }

    private void attachPipMenu(boolean z) throws Resources.NotFoundException {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2138365878218211246L, 0L, TAG);
        }
        if (this.mPipMenuView != null) {
            detachPipMenu();
        }
        attachPipBackgroundView();
        attachPipMenuView();
        int i = -this.mContext.getResources().getDimensionPixelSize(R.dimen.pip_menu_border_width);
        this.mTvPipBoundsState.setPipMenuPermanentDecorInsets(Insets.of(i, i, i, i));
        if (!z) {
            this.mTvPipBoundsState.setPipMenuTemporaryDecorInsets(Insets.NONE);
        } else {
            this.mTvPipBoundsState.setPipMenuTemporaryDecorInsets(Insets.of(0, 0, 0, -this.mContext.getResources().getDimensionPixelSize(R.dimen.pip_menu_edu_text_view_height)));
        }
    }

    private void attachPipMenuView() {
        if (this.mTvPipActionsProvider == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4227884336567143189L, 0L, TAG);
                return;
            }
            return;
        }
        TvPipMenuView tvPipMenuViewCreateTvPipMenuView = createTvPipMenuView();
        this.mPipMenuView = tvPipMenuViewCreateTvPipMenuView;
        setUpViewSurfaceZOrder(tvPipMenuViewCreateTvPipMenuView, 1);
        addPipMenuViewToSystemWindows(this.mPipMenuView, PipMenuController.MENU_WINDOW_TITLE);
        ViewTreeObserver viewTreeObserver = this.mPipMenuView.getViewTreeObserver();
        TvPipMenuController$$ExternalSyntheticLambda2 tvPipMenuController$$ExternalSyntheticLambda2 = new TvPipMenuController$$ExternalSyntheticLambda2();
        tvPipMenuController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnWindowFocusChangeListener(tvPipMenuController$$ExternalSyntheticLambda2);
    }

    private Rect calculateMenuSurfaceBounds(Rect rect) {
        return this.mPipMenuView.getPipMenuContainerBounds(rect);
    }

    private void detachPipMenu() {
        TvPipMenuView tvPipMenuView = this.mPipMenuView;
        if (tvPipMenuView != null) {
            this.mSystemWindows.removeView(tvPipMenuView);
            this.mPipMenuView = null;
        }
        TvPipBackgroundView tvPipBackgroundView = this.mPipBackgroundView;
        if (tvPipBackgroundView != null) {
            this.mSystemWindows.removeView(tvPipBackgroundView);
            this.mPipBackgroundView = null;
        }
    }

    public static String getMenuModeString(@TvPipMenuMode int i) {
        return i != 0 ? i != 1 ? i != 2 ? "Unknown" : "MODE_ALL_ACTIONS_MENU" : "MODE_MOVE_MENU" : "MODE_NO_MENU";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SurfaceControl getSurfaceControl(View view) {
        return this.mSystemWindows.getViewSurface(view);
    }

    private boolean isMenuAttached() {
        TvPipBackgroundView tvPipBackgroundView;
        TvPipMenuView tvPipMenuView = this.mPipMenuView;
        boolean z = (tvPipMenuView == null || tvPipMenuView.getViewRootImpl() == null || (tvPipBackgroundView = this.mPipBackgroundView) == null || tvPipBackgroundView.getViewRootImpl() == null) ? false : true;
        if (!z && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2886202577596592524L, 0L, TAG);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPipTransitionFinished$1(boolean z) throws Resources.NotFoundException {
        TvPipMenuView tvPipMenuView = this.mPipMenuView;
        if (tvPipMenuView != null) {
            tvPipMenuView.onPipTransitionFinished(z);
            if (this.mIsReloading) {
                requestMenuMode(this.mPrevMenuMode);
                this.mIsReloading = false;
            }
        }
    }

    private void requestMenuMode(@TvPipMenuMode int i) {
        if (isMenuOpen() == isMenuOpen(i)) {
            if (this.mMainHandler.hasCallbacks(this.mClosePipMenuRunnable)) {
                this.mMainHandler.removeCallbacks(this.mClosePipMenuRunnable);
                this.mMainHandler.postDelayed(this.mClosePipMenuRunnable, 10000L);
            }
            switchToMenuMode(i);
            return;
        }
        if (isMenuOpen(i)) {
            if (!this.mA11yManager.isEnabled()) {
                this.mMainHandler.postDelayed(this.mClosePipMenuRunnable, 10000L);
            }
            this.mMenuModeOnFocus = i;
        }
        requestPipMenuFocus(isMenuOpen(i));
    }

    private void requestPipMenuFocus(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 486588245263006834L, 12L, TAG, Boolean.valueOf(z));
        }
        if (this.mSystemWindows.requestInputFocus(this.mPipMenuView, z) || !ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
            return;
        }
        ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4813840506604566827L, 0L, TAG);
    }

    private void setUpViewSurfaceZOrder(View view, final int i) {
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.android.wm.shell.pip.tv.TvPipMenuController.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
                view2.getViewRootImpl().addSurfaceChangedCallback(TvPipMenuController.this.new PipMenuSurfaceChangedCallback(view2, i));
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
            }
        });
    }

    private void switchToMenuMode(@TvPipMenuMode int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5264369650317315894L, 0L, TAG, String.valueOf(getMenuModeString()), String.valueOf(getMenuModeString(i)));
        }
        int i2 = this.mCurrentMenuMode;
        if (i2 == i) {
            return;
        }
        this.mPrevMenuMode = i2;
        this.mCurrentMenuMode = i;
        updateUiOnNewMenuModeRequest();
        updateDelegateOnNewMenuModeRequest();
    }

    private void updateDelegateOnNewMenuModeRequest() {
        int i = this.mPrevMenuMode;
        if (i == this.mCurrentMenuMode || this.mDelegate == null) {
            return;
        }
        if (i == 1 || isInMoveMode()) {
            this.mDelegate.onInMoveModeChanged();
        }
        if (isMenuOpen()) {
            return;
        }
        this.mDelegate.onMenuClosed();
    }

    private void updateUiOnNewMenuModeRequest() {
        TvPipMenuView tvPipMenuView = this.mPipMenuView;
        if (tvPipMenuView == null || this.mPipBackgroundView == null) {
            return;
        }
        tvPipMenuView.setPipGravity(this.mTvPipBoundsState.getTvPipGravity());
        this.mPipMenuView.transitionToMenuMode(this.mCurrentMenuMode);
        this.mPipBackgroundView.transitionToMenuMode(this.mCurrentMenuMode);
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void attach(SurfaceControl surfaceControl) {
        if (this.mDelegate == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Delegate is not set.");
        } else {
            this.mLeash = new SurfaceControl(surfaceControl, TAG);
            attachPipMenu(true);
        }
    }

    public void closeMenu() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2693217665823356676L, 0L, TAG);
        }
        requestMenuMode(0);
        this.mMainHandler.removeCallbacks(this.mClosePipMenuRunnable);
    }

    @VisibleForTesting
    public TvPipBackgroundView createTvPipBackgroundView() {
        return new TvPipBackgroundView(this.mContext);
    }

    @VisibleForTesting
    public TvPipMenuView createTvPipMenuView() {
        return new TvPipMenuView(this.mContext, this.mMainHandler, this, this.mTvPipActionsProvider);
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void detach() {
        detachPipMenu();
        switchToMenuMode(0);
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl != null) {
            surfaceControl.release();
            this.mLeash = null;
        }
    }

    @VisibleForTesting
    public boolean isInAllActionsMode() {
        return this.mCurrentMenuMode == 2;
    }

    @VisibleForTesting
    public boolean isInMoveMode() {
        return this.mCurrentMenuMode == 1;
    }

    @VisibleForTesting
    public boolean isMenuOpen() {
        return isMenuOpen(this.mCurrentMenuMode);
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public boolean isMenuVisible() {
        return true;
    }

    public void movePipMenu(SurfaceControl.Transaction transaction, Rect rect, float f) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6422810276876045849L, 32L, TAG, String.valueOf(rect != null ? rect.toShortString() : null), Double.valueOf(f));
        }
        if ((rect == null || rect.isEmpty()) && f == -1.0f) {
            if (transaction == null && ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1638049732486417203L, 0L, TAG);
                return;
            }
            return;
        }
        if (isMenuAttached()) {
            if (transaction == null) {
                transaction = new SurfaceControl.Transaction();
            }
            SurfaceControl surfaceControl = getSurfaceControl(this.mPipMenuView);
            SurfaceControl surfaceControl2 = getSurfaceControl(this.mPipBackgroundView);
            if (rect != null) {
                Rect rectCalculateMenuSurfaceBounds = calculateMenuSurfaceBounds(rect);
                transaction.setPosition(surfaceControl, rectCalculateMenuSurfaceBounds.left, rectCalculateMenuSurfaceBounds.top);
                transaction.setPosition(surfaceControl2, rectCalculateMenuSurfaceBounds.left, rectCalculateMenuSurfaceBounds.top);
                updateMenuBounds(rect);
            }
            if (f != -1.0f) {
                transaction.setAlpha(surfaceControl, f);
                transaction.setAlpha(surfaceControl2, f);
            }
            if (rect == null) {
                transaction.apply();
                return;
            }
            SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("TvPip");
            surfaceSyncGroup.add(this.mPipMenuView.getRootSurfaceControl(), (Runnable) null);
            surfaceSyncGroup.add(this.mPipBackgroundView.getRootSurfaceControl(), (Runnable) null);
            surfaceSyncGroup.addTransaction(transaction);
            surfaceSyncGroup.markSyncReady();
        }
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuView.Listener
    public void onCloseEduText() {
        this.mTvPipBoundsState.setPipMenuTemporaryDecorInsets(Insets.NONE);
        this.mDelegate.closeEduText();
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuView.Listener
    public void onCloseEduTextMenuBoundsChange() {
        if (PipFlags.isPip2ExperimentEnabled() && (this.mTvPipBoundsState.getTvPipGravity() & 48) == 48) {
            updateMenuBounds(this.mTvPipBoundsState.getBounds());
        }
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuView.Listener
    public void onExitCurrentMenuMode() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7668618478977496232L, 0L, TAG, String.valueOf(getMenuModeString()));
        }
        requestMenuMode(isInMoveMode() ? this.mPrevMenuMode : 0);
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuView.Listener
    public void onPipMovement(int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8318607375014640404L, 0L, TAG, String.valueOf(getMenuModeString()));
        }
        if (isInMoveMode()) {
            this.mDelegate.movePip(i);
        }
    }

    public void onPipTransitionFinished(boolean z) {
        Handler handler = this.mMainHandler;
        TvPipMenuController$$ExternalSyntheticLambda0 tvPipMenuController$$ExternalSyntheticLambda0 = new TvPipMenuController$$ExternalSyntheticLambda0();
        tvPipMenuController$$ExternalSyntheticLambda0.f$0 = this;
        tvPipMenuController$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        handler.post(tvPipMenuController$$ExternalSyntheticLambda0);
    }

    public void onPipTransitionToTargetBoundsStarted(Rect rect) {
        TvPipMenuView tvPipMenuView = this.mPipMenuView;
        if (tvPipMenuView != null) {
            tvPipMenuView.onPipTransitionToTargetBoundsStarted(rect);
        }
    }

    @VisibleForTesting
    /* renamed from: onPipWindowFocusChanged, reason: merged with bridge method [inline-methods] */
    public void lambda$attachPipMenuView$0(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3255131890029412376L, 12L, TAG, Boolean.valueOf(z));
        }
        switchToMenuMode(z ? this.mMenuModeOnFocus : 0);
        this.mMenuModeOnFocus = 2;
    }

    @Override // com.android.wm.shell.pip.tv.TvPipMenuView.Listener
    public void onUserInteracting() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3860569214899964524L, 0L, TAG, String.valueOf(getMenuModeString()));
        }
        if (this.mMainHandler.hasCallbacks(this.mClosePipMenuRunnable)) {
            this.mMainHandler.removeCallbacks(this.mClosePipMenuRunnable);
            this.mMainHandler.postDelayed(this.mClosePipMenuRunnable, 10000L);
        }
    }

    public void promoteMenuToTop() {
        if (isMenuAttached()) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1393550572448201301L, 0L, TAG);
            }
            SurfaceControl surfaceControl = getSurfaceControl(this.mPipMenuView);
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            if (surfaceControl != null) {
                transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
            }
            transaction.apply();
        }
    }

    public void reloadMenu() {
        if (this.mLeash == null) {
            return;
        }
        this.mPrevMenuMode = this.mCurrentMenuMode;
        detachPipMenu();
        this.mCurrentMenuMode = 0;
        attachPipMenu(false);
        this.mPipMenuView.onCloseEduTextAnimationEnd();
        this.mIsReloading = true;
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void resizePipMenu(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Rect rect) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1524671981049427640L, 0L, TAG, String.valueOf(rect.toShortString()));
        }
        if (!rect.isEmpty() && isMenuAttached()) {
            SurfaceControl surfaceControl2 = getSurfaceControl(this.mPipMenuView);
            SurfaceControl surfaceControl3 = getSurfaceControl(this.mPipBackgroundView);
            Rect rectCalculateMenuSurfaceBounds = calculateMenuSurfaceBounds(rect);
            if (transaction == null) {
                transaction = new SurfaceControl.Transaction();
            }
            transaction.setWindowCrop(surfaceControl2, rectCalculateMenuSurfaceBounds.width(), rectCalculateMenuSurfaceBounds.height());
            transaction.setWindowCrop(surfaceControl3, rectCalculateMenuSurfaceBounds.width(), rectCalculateMenuSurfaceBounds.height());
            SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("TvPip");
            surfaceSyncGroup.add(this.mPipMenuView.getRootSurfaceControl(), (Runnable) null);
            surfaceSyncGroup.add(this.mPipBackgroundView.getRootSurfaceControl(), (Runnable) null);
            updateMenuBounds(rect);
            surfaceSyncGroup.addTransaction(transaction);
            surfaceSyncGroup.markSyncReady();
        }
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void setAppActions(List<RemoteAction> list, RemoteAction remoteAction) {
    }

    public void setDelegate(Delegate delegate) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1328615568696723082L, 0L, TAG, String.valueOf(delegate));
        }
        if (this.mDelegate != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("The delegate has already been set and should not change.");
        } else if (delegate != null) {
            this.mDelegate = delegate;
        } else {
            Path$$ExternalSyntheticBUOutline0.m("The delegate must not be null.");
        }
    }

    public void setTvPipActionsProvider(TvPipActionsProvider tvPipActionsProvider) {
        this.mTvPipActionsProvider = tvPipActionsProvider;
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void showMenu() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2463708718691831744L, 0L, TAG);
        }
        this.mPipMenuView.resetMenu();
        requestMenuMode(2);
    }

    public void showMovementMenu() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 752828698187871053L, 0L, TAG);
        }
        requestMenuMode(1);
    }

    public void updateGravity(int i) {
        this.mPipMenuView.setPipGravity(i);
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void updateMenuBounds(Rect rect) {
        if (isMenuAttached()) {
            Rect rectCalculateMenuSurfaceBounds = calculateMenuSurfaceBounds(rect);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 7637657981743020864L, 0L, TAG, String.valueOf(rectCalculateMenuSurfaceBounds.toShortString()));
            }
            if (this.mPipBackgroundView.getLayoutParams().width == rectCalculateMenuSurfaceBounds.width() && this.mPipBackgroundView.getLayoutParams().height == rectCalculateMenuSurfaceBounds.height()) {
                return;
            }
            this.mSystemWindows.updateViewLayout(this.mPipBackgroundView, getPipMenuLayoutParams(this.mContext, BACKGROUND_WINDOW_TITLE, rectCalculateMenuSurfaceBounds.width(), rectCalculateMenuSurfaceBounds.height()));
            this.mSystemWindows.updateViewLayout(this.mPipMenuView, getPipMenuLayoutParams(this.mContext, PipMenuController.MENU_WINDOW_TITLE, rectCalculateMenuSurfaceBounds.width(), rectCalculateMenuSurfaceBounds.height()));
            TvPipMenuView tvPipMenuView = this.mPipMenuView;
            if (tvPipMenuView != null) {
                tvPipMenuView.setPipBounds(rect);
            }
        }
    }

    private static boolean isMenuOpen(@TvPipMenuMode int i) {
        return i != 0;
    }

    @VisibleForTesting
    public String getMenuModeString() {
        return getMenuModeString(this.mCurrentMenuMode);
    }

    @Override // com.android.wm.shell.common.pip.PipMenuController
    public void movePipMenu(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Rect rect, float f) {
        movePipMenu(transaction, rect, f);
    }
}
