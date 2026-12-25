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
import com.android.systemui.flashlight.shared.model.FlashlightModel;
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
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileDataInteractor;
import com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.flashlight.ui.mapper.FlashlightTileMapper;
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
public final class FlashlightTileWithLevel extends QSTileImpl {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TILE_SPEC = "flashlight";
    private final QSTileConfig config;
    private final FlashlightTileDataInteractor dataInteractor;
    private final FlashlightTileMapper tileMapper;
    private final FlashlightTileUserActionInteractor userActionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.FlashlightTileWithLevel$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.FlashlightTileWithLevel$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ FlashlightTileWithLevel this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.qs.tiles.FlashlightTileWithLevel$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C03601 implements FlowCollector {
                public /* synthetic */ FlashlightTileWithLevel this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.this$0.refreshState((FlashlightModel) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlashlightTileWithLevel flashlightTileWithLevel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = flashlightTileWithLevel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    Flow flowTileData = this.this$0.dataInteractor.tileData();
                    FlashlightTileWithLevel flashlightTileWithLevel = this.this$0;
                    C03601 c03601 = new C03601();
                    c03601.this$0 = flashlightTileWithLevel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowTileData.collect(c03601, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FlashlightTileWithLevel.this.new AnonymousClass2(continuation);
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
                Lifecycle lifecycle = FlashlightTileWithLevel.this.getLifecycle();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlashlightTileWithLevel.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == coroutine_suspended) {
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

    public FlashlightTileWithLevel(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, QSTileConfigProvider qSTileConfigProvider, FlashlightTileDataInteractor flashlightTileDataInteractor, FlashlightTileUserActionInteractor flashlightTileUserActionInteractor, FlashlightTileMapper flashlightTileMapper) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.dataInteractor = flashlightTileDataInteractor;
        this.userActionInteractor = flashlightTileUserActionInteractor;
        this.tileMapper = flashlightTileMapper;
        this.config = qSTileConfigProvider.getConfig("flashlight");
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), null, null, new AnonymousClass2(null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public /* bridge */ /* synthetic */ Intent getLongClickIntent() {
        return (Intent) m6521getLongClickIntent();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public String getTileLabel() {
        return this.mContext.getString(this.config.getUiConfig().getLabelRes());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new FlashlightTileWithLevel$handleAction$1(this, new QSTileUserAction.Click(expandable), null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleLongClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new FlashlightTileWithLevel$handleAction$1(this, new QSTileUserAction.LongClick(expandable), null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        CoroutineTracingKt.runBlockingTraced$default(null, new FlashlightTileWithLevel$handleAction$1(this, new QSTileUserAction.ToggleClick(expandable), null), 3);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        QSTile.Icon iconMaybeLoadResourceIcon;
        QSTileState map = this.tileMapper.map(this.config, obj instanceof FlashlightModel ? (FlashlightModel) obj : this.dataInteractor.getCurrentTileModel());
        if (booleanState != null) {
            int legacyState = map.getActivationState().getLegacyState();
            booleanState.state = legacyState;
            booleanState.value = legacyState == 2;
            Icon icon = map.getIcon();
            if (icon == null || (iconMaybeLoadResourceIcon = QSTileIconKt.asQSTileIcon(icon)) == null) {
                iconMaybeLoadResourceIcon = QSTileImpl.maybeLoadResourceIcon(booleanState.value ? R.drawable.qs_flashlight_icon_on : R.drawable.qs_flashlight_icon_off, this.mContext);
            }
            booleanState.icon = iconMaybeLoadResourceIcon;
            booleanState.label = getTileLabel();
            booleanState.secondaryLabel = map.getSecondaryLabel();
            booleanState.contentDescription = map.getContentDescription();
            booleanState.expandedAccessibilityClassName = map.getExpandedAccessibilityClassName();
            booleanState.handlesSecondaryClick = map.getSupportedActions().contains(QSTileState.UserAction.TOGGLE_CLICK);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return this.dataInteractor.isAvailable();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.handlesLongClick = false;
        return booleanState;
    }

    /* renamed from: getLongClickIntent, reason: collision with other method in class */
    public Void m6521getLongClickIntent() {
        return null;
    }
}
