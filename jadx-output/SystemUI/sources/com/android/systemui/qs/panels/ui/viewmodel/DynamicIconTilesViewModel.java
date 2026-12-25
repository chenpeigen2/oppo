package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.qs.panels.domain.interactor.DynamicIconTilesInteractor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DynamicIconTilesViewModel extends ExclusiveActivatable implements IconTilesViewModel {
    public final /* synthetic */ IconTilesViewModel $$delegate_0;
    private final Hydrator hydrator;
    private final DynamicIconTilesInteractor interactor;
    private final State largeTilesState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DynamicIconTilesViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DynamicIconTilesViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DynamicIconTilesViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DynamicIconTilesViewModel dynamicIconTilesViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dynamicIconTilesViewModel;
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
                    Hydrator hydrator = this.this$0.hydrator;
                    this.label = 1;
                    if (hydrator.activate(this) == coroutine_suspended) {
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

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C03432 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DynamicIconTilesViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03432(DynamicIconTilesViewModel dynamicIconTilesViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dynamicIconTilesViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03432(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03432) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DynamicIconTilesInteractor dynamicIconTilesInteractor = this.this$0.interactor;
                    this.label = 1;
                    if (dynamicIconTilesInteractor.activate(this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DynamicIconTilesViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(DynamicIconTilesViewModel.this, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new C03432(DynamicIconTilesViewModel.this, null), 3);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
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

    public DynamicIconTilesViewModel(DynamicIconTilesInteractor.Factory factory, IconTilesViewModel iconTilesViewModel) {
        this.$$delegate_0 = iconTilesViewModel;
        Hydrator hydrator = new Hydrator("DynamicIconTilesViewModel", null);
        this.hydrator = hydrator;
        this.interactor = factory.create();
        this.largeTilesState = hydrator.hydratedStateOf("largeTiles", iconTilesViewModel.getLargeTiles());
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public StateFlow getLargeTiles() {
        return this.$$delegate_0.getLargeTiles();
    }

    public final State getLargeTilesState() {
        return this.largeTilesState;
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public boolean isIconTile(TileSpec tileSpec) {
        return this.$$delegate_0.isIconTile(tileSpec);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel$onActivated$1 r0 = (com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel$onActivated$1 r0 = new com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel$onActivated$2 r6 = new com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel$onActivated$2
            r6.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.viewmodel.DynamicIconTilesViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public void resize(TileSpec tileSpec, boolean z) {
        this.$$delegate_0.resize(tileSpec, z);
    }
}
