package com.android.systemui.flashlight.ui.viewmodel;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.flashlight.domain.interactor.FlashlightInteractor;
import com.android.systemui.flashlight.shared.logger.FlashlightLogger;
import com.android.systemui.flashlight.shared.logger.FlashlightUiEvent;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashlightSliderViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(FlashlightSliderViewModel.class, "currentFlashlightLevel", "getCurrentFlashlightLevel()Lcom/android/systemui/flashlight/shared/model/FlashlightModel$Available$Level;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, FlashlightSliderViewModel.class, "isFlashlightAdjustable", "isFlashlightAdjustable()Z", 0)};
    public static final Companion Companion = new Companion();
    private final ReadOnlyProperty currentFlashlightLevel$delegate;
    private final FlashlightInteractor flashlightInteractor;
    private final SliderHapticsViewModel.Factory hapticsViewModelFactory;
    private final ImageLoader imageLoader;
    private final ReadOnlyProperty isFlashlightAdjustable$delegate;
    private final FlashlightLogger logger;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        FlashlightSliderViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel$loadImage$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlashlightSliderViewModel.this.loadImage(0, null, this);
        }
    }

    public FlashlightSliderViewModel(SliderHapticsViewModel.Factory factory, FlashlightInteractor flashlightInteractor, FlashlightLogger flashlightLogger, UiEventLogger uiEventLogger, ImageLoader imageLoader) {
        super(3, null, false);
        this.hapticsViewModelFactory = factory;
        this.flashlightInteractor = flashlightInteractor;
        this.logger = flashlightLogger;
        this.uiEventLogger = uiEventLogger;
        this.imageLoader = imageLoader;
        Flow flowFilterIsInstance = FlowKt.filterIsInstance(flashlightInteractor.getState(), Reflection.getOrCreateKotlinClass(FlashlightModel.Available.Level.class));
        Object value = flashlightInteractor.getState().getValue();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(flowFilterIsInstance, (Flow) (value instanceof FlashlightModel.Available.Level ? (FlashlightModel.Available.Level) value : null));
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.currentFlashlightLevel$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        StateFlow state = flashlightInteractor.getState();
        FlashlightSliderViewModel$special$$inlined$map$1 flashlightSliderViewModel$special$$inlined$map$1 = new FlashlightSliderViewModel$special$$inlined$map$1();
        flashlightSliderViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = state;
        VarHandle.storeStoreFence();
        this.isFlashlightAdjustable$delegate = hydratedStateOf((Flow) flashlightSliderViewModel$special$$inlined$map$1, (FlashlightSliderViewModel$special$$inlined$map$1) Boolean.valueOf(flashlightInteractor.getState().getValue() instanceof FlashlightModel.Available.Level)).provideDelegate(this, kPropertyArr[1]);
    }

    public final FlashlightModel.Available.Level getCurrentFlashlightLevel() {
        return (FlashlightModel.Available.Level) this.currentFlashlightLevel$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final SliderHapticsViewModel.Factory getHapticsViewModelFactory() {
        return this.hapticsViewModelFactory;
    }

    public final boolean isFlashlightAdjustable() {
        return ((Boolean) this.isFlashlightAdjustable$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadImage(int r6, android.content.Context r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel$loadImage$1 r0 = (com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel$loadImage$1 r0 = new com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel$loadImage$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L30
            int r6 = r0.I$0
            java.lang.Object r5 = r0.L$0
            android.content.Context r5 = (android.content.Context) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L50
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.graphics.ImageLoader r5 = r5.imageLoader
            android.graphics.drawable.Icon r8 = android.graphics.drawable.Icon.createWithResource(r7, r6)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r2
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r8 = com.android.systemui.graphics.ImageLoader.loadDrawable$default(r5, r8, r7, r0)
            if (r8 != r1) goto L50
            return r1
        L50:
            r8.getClass()
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            r6 = 4
            com.android.systemui.common.shared.model.Icon$Loaded r5 = com.android.systemui.common.shared.model.IconKt.asIcon$default(r8, r3, r5, r3, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel.loadImage(int, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setFlashlightLevel(int i) {
        setFlashlightLevel$1(i, false);
    }

    public final void setFlashlightLevel$1(int i, boolean z) {
        if (!isFlashlightAdjustable()) {
            this.logger.w("FlashlightSliderViewModel attempted to set level to " + i + " when state was not adjustable");
            return;
        }
        this.uiEventLogger.logWithPosition(FlashlightUiEvent.FLASHLIGHT_SLIDER_SET_LEVEL, 0, (String) null, i);
        FlashlightInteractor flashlightInteractor = this.flashlightInteractor;
        if (i == 0) {
            flashlightInteractor.setEnabled(false);
            return;
        }
        try {
            if (z) {
                flashlightInteractor.setTemporaryLevel(i);
            } else {
                flashlightInteractor.setLevel(i);
            }
        } catch (IllegalArgumentException e) {
            this.logger.w("FlashlightSliderViewModel#setFlashlightLevel: " + e);
        }
    }

    public final void setFlashlightLevelTemporary(int i) {
        setFlashlightLevel$1(i, true);
    }
}
