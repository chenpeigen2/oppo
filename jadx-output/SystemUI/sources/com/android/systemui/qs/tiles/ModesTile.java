package com.android.systemui.qs.tiles;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.MetricsLogger;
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
import com.android.systemui.qs.tiles.dialog.ModesDetailsViewModel;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel;
import com.android.systemui.qs.tiles.impl.modes.ui.mapper.ModesTileMapper;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModesDialogViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ModesTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "dnd";
    private final QSTileConfig config;
    private final ModesTileDataInteractor dataInteractor;
    private final ModesDialogViewModel modesDialogViewModel;
    private final ModesTileMapper tileMapper;
    public QSTileState tileState;
    private final ModesTileUserActionInteractor userActionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.ModesTile$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.ModesTile$1$1, reason: invalid class name and collision with other inner class name */
        final class C03651 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ModesTile this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.tiles.ModesTile$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C03661 implements FlowCollector {
                public /* synthetic */ ModesTile this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.refreshState((ModesTileModel) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03651(ModesTile modesTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = modesTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03651(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03651) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowTileData = this.this$0.dataInteractor.tileData();
                    ModesTile modesTile = this.this$0;
                    C03661 c03661 = new C03661();
                    c03661.this$0 = modesTile;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowTileData.collect(c03661, this) == coroutine_suspended) {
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
            return ModesTile.this.new AnonymousClass1(continuation);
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
                Lifecycle lifecycle = ModesTile.this.getLifecycle();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C03651 c03651 = new C03651(ModesTile.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c03651, this) == coroutine_suspended) {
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
    /* loaded from: classes6.dex */
    public final class Companion {
        public final int getICON_RES_ID() {
            return R.drawable.menu_background_fill_parent_width;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.ModesTile$handleClick$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesTile.this.new AnonymousClass2(this.$expandable, continuation);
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
                ModesTileUserActionInteractor modesTileUserActionInteractor = ModesTile.this.userActionInteractor;
                Expandable expandable = this.$expandable;
                this.label = 1;
                if (modesTileUserActionInteractor.handleClick(expandable, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.tiles.ModesTile$handleSecondaryClick$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15112 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public C15112(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesTile.this.new C15112(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15112) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (r1.handleToggleClick(r5, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L16
                java.lang.Object r4 = r4.L$0
                com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel r4 = (com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel) r4
                kotlin.ResultKt.throwOnFailure(r5)
                goto L4a
            L16:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L1d:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L33
            L21:
                kotlin.ResultKt.throwOnFailure(r5)
                com.android.systemui.qs.tiles.ModesTile r5 = com.android.systemui.qs.tiles.ModesTile.this
                com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileDataInteractor r5 = com.android.systemui.qs.tiles.ModesTile.access$getDataInteractor$p(r5)
                r4.label = r3
                java.lang.Object r5 = r5.getCurrentTileModel(r4)
                if (r5 != r0) goto L33
                goto L49
            L33:
                com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel r5 = (com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel) r5
                com.android.systemui.qs.tiles.ModesTile r1 = com.android.systemui.qs.tiles.ModesTile.this
                com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileUserActionInteractor r1 = com.android.systemui.qs.tiles.ModesTile.access$getUserActionInteractor$p(r1)
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r4.L$0 = r3
                r4.label = r2
                java.lang.Object r4 = r1.handleToggleClick(r5, r4)
                if (r4 != r0) goto L4a
            L49:
                return r0
            L4a:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.ModesTile.C15112.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static Unit $r8$lambda$jWTJUgZCyXI73qKuGdUEaEmrNdE(ModesTile modesTile) {
        modesTile.userActionInteractor.handleLongClick(null);
        return Unit.INSTANCE;
    }

    public ModesTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProvider qSTileConfigProvider, ModesTileDataInteractor modesTileDataInteractor, ModesTileMapper modesTileMapper, ModesTileUserActionInteractor modesTileUserActionInteractor, ModesDialogViewModel modesDialogViewModel) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.dataInteractor = modesTileDataInteractor;
        this.tileMapper = modesTileMapper;
        this.userActionInteractor = modesTileUserActionInteractor;
        this.modesDialogViewModel = modesDialogViewModel;
        this.config = qSTileConfigProvider.getConfig("dnd");
        CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(getLifecycle()), null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public TileDetailsViewModel getDetailsViewModel() {
        Context context = this.mContext;
        ModesTile$$ExternalSyntheticLambda0 modesTile$$ExternalSyntheticLambda0 = new ModesTile$$ExternalSyntheticLambda0();
        modesTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return new ModesDetailsViewModel(context, modesTile$$ExternalSyntheticLambda0, this.modesDialogViewModel);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return this.userActionInteractor.getLongClickIntent();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        QSTileState qSTileState = this.tileState;
        if (qSTileState == null) {
            qSTileState = null;
        }
        return qSTileState.getLabel();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new AnonymousClass2(expandable, null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new C15112(null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.Icon iconMaybeLoadResourceIcon;
        this.tileState = this.tileMapper.map(this.config, obj instanceof ModesTileModel ? (ModesTileModel) obj : (ModesTileModel) CoroutineTracingKt.runBlockingTraced$default(null, new ModesTile$handleUpdateState$model$1(this, null), 3));
        if (state != null) {
            checkIfRestrictionEnforcedByAdminOnly("no_adjust_volume", state);
            QSTileState qSTileState = this.tileState;
            if (qSTileState == null) {
                qSTileState = null;
            }
            state.state = qSTileState.getActivationState().getLegacyState();
            QSTileState qSTileState2 = this.tileState;
            if (qSTileState2 == null) {
                qSTileState2 = null;
            }
            Icon icon = qSTileState2.getIcon();
            if (icon == null || (iconMaybeLoadResourceIcon = QSTileIconKt.asQSTileIcon(icon)) == null) {
                iconMaybeLoadResourceIcon = QSTileImpl.maybeLoadResourceIcon(R.drawable.menu_background_fill_parent_width, this.mContext);
            }
            state.icon = iconMaybeLoadResourceIcon;
            state.label = getTileLabel();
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
            state.expandedAccessibilityClassName = (qSTileState5 != null ? qSTileState5 : null).getExpandedAccessibilityClassName();
            state.handlesSecondaryClick = true;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.label = this.mContext.getString(com.android.systemui.R.string.quick_settings_modes_label);
        state.icon = QSTileImpl.ResourceIcon.get(R.drawable.menu_background_fill_parent_width);
        state.state = 1;
        state.handlesSecondaryClick = true;
        return state;
    }
}
