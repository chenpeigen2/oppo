package com.android.systemui.qs.tiles.base.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.internal.logging.InstanceId;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileViewModelAdapter implements QSTile, Dumpable {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "QSTileVMAdapter";
    private final CoroutineScope applicationScope;
    private QSTile.AdapterState cachedState;
    private final CopyOnWriteArraySet<QSTile.Callback> callbacks = new CopyOnWriteArraySet<>();
    private final CopyOnWriteArraySet<Object> listeningClients = new CopyOnWriteArraySet<>();
    private final QSHost qsHost;
    private final QSTileViewModel qsTileViewModel;
    private Job stateJob;
    private Job tileAdapterJob;
    private final CoroutineDispatcher uiBgDispatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$1$1, reason: invalid class name and collision with other inner class name */
        final class C03711 extends SuspendLambda implements Function2 {
            int I$0;
            Object L$0;
            int label;
            final /* synthetic */ QSTileViewModelAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03711(QSTileViewModelAdapter qSTileViewModelAdapter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSTileViewModelAdapter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03711(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03711) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlowIsAvailable = this.this$0.qsTileViewModel.isAvailable();
                    QSTileViewModelAdapter qSTileViewModelAdapter = this.this$0;
                    QSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1 qSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1 = new QSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1();
                    qSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1.this$0 = qSTileViewModelAdapter;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(stateFlowIsAvailable);
                    this.I$0 = 0;
                    this.label = 1;
                    if (stateFlowIsAvailable.collect(qSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ QSTileViewModelAdapter this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$1$2$1, reason: invalid class name and collision with other inner class name */
            final class C03721 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C03721 c03721 = new C03721(2, continuation);
                    c03721.L$0 = obj;
                    return c03721;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03721) create((QSTileState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    QSTileState qSTileState = (QSTileState) this.L$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(qSTileState == null);
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$1$2$2, reason: invalid class name and collision with other inner class name */
            public final class C03732 implements FlowCollector {
                public static final C03732 INSTANCE = new C03732();

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(QSTileViewModelAdapter qSTileViewModelAdapter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSTileViewModelAdapter;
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
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowTakeWhile = FlowKt.takeWhile(this.this$0.qsTileViewModel.getState(), new C03721(2, null));
                    this.label = 1;
                    if (flowTakeWhile.collect(C03732.INSTANCE, this) == coroutine_suspended) {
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
            AnonymousClass1 anonymousClass1 = QSTileViewModelAdapter.this.new AnonymousClass1(continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new C03711(QSTileViewModelAdapter.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(QSTileViewModelAdapter.this, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final QSTile.AdapterState mapState(Context context, QSTileState qSTileState, QSTileConfig qSTileConfig) {
            QSTile.Icon drawableIconWithRes;
            Drawable drawable;
            QSTile.AdapterState adapterState = new QSTile.AdapterState();
            adapterState.spec = qSTileConfig.getTileSpec().getSpec();
            adapterState.label = qSTileState.getLabel();
            adapterState.value = qSTileState.getActivationState() == QSTileState.ActivationState.ACTIVE;
            adapterState.secondaryLabel = qSTileState.getSecondaryLabel();
            adapterState.handlesLongClick = qSTileState.getSupportedActions().contains(QSTileState.UserAction.LONG_CLICK);
            adapterState.handlesSecondaryClick = qSTileState.getSupportedActions().contains(QSTileState.UserAction.TOGGLE_CLICK);
            Icon icon = qSTileState.getIcon();
            if (icon instanceof Icon.Loaded) {
                Icon.Loaded loaded = (Icon.Loaded) icon;
                if (loaded.getResId() == null) {
                    drawableIconWithRes = new QSTileImpl.DrawableIcon(loaded.getDrawable());
                } else {
                    Drawable drawable2 = loaded.getDrawable();
                    Integer resId = loaded.getResId();
                    resId.getClass();
                    drawableIconWithRes = new QSTileImpl.DrawableIconWithRes(drawable2, resId.intValue());
                }
            } else if (icon instanceof Icon.Resource) {
                drawableIconWithRes = QSTileImpl.ResourceIcon.get(((Icon.Resource) icon).getResId().intValue());
            } else {
                if (icon != null) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                drawableIconWithRes = null;
            }
            adapterState.icon = drawableIconWithRes;
            adapterState.state = qSTileState.getActivationState().getLegacyState();
            adapterState.contentDescription = qSTileState.getContentDescription();
            adapterState.stateDescription = qSTileState.getStateDescription();
            adapterState.disabledByPolicy = qSTileState.getEnabledState() == QSTileState.EnabledState.DISABLED;
            adapterState.expandedAccessibilityClassName = qSTileState.getExpandedAccessibilityClassName();
            adapterState.isTransient = false;
            QSTileState.SideViewIcon sideViewIcon = qSTileState.getSideViewIcon();
            if (!(sideViewIcon instanceof QSTileState.SideViewIcon.Custom)) {
                if (sideViewIcon instanceof QSTileState.SideViewIcon.Chevron) {
                    adapterState.forceExpandIcon = true;
                    return adapterState;
                }
                if (sideViewIcon instanceof QSTileState.SideViewIcon.None) {
                    adapterState.forceExpandIcon = false;
                    return adapterState;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Icon icon2 = ((QSTileState.SideViewIcon.Custom) qSTileState.getSideViewIcon()).getIcon();
            if (icon2 instanceof Icon.Loaded) {
                drawable = ((Icon.Loaded) ((QSTileState.SideViewIcon.Custom) qSTileState.getSideViewIcon()).getIcon()).getDrawable();
            } else {
                if (!(icon2 instanceof Icon.Resource)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                drawable = context.getDrawable(((Icon.Resource) ((QSTileState.SideViewIcon.Custom) qSTileState.getSideViewIcon()).getIcon()).getResId().intValue());
            }
            adapterState.sideViewCustomDrawable = drawable;
            return adapterState;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        QSTileViewModelAdapter create(QSTileViewModel qSTileViewModel);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$setListening$1, reason: invalid class name and case insensitive filesystem */
    final class C15141 extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $client;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelAdapter$setListening$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ QSTileViewModelAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(QSTileViewModelAdapter qSTileViewModelAdapter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = qSTileViewModelAdapter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((QSTile.AdapterState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                QSTile.AdapterState adapterState = (QSTile.AdapterState) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (adapterState.copyTo(this.this$0.cachedState)) {
                    Iterator it = this.this$0.callbacks.iterator();
                    while (it.hasNext()) {
                        ((QSTile.Callback) it.next()).onStateChanged(adapterState);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15141(Object obj, Continuation continuation) {
            super(2, continuation);
            this.$client = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSTileViewModelAdapter.this.new C15141(this.$client, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15141) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (QSTileViewModelAdapter.this.listeningClients.add(this.$client) && QSTileViewModelAdapter.this.listeningClients.size() == 1) {
                QSTileViewModelAdapter qSTileViewModelAdapter = QSTileViewModelAdapter.this;
                Flow flowFilterNotNull = FlowKt.filterNotNull(qSTileViewModelAdapter.qsTileViewModel.getState());
                QSTileViewModelAdapter qSTileViewModelAdapter2 = QSTileViewModelAdapter.this;
                QSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1 qSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1 = new QSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1();
                qSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterNotNull;
                qSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1.this$0 = qSTileViewModelAdapter2;
                VarHandle.storeStoreFence();
                qSTileViewModelAdapter.stateJob = FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(qSTileViewModelAdapter$setListening$1$invokeSuspend$$inlined$map$1, new AnonymousClass2(qSTileViewModelAdapter2, null)), QSTileViewModelAdapter.this.uiBgDispatcher), QSTileViewModelAdapter.this.applicationScope);
            }
            return Unit.INSTANCE;
        }
    }

    public QSTileViewModelAdapter(CoroutineScope coroutineScope, QSHost qSHost, QSTileViewModel qSTileViewModel, CoroutineDispatcher coroutineDispatcher) {
        this.applicationScope = coroutineScope;
        this.qsHost = qSHost;
        this.qsTileViewModel = qSTileViewModel;
        this.uiBgDispatcher = coroutineDispatcher;
        this.tileAdapterJob = BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
        userSwitch(qSHost.getUserId());
        this.cachedState = new QSTile.AdapterState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() {
        return this.qsHost.getContext();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void addCallback(QSTile.Callback callback) {
        if (callback == null) {
            return;
        }
        this.callbacks.add(callback);
        getState().copyTo(this.cachedState);
        callback.onStateChanged(getState());
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void click(Expandable expandable) {
        if (isActionSupported(QSTileState.UserAction.CLICK)) {
            this.qsTileViewModel.mo6524onActionPerformed(new QSTileUserAction.Click(expandable));
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void destroy() {
        Job job = this.stateJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        Job job2 = this.tileAdapterJob;
        if (job2 != null) {
            Job.Key key2 = Job.Key;
            job2.cancel(null);
        }
        this.qsTileViewModel.mo6522destroy();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        QSTileViewModel qSTileViewModel = this.qsTileViewModel;
        Dumpable dumpable = qSTileViewModel instanceof Dumpable ? (Dumpable) qSTileViewModel : null;
        if (dumpable != null) {
            dumpable.dump(printWriter, strArr);
            return;
        }
        printWriter.println(getTileSpec() + ": QSTileViewModel isn't dumpable");
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public int getCurrentTileUser() {
        return this.qsTileViewModel.getCurrentTileUser();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public TileDetailsViewModel getDetailsViewModel() {
        return this.qsTileViewModel.getTileDetailsViewModel();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public InstanceId getInstanceId() {
        return this.qsTileViewModel.getConfig().getInstanceId();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    @Deprecated
    public int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.AdapterState getState() {
        QSTile.AdapterState adapterStateMapState;
        QSTileState currentState = QSTileViewModelKt.getCurrentState(this.qsTileViewModel);
        return (currentState == null || (adapterStateMapState = Companion.mapState(getContext(), currentState, this.qsTileViewModel.getConfig())) == null) ? new QSTile.AdapterState() : adapterStateMapState;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        CharSequence label;
        QSTileUIConfig uiConfig = this.qsTileViewModel.getConfig().getUiConfig();
        if (uiConfig instanceof QSTileUIConfig.Empty) {
            QSTileState currentState = QSTileViewModelKt.getCurrentState(this.qsTileViewModel);
            return (currentState == null || (label = currentState.getLabel()) == null) ? "" : label;
        }
        if (uiConfig instanceof QSTileUIConfig.Resource) {
            return getContext().getString(((QSTileUIConfig.Resource) uiConfig).getLabelRes());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public String getTileSpec() {
        return this.qsTileViewModel.getConfig().getTileSpec().getSpec();
    }

    public final boolean isActionSupported(QSTileState.UserAction userAction) {
        Set<QSTileState.UserAction> supportedActions;
        QSTileState currentState = QSTileViewModelKt.getCurrentState(this.qsTileViewModel);
        return (currentState == null || (supportedActions = currentState.getSupportedActions()) == null || !supportedActions.contains(userAction)) ? false : true;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return ((Boolean) this.qsTileViewModel.isAvailable().getValue()).booleanValue();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isDestroyed() {
        return !(this.tileAdapterJob != null ? r0.isActive() : false);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isListening() {
        return !this.listeningClients.isEmpty();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isTileReady() {
        return QSTileViewModelKt.getCurrentState(this.qsTileViewModel) != null;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void longClick(Expandable expandable) {
        if (isActionSupported(QSTileState.UserAction.LONG_CLICK)) {
            this.qsTileViewModel.mo6524onActionPerformed(new QSTileUserAction.LongClick(expandable));
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void preloadForSecondaryClick(Expandable expandable) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void refreshState() {
        this.qsTileViewModel.mo6523forceUpdate();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void releasePreloadedForSecondaryClick(Expandable expandable) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void removeCallback(QSTile.Callback callback) {
        if (callback == null) {
            return;
        }
        this.callbacks.remove(callback);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void removeCallbacks() {
        this.callbacks.clear();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void secondaryClick(Expandable expandable) {
        if (isActionSupported(QSTileState.UserAction.TOGGLE_CLICK)) {
            this.qsTileViewModel.mo6524onActionPerformed(new QSTileUserAction.ToggleClick(expandable));
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void setDetailListening(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void setListening(Object obj, boolean z) {
        Job job;
        if (obj == null) {
            return;
        }
        if (z) {
            BuildersKt.launch$default(this.applicationScope, this.uiBgDispatcher, null, new C15141(obj, null), 2);
            return;
        }
        this.listeningClients.remove(obj);
        if (!this.listeningClients.isEmpty() || (job = this.stateJob) == null) {
            return;
        }
        Job.Key key = Job.Key;
        job.cancel(null);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void setTileSpec(String str) {
        throw new UnsupportedOperationException("Tile spec is immutable in new tiles");
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void userSwitch(int i) {
        this.qsTileViewModel.mo6525onUserChanged(UserHandle.of(i));
    }
}
