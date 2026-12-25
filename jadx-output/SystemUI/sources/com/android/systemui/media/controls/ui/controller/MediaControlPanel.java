package com.android.systemui.media.controls.ui.controller;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.app.WallpaperColors;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageButton;
import android.window.WindowAnimationState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.GhostedViewTransitionAnimatorController;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.widgets.CommunalTransitionAnimatorController;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.SuggestedMediaDeviceData;
import com.android.systemui.media.controls.ui.MediaControlPanelExt;
import com.android.systemui.media.controls.ui.animation.ColorSchemeTransition;
import com.android.systemui.media.controls.ui.animation.MediaColorSchemesKt;
import com.android.systemui.media.controls.ui.animation.MetadataAnimationHandler;
import com.android.systemui.media.controls.ui.binder.SeekBarObserver;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.surfaceeffects.core.ripple.RippleAnimationConfig;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseAnimationConfig;
import com.android.systemui.surfaceeffects.view.PaintDrawCallback;
import com.android.systemui.surfaceeffects.view.loadingeffect.LoadingEffect;
import com.android.systemui.surfaceeffects.view.loadingeffect.LoadingEffectView;
import com.android.systemui.surfaceeffects.view.ripple.MultiRippleController;
import com.android.systemui.surfaceeffects.view.ripple.RippleAnimation;
import com.android.systemui.util.ColorUtilKt;
import com.android.systemui.util.animation.TransitionLayout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class MediaControlPanel {
    public static final List SEMANTIC_ACTIONS_ALL;
    public static final List SEMANTIC_ACTIONS_COMPACT;
    public static final List SEMANTIC_ACTIONS_HIDE_WHEN_SCRUBBING;
    public static final Intent SETTINGS_INTENT = new Intent("android.settings.ACTION_MEDIA_CONTROLS_SETTINGS");

    @VisibleForTesting
    static final long TURBULENCE_NOISE_PLAY_DURATION = 7500;
    public final ActivityIntentHelper mActivityIntentHelper;
    public final ActivityStarter mActivityStarter;
    public final Executor mBackgroundExecutor;
    public boolean mButtonClicked;
    public ColorSchemeTransition mColorSchemeTransition;
    public final CommunalTransitionAnimatorController.Factory mCommunalAnimationControllerFactory;
    public final CommunalSceneInteractor mCommunalSceneInteractor;
    public final MediaControlPanel$$ExternalSyntheticLambda2 mContentDescriptionListener;
    public final Context mContext;
    public MediaController mController;
    public final MediaControlPanel$$ExternalSyntheticLambda2 mEnabledChangeListener;
    public final MediaControlPanelExt mExt;
    public final FalsingManager mFalsingManager;
    public final GlobalSettings mGlobalSettings;
    public InstanceId mInstanceId;
    public String mKey;
    public final KeyguardStateController mKeyguardStateController;
    public LoadingEffect mLoadingEffect;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final MediaUiEventLogger mLogger;
    public final DelayableExecutor mMainExecutor;
    public final MediaCarouselController mMediaCarouselController;
    public MediaData mMediaData;
    public final Lazy mMediaDataManagerLazy;
    public final MediaOutputDialogManager mMediaOutputDialogManager;
    public final MediaViewController mMediaViewController;
    public MediaViewHolder mMediaViewHolder;
    public MetadataAnimationHandler mMetadataAnimationHandler;
    public MultiRippleController mMultiRippleController;
    public final AnonymousClass1 mNoiseDrawCallback;
    public Runnable mOnSuggestionSpaceVisibleRunnable;
    public String mPackageName;
    public final MediaControlPanel$$ExternalSyntheticLambda2 mScrubbingChangeListener;
    public SeekBarObserver mSeekBarObserver;
    public final SeekBarViewModel mSeekBarViewModel;
    public final AnonymousClass1 mStateChangedCallback;
    public MediaSession.Token mToken;
    public TurbulenceNoiseAnimationConfig mTurbulenceNoiseAnimationConfig;
    public boolean mWasPlaying;
    public int mUid = -1;
    public Drawable mPrevArtwork = null;
    public boolean mIsArtworkBound = false;
    public int mArtworkBoundId = 0;
    public int mArtworkNextBindRequestId = 0;
    public boolean mPageArrowsVisible = false;
    public boolean mIsScrubbing = false;
    public boolean mIsSeekBarEnabled = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaControlPanel$1, reason: invalid class name */
    public final class AnonymousClass1 implements PaintDrawCallback, LoadingEffect.AnimationStateChangedCallback {
        public /* synthetic */ MediaControlPanel this$0;

        @Override // com.android.systemui.surfaceeffects.view.PaintDrawCallback
        public void onDraw(Paint paint) {
            this.this$0.mMediaViewHolder.getLoadingEffectView().draw(paint);
        }

        @Override // com.android.systemui.surfaceeffects.view.loadingeffect.LoadingEffect.AnimationStateChangedCallback
        public void onStateChanged(LoadingEffect.AnimationState animationState, LoadingEffect.AnimationState animationState2) {
            LoadingEffectView loadingEffectView = this.this$0.mMediaViewHolder.getLoadingEffectView();
            if (animationState2 == LoadingEffect.AnimationState.NOT_PLAYING) {
                loadingEffectView.setVisibility(4);
            } else {
                loadingEffectView.setVisibility(0);
            }
        }
    }

    static {
        Integer numValueOf = Integer.valueOf(R.id.actionPlayPause);
        Integer numValueOf2 = Integer.valueOf(R.id.actionPrev);
        Integer numValueOf3 = Integer.valueOf(R.id.actionNext);
        SEMANTIC_ACTIONS_COMPACT = List.of(numValueOf, numValueOf2, numValueOf3);
        SEMANTIC_ACTIONS_HIDE_WHEN_SCRUBBING = List.of(numValueOf2, numValueOf3);
        SEMANTIC_ACTIONS_ALL = List.of(numValueOf, numValueOf2, numValueOf3, Integer.valueOf(R.id.action0), Integer.valueOf(R.id.action1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaControlPanel(Context context, Executor executor, DelayableExecutor delayableExecutor, ActivityStarter activityStarter, BroadcastSender broadcastSender, MediaViewController mediaViewController, SeekBarViewModel seekBarViewModel, Lazy lazy, MediaOutputDialogManager mediaOutputDialogManager, MediaCarouselController mediaCarouselController, FalsingManager falsingManager, MediaUiEventLogger mediaUiEventLogger, KeyguardStateController keyguardStateController, ActivityIntentHelper activityIntentHelper, CommunalSceneInteractor communalSceneInteractor, NotificationLockscreenUserManager notificationLockscreenUserManager, GlobalSettings globalSettings, MediaControlPanelExt mediaControlPanelExt, CommunalTransitionAnimatorController.Factory factory) {
        MediaControlPanel$$ExternalSyntheticLambda2 mediaControlPanel$$ExternalSyntheticLambda2 = new MediaControlPanel$$ExternalSyntheticLambda2();
        mediaControlPanel$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mScrubbingChangeListener = mediaControlPanel$$ExternalSyntheticLambda2;
        MediaControlPanel$$ExternalSyntheticLambda2 mediaControlPanel$$ExternalSyntheticLambda22 = new MediaControlPanel$$ExternalSyntheticLambda2();
        mediaControlPanel$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mEnabledChangeListener = mediaControlPanel$$ExternalSyntheticLambda22;
        MediaControlPanel$$ExternalSyntheticLambda2 mediaControlPanel$$ExternalSyntheticLambda23 = new MediaControlPanel$$ExternalSyntheticLambda2();
        mediaControlPanel$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        this.mContentDescriptionListener = mediaControlPanel$$ExternalSyntheticLambda23;
        this.mWasPlaying = false;
        this.mButtonClicked = false;
        this.mOnSuggestionSpaceVisibleRunnable = null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNoiseDrawCallback = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1();
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateChangedCallback = anonymousClass12;
        this.mContext = context;
        this.mBackgroundExecutor = executor;
        this.mMainExecutor = delayableExecutor;
        this.mActivityStarter = activityStarter;
        this.mSeekBarViewModel = seekBarViewModel;
        this.mMediaViewController = mediaViewController;
        this.mMediaDataManagerLazy = lazy;
        this.mMediaOutputDialogManager = mediaOutputDialogManager;
        this.mMediaCarouselController = mediaCarouselController;
        this.mFalsingManager = falsingManager;
        this.mLogger = mediaUiEventLogger;
        this.mKeyguardStateController = keyguardStateController;
        this.mActivityIntentHelper = activityIntentHelper;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mCommunalSceneInteractor = communalSceneInteractor;
        this.mCommunalAnimationControllerFactory = factory;
        MediaControlPanel$$ExternalSyntheticLambda5 mediaControlPanel$$ExternalSyntheticLambda5 = new MediaControlPanel$$ExternalSyntheticLambda5(0 == true ? 1 : 0);
        mediaControlPanel$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        seekBarViewModel.setLogSeek(mediaControlPanel$$ExternalSyntheticLambda5);
        this.mGlobalSettings = globalSettings;
        SeekBarObserver seekBarObserver = this.mSeekBarObserver;
        if (seekBarObserver != null) {
            seekBarObserver.setAnimationEnabled(globalSettings.getFloat(VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f) > 0.0f);
        }
        this.mExt = mediaControlPanelExt;
        mediaControlPanelExt.bind(this);
    }

    private int getSeekBarVisibility() {
        return this.mIsSeekBarEnabled ? 0 : 4;
    }

    public static void scaleTransitionDrawableLayer(TransitionDrawable transitionDrawable, int i, int i2, int i3) {
        Drawable drawable = transitionDrawable.getDrawable(i);
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Pair pair = new Pair(Integer.valueOf(intrinsicWidth), Integer.valueOf(intrinsicHeight));
        Pair pair2 = new Pair(Integer.valueOf(i2), Integer.valueOf(i3));
        float fIntValue = ((Integer) pair.first).intValue();
        float fIntValue2 = ((Integer) pair.second).intValue();
        float fIntValue3 = ((Integer) pair2.first).intValue();
        float fIntValue4 = ((Integer) pair2.second).intValue();
        float f = (fIntValue == 0.0f || fIntValue2 == 0.0f || fIntValue3 == 0.0f || fIntValue4 == 0.0f) ? 0.0f : fIntValue / fIntValue2 > fIntValue3 / fIntValue4 ? fIntValue4 / fIntValue2 : fIntValue3 / fIntValue;
        if (f == 0.0f) {
            return;
        }
        transitionDrawable.setLayerSize(i, (int) (intrinsicWidth * f), (int) (f * intrinsicHeight));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsScrubbing(boolean z) {
        MediaData mediaData = this.mMediaData;
        if (mediaData == null || mediaData.getSemanticActions() == null || z == this.mIsScrubbing) {
            return;
        }
        this.mIsScrubbing = z;
        if (this.mExt.isOplusLogic()) {
            return;
        }
        MediaControlPanel$$ExternalSyntheticLambda1 mediaControlPanel$$ExternalSyntheticLambda1 = new MediaControlPanel$$ExternalSyntheticLambda1(1);
        mediaControlPanel$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.mMainExecutor).execute(mediaControlPanel$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsSeekBarEnabled(boolean z) {
        if (z == this.mIsSeekBarEnabled) {
            return;
        }
        this.mIsSeekBarEnabled = z;
        ConstraintSet expandedLayout = this.mMediaViewController.getExpandedLayout();
        expandedLayout.setVisibility(R.id.media_progress_bar, 0);
        expandedLayout.setAlpha(R.id.media_progress_bar, 1.0f);
        MediaControlPanel$$ExternalSyntheticLambda1 mediaControlPanel$$ExternalSyntheticLambda1 = new MediaControlPanel$$ExternalSyntheticLambda1(0);
        mediaControlPanel$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.mMainExecutor).execute(mediaControlPanel$$ExternalSyntheticLambda1);
    }

    private void setSuggestionClickListener(SuggestedMediaDeviceData suggestedMediaDeviceData) {
        ViewGroup deviceSuggestionContainer = this.mMediaViewHolder.getDeviceSuggestionContainer();
        int connectionState = suggestedMediaDeviceData.getConnectionState();
        int i = 0;
        if (connectionState != 2 && connectionState != 3) {
            deviceSuggestionContainer.setOnClickListener(null);
            deviceSuggestionContainer.setClickable(false);
            return;
        }
        deviceSuggestionContainer.setClickable(true);
        MediaControlPanel$$ExternalSyntheticLambda0 mediaControlPanel$$ExternalSyntheticLambda0 = new MediaControlPanel$$ExternalSyntheticLambda0(i);
        mediaControlPanel$$ExternalSyntheticLambda0.f$0 = suggestedMediaDeviceData;
        VarHandle.storeStoreFence();
        deviceSuggestionContainer.setOnClickListener(mediaControlPanel$$ExternalSyntheticLambda0);
    }

    private void setSuggestionIcon(SuggestedMediaDeviceData suggestedMediaDeviceData) {
        int connectionState = suggestedMediaDeviceData.getConnectionState();
        if (connectionState == 1 || connectionState == 5) {
            this.mMediaViewHolder.getDeviceSuggestionIcon().setVisibility(8);
            this.mMediaViewHolder.getDeviceSuggestionConnectingIcon().setVisibility(0);
        } else {
            this.mMediaViewHolder.getDeviceSuggestionConnectingIcon().setVisibility(8);
            this.mMediaViewHolder.getDeviceSuggestionIcon().setImageDrawable(suggestedMediaDeviceData.getIcon());
            this.mMediaViewHolder.getDeviceSuggestionIcon().setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setSuggestionText(com.android.systemui.media.controls.shared.model.SuggestedMediaDeviceData r3) {
        /*
            r2 = this;
            int r0 = r3.getConnectionState()
            r1 = 1
            if (r0 == r1) goto L33
            r1 = 2
            if (r0 == r1) goto L33
            r1 = 3
            if (r0 == r1) goto L29
            r1 = 5
            if (r0 == r1) goto L33
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid media device state for suggestion: "
            r0.<init>(r1)
            int r3 = r3.getConnectionState()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "MediaControlPanel"
            android.util.Log.wtf(r0, r3)
            r3 = 0
            goto L44
        L29:
            android.content.Context r3 = r2.mContext
            r0 = 2131954577(0x7f130b91, float:1.9545657E38)
            java.lang.String r3 = r3.getString(r0)
            goto L44
        L33:
            android.content.Context r0 = r2.mContext
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r1 = 2131954576(0x7f130b90, float:1.9545655E38)
            java.lang.String r3 = r0.getString(r1, r3)
        L44:
            com.android.systemui.media.controls.ui.view.MediaViewHolder r2 = r2.mMediaViewHolder
            android.widget.TextView r2 = r2.getDeviceSuggestionText()
            r2.setText(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaControlPanel.setSuggestionText(com.android.systemui.media.controls.shared.model.SuggestedMediaDeviceData):void");
    }

    public static void setVisibleAndAlpha(ConstraintSet constraintSet, int i, boolean z, int i2) {
        if (z) {
            i2 = 0;
        }
        constraintSet.setVisibility(i, i2);
        constraintSet.setAlpha(i, z ? 1.0f : 0.0f);
    }

    @VisibleForTesting
    public LayerDrawable addGradientToPlayerAlbum(Icon icon, ColorScheme colorScheme, int i, int i2) {
        Drawable scaledBackground = getScaledBackground(icon, i, i2);
        GradientDrawable gradientDrawable = (GradientDrawable) this.mContext.getDrawable(R.drawable.qs_media_scrim).mutate();
        int iBackgroundFromScheme = MediaColorSchemesKt.backgroundFromScheme(colorScheme);
        gradientDrawable.setColors(new int[]{ColorUtilKt.getColorWithAlpha(0.65f, iBackgroundFromScheme), ColorUtilKt.getColorWithAlpha(0.75f, iBackgroundFromScheme)});
        return new LayerDrawable(new Drawable[]{scaledBackground, gradientDrawable});
    }

    public final void bindButtonCommon(ImageButton imageButton, MediaAction mediaAction) {
        if (mediaAction == null) {
            imageButton.setImageDrawable(null);
            imageButton.setContentDescription(null);
            imageButton.setEnabled(false);
            imageButton.setBackground(null);
            return;
        }
        Drawable icon = mediaAction.getIcon();
        imageButton.setImageDrawable(icon);
        this.mExt.initButtonColor(imageButton, this.mContext.getColor(R.color.coui_color_primary_neutral));
        imageButton.setContentDescription(mediaAction.getContentDescription());
        Drawable background = mediaAction.getBackground();
        imageButton.setBackground(background);
        Runnable action = mediaAction.getAction();
        if (action == null) {
            imageButton.setEnabled(false);
            return;
        }
        imageButton.setEnabled(true);
        MediaControlPanel$$ExternalSyntheticLambda23 mediaControlPanel$$ExternalSyntheticLambda23 = new MediaControlPanel$$ExternalSyntheticLambda23();
        mediaControlPanel$$ExternalSyntheticLambda23.f$0 = this;
        mediaControlPanel$$ExternalSyntheticLambda23.f$1 = imageButton;
        mediaControlPanel$$ExternalSyntheticLambda23.f$2 = mediaAction;
        mediaControlPanel$$ExternalSyntheticLambda23.f$3 = action;
        mediaControlPanel$$ExternalSyntheticLambda23.f$4 = icon;
        mediaControlPanel$$ExternalSyntheticLambda23.f$5 = background;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(mediaControlPanel$$ExternalSyntheticLambda23);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0398  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindPlayer(com.android.systemui.media.controls.shared.model.MediaData r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 1400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaControlPanel.bindPlayer(com.android.systemui.media.controls.shared.model.MediaData, java.lang.String):void");
    }

    public final void bindPlayerContentDescription(MediaData mediaData) {
        MediaViewHolder mediaViewHolder = this.mMediaViewHolder;
        if (mediaViewHolder == null) {
            return;
        }
        this.mMediaViewHolder.getPlayer().setContentDescription(this.mMediaViewController.isGutsVisible ? mediaViewHolder.getGutsViewHolder().getGutsText().getText() : mediaData != null ? this.mContext.getString(R.string.controls_media_playing_item_description, mediaData.getSong(), mediaData.getArtist(), mediaData.getApp()) : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindScrubbingTime(com.android.systemui.media.controls.shared.model.MediaData r6) {
        /*
            r5 = this;
            com.android.systemui.media.controls.ui.MediaControlPanelExt r0 = r5.mExt
            com.android.systemui.media.controls.ui.view.MediaViewHolder r1 = r5.mMediaViewHolder
            boolean r0 = r0.updateScrubbingTimeVisibility(r1)
            if (r0 == 0) goto Lb
            return
        Lb:
            com.android.systemui.media.controls.ui.controller.MediaViewController r0 = r5.mMediaViewController
            androidx.constraintlayout.widget.ConstraintSet r0 = r0.getExpandedLayout()
            com.android.systemui.media.controls.ui.view.MediaViewHolder r1 = r5.mMediaViewHolder
            android.widget.TextView r1 = r1.getScrubbingElapsedTimeView()
            int r1 = r1.getId()
            com.android.systemui.media.controls.ui.view.MediaViewHolder r2 = r5.mMediaViewHolder
            android.widget.TextView r2 = r2.getScrubbingTotalTimeView()
            int r2 = r2.getId()
            com.android.systemui.media.controls.shared.model.MediaButton r6 = r6.getSemanticActions()
            if (r6 == 0) goto L47
            java.util.List r3 = com.android.systemui.media.controls.ui.controller.MediaControlPanel.SEMANTIC_ACTIONS_HIDE_WHEN_SCRUBBING
            java.util.stream.Stream r3 = r3.stream()
            com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda20 r4 = new com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda20
            r4.<init>()
            r4.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            boolean r6 = r3.allMatch(r4)
            if (r6 == 0) goto L47
            boolean r5 = r5.mIsScrubbing
            if (r5 == 0) goto L47
            r5 = 1
            goto L48
        L47:
            r5 = 0
        L48:
            setVisibleAndAlpha(r0, r1, r5)
            r6 = 8
            setVisibleAndAlpha(r0, r2, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaControlPanel.bindScrubbingTime(com.android.systemui.media.controls.shared.model.MediaData):void");
    }

    public final ActivityTransitionAnimator.Controller buildLaunchAnimatorController(TransitionLayout transitionLayout) {
        if (!(transitionLayout.getParent() instanceof ViewGroup)) {
            Log.wtf("MediaControlPanel", "Skipping player animation as it is not attached to a ViewGroup", new Exception());
            return null;
        }
        GhostedViewTransitionAnimatorController ghostedViewTransitionAnimatorController = new GhostedViewTransitionAnimatorController(transitionLayout) { // from class: com.android.systemui.media.controls.ui.controller.MediaControlPanel.3
            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
                return super.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCouiInterpolators() {
                return super.getCouiInterpolators();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
            public /* bridge */ /* synthetic */ float[] getCouiSpringConfig() {
                return super.getCouiSpringConfig();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController
            public float getCurrentBottomCornerRadius() {
                return getCurrentTopCornerRadius();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController
            public float getCurrentTopCornerRadius() {
                return MediaControlPanel.this.mContext.getResources().getDimension(R.dimen.notification_corner_radius);
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCustomInterpolators() {
                return super.getCustomInterpolators();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ TransitionAnimator.SpringParams getCustomSpringParams() {
                return super.getCustomSpringParams();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ TransitionAnimator.SpringTimings getCustomSpringTimings() {
                return super.getCustomSpringTimings();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ TransitionAnimator.Timings getCustomTimings() {
                return super.getCustomTimings();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ boolean getForceDrawHole() {
                return super.getForceDrawHole();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ boolean getForceUseWindowCorner() {
                return super.getForceUseWindowCorner();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
            public /* bridge */ /* synthetic */ boolean getManagesLaunchWindowLayerLocally() {
                return super.getManagesLaunchWindowLayerLocally();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
            public /* bridge */ /* synthetic */ View getOpeningWindowSyncView() {
                return super.getOpeningWindowSyncView();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
            public /* bridge */ /* synthetic */ SurfaceControl getShadeSurfaceControl() {
                return super.getShadeSurfaceControl();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ boolean getSkipAppWindowFadeIn() {
                return super.getSkipAppWindowFadeIn();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ PointF getStartVelocity() {
                return super.getStartVelocity();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
            public /* bridge */ /* synthetic */ WindowAnimationState getWindowAnimatorState() {
                return super.getWindowAnimatorState();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
            public /* bridge */ /* synthetic */ boolean getWindowFadeInAfterDrawable() {
                return super.getWindowFadeInAfterDrawable();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ Bundle getZoomBundle() {
                return super.getZoomBundle();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ Boolean isFlingToZoomAnimator() {
                return super.isFlingToZoomAnimator();
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
                return super.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
            public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
                return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ void onTransitionAnimationCancelled(Boolean bool) {
                super.onTransitionAnimationCancelled(bool);
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
                super.onTransitionAnimationEndStateCustom(state);
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
            public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
                super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
                super.onTransitionAnimationStartQs(z, animatedSurface, function1);
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
                super.onTransitionAnimationStartWithWindow(z, animatedSurface);
            }

            @Override // com.android.systemui.animation.GhostedViewTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
            public /* bridge */ /* synthetic */ void setFlingToZoomAnimator(Boolean bool) {
                super.setFlingToZoomAnimator(bool);
            }
        };
        if (this.mMediaViewController.getCurrentEndLocation() != 4) {
            return ghostedViewTransitionAnimatorController;
        }
        this.mCommunalSceneInteractor.setIsLaunchingWidget(true);
        return this.mCommunalAnimationControllerFactory.create(ghostedViewTransitionAnimatorController);
    }

    public final void closeGuts(boolean z) {
        MediaViewHolder mediaViewHolder = this.mMediaViewHolder;
        if (mediaViewHolder != null) {
            mediaViewHolder.getGutsViewHolder().marquee(false, 234L, "MediaViewHolder");
        }
        MediaViewController mediaViewController = this.mMediaViewController;
        if (mediaViewController.isGutsVisible) {
            mediaViewController.isGutsVisible = false;
            if (!z) {
                mediaViewController.animateNextStateChange = true;
                mediaViewController.animationDuration = 234L;
                mediaViewController.animationDelay = 0L;
            }
            mediaViewController.setCurrentState(mediaViewController.currentStartLocation, mediaViewController.currentEndLocation, mediaViewController.currentTransitionProgress, z, true);
        }
        if (this.mMediaViewHolder != null) {
            bindPlayerContentDescription(this.mMediaData);
        }
    }

    public final RippleAnimation createTouchRippleAnimation(ImageButton imageButton) {
        float width = this.mMediaViewHolder.getMultiRippleView().getWidth() * 2;
        return new RippleAnimation(new RippleAnimationConfig(RippleShader.RippleShape.CIRCLE, 1500L, (imageButton.getWidth() * 0.5f) + imageButton.getX(), (imageButton.getHeight() * 0.5f) + imageButton.getY(), width, width, getContext().getResources().getDisplayMetrics().density, this.mColorSchemeTransition.getSurfaceEffectColor(), 100, 0.0f, null, null, null, false));
    }

    public Context getContext() {
        return this.mContext;
    }

    public MediaController getController() {
        return this.mController;
    }

    public ColorMatrixColorFilter getGrayscaleFilter() {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        return new ColorMatrixColorFilter(colorMatrix);
    }

    @VisibleForTesting
    public boolean getListening() {
        return this.mSeekBarViewModel.getListening();
    }

    public MediaViewController getMediaViewController() {
        return this.mMediaViewController;
    }

    public MediaViewHolder getMediaViewHolder() {
        return this.mMediaViewHolder;
    }

    public final Drawable getScaledBackground(Icon icon, int i, int i2) {
        if (icon == null) {
            return null;
        }
        Drawable drawableLoadDrawable = icon.loadDrawable(this.mContext);
        Rect rect = new Rect(0, 0, i, i2);
        if (rect.width() > i || rect.height() > i2) {
            rect.offset((int) (-((rect.width() - i) / 2.0f)), (int) (-((rect.height() - i2) / 2.0f)));
        }
        drawableLoadDrawable.setBounds(rect);
        return drawableLoadDrawable;
    }

    @VisibleForTesting
    public WallpaperColors getWallpaperColor(Icon icon) {
        if (icon != null) {
            if (icon.getType() == 1 || icon.getType() == 5) {
                Bitmap bitmap = icon.getBitmap();
                if (!bitmap.isRecycled()) {
                    return WallpaperColors.fromBitmap(bitmap);
                }
                Log.d("MediaControlPanel", "Cannot load wallpaper color from a recycled bitmap");
                return null;
            }
            Drawable drawableLoadDrawable = icon.loadDrawable(this.mContext);
            if (drawableLoadDrawable != null) {
                return WallpaperColors.fromDrawable(drawableLoadDrawable);
            }
        }
        return null;
    }

    public final boolean isPlaying() {
        MediaController mediaController = this.mController;
        if (mediaController != null) {
            try {
                PlaybackState playbackState = mediaController.getPlaybackState();
                if (playbackState != null && playbackState.getState() == 3) {
                    return true;
                }
            } catch (Exception e) {
                Log.e("MediaControlPanel", "isPlaying Exception key = " + this.mKey, e);
                return false;
            }
        }
        return false;
    }

    @VisibleForTesting
    public AnimatorSet loadAnimator(int i, Interpolator interpolator, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        for (View view : viewArr) {
            AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(this.mContext, i);
            animatorSet.getChildAnimations().get(0).setInterpolator(interpolator);
            animatorSet.setTarget(view);
            arrayList.add(animatorSet);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList);
        return animatorSet2;
    }

    public final void onDestroy() {
        SeekBarObserver seekBarObserver = this.mSeekBarObserver;
        SeekBarViewModel seekBarViewModel = this.mSeekBarViewModel;
        if (seekBarObserver != null) {
            seekBarViewModel.getProgress().removeObserver(this.mSeekBarObserver);
        }
        seekBarViewModel.removeScrubbingChangeListener(this.mScrubbingChangeListener);
        seekBarViewModel.removeEnabledChangeListener(this.mEnabledChangeListener);
        seekBarViewModel.removeContentDescriptionListener(this.mContentDescriptionListener);
        seekBarViewModel.onDestroy();
        this.mMediaViewController.onDestroy();
    }

    public void setListening(boolean z) {
        this.mSeekBarViewModel.setListening(z);
    }

    public void setPageArrowsVisible(boolean z) {
        if (this.mPageArrowsVisible == z) {
            return;
        }
        this.mPageArrowsVisible = z;
        MediaViewController mediaViewController = this.mMediaViewController;
        ConstraintSet expandedLayout = mediaViewController.getExpandedLayout();
        setVisibleAndAlpha(expandedLayout, R.id.page_left, z);
        setVisibleAndAlpha(expandedLayout, R.id.page_right, z, 8);
        ConstraintSet collapsedLayout = mediaViewController.getCollapsedLayout();
        setVisibleAndAlpha(collapsedLayout, R.id.page_left, z);
        setVisibleAndAlpha(collapsedLayout, R.id.page_right, z, 8);
        collapsedLayout.setGuidelineEnd(R.id.action_button_guideline, this.mContext.getResources().getDimensionPixelSize(z ? R.dimen.qs_media_session_collapsed_guideline_with_arrows : R.dimen.qs_media_session_collapsed_guideline));
    }

    public void setPageLeftEnabled(boolean z) {
        this.mMediaViewHolder.getPageLeft().setEnabled(z);
    }

    public void setPageRightEnabled(boolean z) {
        this.mMediaViewHolder.getPageRight().setEnabled(z);
    }

    public void setPanoramicAodState(boolean z) {
        this.mSeekBarViewModel.setPanoramicAodState(z);
    }

    public void setScreenState(boolean z) {
        this.mSeekBarViewModel.setScreenState(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSemanticButtonVisibleAndAlpha(int r9, com.android.systemui.media.controls.shared.model.MediaAction r10, com.android.systemui.media.controls.shared.model.MediaButton r11) {
        /*
            r8 = this;
            com.android.systemui.media.controls.ui.controller.MediaViewController r0 = r8.mMediaViewController
            androidx.constraintlayout.widget.ConstraintSet r1 = r0.getCollapsedLayout()
            androidx.constraintlayout.widget.ConstraintSet r0 = r0.getExpandedLayout()
            java.util.List r2 = com.android.systemui.media.controls.ui.controller.MediaControlPanel.SEMANTIC_ACTIONS_COMPACT
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            boolean r2 = r2.contains(r3)
            java.util.List r3 = com.android.systemui.media.controls.ui.controller.MediaControlPanel.SEMANTIC_ACTIONS_HIDE_WHEN_SCRUBBING
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)
            boolean r4 = r3.contains(r4)
            r5 = 0
            r6 = 1
            if (r11 == 0) goto L3e
            java.util.stream.Stream r3 = r3.stream()
            com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda20 r7 = new com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda20
            r7.<init>()
            r7.f$0 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            boolean r3 = r3.allMatch(r7)
            if (r3 == 0) goto L3e
            if (r4 == 0) goto L3e
            boolean r3 = r8.mIsScrubbing
            if (r3 == 0) goto L3e
            r3 = r6
            goto L3f
        L3e:
            r3 = r5
        L3f:
            if (r10 == 0) goto L45
            if (r3 != 0) goto L45
            r10 = r6
            goto L46
        L45:
            r10 = r5
        L46:
            if (r3 != 0) goto L72
            r3 = 2131361909(0x7f0a0075, float:1.8343584E38)
            if (r9 != r3) goto L53
            boolean r3 = r11.getReservePrev()
            if (r3 != 0) goto L5e
        L53:
            r3 = 2131361907(0x7f0a0073, float:1.834358E38)
            if (r9 != r3) goto L72
            boolean r11 = r11.getReserveNext()
            if (r11 == 0) goto L72
        L5e:
            com.android.systemui.media.controls.ui.view.MediaViewHolder r11 = r8.mMediaViewHolder
            android.widget.ImageButton r11 = r11.getAction(r9)
            r11.setFocusable(r10)
            com.android.systemui.media.controls.ui.view.MediaViewHolder r8 = r8.mMediaViewHolder
            android.widget.ImageButton r8 = r8.getAction(r9)
            r8.setClickable(r10)
            r8 = 4
            goto L74
        L72:
            r8 = 8
        L74:
            setVisibleAndAlpha(r0, r9, r10, r8)
            if (r10 == 0) goto L7c
            if (r2 == 0) goto L7c
            r5 = r6
        L7c:
            setVisibleAndAlpha(r1, r9, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaControlPanel.setSemanticButtonVisibleAndAlpha(int, com.android.systemui.media.controls.shared.model.MediaAction, com.android.systemui.media.controls.shared.model.MediaButton):void");
    }

    public static void setVisibleAndAlpha(ConstraintSet constraintSet, int i, boolean z) {
        setVisibleAndAlpha(constraintSet, i, z, 8);
    }
}
