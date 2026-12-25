package com.android.wm.shell.desktopmode.education;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AppToWebEducationController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1(Continuation continuation, AppToWebEducationController appToWebEducationController) {
        super(3, continuation);
        this.this$0 = appToWebEducationController;
    }

    public final Object invoke(FlowCollector flowCollector, Boolean bool, Continuation continuation) {
        AppToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1 appToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1 = new AppToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1(continuation, this.this$0);
        appToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1.L$0 = flowCollector;
        appToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1.L$1 = bool;
        return appToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowEmptyFlow;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                flowEmptyFlow = FlowKt.emptyFlow();
            } else {
                final Flow flowDebounce = FlowKt.debounce(this.this$0.windowDecorCaptionRepository.getCaptionStateFlow(), AppToWebEducationController.Companion.getAPP_TO_WEB_EDUCATION_DELAY_MILLIS());
                final AppToWebEducationController appToWebEducationController = this.this$0;
                flowEmptyFlow = new Flow() { // from class: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1$2, reason: invalid class name */
                    public final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;
                        final /* synthetic */ AppToWebEducationController this$0;

                        /* renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1$2$1, reason: invalid class name */
                        public final class AnonymousClass1 extends ContinuationImpl {
                            int I$0;
                            int I$1;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            Object L$4;
                            Object L$5;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, AppToWebEducationController appToWebEducationController) {
                            this.$this_unsafeFlow = flowCollector;
                            this.this$0 = appToWebEducationController;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:27:0x00d1, code lost:
                        
                            if (r8.emit(r9, r0) == r1) goto L28;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                            /*
                                Method dump skipped, instructions count: 215
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector flowCollector2, Continuation continuation) {
                        Object objCollect = flowDebounce.collect(new AnonymousClass2(flowCollector2, appToWebEducationController), continuation);
                        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowEmptyFlow, this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((FlowCollector) obj, (Boolean) obj2, (Continuation) obj3);
    }
}
