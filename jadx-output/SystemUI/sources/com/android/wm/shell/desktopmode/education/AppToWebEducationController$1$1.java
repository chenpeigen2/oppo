package com.android.wm.shell.desktopmode.education;

import com.android.wm.shell.desktopmode.CaptionState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AppToWebEducationController$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AppToWebEducationController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AppToWebEducationController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AppToWebEducationController appToWebEducationController, Continuation continuation) {
            super(2, continuation);
            this.this$0 = appToWebEducationController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CaptionState captionState, Continuation continuation) {
            return ((AnonymousClass2) create(captionState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
        
            if (r7.updateEducationShownCount(r6) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                com.android.wm.shell.desktopmode.CaptionState r0 = (com.android.wm.shell.desktopmode.CaptionState) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L29
                if (r2 == r4) goto L21
                if (r2 != r3) goto L1a
                java.lang.Object r6 = r6.L$1
                com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$EducationColorScheme r6 = (com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.EducationColorScheme) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L67
            L1a:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L21:
                java.lang.Object r2 = r6.L$1
                com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$EducationColorScheme r2 = (com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.EducationColorScheme) r2
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4c
            L29:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.wm.shell.desktopmode.education.AppToWebEducationController r7 = r6.this$0
                com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$EducationColorScheme r2 = com.android.wm.shell.desktopmode.education.AppToWebEducationController.access$educationColorScheme(r7, r0)
                com.android.wm.shell.desktopmode.education.AppToWebEducationController r7 = r6.this$0
                r2.getClass()
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r6.L$1 = r5
                r6.label = r4
                java.lang.Object r7 = com.android.wm.shell.desktopmode.education.AppToWebEducationController.access$showEducation(r7, r0, r2, r6)
                if (r7 != r1) goto L4c
                goto L66
            L4c:
                com.android.wm.shell.desktopmode.education.AppToWebEducationController r7 = r6.this$0
                com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository r7 = com.android.wm.shell.desktopmode.education.AppToWebEducationController.access$getAppToWebEducationDatastoreRepository$p(r7)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r6.L$1 = r0
                r6.label = r3
                java.lang.Object r6 = r7.updateEducationShownCount(r6)
                if (r6 != r1) goto L67
            L66:
                return r1
            L67:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppToWebEducationController$1$1(AppToWebEducationController appToWebEducationController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = appToWebEducationController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppToWebEducationController$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AppToWebEducationController$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowFlowOn = FlowKt.flowOn(FlowKt.transformLatest(this.this$0.isEducationViewLimitReachedFlow(), new AppToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1(null, this.this$0)), this.this$0.backgroundDispatcher);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.label = 1;
            if (FlowKt.collectLatest(flowFlowOn, anonymousClass2, this) == coroutine_suspended) {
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
