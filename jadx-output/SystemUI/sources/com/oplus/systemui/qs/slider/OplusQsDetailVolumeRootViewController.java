package com.oplus.systemui.qs.slider;

import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.qs.QSVolume;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.qs.base.seek.OplusQsVerticalSeekBar;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController;
import com.oplus.systemui.qs.base.util.QsUserContextProvider;
import com.oplus.systemui.qs.base.widget.QsViewBackgroundKt;
import com.oplus.systemui.qs.slider.detail.data.OplusQsSliderDetailTileRepository;
import com.oplus.systemui.qs.slider.detail.data.OplusQsVolumeDetailTileController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailVolumeRootViewController extends OplusQsDetailRootViewController {
    private final Handler bgHandler;
    private OplusQsDetailVolumeSliderController detailVolumeSliderController;
    private final OplusQsDetailRootView layout;
    public final int originSliderHeight;
    private final QSVolume qsVolume;
    private OplusQsDetailVolumeTilesContainerController tilesContainerController;
    private final QsUserContextProvider userContextProvider;
    private final OplusQsVolumeDetailTileController volumeDetailTileController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.slider.OplusQsDetailVolumeRootViewController$onViewAttached$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.slider.OplusQsDetailVolumeRootViewController$onViewAttached$1$1, reason: invalid class name and collision with other inner class name */
        final class C08751 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OplusQsDetailVolumeRootViewController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.slider.OplusQsDetailVolumeRootViewController$onViewAttached$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C08761 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ OplusQsDetailVolumeRootViewController this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.qs.slider.OplusQsDetailVolumeRootViewController$onViewAttached$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C08771 implements FlowCollector {
                    public /* synthetic */ OplusQsDetailVolumeRootViewController this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        this.this$0.checkEarphoneShowTitle();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08761(OplusQsDetailVolumeRootViewController oplusQsDetailVolumeRootViewController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = oplusQsDetailVolumeRootViewController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08761(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08761) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow connectedMediaDevice = this.this$0.volumeDetailTileController.getConnectedMediaDevice();
                        OplusQsDetailVolumeRootViewController oplusQsDetailVolumeRootViewController = this.this$0;
                        C08771 c08771 = new C08771();
                        c08771.this$0 = oplusQsDetailVolumeRootViewController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (connectedMediaDevice.collect(c08771, this) == coroutine_suspended) {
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
            public C08751(OplusQsDetailVolumeRootViewController oplusQsDetailVolumeRootViewController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusQsDetailVolumeRootViewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C08751 c08751 = new C08751(this.this$0, continuation);
                c08751.L$0 = obj;
                return c08751;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08751) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C08761(this.this$0, null), 2);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = OplusQsDetailVolumeRootViewController.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C08751 c08751 = new C08751(OplusQsDetailVolumeRootViewController.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c08751, this) == coroutine_suspended) {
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

    public OplusQsDetailVolumeRootViewController(OplusQsDetailRootView oplusQsDetailRootView, OplusQsSliderDetailTileRepository oplusQsSliderDetailTileRepository, int i, QSVolume qSVolume, Handler handler, QsUserContextProvider qsUserContextProvider, OplusQsVolumeDetailTileController oplusQsVolumeDetailTileController) {
        super(oplusQsDetailRootView, oplusQsSliderDetailTileRepository);
        this.layout = oplusQsDetailRootView;
        this.originSliderHeight = i;
        this.qsVolume = qSVolume;
        this.bgHandler = handler;
        this.userContextProvider = qsUserContextProvider;
        this.volumeDetailTileController = oplusQsVolumeDetailTileController;
    }

    public final void checkEarphoneShowTitle() {
        MediaDevice mediaDevice = (MediaDevice) this.volumeDetailTileController.getConnectedMediaDevice().getValue();
        String string = (mediaDevice == null || mediaDevice.getDeviceType() == 1) ? getContext().getResources().getString(R.string.oplus_volume_seekbar_label) : mediaDevice.getName();
        OplusQsDetailRootView oplusQsDetailRootView = (OplusQsDetailRootView) this.mView;
        string.getClass();
        oplusQsDetailRootView.showTitle(string);
    }

    public final void destroySliderController() {
        OplusQsDetailVolumeSliderController oplusQsDetailVolumeSliderController = this.detailVolumeSliderController;
        if (oplusQsDetailVolumeSliderController != null) {
            oplusQsDetailVolumeSliderController.setListening(false);
        }
        OplusQsDetailVolumeSliderController oplusQsDetailVolumeSliderController2 = this.detailVolumeSliderController;
        if (oplusQsDetailVolumeSliderController2 != null) {
            oplusQsDetailVolumeSliderController2.destroy();
        }
        this.detailVolumeSliderController = null;
    }

    public final void destroyTilesContainerController() {
        OplusQsDetailVolumeTilesContainerController oplusQsDetailVolumeTilesContainerController = this.tilesContainerController;
        if (oplusQsDetailVolumeTilesContainerController != null) {
            oplusQsDetailVolumeTilesContainerController.destroy();
        }
        this.tilesContainerController = null;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailRootViewController, com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public OplusQsVolumeIconView generateHookToggleView() throws Resources.NotFoundException {
        OplusQsDetailHookVolumeIconView oplusQsDetailHookVolumeIconView = new OplusQsDetailHookVolumeIconView(getContext());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_detail_view_icon_size);
        oplusQsDetailHookVolumeIconView.setLayoutParams(new ViewGroup.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        oplusQsDetailHookVolumeIconView.setLayerType(1, null);
        return oplusQsDetailHookVolumeIconView;
    }

    public final OplusQsDetailVolumeSliderController getDetailVolumeSliderController() {
        return this.detailVolumeSliderController;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailRootViewController, com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public int getTileType() {
        return 2;
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailRootViewController, com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public int getToggleViewLayoutId() {
        return R.layout.oplus_qs_detail_volume_toggle_view;
    }

    @Override // com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public final void onInitFinishInflate() {
        TextView titleTextView = this.layout.getTitleTextView();
        ViewGroup.LayoutParams layoutParams = this.layout.getTitleTextView().getLayoutParams();
        layoutParams.width = -1;
        titleTextView.setLayoutParams(layoutParams);
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailRootViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.mView, null, new AnonymousClass1(null), 3);
    }

    @Override // com.oplus.systemui.qs.slider.OplusQsDetailRootViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        destroySliderController();
        destroyTilesContainerController();
    }

    public final void setDetailVolumeSliderController(OplusQsDetailVolumeSliderController oplusQsDetailVolumeSliderController) {
        this.detailVolumeSliderController = oplusQsDetailVolumeSliderController;
    }

    @Override // com.oplus.systemui.qs.slider.IOplusQsDetailRootViewController
    public final void showDetailData(boolean z) {
        checkEarphoneShowTitle();
        destroySliderController();
        destroyTilesContainerController();
        OplusQsDetailToggleSliderLayout toggleSliderLayout = getToggleSliderLayout();
        if (z) {
            OplusQsVerticalSeekBar slider = toggleSliderLayout.getSlider();
            if (slider != null) {
                slider.setMin(0);
            }
            OplusQsVerticalSeekBar slider2 = toggleSliderLayout.getSlider();
            if (slider2 != null) {
                OplusQsVolumeSliderController.Companion companion = OplusQsVolumeSliderController.Companion;
                int maxLevel = this.qsVolume.getMusicVolumeState().get().getMaxLevel();
                companion.getClass();
                slider2.setMax(maxLevel * 100);
            }
            OplusQsVerticalSeekBar slider3 = toggleSliderLayout.getSlider();
            if (slider3 != null) {
                OplusQsVolumeSliderController.Companion companion2 = OplusQsVolumeSliderController.Companion;
                int level = this.qsVolume.getMusicVolumeState().get().getLevel();
                companion2.getClass();
                slider3.setProgress(level * 100);
            }
        }
        View toggleView = ((OplusQsDetailRootView) this.mView).getSlider().getToggleView();
        OplusQsDetailVolumeIconView oplusQsDetailVolumeIconView = toggleView instanceof OplusQsDetailVolumeIconView ? (OplusQsDetailVolumeIconView) toggleView : null;
        View hookToggleView = ((OplusQsDetailRootView) this.mView).getSlider().getHookToggleView();
        OplusQsDetailHookVolumeIconView oplusQsDetailHookVolumeIconView = hookToggleView instanceof OplusQsDetailHookVolumeIconView ? (OplusQsDetailHookVolumeIconView) hookToggleView : null;
        int i = this.originSliderHeight;
        if (i > 0) {
            if (oplusQsDetailVolumeIconView != null) {
                oplusQsDetailVolumeIconView.setRatio(toggleSliderLayout.getSliderHeight() / i);
            }
            if (oplusQsDetailHookVolumeIconView != null) {
                oplusQsDetailHookVolumeIconView.setRatio(toggleSliderLayout.getSliderHeight() / i);
            }
        } else {
            if (oplusQsDetailVolumeIconView != null) {
                oplusQsDetailVolumeIconView.setRatio(1.0f);
            }
            if (oplusQsDetailHookVolumeIconView != null) {
                oplusQsDetailHookVolumeIconView.setRatio(1.0f);
            }
        }
        toggleSliderLayout.setOnToggleClickListener(null);
        OplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda0 oplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda0 = new OplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda0();
        oplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        OplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda1 oplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda1 = new OplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda1();
        oplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        OplusQsDetailVolumeSliderController oplusQsDetailVolumeSliderController = new OplusQsDetailVolumeSliderController(toggleSliderLayout, this.qsVolume, new Handler(Looper.getMainLooper()), this.bgHandler, this.userContextProvider, oplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda0, oplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda1);
        oplusQsDetailVolumeSliderController.init();
        oplusQsDetailVolumeSliderController.updateColor(QsViewBackgroundKt.isMixColorSupport(getContext(), GaussBlurUtils.isQSGaussBlurDisabled()), null);
        oplusQsDetailVolumeSliderController.setListening(true);
        this.detailVolumeSliderController = oplusQsDetailVolumeSliderController;
        OplusQsDetailVolumeTilesContainerController oplusQsDetailVolumeTilesContainerController = new OplusQsDetailVolumeTilesContainerController(getTilesContainer(), ((OplusQsDetailRootView) this.mView).getTemporarilyTipsContainer(), ((OplusQsDetailRootView) this.mView).getTemporarilyTipsMaxLine(), getSliderDetailTileRepository(), this.detailVolumeSliderController);
        oplusQsDetailVolumeTilesContainerController.init();
        this.tilesContainerController = oplusQsDetailVolumeTilesContainerController;
    }
}
