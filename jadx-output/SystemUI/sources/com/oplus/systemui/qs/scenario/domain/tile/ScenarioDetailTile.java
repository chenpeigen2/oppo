package com.oplus.systemui.qs.scenario.domain.tile;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Switch;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.scenario.domain.model.ScenarioAssistantNavigationImpl;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider;
import com.oplus.systemui.qs.scenario.domain.viewmodel.PrivacyScenarioDialogViewModelImpl;
import com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileActionInfo;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileInfo;
import com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioDetailTile extends QsDetailTileImpl {
    public static final Companion Companion = new Companion();
    private static final String FROM_CLICK = "click";
    private static final String FROM_LONG_CLICK = "longClick";
    private static final String FROM_SECONDARY_CLICK = "secondaryClick";
    private final ScenarioTileActionProviderFactory actionFactory;
    private final Lazy activeIcon$delegate;
    private final CoroutineScope backgroundScope;
    private final Lazy clickAction$delegate;
    public boolean clicked;
    public final int detailType;
    private final PrivacyScenarioDialogViewModel dialogViewModel;
    private final Lazy inactiveIcon$delegate;
    private final Lazy longClickAction$delegate;
    private final ScenarioAssistantNavigation navigation;
    private final ScenarioTileInfo scenarioTileInfo;
    private final Lazy secondaryClickAction$delegate;
    private Job stateJob;
    private final Lazy stateReader$delegate;
    private final String tileSpec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ScenarioDetailTileFactory {
        ScenarioDetailTile create(ScenarioTileInfo scenarioTileInfo, ScenarioAssistantNavigation scenarioAssistantNavigation, PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.scenario.domain.tile.ScenarioDetailTile$handleSetListening$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.scenario.domain.tile.ScenarioDetailTile$handleSetListening$1$1, reason: invalid class name and collision with other inner class name */
        final class C08731 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ScenarioDetailTile this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.scenario.domain.tile.ScenarioDetailTile$handleSetListening$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C08741 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ ScenarioDetailTile this$0;

                public /* synthetic */ C08741(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            this.this$0.refreshState(null);
                            break;
                        default:
                            this.this$0.refreshState(null);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08731(ScenarioDetailTile scenarioDetailTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = scenarioDetailTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08731(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08731) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                StateFlow tileState;
                Flow flowDrop;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScenarioTileActionProvider.ScenarioTileStateReadProvider stateReader = this.this$0.getStateReader();
                    if (stateReader != null && (tileState = stateReader.getTileState()) != null && (flowDrop = FlowKt.drop(tileState, 1)) != null) {
                        ScenarioDetailTile scenarioDetailTile = this.this$0;
                        C08741 c08741 = new C08741(0);
                        c08741.this$0 = scenarioDetailTile;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowDrop.collect(c08741, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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
        /* renamed from: com.oplus.systemui.qs.scenario.domain.tile.ScenarioDetailTile$handleSetListening$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ScenarioDetailTile this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ScenarioDetailTile scenarioDetailTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = scenarioDetailTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDrop = FlowKt.drop(this.this$0.dialogViewModel.getRealTimeScenarioInfo(), 1);
                    ScenarioDetailTile scenarioDetailTile = this.this$0;
                    C08731.C08741 c08741 = new C08731.C08741(i2);
                    c08741.this$0 = scenarioDetailTile;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowDrop.collect(c08741, this) == coroutine_suspended) {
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

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ScenarioDetailTile.this.new AnonymousClass1(continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C08731(ScenarioDetailTile.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(ScenarioDetailTile.this, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$1KizoHZ5mpI4ua4UDg_579U-BRU, reason: not valid java name */
    public static ScenarioTileActionProvider m10437$r8$lambda$1KizoHZ5mpI4ua4UDg_579UBRU(ScenarioDetailTile scenarioDetailTile) {
        ScenarioTileActionInfo clickAction = scenarioDetailTile.scenarioTileInfo.getClickAction();
        if (clickAction != null) {
            return scenarioDetailTile.actionFactory.create(clickAction);
        }
        return null;
    }

    public static QSTileImpl.DrawableIcon $r8$lambda$OME1nWCtGFO_uTdNnPmMH4B2k4I(ScenarioDetailTile scenarioDetailTile) {
        return new QSTileImpl.DrawableIcon(scenarioDetailTile.scenarioTileInfo.getActiveIcon());
    }

    /* renamed from: $r8$lambda$Xk18SoVhku4DIDJJHkRT1-H8y5c, reason: not valid java name */
    public static ScenarioTileActionProvider m10438$r8$lambda$Xk18SoVhku4DIDJJHkRT1H8y5c(ScenarioDetailTile scenarioDetailTile) {
        ScenarioTileActionInfo longClickAction = scenarioDetailTile.scenarioTileInfo.getLongClickAction();
        if (longClickAction != null) {
            return scenarioDetailTile.actionFactory.create(longClickAction);
        }
        return null;
    }

    public static ScenarioTileActionProvider $r8$lambda$cjdmHTUQqYjX6_MhDhuwh4AbovQ(ScenarioDetailTile scenarioDetailTile) {
        ScenarioTileActionInfo secondaryClickAction = scenarioDetailTile.scenarioTileInfo.getSecondaryClickAction();
        if (secondaryClickAction != null) {
            return scenarioDetailTile.actionFactory.create(secondaryClickAction);
        }
        return null;
    }

    /* renamed from: $r8$lambda$hejdK2ohx1-RzHzAug0iom4D8sY, reason: not valid java name */
    public static ScenarioTileActionProvider.ScenarioTileStateReadProvider m10439$r8$lambda$hejdK2ohx1RzHzAug0iom4D8sY(ScenarioDetailTile scenarioDetailTile) {
        ScenarioTileActionInfo stateAction = scenarioDetailTile.scenarioTileInfo.getStateAction();
        ScenarioTileActionProvider scenarioTileActionProviderCreate = stateAction != null ? scenarioDetailTile.actionFactory.create(stateAction) : null;
        if (scenarioTileActionProviderCreate instanceof ScenarioTileActionProvider.ScenarioTileStateReadProvider) {
            return (ScenarioTileActionProvider.ScenarioTileStateReadProvider) scenarioTileActionProviderCreate;
        }
        return null;
    }

    /* renamed from: $r8$lambda$qxyM6BOu-c1oLXgLGaUjV6yqeuk, reason: not valid java name */
    public static QSTileImpl.DrawableIcon m10440$r8$lambda$qxyM6BOuc1oLXgLGaUjV6yqeuk(ScenarioDetailTile scenarioDetailTile) {
        return new QSTileImpl.DrawableIcon(scenarioDetailTile.scenarioTileInfo.getInactiveIcon());
    }

    public ScenarioDetailTile(Context context, OplusQSActivityStarter oplusQSActivityStarter, ScenarioTileInfo scenarioTileInfo, ScenarioAssistantNavigation scenarioAssistantNavigation, PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel, ScenarioTileActionProviderFactory scenarioTileActionProviderFactory, CoroutineScope coroutineScope) {
        super(context, oplusQSActivityStarter);
        this.scenarioTileInfo = scenarioTileInfo;
        this.navigation = scenarioAssistantNavigation;
        this.dialogViewModel = privacyScenarioDialogViewModel;
        this.actionFactory = scenarioTileActionProviderFactory;
        this.backgroundScope = coroutineScope;
        this.detailType = 3;
        this.tileSpec = "scenario";
        ScenarioDetailTile$$ExternalSyntheticLambda0 scenarioDetailTile$$ExternalSyntheticLambda0 = new ScenarioDetailTile$$ExternalSyntheticLambda0(0);
        scenarioDetailTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.activeIcon$delegate = LazyKt__LazyJVMKt.lazy(scenarioDetailTile$$ExternalSyntheticLambda0);
        ScenarioDetailTile$$ExternalSyntheticLambda0 scenarioDetailTile$$ExternalSyntheticLambda02 = new ScenarioDetailTile$$ExternalSyntheticLambda0(1);
        scenarioDetailTile$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.inactiveIcon$delegate = LazyKt__LazyJVMKt.lazy(scenarioDetailTile$$ExternalSyntheticLambda02);
        ScenarioDetailTile$$ExternalSyntheticLambda0 scenarioDetailTile$$ExternalSyntheticLambda03 = new ScenarioDetailTile$$ExternalSyntheticLambda0(2);
        scenarioDetailTile$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.stateReader$delegate = LazyKt__LazyJVMKt.lazy(scenarioDetailTile$$ExternalSyntheticLambda03);
        ScenarioDetailTile$$ExternalSyntheticLambda0 scenarioDetailTile$$ExternalSyntheticLambda04 = new ScenarioDetailTile$$ExternalSyntheticLambda0(3);
        scenarioDetailTile$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.clickAction$delegate = LazyKt__LazyJVMKt.lazy(scenarioDetailTile$$ExternalSyntheticLambda04);
        ScenarioDetailTile$$ExternalSyntheticLambda0 scenarioDetailTile$$ExternalSyntheticLambda05 = new ScenarioDetailTile$$ExternalSyntheticLambda0(4);
        scenarioDetailTile$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.longClickAction$delegate = LazyKt__LazyJVMKt.lazy(scenarioDetailTile$$ExternalSyntheticLambda05);
        ScenarioDetailTile$$ExternalSyntheticLambda0 scenarioDetailTile$$ExternalSyntheticLambda06 = new ScenarioDetailTile$$ExternalSyntheticLambda0(5);
        scenarioDetailTile$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.secondaryClickAction$delegate = LazyKt__LazyJVMKt.lazy(scenarioDetailTile$$ExternalSyntheticLambda06);
    }

    private final QSTileImpl.DrawableIcon getActiveIcon() {
        return (QSTileImpl.DrawableIcon) this.activeIcon$delegate.getValue();
    }

    private final ScenarioTileActionProvider getClickAction() {
        return (ScenarioTileActionProvider) this.clickAction$delegate.getValue();
    }

    private final QSTileImpl.DrawableIcon getInactiveIcon() {
        return (QSTileImpl.DrawableIcon) this.inactiveIcon$delegate.getValue();
    }

    private final ScenarioTileActionProvider getLongClickAction() {
        return (ScenarioTileActionProvider) this.longClickAction$delegate.getValue();
    }

    private final ScenarioTileActionProvider getSecondaryClickAction() {
        return (ScenarioTileActionProvider) this.secondaryClickAction$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScenarioTileActionProvider.ScenarioTileStateReadProvider getStateReader() {
        return (ScenarioTileActionProvider.ScenarioTileStateReadProvider) this.stateReader$delegate.getValue();
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public int getClickTipsType() {
        return 0;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public int getDetailType() {
        return this.detailType;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public Intent getLongClickIntent() {
        ScenarioTileActionProvider longClickAction = getLongClickAction();
        ScenarioTileIntentProvider scenarioTileIntentProvider = longClickAction instanceof ScenarioTileIntentProvider ? (ScenarioTileIntentProvider) longClickAction : null;
        if (scenarioTileIntentProvider != null) {
            return scenarioTileIntentProvider.getIntent("longClick");
        }
        return null;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getSecondaryLabel(QSTile.State state) {
        if (getStateReader() == null) {
            return null;
        }
        return super.getSecondaryLabel(state);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileLabel() {
        return this.scenarioTileInfo.getLabel();
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl, com.oplus.systemui.qs.slider.detail.tile.QsDetailTile
    public String getTileSpec() {
        return this.tileSpec;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleClick(Expandable expandable) {
        this.clicked = true;
        handleClickInternal(getClickAction(), expandable, "click");
    }

    public final void handleClickInternal(ScenarioTileActionProvider scenarioTileActionProvider, Expandable expandable, String str) {
        String tag = getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
            String simpleName = scenarioTileActionProvider != null ? scenarioTileActionProvider.getClass().getSimpleName() : null;
            String tileLabel = getTileLabel();
            boolean zIsScenarioInfoAvailable = isScenarioInfoAvailable();
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("handleClickInternal: actionProvider = ", simpleName, ", clickType = ", str, ", label = ");
            sbM.append(tileLabel);
            sbM.append(", isScenarioInfoAvailable = ");
            sbM.append(zIsScenarioInfoAvailable);
            sbM16m.append(sbM.toString());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        if (!isScenarioInfoAvailable()) {
            this.clicked = false;
            return;
        }
        if (scenarioTileActionProvider == null) {
            return;
        }
        OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
        ScenarioDetailTile$scenarioDetailTileStatisic$1 scenarioDetailTile$scenarioDetailTileStatisic$1 = new ScenarioDetailTile$scenarioDetailTileStatisic$1();
        scenarioDetailTile$scenarioDetailTileStatisic$1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnSubThread(scenarioDetailTile$scenarioDetailTileStatisic$1);
        if (scenarioTileActionProvider instanceof ScenarioTileActionProvider.ScenarioTileStateWriteProvider) {
            ScenarioTileActionProvider.ScenarioTileStateReadProvider stateReader = getStateReader();
            boolean z = !(stateReader != null && stateReader.isActive());
            ScenarioTileActionProvider.ScenarioTileStateWriteProvider scenarioTileStateWriteProvider = (ScenarioTileActionProvider.ScenarioTileStateWriteProvider) scenarioTileActionProvider;
            ScenarioTileActionProvider.ScenarioTileStateReadProvider stateReader2 = getStateReader();
            boolean zIsUnavailable = stateReader2 != null ? stateReader2.isUnavailable() : false;
            ScenarioTileActionProvider.ScenarioTileStateReadProvider stateReader3 = getStateReader();
            String strSwitchTileState = scenarioTileStateWriteProvider.switchTileState(z, zIsUnavailable, stateReader3 != null ? stateReader3.isInoperable() : false);
            if (strSwitchTileState != null) {
                this.clicked = false;
                this.navigation.showHeaderTips(strSwitchTileState);
                return;
            }
            return;
        }
        if (!(scenarioTileActionProvider instanceof ScenarioTileIntentProvider)) {
            if (scenarioTileActionProvider instanceof ScenarioTileActionProvider.ScenarioTileDetailProvider) {
                ((ScenarioTileActionProvider.ScenarioTileDetailProvider) scenarioTileActionProvider).navigationToDetail(this.navigation);
                return;
            }
            return;
        }
        ScenarioTileIntentProvider scenarioTileIntentProvider = (ScenarioTileIntentProvider) scenarioTileActionProvider;
        Intent intent = scenarioTileIntentProvider.getIntent(str);
        if (!scenarioTileIntentProvider.isActivity()) {
            ((ScenarioAssistantNavigationImpl) this.navigation).collapseQSPanel();
            this.navigation.startService(intent);
        } else if (!scenarioTileIntentProvider.openByZoonWindow() || !scenarioTileIntentProvider.isSupportZoomWindow()) {
            this.navigation.postStartActivityDismissingKeyguard(intent, 0, expandable != null ? expandable.getView() : null);
        } else {
            this.navigation.startActivityByZoonWindow(intent);
            ((ScenarioAssistantNavigationImpl) this.navigation).collapseQSPanel();
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleLongClick(Expandable expandable) {
        this.clicked = true;
        handleClickInternal(getLongClickAction(), expandable, "longClick");
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        this.clicked = true;
        handleClickInternal(getSecondaryClickAction(), expandable, "secondaryClick");
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public final void handleSetListening(boolean z) {
        ScenarioTileActionProvider.ScenarioTileStateReadProvider stateReader = getStateReader();
        if (stateReader != null) {
            stateReader.setListening(z);
        }
        Job job = this.stateJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.stateJob = z ? BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(null), 3) : null;
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public final void handleStateChanged$1() {
        super.handleStateChanged$1();
        if (this.clicked) {
            this.clicked = false;
            String string = ((QSTile.BooleanState) getState()).state == 2 ? getContext().getResources().getString(R.string.oplus_separate_qs_tile_open_message, ((QSTile.BooleanState) getState()).label) : getContext().getResources().getString(R.string.oplus_separate_qs_tile_close_message, ((QSTile.BooleanState) getState()).label);
            string.getClass();
            this.navigation.showHeaderTips(string);
        }
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        ScenarioTileActionProvider.ScenarioTileStateReadProvider stateReader;
        booleanState.label = getTileLabel();
        ScenarioTileActionProvider.ScenarioTileStateReadProvider stateReader2 = getStateReader();
        int i = 0;
        booleanState.value = stateReader2 != null ? stateReader2.isActive() : false;
        ScenarioTileActionProvider.ScenarioTileStateReadProvider stateReader3 = getStateReader();
        if (stateReader3 != null && stateReader3.isInoperable()) {
            i = 101;
        } else if (isScenarioInfoAvailable() && ((stateReader = getStateReader()) == null || !stateReader.isUnavailable())) {
            i = booleanState.value ? 2 : 1;
        }
        booleanState.state = i;
        booleanState.icon = booleanState.value ? getActiveIcon() : getInactiveIcon();
        booleanState.contentDescription = booleanState.label;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        String tag = getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(booleanState.state, "handleUpdateState: state = ", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR));
        }
    }

    public final boolean isScenarioInfoAvailable() {
        PrivacyScenarioDialogViewModelImpl privacyScenarioDialogViewModelImpl = (PrivacyScenarioDialogViewModelImpl) this.dialogViewModel;
        ScenarioInfo scenarioInfo = (ScenarioInfo) privacyScenarioDialogViewModelImpl.getRealTimeScenarioInfo().getValue();
        String scenarioName = scenarioInfo != null ? scenarioInfo.getScenarioName() : null;
        ScenarioInfo scenarioInfo2 = privacyScenarioDialogViewModelImpl.getScenarioInfo();
        return Intrinsics.areEqual(scenarioName, scenarioInfo2 != null ? scenarioInfo2.getScenarioName() : null);
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }

    @Override // com.oplus.systemui.qs.slider.detail.tile.QsDetailTileImpl
    public void handleClickInternal(Expandable expandable) {
        handleClick(expandable);
    }
}
