package com.android.systemui.media.controls.ui.controller;

import android.content.Context;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.OplusUtilsEx;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.media.MediaSeedlingControlEx;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.remedia.ui.viewmodel.MediaFalsingSystem;
import com.android.systemui.media.remedia.ui.viewmodel.MediaFalsingSystemImpl;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.stack.MediaContainerView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.animation.UniqueObjectHostView;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardMediaController implements Dumpable {
    private final MutableState _isMediaVisibleOnLockscreen;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final KeyguardBypassController bypassController;
    private final ComposeView composeView;
    private final ConfigurationController configurationController;
    private final Context context;
    public int distanceForFullShadeTransition;
    private final MediaFalsingSystem falsingSystem;
    private final MutableState fullShadeTransitionProgress$delegate;
    public int lastUsedStatusBarState = -1;
    private final KeyguardMediaControllerLogger logger;
    private final MediaCarouselInteractor mediaCarouselInteractor;
    private final MediaHierarchyManager mediaHierarchyManager;
    private final MediaHost mediaHost;
    private final MediaSeedlingControlEx mediaSeedlingControlEx;
    private final MediaViewModel.Factory mediaViewModelFactory;
    private final Lazy nsslControllerExtImpl;
    private final SecureSettings secureSettings;
    private MediaContainerView singlePaneContainer;
    private ViewGroup splitShadeContainer;
    private final SplitShadeStateController splitShadeStateController;
    private final SysuiStatusBarStateController statusBarStateController;
    public boolean useSplitShade;
    private Function1 visibilityChangedListener;
    private final MutableState visible$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.KeyguardMediaController$attachSinglePaneContainer$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((KeyguardMediaController) this.receiver).onMediaHostVisibilityChanged(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.KeyguardMediaController$listenForLockscreenSettingChanges$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C14511 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.media.controls.ui.controller.KeyguardMediaController$listenForLockscreenSettingChanges$1$1, reason: invalid class name and collision with other inner class name */
        final class C03201 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03201 c03201 = new C03201(2, continuation);
                c03201.L$0 = obj;
                return c03201;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03201) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.label = 1;
                    if (flowCollector.emit(unit, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.media.controls.ui.controller.KeyguardMediaController$listenForLockscreenSettingChanges$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ KeyguardMediaController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(KeyguardMediaController keyguardMediaController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardMediaController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
                anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((AnonymousClass3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getClass();
                KeyguardMediaController keyguardMediaController = this.this$0;
                keyguardMediaController.onMediaHostVisibilityChanged(keyguardMediaController.mediaHost.getVisible());
                return Unit.INSTANCE;
            }
        }

        public C14511(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardMediaController.this.new C14511(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14511) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(KeyguardMediaController.this.secureSettings, -1, "media_controls_lock_screen"), new C03201(2, null));
                KeyguardMediaController keyguardMediaController = KeyguardMediaController.this;
                KeyguardMediaController$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1 keyguardMediaController$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1 = new KeyguardMediaController$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1();
                keyguardMediaController$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
                keyguardMediaController$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1.this$0 = keyguardMediaController;
                VarHandle.storeStoreFence();
                Flow flowFlowOn = FlowKt.flowOn(FlowKt.distinctUntilChanged(keyguardMediaController$listenForLockscreenSettingChanges$1$invokeSuspend$$inlined$map$1), KeyguardMediaController.this.backgroundDispatcher);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(KeyguardMediaController.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowFlowOn, anonymousClass3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$NpB6Tv8-ZiHKXgdy9NlY7gCDmtk, reason: not valid java name */
    public static Unit m6093$r8$lambda$NpB6Tv8ZiHKXgdy9NlY7gCDmtk(State state, GraphicsLayerScope graphicsLayerScope) {
        ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(setComposeContent$lambda$12$lambda$3(state));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$eUB5kpTffI4o7M29kLF1daV4F94(com.android.systemui.media.controls.ui.controller.KeyguardMediaController r16, androidx.compose.runtime.Composer r17, int r18) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.KeyguardMediaController.$r8$lambda$eUB5kpTffI4o7M29kLF1daV4F94(com.android.systemui.media.controls.ui.controller.KeyguardMediaController, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public KeyguardMediaController(MediaHost mediaHost, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, KeyguardBypassController keyguardBypassController, SysuiStatusBarStateController sysuiStatusBarStateController, Context context, MediaSeedlingControlEx mediaSeedlingControlEx, MediaHierarchyManager mediaHierarchyManager, ConfigurationController configurationController, SplitShadeStateController splitShadeStateController, KeyguardMediaControllerLogger keyguardMediaControllerLogger, DumpManager dumpManager, Lazy lazy, MediaViewModel.Factory factory, MediaCarouselInteractor mediaCarouselInteractor, MediaFalsingSystem mediaFalsingSystem, SecureSettings secureSettings) {
        this.mediaHost = mediaHost;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.bypassController = keyguardBypassController;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.context = context;
        this.mediaSeedlingControlEx = mediaSeedlingControlEx;
        this.mediaHierarchyManager = mediaHierarchyManager;
        this.configurationController = configurationController;
        this.splitShadeStateController = splitShadeStateController;
        this.logger = keyguardMediaControllerLogger;
        this.nsslControllerExtImpl = lazy;
        this.mediaViewModelFactory = factory;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        this.falsingSystem = mediaFalsingSystem;
        this.secureSettings = secureSettings;
        Boolean bool = Boolean.FALSE;
        this.visible$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.fullShadeTransitionProgress$delegate = SnapshotStateKt.mutableStateOf(Float.valueOf(0.0f), SnapshotStateKt.structuralEqualityPolicy());
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new KeyguardMediaController$composeView$1$1(composeView, this, null), 3);
        this.composeView = composeView;
        this._isMediaVisibleOnLockscreen = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        dumpManager.registerDumpable(this);
        mediaHost.setExpansion(1.0f);
        mediaHost.setShowsOnlyActiveMedia(true);
        mediaHost.setFalsingProtectionNeeded(true);
        mediaHost.init(2);
        listenForLockscreenSettingChanges(coroutineScope);
        KeyguardMediaController$setUpListenersAndCallbacks$2 keyguardMediaController$setUpListenersAndCallbacks$2 = new KeyguardMediaController$setUpListenersAndCallbacks$2();
        keyguardMediaController$setUpListenersAndCallbacks$2.this$0 = this;
        VarHandle.storeStoreFence();
        sysuiStatusBarStateController.addCallback(keyguardMediaController$setUpListenersAndCallbacks$2);
        KeyguardMediaController$setUpListenersAndCallbacks$3 keyguardMediaController$setUpListenersAndCallbacks$3 = new KeyguardMediaController$setUpListenersAndCallbacks$3();
        keyguardMediaController$setUpListenersAndCallbacks$3.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(keyguardMediaController$setUpListenersAndCallbacks$3);
        updateResources$7();
    }

    private final ViewGroup getActiveContainer() {
        return this.useSplitShade ? this.splitShadeContainer : this.singlePaneContainer;
    }

    private final float getFullShadeTransitionProgress() {
        return ((Number) this.fullShadeTransitionProgress$delegate.getValue()).floatValue();
    }

    public static /* synthetic */ void getUseSplitShade$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setComposeContent(ComposeView composeView) {
        KeyguardMediaController$$ExternalSyntheticLambda0 keyguardMediaController$$ExternalSyntheticLambda0 = new KeyguardMediaController$$ExternalSyntheticLambda0();
        keyguardMediaController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1335891957, true, keyguardMediaController$$ExternalSyntheticLambda0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float setComposeContent$lambda$12$lambda$2$lambda$1(KeyguardMediaController keyguardMediaController) {
        return RangesKt___RangesKt.coerceIn(1.0f - (keyguardMediaController.getFullShadeTransitionProgress() / 0.25f), 0.0f, 1.0f);
    }

    private static final float setComposeContent$lambda$12$lambda$3(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setComposeContent$lambda$12$lambda$5$lambda$4(KeyguardMediaController keyguardMediaController) {
        return ((MediaFalsingSystemImpl) keyguardMediaController.falsingSystem).isFalseTouch(21);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setComposeContent$lambda$12$lambda$7$lambda$6(KeyguardMediaController keyguardMediaController) {
        keyguardMediaController.mediaCarouselInteractor.onSwipeToDismiss();
        return Unit.INSTANCE;
    }

    private final void setFullShadeTransitionProgress(float f) {
        this.fullShadeTransitionProgress$delegate.setValue(Float.valueOf(f));
    }

    private final void setMediaVisibleOnLockscreen(boolean z) {
        this._isMediaVisibleOnLockscreen.setValue(Boolean.valueOf(z));
        onMediaHostVisibilityChanged(z);
    }

    private final void setVisible(boolean z) {
        this.visible$delegate.setValue(Boolean.valueOf(z));
    }

    public final void attachSinglePaneContainer(MediaContainerView mediaContainerView) {
        KeyguardMediaController keyguardMediaController;
        boolean z = this.singlePaneContainer == null;
        this.singlePaneContainer = mediaContainerView;
        if (z) {
            keyguardMediaController = this;
            this.mediaHost.addVisibilityChangeListener(new AnonymousClass1(1, keyguardMediaController, KeyguardMediaController.class, "onMediaHostVisibilityChanged", "onMediaHostVisibilityChanged(Z)V", 0));
        } else {
            keyguardMediaController = this;
        }
        keyguardMediaController.reattachHostView();
        keyguardMediaController.onMediaHostVisibilityChanged(keyguardMediaController.mediaHost.getVisible());
        MediaContainerView mediaContainerView2 = keyguardMediaController.singlePaneContainer;
        if (mediaContainerView2 != null) {
            mediaContainerView2.setImportantForAccessibility(2);
        }
    }

    public final void attachSplitShadeContainer(ViewGroup viewGroup) {
        this.splitShadeContainer = viewGroup;
        reattachHostView();
        refreshMediaPosition("attachSplitShadeContainer");
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("KeyguardMediaController");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "Self", this);
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "visible", Boolean.valueOf(getVisible()));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "useSplitShade", Boolean.valueOf(this.useSplitShade));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "bypassController.bypassEnabled", Boolean.valueOf(this.bypassController.getBypassEnabled()));
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "singlePaneContainer", this.singlePaneContainer);
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "splitShadeContainer", this.splitShadeContainer);
            int i = this.lastUsedStatusBarState;
            if (i != -1) {
                DumpUtilsKt.println(indentingPrintWriterAsIndenting, "lastUsedStatusBarState", StatusBarState.toString(i));
            }
            DumpUtilsKt.println(indentingPrintWriterAsIndenting, "statusBarStateController.state", StatusBarState.toString(this.statusBarStateController.getState()));
            indentingPrintWriterAsIndenting.decreaseIndent();
        } catch (Throwable th) {
            indentingPrintWriterAsIndenting.decreaseIndent();
            throw th;
        }
    }

    public final MediaContainerView getSinglePaneContainer() {
        return this.singlePaneContainer;
    }

    public final boolean getUseSplitShade() {
        return this.useSplitShade;
    }

    public final Function1 getVisibilityChangedListener() {
        return this.visibilityChangedListener;
    }

    public final boolean getVisible() {
        return ((Boolean) this.visible$delegate.getValue()).booleanValue();
    }

    public final boolean isWithinMediaViewBounds(int i, int i2) {
        return this.mediaHost.getVisible() && ConvenienceExtensionsKt.getBoundsOnScreen(this.mediaHost.getHostView()).contains(i, i2);
    }

    public final Job listenForLockscreenSettingChanges(CoroutineScope coroutineScope) {
        return BuildersKt.launch$default(coroutineScope, null, null, new C14511(null), 3);
    }

    public final void onMediaHostVisibilityChanged(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        refreshMediaPosition("onMediaHostVisibilityChanged");
        if (z) {
            boolean zIsOplusLogic = ((OplusUtilsEx) DependencyEx.sDependency.getDependency(OplusUtilsEx.class)).isOplusLogic();
            MediaHost mediaHost = this.mediaHost;
            if (!zIsOplusLogic) {
                ViewGroup.LayoutParams layoutParams2 = mediaHost.getHostView().getLayoutParams();
                layoutParams2.height = -2;
                layoutParams2.width = -1;
            } else {
                UniqueObjectHostView hostView = mediaHost.getHostView();
                if (hostView == null || (layoutParams = hostView.getLayoutParams()) == null) {
                    return;
                }
                layoutParams.height = -2;
                layoutParams.width = -1;
            }
        }
    }

    public final void reattachHostView() {
        ViewGroup viewGroup;
        boolean z = this.useSplitShade;
        ViewGroup viewGroup2 = this.splitShadeContainer;
        if (z) {
            viewGroup2 = this.singlePaneContainer;
            viewGroup = viewGroup2;
        } else {
            viewGroup = this.singlePaneContainer;
        }
        if (viewGroup2 != null && viewGroup2.getChildCount() == 1) {
            viewGroup2.removeAllViews();
        }
        if (viewGroup == null || viewGroup.getChildCount() != 0) {
            return;
        }
        ViewParent parent = this.mediaHost.getHostView().getParent();
        if (parent != null) {
            ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(this.mediaHost.getHostView());
            }
        }
        viewGroup.addView(this.mediaHost.getHostView());
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshMediaPosition(java.lang.String r12) {
        /*
            r11 = this;
            com.android.systemui.statusbar.SysuiStatusBarStateController r0 = r11.statusBarStateController
            int r5 = r0.getState()
            r0 = 0
            r10 = 1
            if (r5 == r10) goto L10
            r1 = 2
            if (r5 != r1) goto Le
            goto L10
        Le:
            r6 = r0
            goto L11
        L10:
            r6 = r10
        L11:
            com.android.systemui.media.controls.ui.view.MediaHost r1 = r11.mediaHost
            boolean r1 = r1.getVisible()
            if (r1 == 0) goto L23
            com.android.systemui.media.controls.ui.controller.MediaHierarchyManager r1 = r11.mediaHierarchyManager
            boolean r1 = r1.getAllowMediaPlayerOnLockScreen()
            if (r1 == 0) goto L23
            r7 = r10
            goto L24
        L23:
            r7 = r0
        L24:
            com.android.systemui.statusbar.phone.KeyguardBypassController r1 = r11.bypassController
            boolean r1 = r1.getBypassEnabled()
            r8 = r1 ^ 1
            boolean r4 = r11.useSplitShade
            if (r4 != 0) goto L32
            r9 = r10
            goto L3a
        L32:
            com.android.systemui.statusbar.SysuiStatusBarStateController r2 = r11.statusBarStateController
            boolean r2 = r2.isDozing()
            r2 = r2 ^ r10
            r9 = r2
        L3a:
            if (r7 == 0) goto L44
            if (r1 != 0) goto L44
            if (r6 == 0) goto L44
            if (r9 == 0) goto L44
            r1 = r10
            goto L45
        L44:
            r1 = r0
        L45:
            r11.setVisible(r1)
            com.android.systemui.media.controls.ui.controller.KeyguardMediaControllerLogger r1 = r11.logger
            boolean r3 = r11.getVisible()
            r2 = r12
            r1.logRefreshMediaPosition(r2, r3, r4, r5, r6, r7, r8, r9)
            android.view.ViewGroup r12 = r11.getActiveContainer()
            com.android.systemui.media.controls.ui.controller.KeyguardMediaControllerLogger r1 = r11.logger
            java.lang.String r2 = "before refreshMediaPosition"
            r1.logActiveMediaContainer(r2, r12)
            com.android.systemui.statusbar.phone.KeyguardBypassController r1 = r11.bypassController
            boolean r1 = r1.getBypassEnabled()
            if (r1 != 0) goto L78
            if (r6 == 0) goto L78
            boolean r1 = r11.useSplitShade
            if (r1 != 0) goto L6d
            r1 = r10
            goto L74
        L6d:
            com.android.systemui.statusbar.SysuiStatusBarStateController r1 = r11.statusBarStateController
            boolean r1 = r1.isDozing()
            r1 = r1 ^ r10
        L74:
            if (r1 == 0) goto L78
            r1 = r10
            goto L79
        L78:
            r1 = r0
        L79:
            com.android.systemui.media.MediaSeedlingControlEx r2 = r11.mediaSeedlingControlEx
            boolean r2 = r2.isSupportMediaSeedlingOnNotification()
            com.android.systemui.media.MediaSeedlingControlEx r3 = r11.mediaSeedlingControlEx
            if (r1 == 0) goto L86
            if (r2 == 0) goto L86
            goto L87
        L86:
            r10 = r0
        L87:
            r3.setMediaSeedlingItemRowVisibility(r10)
            boolean r1 = r11.getVisible()
            r3 = 8
            if (r1 == 0) goto Lae
            if (r2 != 0) goto Lae
            boolean r1 = r11.useSplitShade
            if (r1 == 0) goto La3
            android.view.ViewGroup r1 = r11.splitShadeContainer
            r11.setVisibility(r0, r1)
            com.android.systemui.statusbar.notification.stack.MediaContainerView r0 = r11.singlePaneContainer
            r11.setVisibility(r3, r0)
            goto Lb8
        La3:
            com.android.systemui.statusbar.notification.stack.MediaContainerView r1 = r11.singlePaneContainer
            r11.setVisibility(r0, r1)
            android.view.ViewGroup r0 = r11.splitShadeContainer
            r11.setVisibility(r3, r0)
            goto Lb8
        Lae:
            android.view.ViewGroup r0 = r11.splitShadeContainer
            r11.setVisibility(r3, r0)
            com.android.systemui.statusbar.notification.stack.MediaContainerView r0 = r11.singlePaneContainer
            r11.setVisibility(r3, r0)
        Lb8:
            java.lang.Class<com.android.systemui.statusbar.LockScreenNotificationDispatcher> r0 = com.android.systemui.statusbar.LockScreenNotificationDispatcher.class
            com.android.systemui.DependencyEx r1 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r0 = r1.getDependency(r0)
            com.android.systemui.statusbar.LockScreenNotificationDispatcher r0 = (com.android.systemui.statusbar.LockScreenNotificationDispatcher) r0
            r0.updateNotificationListOnKg()
            com.android.systemui.media.controls.ui.controller.KeyguardMediaControllerLogger r0 = r11.logger
            java.lang.String r1 = "after refreshMediaPosition"
            r0.logActiveMediaContainer(r1, r12)
            r11.lastUsedStatusBarState = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.KeyguardMediaController.refreshMediaPosition(java.lang.String):void");
    }

    public final void setTransitionToFullShadeAmount(float f) {
        float fSaturate = MathUtils.saturate(f / this.distanceForFullShadeTransition);
        if (fSaturate <= 1.0f || fSaturate >= 0.0f) {
            setFullShadeTransitionProgress(fSaturate);
        }
    }

    public final void setUseSplitShade(boolean z) {
        if (this.useSplitShade == z) {
            return;
        }
        this.useSplitShade = z;
        reattachHostView();
        refreshMediaPosition("useSplitShade changed");
    }

    public final void setVisibility(int i, ViewGroup viewGroup) {
        Function1 function1;
        if (viewGroup == null) {
            return;
        }
        boolean z = i == 0;
        if (!(viewGroup instanceof MediaContainerView)) {
            viewGroup.setVisibility(i);
            return;
        }
        MediaContainerView mediaContainerView = (MediaContainerView) viewGroup;
        int visibility = mediaContainerView.getVisibility();
        mediaContainerView.setKeyguardVisibility(z);
        if (visibility != i && (function1 = this.visibilityChangedListener) != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        ((NotificationStackScrollLayoutControllerExt) this.nsslControllerExtImpl.get()).updateHasSeedingOrMediaContainerValue();
    }

    public final void setVisibilityChangedListener(Function1 function1) {
        this.visibilityChangedListener = function1;
    }

    public final void updateResources$7() {
        this.distanceForFullShadeTransition = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_media_transition_distance);
        setUseSplitShade(this.splitShadeStateController.shouldUseSplitNotificationShade(this.context.getResources()));
    }
}
