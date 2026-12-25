package com.oplus.systemui.plugins.qs.customize.component;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditState;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusQSLeftBTilesComponent$collectFlow$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OplusQSLeftBTilesComponent this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.component.OplusQSLeftBTilesComponent$collectFlow$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ OplusQSLeftBTilesComponent this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.plugins.qs.customize.component.OplusQSLeftBTilesComponent$collectFlow$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C08051 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ OplusQSLeftBTilesComponent this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.plugins.qs.customize.component.OplusQSLeftBTilesComponent$collectFlow$1$1$1$2, reason: invalid class name */
            /* loaded from: classes2.dex */
            public final class AnonymousClass2 implements FlowCollector {
                public /* synthetic */ OplusQSLeftBTilesComponent this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws NoSuchMethodException, SecurityException {
                    TileEditState tileEditState = (TileEditState) obj;
                    OplusQSLeftBTilesComponent oplusQSLeftBTilesComponent = this.this$0;
                    if (!(tileEditState instanceof TileEditState.Normal)) {
                        return Unit.INSTANCE;
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Log.d("SystemUi--QuickSettings", "OplusQSLeftBTilesComponent-->".concat("[collect-uiStateFlow] " + tileEditState));
                    }
                    oplusQSLeftBTilesComponent.otherAddedTiles.clear();
                    TileEditState.Normal normal = (TileEditState.Normal) tileEditState;
                    oplusQSLeftBTilesComponent.otherAddedTiles.addAll(normal.getOtherAddedTiles());
                    oplusQSLeftBTilesComponent.getTileAdapter().setTileNameEnabled(normal.getTileNameEnabled());
                    if (!normal.isEditMode) {
                        oplusQSLeftBTilesComponent.bindData$1(normal.getOtherAddedTiles());
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08051(OplusQSLeftBTilesComponent oplusQSLeftBTilesComponent, Continuation continuation) {
                super(2, continuation);
                this.this$0 = oplusQSLeftBTilesComponent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C08051(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08051) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow uiStateFlow = this.this$0.editViewModel.getUiStateFlow();
                    OplusQSLeftBTilesComponent$collectFlow$1$1$1$invokeSuspend$$inlined$filter$1 oplusQSLeftBTilesComponent$collectFlow$1$1$1$invokeSuspend$$inlined$filter$1 = new OplusQSLeftBTilesComponent$collectFlow$1$1$1$invokeSuspend$$inlined$filter$1();
                    oplusQSLeftBTilesComponent$collectFlow$1$1$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = uiStateFlow;
                    VarHandle.storeStoreFence();
                    OplusQSLeftBTilesComponent oplusQSLeftBTilesComponent = this.this$0;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.this$0 = oplusQSLeftBTilesComponent;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (FlowExtKt.collectTraced(oplusQSLeftBTilesComponent$collectFlow$1$1$1$invokeSuspend$$inlined$filter$1, "OplusQSLeftBTilesComponent-collect-uiStateFlow", anonymousClass2, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OplusQSLeftBTilesComponent oplusQSLeftBTilesComponent, Continuation continuation) {
            super(2, continuation);
            this.this$0 = oplusQSLeftBTilesComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, "OplusQSLeftBTilesComponent-launch-uiStateFlow", null, null, new C08051(this.this$0, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusQSLeftBTilesComponent$collectFlow$1(OplusQSLeftBTilesComponent oplusQSLeftBTilesComponent, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusQSLeftBTilesComponent;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusQSLeftBTilesComponent$collectFlow$1 oplusQSLeftBTilesComponent$collectFlow$1 = new OplusQSLeftBTilesComponent$collectFlow$1(this.this$0, (Continuation) obj3);
        oplusQSLeftBTilesComponent$collectFlow$1.L$0 = (LifecycleOwner) obj;
        return oplusQSLeftBTilesComponent$collectFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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
