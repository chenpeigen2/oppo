package com.oplus.systemui.qs;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.ExpandableNode;
import com.android.systemui.qs.QSNode;
import com.android.systemui.qs.brightness.BrightnessMirrorHandler;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.deprecated.PagedTileLayout;
import com.android.systemui.qs.deprecated.QSPanel;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.android.systemui.qs.pipeline.data.repository.WellBeingAssistantRepository;
import com.android.systemui.security.SecurityReposityExKt;
import com.android.systemui.security.data.model.SecurityModel;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.qs.policy.OplusQSSecurityViewInteractor;
import com.oplus.systemui.qs.res.data.repository.QSConfigurationRepository;
import com.oplus.systemui.qs.widget.OplusToggleSliderView;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSBottomViewController extends ViewController implements QSNode {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSBottomViewController";
    private final QSConfigurationRepository configurationRepository;
    private final OplusQSSecurityViewInteractor dialogInteractor;
    private BrightnessController mBrightnessController;
    private BrightnessMirrorHandler mBrightnessMirrorHandler;
    private IBrightnessSliderController mBrightnessSliderController;
    public boolean mListening;
    public final TextView securityTextView;
    private final SuperPowerSaveRepository superPowerSaveRepository;
    private final UserTracker userTracker;
    private final WellBeingAssistantRepository wellBeingAssistantRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSBottomViewController$collectSecurityIcon$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusQSBottomViewController this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    int iIntValue = ((Number) obj).intValue();
                    TextView textView = this.this$0.securityTextView;
                    if (iIntValue != 0) {
                        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, iIntValue, 0);
                    } else {
                        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    }
                    break;
                case 1:
                    this.this$0.securityTextView.setText((String) obj);
                    break;
                default:
                    this.this$0.securityTextView.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSBottomViewController$collectSecurityText$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = OplusQSBottomViewController.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.L$0 = (SecurityModel) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SecurityModel securityModel = (SecurityModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return SecurityReposityExKt.contentText(securityModel, OplusQSBottomViewController.this.getView().getContext());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSBottomViewController$collectSecurityVisible$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21972 extends SuspendLambda implements Function5 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C21972(Continuation continuation) {
            super(5, continuation);
        }

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
            C21972 c21972 = OplusQSBottomViewController.this.new C21972((Continuation) obj5);
            c21972.L$0 = (SecurityModel) obj;
            c21972.Z$0 = zBooleanValue;
            c21972.Z$1 = zBooleanValue2;
            return c21972.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SecurityModel securityModel = (SecurityModel) this.L$0;
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusQSBottomViewController oplusQSBottomViewController = OplusQSBottomViewController.this;
            if ((DeviceUtil.isLandscape(oplusQSBottomViewController.getView().getContext()) && !DeviceUtil.shouldUseLargeFoldConfig(oplusQSBottomViewController.getView().getContext().getResources())) || z) {
                z2 = true;
            }
            return Boxing.boxBoolean(!z2 && SecurityReposityExKt.isSecurityDisclosureVisible(securityModel, OplusQSBottomViewController.this.getView().getContext(), OplusQSBottomViewController.this.userTracker));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSBottomViewController$onInit$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ OplusQSBottomViewController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.dialogInteractor.showSecurityDialog();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSBottomViewController$onQsColorStateChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC21981 implements Runnable {
        public /* synthetic */ int $qsColorState;
        public /* synthetic */ OplusQSBottomViewController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ((OplusQSBottomImpl) this.this$0.mView).updateTextColor(this.$qsColorState);
        }
    }

    public OplusQSBottomViewController(OplusQSBottomImpl oplusQSBottomImpl, FalsingManager falsingManager, BrightnessController.Factory factory, BrightnessSliderController.Factory factory2, OplusQSSecurityViewInteractor oplusQSSecurityViewInteractor, QSConfigurationRepository qSConfigurationRepository, SuperPowerSaveRepository superPowerSaveRepository, WellBeingAssistantRepository wellBeingAssistantRepository, UserTracker userTracker) {
        super(oplusQSBottomImpl);
        this.dialogInteractor = oplusQSSecurityViewInteractor;
        this.configurationRepository = qSConfigurationRepository;
        this.superPowerSaveRepository = superPowerSaveRepository;
        this.wellBeingAssistantRepository = wellBeingAssistantRepository;
        this.userTracker = userTracker;
        this.securityTextView = (TextView) oplusQSBottomImpl.findViewById(R.id.qs_footer_security);
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isSupportVolumeSeekBar()) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) oplusQSBottomImpl.findViewById(R.id.qs_brightness);
        OplusToggleSliderView oplusToggleSliderView = viewGroup != null ? (OplusToggleSliderView) viewGroup.findViewById(R.id.brightness_slider) : null;
        if (oplusToggleSliderView != null) {
            IBrightnessSliderController iBrightnessSliderControllerCreate = factory2.create(getContext(), oplusToggleSliderView);
            this.mBrightnessSliderController = iBrightnessSliderControllerCreate;
            BrightnessController brightnessControllerCreate = factory.create(iBrightnessSliderControllerCreate);
            this.mBrightnessController = brightnessControllerCreate;
            this.mBrightnessMirrorHandler = new BrightnessMirrorHandler(brightnessControllerCreate);
        }
    }

    public final void attachPagedLayout(QSPanel.QSTileLayout qSTileLayout) {
        OplusQSBottomImpl oplusQSBottomImpl = (OplusQSBottomImpl) this.mView;
        if (oplusQSBottomImpl == null || !(qSTileLayout instanceof PagedTileLayout)) {
            return;
        }
        PagedTileLayout pagedTileLayout = (PagedTileLayout) qSTileLayout;
        pagedTileLayout.setPageIndicator(oplusQSBottomImpl.mPageIndicator);
        oplusQSBottomImpl.mPagedTileLayout = pagedTileLayout;
    }

    public final Object collectSecurityIcon(Continuation continuation) {
        StateFlow securityModel = this.dialogInteractor.getSecurityModel();
        OplusQSBottomViewController$collectSecurityIcon$$inlined$map$1 oplusQSBottomViewController$collectSecurityIcon$$inlined$map$1 = new OplusQSBottomViewController$collectSecurityIcon$$inlined$map$1();
        oplusQSBottomViewController$collectSecurityIcon$$inlined$map$1.$this_unsafeTransform$inlined = securityModel;
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = oplusQSBottomViewController$collectSecurityIcon$$inlined$map$1.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object collectSecurityText(Continuation continuation) {
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(this.dialogInteractor.getSecurityModel(), this.configurationRepository.getConfiguration(), new AnonymousClass2(null)));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(1);
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flowDistinctUntilChanged.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object collectSecurityVisible(Continuation continuation) {
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(this.dialogInteractor.getSecurityModel(), this.configurationRepository.getConfiguration(), this.superPowerSaveRepository.getSuperPowerSaveMode(), this.wellBeingAssistantRepository.getWellBeingAssistantMode(), new C21972(null)));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(2);
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flowDistinctUntilChanged.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("QSBottom: ");
        printWriter.println("    mListening: " + this.mListening);
        printWriter.println("    collapseHeight: " + getCollapseHeight());
        printWriter.println("    expandHeight: " + getExpandHeight());
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("    topGap: ", getTopGap(0.0f), printWriter);
        View view = this.mView;
        if (view != null) {
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m("    translationY: ", ((OplusQSBottomImpl) view).getTranslationY(), printWriter);
            ((OplusQSBottomImpl) this.mView).dump(printWriter, strArr);
        }
        IBrightnessSliderController iBrightnessSliderController = this.mBrightnessSliderController;
        if ((iBrightnessSliderController != null ? iBrightnessSliderController.getView() : null) instanceof OplusToggleSliderView) {
            IBrightnessSliderController iBrightnessSliderController2 = this.mBrightnessSliderController;
            ((OplusToggleSliderView) (iBrightnessSliderController2 != null ? iBrightnessSliderController2.getView() : null)).dump(printWriter, strArr);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ View getAnimatorView() {
        return super.getAnimatorView();
    }

    @Override // com.android.systemui.qs.ExpandableNode
    public final float getBottomGap() {
        OplusQSBottomImpl oplusQSBottomImpl = (OplusQSBottomImpl) this.mView;
        if (oplusQSBottomImpl != null) {
            return oplusQSBottomImpl.mGapBottom;
        }
        return 0.0f;
    }

    @Override // com.android.systemui.qs.QSNode, com.android.systemui.qs.ExpandableNode
    public int getCollapseHeight() {
        OplusQSBottomImpl oplusQSBottomImpl = (OplusQSBottomImpl) this.mView;
        if (oplusQSBottomImpl != null) {
            return oplusQSBottomImpl.getCollapseHeight();
        }
        return 0;
    }

    @Override // com.android.systemui.qs.QSNode, com.android.systemui.qs.ExpandableNode
    public int getExpandHeight() {
        OplusQSBottomImpl oplusQSBottomImpl = (OplusQSBottomImpl) this.mView;
        return oplusQSBottomImpl != null ? oplusQSBottomImpl.getHeight() : getCollapseHeight();
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ int getFloorCount() {
        return super.getFloorCount();
    }

    @Override // com.android.systemui.qs.ExpandableNode
    public final float getTopGap(float f) {
        OplusQSBottomImpl oplusQSBottomImpl = (OplusQSBottomImpl) this.mView;
        if (oplusQSBottomImpl != null) {
            return oplusQSBottomImpl.getTopGap(f);
        }
        return 0.0f;
    }

    @Override // com.android.systemui.qs.QSNode
    public View getView() {
        View view = this.mView;
        view.getClass();
        return view;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        IBrightnessSliderController iBrightnessSliderController = this.mBrightnessSliderController;
        if (iBrightnessSliderController != null) {
            iBrightnessSliderController.doInit();
        }
        TextView textView = this.securityTextView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(anonymousClass1);
    }

    @Override // com.android.systemui.qs.QSNode
    public final void onQsColorStateChanged(int i) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onQsColorStateChanged updateTextColor qsColorState: "), null, 8);
        RunnableC21981 runnableC21981 = new RunnableC21981();
        runnableC21981.this$0 = this;
        runnableC21981.$qsColorState = i;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(runnableC21981);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        Trace.traceBegin(8L, "OplusQSBottomViewController onViewAttached");
        BrightnessMirrorHandler brightnessMirrorHandler = this.mBrightnessMirrorHandler;
        if (brightnessMirrorHandler != null) {
            brightnessMirrorHandler.onQsPanelAttached();
        }
        BrightnessController brightnessController = this.mBrightnessController;
        if (brightnessController != null) {
            brightnessController.registerBrightnessObserver();
        }
        Trace.traceEnd(8L);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        BrightnessMirrorHandler brightnessMirrorHandler = this.mBrightnessMirrorHandler;
        if (brightnessMirrorHandler != null) {
            brightnessMirrorHandler.onQsPanelDettached();
        }
        BrightnessController brightnessController = this.mBrightnessController;
        if (brightnessController != null) {
            brightnessController.unregisterBrightnessObserver();
        }
        setListening(false);
    }

    public final void setBrightnessMirror(MirrorController mirrorController) {
        BrightnessMirrorHandler brightnessMirrorHandler = this.mBrightnessMirrorHandler;
        if (brightnessMirrorHandler != null) {
            brightnessMirrorHandler.setController(mirrorController);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ void setContainer(ExpandableNode.OnStateListener onStateListener) {
        super.setContainer(onStateListener);
    }

    @Override // com.android.systemui.qs.QSNode
    public void setCustomizing(boolean z) {
        OplusQSBottomImpl oplusQSBottomImpl = (OplusQSBottomImpl) this.mView;
        if (oplusQSBottomImpl != null) {
            oplusQSBottomImpl.setVisibility(z ? 4 : 0);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ void setExpanded(boolean z) {
        super.setExpanded(z);
    }

    @Override // com.android.systemui.qs.QSNode
    public void setExpansion(float f) {
        OplusQSBottomImpl oplusQSBottomImpl = (OplusQSBottomImpl) this.mView;
        if (oplusQSBottomImpl != null) {
            oplusQSBottomImpl.setExpansion(f);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public void setListening(boolean z) {
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        BrightnessController brightnessController = this.mBrightnessController;
        if (!z) {
            if (brightnessController != null) {
                brightnessController.unregisterCallbacks();
            }
        } else {
            if (brightnessController != null) {
                brightnessController.checkRestrictionAndSetEnabled();
            }
            BrightnessController brightnessController2 = this.mBrightnessController;
            if (brightnessController2 != null) {
                brightnessController2.registerCallbacks();
            }
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ float setTranslationY(float f, int i, Function1 function1) {
        return super.setTranslationY(f, i, function1);
    }
}
