package com.android.systemui.keyguard.ui.binder;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.slice.Slice;
import androidx.slice.SliceConvert;
import androidx.slice.SliceViewManagerWrapper;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardSliceView;
import com.android.keyguard.KeyguardSliceViewController;
import com.android.keyguard.KeyguardSliceViewController$$ExternalSyntheticLambda0;
import com.android.systemui.keyguard.KeyguardSliceProvider;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardSliceViewBinder {
    public static final KeyguardSliceViewBinder INSTANCE = new KeyguardSliceViewBinder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder$bind$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
        final /* synthetic */ KeyguardInteractor $keyguardInteractor;
        final /* synthetic */ KeyguardSliceViewController $keyguardSliceViewController;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        final class C02921 extends SuspendLambda implements Function2 {
            final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
            final /* synthetic */ KeyguardInteractor $keyguardInteractor;
            final /* synthetic */ KeyguardSliceViewController $keyguardSliceViewController;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C02931 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardInteractor $keyguardInteractor;
                final /* synthetic */ KeyguardSliceViewController $keyguardSliceViewController;
                int label;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C02941 implements FlowCollector {
                    public /* synthetic */ KeyguardSliceViewController $keyguardSliceViewController;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C02941(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((Number) obj).longValue();
                                KeyguardSliceViewController keyguardSliceViewController = this.$keyguardSliceViewController;
                                KeyguardSliceViewController.AnonymousClass2 anonymousClass2 = keyguardSliceViewController.mObserver;
                                Trace.beginSection("KeyguardSliceViewController#refresh");
                                Uri uri = keyguardSliceViewController.mKeyguardSliceUri;
                                Slice sliceWrap = null;
                                if (uri == null) {
                                    Log.w("KeyguardSliceViewCtrl", "mKeyguardSliceUri is null");
                                    anonymousClass2.onChanged(null);
                                } else {
                                    try {
                                        if (KeyguardSliceProvider.KEYGUARD_SLICE_URI.equals(uri.toString())) {
                                            KeyguardSliceProvider attachedInstance = KeyguardSliceProvider.getAttachedInstance();
                                            if (attachedInstance != null) {
                                                Handler handler = keyguardSliceViewController.mBgHandler;
                                                KeyguardSliceViewController$$ExternalSyntheticLambda0 keyguardSliceViewController$$ExternalSyntheticLambda0 = new KeyguardSliceViewController$$ExternalSyntheticLambda0(0);
                                                keyguardSliceViewController$$ExternalSyntheticLambda0.f$0 = keyguardSliceViewController;
                                                keyguardSliceViewController$$ExternalSyntheticLambda0.f$1 = attachedInstance;
                                                VarHandle.storeStoreFence();
                                                handler.post(keyguardSliceViewController$$ExternalSyntheticLambda0);
                                                Trace.endSection();
                                            } else {
                                                Log.w("KeyguardSliceViewCtrl", "Keyguard slice not bound yet?");
                                            }
                                        } else {
                                            SliceViewManagerWrapper sliceViewManagerWrapper = SliceViewManagerWrapper.getInstance(((KeyguardSliceView) keyguardSliceViewController.mView).getContext());
                                            Uri uri2 = keyguardSliceViewController.mKeyguardSliceUri;
                                            if (!sliceViewManagerWrapper.isAuthoritySuspended(uri2.getAuthority())) {
                                                sliceWrap = SliceConvert.wrap(sliceViewManagerWrapper.mManager.bindSlice(uri2, sliceViewManagerWrapper.mSpecs), sliceViewManagerWrapper.mContext);
                                            }
                                        }
                                        anonymousClass2.onChanged(sliceWrap);
                                        Trace.endSection();
                                    } finally {
                                        Trace.endSection();
                                    }
                                }
                                return Unit.INSTANCE;
                            default:
                                BurnInModel burnInModel = (BurnInModel) obj;
                                KeyguardSliceViewController keyguardSliceViewController2 = this.$keyguardSliceViewController;
                                int translationX = burnInModel.getTranslationX();
                                int translationY = burnInModel.getTranslationY();
                                ((KeyguardSliceView) keyguardSliceViewController2.mView).setTranslationX(translationX);
                                ((KeyguardSliceView) keyguardSliceViewController2.mView).setTranslationY(translationY);
                                return Unit.INSTANCE;
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02931(KeyguardInteractor keyguardInteractor, KeyguardSliceViewController keyguardSliceViewController, Continuation continuation) {
                    super(2, continuation);
                    this.$keyguardInteractor = keyguardInteractor;
                    this.$keyguardSliceViewController = keyguardSliceViewController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02931(this.$keyguardInteractor, this.$keyguardSliceViewController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02931) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow dozeTimeTick = this.$keyguardInteractor.getDozeTimeTick();
                        KeyguardSliceViewController keyguardSliceViewController = this.$keyguardSliceViewController;
                        C02941 c02941 = new C02941(0);
                        c02941.$keyguardSliceViewController = keyguardSliceViewController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (dozeTimeTick.collect(c02941, this) == coroutine_suspended) {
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
            /* renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder$bind$1$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
                final /* synthetic */ KeyguardSliceViewController $keyguardSliceViewController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(AodBurnInViewModel aodBurnInViewModel, KeyguardSliceViewController keyguardSliceViewController, Continuation continuation) {
                    super(2, continuation);
                    this.$aodBurnInViewModel = aodBurnInViewModel;
                    this.$keyguardSliceViewController = keyguardSliceViewController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$aodBurnInViewModel, this.$keyguardSliceViewController, continuation);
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
                        StateFlow movement = this.$aodBurnInViewModel.getMovement();
                        KeyguardSliceViewController keyguardSliceViewController = this.$keyguardSliceViewController;
                        C02931.C02941 c02941 = new C02931.C02941(i2);
                        c02941.$keyguardSliceViewController = keyguardSliceViewController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (movement.collect(c02941, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02921(KeyguardInteractor keyguardInteractor, KeyguardSliceViewController keyguardSliceViewController, AodBurnInViewModel aodBurnInViewModel, Continuation continuation) {
                super(2, continuation);
                this.$keyguardInteractor = keyguardInteractor;
                this.$keyguardSliceViewController = keyguardSliceViewController;
                this.$aodBurnInViewModel = aodBurnInViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02921 c02921 = new C02921(this.$keyguardInteractor, this.$keyguardSliceViewController, this.$aodBurnInViewModel, continuation);
                c02921.L$0 = obj;
                return c02921;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02921) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02931(this.$keyguardInteractor, this.$keyguardSliceViewController, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$aodBurnInViewModel, this.$keyguardSliceViewController, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardInteractor keyguardInteractor, KeyguardSliceViewController keyguardSliceViewController, AodBurnInViewModel aodBurnInViewModel, Continuation continuation) {
            super(3, continuation);
            this.$keyguardInteractor = keyguardInteractor;
            this.$keyguardSliceViewController = keyguardSliceViewController;
            this.$aodBurnInViewModel = aodBurnInViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$keyguardInteractor, this.$keyguardSliceViewController, this.$aodBurnInViewModel, (Continuation) obj3);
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
                C02921 c02921 = new C02921(this.$keyguardInteractor, this.$keyguardSliceViewController, this.$aodBurnInViewModel, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02921, this) == coroutine_suspended) {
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

    @SuppressLint({"ClickableViewAccessibility"})
    public static final DisposableHandle bind(ViewGroup viewGroup, KeyguardInteractor keyguardInteractor, KeyguardSliceViewController keyguardSliceViewController, AodBurnInViewModel aodBurnInViewModel) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass1(keyguardInteractor, keyguardSliceViewController, aodBurnInViewModel, null), 3);
    }
}
