package com.oplus.systemui.notification.headsup.windowframe;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.IndentingPrintWriter;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.headsup.FloatingActionHelper;
import com.oplus.systemui.notification.headsup.nssl.HeadsUpNsslStateManager;
import com.oplus.systemui.notification.material.NotificationSpotLightTouchBridge;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.separate.ColumnWidthUtil;
import com.oplus.systemui.statusbar.notification.stack.OplusExpandableViewStateExImpl;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HeadsUpLayout extends FrameLayout implements ExpandableView.OnHeightChangedListener, GroupExpansionManager.OnGroupExpansionChangeListener, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "HeadsUpLayout";
    private final List<View> addedHeadsUpChildren;
    private final Lazy ambientState$delegate;
    private final List<AnimationEvent> animationEvents;
    private final CopyOnWriteArrayList<Runnable> animationFinishedRunnables;
    public boolean animationRunning;
    private ViewBlurManager blurManager;
    public boolean childrenUpdateRequested;
    private final ViewTreeObserver.OnPreDrawListener childrenUpdater;
    private ExpandableView expandedGroupView;
    private FloatingActionHelper floatingActionHelper;
    public boolean handlerBySwipeHelper;
    public boolean handlerByTouch;
    private final HeadsUpNsslStateManager headsUpNsslStateManager;
    public boolean hideSensitiveNeedsAnimation;
    private OnImeHeightChangedListener imeHeightChanged;
    public int lastImeInset;
    public int lastScreenHeight;
    private final LogBuffer logBuffer;
    public boolean materialColorNeedsAnimation;
    public final boolean needEvent;
    public boolean needViewResizeAnimation;
    public boolean needsAnimation;
    private NotificationMaterialColorEx notificationMaterialColor;
    private final PipelineEntry.OnSensitivityChangedListener onChildSensitivityChangedListener;
    private final Runnable onSizeChangedCallback;
    private NotificationRemoteInputManager remoteInputManager;
    private final HeadsUpStateAnimator stateAnimator;
    private NotificationSwipeHelper swipeHelper;
    private OplusHeadsUpTouchHelper touchHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$onGroupExpansionChange$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ExpandableNotificationRow $changedRow;
        public /* synthetic */ boolean $expanded;
        public /* synthetic */ HeadsUpLayout this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ExpandableNotificationRow expandableNotificationRow = this.$changedRow;
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                if (notificationChildrenContainer.mChildrenExpanded || notificationChildrenContainer.mIsUserSwipingToExpandRow) {
                    notificationChildrenContainer.mExt.childResetRoundness(notificationChildrenContainer.mAttachedChildren);
                }
            }
            if (this.$expanded) {
                HeadsUpLayout headsUpLayout = this.this$0;
                ExpandableNotificationRow expandableNotificationRow2 = this.$changedRow;
                Companion companion = HeadsUpLayout.Companion;
                headsUpLayout.resetViewExtState(expandableNotificationRow2);
            }
            this.$changedRow.updateChildrenStates();
            this.this$0.onSizeChangedCallback.run();
            this.$changedRow.onFinishedExpansionChange();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$onViewAddedInternal$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC21131 implements Runnable {
        public /* synthetic */ View $child;

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.$child;
            ((ExpandableNotificationRow) view).setActualHeight(((ExpandableNotificationRow) view).getIntrinsicHeight());
        }
    }

    public HeadsUpLayout(Context context, LogBuffer logBuffer, HeadsUpNsslStateManager headsUpNsslStateManager, Runnable runnable) throws Resources.NotFoundException {
        super(context);
        this.animationEvents = new ArrayList();
        this.addedHeadsUpChildren = new ArrayList();
        this.ambientState$delegate = LazyKt__LazyJVMKt.lazy(new HeadsUpLayout$$ExternalSyntheticLambda0());
        this.needEvent = true;
        this.lastScreenHeight = getContext().getResources().getDisplayMetrics().heightPixels;
        this.animationFinishedRunnables = new CopyOnWriteArrayList<>();
        HeadsUpLayout$childrenUpdater$1 headsUpLayout$childrenUpdater$1 = new HeadsUpLayout$childrenUpdater$1();
        headsUpLayout$childrenUpdater$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.childrenUpdater = headsUpLayout$childrenUpdater$1;
        HeadsUpLayout$onChildSensitivityChangedListener$1 headsUpLayout$onChildSensitivityChangedListener$1 = new HeadsUpLayout$onChildSensitivityChangedListener$1();
        headsUpLayout$onChildSensitivityChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onChildSensitivityChangedListener = headsUpLayout$onChildSensitivityChangedListener$1;
        this.logBuffer = logBuffer;
        this.headsUpNsslStateManager = headsUpNsslStateManager;
        this.onSizeChangedCallback = runnable;
        this.stateAnimator = new HeadsUpStateAnimator(context, this, logBuffer);
        setClipChildren(false);
        setClipToPadding(false);
        updateResource$2(context.getResources());
    }

    private final AmbientState getAmbientState() {
        return (AmbientState) this.ambientState$delegate.getValue();
    }

    private final ExpandableNotificationRow getRow() {
        if (getChildCount() == 0) {
            return null;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof ExpandableNotificationRow) {
            return (ExpandableNotificationRow) childAt;
        }
        return null;
    }

    private final void setAnimationRunning(boolean z) {
        if (z != this.animationRunning) {
            this.animationRunning = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setChildrenUpdateRequested(boolean z) {
        this.childrenUpdateRequested = z;
        this.logBuffer.log(TAG, LogLevel.DEBUG, KeyguardLogger$$ExternalSyntheticOutline0.m("childrenUpdateRequested: ", z), (Throwable) null);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        this.logBuffer.log(TAG, LogLevel.DEBUG, ChildHelper$$ExternalSyntheticOutline0.m(view, "addView:: view = "), (Throwable) null);
    }

    public final void applyCurrentState$1() {
        ExpandableNotificationRow row = getRow();
        if (row != null) {
            row.getViewState().height = row.getActualHeight();
            row.getViewState().setYTranslation(row.getTranslationY(), "HeadsUpLayout.applyCurrentState");
            row.applyViewState();
        }
        runAnimationFinishedRunnables();
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        NotificationSwipeHelper notificationSwipeHelper = this.swipeHelper;
        if (notificationSwipeHelper != null) {
            notificationSwipeHelper.cancelLongPress();
        }
    }

    public final void clearTouchState(String str, boolean z) {
        NotificationSwipeHelper notificationSwipeHelper;
        OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper = this.touchHelper;
        if (oplusHeadsUpTouchHelper != null) {
            oplusHeadsUpTouchHelper.cancelCouiSequence();
        }
        OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper2 = this.touchHelper;
        if (oplusHeadsUpTouchHelper2 != null) {
            oplusHeadsUpTouchHelper2.endMotion(str);
        }
        OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper3 = this.touchHelper;
        if (oplusHeadsUpTouchHelper3 != null) {
            oplusHeadsUpTouchHelper3.setTrackingHeadsUp(false);
        }
        OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper4 = this.touchHelper;
        if (oplusHeadsUpTouchHelper4 != null) {
            oplusHeadsUpTouchHelper4.resetDrag();
        }
        if (!z && (notificationSwipeHelper = this.swipeHelper) != null) {
            notificationSwipeHelper.resetSwipeStates(true);
            notificationSwipeHelper.mCallback.resetMagneticStates();
        }
        NotificationSwipeHelper notificationSwipeHelper2 = this.swipeHelper;
        if (notificationSwipeHelper2 != null) {
            notificationSwipeHelper2.setTranslatingParentView(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NotificationSpotLightTouchBridge.forwardHeadsUpDispatchTouch(this, motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println(TAG);
        ExpandableNotificationRow row = getRow();
        if (row != null) {
            row.dump(indentingPrintWriterAsIndenting, strArr);
        }
    }

    public final ViewBlurManager getBlurManager() {
        return this.blurManager;
    }

    public final FloatingActionHelper getFloatingActionHelper() {
        return this.floatingActionHelper;
    }

    public final LogBuffer getLogBuffer() {
        return this.logBuffer;
    }

    public final NotificationMaterialColorEx getNotificationMaterialColor() {
        return this.notificationMaterialColor;
    }

    public final NotificationRemoteInputManager getRemoteInputManager() {
        return this.remoteInputManager;
    }

    public final NotificationSwipeHelper getSwipeHelper() {
        return this.swipeHelper;
    }

    public final OplusHeadsUpTouchHelper getTouchHelper() {
        return this.touchHelper;
    }

    public final boolean hasHeadsUpFocus() {
        ExpandableNotificationRow row = getRow();
        if (row != null) {
            return row.hasFocus();
        }
        return false;
    }

    public final boolean isHeadsUpView(View view) {
        for (ViewParent parent = view != null ? view.getParent() : null; parent != null; parent = parent.getParent()) {
            if (parent.equals(this)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isTrackingHeadsUp() {
        if (getRow() == null) {
            return false;
        }
        OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper = this.touchHelper;
        if (oplusHeadsUpTouchHelper == null || !oplusHeadsUpTouchHelper.mTrackingHeadsUp) {
            NotificationSwipeHelper notificationSwipeHelper = this.swipeHelper;
            if ((notificationSwipeHelper != null ? notificationSwipeHelper.getSwipedView() : null) == null) {
                return false;
            }
        }
        return true;
    }

    public final void notifyGroupChildAdded(ExpandableView expandableView) {
        onViewAddedInternal(expandableView, "groupChildAdd");
    }

    public final void notifyGroupChildRemoved(ExpandableNotificationRow expandableNotificationRow) {
        onViewRemovedInternal(expandableNotificationRow, "groupChildRemove");
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        OnImeHeightChangedListener onImeHeightChangedListener;
        int i = windowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        int i2 = getContext().getResources().getDisplayMetrics().heightPixels;
        ExpandableNotificationRow row = getRow();
        if (row != null && ((i != this.lastImeInset || i2 != this.lastScreenHeight) && (onImeHeightChangedListener = this.imeHeightChanged) != null)) {
            ((OplusHeadsUpAnimator) onImeHeightChangedListener).onImeHeightChanged(i2, i, row.getActualHeight());
        }
        this.lastImeInset = i;
        this.lastScreenHeight = i2;
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        requestChildrenUpdate();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        updateResource$2(getResources());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.childrenUpdateRequested) {
            this.logBuffer.log(TAG, LogLevel.DEBUG, "onDetachedFromWindow: reset childrenUpdateRequested", (Throwable) null);
            setChildrenUpdateRequested(false);
        }
        clearTouchState("Detached", false);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager.OnGroupExpansionChangeListener
    public void onGroupExpansionChange(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        if (isAttachedToWindow() && expandableNotificationRow != null && Intrinsics.areEqual(getRow(), expandableNotificationRow)) {
            LogBuffer logBuffer = this.logBuffer;
            LogLevel logLevel = LogLevel.DEBUG;
            NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
            logBuffer.log(TAG, logLevel, "onGroupExpansionChange: " + z + " count =" + (childrenContainer != null ? Integer.valueOf(childrenContainer.getChildCount()) : null), (Throwable) null);
            this.expandedGroupView = expandableNotificationRow;
            this.needsAnimation = true;
            expandableNotificationRow.setChildrenExpanded(z);
            requestChildrenUpdate();
            if (z) {
                setHeadsUpBlur(expandableNotificationRow, true, "onGroupExpansionChange", true);
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$changedRow = expandableNotificationRow;
            anonymousClass1.$expanded = z;
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.animationFinishedRunnables.add(anonymousClass1);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView.OnHeightChangedListener
    public void onHeightChanged(ExpandableView expandableView, boolean z, String str) {
        this.logBuffer.log(TAG, LogLevel.DEBUG, "onHeightChanged: " + expandableView + "," + z, (Throwable) null);
        if (z) {
            this.needViewResizeAnimation = true;
            this.needsAnimation = true;
        }
        this.animationFinishedRunnables.add(this.onSizeChangedCallback);
        requestChildrenUpdate();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ExpandableNotificationRow row;
        if (motionEvent != null && this.needEvent && (row = getRow()) != null) {
            float translationY = row.getTranslationY();
            float fMax = (float) (Math.max(0.0d, row.getClipTopAmount()) + translationY);
            float actualHeight = (translationY + row.getActualHeight()) - row.getClipBottomAmount();
            float y = motionEvent.getY();
            if (motionEvent.getActionMasked() != 0 || (y <= actualHeight && y >= fMax)) {
                OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper = this.touchHelper;
                boolean zOnInterceptTouchEvent = oplusHeadsUpTouchHelper != null ? oplusHeadsUpTouchHelper.onInterceptTouchEvent(motionEvent) : false;
                this.handlerByTouch = zOnInterceptTouchEvent;
                NotificationSwipeHelper notificationSwipeHelper = this.swipeHelper;
                if (zOnInterceptTouchEvent) {
                    if (notificationSwipeHelper == null) {
                        return true;
                    }
                    notificationSwipeHelper.cancelLongPress();
                    return true;
                }
                zOnInterceptTouchEvent = notificationSwipeHelper != null ? notificationSwipeHelper.onInterceptTouchEvent(motionEvent) : false;
                this.handlerBySwipeHelper = zOnInterceptTouchEvent;
            }
        }
        return zOnInterceptTouchEvent;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ExpandableNotificationRow row = getRow();
        if (row == null || this.animationRunning) {
            return;
        }
        NotificationContentView publicLayout = row.getPublicLayout();
        if ((publicLayout == null || publicLayout.getVisibility() != 0) && row.getActualHeight() != row.getIntrinsicHeight() && row.getActualHeight() > 0 && row.getIntrinsicHeight() > 0) {
            this.logBuffer.log(TAG, LogLevel.DEBUG, TextFieldBuffer$$ExternalSyntheticOutline0.m(row.getIntrinsicHeight(), row.getActualHeight(), "onLayout: intrinsicHeight=", ",actualHeight="), (Throwable) null);
            this.needsAnimation = true;
            this.needViewResizeAnimation = true;
            this.animationFinishedRunnables.add(this.onSizeChangedCallback);
            requestChildrenUpdate();
        }
    }

    public final void onMaterialColorChanged(boolean z) {
        if (isAttachedToWindow()) {
            this.logBuffer.log(TAG, LogLevel.DEBUG, KeyguardLogger$$ExternalSyntheticOutline0.m("requestMaterialColorChanged: shouldAnimate=", z), (Throwable) null);
            if (z) {
                this.materialColorNeedsAnimation = true;
                this.needsAnimation = true;
            }
            requestChildrenUpdate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView.OnHeightChangedListener
    public void onReset(ExpandableView expandableView) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        NotificationEntry entry;
        ExpandableNotificationRow expandableNotificationRow;
        if (this.needEvent) {
            if (this.handlerByTouch) {
                OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper = this.touchHelper;
                if (oplusHeadsUpTouchHelper != null) {
                    return oplusHeadsUpTouchHelper.onTouchEvent(motionEvent);
                }
            } else if (this.handlerBySwipeHelper) {
                ExpandableNotificationRow row = getRow();
                if (row != null && (entry = row.getEntry()) != null && (expandableNotificationRow = entry.row) != null && expandableNotificationRow.mLaunchAnimationRunning) {
                    return true;
                }
                NotificationSwipeHelper notificationSwipeHelper = this.swipeHelper;
                if (notificationSwipeHelper != null) {
                    return notificationSwipeHelper.onTouchEvent(motionEvent);
                }
            } else {
                NotificationRemoteInputManager notificationRemoteInputManager = this.remoteInputManager;
                if (notificationRemoteInputManager != null) {
                    notificationRemoteInputManager.checkRemoteInputOutside(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        List<ExpandableNotificationRow> attachedChildren;
        super.onViewAdded(view);
        onViewAddedInternal(view, "onViewAdded");
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            if (!expandableNotificationRow.mIsSummaryWithChildren || (attachedChildren = expandableNotificationRow.getAttachedChildren()) == null) {
                return;
            }
            for (ExpandableNotificationRow expandableNotificationRow2 : attachedChildren) {
                expandableNotificationRow2.getClass();
                onViewAddedInternal(expandableNotificationRow2, "onChildViewAdded");
            }
        }
    }

    public final void onViewAddedInternal(View view, String str) {
        NotificationBackgroundViewExt ext;
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            this.logBuffer.log(TAG, LogLevel.DEBUG, CursorUtil$$ExternalSyntheticOutline0.m("onViewAddedInternal: ", NotificationUtilsKt.getLogKeyNonNull(expandableNotificationRow.getEntry()), ",reason=", str), (Throwable) null);
            expandableNotificationRow.setHideSensitiveForIntrinsicHeight(getAmbientState().mHideSensitive);
            expandableNotificationRow.setOnHeightChangedListener(this);
            expandableNotificationRow.getEntry().addOnSensitivityChangedListener(this.onChildSensitivityChangedListener);
            expandableNotificationRow.setAnimationRunning(true);
            onHeightChanged((ExpandableView) view, false, "HeadsUpLayout.onViewAddedInternal");
            setHeadsUpBlur(expandableNotificationRow, true, "onViewAddedInternal", false);
            NotificationBackgroundView notificationBackgroundView = expandableNotificationRow.mBackgroundNormal;
            if (notificationBackgroundView != null && (ext = notificationBackgroundView.getExt()) != null) {
                ext.onHeadsUpStateChanged(true);
            }
            RunnableC21131 runnableC21131 = new RunnableC21131();
            runnableC21131.$child = view;
            VarHandle.storeStoreFence();
            post(runnableC21131);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        onViewRemovedInternal(view, "onViewRemoved");
    }

    public final void onViewRemovedInternal(View view, String str) {
        NotificationBackgroundViewExt ext;
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            this.logBuffer.log(TAG, LogLevel.DEBUG, CursorUtil$$ExternalSyntheticOutline0.m("onViewRemovedInternal: ", NotificationUtilsKt.getLogKeyNonNull(expandableNotificationRow.getEntry()), ",reason=", str), (Throwable) null);
            NotificationBackgroundView notificationBackgroundView = expandableNotificationRow.mBackgroundNormal;
            if (notificationBackgroundView != null && (ext = notificationBackgroundView.getExt()) != null) {
                ext.onHeadsUpStateChanged(false);
            }
            expandableNotificationRow.setOnHeightChangedListener(null);
            expandableNotificationRow.getEntry().removeOnSensitivityChangedListener(this.onChildSensitivityChangedListener);
            expandableNotificationRow.setAnimationRunning(false);
            ExpandableViewState viewState = expandableNotificationRow.getViewState();
            int animatorTag = OplusExpandableViewStateExImpl.Companion.getANIMATION_COLOR_TRANSITION_PROPERTY().getAnimatorTag();
            viewState.getClass();
            ViewState.abortAnimation(view, animatorTag);
            setHeadsUpBlur(expandableNotificationRow, false, "onViewRemovedInternal", false);
            expandableNotificationRow.removeChildrenWithKeepInParent();
        }
        ExpandableNotificationRow row = getRow();
        if (row == null || !row.mIsSummaryWithChildren) {
            return;
        }
        this.expandedGroupView = row;
        this.needsAnimation = true;
        onHeightChanged(row, false, "HeadsUpLayout.onViewRemovedInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void removeAllViews() {
        /*
            r13 = this;
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r13.getRow()
            super.removeAllViews()
            com.android.systemui.log.LogBuffer r1 = r13.logBuffer
            com.android.systemui.log.core.LogLevel r2 = com.android.systemui.log.core.LogLevel.DEBUG
            java.lang.String r3 = "HeadsUpLayout"
            java.lang.String r4 = "removeAllViews: "
            r5 = 0
            r1.log(r3, r2, r4, r5)
            r1 = 0
            java.lang.String r4 = "removeAllViews"
            r6 = 1
            r13.setHeadsUpBlur(r0, r1, r4, r6)
            if (r0 == 0) goto L2c
            com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper r7 = r13.swipeHelper
            if (r7 == 0) goto L2c
            android.util.ArrayMap r7 = r7.mDismissPendingMap
            boolean r7 = r7.containsKey(r0)
            if (r7 != r6) goto L2c
            r7 = r6
            goto L2d
        L2c:
            r7 = r1
        L2d:
            if (r0 != 0) goto L31
        L2f:
            r9 = r1
            goto L3d
        L31:
            com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper r8 = r13.swipeHelper
            boolean r9 = r0.mDismissed
            if (r8 != 0) goto L38
            goto L3d
        L38:
            if (r9 != 0) goto L3c
            if (r7 == 0) goto L2f
        L3c:
            r9 = r6
        L3d:
            com.android.systemui.log.LogBuffer r8 = r13.logBuffer
            if (r0 != 0) goto L43
            r10 = r6
            goto L44
        L43:
            r10 = r1
        L44:
            com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper r11 = r13.swipeHelper
            if (r11 != 0) goto L49
            r1 = r6
        L49:
            if (r0 == 0) goto L52
            boolean r0 = r0.mDismissed
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L53
        L52:
            r0 = r5
        L53:
            java.lang.String r6 = ", helperNull="
            java.lang.String r11 = ", dismissed="
            java.lang.String r12 = "shouldSkipSwipeHelperReset: rowNull="
            java.lang.StringBuilder r1 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r12, r6, r11, r10, r1)
            r1.append(r0)
            java.lang.String r0 = ", pendingAnimating="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", result="
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = r1.toString()
            r8.log(r3, r2, r0, r5)
            r13.clearTouchState(r4, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout.removeAllViews():void");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        this.logBuffer.log(TAG, LogLevel.DEBUG, ChildHelper$$ExternalSyntheticOutline0.m(view, "removeView:: view = "), (Throwable) null);
    }

    public final void requestAnimationOnViewResizeCustom() {
        ExpandableNotificationRow row = getRow();
        if (row != null) {
            onHeightChanged(row, true, "HeadsUpLayout.requestAnimationOnViewResizeCustom");
        }
    }

    public final void requestChildrenUpdate() {
        if (this.childrenUpdateRequested) {
            return;
        }
        getViewTreeObserver().addOnPreDrawListener(this.childrenUpdater);
        setChildrenUpdateRequested(true);
        invalidate();
    }

    public final void requestDisallowLongPress() {
        this.logBuffer.log(TAG, LogLevel.DEBUG, "cancelLongPress", (Throwable) null);
        cancelLongPress();
    }

    public final void resetViewExtState(ExpandableNotificationRow expandableNotificationRow) {
        ViewBlurProxy blurProxyForView;
        NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
        if (childrenContainer != null) {
            childrenContainer.setClipBottomAmount(0);
        }
        expandableNotificationRow.getViewState().clipBottomAmount = 0;
        List<ExpandableNotificationRow> attachedChildren = expandableNotificationRow.getAttachedChildren();
        if (attachedChildren != null) {
            for (ExpandableNotificationRow expandableNotificationRow2 : attachedChildren) {
                if (expandableNotificationRow2 != null && expandableNotificationRow2.getVisibility() != 8) {
                    expandableNotificationRow2.getViewState().clipBottomAmount = 0;
                    expandableNotificationRow2.setClipBottomAmount(0);
                    ViewBlurManager viewBlurManager = this.blurManager;
                    if (viewBlurManager != null && (blurProxyForView = viewBlurManager.getBlurProxyForView(expandableNotificationRow2.mBackgroundNormal)) != null && blurProxyForView.getBlurAmount() != 1.0f) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("resetChildBlurAmount，is ", blurProxyForView.getBlurAmount(), "HeadsUpLayout-->", "SystemUi--Notification");
                        }
                        blurProxyForView.setBlurAmount(1.0f);
                    }
                }
            }
        }
        NotificationMaterialColorEx notificationMaterialColorEx = this.notificationMaterialColor;
        if (notificationMaterialColorEx != null) {
            notificationMaterialColorEx.updateNotificationColorMode(expandableNotificationRow);
        }
    }

    public final void runAnimationFinishedRunnables() {
        Iterator<T> it = this.animationFinishedRunnables.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.animationFinishedRunnables.clear();
        setAnimationRunning(false);
    }

    public final void setBlurManager(ViewBlurManager viewBlurManager) {
        this.blurManager = viewBlurManager;
    }

    public final void setFloatingActionHelper(FloatingActionHelper floatingActionHelper) {
        this.floatingActionHelper = floatingActionHelper;
        if (floatingActionHelper != null) {
            floatingActionHelper.setView(this);
        }
    }

    public final void setHeadsUpBlur(ExpandableNotificationRow expandableNotificationRow, boolean z, String str, boolean z2) {
        String str2;
        if (expandableNotificationRow == null) {
            return;
        }
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        String logKeyNonNull = NotificationUtilsKt.getLogKeyNonNull(expandableNotificationRow.getEntry());
        if (expandableNotificationRow.mIsSummaryWithChildren) {
            List<ExpandableNotificationRow> attachedChildren = expandableNotificationRow.getAttachedChildren();
            str2 = "true(" + (attachedChildren != null ? Integer.valueOf(attachedChildren.size()) : null) + ")";
        } else {
            str2 = "false";
        }
        boolean zIsGroupExpansionChanging = expandableNotificationRow.isGroupExpansionChanging();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("setHeadsUpBlur: ", logKeyNonNull, " ,reason=", str, ",isSummary =");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str2, ",isHeadsUp=", ",updateGroupHeader=", sbM, z);
        logBuffer.log(TAG, logLevel, KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, z2, ",child.isGroupExpansionChanging=", zIsGroupExpansionChanging), (Throwable) null);
        setHeadsUpBlur(expandableNotificationRow, z);
        if (expandableNotificationRow.mIsSummaryWithChildren) {
            List<ExpandableNotificationRow> attachedChildren2 = expandableNotificationRow.getAttachedChildren();
            if (attachedChildren2 != null) {
                for (ExpandableNotificationRow expandableNotificationRow2 : attachedChildren2) {
                    expandableNotificationRow2.getClass();
                    setHeadsUpBlur(expandableNotificationRow2, z);
                }
            }
            if (!z2 || expandableNotificationRow.isGroupExpansionChanging()) {
                return;
            }
            expandableNotificationRow.updateBackgroundForGroupState();
        }
    }

    public final void setImeHeightChangedListener(OnImeHeightChangedListener onImeHeightChangedListener) {
        this.imeHeightChanged = onImeHeightChangedListener;
    }

    public final void setNotificationMaterialColor(NotificationMaterialColorEx notificationMaterialColorEx) {
        this.notificationMaterialColor = notificationMaterialColorEx;
    }

    public final void setRemoteInputManager(NotificationRemoteInputManager notificationRemoteInputManager) {
        this.remoteInputManager = notificationRemoteInputManager;
    }

    public final void setSwipeHelper(NotificationSwipeHelper notificationSwipeHelper) {
        this.swipeHelper = notificationSwipeHelper;
    }

    public final void setTouchHelper(OplusHeadsUpTouchHelper oplusHeadsUpTouchHelper) {
        this.touchHelper = oplusHeadsUpTouchHelper;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 1) {
            return super.startActionModeForChild(view, callback, i);
        }
        FloatingActionHelper floatingActionHelper = this.floatingActionHelper;
        if (floatingActionHelper != null) {
            return floatingActionHelper.startActionMode(view, callback);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateChildren() {
        /*
            r13 = this;
            java.lang.String r0 = "HeadsUp#updateChildren"
            android.os.Trace.beginSection(r0)
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r13.getRow()
            r1 = 0
            if (r0 == 0) goto L1c
            r0.resetViewState()
            r13.resetViewExtState(r0)
            r0.updateChildrenStates()
            com.android.systemui.statusbar.notification.row.OplusExpandableViewEx r0 = r0.mExpandableViewEx
            com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl r0 = (com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl) r0
            r0.invalidateResetPassCache(r1)
        L1c:
            boolean r0 = r13.needsAnimation
            if (r0 != 0) goto L25
            r13.applyCurrentState$1()
            goto Ldd
        L25:
            com.android.systemui.log.LogBuffer r0 = r13.logBuffer
            com.android.systemui.log.core.LogLevel r2 = com.android.systemui.log.core.LogLevel.DEBUG
            java.lang.String r3 = "startAnimationToState: "
            java.lang.String r4 = "HeadsUpLayout"
            r5 = 0
            r0.log(r4, r2, r3, r5)
            boolean r0 = r13.needsAnimation
            r2 = 1
            if (r0 == 0) goto Lc0
            boolean r0 = r13.needViewResizeAnimation
            if (r0 == 0) goto L73
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r7 = r13.getRow()
            if (r7 != 0) goto L44
            r13.needViewResizeAnimation = r2
            goto L75
        L44:
            java.util.List<com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent> r0 = r13.animationEvents
            java.util.Iterator r0 = r0.iterator()
        L4a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L63
            java.lang.Object r3 = r0.next()
            com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent r3 = (com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout.AnimationEvent) r3
            int r3 = r3.getAnimationType()
            r4 = 12
            if (r3 == r4) goto L73
            r4 = 13
            if (r3 == r4) goto L73
            goto L4a
        L63:
            java.util.List<com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent> r0 = r13.animationEvents
            com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent r6 = new com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent
            r9 = 0
            r11 = 12
            r8 = 9
            r6.<init>(r7, r8, r9, r11)
            r0.add(r6)
        L73:
            r13.needViewResizeAnimation = r1
        L75:
            com.android.systemui.statusbar.notification.row.ExpandableView r8 = r13.expandedGroupView
            if (r8 == 0) goto L8b
            java.util.List<com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent> r0 = r13.animationEvents
            com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent r7 = new com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent
            r10 = 0
            r12 = 12
            r9 = 10
            r7.<init>(r8, r9, r10, r12)
            r0.add(r7)
            r13.expandedGroupView = r5
        L8b:
            boolean r0 = r13.hideSensitiveNeedsAnimation
            if (r0 == 0) goto La0
            java.util.List<com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent> r0 = r13.animationEvents
            com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent r3 = new com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent
            r6 = 0
            r8 = 12
            r4 = 0
            r5 = 8
            r3.<init>(r4, r5, r6, r8)
            r0.add(r3)
        La0:
            r13.hideSensitiveNeedsAnimation = r1
            boolean r0 = r13.materialColorNeedsAnimation
            if (r0 == 0) goto Lbc
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = r13.getRow()
            if (r4 == 0) goto Lbc
            java.util.List<com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent> r0 = r13.animationEvents
            com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent r3 = new com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent
            r6 = 0
            r8 = 12
            r5 = 18
            r3.<init>(r4, r5, r6, r8)
            r0.add(r3)
        Lbc:
            r13.materialColorNeedsAnimation = r1
            r13.needsAnimation = r1
        Lc0:
            java.util.List<com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent> r0 = r13.animationEvents
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lda
            r13.setAnimationRunning(r2)
            com.oplus.systemui.notification.headsup.windowframe.HeadsUpStateAnimator r0 = r13.stateAnimator
            java.util.List<com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent> r1 = r13.animationEvents
            r0.startAnimationForEvents(r1)
            java.util.List<com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout$AnimationEvent> r13 = r13.animationEvents
            r13.clear()
            goto Ldd
        Lda:
            r13.applyCurrentState$1()
        Ldd:
            android.os.Trace.endSection()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout.updateChildren():void");
    }

    public final void updateResource$2(Resources resources) throws Resources.NotFoundException {
        resources.getDimensionPixelSize(R.dimen.quick_setting_container_horizontal_margin);
        this.logBuffer.log(TAG, LogLevel.DEBUG, "updateResource: for headsUp", (Throwable) null);
        int panelWidth = (getContext().getResources().getDisplayMetrics().widthPixels - ColumnWidthUtil.getPanelWidth(getContext())) / 2;
        setPadding(panelWidth, 0, panelWidth, 0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class AnimationEvent {
        public static final Companion Companion = new Companion();
        private static AnimationFilter[] FILTERS;
        private static int[] LENGTHS;
        public final int animationType;
        public final long eventStartTime;
        private final AnimationFilter filter;
        public boolean headsUpFromBottom;
        public final long length;
        private final ExpandableView mChangingView;
        private View viewAfterChangingView;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final AnimationFilter[] getFILTERS() {
                return AnimationEvent.FILTERS;
            }

            public final int[] getLENGTHS() {
                return AnimationEvent.LENGTHS;
            }

            public final void setFILTERS(AnimationFilter[] animationFilterArr) {
                AnimationEvent.FILTERS = animationFilterArr;
            }

            public final void setLENGTHS(int[] iArr) {
                AnimationEvent.LENGTHS = iArr;
            }
        }

        static {
            AnimationFilter animationFilter = new AnimationFilter();
            animationFilter.animateAlpha = true;
            animationFilter.animateHeight = true;
            animationFilter.animateTopInset = true;
            animationFilter.animateY = true;
            animationFilter.animateZ = true;
            animationFilter.hasDelays = true;
            AnimationFilter animationFilter2 = new AnimationFilter();
            animationFilter2.animateHeight = true;
            animationFilter2.animateTopInset = true;
            animationFilter2.animateY = true;
            animationFilter2.animateZ = true;
            animationFilter2.hasDelays = true;
            AnimationFilter animationFilter3 = new AnimationFilter();
            animationFilter3.animateHeight = true;
            animationFilter3.animateTopInset = true;
            animationFilter3.animateY = true;
            animationFilter3.animateZ = true;
            AnimationFilter animationFilter4 = new AnimationFilter();
            animationFilter4.animateZ = true;
            AnimationFilter animationFilter5 = new AnimationFilter();
            AnimationFilter animationFilter6 = new AnimationFilter();
            animationFilter6.animateAlpha = true;
            animationFilter6.animateHeight = true;
            animationFilter6.animateTopInset = true;
            animationFilter6.animateY = true;
            animationFilter6.animateZ = true;
            AnimationFilter animationFilter7 = new AnimationFilter();
            animationFilter7.animateHeight = true;
            animationFilter7.animateTopInset = true;
            animationFilter7.animateY = true;
            animationFilter7.animateZ = true;
            animationFilter7.hasDelays = true;
            AnimationFilter animationFilter8 = new AnimationFilter();
            animationFilter8.animateHideSensitive = true;
            AnimationFilter animationFilter9 = new AnimationFilter();
            animationFilter9.animateHeight = true;
            animationFilter9.animateTopInset = true;
            animationFilter9.animateY = true;
            animationFilter9.animateZ = true;
            AnimationFilter animationFilter10 = new AnimationFilter();
            animationFilter10.animateAlpha = true;
            animationFilter10.animateHeight = true;
            animationFilter10.animateTopInset = true;
            animationFilter10.animateY = true;
            animationFilter10.animateZ = true;
            AnimationFilter animationFilter11 = new AnimationFilter();
            animationFilter11.animateHeight = true;
            animationFilter11.animateTopInset = true;
            animationFilter11.animateY = true;
            animationFilter11.animateZ = true;
            AnimationFilter animationFilter12 = new AnimationFilter();
            animationFilter12.animateHeight = true;
            animationFilter12.animateTopInset = true;
            animationFilter12.animateY = true;
            animationFilter12.animateZ = true;
            animationFilter12.hasDelays = true;
            AnimationFilter animationFilter13 = new AnimationFilter();
            animationFilter13.animateHeight = true;
            animationFilter13.animateTopInset = true;
            animationFilter13.animateY = true;
            animationFilter13.animateZ = true;
            animationFilter13.hasDelays = true;
            AnimationFilter animationFilter14 = new AnimationFilter();
            animationFilter14.animateHeight = true;
            animationFilter14.animateTopInset = true;
            animationFilter14.animateY = true;
            animationFilter14.animateZ = true;
            AnimationFilter animationFilter15 = new AnimationFilter();
            animationFilter15.animateAlpha = true;
            animationFilter15.animateHideSensitive = true;
            animationFilter15.animateHeight = true;
            animationFilter15.animateTopInset = true;
            animationFilter15.animateY = true;
            animationFilter15.animateZ = true;
            AnimationFilter animationFilter16 = new AnimationFilter();
            animationFilter16.animateHeight = true;
            animationFilter16.animateTopInset = true;
            animationFilter16.animateY = true;
            animationFilter16.animateZ = true;
            animationFilter16.hasDelays = true;
            AnimationFilter animationFilter17 = new AnimationFilter();
            animationFilter17.animateHeight = true;
            animationFilter17.animateTopInset = true;
            animationFilter17.animateY = true;
            animationFilter17.animateZ = true;
            animationFilter17.hasDelays = true;
            AnimationFilter animationFilter18 = new AnimationFilter();
            animationFilter18.animateHeight = true;
            animationFilter18.animateTopInset = true;
            animationFilter18.animateY = true;
            animationFilter18.animateZ = true;
            animationFilter18.hasDelays = true;
            FILTERS = new AnimationFilter[]{animationFilter, animationFilter2, animationFilter3, animationFilter4, animationFilter5, animationFilter6, animationFilter7, animationFilter8, animationFilter9, animationFilter10, animationFilter11, animationFilter12, animationFilter13, animationFilter14, animationFilter15, animationFilter16, animationFilter17, animationFilter18, new AnimationFilter()};
            LENGTHS = new int[]{384, 384, 360, 360, 220, 220, 360, 448, 360, 360, 360, 400, 400, 400, 360, 360, 400, 400, 360};
        }

        public /* synthetic */ AnimationEvent(ExpandableView expandableView, int i, long j, int i2) {
            this(expandableView, i, (i2 & 4) != 0 ? LENGTHS[i] : j, FILTERS[i]);
        }

        public final ExpandableView component1() {
            return this.mChangingView;
        }

        public final AnimationFilter component4() {
            return this.filter;
        }

        public final AnimationEvent copy$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(ExpandableView expandableView, int i, long j, AnimationFilter animationFilter) {
            return new AnimationEvent(expandableView, i, j, animationFilter);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimationEvent)) {
                return false;
            }
            AnimationEvent animationEvent = (AnimationEvent) obj;
            return Intrinsics.areEqual(this.mChangingView, animationEvent.mChangingView) && this.animationType == animationEvent.animationType && this.length == animationEvent.length && Intrinsics.areEqual(this.filter, animationEvent.filter);
        }

        public final int getAnimationType() {
            return this.animationType;
        }

        public final long getEventStartTime() {
            return this.eventStartTime;
        }

        public final AnimationFilter getFilter() {
            return this.filter;
        }

        public final boolean getHeadsUpFromBottom() {
            return this.headsUpFromBottom;
        }

        public final long getLength() {
            return this.length;
        }

        public final ExpandableView getMChangingView() {
            return this.mChangingView;
        }

        public final View getViewAfterChangingView() {
            return this.viewAfterChangingView;
        }

        public final int hashCode() {
            ExpandableView expandableView = this.mChangingView;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.animationType, (expandableView == null ? 0 : expandableView.hashCode()) * 31, 31), 31, this.length);
            AnimationFilter animationFilter = this.filter;
            return iM + (animationFilter != null ? animationFilter.hashCode() : 0);
        }

        public final void setHeadsUpFromBottom(boolean z) {
            this.headsUpFromBottom = z;
        }

        public final void setViewAfterChangingView(View view) {
            this.viewAfterChangingView = view;
        }

        public String toString() {
            return "AnimationEvent(mChangingView=" + this.mChangingView + ", animationType=" + this.animationType + ", length=" + this.length + ", filter=" + this.filter + ")";
        }

        public AnimationEvent(ExpandableView expandableView, int i, long j) {
            this(expandableView, i, j, 8);
        }

        public AnimationEvent(ExpandableView expandableView, int i, long j, AnimationFilter animationFilter) {
            this.mChangingView = expandableView;
            this.animationType = i;
            this.length = j;
            this.filter = animationFilter;
            this.eventStartTime = AnimationUtils.currentAnimationTimeMillis();
        }

        public AnimationEvent(ExpandableView expandableView, int i) {
            this(expandableView, i, 0L, 12);
        }

        public AnimationEvent(ExpandableView expandableView, int i, AnimationFilter animationFilter) {
            this(expandableView, i, LENGTHS[i], animationFilter);
        }
    }

    public final void setHeadsUpBlur(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        ViewBlurManager viewBlurManager;
        ViewBlurProxy blurProxyForView;
        ViewBlurProxy.BlurType blurType;
        ViewBlurManager viewBlurManager2;
        ViewBlurManager viewBlurManager3 = this.blurManager;
        if (!z) {
            if (viewBlurManager3 != null) {
                viewBlurManager3.cancelBlurForHeadsUp(expandableNotificationRow.mBackgroundNormal, true);
                return;
            }
            return;
        }
        if (viewBlurManager3 != null && (blurProxyForView = viewBlurManager3.getBlurProxyForView(expandableNotificationRow.mBackgroundNormal)) != null && (blurType = blurProxyForView.getBlurType()) != null && !blurType.equals(ViewBlurProxy.BlurType.BlurTypeMotion.INSTANCE) && (viewBlurManager2 = this.blurManager) != null) {
            viewBlurManager2.blurForHeadsUp(expandableNotificationRow.mBackgroundNormal, true);
        }
        if (!Intrinsics.areEqual(expandableNotificationRow, getRow()) || (viewBlurManager = this.blurManager) == null) {
            return;
        }
        viewBlurManager.resetCornerRadiusForView(expandableNotificationRow.mBackgroundNormal);
    }
}
