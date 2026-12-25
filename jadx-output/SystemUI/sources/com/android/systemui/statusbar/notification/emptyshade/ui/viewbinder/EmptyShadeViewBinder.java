package com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EmptyShadeViewBinder {
    public static final EmptyShadeViewBinder INSTANCE = new EmptyShadeViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ StackScrollerDecorView $view;
        final /* synthetic */ EmptyShadeViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        final class C04612 extends SuspendLambda implements Function2 {
            final /* synthetic */ StackScrollerDecorView $view;
            final /* synthetic */ EmptyShadeViewModel $viewModel;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bind$2$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ StackScrollerDecorView $view;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            ((EmptyShadeView) this.$view).setText((String) obj);
                            break;
                        default:
                            ((EmptyShadeView) this.$view).setFooterVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04612(EmptyShadeViewModel emptyShadeViewModel, StackScrollerDecorView stackScrollerDecorView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = emptyShadeViewModel;
                this.$view = stackScrollerDecorView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04612(this.$viewModel, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04612) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow text = this.$viewModel.getText();
                    StackScrollerDecorView stackScrollerDecorView = this.$view;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.$view = stackScrollerDecorView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (text.collect(anonymousClass1, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bind$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ StackScrollerDecorView $view;
            final /* synthetic */ EmptyShadeViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(EmptyShadeViewModel emptyShadeViewModel, StackScrollerDecorView stackScrollerDecorView, Continuation continuation) {
                super(2, continuation);
                this.$view = stackScrollerDecorView;
                this.$viewModel = emptyShadeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$viewModel, this.$view, continuation);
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
                    EmptyShadeViewBinder emptyShadeViewBinder = EmptyShadeViewBinder.INSTANCE;
                    EmptyShadeView emptyShadeView = (EmptyShadeView) this.$view;
                    EmptyShadeViewModel emptyShadeViewModel = this.$viewModel;
                    this.label = 1;
                    emptyShadeViewBinder.getClass();
                    if (CoroutineScopeKt.coroutineScope(new EmptyShadeViewBinder$bindFooter$2(emptyShadeView, emptyShadeViewModel, null), this) == coroutine_suspended) {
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
        public AnonymousClass2(EmptyShadeViewModel emptyShadeViewModel, StackScrollerDecorView stackScrollerDecorView, Continuation continuation) {
            super(2, continuation);
            this.$view = stackScrollerDecorView;
            this.$viewModel = emptyShadeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$view, continuation);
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
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            StackScrollerDecorView stackScrollerDecorView = this.$view;
            if (!(stackScrollerDecorView instanceof EmptyShadeView)) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return null;
            }
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04612(this.$viewModel, stackScrollerDecorView, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$view, null), 7);
            this.$view.setOnClickListener(null);
            this.$view.setClickable(false);
            return Unit.INSTANCE;
        }
    }

    public final Object bind(StackScrollerDecorView stackScrollerDecorView, EmptyShadeViewModel emptyShadeViewModel, NotificationActivityStarter notificationActivityStarter, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(emptyShadeViewModel, stackScrollerDecorView, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
