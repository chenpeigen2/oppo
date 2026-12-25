package com.android.systemui.media.controls.ui.controller;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.OplusUtilsEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.util.animation.UniqueObjectHostView;
import com.android.systemui.util.settings.SecureSettings;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MediaHierarchyManager implements Dumpable {
    public static final Companion Companion = new Companion();
    public boolean allowMediaPlayerOnLockScreen;
    public float animationCrossFadeProgress;
    public boolean animationPending;
    public float animationStartAlpha;
    public float animationStartCrossFadeProgress;
    public final ValueAnimator animator;
    private final KeyguardBypassController bypassController;
    public float carouselAlpha;
    public boolean collapsingShadeFromQS;
    private final CommunalTransitionViewModel communalTransitionViewModel;
    private final ConfigurationController configurationController;
    private final Context context;
    private final CoroutineScope coroutineScope;
    public int currentAttachmentLocation;
    public int desiredLocation;
    public int distanceForFullShadeTransition;
    public boolean dozeAnimationRunning;
    public boolean dreamMediaComplicationActive;
    public boolean dreamOverlayActive;
    private final DreamOverlayStateController dreamOverlayStateController;
    private final DumpManager dumpManager;
    public float fullShadeTransitionProgress;
    public boolean fullyAwake;
    public boolean goingToSleep;
    private final Handler handler;
    public boolean inSplitShade;
    public boolean isAnyShadeFullyExpanded;
    public boolean isCommunalShowing;
    public boolean isCrossFadeAnimatorRunning;
    public boolean isOnLockscreen;
    public boolean isPrimaryBouncerShowing;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final Uri lockScreenMediaPlayerUri;
    private final MediaViewLogger logger;
    private final MediaCarouselController mediaCarouselController;
    private final MediaHost[] mediaHosts;
    private final MediaDataManager mediaManager;
    private final MediaReorderController mediaReorderController;
    public boolean onCommunalDreamingAndShadeExpanding;
    public boolean onCommunalNotDreaming;
    public boolean previousCarouselVisible;
    public int previousLocation;
    public boolean qsExpanded;
    public float qsExpansion;
    private ViewGroupOverlay rootOverlay;
    private View rootView;
    private final SecureSettings secureSettings;
    public float shadeExpandedFraction;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    public boolean skipQqsOnExpansion;
    private final SplitShadeStateController splitShadeStateController;
    private final Runnable startAnimation;
    private final SysuiStatusBarStateController statusBarStateController;
    public int statusbarState;
    private final UserTracker userTracker;
    private final MediaHierarchyManager$userTrackerCallback$1 userTrackerCallback;
    private final WakefulnessLifecycle wakefulnessLifecycle;
    private Rect currentBounds = new Rect();
    private Rect animationStartBounds = new Rect();
    private Rect animationStartClipping = new Rect();
    private Rect currentClipping = new Rect();
    private Rect targetClipping = new Rect();
    public int crossFadeAnimationStartLocation = -1;
    public int crossFadeAnimationEndLocation = -1;
    private Rect targetBounds = new Rect();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public MediaHierarchyManager(Context context, SysuiStatusBarStateController sysuiStatusBarStateController, KeyguardStateController keyguardStateController, KeyguardBypassController keyguardBypassController, MediaCarouselController mediaCarouselController, MediaReorderController mediaReorderController, MediaDataManager mediaDataManager, DreamOverlayStateController dreamOverlayStateController, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CommunalTransitionViewModel communalTransitionViewModel, ConfigurationController configurationController, WakefulnessLifecycle wakefulnessLifecycle, ShadeInteractor shadeInteractor, SecureSettings secureSettings, final Handler handler, CoroutineScope coroutineScope, SplitShadeStateController splitShadeStateController, ShadeModeInteractor shadeModeInteractor, MediaViewLogger mediaViewLogger, DumpManager dumpManager, UserTracker userTracker) {
        this.context = context;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.keyguardStateController = keyguardStateController;
        this.bypassController = keyguardBypassController;
        this.mediaCarouselController = mediaCarouselController;
        this.mediaReorderController = mediaReorderController;
        this.mediaManager = mediaDataManager;
        this.dreamOverlayStateController = dreamOverlayStateController;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.communalTransitionViewModel = communalTransitionViewModel;
        this.configurationController = configurationController;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.shadeInteractor = shadeInteractor;
        this.secureSettings = secureSettings;
        this.handler = handler;
        this.coroutineScope = coroutineScope;
        this.splitShadeStateController = splitShadeStateController;
        this.shadeModeInteractor = shadeModeInteractor;
        this.logger = mediaViewLogger;
        this.dumpManager = dumpManager;
        this.userTracker = userTracker;
        this.allowMediaPlayerOnLockScreen = true;
        this.lockScreenMediaPlayerUri = secureSettings.getUriFor("media_controls_lock_screen");
        this.statusbarState = sysuiStatusBarStateController.getState();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        MediaHierarchyManager$animator$1$1 mediaHierarchyManager$animator$1$1 = new MediaHierarchyManager$animator$1$1();
        mediaHierarchyManager$animator$1$1.this$0 = this;
        mediaHierarchyManager$animator$1$1.$this_apply = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(mediaHierarchyManager$animator$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager$animator$1$2
            public boolean cancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.cancelled = true;
                MediaHierarchyManager mediaHierarchyManager = this.this$0;
                mediaHierarchyManager.animationPending = false;
                View view = mediaHierarchyManager.rootView;
                if (view != null) {
                    view.removeCallbacks(this.this$0.startAnimation);
                }
                this.this$0.isCrossFadeAnimatorRunning = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                MediaHierarchyManager mediaHierarchyManager = this.this$0;
                mediaHierarchyManager.isCrossFadeAnimatorRunning = false;
                if (this.cancelled) {
                    return;
                }
                mediaHierarchyManager.applyTargetStateIfNotAnimating();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.cancelled = false;
                this.this$0.animationPending = false;
            }
        });
        this.animator = valueAnimatorOfFloat;
        this.mediaHosts = new MediaHost[6];
        this.previousLocation = -1;
        this.desiredLocation = -1;
        this.currentAttachmentLocation = -1;
        MediaHierarchyManager$startAnimation$1 mediaHierarchyManager$startAnimation$1 = new MediaHierarchyManager$startAnimation$1();
        mediaHierarchyManager$startAnimation$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.startAnimation = mediaHierarchyManager$startAnimation$1;
        this.animationCrossFadeProgress = 1.0f;
        this.carouselAlpha = 1.0f;
        MediaHierarchyManager$userTrackerCallback$1 mediaHierarchyManager$userTrackerCallback$1 = new MediaHierarchyManager$userTrackerCallback$1();
        mediaHierarchyManager$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = mediaHierarchyManager$userTrackerCallback$1;
        dumpManager.registerNormalDumpable(MediaHierarchyManagerKt.TAG, this);
        updateConfiguration$5();
        MediaHierarchyManager$setUpListenersAndCallbacks$1 mediaHierarchyManager$setUpListenersAndCallbacks$1 = new MediaHierarchyManager$setUpListenersAndCallbacks$1();
        mediaHierarchyManager$setUpListenersAndCallbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(mediaHierarchyManager$setUpListenersAndCallbacks$1);
        MediaHierarchyManager$setUpListenersAndCallbacks$2 mediaHierarchyManager$setUpListenersAndCallbacks$2 = new MediaHierarchyManager$setUpListenersAndCallbacks$2();
        mediaHierarchyManager$setUpListenersAndCallbacks$2.this$0 = this;
        VarHandle.storeStoreFence();
        sysuiStatusBarStateController.addCallback(mediaHierarchyManager$setUpListenersAndCallbacks$2);
        MediaHierarchyManager$setUpListenersAndCallbacks$3 mediaHierarchyManager$setUpListenersAndCallbacks$3 = new MediaHierarchyManager$setUpListenersAndCallbacks$3();
        mediaHierarchyManager$setUpListenersAndCallbacks$3.this$0 = this;
        VarHandle.storeStoreFence();
        dreamOverlayStateController.addCallback((DreamOverlayStateController.Callback) mediaHierarchyManager$setUpListenersAndCallbacks$3);
        MediaHierarchyManager$setUpListenersAndCallbacks$4 mediaHierarchyManager$setUpListenersAndCallbacks$4 = new MediaHierarchyManager$setUpListenersAndCallbacks$4();
        mediaHierarchyManager$setUpListenersAndCallbacks$4.this$0 = this;
        VarHandle.storeStoreFence();
        wakefulnessLifecycle.mObservers.add(mediaHierarchyManager$setUpListenersAndCallbacks$4);
        mediaReorderController.setCarouselCurrentlyVisible$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(new MediaHierarchyManager$setUpListenersAndCallbacks$5(0, this, MediaHierarchyManager.class, "isCarouselCurrentlyVisible", "isCarouselCurrentlyVisible$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()Z", 0));
        mediaCarouselController.setUpdateUserVisibility(new MediaHierarchyManager$setUpListenersAndCallbacks$6(0, this, MediaHierarchyManager.class, "updateUserVisibility", "updateUserVisibility()V", 0));
        MediaHierarchyManager$$ExternalSyntheticLambda1 mediaHierarchyManager$$ExternalSyntheticLambda1 = new MediaHierarchyManager$$ExternalSyntheticLambda1();
        mediaHierarchyManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        mediaCarouselController.setUpdateHostVisibility(mediaHierarchyManager$$ExternalSyntheticLambda1);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$8(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$9(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$10(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$11(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$12(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$13(this, null), 7);
        secureSettings.registerContentObserverForUserAsync("media_controls_lock_screen", new ContentObserver(handler) { // from class: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager$setUpListenersAndCallbacks$settingsObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                if (Intrinsics.areEqual(uri, this.this$0.lockScreenMediaPlayerUri)) {
                    MediaHierarchyManager mediaHierarchyManager = this.this$0;
                    mediaHierarchyManager.setAllowMediaPlayerOnLockScreen(mediaHierarchyManager.secureSettings.getBoolForUser("media_controls_lock_screen", true, -2));
                }
            }
        }, -1);
        if (((OplusUtilsEx) DependencyEx.sDependency.getDependency(OplusUtilsEx.class)).isOplusLogic()) {
            this.allowMediaPlayerOnLockScreen = secureSettings.getBoolForUser("media_controls_lock_screen", true, -2);
        }
        userTracker.addCallback(mediaHierarchyManager$userTrackerCallback$1, context.getMainExecutor());
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$14(this, null), 7);
    }

    public static final void access$resolveClipping(MediaHierarchyManager mediaHierarchyManager, Rect rect) {
        boolean zIsEmpty = mediaHierarchyManager.animationStartClipping.isEmpty();
        Rect rect2 = mediaHierarchyManager.targetClipping;
        if (zIsEmpty) {
            rect.set(rect2);
            return;
        }
        boolean zIsEmpty2 = rect2.isEmpty();
        Rect rect3 = mediaHierarchyManager.animationStartClipping;
        if (zIsEmpty2) {
            rect.set(rect3);
        } else {
            rect.setIntersect(rect3, mediaHierarchyManager.targetClipping);
        }
    }

    public static void applyState$default(MediaHierarchyManager mediaHierarchyManager, Rect rect, float f, Rect rect2, int i) {
        boolean z = true;
        boolean z2 = (i & 4) == 0;
        if ((i & 8) != 0) {
            rect2 = MediaHierarchyManagerKt.EMPTY_RECT;
        }
        String str = Trace.isTagEnabled(4096L) ? "MediaHierarchyManager#applyState" : null;
        boolean z3 = str != null;
        if (z3) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            mediaHierarchyManager.currentBounds.set(rect);
            mediaHierarchyManager.currentClipping = rect2;
            float transformationProgress = 1.0f;
            if (!mediaHierarchyManager.isCurrentlyFading()) {
                f = 1.0f;
            }
            mediaHierarchyManager.setCarouselAlpha(f);
            if (mediaHierarchyManager.isCurrentlyInGuidedTransformation() && !mediaHierarchyManager.isCurrentlyFading()) {
                z = false;
            }
            int i2 = z ? -1 : mediaHierarchyManager.previousLocation;
            if (!z) {
                transformationProgress = mediaHierarchyManager.getTransformationProgress();
            }
            mediaHierarchyManager.mediaCarouselController.setCurrentState(i2, mediaHierarchyManager.isCrossFadeAnimatorRunning ? (((double) mediaHierarchyManager.animationCrossFadeProgress) > 0.5d || mediaHierarchyManager.previousLocation == -1) ? mediaHierarchyManager.crossFadeAnimationEndLocation : mediaHierarchyManager.crossFadeAnimationStartLocation : mediaHierarchyManager.desiredLocation, transformationProgress, z2);
            mediaHierarchyManager.updateHostAttachment();
            if (mediaHierarchyManager.currentAttachmentLocation == -1000) {
                if (!mediaHierarchyManager.currentClipping.isEmpty()) {
                    mediaHierarchyManager.currentBounds.intersect(mediaHierarchyManager.currentClipping);
                }
                ViewGroup mediaFrame = mediaHierarchyManager.getMediaFrame();
                Rect rect3 = mediaHierarchyManager.currentBounds;
                mediaFrame.setLeftTopRightBottom(rect3.left, rect3.top, rect3.right, rect3.bottom);
            }
            if (z3) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z3) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    private final boolean getBlockLocationChanges() {
        return this.goingToSleep || this.dozeAnimationRunning;
    }

    private static /* synthetic */ void getCrossFadeAnimationEndLocation$annotations() {
    }

    private static /* synthetic */ void getCrossFadeAnimationStartLocation$annotations() {
    }

    private static /* synthetic */ void getCurrentAttachmentLocation$annotations() {
    }

    private static /* synthetic */ void getDesiredLocation$annotations() {
    }

    private final boolean getHasActiveMedia() {
        return this.mediaManager.hasActiveMedia();
    }

    private final ViewGroup getMediaFrame() {
        return this.mediaCarouselController.getMediaFrame();
    }

    private static /* synthetic */ void getPreviousLocation$annotations() {
    }

    private final float getQSTransformationProgress() {
        MediaHost host = getHost(this.desiredLocation);
        MediaHost host2 = getHost(this.previousLocation);
        if (host == null || host.getLocation() != 0 || this.inSplitShade || host2 == null || host2.getLocation() != 1) {
            return -1.0f;
        }
        if (host2.getVisible() || this.statusbarState != 1) {
            return this.qsExpansion;
        }
        return -1.0f;
    }

    private final float getTransformationProgress() {
        if (!this.skipQqsOnExpansion && !isHubTransition()) {
            float qSTransformationProgress = getQSTransformationProgress();
            if (this.statusbarState != 1 && qSTransformationProgress >= 0.0f) {
                return qSTransformationProgress;
            }
            if (isTransitioningToFullShade()) {
                return this.fullShadeTransitionProgress;
            }
        }
        return -1.0f;
    }

    public static Rect interpolateBounds(Rect rect, Rect rect2, float f, Rect rect3) {
        int iLerp = (int) MathUtils.lerp(rect.left, rect2.left, f);
        int iLerp2 = (int) MathUtils.lerp(rect.top, rect2.top, f);
        int iLerp3 = (int) MathUtils.lerp(rect.right, rect2.right, f);
        int iLerp4 = (int) MathUtils.lerp(rect.bottom, rect2.bottom, f);
        if (rect3 == null) {
            rect3 = new Rect();
        }
        rect3.set(iLerp, iLerp2, iLerp3, iLerp4);
        return rect3;
    }

    private final void setCarouselAlpha(float f) {
        if (this.carouselAlpha == f) {
            return;
        }
        this.carouselAlpha = f;
        CrossFadeHelper.fadeIn(getMediaFrame(), f, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDozeAnimationRunning(boolean z) {
        if (this.dozeAnimationRunning != z) {
            this.dozeAnimationRunning = z;
            if (z) {
                return;
            }
            updateDesiredLocation$default(this, false, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDreamMediaComplicationActive(boolean z) {
        if (this.dreamMediaComplicationActive != z) {
            this.dreamMediaComplicationActive = z;
            updateDesiredLocation$default(this, true, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDreamOverlayActive(boolean z) {
        if (this.dreamOverlayActive != z) {
            this.dreamOverlayActive = z;
            updateDesiredLocation$default(this, true, 2);
        }
    }

    private final void setFullShadeTransitionProgress(float f) {
        if (this.fullShadeTransitionProgress == f) {
            return;
        }
        this.fullShadeTransitionProgress = f;
        if (this.bypassController.getBypassEnabled() || this.statusbarState != 1) {
            return;
        }
        updateDesiredLocation$default(this, isCurrentlyFading(), 2);
        if (f >= 0.0f) {
            updateTargetState();
            float f2 = this.fullShadeTransitionProgress;
            setCarouselAlpha(f2 <= 0.5f ? 1.0f - (f2 / 0.5f) : (f2 - 0.5f) / 0.5f);
            applyTargetStateIfNotAnimating();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFullyAwake(boolean z) {
        if (this.fullyAwake != z) {
            this.fullyAwake = z;
            if (z) {
                updateDesiredLocation$default(this, true, 2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGoingToSleep(boolean z) {
        if (this.goingToSleep != z) {
            this.goingToSleep = z;
            if (z) {
                return;
            }
            updateDesiredLocation$default(this, false, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpListenersAndCallbacks$lambda$2(MediaHierarchyManager mediaHierarchyManager) {
        for (MediaHost mediaHost : mediaHierarchyManager.mediaHosts) {
            if (mediaHost != null) {
                mediaHost.updateViewVisibility();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void updateDesiredLocation$default(MediaHierarchyManager mediaHierarchyManager, boolean z, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        mediaHierarchyManager.updateDesiredLocation(z, false);
    }

    public final void applyTargetStateIfNotAnimating() {
        if (this.animator.isRunning()) {
            return;
        }
        applyState$default(this, this.targetBounds, this.carouselAlpha, this.targetClipping, 4);
    }

    public final boolean areGuidedTransitionHostsVisible() {
        MediaHost host;
        MediaHost host2 = getHost(this.previousLocation);
        return host2 != null && host2.getVisible() && (host = getHost(this.desiredLocation)) != null && host.getVisible();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int calculateLocation() {
        /*
            Method dump skipped, instructions count: 193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager.calculateLocation():int");
    }

    public final int calculateTransformationType() {
        if (isHubTransition()) {
            return 1;
        }
        if (isTransitioningToFullShade()) {
            return (this.inSplitShade && areGuidedTransitionHostsVisible()) ? 0 : 1;
        }
        int i = this.previousLocation;
        if ((i == 2 && this.desiredLocation == 0) || (i == 0 && this.desiredLocation == 2)) {
            return 1;
        }
        return (i == 2 && this.desiredLocation == 1) ? 1 : 0;
    }

    public final void cancelAnimationAndApplyDesiredState() {
        this.animator.cancel();
        MediaHost host = getHost(this.desiredLocation);
        if (host != null) {
            applyState$default(this, host.getCurrentBounds(), 1.0f, null, 8);
        }
    }

    public final void closeGuts() {
        MediaCarouselController mediaCarouselController = this.mediaCarouselController;
        MediaCarouselController.Companion companion = MediaCarouselController.Companion;
        mediaCarouselController.getClass();
        Iterator<T> it = MediaPlayerData.INSTANCE.players().iterator();
        while (it.hasNext()) {
            ((MediaControlPanel) it.next()).closeGuts(true);
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        int i = this.currentAttachmentLocation;
        int i2 = this.desiredLocation;
        MediaHost host = getHost(i2);
        Boolean boolValueOf = host != null ? Boolean.valueOf(host.getVisible()) : null;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("current attachment: ", i, i2, ", desired location: ", ", visible ");
        sbM.append(boolValueOf);
        printWriter.println(sbM.toString());
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("previous location: ", this.previousLocation, printWriter);
        printWriter.println("bounds: " + this.currentBounds + ", target " + this.targetBounds);
        printWriter.println("clipping: " + this.currentClipping + ", target " + this.targetClipping);
        float f = this.qsExpansion;
        StringBuilder sb = new StringBuilder("qsExpansion: ");
        sb.append(f);
        printWriter.println(sb.toString());
        printWriter.println("Host bounds:");
        MediaHost[] mediaHostArr = this.mediaHosts;
        int length = mediaHostArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            MediaHost mediaHost = mediaHostArr[i3];
            int i5 = i4 + 1;
            printWriter.println("\t" + i4 + ": bounds " + (mediaHost != null ? mediaHost.getCurrentBounds() : null) + ", clipping " + (mediaHost != null ? mediaHost.getCurrentClipping() : null));
            i3++;
            i4 = i5;
        }
    }

    public final boolean getAllowMediaPlayerOnLockScreen() {
        return this.allowMediaPlayerOnLockScreen;
    }

    public final Pair getAnimationParams(int i, int i2) {
        long j;
        long keyguardFadingAwayDelay = 0;
        if (i == 2 && i2 == 1) {
            if (this.statusbarState == 0) {
                KeyguardStateController keyguardStateController = this.keyguardStateController;
                if (((KeyguardStateControllerImpl) keyguardStateController).mKeyguardFadingAway) {
                    keyguardFadingAwayDelay = keyguardStateController.getKeyguardFadingAwayDelay();
                }
            }
            j = 224;
        } else {
            j = (i == 1 && i2 == 2) ? 384L : 200L;
        }
        return TuplesKt.to(Long.valueOf(j), Long.valueOf(keyguardFadingAwayDelay));
    }

    public final boolean getCollapsingShadeFromQS() {
        return this.collapsingShadeFromQS;
    }

    public final int getGuidedTransformationTranslationY() {
        if (!isCurrentlyInGuidedTransformation()) {
            return -1;
        }
        MediaHost host = getHost(this.previousLocation);
        if (host == null || !host.getVisible()) {
            return 0;
        }
        return this.targetBounds.top - host.getCurrentBounds().top;
    }

    public final MediaHost getHost(int i) {
        if (i < 0) {
            return null;
        }
        return this.mediaHosts[i];
    }

    public final boolean getQsExpanded() {
        return this.qsExpanded;
    }

    public final float getQsExpansion() {
        return this.qsExpansion;
    }

    public final float getShadeExpandedFraction() {
        return this.shadeExpandedFraction;
    }

    public final boolean isCarouselCurrentlyVisible(boolean z) {
        boolean z2 = (this.isOnLockscreen && this.allowMediaPlayerOnLockScreen) || (!this.statusBarStateController.isDozing() && this.statusBarStateController.getState() == 0 && this.statusBarStateController.isExpanded()) || !(!this.isCommunalShowing || this.isPrimaryBouncerShowing || this.isAnyShadeFullyExpanded);
        boolean z3 = this.qsExpanded || getHasActiveMedia();
        boolean z4 = z2 && z3;
        if (z) {
            this.logger.logUserVisibilityChange(z2, z3);
        }
        return z4;
    }

    public final boolean isCurrentlyFading() {
        if (this.inSplitShade && isTransitioningToFullShade()) {
            return false;
        }
        if (isTransitioningToFullShade()) {
            return true;
        }
        return this.isCrossFadeAnimatorRunning;
    }

    public final boolean isCurrentlyInGuidedTransformation() {
        if (this.previousLocation == -1 || this.desiredLocation == -1 || getTransformationProgress() < 0.0f) {
            return false;
        }
        return areGuidedTransitionHostsVisible() || !getHasActiveMedia();
    }

    public final boolean isHubTransition() {
        int i = this.desiredLocation;
        if (i != 4) {
            return this.previousLocation == 4 && i == 0;
        }
        return true;
    }

    public final boolean isTransitioningToFullShade() {
        return (this.fullShadeTransitionProgress == 0.0f || this.bypassController.getBypassEnabled() || this.statusbarState != 1) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:12:0x0018, B:16:0x0020, B:20:0x0032, B:22:0x003b, B:26:0x0045, B:28:0x0054, B:31:0x005f, B:33:0x0080, B:36:0x0087, B:38:0x008d, B:41:0x0095, B:50:0x00b0, B:52:0x00e2, B:54:0x00e6, B:43:0x0099, B:45:0x009f, B:48:0x00a6, B:32:0x0072, B:55:0x00ee, B:59:0x00f7, B:63:0x0100), top: B:70:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performTransitionToNewLocation(boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager.performTransitionToNewLocation(boolean, boolean):void");
    }

    public final UniqueObjectHostView register(MediaHost mediaHost) {
        UniqueObjectHostView uniqueObjectHostView = new UniqueObjectHostView(this.context);
        MediaHierarchyManager$createUniqueObjectHost$1 mediaHierarchyManager$createUniqueObjectHost$1 = new MediaHierarchyManager$createUniqueObjectHost$1();
        mediaHierarchyManager$createUniqueObjectHost$1.this$0 = this;
        mediaHierarchyManager$createUniqueObjectHost$1.$viewHost = uniqueObjectHostView;
        VarHandle.storeStoreFence();
        uniqueObjectHostView.addOnAttachStateChangeListener(mediaHierarchyManager$createUniqueObjectHost$1);
        mediaHost.setHostView(uniqueObjectHostView);
        MediaHierarchyManager$$ExternalSyntheticLambda0 mediaHierarchyManager$$ExternalSyntheticLambda0 = new MediaHierarchyManager$$ExternalSyntheticLambda0();
        mediaHierarchyManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        mediaHost.addVisibilityChangeListener(mediaHierarchyManager$$ExternalSyntheticLambda0);
        this.mediaHosts[mediaHost.getLocation()] = mediaHost;
        if (mediaHost.getLocation() == this.desiredLocation) {
            this.desiredLocation = -1;
        }
        if (mediaHost.getLocation() == this.currentAttachmentLocation) {
            this.currentAttachmentLocation = -1;
        }
        updateDesiredLocation$default(this, false, 3);
        return uniqueObjectHostView;
    }

    public final void setAllowMediaPlayerOnLockScreen(boolean z) {
        this.allowMediaPlayerOnLockScreen = z;
    }

    public final void setCollapsingShadeFromQS(boolean z) {
        if (this.collapsingShadeFromQS != z) {
            this.collapsingShadeFromQS = z;
            updateDesiredLocation$default(this, true, 2);
        }
    }

    public final void setMediaControlPopupShowing(boolean z) {
    }

    public final void setQsExpanded(boolean z) {
        if (this.qsExpanded != z) {
            this.qsExpanded = z;
            this.mediaCarouselController.getMediaCarouselScrollHandler().setQsExpanded(z);
        }
        updateUserVisibility();
    }

    public final void setQsExpansion(float f) {
        if (this.qsExpansion == f) {
            return;
        }
        this.qsExpansion = f;
        updateDesiredLocation$default(this, false, 3);
        if (getQSTransformationProgress() >= 0.0f) {
            updateTargetState();
            applyTargetStateIfNotAnimating();
        }
    }

    public final void setShadeExpandedFraction(float f) {
        this.shadeExpandedFraction = f;
    }

    public final void setTransitionToFullShadeAmount(float f) {
        setFullShadeTransitionProgress(MathUtils.saturate(f / this.distanceForFullShadeTransition));
    }

    public final boolean shouldAnimateTransition(int i, int i2) {
        if (isCurrentlyInGuidedTransformation() || this.skipQqsOnExpansion) {
            return false;
        }
        if ((this.desiredLocation == 1 && i2 == 0 && this.shadeExpandedFraction == 0.0f) || isHubTransition()) {
            return false;
        }
        if (i2 == 2 && this.desiredLocation == 1 && this.statusbarState == 0) {
            return false;
        }
        if (i != 1 || i2 != 2 || (!((StatusBarStateControllerImpl) this.statusBarStateController).leaveOpenOnKeyguardHide() && this.statusbarState != 2)) {
            if (this.desiredLocation == 0 && i2 == 2 && this.statusbarState == 0) {
                return false;
            }
            if (this.statusbarState == 1 && (i == 2 || i2 == 2)) {
                return false;
            }
            if (!MediaHierarchyManagerKt.isShownNotFaded(getMediaFrame()) && !this.animator.isRunning() && !this.animationPending) {
                return false;
            }
        }
        return true;
    }

    public final void updateConfiguration$5() {
        this.distanceForFullShadeTransition = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_media_transition_distance);
        this.inSplitShade = this.splitShadeStateController.shouldUseSplitNotificationShade(this.context.getResources());
    }

    public final void updateDesiredLocation(boolean z, boolean z2) {
        String str = Trace.isTagEnabled(4096L) ? "MediaHierarchyManager#updateDesiredLocation" : null;
        boolean z3 = str != null;
        if (z3) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            int iCalculateLocation = calculateLocation();
            if (iCalculateLocation != this.desiredLocation || (z2 && !getBlockLocationChanges())) {
                int i = this.desiredLocation;
                if (i >= 0 && iCalculateLocation != i) {
                    this.previousLocation = i;
                } else if (z2) {
                    boolean z4 = !this.bypassController.getBypassEnabled() && this.statusbarState == 1;
                    if (iCalculateLocation == 0 && this.previousLocation == 2 && !z4) {
                        this.previousLocation = 1;
                    }
                }
                boolean z5 = this.desiredLocation == -1;
                this.desiredLocation = iCalculateLocation;
                boolean z6 = !z && shouldAnimateTransition(iCalculateLocation, this.previousLocation);
                Pair animationParams = getAnimationParams(this.previousLocation, iCalculateLocation);
                long jLongValue = ((Number) animationParams.component1()).longValue();
                long jLongValue2 = ((Number) animationParams.component2()).longValue();
                MediaHost host = getHost(iCalculateLocation);
                if (calculateTransformationType() != 1 || isCurrentlyInGuidedTransformation() || !z6) {
                    this.logger.logMediaLocation("no fade", this.currentAttachmentLocation, iCalculateLocation);
                    this.mediaCarouselController.onDesiredLocationChanged(iCalculateLocation, host, z6, jLongValue, jLongValue2);
                }
                performTransitionToNewLocation(z5, z6);
            }
            if (z3) {
                Trace.traceEnd(4096L);
            }
        } finally {
        }
    }

    public final void updateHostAttachment() {
        MediaHost host;
        MediaHost host2;
        UniqueObjectHostView hostView;
        String str = Trace.isTagEnabled(4096L) ? "MediaHierarchyManager#updateHostAttachment" : null;
        boolean z = false;
        boolean z2 = str != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            int i = this.isCrossFadeAnimatorRunning ? (((double) this.animationCrossFadeProgress) > 0.5d || this.previousLocation == -1) ? this.crossFadeAnimationEndLocation : this.crossFadeAnimationStartLocation : this.desiredLocation;
            boolean z3 = !isCurrentlyFading() && getHasActiveMedia();
            if (this.isCrossFadeAnimatorRunning && (host = getHost(i)) != null && host.getVisible() && (host2 = getHost(i)) != null && (hostView = host2.getHostView()) != null && !hostView.isShown() && i != this.desiredLocation) {
                z3 = true;
            }
            if (((isCurrentlyInGuidedTransformation() && getTransformationProgress() != 1.0f) || this.animator.isRunning() || this.animationPending) && this.rootOverlay != null && z3) {
                z = true;
            }
            if (z) {
                i = -1000;
            }
            int i2 = i;
            if (this.currentAttachmentLocation != i2) {
                this.currentAttachmentLocation = i2;
                ViewGroup viewGroup = (ViewGroup) getMediaFrame().getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(getMediaFrame());
                }
                if (z) {
                    ViewGroupOverlay viewGroupOverlay = this.rootOverlay;
                    viewGroupOverlay.getClass();
                    viewGroupOverlay.add(getMediaFrame());
                } else {
                    MediaHost host3 = getHost(i2);
                    UniqueObjectHostView hostView2 = host3 != null ? host3.getHostView() : null;
                    if (hostView2 != null) {
                        hostView2.addView(getMediaFrame());
                    }
                }
                MediaHost host4 = getHost(this.currentAttachmentLocation);
                this.logger.logMediaHostAttachment(this.currentAttachmentLocation, host4 != null ? Boolean.valueOf(host4.getVisible()) : null);
                if (this.isCrossFadeAnimatorRunning) {
                    this.logger.logMediaLocation("crossfade", this.currentAttachmentLocation, i2);
                    MediaCarouselController mediaCarouselController = this.mediaCarouselController;
                    MediaHost host5 = getHost(i2);
                    MediaCarouselController.Companion companion = MediaCarouselController.Companion;
                    mediaCarouselController.onDesiredLocationChanged(i2, host5, false, 200L, 0L);
                }
            }
            if (z2) {
                Trace.traceEnd(4096L);
            }
        } finally {
        }
    }

    public final void updateTargetState() {
        MediaHost host = getHost(this.previousLocation);
        MediaHost host2 = getHost(this.desiredLocation);
        if (!isCurrentlyInGuidedTransformation() || isCurrentlyFading() || host == null || host2 == null) {
            if (host2 != null) {
                this.targetBounds.set(host2.getCurrentBounds());
                this.targetClipping = host2.getCurrentClipping();
                return;
            }
            return;
        }
        float transformationProgress = getTransformationProgress();
        if (!host2.getVisible()) {
            host2 = host;
        } else if (host.getVisible()) {
            host2 = host;
            host = host2;
        } else {
            host = host2;
        }
        this.targetBounds = interpolateBounds(host2.getCurrentBounds(), host.getCurrentBounds(), transformationProgress, null);
        this.targetClipping = host.getCurrentClipping();
    }

    public final void updateUserVisibility() {
        boolean zIsCarouselCurrentlyVisible = isCarouselCurrentlyVisible(true);
        this.mediaCarouselController.getMediaCarouselScrollHandler().setVisibleToUser(zIsCarouselCurrentlyVisible);
        boolean z = this.previousCarouselVisible;
        this.previousCarouselVisible = zIsCarouselCurrentlyVisible;
        if (zIsCarouselCurrentlyVisible && !z) {
            this.mediaCarouselController.onCardVisibilityChanged();
        }
        if (zIsCarouselCurrentlyVisible || !z) {
            return;
        }
        MediaReorderController mediaReorderController = this.mediaReorderController;
        if (mediaReorderController.reorderCallback != null) {
            Log.d("MediaReorderCtrl", "Notifying carousel to reorder");
            Function0 function0 = mediaReorderController.reorderCallback;
            if (function0 == null) {
                function0 = null;
            }
            function0.invoke();
        }
    }
}
