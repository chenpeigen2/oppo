package com.android.wm.shell.desktopmode.education;

import com.android.wm.shell.desktopmode.CaptionState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AppHandleEducationController$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AppHandleEducationController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AppHandleEducationController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AppHandleEducationController appHandleEducationController, Continuation continuation) {
            super(2, continuation);
            this.this$0 = appHandleEducationController;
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

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(r4, r6) == r1) goto L15;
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
                if (r2 == 0) goto L21
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r7)
                goto L53
            L16:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L1d:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3e
            L21:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.wm.shell.desktopmode.education.AppHandleEducationController r7 = r6.this$0
                com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$showEducation(r7, r0)
                com.android.wm.shell.desktopmode.education.AppHandleEducationController r7 = r6.this$0
                com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository r7 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$getAppHandleEducationDatastoreRepository$p(r7)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r2
                r6.label = r4
                java.lang.Object r7 = r7.updateAppHandleHintViewedTimestampMillis(r4, r6)
                if (r7 != r1) goto L3e
                goto L52
            L3e:
                com.android.wm.shell.desktopmode.education.AppHandleEducationController$Companion r7 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.Companion
                long r4 = r7.getTOOLTIP_VISIBLE_DURATION_MILLIS()
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r7
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r6)
                if (r7 != r1) goto L53
            L52:
                return r1
            L53:
                com.android.wm.shell.desktopmode.education.AppHandleEducationController r6 = r6.this$0
                com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController r6 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$getWindowingEducationViewController$p(r6)
                r6.hideEducationTooltip()
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppHandleEducationController$1$1(AppHandleEducationController appHandleEducationController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = appHandleEducationController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppHandleEducationController$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AppHandleEducationController$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.collectLatest(r7, r1, r6) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L70
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L19:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L2b
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r7 = r6.this$0
            r6.label = r3
            java.lang.Object r7 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$isAppHandleHintViewed(r7, r6)
            if (r7 != r0) goto L2b
            goto L6f
        L2b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L36
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L36:
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r7 = r6.this$0
            com.android.wm.shell.desktopmode.WindowDecorCaptionRepository r7 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$getWindowDecorCaptionRepository$p(r7)
            kotlinx.coroutines.flow.MutableSharedFlow r7 = r7.getCaptionStateFlow()
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$Companion r1 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.Companion
            long r4 = r1.getAPP_HANDLE_EDUCATION_DELAY_MILLIS()
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.debounce(r7, r4)
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r1 = r6.this$0
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$1$invokeSuspend$$inlined$filter$1 r4 = new com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$1$invokeSuspend$$inlined$filter$1
            r4.<init>()
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.take(r4, r3)
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r1 = r6.this$0
            kotlinx.coroutines.MainCoroutineDispatcher r1 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$getBackgroundDispatcher$p(r1)
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.flowOn(r7, r1)
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$1$2 r1 = new com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$1$2
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r3 = r6.this$0
            r4 = 0
            r1.<init>(r3, r4)
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.collectLatest(r7, r1, r6)
            if (r6 != r0) goto L70
        L6f:
            return r0
        L70:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
