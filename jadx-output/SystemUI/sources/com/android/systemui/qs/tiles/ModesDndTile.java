package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QSTileIconKt;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesDndTileDataInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesDndTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesDndTileModel;
import com.android.systemui.qs.tiles.impl.modes.ui.ModesDndTileMapper;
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
/* loaded from: classes6.dex */
public final class ModesDndTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "modes_dnd";
    private final QSTileConfig config;
    private final ModesDndTileDataInteractor dataInteractor;
    private final ModesDndTileMapper tileMapper;
    public QSTileState tileState;
    private final ModesDndTileUserActionInteractor userActionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.ModesDndTile$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.ModesDndTile$1$1, reason: invalid class name and collision with other inner class name */
        final class C03631 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ModesDndTile this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.tiles.ModesDndTile$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C03641 implements FlowCollector {
                public /* synthetic */ ModesDndTile this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.refreshState((ModesDndTileModel) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03631(ModesDndTile modesDndTile, Continuation continuation) {
                super(2, continuation);
                this.this$0 = modesDndTile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03631(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03631) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowTileData = this.this$0.dataInteractor.tileData();
                    ModesDndTile modesDndTile = this.this$0;
                    C03641 c03641 = new C03641();
                    c03641.this$0 = modesDndTile;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowTileData.collect(c03641, this) == coroutine_suspended) {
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
            return ModesDndTile.this.new AnonymousClass1(continuation);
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
                Lifecycle lifecycle = ModesDndTile.this.getLifecycle();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C03631 c03631 = new C03631(ModesDndTile.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c03631, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.qs.tiles.ModesDndTile$handleClick$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesDndTile.this.new AnonymousClass2(continuation);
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
                ModesDndTileUserActionInteractor modesDndTileUserActionInteractor = ModesDndTile.this.userActionInteractor;
                this.label = 1;
                if (modesDndTileUserActionInteractor.handleClick(this) == coroutine_suspended) {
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

    public ModesDndTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProvider qSTileConfigProvider, ModesDndTileDataInteractor modesDndTileDataInteractor, ModesDndTileMapper modesDndTileMapper, ModesDndTileUserActionInteractor modesDndTileUserActionInteractor) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.dataInteractor = modesDndTileDataInteractor;
        this.tileMapper = modesDndTileMapper;
        this.userActionInteractor = modesDndTileUserActionInteractor;
        this.config = qSTileConfigProvider.getConfig("modes_dnd");
        CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(getLifecycle()), null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return this.userActionInteractor.getSettingsIntent();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_dnd_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new AnonymousClass2(null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        QSTile.Icon iconMaybeLoadResourceIcon;
        ModesDndTileModel currentTileModel = obj instanceof ModesDndTileModel ? (ModesDndTileModel) obj : null;
        if (currentTileModel == null) {
            currentTileModel = this.dataInteractor.getCurrentTileModel();
        }
        QSTileState map = this.tileMapper.map(this.config, currentTileModel);
        this.tileState = map;
        if (booleanState != null) {
            booleanState.value = currentTileModel.isActivated;
            if (map == null) {
                map = null;
            }
            booleanState.state = map.getActivationState().getLegacyState();
            QSTileState qSTileState = this.tileState;
            if (qSTileState == null) {
                qSTileState = null;
            }
            Icon icon = qSTileState.getIcon();
            if (icon == null || (iconMaybeLoadResourceIcon = QSTileIconKt.asQSTileIcon(icon)) == null) {
                iconMaybeLoadResourceIcon = QSTileImpl.maybeLoadResourceIcon(currentTileModel.isActivated ? R.drawable.qs_dnd_icon_on : R.drawable.qs_dnd_icon_off, this.mContext);
            }
            booleanState.icon = iconMaybeLoadResourceIcon;
            booleanState.label = getTileLabel();
            QSTileState qSTileState2 = this.tileState;
            if (qSTileState2 == null) {
                qSTileState2 = null;
            }
            booleanState.secondaryLabel = qSTileState2.getSecondaryLabel();
            QSTileState qSTileState3 = this.tileState;
            if (qSTileState3 == null) {
                qSTileState3 = null;
            }
            booleanState.contentDescription = qSTileState3.getContentDescription();
            QSTileState qSTileState4 = this.tileState;
            if (qSTileState4 == null) {
                qSTileState4 = null;
            }
            booleanState.stateDescription = qSTileState4.getStateDescription();
            QSTileState qSTileState5 = this.tileState;
            booleanState.expandedAccessibilityClassName = (qSTileState5 != null ? qSTileState5 : null).getExpandedAccessibilityClassName();
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return false;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }
}
