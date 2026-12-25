package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.dialog.InternetDetailsViewModel;
import com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileDataInteractor;
import com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel;
import com.android.systemui.qs.tiles.impl.wifi.ui.mapper.WifiTileMapper;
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
public final class WifiTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "wifi";
    private final ActivityStarter activityStarter;
    private final Looper backgroundLooper;
    private final QSTileConfig config;
    private final WifiTileDataInteractor dataInteractor;
    private final FalsingManager falsingManager;
    private final QSHost host;
    private final InternetDetailsViewModel.Factory internetDetailsViewModelFactory;
    private final Handler mainHandler;
    private final MetricsLogger metricsLogger;
    private final QSLogger qsLogger;
    private final QSTileConfigProvider qsTileConfigProvider;
    private final StatusBarStateController statusBarStateController;
    private final WifiTileMapper tileMapper;
    public QSTileState tileState;
    private final QsEventLogger uiEventLogger;
    private final WifiTileUserActionInteractor userActionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.WifiTile$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.WifiTile$1$1, reason: invalid class name and collision with other inner class name */
        final class C03691 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ WifiTile this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.tiles.WifiTile$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C03701 implements FlowCollector {
                public /* synthetic */ WifiTile this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.refreshState((WifiTileModel) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03691(WifiTile wifiTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = wifiTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03691(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03691) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowTileData = this.this$0.dataInteractor.tileData();
                    WifiTile wifiTile = this.this$0;
                    C03701 c03701 = new C03701();
                    c03701.this$0 = wifiTile;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowTileData.collect(c03701, this) == coroutine_suspended) {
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
            return WifiTile.this.new AnonymousClass1(continuation);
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
                Lifecycle lifecycle = WifiTile.this.getLifecycle();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C03691 c03691 = new C03691(WifiTile.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c03691, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.tiles.WifiTile$handleClick$1, reason: invalid class name and case insensitive filesystem */
    final class C15131 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15131(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WifiTile.this.new C15131(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15131) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WifiTileUserActionInteractor wifiTileUserActionInteractor = WifiTile.this.userActionInteractor;
                Expandable expandable = this.$expandable;
                this.label = 1;
                if (wifiTileUserActionInteractor.handleClick(expandable, this) == coroutine_suspended) {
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

    public WifiTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProvider qSTileConfigProvider, WifiTileDataInteractor wifiTileDataInteractor, WifiTileMapper wifiTileMapper, WifiTileUserActionInteractor wifiTileUserActionInteractor, InternetDetailsViewModel.Factory factory) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.host = qSHost;
        this.uiEventLogger = qsEventLogger;
        this.backgroundLooper = looper;
        this.mainHandler = handler;
        this.falsingManager = falsingManager;
        this.metricsLogger = metricsLogger;
        this.statusBarStateController = statusBarStateController;
        this.activityStarter = activityStarter;
        this.qsLogger = qSLogger;
        this.qsTileConfigProvider = qSTileConfigProvider;
        this.dataInteractor = wifiTileDataInteractor;
        this.tileMapper = wifiTileMapper;
        this.userActionInteractor = wifiTileUserActionInteractor;
        this.internetDetailsViewModelFactory = factory;
        this.config = qSTileConfigProvider.getConfig("wifi");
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
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), null, null, new C15131(expandable, null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        this.userActionInteractor.handleSecondaryClick(expandable);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009f  */
    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleUpdateState(com.android.systemui.plugins.qs.QSTile.State r5, java.lang.Object r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel
            r1 = 0
            if (r0 == 0) goto L8
            com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel r6 = (com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel) r6
            goto L9
        L8:
            r6 = r1
        L9:
            if (r6 != 0) goto Lc
            return
        Lc:
            com.android.systemui.qs.tiles.impl.wifi.ui.mapper.WifiTileMapper r0 = r4.tileMapper
            com.android.systemui.qs.tiles.base.shared.model.QSTileConfig r2 = r4.config
            com.android.systemui.qs.tiles.base.shared.model.QSTileState r6 = r0.map(r2, r6)
            r4.tileState = r6
            java.lang.String r6 = "no_change_wifi_state"
            r4.checkIfRestrictionEnforcedByAdminOnly(r6, r5)
            com.android.systemui.qs.tiles.base.shared.model.QSTileState r6 = r4.tileState
            if (r6 != 0) goto L20
            r6 = r1
        L20:
            com.android.systemui.qs.tiles.base.shared.model.QSTileState$ActivationState r6 = r6.getActivationState()
            int r6 = r6.getLegacyState()
            r5.state = r6
            com.android.systemui.qs.tiles.base.shared.model.QSTileState r6 = r4.tileState
            if (r6 != 0) goto L2f
            r6 = r1
        L2f:
            com.android.systemui.common.shared.model.Icon r6 = r6.getIcon()
            boolean r0 = r6 instanceof com.android.systemui.common.shared.model.Icon.Loaded
            if (r0 == 0) goto L3a
            com.android.systemui.common.shared.model.Icon$Loaded r6 = (com.android.systemui.common.shared.model.Icon.Loaded) r6
            goto L3b
        L3a:
            r6 = r1
        L3b:
            r0 = 0
            if (r6 == 0) goto L4f
            java.lang.Integer r6 = r6.getResId()
            if (r6 == 0) goto L4f
            int r6 = r6.intValue()
            android.content.Context r2 = r4.mContext
            com.android.systemui.qs.tileimpl.QSTileImpl$DrawableIconWithRes r6 = com.android.systemui.qs.tileimpl.QSTileImpl.maybeLoadResourceIcon(r6, r2)
            goto L59
        L4f:
            com.android.systemui.statusbar.pipeline.shared.ui.model.SignalIcon r6 = new com.android.systemui.statusbar.pipeline.shared.ui.model.SignalIcon
            r2 = 4
            int r2 = com.android.settingslib.graph.SignalDrawable.getState(r0, r2, r0)
            r6.<init>(r2)
        L59:
            r5.icon = r6
            com.android.systemui.qs.tiles.base.shared.model.QSTileState r6 = r4.tileState
            if (r6 != 0) goto L60
            r6 = r1
        L60:
            java.lang.CharSequence r6 = r6.getLabel()
            r5.label = r6
            com.android.systemui.qs.tiles.base.shared.model.QSTileState r6 = r4.tileState
            if (r6 != 0) goto L6b
            r6 = r1
        L6b:
            java.lang.CharSequence r6 = r6.getSecondaryLabel()
            r5.secondaryLabel = r6
            com.android.systemui.qs.tiles.base.shared.model.QSTileState r6 = r4.tileState
            if (r6 != 0) goto L76
            r6 = r1
        L76:
            java.lang.CharSequence r6 = r6.getContentDescription()
            r5.contentDescription = r6
            com.android.systemui.qs.tiles.base.shared.model.QSTileState r6 = r4.tileState
            if (r6 != 0) goto L81
            r6 = r1
        L81:
            java.lang.String r6 = r6.getExpandedAccessibilityClassName()
            r5.expandedAccessibilityClassName = r6
            boolean r6 = r5.disabledByPolicy
            r2 = 1
            if (r6 != 0) goto L9f
            com.android.systemui.qs.tiles.base.shared.model.QSTileState r6 = r4.tileState
            if (r6 != 0) goto L91
            r6 = r1
        L91:
            java.util.Set r6 = r6.getSupportedActions()
            com.android.systemui.qs.tiles.base.shared.model.QSTileState$UserAction r3 = com.android.systemui.qs.tiles.base.shared.model.QSTileState.UserAction.TOGGLE_CLICK
            boolean r6 = r6.contains(r3)
            if (r6 == 0) goto L9f
            r6 = r2
            goto La0
        L9f:
            r6 = r0
        La0:
            r5.handlesSecondaryClick = r6
            boolean r6 = r5.disabledByPolicy
            if (r6 != 0) goto Lb9
            com.android.systemui.qs.tiles.base.shared.model.QSTileState r4 = r4.tileState
            if (r4 != 0) goto Lab
            goto Lac
        Lab:
            r1 = r4
        Lac:
            java.util.Set r4 = r1.getSupportedActions()
            com.android.systemui.qs.tiles.base.shared.model.QSTileState$UserAction r6 = com.android.systemui.qs.tiles.base.shared.model.QSTileState.UserAction.LONG_CLICK
            boolean r4 = r4.contains(r6)
            if (r4 == 0) goto Lb9
            r0 = r2
        Lb9:
            r5.handlesLongClick = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.WifiTile.handleUpdateState(com.android.systemui.plugins.qs.QSTile$State, java.lang.Object):void");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        this.dataInteractor.getClass();
        return true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.state = 1;
        return state;
    }
}
