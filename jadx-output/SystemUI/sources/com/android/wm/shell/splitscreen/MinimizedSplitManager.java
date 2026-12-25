package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.IWindow;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.RemoteAnimationAdapter;
import android.view.RemoteAnimationDefinition;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceSession;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import android.window.InputTransferToken;
import android.window.RemoteTransition;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellAnimThread;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SurfaceUtils;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.common.split.SplitScreenConstants;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.splitscreen.SplitControlBarManager;
import com.android.wm.shell.splitscreen.animation.AnimationAdapter;
import com.android.wm.shell.splitscreen.animation.AnimationRunner;
import com.android.wm.shell.splitscreen.animation.ChangeAnimationSpec;
import com.android.wm.shell.splitscreen.animation.CustomAnimationSpec;
import com.android.wm.shell.splitscreen.animation.RectAnimationSpec;
import com.android.wm.shell.splitscreen.animation.SurfaceAnimator;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.splitscreen.DividerConstant;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.splitscreen.SplitScreenDragIconPanel;
import com.oplus.splitscreen.SplitScreenStateChangedDispatcher;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.SplitToggleHelper$$ExternalSyntheticLambda1;
import com.oplus.splitscreen.observer.DisplayFoldObserver;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.SplitScreenUtils;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class MinimizedSplitManager {
    private static final int DEFAULT_SPLIT_MINI_DURATION = 417;
    private static final int DEFAULT_SPLIT_MINI_TOAST_DURATION = 2000;
    private static final int DEFAULT_SPLIT_NORMAL_DURATION = 383;
    private static final int DEFAULT_TRANSITION_ANIMATION_DURATION = 336;
    public static int MINIMIZED_VISIBLE_SIZE = 180;
    private static final int MSG_ENTER_MINIMIED_TOAST = 1;
    public static final float SPLIT_STASH_LEASH_TARGET_SCALE = 1.0f;
    public static final float SPLIT_STASH_LEASH_TARGET_SCALE_LARGE = 0.8f;
    private static final String TAG = "MinimizedSplitManager";
    private float landscapeMiniVisiableSizeDp;
    private RemoteAnimationDefinition mActiveRemoteAnimations;
    private final Context mContext;
    private final int mCornerRadius;
    private NormalSplitDecorManager mFirstFinishNormalSplitDecorManager;
    private Handler mHandler;
    private boolean mHasLargeScreenFeature;
    private InputInterceptor mInputInterceptor;
    private final ShellExecutor mMainExecutor;
    private final StageTaskListener mMainStage;
    private RemoteAnimationDefinition mMinimizedRemoteAnimations;
    private long mNormalAnimStartTime;
    private RemoteAnimationDefinition mNormalRemoteAnimations;
    private final Runnable mReleaseNormalSplitDecor;
    private final StageTaskListener mSideStage;
    private final Supplier<SplitLayout> mSplitLayoutSupplier;
    private final StageCoordinator mStageCoordinator;
    private SurfaceControl mStashRootLeash;
    private StageTaskListener mStashStage;
    private final SurfaceSession mSurfaceSession;
    private final SyncTransactionQueue mSyncQueue;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TransactionPool mTransactionPool;
    private float portraitMiniVisiableSizeDp;
    private final Rect mStashBounds = new Rect();
    private float mStashLeashScale = 1.0f;
    private boolean isInMinimizedSplit = false;
    private String mPkgInMinimized = null;
    private boolean mHasTouchActionDown = false;
    private float mTouchDownX = 0.0f;
    private float mTouchDownY = 0.0f;
    private final String SYSTEM_DIALOG_REASON_HOME_KEY = SystemDialogReceiver.REASON_HOME_KEY;
    public boolean isInBackKeyExitAnim = false;
    private boolean mIsDropAnimalRun = false;
    private boolean mSideStageIsHiddenTemporary = false;
    private int mRootTaskOriginLayer = -1;
    private boolean mIsEnteringMinimized = false;
    private boolean mNeedToRestoreSideStageAlpha = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class InputInterceptor extends WindowlessWindowManager {
        private static final String WINDOW_NAME = "InputInterceptorLayer";
        private WindowManager.LayoutParams lp;
        private SurfaceControl mLeash;
        private View mRootLayout;
        private SurfaceControlViewHost mViewHost;

        public InputInterceptor(Context context, Configuration configuration, SurfaceControl surfaceControl, Rect rect, View.OnTouchListener onTouchListener) {
            super(configuration, surfaceControl, (InputTransferToken) null);
            init(context, rect, onTouchListener);
        }

        private void init(Context context, Rect rect, View.OnTouchListener onTouchListener) {
            if (this.mLeash == null && this.mViewHost == null) {
                Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2038, null);
                this.mViewHost = new SurfaceControlViewHost(contextCreateWindowContext, contextCreateWindowContext.getDisplay(), this, "MinimizedSplitInputInterceptor");
                View view = new View(contextCreateWindowContext);
                view.setOnTouchListener(onTouchListener);
                this.mRootLayout = view;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2038, 40, -3);
                this.lp = layoutParams;
                layoutParams.width = rect.width();
                this.lp.height = rect.height();
                this.lp.token = new Binder();
                this.lp.setTitle(WINDOW_NAME);
                WindowManager.LayoutParams layoutParams2 = this.lp;
                layoutParams2.privateFlags |= 536870976;
                this.mViewHost.setView(view, layoutParams2);
                this.mLeash = getSurfaceControl(this.mViewHost.getWindowToken());
            }
        }

        public void disableInputIntercept() {
            View view = this.mRootLayout;
            if (view != null) {
                view.setEnabled(false);
            }
        }

        public SurfaceControl getLeash() {
            return this.mLeash;
        }

        public void relayoutViewSize(Rect rect) {
            this.lp.width = rect.width();
            this.lp.height = rect.height();
            this.mViewHost.relayout(this.lp);
        }

        public void release() {
            SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
            if (surfaceControlViewHost != null) {
                surfaceControlViewHost.release();
                this.mViewHost = null;
            }
            this.mLeash = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class NormalSplitDecorManager extends WindowlessWindowManager {
        private static final long BACKGROUND_FADE_OUT_DURATION = 250;
        private static final String BG_LAYER_NAME = "NormalSplitDecorManager#BG";
        private static final long ICON_FADE_OUT_DURATION = 170;
        private static final String LAYER_NAME = "NormalSplitDecorManager";
        private SurfaceControl sBackgroundLeash;
        private final Context sContext;
        private SurfaceControl sIconLeash;
        private int sIconSize;
        private ImageView sIconView;
        private final ShellExecutor sMainExecutor;
        private final SurfaceControl sRootLeash;
        private final SurfaceSession sSurfaceSession;
        private final TransactionPool sTransactionPool;
        private SurfaceControlViewHost sViewHost;

        public NormalSplitDecorManager(Configuration configuration, Context context, SurfaceControl surfaceControl, TransactionPool transactionPool, SurfaceSession surfaceSession, ShellExecutor shellExecutor) {
            super(configuration, (SurfaceControl) null, (InputTransferToken) null);
            this.sContext = context;
            this.sRootLeash = surfaceControl;
            this.sTransactionPool = transactionPool;
            this.sSurfaceSession = surfaceSession;
            this.sMainExecutor = shellExecutor;
        }

        private Drawable getApplicationIcon(Context context, ActivityManager.RunningTaskInfo runningTaskInfo) {
            if (runningTaskInfo == null || runningTaskInfo.topActivityInfo == null) {
                return null;
            }
            return context.getPackageManager().getApplicationIcon(runningTaskInfo.topActivityInfo.applicationInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNormalSplitFinish$0(SurfaceControl.Transaction transaction, ValueAnimator valueAnimator) {
            SurfaceControl surfaceControl = this.sBackgroundLeash;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                return;
            }
            transaction.setAlpha(this.sBackgroundLeash, 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue()).apply();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNormalSplitFinish$1(SurfaceControl.Transaction transaction, ValueAnimator valueAnimator) {
            SurfaceControl surfaceControl = this.sIconLeash;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                return;
            }
            transaction.setAlpha(this.sIconLeash, 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$release$2() {
            ImageView imageView = this.sIconView;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.sIconView.setImageDrawable(null);
                this.sIconView = null;
            }
            SurfaceControlViewHost surfaceControlViewHost = this.sViewHost;
            if (surfaceControlViewHost != null) {
                surfaceControlViewHost.release();
                this.sViewHost = null;
            }
        }

        public void createMaskLeash(Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo) {
            Context context = this.sContext;
            Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2038, null);
            this.sViewHost = new SurfaceControlViewHost(contextCreateWindowContext, contextCreateWindowContext.getDisplay(), this, "NormalSplitDecorManager#createMask");
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(contextCreateWindowContext).inflate(R.layout.oplus_split_decor, (ViewGroup) null);
            ImageView imageView = (ImageView) frameLayout.findViewById(R.id.split_resizing_icon);
            this.sIconView = imageView;
            imageView.setImageDrawable(getApplicationIcon(contextCreateWindowContext, runningTaskInfo));
            this.sIconView.setVisibility(0);
            this.sIconSize = contextCreateWindowContext.getResources().getDimensionPixelSize(R.dimen.split_icon_size);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2038, 24, -3);
            int i = this.sIconSize;
            layoutParams.width = i;
            layoutParams.height = i;
            layoutParams.token = new Binder();
            layoutParams.setTitle(LAYER_NAME);
            layoutParams.privateFlags |= 536870976;
            this.sViewHost.setView(frameLayout, layoutParams);
            this.sBackgroundLeash = SurfaceUtils.makeColorLayer(this.sRootLeash, BG_LAYER_NAME);
            SurfaceControl.Transaction transactionAcquire = this.sTransactionPool.acquire();
            transactionAcquire.setLayer(this.sIconLeash, Integer.MAX_VALUE).setAlpha(this.sIconLeash, 1.0f).setVisibility(this.sIconLeash, true);
            transactionAcquire.setColor(this.sBackgroundLeash, Color.valueOf(contextCreateWindowContext.getColor(R.color.split_enter_normal_dim_color)).getComponents()).setLayer(this.sBackgroundLeash, SplitLayout.RESTING_DIM_LAYER).setAlpha(this.sBackgroundLeash, 1.0f).setVisibility(this.sBackgroundLeash, true);
            transactionAcquire.apply();
            this.sTransactionPool.release(transactionAcquire);
        }

        public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(new SurfaceSession()).setContainerLayer().setName(LAYER_NAME).setHidden(true).setParent(this.sRootLeash).setCallsite("NormalSplitDecorManager#attachToParentSurface").build();
            this.sIconLeash = surfaceControlBuild;
            return surfaceControlBuild;
        }

        public void onAnimationUpdate(Rect rect) {
            SurfaceControl surfaceControl;
            if (rect == null || (surfaceControl = this.sIconLeash) == null || !surfaceControl.isValid()) {
                return;
            }
            SurfaceControl.Transaction transactionAcquire = this.sTransactionPool.acquire();
            transactionAcquire.setPosition(this.sIconLeash, (rect.width() / 2.0f) - (this.sIconSize / 2.0f), (rect.height() / 2.0f) - (this.sIconSize / 2.0f)).apply();
            this.sTransactionPool.release(transactionAcquire);
        }

        public void onNormalSplitFinish() {
            final SurfaceControl.Transaction transactionAcquire = this.sTransactionPool.acquire();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(new COUIEaseInterpolator());
            valueAnimatorOfFloat.setDuration(250L);
            MinimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda1 minimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda1 = new MinimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda1(0);
            minimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda1.f$0 = this;
            minimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda1.f$1 = transactionAcquire;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(minimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda1);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setInterpolator(new COUIEaseInterpolator());
            valueAnimatorOfFloat2.setDuration(ICON_FADE_OUT_DURATION);
            MinimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda1 minimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda12 = new MinimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda1(1);
            minimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda12.f$0 = this;
            minimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda12.f$1 = transactionAcquire;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(minimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda12);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.NormalSplitDecorManager.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    NormalSplitDecorManager.this.sTransactionPool.release(transactionAcquire);
                    NormalSplitDecorManager.this.release();
                }
            });
            animatorSet.start();
        }

        public void release() {
            ShellExecutor shellExecutor = this.sMainExecutor;
            MinimizedSplitManager$$ExternalSyntheticLambda2 minimizedSplitManager$$ExternalSyntheticLambda2 = new MinimizedSplitManager$$ExternalSyntheticLambda2(3);
            minimizedSplitManager$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(minimizedSplitManager$$ExternalSyntheticLambda2);
            SurfaceControl.Transaction transactionAcquire = this.sTransactionPool.acquire();
            SurfaceControl surfaceControl = this.sIconLeash;
            if (surfaceControl != null && surfaceControl.isValid()) {
                transactionAcquire.remove(this.sIconLeash);
                this.sIconLeash = null;
            }
            SurfaceControl surfaceControl2 = this.sBackgroundLeash;
            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                transactionAcquire.remove(this.sBackgroundLeash);
                this.sBackgroundLeash = null;
            }
            transactionAcquire.apply();
            this.sTransactionPool.release(transactionAcquire);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class StashSurfaceAnimatable extends SurfaceAnimatable {
        private final Point mSurfacePosition;
        private final float mTargetSurfaceScale;

        public StashSurfaceAnimatable(MinimizedSplitManager minimizedSplitManager, SurfaceControl surfaceControl, Point point, float f) {
            super(surfaceControl);
            this.mSurfacePosition = point;
            this.mTargetSurfaceScale = f;
        }

        @Override // com.android.wm.shell.splitscreen.SurfaceAnimatable, com.android.wm.shell.splitscreen.animation.Animatable
        public void attachAnimLeashToParentSurface(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        }

        @Override // com.android.wm.shell.splitscreen.SurfaceAnimatable, com.android.wm.shell.splitscreen.animation.Animatable
        public void attachToOriginalParentSurface(SurfaceControl.Transaction transaction) {
            SurfaceControl surfaceControl = getSurfaceControl();
            if (surfaceControl == null || !surfaceControl.isValid()) {
                return;
            }
            Point point = this.mSurfacePosition;
            transaction.setPosition(surfaceControl, point.x, point.y);
        }

        @Override // com.android.wm.shell.splitscreen.SurfaceAnimatable, com.android.wm.shell.splitscreen.animation.Animatable
        public void onAnimationLeashCreated(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
            SurfaceControl surfaceControl2 = getSurfaceControl();
            if (surfaceControl2 == null || !surfaceControl2.isValid()) {
                return;
            }
            transaction.setPosition(surfaceControl2, 0.0f, 0.0f);
            float f = this.mTargetSurfaceScale;
            transaction.setScale(surfaceControl2, f, f);
        }
    }

    public MinimizedSplitManager(Context context, ShellTaskOrganizer shellTaskOrganizer, StageCoordinator stageCoordinator, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2, SyncTransactionQueue syncTransactionQueue, TransactionPool transactionPool, Supplier<SplitLayout> supplier, SurfaceSession surfaceSession, ShellExecutor shellExecutor) throws Resources.NotFoundException {
        MinimizedSplitManager$$ExternalSyntheticLambda2 minimizedSplitManager$$ExternalSyntheticLambda2 = new MinimizedSplitManager$$ExternalSyntheticLambda2(2);
        minimizedSplitManager$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mReleaseNormalSplitDecor = minimizedSplitManager$$ExternalSyntheticLambda2;
        this.mHandler = new Handler(this) { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
                    ShellExecutor shellExecutor2 = splitToggleHelper.mMainExecutor;
                    SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda1 = new SplitToggleHelper$$ExternalSyntheticLambda1(0);
                    splitToggleHelper$$ExternalSyntheticLambda1.f$0 = splitToggleHelper;
                    VarHandle.storeStoreFence();
                    shellExecutor2.execute(splitToggleHelper$$ExternalSyntheticLambda1);
                }
                super.handleMessage(message);
            }
        };
        this.mContext = context;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mMainStage = stageTaskListener;
        this.mSideStage = stageTaskListener2;
        this.mSyncQueue = syncTransactionQueue;
        this.mTransactionPool = transactionPool;
        this.mStageCoordinator = stageCoordinator;
        this.mSplitLayoutSupplier = supplier;
        this.mSurfaceSession = surfaceSession;
        this.mMainExecutor = shellExecutor;
        this.mCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.split_rounded_corner_size);
        this.mHasLargeScreenFeature = SplitToggleHelper.getInstance().mHasLargeScreenFeature;
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.oplus_split_minimized_portrait_visible_size);
        int[] iArr = DividerUtils.HOME_AND_RECENTS;
        this.portraitMiniVisiableSizeDp = dimensionPixelSize / resources.getDisplayMetrics().density;
        this.landscapeMiniVisiableSizeDp = resources.getDimensionPixelSize(R.dimen.oplus_split_minimized_landscape_visible_size) / resources.getDisplayMetrics().density;
        updateStashLeashTargetScale(stageCoordinator.getSplitRootTaskInfo());
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if ("android.intent.action.USER_SWITCHED".equals(intent.getAction())) {
                    Log.d(MinimizedSplitManager.TAG, "onReceive, intent = " + intent.getAction());
                    MinimizedSplitManager.this.exitAndGoHome();
                }
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                    MinimizedSplitManager.this.mStageCoordinator.isSplitScreenVisible();
                    if (MinimizedSplitManager.this.isInMinimizedSplit) {
                        String stringExtra = intent.getStringExtra("reason");
                        Log.d(MinimizedSplitManager.TAG, "onReceive, intent = " + intent.getAction() + " reason:" + stringExtra);
                        if (SystemDialogReceiver.REASON_HOME_KEY.equals(stringExtra)) {
                            MinimizedSplitManager.this.exitAndGoHome();
                        }
                    }
                }
            }
        };
        context.registerReceiver(broadcastReceiver, new IntentFilter("android.intent.action.USER_SWITCHED"), 4);
        context.registerReceiver(broadcastReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), 4);
    }

    private void animateStashStage(SurfaceControl.Transaction transaction, Rect rect, Rect rect2, boolean z, boolean z2, long j, AnimatorListenerAdapter animatorListenerAdapter, RectAnimationSpec.OnAnimationUpdateListener onAnimationUpdateListener) {
        if (!this.mIsDropAnimalRun) {
            setSplitStashLeashVisible(transaction, true);
        }
        if (z2) {
            int iOplusSplitScreenManager_getLastLayerForTask = ReflectionHelper.OplusSplitScreenManager_getLastLayerForTask();
            this.mRootTaskOriginLayer = iOplusSplitScreenManager_getLastLayerForTask;
            if (iOplusSplitScreenManager_getLastLayerForTask != -1) {
                transaction.setLayer(this.mStageCoordinator.getSplitContainerLayer(), this.mRootTaskOriginLayer + 1);
            }
        }
        AnimationRunner animationRunner = new AnimationRunner(this.mMainExecutor, ShellAnimThread.getExecutor());
        RectAnimationSpec rectAnimationSpec = new RectAnimationSpec(rect, rect2);
        rectAnimationSpec.setOnAnimationUpdateListener(onAnimationUpdateListener);
        rectAnimationSpec.setInterpolator(z2 ? new COUIMoveEaseInterpolator() : Interpolators.TOUCH_RESPONSE);
        rectAnimationSpec.setDuration(getAnimDuration(j));
        new SurfaceAnimator(new StashSurfaceAnimatable(this, this.mStashRootLeash, new Point(rect2.left, rect2.top), z ? this.mStashLeashScale : 1.0f)).startAnimation(transaction, new Point(rect.left, rect.top), rectAnimationSpec, animationRunner);
        if (animatorListenerAdapter != null) {
            animationRunner.addListener(animatorListenerAdapter);
        }
        animationRunner.start();
    }

    private void clearLaunchRootAndFocus() {
        StageTaskListener stageTaskListener;
        if (this.mStashStage == null) {
            return;
        }
        ReflectionHelper.OplusSplitScreenManager_setSplitRootTaskAlwaysOnTop(false);
        registerRemoteAnimationsForNormal();
        StageTaskListener stageTaskListener2 = this.mStashStage;
        StageTaskListener stageTaskListener3 = this.mMainStage;
        if (stageTaskListener2 == stageTaskListener3) {
            stageTaskListener3 = this.mSideStage;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setLaunchRoot(stageTaskListener3.mRootTaskInfo.token, (int[]) null, (int[]) null);
        windowContainerTransaction.setFocusable(this.mStashStage.mRootTaskInfo.token, true);
        StageTaskListener stageTaskListener4 = this.mMainStage;
        if (stageTaskListener4 != null && stageTaskListener4.getChildCount() == 0 && (stageTaskListener = this.mSideStage) != null && stageTaskListener.getChildCount() == 0) {
            Log.d(TAG, "clearLaunchRootAndFocus set rootTask to boottom");
            windowContainerTransaction.reorder(this.mStageCoordinator.getSplitRootTaskInfo().token, false);
        }
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    private void clearStageCornerRadius() {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        MinimizedSplitManager$$ExternalSyntheticLambda8 minimizedSplitManager$$ExternalSyntheticLambda8 = new MinimizedSplitManager$$ExternalSyntheticLambda8(0);
        minimizedSplitManager$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(minimizedSplitManager$$ExternalSyntheticLambda8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStashState() {
        String str = TAG;
        LogUtil.debugD(str, "clearStashState, mStashStage=" + this.mStashStage, true);
        if (this.mStashStage == null) {
            Log.d(str, "mStashStage == null when clearStashState");
            return;
        }
        SplitScreenStateChangedDispatcher.getInstance().getClass();
        SplitScreenStateChangedDispatcher.notifySplitScreenModeMinimizedChanged(false);
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        if (this.mRootTaskOriginLayer != -1) {
            transactionAcquire.setLayer(this.mStageCoordinator.getSplitContainerLayer(), this.mRootTaskOriginLayer);
            this.mRootTaskOriginLayer = -1;
        }
        transactionAcquire.remove(this.mStashRootLeash);
        if (SplitToggleHelper.getInstance().getExitSplitType() == 1) {
            transactionAcquire.hide(this.mStashStage.mRootLeash);
            SplitToggleHelper.getInstance().setExitSplitType(-1);
        }
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
        clearLaunchRootAndFocus();
        continueApplyDividerVisibility();
        releaseInputInterceptor();
        this.mStashRootLeash = null;
        this.mStashStage = null;
        this.mStashBounds.setEmpty();
        this.isInMinimizedSplit = false;
        this.mIsEnteringMinimized = false;
        this.mPkgInMinimized = null;
        SplitToggleHelper.getInstance().setStashPositionInMinimized(-1);
        SplitToggleHelper.getInstance().mStartType = 0;
        SplitToggleHelper.getInstance().setEnterMinimizedType(-1);
        int exitSplitType = SplitToggleHelper.getInstance().getExitSplitType();
        if (exitSplitType == 1 || exitSplitType == 2 || exitSplitType == 3 || exitSplitType == 4) {
            SplitToggleHelper.getInstance().setExitSplitType(-1);
        }
        SplitToggleHelper.getInstance().setPendingEnterSplitTaskId(0);
    }

    private void continueApplyDividerVisibility() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterMinimizedFinish(int i, boolean z) {
        SplitScreenStateChangedDispatcher splitScreenStateChangedDispatcher = SplitScreenStateChangedDispatcher.getInstance();
        synchronized (splitScreenStateChangedDispatcher.mListenersLock) {
            for (int i2 = 0; i2 < splitScreenStateChangedDispatcher.mListeners.size(); i2++) {
                try {
                    SplitScreenDragIconPanel splitScreenDragIconPanel = ((SplitScreenDragIconPanel.AnonymousClass1) ((SplitScreenStateChangedDispatcher.SplitStatusListener) splitScreenStateChangedDispatcher.mListeners.get(i2))).this$0;
                    int i3 = SplitScreenDragIconPanel.$r8$clinit;
                    LogUtil.debugD("SplitScreenDragIconPanel", "onEnterMinimizedFinish() type=" + i);
                    if (i == 5) {
                        splitScreenDragIconPanel.mHandler.removeCallbacks(splitScreenDragIconPanel.mDropTimeoutRunnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.isInMinimizedSplit = true;
        this.mIsEnteringMinimized = false;
        StageTaskListener stageTaskListener = this.mStashStage;
        if (stageTaskListener != null && stageTaskListener.getChildCount() != 0) {
            StageTaskListener stageTaskListener2 = this.mStashStage;
            ActivityManager.RunningTaskInfo runningTaskInfoValueAt = stageTaskListener2.mChildrenTaskInfo.valueAt(stageTaskListener2.getChildCount() - 1);
            this.mPkgInMinimized = runningTaskInfoValueAt.realActivity.getPackageName();
            if (OplusMultiAppManager.getInstance().isMultiAppUserId(runningTaskInfoValueAt.userId)) {
                this.mPkgInMinimized += UserA11yQsShortcutsRepository.SETTING_SEPARATOR + runningTaskInfoValueAt.userId;
            }
        }
        ExifInterface$$ExternalSyntheticOutline1.m(new StringBuilder("enterMinimizedUncheck onAnimationEnd mPkgInMinimized:"), this.mPkgInMinimized, TAG);
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (SplitToggleHelper.getInstance().mIsTabletDevice && z != splitLayout.isLeftRightSplit()) {
            updateMinimizedPosition(splitLayout, -1);
        }
        if (SplitToggleHelper.getInstance().getEnterMinimizedType() == 3) {
            this.mStageCoordinator.getExtImpl().resetIsEnteringMinimized();
        }
    }

    private void enterMinimizedSplit(int i, boolean z, int i2) {
        if (i == -1) {
            Path$$ExternalSyntheticBUOutline0.m("Invalid stash position");
            return;
        }
        String str = TAG;
        Log.d(str, "enterMinimizedSplit stashPosition=" + i + ",withAnim=" + z);
        if (this.mStashStage != null) {
            Log.d(str, "Already in stash state, mStashStage=" + this.mStashStage);
            return;
        }
        this.mStashStage = this.mStageCoordinator.getSideStagePosition() == i ? this.mSideStage : this.mMainStage;
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        MinimizedSplitManager$$ExternalSyntheticLambda8 minimizedSplitManager$$ExternalSyntheticLambda8 = new MinimizedSplitManager$$ExternalSyntheticLambda8(1);
        minimizedSplitManager$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(minimizedSplitManager$$ExternalSyntheticLambda8);
        enterMinimizedUncheck(this.mStashStage, i, z, i2);
    }

    private void enterMinimizedUncheck(StageTaskListener stageTaskListener, int i, final boolean z, final int i2) {
        int iWidth;
        int iHeight;
        SurfaceControl.Transaction transaction;
        ReflectionHelper.OplusSplitScreenManager_setSplitRootTaskAlwaysOnTop(true);
        registerRemoteAnimationsForMinimized();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        StageTaskListener stageTaskListener2 = this.mMainStage;
        if (stageTaskListener == stageTaskListener2) {
            stageTaskListener2 = this.mSideStage;
        }
        windowContainerTransaction.setLaunchRoot(stageTaskListener2.mRootTaskInfo.token, SplitScreenConstants.CONTROLLED_WINDOWING_MODES, SplitScreenConstants.CONTROLLED_ACTIVITY_TYPES);
        windowContainerTransaction.setFocusable(stageTaskListener.mRootTaskInfo.token, false);
        List homeAndRecentsTasks = DividerUtils.getHomeAndRecentsTasks(this.mTaskOrganizer);
        LogUtil.debugD(TAG, "enterMinimizedUncheck setSplitRootTaskAlwaysOnTop true, getHomeAndRecentsTasks:" + homeAndRecentsTasks);
        Iterator it = homeAndRecentsTasks.iterator();
        while (it.hasNext()) {
            windowContainerTransaction.reorder(((ActivityManager.RunningTaskInfo) it.next()).token, true);
        }
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        prepareStashLeash(transactionAcquire, stageTaskListener, stageTaskListener2);
        if (i2 == 5) {
            this.mStageCoordinator.getExtImpl().removePairIfNeeded(i);
        }
        if (this.mIsDropAnimalRun) {
            setSplitStashLeashVisible(transactionAcquire, false);
        }
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        final boolean zIsLeftRightSplit = splitLayout.isLeftRightSplit();
        boolean z2 = i == 0;
        Rect rect = new Rect();
        Context context = this.mContext;
        Configuration configuration = stageTaskListener.mRootTaskInfo.configuration;
        SurfaceControl surfaceControl = stageTaskListener.mRootLeash;
        MinimizedSplitManager$$ExternalSyntheticLambda1 minimizedSplitManager$$ExternalSyntheticLambda1 = new MinimizedSplitManager$$ExternalSyntheticLambda1();
        minimizedSplitManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        InputInterceptor inputInterceptor = new InputInterceptor(context, configuration, surfaceControl, rect, minimizedSplitManager$$ExternalSyntheticLambda1);
        this.mInputInterceptor = inputInterceptor;
        transactionAcquire.setLayer(inputInterceptor.getLeash(), Integer.MAX_VALUE);
        updateMinimizedVisibleSize(zIsLeftRightSplit);
        float f = this.mStashLeashScale;
        float f2 = 1.0f - f;
        Rect rect2 = new Rect(rect);
        rect2.offsetTo(0, 0);
        Rect rect3 = new Rect(rect2);
        rect3.scale(f);
        if (zIsLeftRightSplit) {
            iWidth = z2 ? (((int) (rect.right * f2)) - rect.width()) + MINIMIZED_VISIBLE_SIZE : (rect.width() + ((int) (rect.left * f2))) - MINIMIZED_VISIBLE_SIZE;
            iHeight = (int) (rect.height() * f2 * 0.5f);
        } else {
            int iWidth2 = (int) (rect.width() * f2 * 0.5f);
            int iHeight2 = z2 ? (((int) (rect.bottom * f2)) - rect.height()) + MINIMIZED_VISIBLE_SIZE : (rect.height() + ((int) (rect.top * f2))) - MINIMIZED_VISIBLE_SIZE;
            iWidth = iWidth2;
            iHeight = iHeight2;
        }
        rect3.offset(iWidth, iHeight);
        this.mStashBounds.set(rect3);
        if (rect2.equals(rect3)) {
            transaction = transactionAcquire;
        } else {
            SplitScreenStateChangedDispatcher splitScreenStateChangedDispatcher = SplitScreenStateChangedDispatcher.getInstance();
            float splitRatio = this.mStageCoordinator.getExtImpl().getSplitRatio();
            splitScreenStateChangedDispatcher.getClass();
            SplitScreenStateChangedDispatcher.notifySplitScreenModeChanged(splitRatio, true);
            SplitScreenStateChangedDispatcher.getInstance().getClass();
            SplitScreenStateChangedDispatcher.notifySplitScreenModeMinimizedChanged(true);
            SplitToggleHelper.getInstance().setStashPositionInMinimized(i);
            Handler handler = this.mHandler;
            if (handler != null && !handler.hasMessages(1)) {
                this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(1), 2000L);
            }
            this.mIsEnteringMinimized = true;
            if (z || !(i2 == 1 || i2 == 6)) {
                transaction = transactionAcquire;
                animateStashStage(transaction, rect2, rect3, true, z ? 417L : 0L, new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.5
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        MinimizedSplitManager.this.enterMinimizedFinish(i2, zIsLeftRightSplit);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        ChildHelper$$ExternalSyntheticOutline0.m(MinimizedSplitManager.TAG, new StringBuilder("enterMinimizedUncheck onAnimationStart withAnim:"), z);
                        if (MinimizedSplitManager.this.mStashStage == null || MinimizedSplitManager.this.mStashStage != MinimizedSplitManager.this.mSideStage) {
                            return;
                        }
                        MinimizedSplitManager.this.restoreSideStageAlphaIfNeed();
                    }
                });
            } else {
                StageTaskListener stageTaskListener3 = this.mStashStage;
                if (stageTaskListener3 != null && stageTaskListener3 == this.mSideStage) {
                    this.mNeedToRestoreSideStageAlpha = true;
                    restoreSideStageAlphaIfNeed(transactionAcquire);
                }
                transactionAcquire.setPosition(this.mStashRootLeash, rect3.left, rect3.top);
                SurfaceControl surfaceControl2 = this.mStashRootLeash;
                float f3 = this.mStashLeashScale;
                transactionAcquire.setScale(surfaceControl2, f3, f3);
                this.mStageCoordinator.updateSurfaceBounds(splitLayout, transactionAcquire, false);
                enterMinimizedFinish(i2, zIsLeftRightSplit);
                transaction = transactionAcquire;
            }
        }
        transaction.apply();
        this.mTransactionPool.release(transaction);
    }

    private void enterNormalSplitUncheck(boolean z) {
        Rect rect = this.mStashBounds;
        if (rect.left >= 0) {
            int i = rect.top;
        }
        this.mSplitLayoutSupplier.get();
        Rect rect2 = new Rect();
        rect2.offsetTo(0, 0);
        if (z && rect.equals(rect2)) {
            z = false;
        }
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(1)) {
            this.mHandler.removeMessages(1);
        }
        if (!z) {
            clearStashState();
            return;
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        this.mNormalAnimStartTime = SystemClock.uptimeMillis();
        this.mFirstFinishNormalSplitDecorManager = null;
        final NormalSplitDecorManager normalSplitDecorManager = new NormalSplitDecorManager(this.mStashStage.mRootTaskInfo.getConfiguration(), this.mContext, this.mStashStage.mRootLeash, this.mTransactionPool, this.mSurfaceSession, this.mMainExecutor);
        normalSplitDecorManager.createMaskLeash(rect, this.mStashStage.mRootTaskInfo);
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                MinimizedSplitManager.this.mNormalAnimStartTime = 0L;
                MinimizedSplitManager.this.clearStashState();
                NormalSplitDecorManager normalSplitDecorManager2 = MinimizedSplitManager.this.mFirstFinishNormalSplitDecorManager;
                MinimizedSplitManager minimizedSplitManager = MinimizedSplitManager.this;
                if (normalSplitDecorManager2 == null) {
                    minimizedSplitManager.mFirstFinishNormalSplitDecorManager = normalSplitDecorManager;
                    MinimizedSplitManager.this.mMainExecutor.executeDelayed(MinimizedSplitManager.this.mReleaseNormalSplitDecor, 383L);
                } else if (minimizedSplitManager.mFirstFinishNormalSplitDecorManager != normalSplitDecorManager) {
                    MinimizedSplitManager.this.mMainExecutor.removeCallbacks(MinimizedSplitManager.this.mReleaseNormalSplitDecor);
                    normalSplitDecorManager.onNormalSplitFinish();
                    MinimizedSplitManager.this.mFirstFinishNormalSplitDecorManager.onNormalSplitFinish();
                    MinimizedSplitManager.this.mFirstFinishNormalSplitDecorManager = null;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                MinimizedSplitManager.this.releaseInputInterceptor();
            }
        };
        MinimizedSplitManager$$ExternalSyntheticLambda10 minimizedSplitManager$$ExternalSyntheticLambda10 = new MinimizedSplitManager$$ExternalSyntheticLambda10();
        minimizedSplitManager$$ExternalSyntheticLambda10.f$0 = normalSplitDecorManager;
        VarHandle.storeStoreFence();
        animateStashStage(transactionAcquire, rect, rect2, false, true, 383L, animatorListenerAdapter, minimizedSplitManager$$ExternalSyntheticLambda10);
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitAndGoHome() {
        this.mMainExecutor.execute(new MinimizedSplitManager$$ExternalSyntheticLambda0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: exitMinimizedToFullscreen, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$needInterceptInMinimized$2() {
        if (this.mStashStage == null) {
            Log.d(TAG, "mStashStage is null");
            this.isInMinimizedSplit = false;
            return;
        }
        InputInterceptor inputInterceptor = this.mInputInterceptor;
        if (inputInterceptor != null) {
            inputInterceptor.disableInputIntercept();
        }
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(1)) {
            this.mHandler.removeMessages(1);
        }
        int childCount = this.mStashStage.getChildCount() - 1;
        if (childCount < 0) {
            this.isInMinimizedSplit = false;
            return;
        }
        ActivityManager.RunningTaskInfo runningTaskInfoValueAt = this.mStashStage.mChildrenTaskInfo.valueAt(childCount);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        Rect rect = this.mStashBounds;
        boolean z = rect.left < 0 || rect.top < 0;
        int[] iArr = DividerUtils.HOME_AND_RECENTS;
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        Rect rect5 = new Rect(rect2);
        if (z) {
            rect5.offsetTo(rect3.left, rect3.top);
        } else {
            rect5.offsetTo(rect4.left, rect4.top);
        }
        windowContainerTransaction.setBounds(runningTaskInfoValueAt.token, rect5);
        LogUtil.debugD(TAG, "exitMinimizedToFullscreen, topOrLeft=" + z + ", displayBounds=" + rect2 + ", bounds1=" + rect3 + ", bounds2=" + rect4 + ", fullBounds=" + rect5);
        StageTaskListener stageTaskListener = this.mStashStage;
        StageTaskListener stageTaskListener2 = this.mMainStage;
        if (stageTaskListener == stageTaskListener2) {
            stageTaskListener2 = this.mSideStage;
        }
        windowContainerTransaction.setLaunchRoot(stageTaskListener2.mRootTaskInfo.token, (int[]) null, (int[]) null);
        this.mSyncQueue.queue(windowContainerTransaction);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        MinimizedSplitManager$$ExternalSyntheticLambda6 minimizedSplitManager$$ExternalSyntheticLambda6 = new MinimizedSplitManager$$ExternalSyntheticLambda6();
        minimizedSplitManager$$ExternalSyntheticLambda6.f$0 = this;
        minimizedSplitManager$$ExternalSyntheticLambda6.f$1 = splitLayout;
        minimizedSplitManager$$ExternalSyntheticLambda6.f$2 = rect2;
        minimizedSplitManager$$ExternalSyntheticLambda6.f$3 = z;
        minimizedSplitManager$$ExternalSyntheticLambda6.f$4 = rect4;
        minimizedSplitManager$$ExternalSyntheticLambda6.f$5 = runningTaskInfoValueAt;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(minimizedSplitManager$$ExternalSyntheticLambda6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getAnimDuration(long j) {
        return (long) (j * Settings.Global.getFloat(this.mContext.getContentResolver(), "transition_animation_scale", this.mContext.getResources().getFloat(android.R.dimen.config_wallpaperMinScale)));
    }

    private String getApplicationLabel(String str) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = this.mContext.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            return applicationInfo != null ? applicationInfo.loadLabel(packageManager).toString() : "";
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getApplicationInfo error:", TAG, e);
            return "";
        }
    }

    private RemoteAnimationDefinition getMinimizedRemoteAnimations() {
        if (this.mMinimizedRemoteAnimations == null) {
            this.mMinimizedRemoteAnimations = new RemoteAnimationDefinition();
            this.mMinimizedRemoteAnimations.addRemoteAnimation(12, new RemoteAnimationAdapter(new IRemoteAnimationRunner.Stub() { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.3
                public void onAnimationCancelled() {
                }

                public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, final IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                    int iWidth;
                    int iHeight;
                    boolean z;
                    AnimationRunner animationRunner = new AnimationRunner(MinimizedSplitManager.this.mMainExecutor, ShellAnimThread.getExecutor());
                    boolean z2 = MinimizedSplitManager.this.mStashBounds.left < 0 || MinimizedSplitManager.this.mStashBounds.top < 0;
                    long jMax = MinimizedSplitManager.this.mNormalAnimStartTime > 0 ? Math.max((MinimizedSplitManager.this.mNormalAnimStartTime + 336) - SystemClock.uptimeMillis(), 250L) : 336L;
                    int length = remoteAnimationTargetArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArr[i2];
                        if (remoteAnimationTarget.mode != 0) {
                            z = z2;
                        } else {
                            Rect rect = remoteAnimationTarget.localBounds;
                            Rect rect2 = new Rect(rect);
                            rect2.scale(MinimizedSplitManager.this.mStashLeashScale);
                            if (DividerOrientation.isHorizontalDivision(MinimizedSplitManager.this.mContext)) {
                                iWidth = (rect.width() - rect2.width()) / 2;
                                iHeight = z2 ? (rect.top - rect2.top) + rect.height() : (rect.bottom - rect2.bottom) - rect.height();
                            } else {
                                iWidth = z2 ? rect.width() + (rect.left - rect2.left) : (rect.right - rect2.right) - rect.width();
                                iHeight = (rect.height() - rect2.height()) / 2;
                            }
                            rect2.offset(iWidth, iHeight);
                            SurfaceControl.Transaction transactionAcquire = MinimizedSplitManager.this.mTransactionPool.acquire();
                            transactionAcquire.setAlpha(remoteAnimationTarget.leash, 1.0f);
                            transactionAcquire.setPosition(remoteAnimationTarget.leash, rect2.left, rect2.top);
                            z = z2;
                            transactionAcquire.setScale(remoteAnimationTarget.leash, (rect2.width() * 1.0f) / rect.width(), (rect2.height() * 1.0f) / rect.height());
                            transactionAcquire.apply();
                            MinimizedSplitManager.this.mTransactionPool.release(transactionAcquire);
                            RectAnimationSpec rectAnimationSpec = new RectAnimationSpec(rect2, rect);
                            rectAnimationSpec.setInterpolator(Interpolators.TOUCH_RESPONSE);
                            rectAnimationSpec.setDuration(MinimizedSplitManager.this.getAnimDuration(jMax));
                            animationRunner.addAnimation(new AnimationAdapter(remoteAnimationTarget.leash, rectAnimationSpec));
                        }
                        i2++;
                        z2 = z;
                    }
                    for (RemoteAnimationTarget remoteAnimationTarget2 : remoteAnimationTargetArr) {
                        if (remoteAnimationTarget2.mode == 1) {
                            final Rect rect3 = remoteAnimationTarget2.localBounds;
                            CustomAnimationSpec customAnimationSpec = new CustomAnimationSpec(this) { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.3.1
                                @Override // com.android.wm.shell.splitscreen.animation.CustomAnimationSpec
                                public void onApply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f) {
                                    float f2 = 1.0f - (0.19999999f * f);
                                    transaction.setScale(surfaceControl, f2, f2);
                                    transaction.setAlpha(surfaceControl, 1.0f - f);
                                    float f3 = 1.0f - f2;
                                    transaction.setPosition(surfaceControl, ((int) (rect3.width() * f3)) / 2, ((int) (rect3.height() * f3)) / 2);
                                }
                            };
                            customAnimationSpec.setInterpolator(Interpolators.TOUCH_RESPONSE);
                            customAnimationSpec.setDuration(MinimizedSplitManager.this.getAnimDuration(jMax));
                            animationRunner.addAnimation(new AnimationAdapter(remoteAnimationTarget2.leash, customAnimationSpec));
                        }
                    }
                    if (remoteAnimationTargetArr2 != null) {
                        for (RemoteAnimationTarget remoteAnimationTarget3 : remoteAnimationTargetArr2) {
                            int[] iArr = DividerUtils.HOME_AND_RECENTS;
                            final Rect rect4 = new Rect();
                            CustomAnimationSpec customAnimationSpec2 = new CustomAnimationSpec(this) { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.3.2
                                @Override // com.android.wm.shell.splitscreen.animation.CustomAnimationSpec
                                public void onApply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f) {
                                    float f2 = 1.0f - (f * (-0.100000024f));
                                    transaction.setScale(surfaceControl, f2, f2);
                                    float f3 = 1.0f - f2;
                                    transaction.setPosition(surfaceControl, ((int) (rect4.width() * f3)) / 2, ((int) (rect4.height() * f3)) / 2);
                                }
                            };
                            customAnimationSpec2.setInterpolator(Interpolators.TOUCH_RESPONSE);
                            customAnimationSpec2.setDuration(MinimizedSplitManager.this.getAnimDuration(jMax));
                            animationRunner.addAnimation(new AnimationAdapter(remoteAnimationTarget3.leash, customAnimationSpec2));
                        }
                    }
                    animationRunner.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.3.3
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback2 = iRemoteAnimationFinishedCallback;
                            if (iRemoteAnimationFinishedCallback2 != null) {
                                try {
                                    iRemoteAnimationFinishedCallback2.onAnimationFinished();
                                } catch (Exception unused) {
                                }
                            }
                        }
                    });
                    animationRunner.start();
                }
            }, 0L, 0L));
        }
        return this.mMinimizedRemoteAnimations;
    }

    private RemoteAnimationDefinition getNormalRemoteAnimations() {
        if (!this.mHasLargeScreenFeature) {
            return null;
        }
        if (this.mNormalRemoteAnimations == null) {
            this.mNormalRemoteAnimations = new RemoteAnimationDefinition();
            new RemoteAnimationAdapter(new IRemoteAnimationRunner.Stub() { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.4
                public void onAnimationCancelled() {
                }

                public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, final IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                    SurfaceControl surfaceControl;
                    AnimationRunner animationRunner = new AnimationRunner(MinimizedSplitManager.this.mMainExecutor, ShellAnimThread.getExecutor());
                    SurfaceControl.Transaction transactionAcquire = MinimizedSplitManager.this.mTransactionPool.acquire();
                    for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                        if (remoteAnimationTarget.mode == 2) {
                            Rect rect = remoteAnimationTarget.startBounds;
                            Rect rect2 = remoteAnimationTarget.screenSpaceBounds;
                            Rect rootBounds = MinimizedSplitManager.this.mStageCoordinator.getExtImpl().getRootBounds();
                            ChangeAnimationSpec changeAnimationSpec = new ChangeAnimationSpec(rect, rect2, rootBounds, false);
                            ChangeAnimationSpec changeAnimationSpec2 = new ChangeAnimationSpec(rect, rect2, rootBounds, true);
                            animationRunner.addAnimation(new AnimationAdapter(remoteAnimationTarget.leash, changeAnimationSpec));
                            animationRunner.addAnimation(new AnimationAdapter(remoteAnimationTarget.startLeash, changeAnimationSpec2));
                            SurfaceControl surfaceControl2 = remoteAnimationTarget.leash;
                            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                                changeAnimationSpec.apply(transactionAcquire, remoteAnimationTarget.leash, 0L);
                            }
                            SurfaceControl surfaceControl3 = remoteAnimationTarget.startLeash;
                            if (surfaceControl3 != null && surfaceControl3.isValid()) {
                                changeAnimationSpec2.apply(transactionAcquire, remoteAnimationTarget.startLeash, 0L);
                            }
                        }
                    }
                    for (RemoteAnimationTarget remoteAnimationTarget2 : remoteAnimationTargetArr) {
                        if (remoteAnimationTarget2.mode == 0 && (surfaceControl = remoteAnimationTarget2.leash) != null && surfaceControl.isValid()) {
                            transactionAcquire.setAlpha(remoteAnimationTarget2.leash, 1.0f);
                        }
                    }
                    transactionAcquire.apply();
                    MinimizedSplitManager.this.mTransactionPool.release(transactionAcquire);
                    animationRunner.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.4.1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback2 = iRemoteAnimationFinishedCallback;
                            if (iRemoteAnimationFinishedCallback2 != null) {
                                try {
                                    iRemoteAnimationFinishedCallback2.onAnimationFinished();
                                } catch (Exception unused) {
                                }
                            }
                        }
                    });
                    animationRunner.start();
                }
            }, 0L, 0L, true);
        }
        return this.mNormalRemoteAnimations;
    }

    private boolean isLeashValidForMinimized() {
        SurfaceControl surfaceControl = this.mStashRootLeash;
        return (surfaceControl == null || !surfaceControl.isValid() || this.mStashStage == null) ? false : true;
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    public static boolean isTargetTaskExistInPip(Context context, String str) {
        int[] iArr;
        ComponentName componentName;
        try {
            String packageName = context.getPackageName();
            ActivityTaskManager.RootTaskInfo rootTaskInfo = ActivityTaskManager.getService().getRootTaskInfo(2, 0);
            if (rootTaskInfo != null && (iArr = rootTaskInfo.childTaskIds) != null && iArr.length > 0) {
                Intent intent = new Intent();
                intent.setPackage(str);
                intent.addCategory("android.intent.category.LAUNCHER");
                List<ResolveInfo> listQueryIntentActivities = context.getApplicationContext().getPackageManager().queryIntentActivities(intent, 0);
                if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
                    componentName = null;
                } else {
                    ActivityInfo activityInfo = listQueryIntentActivities.get(0).activityInfo;
                    componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                }
                if (componentName != null && componentName.getClassName() != null) {
                    for (int length = rootTaskInfo.childTaskNames.length - 1; length >= 0; length--) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(rootTaskInfo.childTaskNames[length]);
                        if (componentNameUnflattenFromString != null && !componentNameUnflattenFromString.getPackageName().equals(packageName) && componentName.getClassName().equals(componentNameUnflattenFromString.getClassName())) {
                            return true;
                        }
                    }
                }
                return false;
            }
        } catch (RemoteException unused) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, "%s: Unable to get pinned stack.", new Object[]{TAG});
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearStageCornerRadius$7(SurfaceControl.Transaction transaction) {
        transaction.setCornerRadius(this.mMainStage.mRootLeash, 0.0f);
        transaction.setCornerRadius(this.mSideStage.mRootLeash, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enterMinimizedSplit$0(SurfaceControl.Transaction transaction) {
        this.mStageCoordinator.getExtImpl().deferApplyDividerVisibility();
        StageTaskListener stageTaskListener = this.mStashStage;
        if (stageTaskListener != null) {
            Rect splitControlBarRootBounds = stageTaskListener.getExtImpl().getSplitControlBarRootBounds();
            Rect bounds = this.mStashStage.mRootTaskInfo.configuration.windowConfiguration.getBounds();
            if (bounds == null || bounds.equals(splitControlBarRootBounds)) {
                return;
            }
            this.mStashStage.getExtImpl().onResized(bounds, transaction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$exitAndGoHome$4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$exitMinimizedToFullscreen$5(SplitLayout splitLayout, Rect rect, final boolean z, Rect rect2, final ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction) {
        StageTaskListener stageTaskListener = this.mStashStage;
        if (stageTaskListener == null) {
            this.isInMinimizedSplit = false;
            return;
        }
        transaction.setWindowCrop(stageTaskListener.mRootLeash, null);
        this.mStashStage.getExtImpl().addControlBarHiddenFlag(SplitControlBarManager.HiddenFlag.FORCE_HIDDEN, transaction);
        boolean zIsLeftRightSplit = splitLayout.isLeftRightSplit();
        updateMinimizedVisibleSize(zIsLeftRightSplit);
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        rect3.set(rect);
        rect3.scale(this.mStashLeashScale);
        if (z) {
            if (zIsLeftRightSplit) {
                rect3.offsetTo(MINIMIZED_VISIBLE_SIZE - rect3.width(), this.mStashBounds.top);
            } else {
                rect3.offsetTo(this.mStashBounds.left, MINIMIZED_VISIBLE_SIZE - rect3.height());
            }
            rect4.set(rect);
        } else {
            Rect rect5 = this.mStashBounds;
            rect3.offsetTo(rect5.left, rect5.top);
            rect4.set(rect);
            if (zIsLeftRightSplit) {
                rect4.offset(-rect2.left, 0);
            } else {
                rect4.offset(0, -rect2.top);
            }
        }
        animateStashStage(transaction, rect3, rect4, false, 383L, new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                MinimizedSplitManager.this.isInMinimizedSplit = false;
                SplitScreenStateChangedDispatcher.getInstance().getClass();
                SplitScreenStateChangedDispatcher.notifySplitScreenModeMinimizedChanged(false);
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.setBounds(runningTaskInfo.token, (Rect) null);
                if (!SplitToggleHelper.getInstance().mIsTabletDevice || z) {
                    MinimizedSplitManager.this.mTaskOrganizer.applyTransactionWithLog(windowContainerTransaction, "exitMinimizedToFullscreen#onAnimationEnd", 2);
                } else {
                    boolean zIsMainStageActive = MinimizedSplitManager.this.mStageCoordinator.getExtImpl().isMainStageActive();
                    MinimizedSplitManager minimizedSplitManager = MinimizedSplitManager.this;
                    if (zIsMainStageActive) {
                        minimizedSplitManager.mTaskOrganizer.applyTransaction(windowContainerTransaction);
                    } else {
                        minimizedSplitManager.mTaskOrganizer.applyTransactionWithLog(windowContainerTransaction, "exitMinimizedToFullscreen#onAnimationEnd", 2);
                    }
                }
                SplitScreenStateChangedDispatcher.getInstance().getClass();
                SplitScreenStateChangedDispatcher.notifySplitScreenModeChanged(0.0f, false);
                MinimizedSplitManager.this.isInBackKeyExitAnim = false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$needInterceptInMinimized$3(String str) {
        Context context = this.mContext;
        Toast.makeText(context, String.format(context.getString(R.string.pip_notification_title), getApplicationLabel(str)), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateMinimizedPosition$6(boolean z, boolean z2, int i, SurfaceControl.Transaction transaction) {
        int iWidth;
        int iHeight;
        if (this.mStashRootLeash == null) {
            return;
        }
        StageTaskListener stageTaskListener = this.mStashStage;
        if (stageTaskListener != null && stageTaskListener == this.mSideStage) {
            restoreSideStageAlphaIfNeed();
        }
        Rect rect = new Rect();
        InputInterceptor inputInterceptor = this.mInputInterceptor;
        if (inputInterceptor != null) {
            inputInterceptor.relayoutViewSize(rect);
        }
        updateMinimizedVisibleSize(z);
        float f = this.mStashLeashScale;
        float f2 = 1.0f - f;
        Rect rect2 = new Rect(rect);
        rect2.offsetTo(0, 0);
        Rect rect3 = new Rect(rect2);
        rect3.scale(f);
        if (z) {
            if (z2) {
                iWidth = (((int) (rect.right * f2)) - rect.width()) + MINIMIZED_VISIBLE_SIZE;
            } else {
                iWidth = (rect.width() + ((int) (rect.left * f2))) - MINIMIZED_VISIBLE_SIZE;
            }
            iHeight = (int) (rect.height() * f2 * 0.5f);
        } else {
            iWidth = (int) (rect.width() * f2 * 0.5f);
            if (z2) {
                iHeight = (((int) (rect.bottom * f2)) - rect.height()) + MINIMIZED_VISIBLE_SIZE;
            } else {
                iHeight = (rect.height() + ((int) (rect.top * f2))) - MINIMIZED_VISIBLE_SIZE;
            }
        }
        rect3.offset(iWidth, iHeight);
        this.mStashBounds.set(rect3);
        transaction.setPosition(this.mStashRootLeash, rect3.left, rect3.top);
        transaction.setCornerRadius(this.mMainStage.mRootLeash, this.mCornerRadius);
        transaction.setCornerRadius(this.mSideStage.mRootLeash, this.mCornerRadius);
        SurfaceControl surfaceControl = this.mStashRootLeash;
        float f3 = this.mStashLeashScale;
        transaction.setScale(surfaceControl, f3, f3);
        transaction.apply();
        String str = TAG;
        StringBuilder sb = new StringBuilder("updateMinimizedPosition startBounds:");
        sb.append(rect2);
        sb.append("rotatoToBounds:");
        sb.append(rect3);
        sb.append(" targetRotation:");
        sb.append(i);
        sb.append(" visableSize:");
        Fragment$5$$ExternalSyntheticOutline0.m(MINIMIZED_VISIBLE_SIZE, str, sb);
    }

    private void needExitMinimizedSplit(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        Log.d(TAG, "needExitMinimizedSplit downX:" + this.mTouchDownX + " downY:" + this.mTouchDownY + " upX:" + motionEvent.getX() + " upY:" + motionEvent.getY());
        if (Math.abs(motionEvent.getX() - this.mTouchDownX) < 150.0f && Math.abs(motionEvent.getY() - this.mTouchDownY) < 150.0f) {
            exitMinimizedSplit(true);
        } else if (this.mStashBounds != null) {
            if (this.mSplitLayoutSupplier.get().isLeftRightSplit()) {
                exitMinimizedSplit(true);
            } else {
                Rect rect = this.mStashBounds;
                if (((rect.bottom - rect.top) / this.mStashLeashScale) - (MINIMIZED_VISIBLE_SIZE / 2) < this.mTouchDownY) {
                    exitMinimizedSplit(true);
                }
            }
        }
        this.mTouchDownX = 0.0f;
        this.mTouchDownY = 0.0f;
    }

    private boolean needToRestoreSideStageAlpha() {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        return splitScreenController != null && this.mNeedToRestoreSideStageAlpha && (splitScreenController.getExtImpl().isNeedToRestoreSideStageAlpha() || SplitToggleHelper.getInstance().mIsTabletDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onTouchIntercept(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mHasTouchActionDown = true;
            this.mTouchDownX = motionEvent.getX();
            this.mTouchDownY = motionEvent.getY();
        } else if ((action == 1 || action == 3) && this.mHasTouchActionDown) {
            needExitMinimizedSplit(motionEvent);
            this.mHasTouchActionDown = false;
        }
        return true;
    }

    private void prepareStashLeash(SurfaceControl.Transaction transaction, StageTaskListener stageTaskListener, StageTaskListener stageTaskListener2) {
        if (this.mStashRootLeash != null) {
            return;
        }
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(this.mSurfaceSession).setContainerLayer().setName("Split Stash Layer").setHidden(false).setCallsite("MinimizedSplitManager.createStashLeashIfNeed").build();
        this.mStashRootLeash = surfaceControlBuild;
        transaction.reparent(stageTaskListener.mRootLeash, surfaceControlBuild);
        transaction.setPosition(stageTaskListener.mRootLeash, 0.0f, 0.0f);
        transaction.setCornerRadius(stageTaskListener.mRootLeash, this.mCornerRadius);
        transaction.setCornerRadius(stageTaskListener2.mRootLeash, this.mCornerRadius);
    }

    private void registerRemoteAnimations(RemoteAnimationDefinition remoteAnimationDefinition) {
        if (this.mActiveRemoteAnimations == remoteAnimationDefinition) {
            return;
        }
        this.mActiveRemoteAnimations = remoteAnimationDefinition;
        ReflectionHelper.OplusSplitScreenManager_setOverrideRemoteAnimations(remoteAnimationDefinition);
    }

    private void registerRemoteAnimationsForMinimized() {
        registerRemoteAnimations(getMinimizedRemoteAnimations());
    }

    private void registerRemoteAnimationsForNormal() {
        registerRemoteAnimations(getNormalRemoteAnimations());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseInputInterceptor() {
        InputInterceptor inputInterceptor = this.mInputInterceptor;
        if (inputInterceptor != null) {
            inputInterceptor.release();
            this.mInputInterceptor = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseSplitNormalDecor() {
        NormalSplitDecorManager normalSplitDecorManager = this.mFirstFinishNormalSplitDecorManager;
        if (normalSplitDecorManager != null) {
            normalSplitDecorManager.release();
        }
    }

    private void setSideStageAlpha(float f) {
        SurfaceControl surfaceControl = this.mSideStage.mRootLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        transactionAcquire.setAlpha(this.mSideStage.mRootLeash, f).apply();
        this.mTransactionPool.release(transactionAcquire);
    }

    private boolean shouldMinimizedAnim() {
        int startType = SplitToggleHelper.getInstance().getStartType();
        boolean z = (startType == 1 || startType == 5 || startType == 6) ? false : true;
        if (startType != 1 && startType != 6) {
            SplitToggleHelper.getInstance().mStartType = 0;
        }
        return z;
    }

    private void updateMinimizedPosition(SplitLayout splitLayout, int i) {
        Rect rect = this.mStashBounds;
        boolean zAdjustTopOrLeft = adjustTopOrLeft(rect.left < 0 || rect.top < 0);
        boolean zIsLeftRightSplit = splitLayout.isLeftRightSplit();
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        MinimizedSplitManager$$ExternalSyntheticLambda5 minimizedSplitManager$$ExternalSyntheticLambda5 = new MinimizedSplitManager$$ExternalSyntheticLambda5();
        minimizedSplitManager$$ExternalSyntheticLambda5.f$0 = this;
        minimizedSplitManager$$ExternalSyntheticLambda5.f$1 = zIsLeftRightSplit;
        minimizedSplitManager$$ExternalSyntheticLambda5.f$2 = zAdjustTopOrLeft;
        minimizedSplitManager$$ExternalSyntheticLambda5.f$3 = i;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(minimizedSplitManager$$ExternalSyntheticLambda5);
    }

    private void updateStashLeashTargetScale(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo == null) {
            return;
        }
        Configuration configuration = runningTaskInfo.configuration;
        int[] iArr = DividerUtils.HOME_AND_RECENTS;
        this.mStashLeashScale = DividerUtils.isLargeScreen(configuration.smallestScreenWidthDp) ? 0.8f : 1.0f;
    }

    public boolean adjustTopOrLeft(boolean z) {
        int miniStashPos = getMiniStashPos();
        if (z || miniStashPos != 0) {
            return z;
        }
        return true;
    }

    public void buildFinishTransactionForEnterMinimized(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        int enterMinimizedType = SplitToggleHelper.getInstance().getEnterMinimizedType();
        if (isLeashValidForMinimized()) {
            if (enterMinimizedType == 3 || enterMinimizedType == 5 || enterMinimizedType == 1 || enterMinimizedType == 6) {
                this.mSplitLayoutSupplier.get();
                Rect rect = new Rect();
                transaction.reparent(this.mStashStage.mRootLeash, this.mStashRootLeash).setPosition(this.mStashStage.mRootLeash, rect.left, rect.top).setWindowCrop(this.mStashStage.mRootLeash, rect.right, rect.bottom).show(this.mStashStage.mRootLeash).setCornerRadius(this.mStashStage.mRootLeash, this.mCornerRadius);
                LogUtil.debugD(TAG, "buildFinishTransactionForEnterMinimized for type " + DividerConstant.enterMinimizedTypeToString(enterMinimizedType) + " stageBounds " + rect);
            }
        }
    }

    public void enterNormalSplit(boolean z) {
        String str = TAG;
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("enterNormalSplit withAnim=", " mStashStage=", z);
        sbM.append(this.mStashStage);
        Log.d(str, sbM.toString());
        restoreSideStageAlphaIfNeed();
        if (this.mStashStage == null) {
            registerRemoteAnimationsForNormal();
        } else {
            enterNormalSplitUncheck(z);
        }
    }

    public void exitMinimizedSplit(boolean z) {
        String str = TAG;
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("exitMinimizedSplit maximize=", " mStashStage=", z);
        sbM.append(this.mStashStage);
        Log.d(str, sbM.toString());
        Handler handler = this.mHandler;
        if (handler != null && handler.hasMessages(1)) {
            this.mHandler.removeMessages(1);
        }
        if (this.mStashStage == null || !z) {
            SplitScreenStateChangedDispatcher.getInstance().getClass();
            SplitScreenStateChangedDispatcher.notifySplitScreenModeChanged(0.0f, false);
        }
        if (this.mStashStage == null) {
            SplitToggleHelper.getInstance().setPendingEnterSplitTaskId(0);
        } else if (z) {
            lambda$needInterceptInMinimized$2();
        } else {
            clearStashState();
        }
    }

    public int getMiniStashPos() {
        StageTaskListener stageTaskListener = this.mStashStage;
        if (stageTaskListener == null) {
            return -1;
        }
        if (stageTaskListener == this.mSideStage) {
            return this.mStageCoordinator.getSideStagePosition();
        }
        if (stageTaskListener == this.mMainStage) {
            return this.mStageCoordinator.getMainStagePosition();
        }
        return -1;
    }

    public RemoteTransition getMinimizedToNormalRemoteTransition() {
        return new RemoteTransition(SplitScreenUtils.toRemoteTransition(new IRemoteAnimationRunner.Stub() { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.8
            public void onAnimationCancelled() {
            }

            public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, final IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                int iWidth;
                int iHeight;
                boolean z;
                int i2;
                int i3;
                AnimationRunner animationRunner = new AnimationRunner(MinimizedSplitManager.this.mMainExecutor, ShellAnimThread.getExecutor());
                boolean z2 = MinimizedSplitManager.this.mStashBounds.left < 0 || MinimizedSplitManager.this.mStashBounds.top < 0;
                long jMax = MinimizedSplitManager.this.mNormalAnimStartTime > 0 ? Math.max((MinimizedSplitManager.this.mNormalAnimStartTime + 336) - SystemClock.uptimeMillis(), 250L) : 336L;
                int length = remoteAnimationTargetArr.length;
                int i4 = 0;
                while (i4 < length) {
                    RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArr[i4];
                    if (remoteAnimationTarget.mode != 0) {
                        z = z2;
                        i2 = length;
                        i3 = i4;
                    } else {
                        Rect rect = new Rect();
                        Rect rect2 = new Rect(rect);
                        rect2.scale(MinimizedSplitManager.this.mStashLeashScale);
                        if (DividerOrientation.isHorizontalDivision(MinimizedSplitManager.this.mContext)) {
                            iWidth = (rect.width() - rect2.width()) / 2;
                            iHeight = z2 ? (rect.top - rect2.top) + rect.height() : (rect.bottom - rect2.bottom) - rect.height();
                        } else {
                            iWidth = z2 ? rect.width() + (rect.left - rect2.left) : (rect.right - rect2.right) - rect.width();
                            iHeight = (rect.height() - rect2.height()) / 2;
                        }
                        rect2.offset(iWidth, iHeight);
                        z = z2;
                        LogUtil.debugD(MinimizedSplitManager.TAG, "getMinimizedToNormalRemoteTransition:taskId " + remoteAnimationTarget.taskId + " localBounds " + remoteAnimationTarget.localBounds + " position " + remoteAnimationTarget.position + " offsetx " + iWidth + " offsety " + iHeight + " startBounds " + rect2 + " endBounds " + rect + " mStashBounds " + MinimizedSplitManager.this.mStashBounds);
                        SurfaceControl.Transaction transactionAcquire = MinimizedSplitManager.this.mTransactionPool.acquire();
                        transactionAcquire.setAlpha(remoteAnimationTarget.leash, 1.0f);
                        transactionAcquire.setPosition(remoteAnimationTarget.leash, (float) rect2.left, (float) rect2.top);
                        transactionAcquire.setScale(remoteAnimationTarget.leash, (((float) rect2.width()) * 1.0f) / ((float) rect.width()), (((float) rect2.height()) * 1.0f) / ((float) rect.height()));
                        transactionAcquire.apply();
                        StageTaskListener stageTaskListener = MinimizedSplitManager.this.mStashStage;
                        StageTaskListener stageTaskListener2 = MinimizedSplitManager.this.mSideStage;
                        MinimizedSplitManager minimizedSplitManager = MinimizedSplitManager.this;
                        final SurfaceControl surfaceControl = (stageTaskListener == stageTaskListener2 ? minimizedSplitManager.mMainStage : minimizedSplitManager.mSideStage).mRootLeash;
                        transactionAcquire.setPosition(surfaceControl, rect2.left, rect2.top).setScale(surfaceControl, (rect2.width() * 1.0f) / rect.width(), (rect2.height() * 1.0f) / rect.height()).setAlpha(surfaceControl, 1.0f).setVisibility(surfaceControl, true).setCornerRadius(surfaceControl, 0.0f).apply();
                        MinimizedSplitManager.this.mFirstFinishNormalSplitDecorManager = null;
                        final NormalSplitDecorManager normalSplitDecorManager = new NormalSplitDecorManager(remoteAnimationTarget.taskInfo.getConfiguration(), MinimizedSplitManager.this.mContext, surfaceControl, MinimizedSplitManager.this.mTransactionPool, MinimizedSplitManager.this.mSurfaceSession, MinimizedSplitManager.this.mMainExecutor);
                        normalSplitDecorManager.createMaskLeash(rect2, remoteAnimationTarget.taskInfo);
                        RectAnimationSpec rectAnimationSpec = new RectAnimationSpec(rect2, rect);
                        MinimizedSplitManager$$ExternalSyntheticLambda10 minimizedSplitManager$$ExternalSyntheticLambda10 = new MinimizedSplitManager$$ExternalSyntheticLambda10();
                        minimizedSplitManager$$ExternalSyntheticLambda10.f$0 = normalSplitDecorManager;
                        VarHandle.storeStoreFence();
                        rectAnimationSpec.setOnAnimationUpdateListener(minimizedSplitManager$$ExternalSyntheticLambda10);
                        rectAnimationSpec.setInterpolator(new COUIMoveEaseInterpolator());
                        i2 = length;
                        i3 = i4;
                        rectAnimationSpec.setDuration(MinimizedSplitManager.this.getAnimDuration(jMax));
                        new SurfaceAnimator(new StashSurfaceAnimatable(MinimizedSplitManager.this, surfaceControl, new Point(rect.left, rect.top), 1.0f)).startAnimation(transactionAcquire, new Point(rect2.left, rect2.top), rectAnimationSpec, animationRunner);
                        transactionAcquire.apply();
                        MinimizedSplitManager.this.mTransactionPool.release(transactionAcquire);
                        RectAnimationSpec rectAnimationSpec2 = new RectAnimationSpec(rect2, rect);
                        rectAnimationSpec2.setInterpolator(new COUIMoveEaseInterpolator());
                        rectAnimationSpec2.setDuration(MinimizedSplitManager.this.getAnimDuration(jMax));
                        animationRunner.addAnimation(new AnimationAdapter(remoteAnimationTarget.leash, rectAnimationSpec2) { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.8.1
                            @Override // com.android.wm.shell.splitscreen.animation.AnimationAdapter
                            public void onAnimationUpdate(SurfaceControl.Transaction transaction, ValueAnimator valueAnimator) {
                                if (Float.compare(valueAnimator.getAnimatedFraction(), 1.0f) == 0) {
                                    transaction.setCornerRadius(surfaceControl, MinimizedSplitManager.this.mCornerRadius).apply();
                                    NormalSplitDecorManager normalSplitDecorManager2 = MinimizedSplitManager.this.mFirstFinishNormalSplitDecorManager;
                                    AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                                    if (normalSplitDecorManager2 == null) {
                                        MinimizedSplitManager.this.mFirstFinishNormalSplitDecorManager = normalSplitDecorManager;
                                        MinimizedSplitManager.this.mMainExecutor.executeDelayed(MinimizedSplitManager.this.mReleaseNormalSplitDecor, 383L);
                                    } else if (MinimizedSplitManager.this.mFirstFinishNormalSplitDecorManager != normalSplitDecorManager) {
                                        MinimizedSplitManager.this.mMainExecutor.removeCallbacks(MinimizedSplitManager.this.mReleaseNormalSplitDecor);
                                        normalSplitDecorManager.onNormalSplitFinish();
                                        MinimizedSplitManager.this.mFirstFinishNormalSplitDecorManager.onNormalSplitFinish();
                                        MinimizedSplitManager.this.mFirstFinishNormalSplitDecorManager = null;
                                    }
                                }
                                super.onAnimationUpdate(transaction, valueAnimator);
                            }
                        });
                    }
                    i4 = i3 + 1;
                    z2 = z;
                    length = i2;
                }
                for (RemoteAnimationTarget remoteAnimationTarget2 : remoteAnimationTargetArr) {
                    if (remoteAnimationTarget2.mode == 1) {
                        final Rect rect3 = remoteAnimationTarget2.localBounds;
                        CustomAnimationSpec customAnimationSpec = new CustomAnimationSpec(this) { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.8.2
                            @Override // com.android.wm.shell.splitscreen.animation.CustomAnimationSpec
                            public void onApply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl2, float f) {
                                float f2 = 1.0f - (0.19999999f * f);
                                transaction.setScale(surfaceControl2, f2, f2);
                                transaction.setAlpha(surfaceControl2, 1.0f - f);
                                float f3 = 1.0f - f2;
                                transaction.setPosition(surfaceControl2, ((int) (rect3.width() * f3)) / 2, ((int) (rect3.height() * f3)) / 2);
                            }
                        };
                        customAnimationSpec.setInterpolator(Interpolators.TOUCH_RESPONSE);
                        customAnimationSpec.setDuration(MinimizedSplitManager.this.getAnimDuration(jMax));
                        animationRunner.addAnimation(new AnimationAdapter(remoteAnimationTarget2.leash, customAnimationSpec));
                    }
                }
                if (remoteAnimationTargetArr2 != null) {
                    for (RemoteAnimationTarget remoteAnimationTarget3 : remoteAnimationTargetArr2) {
                        int[] iArr = DividerUtils.HOME_AND_RECENTS;
                        final Rect rect4 = new Rect();
                        CustomAnimationSpec customAnimationSpec2 = new CustomAnimationSpec(this) { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.8.3
                            @Override // com.android.wm.shell.splitscreen.animation.CustomAnimationSpec
                            public void onApply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl2, float f) {
                                float f2 = 1.0f - (f * (-0.100000024f));
                                transaction.setScale(surfaceControl2, f2, f2);
                                float f3 = 1.0f - f2;
                                transaction.setPosition(surfaceControl2, ((int) (rect4.width() * f3)) / 2, ((int) (rect4.height() * f3)) / 2);
                            }
                        };
                        customAnimationSpec2.setInterpolator(Interpolators.TOUCH_RESPONSE);
                        customAnimationSpec2.setDuration(MinimizedSplitManager.this.getAnimDuration(jMax));
                        animationRunner.addAnimation(new AnimationAdapter(remoteAnimationTarget3.leash, customAnimationSpec2));
                    }
                }
                animationRunner.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.splitscreen.MinimizedSplitManager.8.4
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback2 = iRemoteAnimationFinishedCallback;
                        if (iRemoteAnimationFinishedCallback2 != null) {
                            try {
                                iRemoteAnimationFinishedCallback2.onAnimationFinished();
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
                animationRunner.start();
            }
        }));
    }

    public String getPkgInMinimized() {
        return this.mPkgInMinimized;
    }

    public StageTaskListener getStashStage() {
        return this.mStashStage;
    }

    public void hookFinishTransactionOnFinish(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        StageTaskListener stashStage;
        if (SplitToggleHelper.getInstance().mIsFoldDevice && DisplayFoldObserver.getInstance().mDisplayFolded && (stashStage = getStashStage()) != null) {
            transaction.reparent(stashStage.mRootLeash, this.mStashRootLeash);
            transaction.setPosition(stashStage.mRootLeash, 0.0f, 0.0f);
        }
    }

    public boolean isEnteringMinimized() {
        return this.mIsEnteringMinimized;
    }

    public boolean isMinimized() {
        return this.isInMinimizedSplit;
    }

    public boolean needInterceptInMinimized(String str, String str2) {
        int i = 0;
        int i2 = 1;
        if (this.isInMinimizedSplit && this.mPkgInMinimized != null) {
            String str3 = TAG;
            StringBuilder sb = new StringBuilder("needInterceptInMinimized mPkgInMinimized=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sb, this.mPkgInMinimized, " targetPkg=", str2, " calledPkg:");
            ExifInterface$$ExternalSyntheticOutline1.m(sb, str, str3);
            if (this.mPkgInMinimized.equals(str2) && !this.mPkgInMinimized.equals(str)) {
                ShellExecutor shellExecutor = this.mMainExecutor;
                MinimizedSplitManager$$ExternalSyntheticLambda2 minimizedSplitManager$$ExternalSyntheticLambda2 = new MinimizedSplitManager$$ExternalSyntheticLambda2(i);
                minimizedSplitManager$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.execute(minimizedSplitManager$$ExternalSyntheticLambda2);
                return true;
            }
            if ("home_key_called".equals(str)) {
                exitAndGoHome();
                return true;
            }
            if ("back_key_called".equals(str)) {
                if (!this.isInBackKeyExitAnim) {
                    this.isInBackKeyExitAnim = true;
                    ShellExecutor shellExecutor2 = this.mMainExecutor;
                    MinimizedSplitManager$$ExternalSyntheticLambda2 minimizedSplitManager$$ExternalSyntheticLambda22 = new MinimizedSplitManager$$ExternalSyntheticLambda2(i2);
                    minimizedSplitManager$$ExternalSyntheticLambda22.f$0 = this;
                    VarHandle.storeStoreFence();
                    shellExecutor2.execute(minimizedSplitManager$$ExternalSyntheticLambda22);
                }
                return true;
            }
            if (isTargetTaskExistInPip(this.mContext, str2)) {
                Log.d(str3, "needInterceptInMinimized: intercept start task in pip");
                ShellExecutor shellExecutor3 = this.mMainExecutor;
                MinimizedSplitManager$$ExternalSyntheticLambda4 minimizedSplitManager$$ExternalSyntheticLambda4 = new MinimizedSplitManager$$ExternalSyntheticLambda4();
                minimizedSplitManager$$ExternalSyntheticLambda4.f$0 = this;
                minimizedSplitManager$$ExternalSyntheticLambda4.f$1 = str2;
                VarHandle.storeStoreFence();
                shellExecutor3.execute(minimizedSplitManager$$ExternalSyntheticLambda4);
                return true;
            }
        }
        if (!this.mIsEnteringMinimized) {
            return false;
        }
        Log.d(TAG, "needInterceptInMinimized: intercept start activity while IsEnteringMinimized.");
        return true;
    }

    public void onFoldedStateChanged(boolean z) {
        swapMiniPositionWhenFolded(z);
    }

    public void onRootTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2) {
        int rotation = runningTaskInfo.configuration.windowConfiguration.getRotation();
        int rotation2 = runningTaskInfo2.configuration.windowConfiguration.getRotation();
        Configuration configuration = runningTaskInfo.configuration;
        int[] iArr = DividerUtils.HOME_AND_RECENTS;
        boolean zIsLargeScreen = DividerUtils.isLargeScreen(configuration.smallestScreenWidthDp);
        boolean zIsLargeScreen2 = DividerUtils.isLargeScreen(runningTaskInfo2.configuration.smallestScreenWidthDp);
        updateStashLeashTargetScale(runningTaskInfo2);
        if (rotation == rotation2 && zIsLargeScreen == zIsLargeScreen2) {
            return;
        }
        SplitLayout splitLayout = this.mSplitLayoutSupplier.get();
        if (this.mStashBounds.isEmpty() || splitLayout == null) {
            return;
        }
        updateMinimizedPosition(splitLayout, rotation2);
    }

    public void onStartTaskToSideStage() {
        setSideStageAlpha(0.0f);
        this.mSideStageIsHiddenTemporary = true;
        this.mNeedToRestoreSideStageAlpha = false;
        LogUtil.debugD(TAG, "onStartTaskToSideStage hide side stage temporary");
    }

    public void onTransitionAnimationComplete() {
        clearStashState();
    }

    public void restoreMinimizedState(SurfaceControl.Transaction transaction) {
        if ((this.isInMinimizedSplit || isEnteringMinimized()) && isLeashValidForMinimized()) {
            this.mSplitLayoutSupplier.get();
            Rect rect = new Rect();
            transaction.reparent(this.mStashStage.mRootLeash, this.mStashRootLeash).setPosition(this.mStashStage.mRootLeash, rect.left, rect.top).setCornerRadius(this.mStashStage.mRootLeash, this.mCornerRadius);
            LogUtil.debugD(TAG, "restoreMinimizedState, stageBounds " + rect);
        }
        if (this.mStageCoordinator.getExtImpl().needRestoreMinimizedState()) {
            this.mStageCoordinator.getExtImpl().setNeedRestoreMinimizedState(false);
        }
    }

    public void restoreSideStageAlphaIfNeed(SurfaceControl.Transaction transaction) {
        if (this.mSideStageIsHiddenTemporary && needToRestoreSideStageAlpha()) {
            this.mSideStageIsHiddenTemporary = false;
            setSideStageAlpha(1.0f, transaction);
            LogUtil.debugD(TAG, "restoreSideStageAlpha");
        }
    }

    public void setDropAnimalStatus(boolean z) {
        this.mIsDropAnimalRun = z;
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        setSplitStashLeashVisible(transactionAcquire, !this.mIsDropAnimalRun);
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
    }

    public void setSplitStashLeashVisible(SurfaceControl.Transaction transaction, boolean z) {
        SurfaceControl surfaceControl = this.mStashRootLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        SurfaceControl surfaceControl2 = this.mStashRootLeash;
        if (z) {
            transaction.show(surfaceControl2);
        } else {
            transaction.hide(surfaceControl2);
        }
    }

    public boolean swapMiniPositionWhenFolded(boolean z) {
        StageCoordinator stageCoordinator;
        int miniStashPos = getMiniStashPos();
        boolean z2 = false;
        if (this.mStashStage != null && (stageCoordinator = this.mStageCoordinator) != null) {
            if (z && miniStashPos == 1 && this.isInMinimizedSplit) {
                stageCoordinator.setSideStagePosition(com.android.wm.shell.common.split.SplitScreenUtils.reverseSplitPosition(stageCoordinator.getSideStagePosition()), null);
                z2 = true;
            }
            String str = TAG;
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("swapMiniPositionWhenFolded  res=", miniStashPos, ",miniPos=", ",isMini=", z2);
            sbM.append(this.isInMinimizedSplit);
            sbM.append(",folded=");
            sbM.append(z);
            LogUtil.debugD(str, sbM.toString());
        }
        return z2;
    }

    public boolean swapMiniPositionWhenTabletDevice() {
        int miniStashPos = getMiniStashPos();
        boolean z = false;
        if (this.mStashStage != null && this.mStageCoordinator != null) {
            boolean z2 = SplitToggleHelper.getInstance().mIsTabletDevice;
            if (z2 && miniStashPos == 1 && this.isInMinimizedSplit) {
                StageCoordinator stageCoordinator = this.mStageCoordinator;
                stageCoordinator.setSideStagePosition(com.android.wm.shell.common.split.SplitScreenUtils.reverseSplitPosition(stageCoordinator.getSideStagePosition()), null);
                z = true;
            }
            String str = TAG;
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("swapMiniPositionWhenTabletDevice  res=", miniStashPos, ",miniPos=", ",isMini=", z);
            sbM.append(this.isInMinimizedSplit);
            sbM.append(",isTabletDevice=");
            sbM.append(z2);
            LogUtil.debugD(str, sbM.toString());
        }
        return z;
    }

    public void updateMinimizedVisibleSize(boolean z) {
        if (this.mHasLargeScreenFeature) {
            MINIMIZED_VISIBLE_SIZE = DividerUtils.dpToPx(z ? this.landscapeMiniVisiableSizeDp : this.portraitMiniVisiableSizeDp, this.mContext.getResources());
        } else {
            MINIMIZED_VISIBLE_SIZE = DividerUtils.dpToPx(this.portraitMiniVisiableSizeDp, this.mContext.getResources());
        }
        String str = TAG;
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("updateMinimizedVisibleSize island=", ",size=", z);
        sbM.append(MINIMIZED_VISIBLE_SIZE);
        LogUtil.debugD(str, sbM.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreSideStageAlphaIfNeed() {
        if (this.mSideStageIsHiddenTemporary) {
            this.mSideStageIsHiddenTemporary = false;
            setSideStageAlpha(1.0f);
            LogUtil.debugD(TAG, "restoreSideStageAlpha");
        }
    }

    private void setSideStageAlpha(float f, SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mSideStage.mRootLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.setAlpha(this.mSideStage.mRootLeash, f);
    }

    public void enterMinimizedSplit(int i) {
        enterMinimizedSplit(i, shouldMinimizedAnim(), SplitToggleHelper.getInstance().getStartType());
    }

    private void animateStashStage(SurfaceControl.Transaction transaction, Rect rect, Rect rect2, boolean z, boolean z2, long j, AnimatorListenerAdapter animatorListenerAdapter) {
        animateStashStage(transaction, rect, rect2, z, z2, j, animatorListenerAdapter, null);
    }

    private void animateStashStage(SurfaceControl.Transaction transaction, Rect rect, Rect rect2, boolean z, long j, AnimatorListenerAdapter animatorListenerAdapter) {
        animateStashStage(transaction, rect, rect2, z, false, j, animatorListenerAdapter);
    }
}
