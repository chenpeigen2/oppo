package com.android.systemui.clipboardoverlay;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.provider.DeviceConfig;
import android.view.View;
import android.view.WindowInsets;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.clipboardoverlay.ClipboardListener;
import com.android.systemui.clipboardoverlay.ClipboardModel;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screenshot.TimeoutHandler;
import com.android.systemui.settings.UserTracker;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ClipboardOverlayController implements ClipboardListener.ClipboardOverlay, ClipboardOverlayView.ClipboardOverlayCallbacks {
    public final ActivityStarter mActivityStarter;
    public final Executor mBgExecutor;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final ClipboardImageLoader mClipboardImageLoader;
    public final ClipboardInputEventReceiver mClipboardInputEventReceiver;
    public final ClipboardLogger mClipboardLogger;
    public ClipboardModel mClipboardModel;
    public final ClipboardOverlayControllerEx mClipboardOverlayControllerEx;
    public final ClipboardOverlayUtils mClipboardUtils;
    public AnonymousClass2 mCloseDialogsReceiver;
    public final Context mContext;
    public Animator mEnterAnimator;
    public Animator mExitAnimator;
    public final IntentCreator mIntentCreator;
    public boolean mIsMinimized;
    public Runnable mOnSessionCompleteListener;
    public ClipboardOverlayController$$ExternalSyntheticLambda13 mOnUiUpdate;
    public AnonymousClass2 mScreenshotReceiver;
    public boolean mShowingUi;
    public final TimeoutHandler mTimeoutHandler;
    public final ClipboardTransitionExecutor mTransitionExecutor;
    public final ClipboardOverlayView mView;
    public final ClipboardOverlayWindow mWindow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.clipboardoverlay.ClipboardOverlayController$4, reason: invalid class name */
    public final class AnonymousClass4 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ClipboardOverlayController this$0;

        public /* synthetic */ AnonymousClass4(ClipboardOverlayController clipboardOverlayController, int i) {
            this.$r8$classId = i;
            this.this$0 = clipboardOverlayController;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i = 0;
            switch (this.$r8$classId) {
                case 0:
                    super.onAnimationEnd(animator);
                    ClipboardOverlayController clipboardOverlayController = this.this$0;
                    if (clipboardOverlayController.mIsMinimized) {
                        ClipboardLogger clipboardLogger = clipboardOverlayController.mClipboardLogger;
                        clipboardLogger.mUiEventLogger.log(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_EXPANDED_FROM_MINIMIZED, 0, clipboardLogger.mClipSource);
                        this.this$0.mIsMinimized = false;
                    }
                    ClipboardOverlayController clipboardOverlayController2 = this.this$0;
                    ClipboardOverlayController$$ExternalSyntheticLambda13 clipboardOverlayController$$ExternalSyntheticLambda13 = new ClipboardOverlayController$$ExternalSyntheticLambda13(1);
                    clipboardOverlayController$$ExternalSyntheticLambda13.f$0 = this;
                    VarHandle.storeStoreFence();
                    clipboardOverlayController2.setExpandedView(clipboardOverlayController$$ExternalSyntheticLambda13);
                    break;
                default:
                    super.onAnimationEnd(animator);
                    ClipboardOverlayController clipboardOverlayController3 = this.this$0;
                    if (clipboardOverlayController3.mIsMinimized && clipboardOverlayController3.mWindow.getWindowInsets().getInsets(WindowInsets.Type.ime()).bottom <= 0) {
                        ClipboardOverlayController clipboardOverlayController4 = this.this$0;
                        Animator animator2 = clipboardOverlayController4.mEnterAnimator;
                        if (animator2 != null && animator2.isRunning()) {
                            clipboardOverlayController4.mEnterAnimator.cancel();
                        }
                        Animator minimizedFadeoutAnimation = clipboardOverlayController4.mView.getMinimizedFadeoutAnimation();
                        clipboardOverlayController4.mEnterAnimator = minimizedFadeoutAnimation;
                        minimizedFadeoutAnimation.addListener(new AnonymousClass4(clipboardOverlayController4, i));
                        clipboardOverlayController4.mEnterAnimator.start();
                    }
                    ClipboardOverlayController$$ExternalSyntheticLambda13 clipboardOverlayController$$ExternalSyntheticLambda132 = this.this$0.mOnUiUpdate;
                    if (clipboardOverlayController$$ExternalSyntheticLambda132 != null) {
                        clipboardOverlayController$$ExternalSyntheticLambda132.run();
                        break;
                    }
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    super.onAnimationStart(animator);
                    this.this$0.mShowingUi = true;
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.clipboardoverlay.ClipboardOverlayController$5, reason: invalid class name */
    public final class AnonymousClass5 extends AnimatorListenerAdapter {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClipboardLogger {
        public String mClipSource;
        public boolean mGuarded;
        public UiEventLogger mUiEventLogger;

        public final void logSessionComplete(UiEventLogger.UiEventEnum uiEventEnum) {
            if (this.mGuarded) {
                return;
            }
            this.mGuarded = true;
            this.mUiEventLogger.log(uiEventEnum, 0, this.mClipSource);
        }

        public void setClipSource(String str) {
            this.mClipSource = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.content.BroadcastReceiver, com.android.systemui.clipboardoverlay.ClipboardOverlayController$2] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.content.BroadcastReceiver, com.android.systemui.clipboardoverlay.ClipboardOverlayController$2] */
    public ClipboardOverlayController(Context context, ClipboardOverlayView clipboardOverlayView, ClipboardOverlayWindow clipboardOverlayWindow, BroadcastDispatcher broadcastDispatcher, BroadcastSender broadcastSender, TimeoutHandler timeoutHandler, ActivityStarter activityStarter, UserTracker userTracker, ClipboardOverlayUtils clipboardOverlayUtils, Executor executor, ClipboardImageLoader clipboardImageLoader, ClipboardTransitionExecutor clipboardTransitionExecutor, ClipboardInputEventReceiver clipboardInputEventReceiver, ClipboardIndicationProvider clipboardIndicationProvider, UiEventLogger uiEventLogger, IntentCreator intentCreator) {
        this.mContext = context;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mClipboardImageLoader = clipboardImageLoader;
        this.mTransitionExecutor = clipboardTransitionExecutor;
        this.mClipboardInputEventReceiver = clipboardInputEventReceiver;
        this.mActivityStarter = activityStarter;
        ClipboardLogger clipboardLogger = new ClipboardLogger();
        final int i = 0;
        clipboardLogger.mGuarded = false;
        clipboardLogger.mUiEventLogger = uiEventLogger;
        VarHandle.storeStoreFence();
        this.mClipboardLogger = clipboardLogger;
        this.mIntentCreator = intentCreator;
        this.mView = clipboardOverlayView;
        this.mWindow = clipboardOverlayWindow;
        clipboardOverlayView.setClipboardOverlayWindow(clipboardOverlayWindow);
        ClipboardOverlayController$$ExternalSyntheticLambda0 clipboardOverlayController$$ExternalSyntheticLambda0 = new ClipboardOverlayController$$ExternalSyntheticLambda0();
        clipboardOverlayController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda1 = new ClipboardOverlayController$$ExternalSyntheticLambda1(i);
        clipboardOverlayController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        clipboardOverlayWindow.mOnKeyboardChangeListener = clipboardOverlayController$$ExternalSyntheticLambda0;
        clipboardOverlayWindow.mOnOrientationChangeListener = clipboardOverlayController$$ExternalSyntheticLambda1;
        View decorView = clipboardOverlayWindow.getDecorView();
        if (!decorView.isAttachedToWindow()) {
            clipboardOverlayWindow.mWindowManager.addView(decorView, clipboardOverlayWindow.mWindowLayoutParams);
            decorView.requestApplyInsets();
        }
        ClipboardOverlayWindow$$ExternalSyntheticLambda0 clipboardOverlayWindow$$ExternalSyntheticLambda0 = new ClipboardOverlayWindow$$ExternalSyntheticLambda0();
        clipboardOverlayWindow$$ExternalSyntheticLambda0.f$0 = clipboardOverlayWindow;
        VarHandle.storeStoreFence();
        clipboardOverlayWindow.withWindowAttached(clipboardOverlayWindow$$ExternalSyntheticLambda0);
        this.mTimeoutHandler = timeoutHandler;
        timeoutHandler.setDefaultTimeoutMillis(6000);
        this.mClipboardUtils = clipboardOverlayUtils;
        ClipboardOverlayControllerEx clipboardOverlayControllerEx = ClipboardOverlayUtils.getClipboardOverlayControllerEx();
        this.mClipboardOverlayControllerEx = clipboardOverlayControllerEx;
        this.mBgExecutor = executor;
        clipboardOverlayView.setCallbacks(this);
        ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda12 = new ClipboardOverlayController$$ExternalSyntheticLambda1(3);
        clipboardOverlayController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        clipboardOverlayWindow.withWindowAttached(clipboardOverlayController$$ExternalSyntheticLambda12);
        ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda13 = new ClipboardOverlayController$$ExternalSyntheticLambda1(4);
        clipboardOverlayController$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        timeoutHandler.setOnTimeoutRunnable(clipboardOverlayController$$ExternalSyntheticLambda13);
        ?? r8 = new BroadcastReceiver(this) { // from class: com.android.systemui.clipboardoverlay.ClipboardOverlayController.2
            public final /* synthetic */ ClipboardOverlayController this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i) {
                    case 0:
                        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                            this.this$0.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_DISMISSED_OTHER, null);
                            break;
                        }
                        break;
                    default:
                        if (this.this$0.mClipboardOverlayControllerEx.getScreenshotAction("com.android.systemui.SCREENSHOT").equals(intent.getAction())) {
                            this.this$0.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_DISMISSED_OTHER, null);
                            break;
                        }
                        break;
                }
            }
        };
        this.mCloseDialogsReceiver = r8;
        broadcastDispatcher.registerReceiver(r8, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        final int i2 = 1;
        ?? r82 = new BroadcastReceiver(this) { // from class: com.android.systemui.clipboardoverlay.ClipboardOverlayController.2
            public final /* synthetic */ ClipboardOverlayController this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i2) {
                    case 0:
                        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                            this.this$0.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_DISMISSED_OTHER, null);
                            break;
                        }
                        break;
                    default:
                        if (this.this$0.mClipboardOverlayControllerEx.getScreenshotAction("com.android.systemui.SCREENSHOT").equals(intent.getAction())) {
                            this.this$0.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_DISMISSED_OTHER, null);
                            break;
                        }
                        break;
                }
            }
        };
        this.mScreenshotReceiver = r82;
        broadcastDispatcher.registerReceiver(r82, new IntentFilter(clipboardOverlayControllerEx.getScreenshotAction("com.android.systemui.SCREENSHOT")), null, null, 2, clipboardOverlayControllerEx.getPermission("com.android.systemui.permission.SELF"));
        ClipboardOverlayController$$ExternalSyntheticLambda7 clipboardOverlayController$$ExternalSyntheticLambda7 = new ClipboardOverlayController$$ExternalSyntheticLambda7();
        clipboardOverlayController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        clipboardInputEventReceiver.monitorOutsideTouches(clipboardOverlayController$$ExternalSyntheticLambda7);
        broadcastSender.sendBroadcast(new Intent("com.android.systemui.COPY"), clipboardOverlayControllerEx.getPermission("com.android.systemui.permission.SELF"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExpandedView(Runnable runnable) {
        ClipboardModel clipboardModel = this.mClipboardModel;
        ClipboardOverlayView clipboardOverlayView = this.mView;
        int i = 0;
        clipboardOverlayView.setMinimized(false);
        ClipboardModel.Type type = clipboardModel.getType();
        boolean z = clipboardModel.isRemote;
        boolean z2 = clipboardModel.isSensitive;
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            if ((z || DeviceConfig.getBoolean("systemui", "clipboard_overlay_show_actions", false)) && clipboardModel.getTextLinks() != null) {
                Executor executor = this.mBgExecutor;
                ClipboardOverlayController$$ExternalSyntheticLambda9 clipboardOverlayController$$ExternalSyntheticLambda9 = new ClipboardOverlayController$$ExternalSyntheticLambda9(i);
                clipboardOverlayController$$ExternalSyntheticLambda9.f$0 = this;
                clipboardOverlayController$$ExternalSyntheticLambda9.f$1 = clipboardModel;
                VarHandle.storeStoreFence();
                executor.execute(clipboardOverlayController$$ExternalSyntheticLambda9);
            }
            if (z2) {
                clipboardOverlayView.showTextPreview(this.mContext.getString(R.string.clipboard_asterisks), true);
            } else {
                clipboardOverlayView.showTextPreview(clipboardModel.getText().toString(), false);
            }
            clipboardOverlayView.setEditAccessibilityAction(true);
            runnable.run();
        } else if (iOrdinal == 1) {
            clipboardOverlayView.setEditAccessibilityAction(true);
            if (z2) {
                clipboardOverlayView.showImagePreview(null);
                runnable.run();
            } else {
                Uri uri = clipboardModel.getUri();
                ClipboardOverlayController$$ExternalSyntheticLambda6 clipboardOverlayController$$ExternalSyntheticLambda6 = new ClipboardOverlayController$$ExternalSyntheticLambda6();
                clipboardOverlayController$$ExternalSyntheticLambda6.f$0 = this;
                clipboardOverlayController$$ExternalSyntheticLambda6.f$1 = runnable;
                VarHandle.storeStoreFence();
                this.mClipboardImageLoader.loadAsync(uri, clipboardOverlayController$$ExternalSyntheticLambda6);
            }
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            clipboardOverlayView.showDefaultTextPreview();
            runnable.run();
        }
        if (!z) {
            if (this.mContext.getPackageManager().resolveActivity(this.mIntentCreator.getRemoteCopyIntent(clipboardModel.getClipData(), this.mContext), PackageManager.ResolveInfoFlags.of(0L)) != null) {
                clipboardOverlayView.setRemoteCopyVisibility(true);
            } else {
                clipboardOverlayView.setRemoteCopyVisibility(false);
            }
        }
        clipboardModel.getType();
        ClipboardModel.Type type2 = ClipboardModel.Type.TEXT;
    }

    public final Animator animateIn() {
        Animator animator = this.mEnterAnimator;
        if (animator != null && animator.isRunning()) {
            return this.mEnterAnimator;
        }
        Animator enterAnimation = this.mView.getEnterAnimation();
        this.mEnterAnimator = enterAnimation;
        enterAnimation.addListener(new AnonymousClass4(this, 1));
        this.mEnterAnimator.start();
        return this.mEnterAnimator;
    }

    public final void finish(final ClipboardOverlayEvent clipboardOverlayEvent, final Intent intent) {
        Animator animator = this.mExitAnimator;
        if (animator == null || !animator.isRunning()) {
            Animator exitAnimation = this.mView.getExitAnimation();
            this.mExitAnimator = exitAnimation;
            exitAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.clipboardoverlay.ClipboardOverlayController.7
                public boolean mCancelled;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    super.onAnimationCancel(animator2);
                    this.mCancelled = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    super.onAnimationEnd(animator2);
                    if (this.mCancelled) {
                        return;
                    }
                    ClipboardOverlayController.this.mClipboardLogger.logSessionComplete(clipboardOverlayEvent);
                    Intent intent2 = intent;
                    if (intent2 != null) {
                        ClipboardOverlayController.this.mContext.startActivity(intent2);
                    }
                    ClipboardOverlayController.this.hideImmediate();
                }
            });
            this.mExitAnimator.start();
        }
    }

    public final void finishWithSharedTransition(ClipboardOverlayEvent clipboardOverlayEvent, Intent intent) {
        Animator animator = this.mExitAnimator;
        if (animator == null || !animator.isRunning()) {
            this.mClipboardLogger.logSessionComplete(clipboardOverlayEvent);
            ClipboardOverlayView clipboardOverlayView = this.mView;
            Animator fadeOutAnimation = clipboardOverlayView.getFadeOutAnimation();
            this.mExitAnimator = fadeOutAnimation;
            fadeOutAnimation.start();
            View preview = clipboardOverlayView.getPreview();
            ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda1 = new ClipboardOverlayController$$ExternalSyntheticLambda1(5);
            clipboardOverlayController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mTransitionExecutor.startSharedTransition(this.mWindow, preview, intent, clipboardOverlayController$$ExternalSyntheticLambda1);
        }
    }

    public final void hideImmediate() {
        this.mClipboardOverlayControllerEx.dismissTooltip();
        this.mTimeoutHandler.removeMessages(2);
        ClipboardOverlayWindow clipboardOverlayWindow = this.mWindow;
        View viewPeekDecorView = clipboardOverlayWindow.peekDecorView();
        if (viewPeekDecorView != null && viewPeekDecorView.isAttachedToWindow()) {
            clipboardOverlayWindow.mWindowManager.removeViewImmediate(viewPeekDecorView);
        }
        AnonymousClass2 anonymousClass2 = this.mCloseDialogsReceiver;
        BroadcastDispatcher broadcastDispatcher = this.mBroadcastDispatcher;
        if (anonymousClass2 != null) {
            broadcastDispatcher.unregisterReceiver(anonymousClass2);
            this.mCloseDialogsReceiver = null;
        }
        AnonymousClass2 anonymousClass22 = this.mScreenshotReceiver;
        if (anonymousClass22 != null) {
            broadcastDispatcher.unregisterReceiver(anonymousClass22);
            this.mScreenshotReceiver = null;
        }
        this.mClipboardInputEventReceiver.dispose();
        Runnable runnable = this.mOnSessionCompleteListener;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.screenshot.DraggableConstraintLayout.SwipeDismissCallbacks
    public final void onDismissComplete() {
        hideImmediate();
    }

    @VisibleForTesting
    public void onInsetsChanged(WindowInsets windowInsets, int i) {
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_COMMON, "ClipboardOverlayCtrlr", new StringBuilder("onInsetsChanged"), this.mIsMinimized);
        ClipboardOverlayView clipboardOverlayView = this.mView;
        clipboardOverlayView.setInsets(windowInsets, i);
        if (windowInsets.getInsets(WindowInsets.Type.ime()).bottom <= 0 || this.mIsMinimized) {
            return;
        }
        LogUtil.i(LogUtil.TAG_COMMON, "ClipboardOverlayCtrlr", "shouldShowMinimized bottom > 0");
        this.mIsMinimized = true;
        clipboardOverlayView.setMinimized(true);
    }

    @Override // com.android.systemui.screenshot.DraggableConstraintLayout.SwipeDismissCallbacks
    public final void onInteraction() {
        if (this.mClipboardModel.isRemote) {
            return;
        }
        this.mTimeoutHandler.resetTimeout();
    }

    @Override // com.android.systemui.screenshot.DraggableConstraintLayout.SwipeDismissCallbacks
    public final void onSwipeDismissInitiated(Animator animator) {
        Animator animator2 = this.mExitAnimator;
        if (animator2 != null && animator2.isRunning()) {
            this.mExitAnimator.cancel();
        }
        this.mExitAnimator = animator;
        this.mClipboardLogger.logSessionComplete(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_SWIPE_DISMISSED);
    }

    public final void setClipData(ClipData clipData, String str) {
        this.mClipboardOverlayControllerEx.logClipSource(str);
        ClipboardModel clipboardModelFromClipData = ClipboardModel.fromClipData(this.mContext, this.mClipboardUtils, clipData, str);
        Animator animator = this.mExitAnimator;
        int i = 1;
        boolean z = animator != null && animator.isRunning();
        if (z) {
            this.mExitAnimator.cancel();
        }
        boolean z2 = !clipboardModelFromClipData.dataMatches(this.mClipboardModel) || z;
        this.mClipboardModel = clipboardModelFromClipData;
        String source = clipboardModelFromClipData.getSource();
        ClipboardLogger clipboardLogger = this.mClipboardLogger;
        clipboardLogger.setClipSource(source);
        TimeoutHandler timeoutHandler = this.mTimeoutHandler;
        if (z2) {
            this.mShowingUi = false;
            ClipboardOverlayView clipboardOverlayView = this.mView;
            clipboardOverlayView.setTranslationX(0.0f);
            clipboardOverlayView.setAlpha(0.0f);
            clipboardOverlayView.mShareChip.setVisibility(8);
            clipboardOverlayView.mRemoteCopyChip.setVisibility(8);
            clipboardOverlayView.setEditAccessibilityAction(false);
            ArrayList arrayList = clipboardOverlayView.mActionChips;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                clipboardOverlayView.mActionContainer.removeView((View) obj);
            }
            clipboardOverlayView.mActionChips.clear();
            clipboardOverlayView.mMaxLines = 0;
            timeoutHandler.removeMessages(2);
            clipboardLogger.mGuarded = false;
            clipboardLogger.mClipSource = null;
            clipboardLogger.setClipSource(this.mClipboardModel.getSource());
            if (this.mWindow.getWindowInsets().getInsets(WindowInsets.Type.ime()).bottom > 0) {
                clipboardLogger.mUiEventLogger.log(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_SHOWN_MINIMIZED, 0, clipboardLogger.mClipSource);
                this.mIsMinimized = true;
                clipboardOverlayView.setMinimized(true);
                this.mClipboardModel.getType();
                animateIn().addListener(new AnonymousClass5());
            } else {
                clipboardLogger.mUiEventLogger.log(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_SHOWN_EXPANDED, 0, clipboardLogger.mClipSource);
                ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda1 = new ClipboardOverlayController$$ExternalSyntheticLambda1(i);
                clipboardOverlayController$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                setExpandedView(clipboardOverlayController$$ExternalSyntheticLambda1);
            }
        } else if (!this.mIsMinimized) {
            setExpandedView(new ClipboardOverlayController$$ExternalSyntheticLambda12());
        }
        if (this.mClipboardModel.isRemote) {
            timeoutHandler.removeMessages(2);
            this.mOnUiUpdate = null;
            return;
        }
        Objects.requireNonNull(timeoutHandler);
        ClipboardOverlayController$$ExternalSyntheticLambda13 clipboardOverlayController$$ExternalSyntheticLambda13 = new ClipboardOverlayController$$ExternalSyntheticLambda13(0);
        clipboardOverlayController$$ExternalSyntheticLambda13.f$0 = timeoutHandler;
        VarHandle.storeStoreFence();
        this.mOnUiUpdate = clipboardOverlayController$$ExternalSyntheticLambda13;
        clipboardOverlayController$$ExternalSyntheticLambda13.run();
    }

    @Override // com.android.systemui.clipboardoverlay.ClipboardListener.ClipboardOverlay
    public void setOnSessionCompleteListener(Runnable runnable) {
        this.mOnSessionCompleteListener = runnable;
    }
}
