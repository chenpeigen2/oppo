package com.oplus.systemui.qs;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.privacy.OngoingPrivacyChip;
import com.android.systemui.qs.ChipVisibilityListener;
import com.android.systemui.qs.ExpandableNode;
import com.android.systemui.qs.HeaderPrivacyIconsController;
import com.android.systemui.qs.QSNode;
import com.android.systemui.qs.deprecated.BaseQuickStatusBarHeader;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.shade.carrier.ShadeCarrierGroup;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.util.LargeScreenUtils;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import com.oplus.systemui.qs.privacy.HeaderPrivacyIconsControllerFactory;
import com.oplus.systemui.qs.utils.SpringOverScroller;
import com.oplus.systemui.qs.widget.OplusSecondCarrierText;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.statusbar.pipeline.battery.StatBatteryMeterViewController;
import com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractor;
import com.oplus.systemui.statusbar.util.OplusStatusBarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQuickStatusBarHeaderController extends ViewController implements QSNode, ChipVisibilityListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQuickStatusBarHeaderController";
    private final StatBatteryMeterViewController mBatteryMeterViewController;
    private ViewGroup mClockContainer;
    private ExpandableNode.OnStateListener mContainer;
    public float mExpandTopGap;
    public boolean mExpanded;
    public float mExpansion;
    private final FeatureFlags mFeatureFlags;
    private final StatusIconContainer mIconContainer;
    private final TintedIconManager mIconManager;
    public boolean mIsRemoved;
    public final boolean mIsSeparateNotificationAndQs;
    public boolean mLastCarrierMarqueeAllowedByPanel;
    public boolean mListening;
    public boolean mPanelExpanded;
    public float mPanelFraction;
    public boolean mPanelListenersRegistered;
    public boolean mPanelTracking;
    private final PerDisplayRepository mPerDisplaySubcomponentRepo;
    private HeaderPrivacyIconsController mPrivacyIconsController;
    private final ShadeCarrierGroupController mQSCarrierGroupController;
    private OplusSecondCarrierText mQsHeaderCarrierText;
    private final ShadeExpansionListener mShadeExpansionListener;
    private final StatusBarIconController mStatusBarIconController;
    private ViewGroup mStatusIconsView;
    private final OplusMobileIconsInteractor oplusMobileIconsInteractor;
    private final OplusSeparateNotificationAndQSState separateNotificationAndQSState;
    private final ShadeExpansionStateManager shadeExpansionStateManager;
    private final View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQuickStatusBarHeaderController$onInit$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewController.OnConfigurationChangedListener, ShadeCarrierGroupController.OnSingleCarrierChangedListener {
        public /* synthetic */ OplusQuickStatusBarHeaderController this$0;

        @Override // com.android.systemui.util.ViewController.OnConfigurationChangedListener
        public void onConfigurationChange(Configuration configuration) throws Resources.NotFoundException {
            this.this$0.updateResources$6();
        }

        @Override // com.android.systemui.shade.carrier.ShadeCarrierGroupController.OnSingleCarrierChangedListener
        public void onSingleCarrierChanged(boolean z) {
            ((BaseQuickStatusBarHeader) this.this$0.mView).setIsSingleCarrier(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQuickStatusBarHeaderController$onInit$2, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.OplusQuickStatusBarHeaderController$onInit$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusQuickStatusBarHeaderController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.OplusQuickStatusBarHeaderController$onInit$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C08261 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusQuickStatusBarHeaderController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.qs.OplusQuickStatusBarHeaderController$onInit$2$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C08271 implements FlowCollector {
                    public /* synthetic */ OplusQuickStatusBarHeaderController this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        View view = this.this$0.mView;
                        OplusQuickStatusBarHeader oplusQuickStatusBarHeader = view instanceof OplusQuickStatusBarHeader ? (OplusQuickStatusBarHeader) view : null;
                        if (oplusQuickStatusBarHeader != null) {
                            oplusQuickStatusBarHeader.setDualSim(zBooleanValue);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08261(OplusQuickStatusBarHeaderController oplusQuickStatusBarHeaderController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusQuickStatusBarHeaderController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08261(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08261) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow stateFlowIsDualSim = this.this$0.oplusMobileIconsInteractor.isDualSim();
                        OplusQuickStatusBarHeaderController oplusQuickStatusBarHeaderController = this.this$0;
                        C08271 c08271 = new C08271();
                        c08271.this$0 = oplusQuickStatusBarHeaderController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsDualSim.collect(c08271, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OplusQuickStatusBarHeaderController oplusQuickStatusBarHeaderController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusQuickStatusBarHeaderController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new C08261(this.this$0, null), 3);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = OplusQuickStatusBarHeaderController.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(OplusQuickStatusBarHeaderController.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.qs.OplusQuickStatusBarHeaderController$updateColor$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class RunnableC22001 implements Runnable {
        public /* synthetic */ OplusQuickStatusBarHeaderController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusQuickStatusBarHeaderController oplusQuickStatusBarHeaderController = this.this$0;
            View view = oplusQuickStatusBarHeaderController.mView;
            OplusQuickStatusBarHeader oplusQuickStatusBarHeader = view instanceof OplusQuickStatusBarHeader ? (OplusQuickStatusBarHeader) view : null;
            if (oplusQuickStatusBarHeader != null) {
                oplusQuickStatusBarHeader.applyIconDarkness(oplusQuickStatusBarHeaderController.mIconManager);
            }
        }
    }

    public OplusQuickStatusBarHeaderController(BaseQuickStatusBarHeader baseQuickStatusBarHeader, HeaderPrivacyIconsControllerFactory headerPrivacyIconsControllerFactory, OngoingPrivacyChip ongoingPrivacyChip, StatusBarIconController statusBarIconController, ShadeCarrierGroupController.Builder builder, FeatureFlags featureFlags, StatBatteryMeterViewController statBatteryMeterViewController, PerDisplayRepository perDisplayRepository, ShadeExpansionStateManager shadeExpansionStateManager, TintedIconManager.Factory factory, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, OplusMobileIconsInteractor oplusMobileIconsInteractor) {
        super(baseQuickStatusBarHeader);
        this.mStatusBarIconController = statusBarIconController;
        this.mFeatureFlags = featureFlags;
        this.mBatteryMeterViewController = statBatteryMeterViewController;
        this.mPerDisplaySubcomponentRepo = perDisplayRepository;
        this.shadeExpansionStateManager = shadeExpansionStateManager;
        this.separateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.oplusMobileIconsInteractor = oplusMobileIconsInteractor;
        OplusQuickStatusBarHeaderController$mShadeExpansionListener$1 oplusQuickStatusBarHeaderController$mShadeExpansionListener$1 = new OplusQuickStatusBarHeaderController$mShadeExpansionListener$1();
        oplusQuickStatusBarHeaderController$mShadeExpansionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShadeExpansionListener = oplusQuickStatusBarHeaderController$mShadeExpansionListener$1;
        boolean zBooleanValue = ((Boolean) oplusSeparateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue();
        this.mIsSeparateNotificationAndQs = zBooleanValue;
        this.mQSCarrierGroupController = builder.setShadeCarrierGroup(baseQuickStatusBarHeader != null ? (ShadeCarrierGroup) baseQuickStatusBarHeader.findViewById(R.id.carrier_group) : null).build();
        builder.setShadeCarrierGroup(null);
        this.mStatusIconsView = (ViewGroup) baseQuickStatusBarHeader.findViewById(R.id.quick_qs_status_icons);
        StatusIconContainer statusIconContainer = (StatusIconContainer) baseQuickStatusBarHeader.requireViewById(R.id.statusIcons);
        this.mIconContainer = statusIconContainer;
        this.mIconManager = factory.create(statusIconContainer, StatusBarLocation.QS);
        this.mClockContainer = (ViewGroup) baseQuickStatusBarHeader.requireViewById(R.id.qs_clock_container);
        statBatteryMeterViewController.ignoreTunerUpdates();
        if (!zBooleanValue) {
            this.mPrivacyIconsController = headerPrivacyIconsControllerFactory.createHeaderPrivacyIconsController(ongoingPrivacyChip, statusIconContainer);
        }
        this.mQsHeaderCarrierText = (OplusSecondCarrierText) baseQuickStatusBarHeader.findViewById(R.id.qs_carrier_text);
        this.view = baseQuickStatusBarHeader;
    }

    public final void addIgnoredSlot(String str) {
        this.mIconContainer.addIgnoredSlot(str);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        SpringOverScroller springOverScroller;
        printWriter.println("QuickStatusBarHeaderController: ");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "    mListening: ", this.mListening);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("    mExpansion: ", this.mExpansion, printWriter);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "    mIsRemoved: ", this.mIsRemoved);
        printWriter.println("    mExpandTopGap: " + this.mExpandTopGap);
        printWriter.println("    bottomGap: 0.0");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("    translationY: ", ((BaseQuickStatusBarHeader) this.mView).getTranslationY(), printWriter);
        View view = this.mView;
        Integer numValueOf = null;
        OplusQuickStatusBarHeader oplusQuickStatusBarHeader = view instanceof OplusQuickStatusBarHeader ? (OplusQuickStatusBarHeader) view : null;
        if (oplusQuickStatusBarHeader != null && (springOverScroller = oplusQuickStatusBarHeader.getSpringOverScroller()) != null) {
            numValueOf = Integer.valueOf(springOverScroller.getCOUICurrY());
        }
        printWriter.println("    couiCurrY: " + numValueOf);
        ((BaseQuickStatusBarHeader) this.mView).dump(printWriter);
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ View getAnimatorView() {
        return super.getAnimatorView();
    }

    @Override // com.android.systemui.qs.QSNode, com.android.systemui.qs.ExpandableNode
    public int getCollapseHeight() {
        BaseQuickStatusBarHeader baseQuickStatusBarHeader = (BaseQuickStatusBarHeader) this.mView;
        if (baseQuickStatusBarHeader != null) {
            return baseQuickStatusBarHeader.getHeight();
        }
        return 0;
    }

    @Override // com.android.systemui.qs.QSNode, com.android.systemui.qs.ExpandableNode
    public /* bridge */ /* synthetic */ int getExpandHeight() {
        return super.getExpandHeight();
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ int getFloorCount() {
        return super.getFloorCount();
    }

    public final ViewGroup getMClockContainer() {
        return this.mClockContainer;
    }

    public final OplusSecondCarrierText getMQsHeaderCarrierText() {
        return this.mQsHeaderCarrierText;
    }

    public final ViewGroup getMStatusIconsView() {
        return this.mStatusIconsView;
    }

    @Override // com.android.systemui.qs.ExpandableNode
    public final float getTopGap(float f) {
        return this.mExpandTopGap * f;
    }

    @Override // com.android.systemui.qs.QSNode
    public View getView() {
        return this.view;
    }

    @Override // com.android.systemui.qs.ExpandableNode
    public final boolean isRemoved() {
        return this.mIsRemoved;
    }

    @Override // com.android.systemui.qs.ChipVisibilityListener
    public final void onChipVisibilityRefreshed(boolean z) {
        BaseQuickStatusBarHeader baseQuickStatusBarHeader = (BaseQuickStatusBarHeader) this.mView;
        if (baseQuickStatusBarHeader != null) {
            baseQuickStatusBarHeader.setChipVisibility(z);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() throws Resources.NotFoundException {
        this.mBatteryMeterViewController.init();
        updateResources$6();
        View view = this.mView;
        if (view instanceof OplusQuickStatusBarHeader) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            ((OplusQuickStatusBarHeader) view).setConfigurationChangeListener(anonymousClass1);
            ((OplusQuickStatusBarHeader) this.mView).setDualSim(((Boolean) this.oplusMobileIconsInteractor.isDualSim().getValue()).booleanValue());
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.mView, null, new AnonymousClass2(null), 3);
    }

    @Override // com.android.systemui.qs.QSNode
    public final void onQsColorStateChanged(int i) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onQsColorStateChanged updateTextColor qsColorState: "), null, 8);
        updateColor();
        OplusSecondCarrierText oplusSecondCarrierText = this.mQsHeaderCarrierText;
        if (oplusSecondCarrierText != null) {
            oplusSecondCarrierText.updateTextColor();
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onViewAttached", null, 8);
        if (!this.mPanelListenersRegistered) {
            ShadeExpansionChangeEvent shadeExpansionChangeEventAddExpansionListener = this.shadeExpansionStateManager.addExpansionListener(this.mShadeExpansionListener);
            this.mPanelTracking = shadeExpansionChangeEventAddExpansionListener.getTracking();
            this.mPanelFraction = shadeExpansionChangeEventAddExpansionListener.getFraction();
            this.mPanelExpanded = shadeExpansionChangeEventAddExpansionListener.getExpanded();
            this.mPanelListenersRegistered = true;
        }
        HeaderPrivacyIconsController headerPrivacyIconsController = this.mPrivacyIconsController;
        if (headerPrivacyIconsController != null) {
            headerPrivacyIconsController.onParentVisible();
        }
        HeaderPrivacyIconsController headerPrivacyIconsController2 = this.mPrivacyIconsController;
        if (headerPrivacyIconsController2 != null) {
            headerPrivacyIconsController2.setChipVisibilityListener(this);
        }
        this.mIconContainer.setShouldRestrictIcons(false);
        ArrayList arrayList = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, getResources().getStringArray(R.array.config_qs_statusbar_icon_blocklist));
        this.mIconManager.setBlockList(arrayList);
        ((StatusBarIconControllerImpl) this.mStatusBarIconController).addIconGroup(this.mIconManager);
        View view = this.mView;
        view.getClass();
        ((BaseQuickStatusBarHeader) view).setIsSingleCarrier(this.mQSCarrierGroupController.mIsSingleCarrier);
        ShadeCarrierGroupController shadeCarrierGroupController = this.mQSCarrierGroupController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        shadeCarrierGroupController.setOnSingleCarrierChangedListener(anonymousClass1);
        List<String> listOf = List.of(getResources().getString(17042152));
        BaseQuickStatusBarHeader baseQuickStatusBarHeader = (BaseQuickStatusBarHeader) this.mView;
        TintedIconManager tintedIconManager = this.mIconManager;
        listOf.getClass();
        baseQuickStatusBarHeader.onAttach(tintedIconManager, listOf, ((SystemUIDisplaySubcomponent) ((PerDisplayInstanceRepositoryImpl) this.mPerDisplaySubcomponentRepo).getOrDefault(getContext().getDisplayId())).getStatusBarContentInsetsProvider(), this.mFeatureFlags.isEnabled(Flags.COMBINED_QS_HEADERS), ((Boolean) this.separateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue());
        if (((Boolean) this.separateNotificationAndQSState.getEnableSeparateNotificationAndQS().getValue()).booleanValue()) {
            ViewGroup viewGroup = this.mStatusIconsView;
            ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMarginStart(((BaseQuickStatusBarHeader) this.mView).getResources().getDimensionPixelSize(R.dimen.quick_qs_status_icons_margin_start));
                layoutParams2.setMarginEnd(0);
                ViewGroup viewGroup2 = this.mStatusIconsView;
                if (viewGroup2 != null) {
                    viewGroup2.setLayoutParams(layoutParams2);
                }
            }
            BaseQuickStatusBarHeader baseQuickStatusBarHeader2 = (BaseQuickStatusBarHeader) this.mView;
            baseQuickStatusBarHeader2.setPadding(baseQuickStatusBarHeader2.getPaddingLeft(), 0, ((BaseQuickStatusBarHeader) this.mView).getPaddingRight(), ((BaseQuickStatusBarHeader) this.mView).getPaddingBottom());
            OplusSecondCarrierText oplusSecondCarrierText = this.mQsHeaderCarrierText;
            Object layoutParams3 = oplusSecondCarrierText != null ? oplusSecondCarrierText.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
            }
        }
        OplusSecondCarrierText oplusSecondCarrierText2 = this.mQsHeaderCarrierText;
        if (oplusSecondCarrierText2 != null) {
            oplusSecondCarrierText2.updateTextColor();
        }
        updateCarrierMarqueeByPanelState();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onViewDetached", null, 8);
        this.mLastCarrierMarqueeAllowedByPanel = false;
        OplusSecondCarrierText oplusSecondCarrierText = this.mQsHeaderCarrierText;
        if (oplusSecondCarrierText != null) {
            oplusSecondCarrierText.setMarqueeAllowedByPanel(false);
        }
        HeaderPrivacyIconsController headerPrivacyIconsController = this.mPrivacyIconsController;
        if (headerPrivacyIconsController != null) {
            headerPrivacyIconsController.onParentInvisible();
        }
        ((StatusBarIconControllerImpl) this.mStatusBarIconController).removeIconGroup(this.mIconManager);
        this.mQSCarrierGroupController.setOnSingleCarrierChangedListener(null);
        if (this.mPanelListenersRegistered) {
            this.shadeExpansionStateManager.removeExpansionListener(this.mShadeExpansionListener);
            this.mPanelListenersRegistered = false;
        }
        setListening(false);
    }

    @Override // com.android.systemui.qs.QSNode
    public void setContainer(ExpandableNode.OnStateListener onStateListener) {
        this.mContainer = onStateListener;
    }

    @Override // com.android.systemui.qs.QSNode
    public void setCustomizing(boolean z) {
        View view = this.mView;
        if (view instanceof OplusQuickStatusBarHeader) {
            ((OplusQuickStatusBarHeader) view).setCustomizing(z);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public void setExpanded(boolean z) {
        this.mExpanded = z;
        updateCarrierMarqueeByPanelState();
    }

    @Override // com.android.systemui.qs.QSNode
    public void setExpansion(float f) {
        this.mExpansion = f;
        View view = this.mView;
        if (view instanceof OplusQuickStatusBarHeader) {
            ((OplusQuickStatusBarHeader) view).setExpansion(f);
        }
        updateCarrierMarqueeByPanelState();
    }

    @Override // com.android.systemui.qs.QSNode
    public void setListening(boolean z) {
        this.mQSCarrierGroupController.setListening(z);
        if (z == this.mListening) {
            return;
        }
        this.mListening = z;
        HeaderPrivacyIconsController headerPrivacyIconsController = this.mPrivacyIconsController;
        if (z) {
            if (headerPrivacyIconsController != null) {
                headerPrivacyIconsController.startListening();
            }
        } else if (headerPrivacyIconsController != null) {
            headerPrivacyIconsController.stopListening();
        }
        updateCarrierMarqueeByPanelState();
    }

    @Override // com.android.systemui.qs.QSNode
    public float setTranslationY(float f, int i, Function1 function1) {
        return 0.0f;
    }

    @Override // com.android.systemui.qs.QSNode
    public final boolean shouldHideInSplitMode() {
        return true;
    }

    public final void updateCarrierMarqueeByPanelState() {
        boolean z;
        boolean z2 = false;
        boolean z3 = this.mListening && !this.mPanelTracking && this.mPanelFraction == 1.0f;
        boolean z4 = !this.mIsSeparateNotificationAndQs ? !z3 || (!((z = this.mExpanded) && this.mExpansion == 1.0f) && (z || this.mExpansion != 0.0f)) : !(z3 && this.mPanelExpanded);
        OplusSecondCarrierText oplusSecondCarrierText = this.mQsHeaderCarrierText;
        if (oplusSecondCarrierText != null && oplusSecondCarrierText.isSelected()) {
            z2 = true;
        }
        if (z4 && z4 == this.mLastCarrierMarqueeAllowedByPanel && z2) {
            return;
        }
        if (z4 || z2) {
            this.mLastCarrierMarqueeAllowedByPanel = z4;
            OplusSecondCarrierText oplusSecondCarrierText2 = this.mQsHeaderCarrierText;
            if (oplusSecondCarrierText2 != null) {
                oplusSecondCarrierText2.setMarqueeAllowedByPanel(z4);
            }
        }
    }

    public final void updateColor() {
        RunnableC22001 runnableC22001 = new RunnableC22001();
        runnableC22001.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(runnableC22001);
    }

    public final void updateResources$6() throws Resources.NotFoundException {
        View view = this.mView;
        view.getClass();
        Resources resources = ((BaseQuickStatusBarHeader) view).getResources();
        float dimension = resources.getDimension(R.dimen.qs_header_expand_top_gap);
        this.mExpandTopGap = dimension;
        if (OplusStatusBarUtils.isCenterHole()) {
            float dimension2 = resources.getDimension(R.dimen.quick_qs_status_bar_padding_top) / 2.0f;
            float screenHoleParam = OplusStatusBarUtils.getScreenHoleParam(((BaseQuickStatusBarHeader) this.mView).getContext(), 3);
            if (screenHoleParam > dimension + dimension2) {
                this.mExpandTopGap = screenHoleParam - dimension2;
            }
        }
        View view2 = this.mView;
        view2.getClass();
        boolean zShouldUseSplitNotificationShade = LargeScreenUtils.shouldUseSplitNotificationShade(((BaseQuickStatusBarHeader) view2).getResources());
        if (this.mIsRemoved == zShouldUseSplitNotificationShade) {
            return;
        }
        this.mIsRemoved = zShouldUseSplitNotificationShade;
        ExpandableNode.OnStateListener onStateListener = this.mContainer;
        if (onStateListener != null) {
            ((OplusQSContainerImplController) onStateListener).updatePosition$2();
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public final void updateViewState(float f, float f2) {
        if (TemporarilyInfoManager.Companion.getInstance().isShowing) {
            return;
        }
        BaseQuickStatusBarHeader baseQuickStatusBarHeader = (BaseQuickStatusBarHeader) this.mView;
        ViewGroup viewGroup = baseQuickStatusBarHeader != null ? (ViewGroup) baseQuickStatusBarHeader.findViewById(R.id.quick_qs_status_icons) : null;
        if (viewGroup != null) {
            viewGroup.setTransitionAlpha(f);
        }
        BaseQuickStatusBarHeader baseQuickStatusBarHeader2 = (BaseQuickStatusBarHeader) this.mView;
        ViewGroup viewGroup2 = baseQuickStatusBarHeader2 != null ? (ViewGroup) baseQuickStatusBarHeader2.findViewById(R.id.qs_clock_container) : null;
        if (viewGroup2 == null || viewGroup2.getChildCount() <= 0) {
            return;
        }
        int childCount = viewGroup2.getChildCount();
        for (int i = 0; i < childCount; i++) {
            viewGroup2.getChildAt(i).setTransitionAlpha(f);
        }
    }

    public final float getTopGap() {
        return this.mExpandTopGap;
    }
}
