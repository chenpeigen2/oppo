package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$areaTint$1$1;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.StatusBarOperatorNameViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.StatusBarTintColor;
import com.android.systemui.util.view.ViewUtilKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatusBarOperatorNameViewBinder {
    public static final StatusBarOperatorNameViewBinder INSTANCE = new StatusBarOperatorNameViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarOperatorNameViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Flow $areaTint;
        final /* synthetic */ View $operatorFrameView;
        final /* synthetic */ StatusBarOperatorNameViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarOperatorNameViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C05381 extends SuspendLambda implements Function2 {
            final /* synthetic */ Flow $areaTint;
            final /* synthetic */ View $operatorFrameView;
            final /* synthetic */ StatusBarOperatorNameViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarOperatorNameViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C05391 extends SuspendLambda implements Function2 {
                final /* synthetic */ TextView $operatorNameText;
                final /* synthetic */ StatusBarOperatorNameViewModel $viewModel;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarOperatorNameViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C05401 implements FlowCollector {
                    public /* synthetic */ TextView $operatorNameText;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C05401(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                this.$operatorNameText.setText((String) obj);
                                break;
                            default:
                                TextView textView = this.$operatorNameText;
                                textView.setTextColor(((HomeStatusBarViewModelImpl$areaTint$1$1) ((StatusBarTintColor) obj)).tint(ViewUtilKt.viewBoundsOnScreen(textView)));
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05391(StatusBarOperatorNameViewModel statusBarOperatorNameViewModel, TextView textView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = statusBarOperatorNameViewModel;
                    this.$operatorNameText = textView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05391(this.$viewModel, this.$operatorNameText, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow operatorName = this.$viewModel.getOperatorName();
                        TextView textView = this.$operatorNameText;
                        C05401 c05401 = new C05401(0);
                        c05401.$operatorNameText = textView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (operatorName.collect(c05401, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarOperatorNameViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ Flow $areaTint;
                final /* synthetic */ TextView $operatorNameText;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(Flow flow, TextView textView, Continuation continuation) {
                    super(2, continuation);
                    this.$areaTint = flow;
                    this.$operatorNameText = textView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$areaTint, this.$operatorNameText, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$areaTint;
                        TextView textView = this.$operatorNameText;
                        C05391.C05401 c05401 = new C05391.C05401(i2);
                        c05401.$operatorNameText = textView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c05401, this) == coroutine_suspended) {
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
            public C05381(View view, StatusBarOperatorNameViewModel statusBarOperatorNameViewModel, Flow flow, Continuation continuation) {
                super(2, continuation);
                this.$operatorFrameView = view;
                this.$viewModel = statusBarOperatorNameViewModel;
                this.$areaTint = flow;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C05381 c05381 = new C05381(this.$operatorFrameView, this.$viewModel, this.$areaTint, continuation);
                c05381.L$0 = obj;
                return c05381;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05381) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                TextView textView = (TextView) this.$operatorFrameView.requireViewById(R.id.operator_name);
                BuildersKt.launch$default(coroutineScope, null, null, new C05391(this.$viewModel, textView, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$areaTint, textView, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, StatusBarOperatorNameViewModel statusBarOperatorNameViewModel, Flow flow, Continuation continuation) {
            super(3, continuation);
            this.$operatorFrameView = view;
            this.$viewModel = statusBarOperatorNameViewModel;
            this.$areaTint = flow;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$operatorFrameView, this.$viewModel, this.$areaTint, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C05381 c05381 = new C05381(this.$operatorFrameView, this.$viewModel, this.$areaTint, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c05381, this) == coroutine_suspended) {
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

    public final void bind(View view, StatusBarOperatorNameViewModel statusBarOperatorNameViewModel, Flow flow) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass1(view, statusBarOperatorNameViewModel, flow, null), 3);
    }
}
