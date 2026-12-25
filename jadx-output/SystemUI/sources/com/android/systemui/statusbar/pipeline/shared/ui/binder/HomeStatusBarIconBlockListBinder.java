package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.phone.ui.IconManager;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HomeStatusBarIconBlockListBinder {
    public static final HomeStatusBarIconBlockListBinder INSTANCE = new HomeStatusBarIconBlockListBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarIconBlockListBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ StatusBarIconController $iconController;
        final /* synthetic */ Flow $iconList;
        final /* synthetic */ IconManager $iconManager;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarIconBlockListBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C05291 extends SuspendLambda implements Function2 {
            final /* synthetic */ Flow $iconList;
            final /* synthetic */ IconManager $iconManager;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarIconBlockListBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C05301 implements FlowCollector {
                public /* synthetic */ IconManager $iconManager;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.$iconManager.setBlockList((List) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05291(Flow flow, IconManager iconManager, Continuation continuation) {
                super(2, continuation);
                this.$iconList = flow;
                this.$iconManager = iconManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05291(this.$iconList, this.$iconManager, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05291) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$iconList;
                    IconManager iconManager = this.$iconManager;
                    C05301 c05301 = new C05301();
                    c05301.$iconManager = iconManager;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c05301, this) == coroutine_suspended) {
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
        public AnonymousClass1(StatusBarIconController statusBarIconController, IconManager iconManager, Flow flow, Continuation continuation) {
            super(3, continuation);
            this.$iconController = statusBarIconController;
            this.$iconManager = iconManager;
            this.$iconList = flow;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$iconController, this.$iconManager, this.$iconList, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ((StatusBarIconControllerImpl) this.$iconController).addIconGroup(this.$iconManager);
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    C05291 c05291 = new C05291(this.$iconList, this.$iconManager, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05291, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ((StatusBarIconControllerImpl) this.$iconController).removeIconGroup(this.$iconManager);
                this = Unit.INSTANCE;
                return this;
            } catch (Throwable th) {
                ((StatusBarIconControllerImpl) this.$iconController).removeIconGroup(this.$iconManager);
                throw th;
            }
        }
    }

    public final void bind(View view, IconManager iconManager, Flow flow, StatusBarIconController statusBarIconController) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass1(statusBarIconController, iconManager, flow, null), 3);
    }
}
