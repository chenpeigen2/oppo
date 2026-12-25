package com.oplus.systemui.qs.detail.binder;

import android.R;
import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.coui.appcompat.button.COUIButton;
import com.oplus.systemui.qs.detail.data.QSDetailRepository;
import com.oplus.systemui.qs.detail.viewmodel.QSDetailFooterViewModel;
import com.oplusos.systemui.common.util.LogUtil;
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
import kotlinx.coroutines.DisposableHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSDetailFooterBinder {
    private static final String TAG = "QSDetailFooterBinder";
    public static final QSDetailFooterBinder INSTANCE = new QSDetailFooterBinder();
    private static final DisposableHandle stubDisposableHandle = QSDetailFooterBinder$stubDisposableHandle$1.INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.binder.QSDetailFooterBinder$bind$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ DetailAdapter $adapter;
        final /* synthetic */ View $detailContainer;
        final /* synthetic */ QSDetailRepository $detailRepository;
        final /* synthetic */ QSDetailFooterViewModel.Factory $viewModelFactory;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.qs.detail.binder.QSDetailFooterBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        final class C08341 extends SuspendLambda implements Function2 {
            final /* synthetic */ DetailAdapter $adapter;
            final /* synthetic */ View $detailContainer;
            final /* synthetic */ QSDetailRepository $detailRepository;
            final /* synthetic */ QSDetailFooterViewModel.Factory $viewModelFactory;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.qs.detail.binder.QSDetailFooterBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C08351 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $detailContainer;
                final /* synthetic */ QSDetailFooterViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C08351(View view, QSDetailFooterViewModel qSDetailFooterViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$detailContainer = view;
                    this.$viewModel = qSDetailFooterViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C08351(this.$detailContainer, this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C08351) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
                    Unit unit;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        QSDetailFooterBinder qSDetailFooterBinder = QSDetailFooterBinder.INSTANCE;
                        View view = this.$detailContainer;
                        QSDetailFooterViewModel qSDetailFooterViewModel = this.$viewModel;
                        this.label = 1;
                        qSDetailFooterBinder.getClass();
                        COUIButton cOUIButton = (COUIButton) view.findViewById(R.id.button2);
                        if (cOUIButton == null) {
                            LogUtil.i$default(LogUtil.TAG_QS, QSDetailFooterBinder.TAG, "collectSettingsBtnState: settingsButton is null!", null, 8);
                            unit = Unit.INSTANCE;
                        } else {
                            cOUIButton.setUseMaterialEffectAttr(COUIButton.MaterialEffectState.FORCE_DISABLE);
                            QSDetailFooterBinder$collectSettingsBtnState$2 qSDetailFooterBinder$collectSettingsBtnState$2 = new QSDetailFooterBinder$collectSettingsBtnState$2();
                            qSDetailFooterBinder$collectSettingsBtnState$2.$viewModel = qSDetailFooterViewModel;
                            qSDetailFooterBinder$collectSettingsBtnState$2.$detailContainer = view;
                            VarHandle.storeStoreFence();
                            cOUIButton.setOnClickListener(qSDetailFooterBinder$collectSettingsBtnState$2);
                            qSDetailFooterViewModel.setDetailSettingsButton(cOUIButton);
                            unit = Unit.INSTANCE;
                        }
                        if (unit == coroutine_suspended) {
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
            public C08341(QSDetailFooterViewModel.Factory factory, DetailAdapter detailAdapter, QSDetailRepository qSDetailRepository, View view, Continuation continuation) {
                super(2, continuation);
                this.$viewModelFactory = factory;
                this.$adapter = detailAdapter;
                this.$detailRepository = qSDetailRepository;
                this.$detailContainer = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C08341 c08341 = new C08341(this.$viewModelFactory, this.$adapter, this.$detailRepository, this.$detailContainer, continuation);
                c08341.L$0 = obj;
                return c08341;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C08341) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                BuildersKt.launch$default(coroutineScope, null, null, new C08351(this.$detailContainer, this.$viewModelFactory.create(this.$adapter, this.$detailRepository), null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QSDetailFooterViewModel.Factory factory, DetailAdapter detailAdapter, QSDetailRepository qSDetailRepository, View view, Continuation continuation) {
            super(3, continuation);
            this.$viewModelFactory = factory;
            this.$adapter = detailAdapter;
            this.$detailRepository = qSDetailRepository;
            this.$detailContainer = view;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModelFactory, this.$adapter, this.$detailRepository, this.$detailContainer, (Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.CREATED;
                C08341 c08341 = new C08341(this.$viewModelFactory, this.$adapter, this.$detailRepository, this.$detailContainer, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c08341, this) == coroutine_suspended) {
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

    public final DisposableHandle bind(View view, DetailAdapter detailAdapter, QSDetailRepository qSDetailRepository, QSDetailFooterViewModel.Factory factory) {
        DisposableHandle disposableHandleRepeatWhenAttached$default;
        View viewFindViewById = view.findViewById(com.android.systemui.R.id.detail_footer);
        View viewFindViewById2 = view.findViewById(com.android.systemui.R.id.detail_container);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ChildHelper$$ExternalSyntheticOutline0.m(viewFindViewById, "bind: detailFooter="), null, 8);
        return (viewFindViewById == null || (disposableHandleRepeatWhenAttached$default = RepeatWhenAttachedKt.repeatWhenAttached$default(viewFindViewById, null, new AnonymousClass1(factory, detailAdapter, qSDetailRepository, viewFindViewById2, null), 3)) == null) ? stubDisposableHandle : disposableHandleRepeatWhenAttached$default;
    }
}
