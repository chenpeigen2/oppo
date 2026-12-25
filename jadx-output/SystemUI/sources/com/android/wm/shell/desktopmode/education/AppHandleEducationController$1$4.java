package com.android.wm.shell.desktopmode.education;

import com.android.wm.shell.desktopmode.CaptionState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AppHandleEducationController$1$4 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AppHandleEducationController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$4$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ AppHandleEducationController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AppHandleEducationController appHandleEducationController, Continuation continuation) {
            super(2, continuation);
            this.this$0 = appHandleEducationController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CaptionState captionState, Continuation continuation) {
            return ((AnonymousClass2) create(captionState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.windowingEducationViewController.hideEducationTooltip();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppHandleEducationController$1$4(AppHandleEducationController appHandleEducationController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = appHandleEducationController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppHandleEducationController$1$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AppHandleEducationController$1$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r7 == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0094, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.collectLatest(r7, r1, r6) != r0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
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
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2c
            if (r1 == r5) goto L28
            if (r1 == r4) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L19
            kotlin.ResultKt.throwOnFailure(r7)
            goto L97
        L19:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L20:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L60
        L24:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L28:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3a
        L2c:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r7 = r6.this$0
            r6.label = r5
            java.lang.Object r7 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$isAppHandleHintViewed(r7, r6)
            if (r7 != r0) goto L3a
            goto L96
        L3a:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L6b
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r7 = r6.this$0
            r6.label = r4
            java.lang.Object r7 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$isEnterDesktopModeHintViewed(r7, r6)
            if (r7 != r0) goto L4d
            goto L96
        L4d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L6b
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r7 = r6.this$0
            r6.label = r3
            java.lang.Object r7 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$isExitDesktopModeHintViewed(r7, r6)
            if (r7 != r0) goto L60
            goto L96
        L60:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L6b
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6b:
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r7 = r6.this$0
            com.android.wm.shell.desktopmode.WindowDecorCaptionRepository r7 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$getWindowDecorCaptionRepository$p(r7)
            kotlinx.coroutines.flow.MutableSharedFlow r7 = r7.getCaptionStateFlow()
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r1 = r6.this$0
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$4$invokeSuspend$$inlined$filter$1 r3 = new com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$4$invokeSuspend$$inlined$filter$1
            r3.<init>()
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r7 = r6.this$0
            kotlinx.coroutines.MainCoroutineDispatcher r7 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.access$getBackgroundDispatcher$p(r7)
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.flowOn(r3, r7)
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$4$2 r1 = new com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$4$2
            com.android.wm.shell.desktopmode.education.AppHandleEducationController r3 = r6.this$0
            r4 = 0
            r1.<init>(r3, r4)
            r6.label = r2
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.collectLatest(r7, r1, r6)
            if (r6 != r0) goto L97
        L96:
            return r0
        L97:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppHandleEducationController$1$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
