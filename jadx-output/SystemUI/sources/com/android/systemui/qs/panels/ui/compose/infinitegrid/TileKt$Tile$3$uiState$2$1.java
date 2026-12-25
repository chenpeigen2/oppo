package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.content.res.Resources;
import androidx.compose.runtime.ProduceStateScope;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class TileKt$Tile$3$uiState$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Resources $resources;
    final /* synthetic */ TileViewModel $tile;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt$Tile$3$uiState$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ ProduceStateScope $$this$produceState;
        public /* synthetic */ Resources $resources;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$$this$produceState.setValue(TileUiStateKt.toUiState((QSTile.State) obj, this.$resources));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileKt$Tile$3$uiState$2$1(TileViewModel tileViewModel, Resources resources, Continuation continuation) {
        super(2, continuation);
        this.$tile = tileViewModel;
        this.$resources = resources;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TileKt$Tile$3$uiState$2$1 tileKt$Tile$3$uiState$2$1 = new TileKt$Tile$3$uiState$2$1(this.$tile, this.$resources, continuation);
        tileKt$Tile$3$uiState$2$1.L$0 = obj;
        return tileKt$Tile$3$uiState$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileKt$Tile$3$uiState$2$1) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow state = this.$tile.getState();
            Resources resources = this.$resources;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$$this$produceState = produceStateScope;
            anonymousClass1.$resources = resources;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(produceStateScope);
            this.label = 1;
            if (state.collect(anonymousClass1, this) == coroutine_suspended) {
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
