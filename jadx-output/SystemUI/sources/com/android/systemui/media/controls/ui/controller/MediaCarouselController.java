package com.android.systemui.media.controls.ui.controller;

import android.animation.AnimatorSet;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.BlendMode;
import android.os.Trace;
import android.util.Log;
import android.util.MathUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.widget.CachingIconView;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.media.MediaCarouselControllerEx;
import com.android.systemui.media.MediaSeedlingControlEx;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.MediaControlPanelExt;
import com.android.systemui.media.controls.ui.animation.ColorSchemeTransition;
import com.android.systemui.media.controls.ui.animation.MetadataAnimationHandler;
import com.android.systemui.media.controls.ui.binder.SeekBarObserver;
import com.android.systemui.media.controls.ui.controller.MediaPlayerData;
import com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler;
import com.android.systemui.media.controls.ui.view.MediaHostState;
import com.android.systemui.media.controls.ui.view.MediaScrollView;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.PageIndicator;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.quickactions.media.domain.interactor.MediaControlChipInteractor;
import com.android.systemui.surfaceeffects.view.loadingeffect.LoadingEffectView;
import com.android.systemui.surfaceeffects.view.ripple.MultiRippleController;
import com.android.systemui.surfaceeffects.view.turbulencenoise.TurbulenceNoiseController;
import com.android.systemui.surfaceeffects.view.turbulencenoise.TurbulenceNoiseView;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.systemui.util.animation.MeasurementInput;
import com.android.systemui.util.animation.TransitionLayout;
import com.android.systemui.util.animation.UniqueObjectHostView;
import com.android.systemui.util.animation.UniqueObjectHostViewKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.time.SystemClock;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaCarouselController implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final PathInterpolator TRANSFORM_BEZIER = new PathInterpolator(0.68f, 0.0f, 0.0f, 1.0f);
    private final ActivityStarter activityStarter;
    public boolean allowMediaPlayerOnLockScreen;
    private final ContentObserver animationScaleObserver;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Executor bgExecutor;
    private final CoroutineScope bgScope;
    private Locale carouselLocale;
    public int carouselMeasureHeight;
    public int carouselMeasureWidth;
    private final MediaCarouselController$configListener$1 configListener;
    private final ConfigurationController configurationController;
    private final Context context;
    public int currentCarouselHeight;
    public int currentCarouselWidth;
    public boolean currentlyDisableScrolling;
    public boolean currentlyShowingOnlyActive;
    private final MediaCarouselControllerLogger debugLogger;
    private MediaHostState desiredHostState;
    private final MediaCarouselControllerEx ext;
    private final GlobalSettings globalSettings;
    private final StateFlow isGoingToDozing;
    private final StateFlow isOnGone;
    public boolean isRtl;
    public boolean isUserInitiatedRemovalQueued;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final MediaCarouselController$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    private String lastFullyVisiblePlayerKey;
    private final MediaUiEventLogger logger;
    private MediaScrollView mediaCarousel;
    private final MediaCarouselScrollHandler mediaCarouselScrollHandler;
    private final ViewGroup mediaContent;
    private final MediaControlChipInteractor mediaControlChipInteractor;
    private final Provider mediaControlPanelFactory;
    public MediaDataManager.Listener mediaDataListener;
    private final ViewGroup mediaFrame;
    public int mediaFrameHeight;
    public int mediaFrameWidth;
    private final MediaHostStatesManager mediaHostStatesManager;
    private final MediaDataManager mediaManager;
    private final MediaReorderController mediaReorderController;
    private final MediaSeedlingControlEx mediaSeedlingControlEx;
    public boolean needsReordering;
    private PageIndicator pageIndicator;
    public boolean playersVisible;
    private final Lazy secureLockDeviceInteractor;
    private final SecureSettings secureSettings;
    public View settingsButton;
    private final SystemClock systemClock;
    private final DelayableExecutor uiExecutor;
    private Function0 updateHostVisibility;
    public Function0 updateUserVisibility;
    public int desiredLocation = -1;
    public int currentEndLocation = -1;
    public int currentStartLocation = -1;
    public float currentTransitionProgress = 1.0f;
    private Set<String> keysNeedRemoval = new LinkedHashSet();
    public boolean currentlyExpanded = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            MediaCarouselController mediaCarouselController = (MediaCarouselController) this.receiver;
            Companion companion = MediaCarouselController.Companion;
            mediaCarouselController.getClass();
            Iterator<MediaControlPanel> it = MediaPlayerData.INSTANCE.players().iterator();
            while (it.hasNext()) {
                it.next().setScreenState(zBooleanValue);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((Boolean) obj).booleanValue();
            MediaCarouselController mediaCarouselController = (MediaCarouselController) this.receiver;
            Companion companion = MediaCarouselController.Companion;
            mediaCarouselController.getClass();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((MediaCarouselController) this.receiver).onSwipeToDismiss();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            MediaCarouselController mediaCarouselController = (MediaCarouselController) this.receiver;
            Companion companion = MediaCarouselController.Companion;
            mediaCarouselController.updatePageIndicatorLocation();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$5, reason: invalid class name */
    final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            MediaCarouselController mediaCarouselController = (MediaCarouselController) this.receiver;
            Companion companion = MediaCarouselController.Companion;
            mediaCarouselController.updateSeekbarListening(zBooleanValue);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            ((MediaCarouselController) this.receiver).getClass();
            Iterator<T> it = MediaPlayerData.INSTANCE.players().iterator();
            while (it.hasNext()) {
                ((MediaControlPanel) it.next()).closeGuts(zBooleanValue);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((MediaCarouselController) this.receiver).onVisibleCardChanged();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static float calculateAlpha(float f, float f2, float f3) {
            return MediaCarouselController.TRANSFORM_BEZIER.getInterpolation(MathUtils.constrain((f - f2) / (f3 - f2), 0.0f, 1.0f));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$inflateSettingsButton$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class ViewOnClickListenerC14521 implements View.OnClickListener {
        public /* synthetic */ MediaCarouselController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.logger.logCarouselSettings();
            this.this$0.activityStarter.startActivity(MediaCarouselControllerKt.settingsIntent, true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$removePlayer$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class CallableC14531 implements Callable {
        public /* synthetic */ boolean $dismissMediaData;
        public /* synthetic */ String $key;

        @Override // java.util.concurrent.Callable
        public final Object call() {
            return KeyguardLogger$$ExternalSyntheticOutline0.m("normal: removed is null, key = ", this.$key, " dismissMediaData = ", this.$dismissMediaData);
        }
    }

    public MediaCarouselController(CoroutineScope coroutineScope, Context context, Provider provider, MediaReorderController mediaReorderController, MediaHostStatesManager mediaHostStatesManager, ActivityStarter activityStarter, SystemClock systemClock, DelayableExecutor delayableExecutor, Executor executor, CoroutineDispatcher coroutineDispatcher, MediaDataManager mediaDataManager, ConfigurationController configurationController, FalsingManager falsingManager, DumpManager dumpManager, MediaUiEventLogger mediaUiEventLogger, MediaCarouselControllerLogger mediaCarouselControllerLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardTransitionInteractor keyguardTransitionInteractor, GlobalSettings globalSettings, SecureSettings secureSettings, MediaControlChipInteractor mediaControlChipInteractor, Lazy lazy, MediaCarouselControllerEx mediaCarouselControllerEx, Provider provider2, MediaSeedlingControlEx mediaSeedlingControlEx, CoroutineScope coroutineScope2) {
        this.applicationScope = coroutineScope;
        this.context = context;
        this.mediaControlPanelFactory = provider;
        this.mediaReorderController = mediaReorderController;
        this.mediaHostStatesManager = mediaHostStatesManager;
        this.activityStarter = activityStarter;
        this.systemClock = systemClock;
        this.uiExecutor = delayableExecutor;
        this.bgExecutor = executor;
        this.backgroundDispatcher = coroutineDispatcher;
        this.mediaManager = mediaDataManager;
        this.configurationController = configurationController;
        this.logger = mediaUiEventLogger;
        this.debugLogger = mediaCarouselControllerLogger;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.globalSettings = globalSettings;
        this.secureSettings = secureSettings;
        this.mediaControlChipInteractor = mediaControlChipInteractor;
        this.secureLockDeviceInteractor = lazy;
        this.ext = mediaCarouselControllerEx;
        this.mediaSeedlingControlEx = mediaSeedlingControlEx;
        this.bgScope = coroutineScope2;
        this.animationScaleObserver = new MediaCarouselController$animationScaleObserver$1(delayableExecutor, 0);
        MediaCarouselController$configListener$1 mediaCarouselController$configListener$1 = new MediaCarouselController$configListener$1();
        mediaCarouselController$configListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configListener = mediaCarouselController$configListener$1;
        MediaCarouselController$keyguardUpdateMonitorCallback$1 mediaCarouselController$keyguardUpdateMonitorCallback$1 = new MediaCarouselController$keyguardUpdateMonitorCallback$1();
        mediaCarouselController$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = mediaCarouselController$keyguardUpdateMonitorCallback$1;
        this.updateHostVisibility = new MediaCarouselController$$ExternalSyntheticLambda0();
        Flow flowIsFinishedIn = keyguardTransitionInteractor.isFinishedIn(Scenes.Gone, KeyguardState.GONE);
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.TRUE;
        this.isOnGone = FlowKt.stateIn(flowIsFinishedIn, coroutineScope, eagerly, bool);
        this.isGoingToDozing = FlowKt.stateIn(keyguardTransitionInteractor.isInTransition(Edge.Companion.create$default(Edge.Companion, null, KeyguardState.DOZING, 1), null), coroutineScope, companion.getEagerly(), bool);
        dumpManager.registerNormalDumpable("MediaCarouselController", this);
        mediaCarouselControllerEx.bind(this);
        int i = 0;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.media_carousel, (ViewGroup) new UniqueObjectHostView(context), false);
        viewGroup.setLayoutDirection(3);
        this.mediaFrame = viewGroup;
        this.mediaCarousel = (MediaScrollView) viewGroup.requireViewById(R.id.media_carousel_scroller);
        this.pageIndicator = (PageIndicator) viewGroup.requireViewById(R.id.media_page_indicator);
        mediaCarouselControllerEx.initView(viewGroup);
        mediaCarouselControllerEx.addUpdateScreenState(new AnonymousClass1(1, this, MediaCarouselController.class, "updateSeekbarScreenState", "updateSeekbarScreenState(Z)V", 0));
        mediaCarouselControllerEx.addUpdatePanoramicAodState(new AnonymousClass2(1, this, MediaCarouselController.class, "updateSeekbarPanoramicAodState", "updateSeekbarPanoramicAodState(Z)V", 0));
        MediaCarouselScrollHandler mediaCarouselScrollHandler = new MediaCarouselScrollHandler(this.mediaCarousel, this.pageIndicator, delayableExecutor, new AnonymousClass3(0, this, MediaCarouselController.class, "onSwipeToDismiss", "onSwipeToDismiss()V", 0), new AnonymousClass4(0, this, MediaCarouselController.class, "updatePageIndicatorLocation", "updatePageIndicatorLocation()V", 0), new AnonymousClass5(1, this, MediaCarouselController.class, "updateSeekbarListening", "updateSeekbarListening(Z)V", 0), new AnonymousClass6(1, this, MediaCarouselController.class, "closeGuts", "closeGuts(Z)V", 0), falsingManager, new AnonymousClass7(0, this, MediaCarouselController.class, "onVisibleCardChanged", "onVisibleCardChanged()V", 0), mediaUiEventLogger, provider2);
        this.mediaCarouselScrollHandler = mediaCarouselScrollHandler;
        mediaCarouselScrollHandler.getExt().setOplusIndicator(mediaCarouselControllerEx.getOplusIndicator());
        this.carouselLocale = context.getResources().getConfiguration().getLocales().get(0);
        setRtl(ListPopupWindow$$ExternalSyntheticOutline0.m(context) == 1);
        inflateSettingsButton();
        this.mediaContent = (ViewGroup) this.mediaCarousel.requireViewById(R.id.media_carousel);
        configurationController.addCallback(mediaCarouselController$configListener$1);
        mediaReorderController.setCallback(new MediaCarouselController$setUpListenersAndCallbacks$1(0, this, MediaCarouselController.class, "reorderingCallback", "reorderingCallback()V", 0));
        MediaCarouselController$setUpListenersAndCallbacks$2 mediaCarouselController$setUpListenersAndCallbacks$2 = new MediaCarouselController$setUpListenersAndCallbacks$2();
        mediaCarouselController$setUpListenersAndCallbacks$2.this$0 = this;
        VarHandle.storeStoreFence();
        setMediaDataListener(mediaCarouselController$setUpListenersAndCallbacks$2);
        MediaCarouselController$setUpListenersAndCallbacks$3 mediaCarouselController$setUpListenersAndCallbacks$3 = new MediaCarouselController$setUpListenersAndCallbacks$3();
        mediaCarouselController$setUpListenersAndCallbacks$3.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.addOnLayoutChangeListener(mediaCarouselController$setUpListenersAndCallbacks$3);
        MediaCarouselController$setUpListenersAndCallbacks$4 mediaCarouselController$setUpListenersAndCallbacks$4 = new MediaCarouselController$setUpListenersAndCallbacks$4();
        mediaCarouselController$setUpListenersAndCallbacks$4.this$0 = this;
        VarHandle.storeStoreFence();
        mediaHostStatesManager.addCallback(mediaCarouselController$setUpListenersAndCallbacks$4);
        keyguardUpdateMonitor.registerCallback(mediaCarouselController$keyguardUpdateMonitorCallback$1);
        listenForAnyStateToLockscreenTransition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(coroutineScope);
        listenForAnyStateToDozingTransition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(coroutineScope);
        listenForAnyStateToGoneKeyguardTransition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(coroutineScope);
        listenForLockscreenSettingChanges$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(coroutineScope);
        MediaCarouselController$setUpListenersAndCallbacks$5 mediaCarouselController$setUpListenersAndCallbacks$5 = new MediaCarouselController$setUpListenersAndCallbacks$5(i);
        mediaCarouselController$setUpListenersAndCallbacks$5.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(mediaCarouselController$setUpListenersAndCallbacks$5);
    }

    public static final MediaViewHolder access$createMediaViewHolderInBg(MediaCarouselController mediaCarouselController) {
        mediaCarouselController.getClass();
        return MediaViewHolder.Companion.create(LayoutInflater.from(mediaCarouselController.context), mediaCarouselController.mediaContent);
    }

    public static final void access$reorderingCallback(MediaCarouselController mediaCarouselController) throws Resources.NotFoundException {
        if (mediaCarouselController.needsReordering) {
            mediaCarouselController.needsReordering = false;
            mediaCarouselController.reorderAllPlayers();
            mediaCarouselController.updatePageArrows();
        }
        Iterator<T> it = mediaCarouselController.keysNeedRemoval.iterator();
        while (it.hasNext()) {
            removePlayer$default(mediaCarouselController, (String) it.next(), mediaCarouselController.isUserInitiatedRemovalQueued, 2);
        }
        if (mediaCarouselController.keysNeedRemoval.size() > 0) {
            mediaCarouselController.updateHostVisibility.invoke();
        }
        mediaCarouselController.keysNeedRemoval.clear();
        mediaCarouselController.isUserInitiatedRemovalQueued = false;
        if (mediaCarouselController.updateUserVisibility != null) {
            mediaCarouselController.getUpdateUserVisibility().invoke();
        }
        mediaCarouselController.mediaCarouselScrollHandler.scrollToStart();
    }

    public static final void access$setupNewPlayer(MediaCarouselController mediaCarouselController, String str, MediaData mediaData, MediaViewHolder mediaViewHolder) throws Resources.NotFoundException {
        TransitionLayout player;
        MediaControlPanel mediaControlPanel = (MediaControlPanel) mediaCarouselController.mediaControlPanelFactory.get();
        MediaControlPanelExt mediaControlPanelExt = mediaControlPanel.mExt;
        SeekBarViewModel seekBarViewModel = mediaControlPanel.mSeekBarViewModel;
        MediaViewController mediaViewController = mediaControlPanel.mMediaViewController;
        boolean z = false;
        if (!mediaControlPanelExt.proxyAttachPlayer(mediaViewHolder, seekBarViewModel, mediaViewController)) {
            mediaControlPanel.mMediaViewHolder = mediaViewHolder;
            TransitionLayout player2 = mediaViewHolder.getPlayer();
            mediaControlPanel.mSeekBarObserver = new SeekBarObserver(mediaViewHolder);
            seekBarViewModel.getProgress().observeForever(mediaControlPanel.mSeekBarObserver);
            seekBarViewModel.attachTouchHandlers((SeekBar) mediaViewHolder.getSeekBar());
            seekBarViewModel.setScrubbingChangeListener(mediaControlPanel.mScrubbingChangeListener);
            seekBarViewModel.setEnabledChangeListener(mediaControlPanel.mEnabledChangeListener);
            seekBarViewModel.setContentDescriptionListener(mediaControlPanel.mContentDescriptionListener);
            mediaViewController.attach(player2);
            TransitionLayout player3 = mediaViewHolder.getPlayer();
            MediaControlPanel$$ExternalSyntheticLambda9 mediaControlPanel$$ExternalSyntheticLambda9 = new MediaControlPanel$$ExternalSyntheticLambda9();
            mediaControlPanel$$ExternalSyntheticLambda9.f$0 = mediaControlPanel;
            VarHandle.storeStoreFence();
            player3.setOnLongClickListener(mediaControlPanel$$ExternalSyntheticLambda9);
            mediaControlPanel.mMediaViewHolder.getAlbumView().setLayerType(2, null);
            TextView titleText = mediaControlPanel.mMediaViewHolder.getTitleText();
            TextView artistText = mediaControlPanel.mMediaViewHolder.getArtistText();
            CachingIconView explicitIndicator = mediaControlPanel.mMediaViewHolder.getExplicitIndicator();
            AnimatorSet animatorSetLoadAnimator = mediaControlPanel.loadAnimator(R.anim.media_metadata_enter, Interpolators.EMPHASIZED_DECELERATE, titleText, artistText, explicitIndicator);
            AnimatorSet animatorSetLoadAnimator2 = mediaControlPanel.loadAnimator(R.anim.media_metadata_exit, Interpolators.EMPHASIZED_ACCELERATE, titleText, artistText, explicitIndicator);
            mediaControlPanel.mMultiRippleController = new MultiRippleController(mediaViewHolder.getMultiRippleView());
            TurbulenceNoiseView turbulenceNoiseView = mediaViewHolder.getTurbulenceNoiseView();
            BlendMode blendMode = BlendMode.SCREEN;
            turbulenceNoiseView.setBlendMode(blendMode);
            LoadingEffectView loadingEffectView = mediaViewHolder.getLoadingEffectView();
            loadingEffectView.setBlendMode(blendMode);
            loadingEffectView.setVisibility(4);
            mediaControlPanel.mColorSchemeTransition = new ColorSchemeTransition(mediaControlPanel.mContext, mediaControlPanel.mMediaViewHolder, mediaControlPanel.mMultiRippleController, new TurbulenceNoiseController(turbulenceNoiseView));
            mediaControlPanel.mMetadataAnimationHandler = new MetadataAnimationHandler(animatorSetLoadAnimator2, animatorSetLoadAnimator);
        }
        mediaControlPanel.getMediaViewController().setSizeChangedListener(new MediaCarouselController$setupNewPlayer$1(0, mediaCarouselController, MediaCarouselController.class, "updateCarouselDimensions", "updateCarouselDimensions()V", 0));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        MediaViewHolder mediaViewHolder2 = mediaControlPanel.getMediaViewHolder();
        if (mediaViewHolder2 != null && (player = mediaViewHolder2.getPlayer()) != null) {
            player.setLayoutParams(layoutParams);
        }
        mediaControlPanel.bindPlayer(mediaData, str);
        if (mediaCarouselController.mediaCarouselScrollHandler.getVisibleToUser() && mediaCarouselController.currentlyExpanded) {
            z = true;
        }
        mediaControlPanel.setListening(z);
        MediaPlayerData.INSTANCE.addMediaPlayer(str, mediaData, mediaControlPanel, mediaCarouselController.systemClock, mediaCarouselController.debugLogger);
        mediaControlPanel.getMediaViewController().setCurrentState(mediaCarouselController.currentStartLocation, mediaCarouselController.currentEndLocation, mediaCarouselController.currentTransitionProgress, true, false);
        if (mediaData.getActive()) {
            mediaCarouselController.reorderAllPlayers();
        } else {
            mediaCarouselController.needsReordering = true;
        }
    }

    public static final void access$updateCarouselDimensions(MediaCarouselController mediaCarouselController) {
        mediaCarouselController.getClass();
        Iterator<MediaControlPanel> it = MediaPlayerData.INSTANCE.players().iterator();
        int iMax = 0;
        int iMax2 = 0;
        while (it.hasNext()) {
            MediaViewController mediaViewController = it.next().getMediaViewController();
            iMax = Math.max(iMax, mediaViewController.getCurrentWidth() + ((int) mediaViewController.getTranslationX()));
            iMax2 = Math.max(iMax2, mediaViewController.getCurrentHeight() + ((int) mediaViewController.getTranslationY()));
        }
        if (iMax == mediaCarouselController.currentCarouselWidth && iMax2 == mediaCarouselController.currentCarouselHeight) {
            return;
        }
        mediaCarouselController.currentCarouselWidth = iMax;
        mediaCarouselController.currentCarouselHeight = iMax2;
        mediaCarouselController.mediaCarouselScrollHandler.setCarouselBounds(iMax, iMax2);
        mediaCarouselController.updatePageIndicatorLocation();
        mediaCarouselController.updatePageIndicatorAlpha();
    }

    public static /* synthetic */ void getCurrentEndLocation$annotations() {
    }

    private static /* synthetic */ void getCurrentStartLocation$annotations() {
    }

    public static /* synthetic */ void getCurrentlyExpanded$annotations() {
    }

    private static /* synthetic */ void getDesiredLocation$annotations() {
    }

    public static /* synthetic */ void getMediaCarousel$annotations() {
    }

    public static /* synthetic */ void getPageIndicator$annotations() {
    }

    public static /* synthetic */ void getSettingsButton$annotations() {
    }

    public static /* synthetic */ void removePlayer$default(MediaCarouselController mediaCarouselController, String str, boolean z, int i) throws Resources.NotFoundException {
        boolean z2 = (i & 2) != 0;
        if ((i & 4) != 0) {
            z = false;
        }
        mediaCarouselController.removePlayer(str, z2, z);
    }

    public final boolean addOrUpdatePlayer(String str, String str2, MediaData mediaData, Runnable runnable) {
        String str3 = Trace.isTagEnabled(4096L) ? "MediaCarouselController#addOrUpdatePlayer" : null;
        boolean z = str3 != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str3);
        }
        try {
            if (!this.ext.needAddOrUpdatePlayer(mediaData)) {
                if (z) {
                    Trace.traceEnd(4096L);
                }
                return false;
            }
            MediaPlayerData mediaPlayerData = MediaPlayerData.INSTANCE;
            mediaPlayerData.moveIfExists(str2, str, null);
            MediaControlPanel mediaPlayer = mediaPlayerData.getMediaPlayer(str);
            if (mediaPlayer == null) {
                Executor executor = this.bgExecutor;
                MediaCarouselController$addOrUpdatePlayer$1$1 mediaCarouselController$addOrUpdatePlayer$1$1 = new MediaCarouselController$addOrUpdatePlayer$1$1();
                mediaCarouselController$addOrUpdatePlayer$1$1.this$0 = this;
                mediaCarouselController$addOrUpdatePlayer$1$1.$key = str;
                mediaCarouselController$addOrUpdatePlayer$1$1.$data = mediaData;
                mediaCarouselController$addOrUpdatePlayer$1$1.$onUiExecutionEnd = runnable;
                VarHandle.storeStoreFence();
                executor.execute(mediaCarouselController$addOrUpdatePlayer$1$1);
            } else {
                mediaPlayer.bindPlayer(mediaData, str);
                mediaPlayerData.addMediaPlayer(str, mediaData, mediaPlayer, this.systemClock, this.debugLogger);
                boolean zForceReorderingAllowed = this.ext.forceReorderingAllowed(mediaData, this.mediaContent, str);
                if (isReorderingAllowed$1() || zForceReorderingAllowed) {
                    reorderAllPlayers();
                } else {
                    this.needsReordering = true;
                }
                updatePageIndicator$1();
                this.mediaCarouselScrollHandler.onPlayersChanged();
                this.mediaControlChipInteractor.updateMediaControlChipModelLegacy(mediaPlayerData.getFirstActiveMediaData());
                UniqueObjectHostViewKt.setRequiresRemeasuring(this.mediaFrame, true);
                runnable.run();
            }
            boolean z2 = mediaPlayer == null;
            if (z) {
                Trace.traceEnd(4096L);
            }
            return z2;
        } finally {
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("keysNeedRemoval: " + this.keysNeedRemoval);
        MediaPlayerData mediaPlayerData = MediaPlayerData.INSTANCE;
        printWriter.println("dataKeys: " + mediaPlayerData.dataKeys());
        printWriter.println("orderedPlayerSortKeys: " + mediaPlayerData.playerKeys());
        printWriter.println("visiblePlayerSortKeys: " + mediaPlayerData.visiblePlayerKeys());
        printWriter.println("current size: " + this.currentCarouselWidth + " x " + this.currentCarouselHeight);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("location: ", this.desiredLocation, printWriter);
        MediaHostState mediaHostState = this.desiredHostState;
        Float fValueOf = mediaHostState != null ? Float.valueOf(mediaHostState.getExpansion()) : null;
        MediaHostState mediaHostState2 = this.desiredHostState;
        Boolean boolValueOf = mediaHostState2 != null ? Boolean.valueOf(mediaHostState2.getShowsOnlyActiveMedia()) : null;
        MediaHostState mediaHostState3 = this.desiredHostState;
        printWriter.println("state: " + fValueOf + ", only active " + boolValueOf + ", visible " + (mediaHostState3 != null ? Boolean.valueOf(mediaHostState3.getVisible()) : null));
        mediaPlayerData.getClass();
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "isSwipedAway: ", MediaPlayerData.isSwipedAway);
        boolean z = this.allowMediaPlayerOnLockScreen;
        StringBuilder sb = new StringBuilder("allowMediaPlayerOnLockScreen: ");
        sb.append(z);
        printWriter.println(sb.toString());
        printWriter.println("carousel children: ");
        int childCount = this.mediaContent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            CharSequence contentDescription = this.mediaContent.getChildAt(i).getContentDescription();
            printWriter.println("\t" + i + IssueRecordingState.TAG_TITLE_DELIMITER + ((Object) contentDescription) + " left " + this.mediaContent.getChildAt(i).getLeft());
        }
        printWriter.println("carousel scroll " + this.mediaCarousel.getRelativeScrollX() + ", translation " + this.mediaCarousel.getContentTranslation());
    }

    public final int getCurrentCarouselWidth() {
        return this.currentCarouselWidth;
    }

    public final int getCurrentEndLocation() {
        return this.currentEndLocation;
    }

    public final PendingIntent getCurrentVisibleMediaContentIntent() {
        MediaData data;
        MediaPlayerData.MediaSortKey mediaSortKey = (MediaPlayerData.MediaSortKey) CollectionsKt___CollectionsKt.elementAtOrNull(MediaPlayerData.INSTANCE.playerKeys(), this.mediaCarouselScrollHandler.getVisibleMediaIndex());
        if (mediaSortKey == null || (data = mediaSortKey.getData()) == null) {
            return null;
        }
        return data.getClickIntent();
    }

    public final boolean getCurrentlyExpanded() {
        return this.currentlyExpanded;
    }

    public final MediaCarouselControllerEx getExt() {
        return this.ext;
    }

    public final MediaScrollView getMediaCarousel() {
        return this.mediaCarousel;
    }

    public final MediaCarouselScrollHandler getMediaCarouselScrollHandler() {
        return this.mediaCarouselScrollHandler;
    }

    public final MediaDataManager.Listener getMediaDataListener() {
        MediaDataManager.Listener listener = this.mediaDataListener;
        if (listener != null) {
            return listener;
        }
        return null;
    }

    public final ViewGroup getMediaFrame() {
        return this.mediaFrame;
    }

    public final PageIndicator getPageIndicator() {
        return this.pageIndicator;
    }

    public final View getSettingsButton() {
        View view = this.settingsButton;
        if (view != null) {
            return view;
        }
        return null;
    }

    public final Function0 getUpdateHostVisibility() {
        return this.updateHostVisibility;
    }

    public final Function0 getUpdateUserVisibility() {
        Function0 function0 = this.updateUserVisibility;
        if (function0 != null) {
            return function0;
        }
        return null;
    }

    public final void inflateSettingsButton() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.context).inflate(R.layout.media_carousel_settings_button, this.mediaFrame, false);
        if (this.settingsButton != null) {
            this.mediaFrame.removeView(getSettingsButton());
        }
        this.settingsButton = viewGroup;
        this.mediaFrame.addView(getSettingsButton());
        this.mediaCarouselScrollHandler.onSettingsButtonUpdated(viewGroup);
        View settingsButton = getSettingsButton();
        ViewOnClickListenerC14521 viewOnClickListenerC14521 = new ViewOnClickListenerC14521();
        viewOnClickListenerC14521.this$0 = this;
        VarHandle.storeStoreFence();
        settingsButton.setOnClickListener(viewOnClickListenerC14521);
    }

    public final boolean isReorderingAllowed$1() {
        boolean z;
        MediaReorderController mediaReorderController = this.mediaReorderController;
        if (mediaReorderController.isCarouselCurrentlyVisible != null) {
            z = !((Boolean) mediaReorderController.isCarouselCurrentlyVisible$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().invoke()).booleanValue();
        } else {
            Log.w("MediaReorderCtrl", "checked visibility before initialization");
            z = true;
        }
        return z && ((Boolean) this.isOnGone.getValue()).booleanValue() && !((Boolean) this.isGoingToDozing.getValue()).booleanValue();
    }

    public final Job listenForAnyStateToDozingTransition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(CoroutineScope coroutineScope) {
        return BuildersKt.launch$default(coroutineScope, null, null, new MediaCarouselController$listenForAnyStateToDozingTransition$1(this, null), 3);
    }

    public final Job listenForAnyStateToGoneKeyguardTransition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(CoroutineScope coroutineScope) {
        return BuildersKt.launch$default(coroutineScope, null, null, new MediaCarouselController$listenForAnyStateToGoneKeyguardTransition$1(this, null), 3);
    }

    public final Job listenForAnyStateToLockscreenTransition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(CoroutineScope coroutineScope) {
        return BuildersKt.launch$default(coroutineScope, null, null, new MediaCarouselController$listenForAnyStateToLockscreenTransition$1(this, null), 3);
    }

    public final Job listenForLockscreenSettingChanges$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(CoroutineScope coroutineScope) {
        return BuildersKt.launch$default(coroutineScope, null, null, new MediaCarouselController$listenForLockscreenSettingChanges$1(this, null), 3);
    }

    public final void onCardVisibilityChanged() {
        MediaControlPanel mediaControlPanel;
        Runnable runnable;
        boolean visibleToUser = this.mediaCarouselScrollHandler.getVisibleToUser();
        int visibleMediaIndex = this.mediaCarouselScrollHandler.getVisibleMediaIndex();
        this.debugLogger.logCardVisibilityChanged(visibleMediaIndex, visibleToUser);
        if (visibleToUser) {
            MediaPlayerData mediaPlayerData = MediaPlayerData.INSTANCE;
            if (mediaPlayerData.players().size() <= visibleMediaIndex || (mediaControlPanel = mediaPlayerData.getMediaControlPanel(visibleMediaIndex)) == null || mediaControlPanel.mMediaData.getResumption() || (runnable = mediaControlPanel.mOnSuggestionSpaceVisibleRunnable) == null) {
                return;
            }
            runnable.run();
        }
    }

    public final Unit onDesiredLocationChanged(int i, MediaHostState mediaHostState, boolean z, long j, long j2) throws Throwable {
        long j3;
        long j4 = 4096;
        Unit unit = null;
        String str = Trace.isTagEnabled(4096L) ? "MediaCarouselController#onDesiredLocationChanged" : null;
        boolean z2 = str != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        if (mediaHostState != null) {
            try {
                if (this.desiredLocation != i) {
                    Executor executor = this.bgExecutor;
                    MediaCarouselController$onDesiredLocationChanged$1$1$1 mediaCarouselController$onDesiredLocationChanged$1$1$1 = new MediaCarouselController$onDesiredLocationChanged$1$1$1();
                    mediaCarouselController$onDesiredLocationChanged$1$1$1.this$0 = this;
                    mediaCarouselController$onDesiredLocationChanged$1$1$1.$desiredLocation = i;
                    VarHandle.storeStoreFence();
                    executor.execute(mediaCarouselController$onDesiredLocationChanged$1$1$1);
                }
                int i2 = this.desiredLocation;
                this.desiredLocation = i;
                this.desiredHostState = mediaHostState;
                setCurrentlyExpanded(mediaHostState.getExpansion() > 0.0f);
                if (i == 4) {
                    ((ImageView) getSettingsButton().requireViewById(R.id.settings_cog)).setColorFilter(this.context.getColor(android.R.color.primary_text_default_material_dark));
                } else {
                    ((ImageView) getSettingsButton().requireViewById(R.id.settings_cog)).setColorFilter(this.context.getColor(android.R.color.primary_text_holo_light));
                }
                boolean z3 = (this.currentlyExpanded || this.mediaManager.hasActiveMedia() || !mediaHostState.getShowsOnlyActiveMedia()) ? false : true;
                for (MediaControlPanel mediaControlPanel : MediaPlayerData.INSTANCE.players()) {
                    if (z) {
                        MediaViewController mediaViewController = mediaControlPanel.getMediaViewController();
                        mediaViewController.animateNextStateChange = true;
                        mediaViewController.animationDuration = j;
                        j3 = j4;
                        try {
                            mediaViewController.animationDelay = j2;
                        } catch (Throwable th) {
                            th = th;
                            if (z2) {
                                Trace.traceEnd(j3);
                            }
                            throw th;
                        }
                    } else {
                        j3 = j4;
                    }
                    if (z3 && mediaControlPanel.getMediaViewController().isGutsVisible) {
                        mediaControlPanel.closeGuts(!z);
                    }
                    mediaControlPanel.getMediaViewController().onLocationPreChange(mediaControlPanel.getMediaViewHolder(), i, i2);
                    j4 = j3;
                }
                j3 = j4;
                this.mediaCarouselScrollHandler.setShowsSettingsButton(!mediaHostState.getShowsOnlyActiveMedia());
                this.mediaCarouselScrollHandler.setFalsingProtectionNeeded(mediaHostState.getFalsingProtectionNeeded());
                boolean visible = mediaHostState.getVisible();
                if (visible != this.playersVisible) {
                    this.playersVisible = visible;
                    if (visible) {
                        this.mediaCarouselScrollHandler.resetTranslation(false);
                    }
                }
                updateCarouselSize();
                unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                j3 = j4;
            }
        } else {
            j3 = 4096;
        }
        if (z2) {
            Trace.traceEnd(j3);
        }
        return unit;
    }

    public final void onSwipeToDismiss() {
        MediaPlayerData.INSTANCE.setSwipedAway$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(true);
        this.logger.logSwipeDismiss();
        this.mediaManager.onSwipeToDismiss();
    }

    public final void onVisibleCardChanged() {
        MediaPlayerData.MediaSortKey mediaSortKey = (MediaPlayerData.MediaSortKey) CollectionsKt___CollectionsKt.elementAtOrNull(MediaPlayerData.INSTANCE.visiblePlayerKeys(), this.mediaCarouselScrollHandler.getVisibleMediaIndex());
        String key = mediaSortKey != null ? mediaSortKey.getKey() : null;
        if (Intrinsics.areEqual(key, this.lastFullyVisiblePlayerKey)) {
            return;
        }
        this.lastFullyVisiblePlayerKey = key;
        if (key != null) {
            onCardVisibilityChanged();
        }
    }

    public final MediaControlPanel removePlayer(String str, boolean z, boolean z2) throws Resources.NotFoundException {
        MediaPlayerData mediaPlayerData = MediaPlayerData.INSTANCE;
        MediaControlPanel mediaControlPanelRemoveMediaPlayer = mediaPlayerData.removeMediaPlayer(str, z);
        if (mediaControlPanelRemoveMediaPlayer == null) {
            CallableC14531 callableC14531 = new CallableC14531();
            callableC14531.$key = str;
            callableC14531.$dismissMediaData = z;
            VarHandle.storeStoreFence();
            OplusNotificationLogger.logMediaPanelDebug("MediaCarouselController", callableC14531);
        }
        if (mediaControlPanelRemoveMediaPlayer == null) {
            return null;
        }
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.mediaCarouselScrollHandler;
        MediaViewHolder mediaViewHolder = mediaControlPanelRemoveMediaPlayer.getMediaViewHolder();
        mediaCarouselScrollHandler.onPrePlayerRemoved(mediaViewHolder != null ? mediaViewHolder.getPlayer() : null);
        ViewGroup viewGroup = this.mediaContent;
        MediaViewHolder mediaViewHolder2 = mediaControlPanelRemoveMediaPlayer.getMediaViewHolder();
        viewGroup.removeView(mediaViewHolder2 != null ? mediaViewHolder2.getPlayer() : null);
        mediaControlPanelRemoveMediaPlayer.onDestroy();
        this.mediaCarouselScrollHandler.onPlayersChanged();
        this.mediaControlChipInteractor.updateMediaControlChipModelLegacy(mediaPlayerData.getFirstActiveMediaData());
        updatePageIndicator$1();
        if (z) {
            this.mediaManager.dismissMediaData(str, 0L, z2);
        }
        return mediaControlPanelRemoveMediaPlayer;
    }

    public final void reorderAllPlayers() throws Resources.NotFoundException {
        this.mediaContent.removeAllViews();
        int playerWidthPlusPadding = this.mediaCarouselScrollHandler.getPlayerWidthPlusPadding();
        int size = this.isRtl ? (MediaPlayerData.INSTANCE.players().size() - 1) * playerWidthPlusPadding : 0;
        Iterator<MediaControlPanel> it = MediaPlayerData.INSTANCE.players().iterator();
        while (it.hasNext()) {
            MediaViewHolder mediaViewHolder = it.next().getMediaViewHolder();
            if (mediaViewHolder != null) {
                TransitionLayout player = mediaViewHolder.getPlayer();
                player.layout(size, 0, player.getWidth() + size, player.getHeight());
                this.mediaContent.addView(player);
                size = this.isRtl ? size - playerWidthPlusPadding : size + playerWidthPlusPadding;
            }
        }
        this.mediaCarouselScrollHandler.onPlayersChanged();
        MediaControlChipInteractor mediaControlChipInteractor = this.mediaControlChipInteractor;
        MediaPlayerData mediaPlayerData = MediaPlayerData.INSTANCE;
        mediaControlChipInteractor.updateMediaControlChipModelLegacy(mediaPlayerData.getFirstActiveMediaData());
        mediaPlayerData.updateVisibleMediaPlayers();
        if (this.isRtl && this.mediaContent.getChildCount() > 0) {
            MediaCarouselScrollHandler.scrollToPlayer$default(this.mediaCarouselScrollHandler, 0);
        }
        if (mediaPlayerData.players().size() != this.mediaContent.getChildCount()) {
            Log.e("MediaCarouselController", MutableVectorKt$$ExternalSyntheticOutline0.m("Size of players list and number of views in carousel are out of sync. Players size is ", mediaPlayerData.players().size(), this.mediaContent.getChildCount(), ". View count is ", "."));
        }
    }

    public final void setCurrentCarouselWidth(int i) {
        this.currentCarouselWidth = i;
    }

    public final void setCurrentEndLocation(int i) {
        this.currentEndLocation = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setCurrentState(int r7, int r8, float r9, boolean r10) {
        /*
            r6 = this;
            int r0 = r6.currentStartLocation
            if (r7 != r0) goto L12
            int r0 = r6.currentEndLocation
            if (r8 != r0) goto L12
            float r0 = r6.currentTransitionProgress
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 != 0) goto L12
            if (r10 == 0) goto L11
            goto L12
        L11:
            return
        L12:
            r6.currentStartLocation = r7
            r6.currentEndLocation = r8
            r6.currentTransitionProgress = r9
            com.android.systemui.media.controls.ui.controller.MediaPlayerData r7 = com.android.systemui.media.controls.ui.controller.MediaPlayerData.INSTANCE
            java.util.List r7 = r7.players()
            java.util.Iterator r7 = r7.iterator()
        L22:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L3e
            java.lang.Object r8 = r7.next()
            com.android.systemui.media.controls.ui.controller.MediaControlPanel r8 = (com.android.systemui.media.controls.ui.controller.MediaControlPanel) r8
            com.android.systemui.media.controls.ui.controller.MediaViewController r0 = r8.getMediaViewController()
            int r1 = r6.currentStartLocation
            int r2 = r6.currentEndLocation
            float r3 = r6.currentTransitionProgress
            r5 = 0
            r4 = r10
            r0.setCurrentState(r1, r2, r3, r4, r5)
            goto L22
        L3e:
            com.android.systemui.media.controls.ui.controller.MediaHostStatesManager r7 = r6.mediaHostStatesManager
            java.util.Map r7 = r7.getMediaHostStates()
            int r8 = r6.currentEndLocation
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r7.get(r8)
            com.android.systemui.media.controls.ui.view.MediaHostState r8 = (com.android.systemui.media.controls.ui.view.MediaHostState) r8
            r9 = 1
            if (r8 == 0) goto L58
            boolean r8 = r8.getShowsOnlyActiveMedia()
            goto L59
        L58:
            r8 = r9
        L59:
            int r10 = r6.currentStartLocation
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object r10 = r7.get(r10)
            com.android.systemui.media.controls.ui.view.MediaHostState r10 = (com.android.systemui.media.controls.ui.view.MediaHostState) r10
            if (r10 == 0) goto L6c
            boolean r10 = r10.getShowsOnlyActiveMedia()
            goto L6d
        L6c:
            r10 = r8
        L6d:
            int r0 = r6.currentStartLocation
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r7.get(r0)
            com.android.systemui.media.controls.ui.view.MediaHostState r0 = (com.android.systemui.media.controls.ui.view.MediaHostState) r0
            r1 = 0
            if (r0 == 0) goto L81
            boolean r0 = r0.getDisableScrolling()
            goto L82
        L81:
            r0 = r1
        L82:
            int r2 = r6.currentEndLocation
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r7 = r7.get(r2)
            com.android.systemui.media.controls.ui.view.MediaHostState r7 = (com.android.systemui.media.controls.ui.view.MediaHostState) r7
            if (r7 == 0) goto L94
            boolean r1 = r7.getDisableScrolling()
        L94:
            boolean r7 = r6.currentlyShowingOnlyActive
            if (r7 != r8) goto Laf
            boolean r7 = r6.currentlyDisableScrolling
            if (r7 != r1) goto Laf
            float r7 = r6.currentTransitionProgress
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 != 0) goto La5
            goto Lbf
        La5:
            r2 = 0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 != 0) goto Lab
            goto Lbf
        Lab:
            if (r10 != r8) goto Laf
            if (r0 == r1) goto Lbf
        Laf:
            r6.currentlyShowingOnlyActive = r8
            r6.currentlyDisableScrolling = r1
            com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler r7 = r6.mediaCarouselScrollHandler
            r7.resetTranslation(r9)
            com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler r7 = r6.mediaCarouselScrollHandler
            boolean r8 = r6.currentlyDisableScrolling
            r7.setScrollingDisabled(r8)
        Lbf:
            r6.updatePageIndicatorAlpha()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaCarouselController.setCurrentState(int, int, float, boolean):void");
    }

    public final void setCurrentlyExpanded(boolean z) {
        if (this.currentlyExpanded != z) {
            this.currentlyExpanded = z;
            updateSeekbarListening(this.mediaCarouselScrollHandler.getVisibleToUser());
        }
    }

    public final void setMediaCarousel(MediaScrollView mediaScrollView) {
        this.mediaCarousel = mediaScrollView;
    }

    public final void setMediaDataListener(MediaDataManager.Listener listener) {
        this.mediaDataListener = listener;
    }

    public final void setPageIndicator(PageIndicator pageIndicator) {
        this.pageIndicator = pageIndicator;
    }

    public final void setRtl(boolean z) {
        if (z != this.isRtl) {
            this.isRtl = z;
            this.mediaFrame.setLayoutDirection(z ? 1 : 0);
            this.mediaCarouselScrollHandler.scrollToStart();
        }
    }

    public final void setUpdateHostVisibility(Function0 function0) {
        this.updateHostVisibility = function0;
    }

    public final void setUpdateUserVisibility(Function0 function0) {
        this.updateUserVisibility = function0;
    }

    public final void updateCarouselSize() {
        MeasurementInput measurementInput;
        MeasurementInput measurementInput2;
        MeasurementInput measurementInput3;
        MeasurementInput measurementInput4;
        MediaHostState mediaHostState = this.desiredHostState;
        int width = (mediaHostState == null || (measurementInput4 = mediaHostState.getMeasurementInput()) == null) ? 0 : measurementInput4.getWidth();
        MediaHostState mediaHostState2 = this.desiredHostState;
        int height = (mediaHostState2 == null || (measurementInput3 = mediaHostState2.getMeasurementInput()) == null) ? 0 : measurementInput3.getHeight();
        if ((width == this.carouselMeasureWidth || width == 0) && (height == this.carouselMeasureHeight || height == 0)) {
            return;
        }
        this.carouselMeasureWidth = width;
        this.carouselMeasureHeight = height;
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.qs_media_padding) + width;
        MediaHostState mediaHostState3 = this.desiredHostState;
        int widthMeasureSpec = (mediaHostState3 == null || (measurementInput2 = mediaHostState3.getMeasurementInput()) == null) ? 0 : measurementInput2.getWidthMeasureSpec();
        MediaHostState mediaHostState4 = this.desiredHostState;
        int heightMeasureSpec = (mediaHostState4 == null || (measurementInput = mediaHostState4.getMeasurementInput()) == null) ? 0 : measurementInput.getHeightMeasureSpec();
        MediaScrollView mediaScrollView = this.mediaCarousel;
        int measuredHeight = mediaScrollView.getMeasuredHeight();
        mediaScrollView.measure(widthMeasureSpec, heightMeasureSpec);
        mediaScrollView.layout(0, 0, width, measuredHeight);
        this.debugLogger.logMediaCarouselDimensions("update carousel size", ConvenienceExtensionsKt.getBoundsOnScreen(this.mediaCarousel), this.desiredLocation);
        ViewGroup viewGroup = this.mediaFrame;
        int measuredHeight2 = this.mediaCarousel.getMeasuredHeight();
        viewGroup.measure(widthMeasureSpec, heightMeasureSpec);
        viewGroup.layout(0, 0, width, measuredHeight2);
        this.mediaCarouselScrollHandler.setPlayerWidthPlusPadding(dimensionPixelSize);
    }

    public final void updatePageArrows() {
        MediaPlayerData mediaPlayerData = MediaPlayerData.INSTANCE;
        int size = mediaPlayerData.players().size();
        int i = 0;
        for (Object obj : mediaPlayerData.players()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            MediaControlPanel mediaControlPanel = (MediaControlPanel) obj;
            if (size == 1 || this.currentlyDisableScrolling) {
                mediaControlPanel.setPageArrowsVisible(false);
            } else {
                mediaControlPanel.setPageArrowsVisible(true);
                if (i == 0) {
                    mediaControlPanel.setPageLeftEnabled(false);
                    mediaControlPanel.setPageRightEnabled(true);
                } else if (i == size - 1) {
                    mediaControlPanel.setPageLeftEnabled(true);
                    mediaControlPanel.setPageRightEnabled(false);
                } else {
                    mediaControlPanel.setPageLeftEnabled(true);
                    mediaControlPanel.setPageRightEnabled(true);
                }
            }
            mediaControlPanel.getMediaViewController().refreshState();
            i = i2;
        }
    }

    public final void updatePageIndicator$1() {
        int childCount = this.mediaContent.getChildCount();
        this.ext.updatePageIndicator(this.pageIndicator, this.mediaContent.getChildCount());
        updatePageIndicatorAlpha();
        if (!this.needsReordering || childCount == 1) {
            updatePageArrows();
        }
    }

    public final void updatePageIndicatorAlpha() {
        Map<Integer, MediaHostState> mediaHostStates = this.mediaHostStatesManager.getMediaHostStates();
        MediaHostState mediaHostState = mediaHostStates.get(Integer.valueOf(this.currentEndLocation));
        boolean visible = mediaHostState != null ? mediaHostState.getVisible() : false;
        MediaHostState mediaHostState2 = mediaHostStates.get(Integer.valueOf(this.currentStartLocation));
        boolean visible2 = mediaHostState2 != null ? mediaHostState2.getVisible() : false;
        float fLerp = 1.0f;
        float f = visible2 ? 1.0f : 0.0f;
        MediaHostState mediaHostState3 = mediaHostStates.get(Integer.valueOf(this.currentEndLocation));
        float fCalculateIndicatorAlpha = this.ext.calculateIndicatorAlpha(visible, mediaHostState3 != null ? mediaHostState3.getSquishFraction() : 1.0f, this.pageIndicator, this.mediaCarousel);
        if (!visible || !visible2) {
            float f2 = this.currentTransitionProgress;
            if (!visible) {
                f2 = 1.0f - f2;
            }
            fLerp = MathUtils.lerp(f, fCalculateIndicatorAlpha, MathUtils.constrain(MathUtils.map(0.95f, 1.0f, 0.0f, 1.0f, f2), 0.0f, 1.0f));
        }
        this.pageIndicator.setAlpha(fLerp);
        this.ext.updatePageIndicatorAlpha(fLerp);
    }

    public final void updatePageIndicatorLocation() {
        int width;
        int width2;
        if (this.ext.proxyUpdatePageIndicatorLocation()) {
            return;
        }
        if (this.isRtl) {
            width = this.pageIndicator.getWidth();
            width2 = this.currentCarouselWidth;
        } else {
            width = this.currentCarouselWidth;
            width2 = this.pageIndicator.getWidth();
        }
        this.pageIndicator.setTranslationX(this.mediaCarouselScrollHandler.getContentTranslation() + ((width - width2) / 2.0f));
        this.pageIndicator.setTranslationY((this.mediaCarousel.getMeasuredHeight() - this.pageIndicator.getHeight()) - ((ViewGroup.MarginLayoutParams) this.pageIndicator.getLayoutParams()).bottomMargin);
    }

    public final void updatePlayers() throws Resources.NotFoundException {
        this.pageIndicator.setTintList(ColorStateList.valueOf(this.context.getColor(R.color.media_paging_indicator)));
        MediaCarouselController$setUpListenersAndCallbacks$5 mediaCarouselController$setUpListenersAndCallbacks$5 = new MediaCarouselController$setUpListenersAndCallbacks$5(1);
        mediaCarouselController$setUpListenersAndCallbacks$5.this$0 = this;
        VarHandle.storeStoreFence();
        Iterator<T> it = MediaPlayerData.INSTANCE.mediaData().iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.component1();
            MediaData mediaData = (MediaData) pair.component2();
            removePlayer$default(this, str, false, 4);
            addOrUpdatePlayer(str, null, mediaData, mediaCarouselController$setUpListenersAndCallbacks$5);
        }
    }

    public final void updateSeekbarListening(boolean z) {
        Iterator<MediaControlPanel> it = MediaPlayerData.INSTANCE.players().iterator();
        while (it.hasNext()) {
            it.next().setListening(z && this.currentlyExpanded);
        }
    }
}
