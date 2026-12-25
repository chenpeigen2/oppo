package com.oplus.systemui.plugins.qs;

import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SepQSTileViewBinder {
    public static final SepQSTileViewBinder INSTANCE = new SepQSTileViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$componentNodes, continuation);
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
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(BaseQSResPool.INSTANCE.isGlobalThemeApplied(), new SepQSTileViewBinder$collectThemeApplied$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$10, reason: invalid class name */
    final class AnonymousClass10 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass10(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                SepQSResPool sepQSResPool = SepQSResPool.INSTANCE;
                Object objCollect = FlowKt.collect(FlowKt.combine(sepQSResPool.m10406getTileIconColorState(), sepQSResPool.m10407getTileIconThemeColorState(), new SepQSTileViewBinder$collectIconTint$2(list, null)), this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$11, reason: invalid class name */
    final class AnonymousClass11 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass11(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getMediaPanelOutline(), new SepQSTileViewBinder$collectMediaPanelOutline$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$12, reason: invalid class name */
    final class AnonymousClass12 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass12(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass12) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getMediaPanelDrawable(), new SepQSTileViewBinder$collectMediaPanelDrawable$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$13, reason: invalid class name */
    final class AnonymousClass13 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass13(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass13) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getMediaPanelThemeDrawable(), new SepQSTileViewBinder$collectMediaPanelThemeDrawable$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$14, reason: invalid class name */
    final class AnonymousClass14 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass14(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass14(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass14) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                if (SepQSTileViewBinder.access$collectQuickEntranceDrawable(sepQSTileViewBinder, list, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$componentNodes, continuation);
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
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getTileOutline(), new SepQSTileViewBinder$collectTileOutline$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getTileViewDrawable(), new SepQSTileViewBinder$collectTileDrawable$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getTileThemeDrawable(), new SepQSTileViewBinder$collectTileThemeDrawable$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass5(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getHighLightTileOutline(), new SepQSTileViewBinder$collectHighlightTileOutline$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$6, reason: invalid class name */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass6(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getHighlightTileViewDrawable(), new SepQSTileViewBinder$collectHighlightTileDrawable$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$7, reason: invalid class name */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass7(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getHighLightTileThemeDrawable(), new SepQSTileViewBinder$collectHighlightTileThemeDrawable$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$8, reason: invalid class name */
    final class AnonymousClass8 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass8(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getHighLightIconBg(), new SepQSTileViewBinder$collectIconDrawable$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectTileViewRes$9, reason: invalid class name */
    final class AnonymousClass9 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IQsComponent> $componentNodes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(List list, Continuation continuation) {
            super(2, continuation);
            this.$componentNodes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass9(this.$componentNodes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SepQSTileViewBinder sepQSTileViewBinder = SepQSTileViewBinder.INSTANCE;
                List<IQsComponent> list = this.$componentNodes;
                this.label = 1;
                sepQSTileViewBinder.getClass();
                Object objCollectLatest = FlowKt.collectLatest(SepQSResPool.INSTANCE.getHighLightIconThemeBg(), new SepQSTileViewBinder$collectIconThemeDrawable$2(list, null), this);
                if (objCollectLatest != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollectLatest = Unit.INSTANCE;
                }
                if (objCollectLatest == coroutine_suspended) {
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

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collectQuickEntranceDrawable(com.oplus.systemui.plugins.qs.SepQSTileViewBinder r4, java.util.List r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectQuickEntranceDrawable$1
            if (r0 == 0) goto L16
            r0 = r6
            com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectQuickEntranceDrawable$1 r0 = (com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectQuickEntranceDrawable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectQuickEntranceDrawable$1 r0 = new com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectQuickEntranceDrawable$1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r4 = r0.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L37
            if (r1 == r3) goto L2f
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r2
        L2f:
            java.lang.Object r5 = r0.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L59
        L37:
            kotlin.ResultKt.throwOnFailure(r4)
            com.oplus.systemui.qs.base.res.SepQSResPool r4 = com.oplus.systemui.qs.base.res.SepQSResPool.INSTANCE
            kotlinx.coroutines.flow.StateFlow r4 = r4.getQuickEntranceDrawable()
            com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectQuickEntranceDrawable$2 r1 = new com.oplus.systemui.plugins.qs.SepQSTileViewBinder$collectQuickEntranceDrawable$2
            r1.<init>()
            r1.$nodes = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.collect(r1, r0)
            if (r4 != r6) goto L59
            return r6
        L59:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.SepQSTileViewBinder.access$collectQuickEntranceDrawable(com.oplus.systemui.plugins.qs.SepQSTileViewBinder, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void collectTileViewRes(CoroutineScope coroutineScope, List<? extends IQsComponent> list) {
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass7(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass8(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass9(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass10(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass11(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass12(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass13(list, null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass14(list, null), 3);
    }
}
