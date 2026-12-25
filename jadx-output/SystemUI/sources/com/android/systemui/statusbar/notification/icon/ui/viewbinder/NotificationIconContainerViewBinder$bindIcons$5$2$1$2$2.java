package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.StatusBarIconView;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function3 $bindIcon;
    final /* synthetic */ StateFlow $layoutParams;
    final /* synthetic */ String $logTag;
    final /* synthetic */ String $notifKey;
    final /* synthetic */ StatusBarIconView $sbiv;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ StateFlow $layoutParams;
        final /* synthetic */ String $logTag;
        final /* synthetic */ StatusBarIconView $sbiv;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes6.dex */
        public final class C04701 implements Function0 {
            public /* synthetic */ String $logTag;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Bundler$$ExternalSyntheticOutline0.m("[", this.$logTag, "] SBIV#bindLayoutParams");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(StateFlow stateFlow, String str, StatusBarIconView statusBarIconView, Continuation continuation) {
            super(2, continuation);
            this.$layoutParams = stateFlow;
            this.$logTag = str;
            this.$sbiv = statusBarIconView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$layoutParams, this.$logTag, this.$sbiv, continuation);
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
                StateFlow stateFlow = this.$layoutParams;
                String str = this.$logTag;
                C04701 c04701 = new C04701();
                c04701.$logTag = str;
                VarHandle.storeStoreFence();
                StatusBarIconView statusBarIconView = this.$sbiv;
                Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) c04701);
                NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2$1$invokeSuspend$$inlined$collectTracingEach$1 notificationIconContainerViewBinder$bindIcons$5$2$1$2$2$1$invokeSuspend$$inlined$collectTracingEach$1 = new NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2$1$invokeSuspend$$inlined$collectTracingEach$1();
                notificationIconContainerViewBinder$bindIcons$5$2$1$2$2$1$invokeSuspend$$inlined$collectTracingEach$1.$lazyTag = lazy;
                notificationIconContainerViewBinder$bindIcons$5$2$1$2$2$1$invokeSuspend$$inlined$collectTracingEach$1.$sbiv$inlined = statusBarIconView;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(stateFlow);
                this.L$1 = SpillingKt.nullOutSpilledVariable(c04701);
                this.L$2 = SpillingKt.nullOutSpilledVariable(lazy);
                this.I$0 = 0;
                this.label = 1;
                if (stateFlow.collect(notificationIconContainerViewBinder$bindIcons$5$2$1$2$2$1$invokeSuspend$$inlined$collectTracingEach$1, this) == coroutine_suspended) {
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
    public NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2(Function3 function3, String str, StatusBarIconView statusBarIconView, StateFlow stateFlow, String str2, Continuation continuation) {
        super(2, continuation);
        this.$bindIcon = function3;
        this.$notifKey = str;
        this.$sbiv = statusBarIconView;
        this.$layoutParams = stateFlow;
        this.$logTag = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2 notificationIconContainerViewBinder$bindIcons$5$2$1$2$2 = new NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2(this.$bindIcon, this.$notifKey, this.$sbiv, this.$layoutParams, this.$logTag, continuation);
        notificationIconContainerViewBinder$bindIcons$5$2$1$2$2.L$0 = obj;
        return notificationIconContainerViewBinder$bindIcons$5$2$1$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$layoutParams, this.$logTag, this.$sbiv, null), 7);
            Function3 function3 = this.$bindIcon;
            String str = this.$notifKey;
            StatusBarIconView statusBarIconView = this.$sbiv;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            if (function3.invoke(str, statusBarIconView, this) == coroutine_suspended) {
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
