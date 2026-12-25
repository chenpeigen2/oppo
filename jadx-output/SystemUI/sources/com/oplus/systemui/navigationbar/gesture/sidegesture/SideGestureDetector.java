package com.oplus.systemui.navigationbar.gesture.sidegesture;

import android.app.INotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.hardware.input.InputManagerGlobal;
import android.os.Handler;
import android.os.Looper;
import android.os.ServiceManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.Display;
import android.view.ISystemGestureExclusionListener;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.OplusWindowManager;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Toast;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.android.internal.policy.SystemBarUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.navigationbar.SideGestureConfigurationEx;
import com.android.systemui.navigationbar.SideGestureDetectorEx;
import com.android.systemui.navigationbar.SideGestureViewManagerEx;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.NavigationEdgeBackPlugin;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.android.wm.shell.back.BackAnimation;
import com.oplus.systemui.common.OplusSwitchCameraPreviewStartable;
import com.oplus.systemui.navigationbar.gesture.OplusInputInjector;
import com.oplus.systemui.navigationbar.gesture.manager.GestureBGThreadManager;
import com.oplus.systemui.navigationbar.gesture.subdisplay.ConfigurationOnSubDisplay;
import com.oplus.systemui.navigationbar.gesture.subdisplay.SecondaryRotationWatcher;
import com.oplus.systemui.navigationbar.observer.NavGestureProcessObserver;
import com.oplus.systemui.navigationbar.observer.OplusGameModeObserver;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.CommonUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SideGestureDetector extends SideGestureDetectorEx {
    public static final int MAX_LONG_PRESS_TIMEOUT = SystemProperties.getInt("gestures.back_timeout", 200);
    public BackAnimation mBackAnimation;
    public final AnonymousClass3 mBackCallback;
    public final float mBackSwipeProgressThreshold;
    public final AnonymousClass6 mContentObserver;
    public final Context mContext;
    public int mDeviceState;
    public boolean mDisabledForQuickstep;
    public Display mDisplay;
    public Map mDisplayBackGestureHandlers;
    public final int mDisplayId;
    public final String mDisplayIdTag;
    public final FalsingManager mFalsingManager;
    public final List mGestureBlockingActivities;
    public final ISystemGestureExclusionListener mGestureExclusionListener;
    public final Handler mGestureUIHandler;
    public boolean mIsBackGestureAllowed;
    public boolean mIsInPipMode;
    public boolean mIsOnLeftEdge;
    public final boolean mIsOnSubDisplayId;
    public final boolean mIsSmallFold;
    public final int mLongPressTimeout;
    public final Executor mMainExecutor;
    public final Handler mMainHandler;
    public final SideGestureDetector$$ExternalSyntheticLambda2 mMisTouchResetStateRunnable;
    public final SideGestureDetector$$ExternalSyntheticLambda2 mMisTouchToastDismiss;
    public final AnonymousClass2 mNavGestureProcessListener;
    public final float mNonLinearFactor;
    public final INotificationManager mNotificationManager;
    public final AnonymousClass6 mQuickNotesObserver;
    public int mRotation;
    public int mScreenHeight;
    public int mScreenWidth;
    public final SideGestureDetector$$ExternalSyntheticLambda2 mShowMisTouchToastRunnable;
    public final SideGestureConfigurationEx mSideGestureConfiguration;
    public final SideGestureHomeHandleAnimation mSideGestureHomeHandleAnimation;
    public SideGestureViewManagerEx mSideGestureViewManager;
    public final AnonymousClass1 mStateChangedListener;
    public int mStatusBarHeight;
    public OplusSwitchCameraPreviewStartable mSwitchCameraPreviewStartable;
    public long mSysUiFlags;
    public final AnonymousClass5 mTaskStackListener;
    public float mTouchSlop;
    public final Rect mPipExcludedBounds = new Rect();
    public final Rect mNavBarOverlayExcludedBounds = new Rect();
    public final Region mExcludeRegion = new Region();
    public final Region mSideBarSceneRegion = new Region();
    public final Region mSmartBarRegion = new Region();
    public final RectF mQuickNotesRegionF = new RectF();
    public final PointF mDownPoint = new PointF();
    public final Point mDisplaySize = new Point();
    public final Long mMisTouchToastTime = 2000L;
    public boolean mIsWithinInsets = false;
    public boolean mThresholdCrossed = false;
    public boolean mAllowGesture = false;
    public boolean mNavBarHidden = false;
    public boolean mAllowGestureIgnoringBarVisibility = false;
    public boolean mWmsAllowGestureIgnoringBarVisibility = false;
    public boolean mIsExitMisTouchPreventionFlag = false;
    public boolean mIsFirstGestureInGameMode = false;
    public boolean mIsExitMisTouchPrevention = false;
    public boolean mIsStylusEvent = false;
    public float mGestureDonwPointInfloat_Y = 0.0f;
    public final Handler mGestureBGHandler = GestureBGThreadManager.INSTANCE.getGestureBGHandler();
    public int mLastMotionEventAction = -1;
    public boolean mIsMisTouchNeedInjectUpEvent = false;
    public Toast mMisTouchToast = null;
    public volatile long mLastBoostRequestTime = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements DeviceStateController.StateChangedListener {
        public /* synthetic */ SideGestureDetector this$0;

        @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
        public final void onStateChanged(int i) {
            this.this$0.mDeviceState = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements IObserverListener {
        public /* synthetic */ SideGestureDetector this$0;

        @Override // com.oplusos.systemui.common.observer.IObserverListener
        public final void onChange(boolean z) {
            LogUtil.i(LogUtil.TAG_NAVBAR, "NoBackGesture", "receive mNavGestureProcessListener + value = " + NavGestureProcessObserver.Companion.getInstance().getNavGestureProgressState());
            Handler handler = this.this$0.mGestureUIHandler;
            SideGestureDetector$$ExternalSyntheticLambda2 sideGestureDetector$$ExternalSyntheticLambda2 = new SideGestureDetector$$ExternalSyntheticLambda2(6);
            sideGestureDetector$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(sideGestureDetector$$ExternalSyntheticLambda2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 implements NavigationEdgeBackPlugin.BackCallback {
        public /* synthetic */ SideGestureDetector this$0;

        @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin.BackCallback
        public final void cancelBack() {
            BackAnimation backAnimation = this.this$0.mBackAnimation;
            if (backAnimation != null) {
                backAnimation.setTriggerBack(false);
            }
        }

        @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin.BackCallback
        public void setTriggerBack(boolean z) {
            BackAnimation backAnimation = this.this$0.mBackAnimation;
            if (backAnimation != null) {
                backAnimation.setTriggerBack(z);
            }
        }

        @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin.BackCallback
        public final void triggerBack() {
            SideGestureDetector sideGestureDetector = this.this$0;
            String str = sideGestureDetector.mDisplayIdTag;
            sideGestureDetector.mFalsingManager.isFalseTouch(16);
            if (sideGestureDetector.mIsOnSubDisplayId) {
                LocalBroadcastManager.getInstance(sideGestureDetector.mContext).sendBroadcast(new Intent("app.intent.action.ACTION_SECONDHOME_BACK"));
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NAVBAR, "SideGestureDetector", " sendBroadcast ACTION_SECONDHOME_BACK ");
                }
            }
            if (sideGestureDetector.mBackAnimation != null) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, ", BackAnimation Triggered back: down= displayId = ");
                sbM16m.append(sideGestureDetector.mContext.getDisplayId());
                LogUtil.i(LogUtil.TAG_NAVBAR, "NoBackGesture", sbM16m.toString());
                sideGestureDetector.mBackAnimation.setTriggerBack(true);
                return;
            }
            LogUtil.i(LogUtil.TAG_NAVBAR, "NoBackGesture", str + "  Triggered back: down=" + SideGestureDetector.m10279$$Nest$msendEvent(sideGestureDetector, 0) + ", up=" + SideGestureDetector.m10279$$Nest$msendEvent(sideGestureDetector, 1) + " displayId = " + sideGestureDetector.mContext.getDisplayId());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector$4, reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass4 extends ISystemGestureExclusionListener.Stub {
        public AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSystemGestureExclusionChanged$0(Region region, Region region2) {
            SideGestureDetector.this.mExcludeRegion.set(region);
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "NoBackGesture", "onSystemGestureExclusionChanged:  excludeRegion=" + SideGestureDetector.this.mExcludeRegion + " unrestrictedOrNull=" + region2);
            }
        }

        public void onSystemGestureExclusionChanged(int i, Region region, Region region2) {
            SideGestureDetector sideGestureDetector = SideGestureDetector.this;
            if (i == sideGestureDetector.mDisplayId) {
                SideGestureDetector$4$$ExternalSyntheticLambda0 sideGestureDetector$4$$ExternalSyntheticLambda0 = new SideGestureDetector$4$$ExternalSyntheticLambda0();
                sideGestureDetector$4$$ExternalSyntheticLambda0.f$0 = this;
                sideGestureDetector$4$$ExternalSyntheticLambda0.f$1 = region;
                sideGestureDetector$4$$ExternalSyntheticLambda0.f$2 = region2;
                VarHandle.storeStoreFence();
                Handler handler = sideGestureDetector.mGestureUIHandler;
                if (handler != null) {
                    handler.post(sideGestureDetector$4$$ExternalSyntheticLambda0);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector$5, reason: invalid class name */
    public final class AnonymousClass5 implements TaskStackChangeListener {
        public /* synthetic */ SideGestureDetector this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onActivityPinned() {
            this.this$0.mIsInPipMode = true;
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onActivityUnpinned() {
            this.this$0.mIsInPipMode = false;
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskCreated(int i, ComponentName componentName) {
            if (componentName != null) {
                componentName.getPackageName();
            }
        }

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskStackChanged() {
        }
    }

    public static void $r8$lambda$X1DEpjyg7Ps_LfFdASyP9LjyyKA(SideGestureDetector sideGestureDetector) {
        SideGestureDetector$$ExternalSyntheticLambda2 sideGestureDetector$$ExternalSyntheticLambda2 = sideGestureDetector.mMisTouchToastDismiss;
        Handler handler = sideGestureDetector.mGestureBGHandler;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "SideGestureDetector", "show misTouch toast");
        }
        handler.removeCallbacks(sideGestureDetector$$ExternalSyntheticLambda2);
        Toast toast = sideGestureDetector.mMisTouchToast;
        if (toast != null) {
            toast.cancel();
            sideGestureDetector.mMisTouchToast = null;
        }
        sideGestureDetector.setToastRateLimitingEnabled(false);
        Context context = sideGestureDetector.mContext;
        Toast toastMakeText = Toast.makeText(context, context.getString(R.string.side_gesture_mistouch_prevention_tip), 0);
        sideGestureDetector.mMisTouchToast = toastMakeText;
        toastMakeText.show();
        handler.postDelayed(sideGestureDetector$$ExternalSyntheticLambda2, sideGestureDetector.mMisTouchToastTime.longValue());
    }

    public static void $r8$lambda$amvcDnjWy2zYLg4ZSWHWWPVzOWg(SideGestureDetector sideGestureDetector) {
        Toast toast = sideGestureDetector.mMisTouchToast;
        if (toast != null) {
            toast.cancel();
            sideGestureDetector.mMisTouchToast = null;
        }
        sideGestureDetector.setToastRateLimitingEnabled(true);
    }

    /* renamed from: -$$Nest$msendEvent, reason: not valid java name */
    public static boolean m10279$$Nest$msendEvent(SideGestureDetector sideGestureDetector, int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, i, 4, 0, 0, -1, 0, 72, 257);
        if (sideGestureDetector.mContext.getDisplay().getDisplayId() >= 10000) {
            keyEvent.setDisplayId(sideGestureDetector.mDisplayId);
        } else {
            keyEvent.setDisplayId(sideGestureDetector.mContext.getDisplay().getDisplayId());
        }
        return InputManagerGlobal.getInstance().injectInputEvent(keyEvent, 0);
    }

    /* JADX WARN: Type inference failed for: r6v13, types: [com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector$6] */
    /* JADX WARN: Type inference failed for: r6v14, types: [com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector$6] */
    public SideGestureDetector(Context context, Display display, List list, Executor executor, FalsingManager falsingManager, Handler handler, SideGestureConfigurationEx sideGestureConfigurationEx) throws Resources.NotFoundException {
        final int i = 0;
        this.mDisplayIdTag = "display_id_";
        this.mIsOnSubDisplayId = false;
        SideGestureDetector$$ExternalSyntheticLambda2 sideGestureDetector$$ExternalSyntheticLambda2 = new SideGestureDetector$$ExternalSyntheticLambda2(2);
        sideGestureDetector$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMisTouchToastDismiss = sideGestureDetector$$ExternalSyntheticLambda2;
        SideGestureDetector$$ExternalSyntheticLambda2 sideGestureDetector$$ExternalSyntheticLambda22 = new SideGestureDetector$$ExternalSyntheticLambda2(3);
        sideGestureDetector$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMisTouchResetStateRunnable = sideGestureDetector$$ExternalSyntheticLambda22;
        SideGestureDetector$$ExternalSyntheticLambda2 sideGestureDetector$$ExternalSyntheticLambda23 = new SideGestureDetector$$ExternalSyntheticLambda2(4);
        sideGestureDetector$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        this.mShowMisTouchToastRunnable = sideGestureDetector$$ExternalSyntheticLambda23;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateChangedListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNavGestureProcessListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBackCallback = anonymousClass3;
        this.mGestureExclusionListener = new AnonymousClass4();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskStackListener = anonymousClass5;
        this.mContext = context;
        this.mDisplay = display;
        int displayId = context.getDisplayId();
        this.mDisplayId = displayId;
        this.mGestureUIHandler = handler;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mGestureBlockingActivities = list;
        this.mMainExecutor = executor;
        this.mFalsingManager = falsingManager;
        this.mDisplayIdTag = ListPopupWindow$$ExternalSyntheticOutline0.m(displayId, "display_id_");
        this.mLongPressTimeout = Math.min(MAX_LONG_PRESS_TIMEOUT, ViewConfiguration.getLongPressTimeout());
        this.mSideGestureConfiguration = sideGestureConfigurationEx;
        FeatureOption.INSTANCE.getClass();
        final int i2 = 1;
        this.mIsSmallFold = FeatureOption.isFoldDevice() && FeatureOption.isFoldRemapDisabled();
        this.mDeviceState = DeviceStateController.getInstance().getState();
        SideGestureHomeHandleAnimation sideGestureHomeHandleAnimation = new SideGestureHomeHandleAnimation();
        sideGestureHomeHandleAnimation.mDisplaySize = new Point();
        sideGestureHomeHandleAnimation.mSideGestureConfiguration = sideGestureConfigurationEx;
        VarHandle.storeStoreFence();
        this.mSideGestureHomeHandleAnimation = sideGestureHomeHandleAnimation;
        ConfigurationOnSubDisplay.Companion.getInstance(context).getClass();
        boolean zIsSubDisplayId = ConfigurationOnSubDisplay.isSubDisplayId(displayId);
        this.mIsOnSubDisplayId = zIsSubDisplayId;
        if (zIsSubDisplayId) {
            this.mRotation = SecondaryRotationWatcher.Companion.getSecondaryRotation();
        } else {
            this.mRotation = this.mDisplay.getRotation();
        }
        context.getResources().getDimension(R.dimen.navigation_edge_action_drag_threshold);
        this.mBackSwipeProgressThreshold = context.getResources().getDimension(R.dimen.navigation_edge_action_progress_threshold);
        Resources resources = context.getResources();
        TypedValue typedValue = new TypedValue();
        resources.getValue(R.dimen.back_progress_non_linear_factor, typedValue, true);
        this.mNonLinearFactor = typedValue.getFloat();
        this.mNotificationManager = INotificationManager.Stub.asInterface(ServiceManager.getService("notification"));
        this.mContentObserver = new ContentObserver(this, context.getMainThreadHandler()) { // from class: com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector.6
            public final /* synthetic */ SideGestureDetector this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i) {
                    case 0:
                        this.this$0.updateSideBarSceneRegion();
                        break;
                    default:
                        this.this$0.updateQuickNotesRegion();
                        break;
                }
            }
        };
        this.mQuickNotesObserver = new ContentObserver(this, context.getMainThreadHandler()) { // from class: com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector.6
            public final /* synthetic */ SideGestureDetector this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i2) {
                    case 0:
                        this.this$0.updateSideBarSceneRegion();
                        break;
                    default:
                        this.this$0.updateQuickNotesRegion();
                        break;
                }
            }
        };
    }

    private boolean getNavBarHiddenStatus() {
        return this.mNavBarHidden;
    }

    private int getSide() {
        return !this.mIsOnLeftEdge ? 1 : 0;
    }

    private OplusSwitchCameraPreviewStartable getSwitchCameraPreviewStartable() {
        if (this.mSwitchCameraPreviewStartable == null) {
            this.mSwitchCameraPreviewStartable = (OplusSwitchCameraPreviewStartable) DependencyEx.sDependency.getDependency(OplusSwitchCameraPreviewStartable.class);
        }
        return this.mSwitchCameraPreviewStartable;
    }

    private void setToastRateLimitingEnabled(boolean z) {
        SideGestureDetector$$ExternalSyntheticLambda0 sideGestureDetector$$ExternalSyntheticLambda0 = new SideGestureDetector$$ExternalSyntheticLambda0();
        sideGestureDetector$$ExternalSyntheticLambda0.f$0 = this;
        sideGestureDetector$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        this.mGestureBGHandler.post(sideGestureDetector$$ExternalSyntheticLambda0);
    }

    public final void cancelGesture(MotionEvent motionEvent, Boolean bool, Boolean bool2) {
        this.mAllowGesture = false;
        if (!bool.booleanValue()) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            try {
                motionEventObtain.setAction(3);
                this.mBackCallback.cancelBack();
                if (bool2.booleanValue()) {
                    EventInterceptInjectHelper eventInterceptInjectHelper = (EventInterceptInjectHelper) EventInterceptInjectHelper.INSTANCE.get();
                    if (!eventInterceptInjectHelper.thresholdCrossed) {
                        eventInterceptInjectHelper.injectAllEvent();
                    }
                }
                ((EventInterceptInjectHelper) EventInterceptInjectHelper.INSTANCE.get()).resetGestureDownState();
                dispatchToBackAnimation(motionEventObtain);
                motionEventObtain.recycle();
            } catch (Throwable th) {
                motionEventObtain.recycle();
                throw th;
            }
        }
        OplusSysUiSchedMgr.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.EDGE_SWIPE_BACK_UI);
        OplusSysUiSchedMgr.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.EDGE_SWIPE_BACK_EXIT);
        resetGestureState();
    }

    public final void dispatchToBackAnimation(MotionEvent motionEvent) {
        BackAnimation backAnimation = this.mBackAnimation;
        if (backAnimation != null) {
            backAnimation.onBackMotion(motionEvent.getX(), motionEvent.getY(), motionEvent.getActionMasked(), !this.mIsOnLeftEdge ? 1 : 0, motionEvent.getDisplayId());
        }
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void dump(PrintWriter printWriter) {
        printWriter.println("SideGestureDetector:");
        printWriter.println("  mGestureBlockingActivityRunning=false");
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mAllowGesture="), this.mAllowGesture, printWriter, "  mExcludeRegion=");
        sbM.append(CommonUtils.safeRegionToString(this.mExcludeRegion));
        printWriter.println(sbM.toString());
        printWriter.println("  mSideBarSceneRegion=" + CommonUtils.safeRegionToString(this.mSideBarSceneRegion));
        printWriter.println("  mSmartBarRegion=" + CommonUtils.safeRegionToString(this.mSmartBarRegion));
        printWriter.println("  mPipExcludedBounds=" + this.mPipExcludedBounds);
        ((EventInterceptInjectHelper) EventInterceptInjectHelper.INSTANCE.get()).dump(printWriter);
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public ISystemGestureExclusionListener getGestureExclusionListener() {
        return this.mGestureExclusionListener;
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public TaskStackChangeListener getTaskStackListener() {
        return this.mTaskStackListener;
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void onConfigChanged(int i) {
        resetGestureState();
        this.mRotation = i;
        StringBuilder sb = new StringBuilder();
        sb.append(this.mDisplayIdTag);
        sb.append("  onConfigChanged mRotation = ");
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mRotation, LogUtil.TAG_NAVBAR, "NoBackGesture", sb);
        this.mSideGestureConfiguration.updateSideGestureAreaWidth();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x056a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0809 A[PHI: r16
  0x0809: PHI (r16v3 boolean) = (r16v2 boolean), (r16v2 boolean), (r16v5 boolean), (r16v5 boolean) binds: [B:349:0x083e, B:351:0x0844, B:335:0x0801, B:337:0x0807] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMotionEventImpl(android.view.MotionEvent r21, java.util.Map r22) {
        /*
            Method dump skipped, instructions count: 2556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.gesture.sidegesture.SideGestureDetector.onMotionEventImpl(android.view.MotionEvent, java.util.Map):void");
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void registerDeviceStateListener() {
        DeviceStateController.getInstance().addCallback(this.mStateChangedListener);
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void registerGestureProgressListener() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "NoBackGesture", " == registerGestureProgressListener");
        }
        NavGestureProcessObserver.Companion.getInstance().addListener(this.mNavGestureProcessListener);
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void registerQuickNotesRegion() {
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("writting_pen_gesture_area"), false, this.mQuickNotesObserver, -1);
        updateQuickNotesRegion();
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void registerSmartSideBarRegion() {
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("sidebar_scene_region"), false, this.mContentObserver, -1);
        updateSideBarSceneRegion();
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void resetEventInterceptInjectState() {
        ((EventInterceptInjectHelper) EventInterceptInjectHelper.INSTANCE.get()).resetState();
    }

    public final void resetGestureState() {
        this.mSideGestureConfiguration.resetGestureRemoteData();
        this.mBackCallback.setTriggerBack(false);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "SideGestureDetector", "SideGestureDetector : resetGestureState ");
        }
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public void setBackAnimation(BackAnimation backAnimation) {
        this.mBackAnimation = backAnimation;
    }

    public void setDisabledForQuickstep(boolean z) {
        this.mDisabledForQuickstep = z;
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public void setHomeButton(View view) {
        this.mSideGestureHomeHandleAnimation.setHomeButton(view);
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public void setIsBackGestureAllowed(boolean z) {
        this.mIsBackGestureAllowed = z;
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public void setPipStashExclusionBounds(Rect rect) {
        this.mPipExcludedBounds.set(rect);
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public void setSideGestureViewManager(SideGestureViewManagerEx sideGestureViewManagerEx) {
        this.mSideGestureViewManager = sideGestureViewManagerEx;
    }

    public final boolean shouldInjectImmediate() {
        return !shouldRespondToGesture() && this.mIsFirstGestureInGameMode && NavBarUtils.isGestureSideMode() && !this.mIsOnSubDisplayId;
    }

    public final boolean shouldRespondToGesture() {
        return !getNavBarHiddenStatus() || this.mAllowGestureIgnoringBarVisibility || this.mIsExitMisTouchPreventionFlag || this.mWmsAllowGestureIgnoringBarVisibility;
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void unRegisterDeviceStateListener() {
        DeviceStateController.getInstance().removeCallback(this.mStateChangedListener);
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void unRegisterGestureProgressListener() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "NoBackGesture", " == unRegisterGestureProgressListener");
        }
        NavGestureProcessObserver.Companion.getInstance().removeListener(this.mNavGestureProcessListener);
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void unregisterQuickNotesRegion() {
        this.mContext.getContentResolver().unregisterContentObserver(this.mQuickNotesObserver);
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void unregisterSmartSideBarRegion() {
        this.mContext.getContentResolver().unregisterContentObserver(this.mContentObserver);
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void updateDisplaySize(int i) {
        this.mDisplay = this.mContext.getDisplay();
        SideGestureConfigurationEx sideGestureConfigurationEx = this.mSideGestureConfiguration;
        this.mScreenWidth = sideGestureConfigurationEx.getScreenWidth(i);
        int screenHeight = sideGestureConfigurationEx.getScreenHeight(i);
        this.mScreenHeight = screenHeight;
        this.mRotation = i;
        this.mDisplaySize.set(this.mScreenWidth, screenHeight);
        int i2 = 0;
        this.mStatusBarHeight = this.mIsOnSubDisplayId ? 0 : SystemBarUtils.getStatusBarHeight(this.mContext);
        SideGestureDetector$$ExternalSyntheticLambda1 sideGestureDetector$$ExternalSyntheticLambda1 = new SideGestureDetector$$ExternalSyntheticLambda1();
        sideGestureDetector$$ExternalSyntheticLambda1.f$0 = this;
        sideGestureDetector$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        Handler handler = this.mGestureUIHandler;
        if (handler != null) {
            handler.post(sideGestureDetector$$ExternalSyntheticLambda1);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.mDisplayIdTag);
        sb.append(" SideGesture Update display size: mDisplaySize = ");
        sb.append(this.mDisplaySize);
        sb.append(", rotation=");
        sb.append(i);
        sb.append(" mStatusBarHeight=");
        sb.append(this.mStatusBarHeight);
        sb.append(",mScreenWidth = ");
        sb.append(this.mScreenWidth);
        sb.append(",mScreenHeight = ");
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mScreenHeight, LogUtil.TAG_NAVBAR, "NoBackGesture", sb);
        if (this.mDisplayId == 0) {
            OplusInputInjector oplusInputInjector = OplusInputInjector.getInstance();
            int i3 = this.mScreenWidth;
            int i4 = this.mScreenHeight;
            oplusInputInjector.getClass();
            oplusInputInjector.mScreenRegion.set(0.0f, 0.0f, i3, i4);
        }
        SideGestureDetector$$ExternalSyntheticLambda2 sideGestureDetector$$ExternalSyntheticLambda2 = new SideGestureDetector$$ExternalSyntheticLambda2(i2);
        sideGestureDetector$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        if (handler != null) {
            handler.post(sideGestureDetector$$ExternalSyntheticLambda2);
        }
        Point point = this.mDisplaySize;
        this.mSideGestureHomeHandleAnimation.mDisplaySize.set(point.x, point.y);
        if (this.mBackAnimation == null) {
            return;
        }
        float f = this.mDisplaySize.x;
        this.mBackAnimation.setSwipeThresholds(Math.min(f, this.mBackSwipeProgressThreshold), f, this.mNonLinearFactor);
    }

    public final void updateGestureAndNavBarStates() {
        boolean zIsAllowBackGestureIgnoringBarVisibility;
        long j = this.mSysUiFlags;
        this.mNavBarHidden = ((2 & j) == 0 || this.mIsOnSubDisplayId) ? false : true;
        this.mAllowGestureIgnoringBarVisibility = ((131072 & j) == 0 && (j & 4398046511104L) == 0) ? false : true;
        try {
            zIsAllowBackGestureIgnoringBarVisibility = OplusWindowManager.getInstance().isAllowBackGestureIgnoringBarVisibility();
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_NAVBAR, "SideGestureDetector", "isAllowBackGestureIgnoringBarVisibility e = " + e.getMessage());
            zIsAllowBackGestureIgnoringBarVisibility = false;
        }
        this.mWmsAllowGestureIgnoringBarVisibility = zIsAllowBackGestureIgnoringBarVisibility;
        boolean z = this.mIsExitMisTouchPrevention;
        this.mIsExitMisTouchPreventionFlag = z;
        this.mIsFirstGestureInGameMode = OplusGameModeObserver.INSTANCE.isInGameMode && !z;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("updateGestureAndNavBarStates， mNavBarHidden : ");
            sb.append(this.mNavBarHidden);
            sb.append(", mAllowGestureIgnoringBarVisibility: ");
            sb.append(this.mAllowGestureIgnoringBarVisibility);
            sb.append(", mWmsAllowGestureIgnoringBarVisibility: ");
            sb.append(this.mWmsAllowGestureIgnoringBarVisibility);
            sb.append(", mIsExitMisTouchPreventionFlag : ");
            sb.append(this.mIsExitMisTouchPreventionFlag);
            sb.append(", mIsFirstGestureInGameMode : ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_NAVBAR, "SideGestureDetector", sb, this.mIsFirstGestureInGameMode);
        }
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void updateNavigationBarOverlayExcludeRegion(Rect rect) {
        this.mNavBarOverlayExcludedBounds.set(rect);
    }

    public final void updateQuickNotesRegion() {
        String stringForUser = Settings.Secure.getStringForUser(this.mContext.getContentResolver(), "writting_pen_gesture_area", -2);
        boolean normalDebug = LogUtil.getNormalDebug();
        String str = this.mDisplayIdTag;
        if (normalDebug) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "NoBackGesture", str + " quickNotes regionStr = " + stringForUser);
        }
        if (stringForUser == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "NoBackGesture", "regionString = null");
                return;
            }
            return;
        }
        if (stringForUser.split(" ").length != 4) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "NoBackGesture", str + " parts length != 4");
                return;
            }
            return;
        }
        try {
            this.mQuickNotesRegionF.set(Integer.parseInt(r0[0]), Integer.parseInt(r0[1]), Integer.parseInt(r0[2]), Integer.parseInt(r0[3]));
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "NoBackGesture", str + " mQuickNotesRegionF = " + this.mQuickNotesRegionF);
            }
        } catch (NumberFormatException unused) {
            LogUtil.e(LogUtil.TAG_NAVBAR, "NoBackGesture", "Failed to parse integers");
        }
    }

    public final void updateSideBarSceneRegion() {
        String stringForUser = Settings.Secure.getStringForUser(this.mContext.getContentResolver(), "sidebar_scene_region", -2);
        if (LogUtil.getNormalDebug()) {
            FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("regionString = ", stringForUser, LogUtil.TAG_NAVBAR, "NoBackGesture");
        }
        if (stringForUser != null) {
            String[] strArrSplit = stringForUser.split(" ");
            if (strArrSplit.length != 4) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NAVBAR, "NoBackGesture", "parts length != 4");
                    return;
                }
                return;
            } else {
                try {
                    this.mSideBarSceneRegion.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NAVBAR, "NoBackGesture", "mSideBarSceneRegion = " + this.mSideBarSceneRegion);
                    }
                } catch (NumberFormatException unused) {
                    LogUtil.e(LogUtil.TAG_NAVBAR, "NoBackGesture", "Failed to parse integers");
                }
            }
        } else {
            LogUtil.e(LogUtil.TAG_NAVBAR, "NoBackGesture", "regionString = null");
        }
        if (this.mSideGestureConfiguration != null) {
            SideGestureDetector$$ExternalSyntheticLambda2 sideGestureDetector$$ExternalSyntheticLambda2 = new SideGestureDetector$$ExternalSyntheticLambda2(5);
            sideGestureDetector$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            Handler handler = this.mGestureUIHandler;
            if (handler != null) {
                handler.post(sideGestureDetector$$ExternalSyntheticLambda2);
            }
        }
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void updateSysUiFlags(long j) {
        this.mSysUiFlags = j;
    }

    @Override // com.android.systemui.navigationbar.SideGestureDetectorEx
    public final void updateTouchSlop(float f) {
        this.mTouchSlop = f;
    }
}
