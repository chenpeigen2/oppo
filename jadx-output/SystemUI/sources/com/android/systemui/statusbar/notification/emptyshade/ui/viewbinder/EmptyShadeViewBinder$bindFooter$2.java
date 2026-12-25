package com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class EmptyShadeViewBinder$bindFooter$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ EmptyShadeView $view;
    final /* synthetic */ EmptyShadeViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bindFooter$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ EmptyShadeView $view;
        final /* synthetic */ EmptyShadeViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EmptyShadeView emptyShadeView, EmptyShadeViewModel emptyShadeViewModel, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = emptyShadeViewModel;
            this.$view = emptyShadeView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$view, this.$viewModel, continuation);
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
                Flow flowIsVisible = this.$viewModel.getFooter().isVisible();
                EmptyShadeView emptyShadeView = this.$view;
                EmptyShadeViewBinder.AnonymousClass2.C04612.AnonymousClass1 anonymousClass1 = new EmptyShadeViewBinder.AnonymousClass2.C04612.AnonymousClass1(1);
                anonymousClass1.$view = emptyShadeView;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowIsVisible.collect(anonymousClass1, this) == coroutine_suspended) {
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
    public EmptyShadeViewBinder$bindFooter$2(EmptyShadeView emptyShadeView, EmptyShadeViewModel emptyShadeViewModel, Continuation continuation) {
        super(2, continuation);
        this.$view = emptyShadeView;
        this.$viewModel = emptyShadeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EmptyShadeViewBinder$bindFooter$2 emptyShadeViewBinder$bindFooter$2 = new EmptyShadeViewBinder$bindFooter$2(this.$view, this.$viewModel, continuation);
        emptyShadeViewBinder$bindFooter$2.L$0 = obj;
        return emptyShadeViewBinder$bindFooter$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EmptyShadeViewBinder$bindFooter$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        this.$view.setFooterText(this.$viewModel.getFooter().getMessageId());
        this.$view.setFooterIcon(this.$viewModel.getFooter().getIconId());
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$view, this.$viewModel, null), 7);
    }
}
