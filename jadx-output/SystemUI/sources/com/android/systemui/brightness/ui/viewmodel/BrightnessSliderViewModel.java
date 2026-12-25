package com.android.systemui.brightness.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import com.android.systemui.brightness.domain.interactor.BrightnessPolicyEnforcementInteractor;
import com.android.systemui.brightness.domain.interactor.ScreenBrightnessInteractor;
import com.android.systemui.brightness.domain.model.GammaBrightness;
import com.android.systemui.brightness.ui.viewmodel.Drag;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.common.shared.model.IconKt;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.settings.brightness.ui.BrightnessWarningToast;
import com.android.systemui.util.policy.PolicyRestriction;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BrightnessSliderViewModel extends HydratedActivatable {
    private final Lazy brightnessMirrorShowingInteractorLazy;
    private final StateFlow brightnessOverriddenByWindow;
    private final BrightnessPolicyEnforcementInteractor brightnessPolicyEnforcementInteractor;
    private final BrightnessWarningToast brightnessWarningToast;
    private final ReadOnlyProperty currentBrightness$delegate;
    private final FalsingInteractor falsingInteractor;
    private final SliderHapticsViewModel.Factory hapticsViewModelFactory;
    private final ImageLoader imageLoader;
    public final int maxBrightness;
    public final int minBrightness;
    private final Flow policyRestriction;
    private final ScreenBrightnessInteractor screenBrightnessInteractor;
    private final ReadOnlyProperty showMirror$delegate;
    public final boolean supportsMirroring;
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(BrightnessSliderViewModel.class, "currentBrightness", "getCurrentBrightness-EFqf-m4()I", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, BrightnessSliderViewModel.class, "showMirror", "getShowMirror()Z", 0)};
    public static final Companion Companion = new Companion();
    public static final int initialValue = -1;
    private static final BrightnessIcons icons = new BrightnessIcons(R.drawable.ic_brightness_low, R.drawable.ic_brightness_medium, R.drawable.ic_brightness_full);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getInitialValue-EFqf-m4, reason: not valid java name */
        public final int m5557getInitialValueEFqfm4() {
            return BrightnessSliderViewModel.initialValue;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        BrightnessSliderViewModel create(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel$loadImage$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $resId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, int i, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$resId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BrightnessSliderViewModel.this.new AnonymousClass2(this.$context, this.$resId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ImageLoader imageLoader = BrightnessSliderViewModel.this.imageLoader;
                Icon iconCreateWithResource = Icon.createWithResource(this.$context, this.$resId);
                Context context = this.$context;
                this.label = 1;
                obj = imageLoader.loadDrawable(iconCreateWithResource, context, 200, 200, 0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Drawable drawable = (Drawable) obj;
            if (drawable != null) {
                return IconKt.asIcon$default(drawable, null, Boxing.boxInt(this.$resId), null, 4);
            }
            return null;
        }
    }

    public BrightnessSliderViewModel(ScreenBrightnessInteractor screenBrightnessInteractor, BrightnessPolicyEnforcementInteractor brightnessPolicyEnforcementInteractor, SliderHapticsViewModel.Factory factory, Lazy lazy, FalsingInteractor falsingInteractor, boolean z, BrightnessWarningToast brightnessWarningToast, ImageLoader imageLoader) {
        super(3, null, false);
        this.screenBrightnessInteractor = screenBrightnessInteractor;
        this.brightnessPolicyEnforcementInteractor = brightnessPolicyEnforcementInteractor;
        this.hapticsViewModelFactory = factory;
        this.brightnessMirrorShowingInteractorLazy = lazy;
        this.falsingInteractor = falsingInteractor;
        this.supportsMirroring = z;
        this.brightnessWarningToast = brightnessWarningToast;
        this.imageLoader = imageLoader;
        if (z) {
            lazy.get();
        }
        Flow gammaBrightness = screenBrightnessInteractor.getGammaBrightness();
        GammaBrightness gammaBrightness2 = new GammaBrightness();
        gammaBrightness2.value = initialValue;
        VarHandle.storeStoreFence();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(gammaBrightness, (Flow) gammaBrightness2);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.currentBrightness$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.maxBrightness = screenBrightnessInteractor.mo5531getMaxGammaBrightnessEFqfm4();
        this.minBrightness = screenBrightnessInteractor.mo5532getMinGammaBrightnessEFqfm4();
        this.policyRestriction = brightnessPolicyEnforcementInteractor.getBrightnessPolicyRestriction();
        this.brightnessOverriddenByWindow = screenBrightnessInteractor.getBrightnessOverriddenByWindow();
        this.showMirror$delegate = hydratedStateOf(z ? ((BrightnessMirrorShowingInteractor) lazy.get()).isShowing() : StateFlowKt.MutableStateFlow(Boolean.FALSE)).provideDelegate(this, kPropertyArr[1]);
    }

    public final void emitBrightnessTouchForFalsing() {
        this.falsingInteractor.isFalseTouch(10);
    }

    public final StateFlow getBrightnessOverriddenByWindow() {
        return this.brightnessOverriddenByWindow;
    }

    /* renamed from: getCurrentBrightness-EFqf-m4, reason: not valid java name */
    public final int m5554getCurrentBrightnessEFqfm4() {
        return ((GammaBrightness) this.currentBrightness$delegate.getValue(this, $$delegatedProperties[0])).value;
    }

    public final SliderHapticsViewModel.Factory getHapticsViewModelFactory() {
        return this.hapticsViewModelFactory;
    }

    /* renamed from: getMaxBrightness-EFqf-m4, reason: not valid java name */
    public final int m5555getMaxBrightnessEFqfm4() {
        return this.maxBrightness;
    }

    /* renamed from: getMinBrightness-EFqf-m4, reason: not valid java name */
    public final int m5556getMinBrightnessEFqfm4() {
        return this.minBrightness;
    }

    public final Flow getPolicyRestriction() {
        return this.policyRestriction;
    }

    public final boolean getShowMirror() {
        return ((Boolean) this.showMirror$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final boolean getSupportsMirroring() {
        return this.supportsMirroring;
    }

    public final Object loadImage(int i, Context context, Continuation continuation) {
        return TimeoutKt.withTimeoutOrNull(500L, new AnonymousClass2(context, i, null), continuation);
    }

    public final Object onDrag(Drag drag, Continuation continuation) {
        if (drag instanceof Drag.Dragging) {
            Object objMo5534setTemporaryBrightnessmbjqfMo = this.screenBrightnessInteractor.mo5534setTemporaryBrightnessmbjqfMo(((Drag.Dragging) drag).brightness, continuation);
            return objMo5534setTemporaryBrightnessmbjqfMo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo5534setTemporaryBrightnessmbjqfMo : Unit.INSTANCE;
        }
        if (drag instanceof Drag.Stopped) {
            Object objMo5533setBrightnessmbjqfMo = this.screenBrightnessInteractor.mo5533setBrightnessmbjqfMo(((Drag.Stopped) drag).brightness, continuation);
            return objMo5533setBrightnessmbjqfMo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo5533setBrightnessmbjqfMo : Unit.INSTANCE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final void setIsDragging(boolean z) {
        if (this.supportsMirroring) {
            ((BrightnessMirrorShowingInteractor) this.brightnessMirrorShowingInteractorLazy.get()).setMirrorShowing(z);
        }
    }

    public final void showPolicyRestrictionDialog(PolicyRestriction.Restricted restricted) {
        this.brightnessPolicyEnforcementInteractor.startAdminSupportDetailsDialog(restricted);
    }

    public final void showToast(Context context, int i) {
        if (this.brightnessWarningToast.isToastActive()) {
            return;
        }
        this.brightnessWarningToast.show(context, i);
    }
}
