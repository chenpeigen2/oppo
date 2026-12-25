package com.android.systemui.shade;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.InputQueue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import com.android.internal.view.FloatingActionMode;
import com.android.internal.widget.floatingtoolbar.FloatingToolbar;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.statusbar.DragDownHelper;
import com.android.systemui.statusbar.OplusLockscreenNotificationDragHelperEx;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import com.android.systemui.util.MessageQueueDumpUtilEx;
import com.oplus.systemui.notification.row.OplusNotificationClickEffect;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NotificationShadeWindowView extends WindowRootView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mAnimatingContentLaunch;
    public ConfigurationForwarder mConfigurationForwarder;
    public final AnonymousClass1 mFakeWindow;
    public ActionMode mFloatingActionMode;
    public View mFloatingActionModeOriginatingView;
    public FloatingToolbar mFloatingToolbar;
    public NotificationShadeWindowView$$ExternalSyntheticLambda0 mFloatingToolbarPreDrawListener;
    public InteractionEventHandler mInteractionEventHandler;
    public IKeyguardStyleClockController mKeyguardStyleClockController;
    public float mLastLiveClockRedrawAlpha;
    public OplusNotificationShadeWindowViewEx mOplusNotificationShadeWindowViewEx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ActionModeCallback2Wrapper extends ActionMode.Callback2 {
        public final ActionMode.Callback mWrapped;

        public ActionModeCallback2Wrapper(ActionMode.Callback callback) {
            this.mWrapped = callback;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.mWrapped.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.mWrapped.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            this.mWrapped.onDestroyActionMode(actionMode);
            NotificationShadeWindowView notificationShadeWindowView = NotificationShadeWindowView.this;
            if (actionMode == notificationShadeWindowView.mFloatingActionMode) {
                notificationShadeWindowView.cleanupFloatingActionModeViews();
                NotificationShadeWindowView.this.mFloatingActionMode = null;
            }
            NotificationShadeWindowView.this.requestFitSystemWindows();
        }

        @Override // android.view.ActionMode.Callback2
        public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
            ActionMode.Callback callback = this.mWrapped;
            if (callback instanceof ActionMode.Callback2) {
                ((ActionMode.Callback2) callback).onGetContentRect(actionMode, view, rect);
            } else {
                super.onGetContentRect(actionMode, view, rect);
            }
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            NotificationShadeWindowView.this.requestFitSystemWindows();
            return this.mWrapped.onPrepareActionMode(actionMode, menu);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface InteractionEventHandler {
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.android.systemui.shade.NotificationShadeWindowView$1] */
    public NotificationShadeWindowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLastLiveClockRedrawAlpha = -1.0f;
        this.mAnimatingContentLaunch = false;
        this.mFakeWindow = new Window(((FrameLayout) this).mContext) { // from class: com.android.systemui.shade.NotificationShadeWindowView.1
            @Override // android.view.Window
            public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
            }

            public final void alwaysReadCloseOnTouchAttr() {
            }

            public final void clearContentView() {
            }

            @Override // android.view.Window
            public final void closeAllPanels() {
            }

            @Override // android.view.Window
            public final void closePanel(int i) {
            }

            @Override // android.view.Window
            public View getCurrentFocus() {
                return null;
            }

            @Override // android.view.Window
            public View getDecorView() {
                return NotificationShadeWindowView.this;
            }

            @Override // android.view.Window
            public WindowInsetsController getInsetsController() {
                return null;
            }

            @Override // android.view.Window
            public LayoutInflater getLayoutInflater() {
                return null;
            }

            @Override // android.view.Window
            public int getNavigationBarColor() {
                return 0;
            }

            @Override // android.view.Window
            public int getStatusBarColor() {
                return 0;
            }

            @Override // android.view.Window
            public int getVolumeControlStream() {
                return 0;
            }

            @Override // android.view.Window
            public final void invalidatePanelMenu(int i) {
            }

            @Override // android.view.Window
            public final boolean isFloating() {
                return false;
            }

            @Override // android.view.Window
            public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
                return false;
            }

            @Override // android.view.Window
            public final void onActive() {
            }

            @Override // android.view.Window
            public final void onConfigurationChanged(Configuration configuration) {
            }

            public final void onMultiWindowModeChanged() {
            }

            public final void onPictureInPictureModeChanged(boolean z) {
            }

            @Override // android.view.Window
            public final void openPanel(int i, KeyEvent keyEvent) {
            }

            @Override // android.view.Window
            public final View peekDecorView() {
                return null;
            }

            @Override // android.view.Window
            public final boolean performContextMenuIdentifierAction(int i, int i2) {
                return false;
            }

            @Override // android.view.Window
            public final boolean performPanelIdentifierAction(int i, int i2, int i3) {
                return false;
            }

            @Override // android.view.Window
            public final boolean performPanelShortcut(int i, int i2, KeyEvent keyEvent, int i3) {
                return false;
            }

            @Override // android.view.Window
            public final void restoreHierarchyState(Bundle bundle) {
            }

            @Override // android.view.Window
            public final Bundle saveHierarchyState() {
                return null;
            }

            @Override // android.view.Window
            public void setBackgroundDrawable(Drawable drawable) {
            }

            @Override // android.view.Window
            public final void setChildDrawable(int i, Drawable drawable) {
            }

            @Override // android.view.Window
            public final void setChildInt(int i, int i2) {
            }

            @Override // android.view.Window
            public void setContentView(int i) {
            }

            @Override // android.view.Window
            public void setContentView(View view) {
            }

            @Override // android.view.Window
            public void setDecorCaptionShade(int i) {
            }

            @Override // android.view.Window
            public final void setFeatureDrawable(int i, Drawable drawable) {
            }

            @Override // android.view.Window
            public final void setFeatureDrawableAlpha(int i, int i2) {
            }

            @Override // android.view.Window
            public final void setFeatureDrawableResource(int i, int i2) {
            }

            @Override // android.view.Window
            public final void setFeatureDrawableUri(int i, Uri uri) {
            }

            @Override // android.view.Window
            public final void setFeatureInt(int i, int i2) {
            }

            @Override // android.view.Window
            public void setNavigationBarColor(int i) {
            }

            @Override // android.view.Window
            public void setResizingCaptionDrawable(Drawable drawable) {
            }

            @Override // android.view.Window
            public void setStatusBarColor(int i) {
            }

            @Override // android.view.Window
            public void setTitle(CharSequence charSequence) {
            }

            @Override // android.view.Window
            public void setTitleColor(int i) {
            }

            @Override // android.view.Window
            public void setVolumeControlStream(int i) {
            }

            @Override // android.view.Window
            public final boolean superDispatchGenericMotionEvent(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.Window
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return false;
            }

            @Override // android.view.Window
            public final boolean superDispatchKeyShortcutEvent(KeyEvent keyEvent) {
                return false;
            }

            @Override // android.view.Window
            public final boolean superDispatchTouchEvent(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.Window
            public final boolean superDispatchTrackballEvent(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.Window
            public final void takeInputQueue(InputQueue.Callback callback) {
            }

            @Override // android.view.Window
            public final void takeKeyEvents(boolean z) {
            }

            @Override // android.view.Window
            public final void takeSurface(SurfaceHolder.Callback2 callback2) {
            }

            @Override // android.view.Window
            public final void togglePanel(int i, KeyEvent keyEvent) {
            }

            @Override // android.view.Window
            public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
            }
        };
        setMotionEventSplittingEnabled(false);
    }

    private void setHandledFloatingActionMode(ActionMode actionMode) {
        this.mFloatingActionMode = actionMode;
        actionMode.invalidate();
        this.mFloatingActionModeOriginatingView.getViewTreeObserver().addOnPreDrawListener(this.mFloatingToolbarPreDrawListener);
    }

    @Override // com.android.systemui.scene.ui.view.WindowRootView
    public final void applyMargins() {
        if (getEx().disableMargins()) {
            this.leftInset = 0;
            this.rightInset = 0;
        }
        super.applyMargins();
    }

    public final void cleanupFloatingActionModeViews() {
        FloatingToolbar floatingToolbar = this.mFloatingToolbar;
        if (floatingToolbar != null) {
            floatingToolbar.dismiss();
            this.mFloatingToolbar = null;
        }
        View view = this.mFloatingActionModeOriginatingView;
        if (view != null) {
            if (this.mFloatingToolbarPreDrawListener != null) {
                view.getViewTreeObserver().removeOnPreDrawListener(this.mFloatingToolbarPreDrawListener);
                this.mFloatingToolbarPreDrawListener = null;
            }
            this.mFloatingActionModeOriginatingView = null;
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        InteractionEventHandler interactionEventHandler = this.mInteractionEventHandler;
        if (interactionEventHandler != null) {
            ((NotificationShadeWindowViewController.AnonymousClass1) interactionEventHandler).this$0.mExt.handleHoverSlideNoLock(motionEvent);
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationShadeWindowView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public OplusNotificationShadeWindowViewEx getEx() {
        if (this.mOplusNotificationShadeWindowViewEx == null) {
            OplusNotificationShadeWindowViewEx oplusNotificationShadeWindowViewEx = (OplusNotificationShadeWindowViewEx) DependencyEx.sDependency.getDependency(OplusNotificationShadeWindowViewEx.class);
            this.mOplusNotificationShadeWindowViewEx = oplusNotificationShadeWindowViewEx;
            oplusNotificationShadeWindowViewEx.bind(this);
        }
        return this.mOplusNotificationShadeWindowViewEx;
    }

    @Override // com.android.systemui.scene.ui.view.WindowRootView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setWillNotDraw(true);
        getEx().setEnableTraversalLast(true);
        getEx().setWindowIsNeedDrawLast(this, true);
        OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
        if (oplusKeyguardDependencyEx != null) {
            this.mKeyguardStyleClockController = oplusKeyguardDependencyEx.getKeyguardStyleClockController();
        }
    }

    public void onCloseSystemDialogs(String str) {
        super.onCloseSystemDialogs(str);
        LogUtil.i(LogUtil.TAG_NOTIFICATION, "NotificationShadeWindowView", "onCloseSystemDialogs:" + str);
        getEx().onCloseSystemDialogs(str);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ShadeTraceLogger.logOnConfigChanged(configuration);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (ThreadUtils.isMainThread() || Looper.getMainLooper() == null || Looper.getMainLooper().getThread() == null) {
            return;
        }
        ((MessageQueueDumpUtilEx) DependencyEx.sDependency.getDependency(MessageQueueDumpUtilEx.class)).printStackTrace(Looper.getMainLooper().getThread().getName());
    }

    @Override // com.android.systemui.scene.ui.view.WindowRootView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.mKeyguardStyleClockController = null;
        this.mLastLiveClockRedrawAlpha = -1.0f;
        super.onDetachedFromWindow();
        getEx().setEnableTraversalLast(false);
        getEx().setWindowIsNeedDrawLast(this, false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            com.android.systemui.shade.NotificationShadeWindowView$InteractionEventHandler r0 = r7.mInteractionEventHandler
            com.android.systemui.shade.NotificationShadeWindowViewController$1 r0 = (com.android.systemui.shade.NotificationShadeWindowViewController.AnonymousClass1) r0
            r1 = 0
            r0.mLastInterceptWasDragDownHelper = r1
            com.android.systemui.shade.NotificationShadeWindowViewController r2 = r0.this$0
            com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor r3 = r2.mPrimaryBouncerInteractor
            com.android.systemui.shade.ShadeLogger r4 = r2.mShadeLogger
            boolean r3 = r3.isBouncerShowing()
            r5 = 1
            if (r3 != 0) goto L1f
            com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor r3 = r2.mAlternateBouncerInteractor
            boolean r3 = r3.isVisibleState()
            if (r3 == 0) goto L1d
            goto L1f
        L1d:
            r3 = r1
            goto L20
        L1f:
            r3 = r5
        L20:
            com.android.systemui.shade.domain.interactor.PanelExpansionInteractor r6 = r2.mPanelExpansionInteractor
            boolean r6 = r6.isFullyExpanded()
            if (r6 == 0) goto L61
            if (r3 != 0) goto L61
            com.android.systemui.statusbar.SysuiStatusBarStateController r3 = r2.mStatusBarStateController
            boolean r3 = r3.isDozing()
            if (r3 != 0) goto L61
            com.android.systemui.statusbar.OplusLockscreenNotificationDragHelperEx r3 = r2.mLockscreenNotificationDragHelperEx
            if (r3 == 0) goto L43
            boolean r3 = r3.onInterceptTouchEvent(r8)
            if (r3 == 0) goto L43
            java.lang.String r3 = "NSWVC: Lockscreen notification intercepted, pull up into keyguard notification center"
            r4.d(r3)
            r3 = r5
            goto L62
        L43:
            com.android.systemui.statusbar.DragDownHelper r3 = r2.mDragDownHelper
            boolean r3 = r3.isDragDownEnabled()
            if (r3 == 0) goto L61
            com.android.systemui.statusbar.DragDownHelper r3 = r2.mDragDownHelper
            boolean r3 = r3.onInterceptTouchEvent(r8)
            if (r3 == 0) goto L62
            r0.mLastInterceptWasDragDownHelper = r5
            int r6 = r8.getAction()
            if (r6 != 0) goto L62
            java.lang.String r6 = "NSWVC: drag down helper intercepted"
            r4.d(r6)
            goto L62
        L61:
            r3 = r1
        L62:
            if (r3 == 0) goto L68
            boolean r0 = r0.mLastInterceptWasDragDownHelper
            r2.mUseDragDownHelperForTouch = r0
        L68:
            if (r3 != 0) goto L6e
            boolean r3 = super.onInterceptTouchEvent(r8)
        L6e:
            r0 = 3
            if (r3 == 0) goto L89
            com.android.systemui.shade.NotificationShadeWindowView$InteractionEventHandler r2 = r7.mInteractionEventHandler
            com.android.systemui.shade.NotificationShadeWindowViewController$1 r2 = (com.android.systemui.shade.NotificationShadeWindowViewController.AnonymousClass1) r2
            r2.getClass()
            android.view.MotionEvent r4 = android.view.MotionEvent.obtain(r8)
            r4.setAction(r0)
            com.android.systemui.shade.NotificationShadeWindowViewController r2 = r2.this$0
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r2 = r2.mStackScrollLayout
            r2.onInterceptTouchEvent(r4)
            r4.recycle()
        L89:
            boolean r2 = com.oplusos.systemui.common.util.GlobalUtils.getAndResetInterceptShadeTouchEvent()
            if (r2 == 0) goto Lab
            boolean r2 = com.oplusos.systemui.common.util.GlobalUtils.hasDialogShowing()
            if (r2 == 0) goto Lab
            boolean r2 = com.oplusos.systemui.common.util.GlobalUtils.sIsMediaOutputFromOutside
            if (r2 != 0) goto Lab
            int r2 = r8.getAction()
            if (r2 == r0) goto Lab
            int r8 = r8.getAction()
            if (r8 == r5) goto Lab
            java.lang.String r8 = "InterceptTouchEvent"
            com.oplusos.systemui.common.util.GlobalUtils.sendCancelMotionEvent(r7, r8)
            return r1
        Lab:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationShadeWindowView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Trace.beginSection("NotificationShadeWindowView#onMeasure");
        super.onMeasure(i, i2);
        Trace.endSection();
    }

    public final void onMovedToDisplay(int i, Configuration configuration) {
        super.onMovedToDisplay(i, configuration);
        ShadeTraceLogger.logOnMovedToDisplay(i, configuration);
        ConfigurationForwarder configurationForwarder = this.mConfigurationForwarder;
        if (configurationForwarder != null) {
            configurationForwarder.dispatchOnMovedToDisplay(i, configuration);
        }
        onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        NotificationShadeWindowViewController.AnonymousClass1 anonymousClass1 = (NotificationShadeWindowViewController.AnonymousClass1) this.mInteractionEventHandler;
        NotificationShadeWindowViewController notificationShadeWindowViewController = anonymousClass1.this$0;
        SysuiStatusBarStateController sysuiStatusBarStateController = notificationShadeWindowViewController.mStatusBarStateController;
        OplusLockscreenNotificationDragHelperEx oplusLockscreenNotificationDragHelperEx = notificationShadeWindowViewController.mLockscreenNotificationDragHelperEx;
        boolean zOnTouchEvent = sysuiStatusBarStateController.isDozing() ? !notificationShadeWindowViewController.mDozeServiceHost.mPulsing : false;
        if (oplusLockscreenNotificationDragHelperEx != null && oplusLockscreenNotificationDragHelperEx.isTrackingTouch()) {
            zOnTouchEvent = oplusLockscreenNotificationDragHelperEx.onTouchEvent(motionEvent) || zOnTouchEvent;
        } else if (anonymousClass1.mLastInterceptWasDragDownHelper) {
            DragDownHelper dragDownHelper = notificationShadeWindowViewController.mDragDownHelper;
            if (dragDownHelper.isDraggingDown) {
                zOnTouchEvent |= dragDownHelper.onTouchEvent(motionEvent) || zOnTouchEvent;
            }
        }
        if (!zOnTouchEvent) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        if (!zOnTouchEvent) {
            NotificationShadeWindowViewController.AnonymousClass1 anonymousClass12 = (NotificationShadeWindowViewController.AnonymousClass1) this.mInteractionEventHandler;
            anonymousClass12.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 1 || actionMasked == 3) {
                ((CentralSurfacesImpl) anonymousClass12.this$0.mService).setInteracting(1, false);
            }
        }
        ((OplusNotificationClickEffect) DependencyEx.sDependency.getDependency(OplusNotificationClickEffect.class)).resetClickAnimationIfNeedOnShadeTouch(zOnTouchEvent, motionEvent);
        return zOnTouchEvent;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        getEx().onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        getEx().onWindowVisibilityChanged(i, this);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        Trace.instant(4096L, "NotificationShadeWindowView#requestLayout");
        super.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        if (this.mAnimatingContentLaunch && accessibilityEvent.getEventType() == 32768) {
            return false;
        }
        return super.requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (f == 0.0f) {
            KgdLogUtil.i("NotificationShadeWindowView", "setAlpha 0f");
        }
        IKeyguardStyleClockController iKeyguardStyleClockController = this.mKeyguardStyleClockController;
        if (iKeyguardStyleClockController == null || f == this.mLastLiveClockRedrawAlpha) {
            return;
        }
        this.mLastLiveClockRedrawAlpha = f;
        iKeyguardStyleClockController.requestLiveClockMirrorRedraw();
    }

    public void setAnimatingContentLaunch(boolean z) {
        this.mAnimatingContentLaunch = z;
    }

    public void setConfigurationForwarder(ConfigurationForwarder configurationForwarder) {
        this.mConfigurationForwarder = configurationForwarder;
    }

    public void setInteractionEventHandler(InteractionEventHandler interactionEventHandler) {
        this.mInteractionEventHandler = interactionEventHandler;
    }

    @Override // android.view.View
    public void setTransitionAlpha(float f) {
        if ((f == 0.0f || f == 1.0f) && f != getTransitionAlpha() && LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationShadeWindowView", "setTransitionAlpha:" + f);
        }
        super.setTransitionAlpha(f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility() && LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "setVisibility:", LogUtil.TAG_NOTIFICATION, "NotificationShadeWindowView");
        }
        super.setVisibility(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 1) {
            return super.startActionModeForChild(view, callback, i);
        }
        ActionModeCallback2Wrapper actionModeCallback2Wrapper = new ActionModeCallback2Wrapper(callback);
        ActionMode actionMode = this.mFloatingActionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        cleanupFloatingActionModeViews();
        this.mFloatingToolbar = new FloatingToolbar(this.mFakeWindow);
        ActionMode floatingActionMode = new FloatingActionMode(((FrameLayout) this).mContext, actionModeCallback2Wrapper, view, this.mFloatingToolbar);
        this.mFloatingActionModeOriginatingView = view;
        NotificationShadeWindowView$$ExternalSyntheticLambda0 notificationShadeWindowView$$ExternalSyntheticLambda0 = new NotificationShadeWindowView$$ExternalSyntheticLambda0();
        notificationShadeWindowView$$ExternalSyntheticLambda0.f$0 = floatingActionMode;
        VarHandle.storeStoreFence();
        this.mFloatingToolbarPreDrawListener = notificationShadeWindowView$$ExternalSyntheticLambda0;
        if (!actionModeCallback2Wrapper.mWrapped.onCreateActionMode(floatingActionMode, floatingActionMode.getMenu())) {
            return null;
        }
        setHandledFloatingActionMode(floatingActionMode);
        return floatingActionMode;
    }
}
