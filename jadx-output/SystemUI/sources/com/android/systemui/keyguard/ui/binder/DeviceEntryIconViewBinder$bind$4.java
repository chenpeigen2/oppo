package com.android.systemui.keyguard.ui.binder;

import android.content.res.ColorStateList;
import android.util.Log;
import android.util.StateSet;
import android.widget.ImageView;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
import java.lang.invoke.VarHandle;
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
/* loaded from: classes6.dex */
final class DeviceEntryIconViewBinder$bind$4 extends SuspendLambda implements Function3 {
    final /* synthetic */ ImageView $fgIconView;
    final /* synthetic */ DeviceEntryForegroundViewModel $fgViewModel;
    final /* synthetic */ Color $overrideColor;
    final /* synthetic */ DeviceEntryIconView $view;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$4$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ImageView $fgIconView;
        final /* synthetic */ DeviceEntryForegroundViewModel $fgViewModel;
        final /* synthetic */ Color $overrideColor;
        final /* synthetic */ DeviceEntryIconView $view;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$4$1$1, reason: invalid class name and collision with other inner class name */
        final class C02481 extends SuspendLambda implements Function2 {
            final /* synthetic */ ImageView $fgIconView;
            final /* synthetic */ DeviceEntryForegroundViewModel $fgViewModel;
            final /* synthetic */ Color $overrideColor;
            final /* synthetic */ DeviceEntryIconView $view;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$4$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C02491 implements FlowCollector {
                public /* synthetic */ ImageView $fgIconView;
                public /* synthetic */ Color $overrideColor;
                public /* synthetic */ DeviceEntryIconView $view;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    DeviceEntryForegroundViewModel.ForegroundIconViewModel foregroundIconViewModel = (DeviceEntryForegroundViewModel.ForegroundIconViewModel) obj;
                    Log.d("DeviceEntryIconViewBinder", "Updating device entry icon image state " + foregroundIconViewModel);
                    if (foregroundIconViewModel.getType().getContentDescriptionResId() != -1) {
                        ImageView imageView = this.$fgIconView;
                        imageView.setContentDescription(imageView.getResources().getString(foregroundIconViewModel.getType().getContentDescriptionResId()));
                    }
                    ImageView imageView2 = this.$fgIconView;
                    Color color = this.$overrideColor;
                    imageView2.setImageTintList(ColorStateList.valueOf(color != null ? ColorKt.m3041toArgb8_81llA(color.value) : foregroundIconViewModel.getTint()));
                    this.$fgIconView.setPadding(foregroundIconViewModel.getPadding(), foregroundIconViewModel.getPadding(), foregroundIconViewModel.getPadding(), foregroundIconViewModel.getPadding());
                    this.$fgIconView.setImageState(this.$view.getIconState(foregroundIconViewModel.getType(), foregroundIconViewModel.getUseAodVariant()), false);
                    this.$fgIconView.invalidate();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02481(ImageView imageView, Color color, DeviceEntryIconView deviceEntryIconView, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, Continuation continuation) {
                super(2, continuation);
                this.$fgViewModel = deviceEntryForegroundViewModel;
                this.$fgIconView = imageView;
                this.$overrideColor = color;
                this.$view = deviceEntryIconView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02481(this.$fgIconView, this.$overrideColor, this.$view, this.$fgViewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02481) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow viewModel = this.$fgViewModel.getViewModel();
                    ImageView imageView = this.$fgIconView;
                    Color color = this.$overrideColor;
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    C02491 c02491 = new C02491();
                    c02491.$fgIconView = imageView;
                    c02491.$overrideColor = color;
                    c02491.$view = deviceEntryIconView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (viewModel.collect(c02491, this) == coroutine_suspended) {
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
        public AnonymousClass1(ImageView imageView, Color color, DeviceEntryIconView deviceEntryIconView, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, Continuation continuation) {
            super(2, continuation);
            this.$fgIconView = imageView;
            this.$fgViewModel = deviceEntryForegroundViewModel;
            this.$overrideColor = color;
            this.$view = deviceEntryIconView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$fgIconView, this.$overrideColor, this.$view, this.$fgViewModel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            Log.d("DeviceEntryIconViewBinder", "Initializing device entry fgIconView");
            this.$fgIconView.setImageState(StateSet.NOTHING, false);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#fpIconView.viewModel", null, null, new C02481(this.$fgIconView, this.$overrideColor, this.$view, this.$fgViewModel, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryIconViewBinder$bind$4(ImageView imageView, Color color, DeviceEntryIconView deviceEntryIconView, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, Continuation continuation) {
        super(3, continuation);
        this.$fgIconView = imageView;
        this.$fgViewModel = deviceEntryForegroundViewModel;
        this.$overrideColor = color;
        this.$view = deviceEntryIconView;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ImageView imageView = this.$fgIconView;
        DeviceEntryForegroundViewModel deviceEntryForegroundViewModel = this.$fgViewModel;
        DeviceEntryIconViewBinder$bind$4 deviceEntryIconViewBinder$bind$4 = new DeviceEntryIconViewBinder$bind$4(imageView, this.$overrideColor, this.$view, deviceEntryForegroundViewModel, (Continuation) obj3);
        deviceEntryIconViewBinder$bind$4.L$0 = (LifecycleOwner) obj;
        return deviceEntryIconViewBinder$bind$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$fgIconView, this.$overrideColor, this.$view, this.$fgViewModel, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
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
