package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QSTileIconKt;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.dialog.InternetDetailsViewModel;
import com.android.systemui.qs.tiles.impl.cell.domain.interactor.MobileDataTileDataInteractor;
import com.android.systemui.qs.tiles.impl.cell.domain.interactor.MobileDataTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileModel;
import com.android.systemui.qs.tiles.impl.cell.ui.mapper.MobileDataTileMapper;
import com.android.systemui.user.data.repository.UserRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MobileDataTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "cell";
    private final ActivityStarter activityStarter;
    private final Looper backgroundLooper;
    private final QSTileConfig config;
    private final MobileDataTileDataInteractor dataInteractor;
    private final FalsingManager falsingManager;
    private final QSHost host;
    private final InternetDetailsViewModel.Factory internetDetailsViewModelFactory;
    private final Handler mainHandler;
    private final MetricsLogger metricsLogger;
    private final QSLogger qsLogger;
    private final QSTileConfigProvider qsTileConfigProvider;
    private final StatusBarStateController statusBarStateController;
    private final MobileDataTileMapper tileMapper;
    public QSTileState tileState;
    private final QsEventLogger uiEventLogger;
    private final MobileDataTileUserActionInteractor userActionInteractor;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.MobileDataTile$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.MobileDataTile$1$1, reason: invalid class name and collision with other inner class name */
        final class C03611 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ MobileDataTile this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.tiles.MobileDataTile$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C03621 implements FlowCollector {
                public /* synthetic */ MobileDataTile this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.refreshState((MobileDataTileModel) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03611(MobileDataTile mobileDataTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = mobileDataTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03611(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03611) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowTileData = this.this$0.dataInteractor.tileData();
                    MobileDataTile mobileDataTile = this.this$0;
                    C03621 c03621 = new C03621();
                    c03621.this$0 = mobileDataTile;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowTileData.collect(c03621, this) == coroutine_suspended) {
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
            return MobileDataTile.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle lifecycle = MobileDataTile.this.getLifecycle();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C03611 c03611 = new C03611(MobileDataTile.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c03611, this) == coroutine_suspended) {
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
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.MobileDataTile$handleClick$1, reason: invalid class name and case insensitive filesystem */
    final class C15091 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15091(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileDataTile.this.new C15091(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15091) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileDataTileUserActionInteractor mobileDataTileUserActionInteractor = MobileDataTile.this.userActionInteractor;
                Expandable expandable = this.$expandable;
                this.label = 1;
                if (mobileDataTileUserActionInteractor.handleClick(expandable, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.tiles.MobileDataTile$handleSecondaryClick$1, reason: invalid class name and case insensitive filesystem */
    final class C15101 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15101(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileDataTile.this.new C15101(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15101) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileDataTileUserActionInteractor mobileDataTileUserActionInteractor = MobileDataTile.this.userActionInteractor;
                Expandable expandable = this.$expandable;
                this.label = 1;
                if (mobileDataTileUserActionInteractor.handleSecondaryClick(expandable, this) == coroutine_suspended) {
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

    public MobileDataTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, UserRepository userRepository, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProvider qSTileConfigProvider, MobileDataTileDataInteractor mobileDataTileDataInteractor, MobileDataTileMapper mobileDataTileMapper, MobileDataTileUserActionInteractor mobileDataTileUserActionInteractor, InternetDetailsViewModel.Factory factory) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.host = qSHost;
        this.uiEventLogger = qsEventLogger;
        this.backgroundLooper = looper;
        this.mainHandler = handler;
        this.userRepository = userRepository;
        this.falsingManager = falsingManager;
        this.metricsLogger = metricsLogger;
        this.statusBarStateController = statusBarStateController;
        this.activityStarter = activityStarter;
        this.qsLogger = qSLogger;
        this.qsTileConfigProvider = qSTileConfigProvider;
        this.dataInteractor = mobileDataTileDataInteractor;
        this.tileMapper = mobileDataTileMapper;
        this.userActionInteractor = mobileDataTileUserActionInteractor;
        this.internetDetailsViewModelFactory = factory;
        this.config = qSTileConfigProvider.getConfig("cell");
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), null, null, new AnonymousClass1(null), 3);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public TileDetailsViewModel getDetailsViewModel() {
        return this.internetDetailsViewModelFactory.create();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return this.userActionInteractor.getLongClickIntent();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(this.config.getUiConfig().getLabelRes());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), null, null, new C15091(expandable, null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), null, null, new C15101(expandable, null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.Icon drawableIcon;
        MobileDataTileModel mobileDataTileModel = obj instanceof MobileDataTileModel ? (MobileDataTileModel) obj : null;
        if (mobileDataTileModel == null) {
            return;
        }
        QSTileState map = this.tileMapper.map(this.config, mobileDataTileModel);
        this.tileState = map;
        if (state != null) {
            if (map == null) {
                map = null;
            }
            state.state = map.getActivationState().getLegacyState();
            QSTileState qSTileState = this.tileState;
            if (qSTileState == null) {
                qSTileState = null;
            }
            Icon icon = qSTileState.getIcon();
            if (icon == null || (drawableIcon = QSTileIconKt.asQSTileIcon(icon)) == null) {
                int state2 = SignalDrawable.getState(0, 4, false);
                SignalDrawable signalDrawable = new SignalDrawable(this.mContext, this.mainHandler);
                signalDrawable.setLevel(state2);
                drawableIcon = new QSTileImpl.DrawableIcon(signalDrawable);
            }
            state.icon = drawableIcon;
            QSTileState qSTileState2 = this.tileState;
            if (qSTileState2 == null) {
                qSTileState2 = null;
            }
            state.label = qSTileState2.getLabel();
            QSTileState qSTileState3 = this.tileState;
            if (qSTileState3 == null) {
                qSTileState3 = null;
            }
            state.secondaryLabel = qSTileState3.getSecondaryLabel();
            QSTileState qSTileState4 = this.tileState;
            if (qSTileState4 == null) {
                qSTileState4 = null;
            }
            state.contentDescription = qSTileState4.getContentDescription();
            QSTileState qSTileState5 = this.tileState;
            if (qSTileState5 == null) {
                qSTileState5 = null;
            }
            state.expandedAccessibilityClassName = qSTileState5.getExpandedAccessibilityClassName();
            QSTileState qSTileState6 = this.tileState;
            if (qSTileState6 == null) {
                qSTileState6 = null;
            }
            state.handlesSecondaryClick = qSTileState6.getSupportedActions().contains(QSTileState.UserAction.TOGGLE_CLICK);
            QSTileState qSTileState7 = this.tileState;
            state.handlesLongClick = (qSTileState7 != null ? qSTileState7 : null).getSupportedActions().contains(QSTileState.UserAction.LONG_CLICK);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return this.dataInteractor.isTileSupported() && getCurrentTileUser() == this.userRepository.getMainUserId();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.state = 1;
        return state;
    }
}
