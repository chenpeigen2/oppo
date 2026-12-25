package com.android.systemui.deviceentry.ui.viewmodel;

import android.content.Context;
import android.view.MotionEvent;
import com.android.systemui.R;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.biometrics.UdfpsUtils;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryUdfpsAccessibilityOverlayViewModel extends UdfpsAccessibilityOverlayViewModel {
    private final Context applicationContext;
    private final String customizeLockscreenString;
    private final DeviceEntryForegroundViewModel deviceEntryFgIconViewModel;
    private final DeviceEntryIconViewModel deviceEntryIconViewModel;
    private final Flow isDeviceEntryIconFullyVisible;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.ui.viewmodel.DeviceEntryUdfpsAccessibilityOverlayViewModel$isVisibleWhenTouchExplorationEnabled$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (DeviceEntryForegroundViewModel.ForegroundIconViewModel) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DeviceEntryForegroundViewModel.ForegroundIconViewModel foregroundIconViewModel = (DeviceEntryForegroundViewModel.ForegroundIconViewModel) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(foregroundIconViewModel.getType() == DeviceEntryIconView.IconType.FINGERPRINT && !foregroundIconViewModel.getUseAodVariant() && z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public DeviceEntryUdfpsAccessibilityOverlayViewModel(Context context, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, UdfpsOverlayInteractor udfpsOverlayInteractor, UdfpsUtils udfpsUtils, AccessibilityInteractor accessibilityInteractor, DeviceEntryIconViewModel deviceEntryIconViewModel, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, Lazy lazy) {
        super(context, udfpsOverlayInteractor, deviceEntryUdfpsInteractor, udfpsUtils, accessibilityInteractor);
        this.applicationContext = context;
        this.deviceEntryIconViewModel = deviceEntryIconViewModel;
        this.deviceEntryFgIconViewModel = deviceEntryForegroundViewModel;
        this.customizeLockscreenString = context.getResources().getString(R.string.accessibility_desc_customize_lock_screen);
        Flow deviceEntryViewAlpha = deviceEntryIconViewModel.getDeviceEntryViewAlpha();
        DeviceEntryUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1 deviceEntryUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1 = new DeviceEntryUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1();
        deviceEntryUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = deviceEntryViewAlpha;
        VarHandle.storeStoreFence();
        this.isDeviceEntryIconFullyVisible = deviceEntryUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1;
    }

    public final String getCustomizeLockscreenString() {
        return this.customizeLockscreenString;
    }

    @Override // com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel
    public CharSequence getUdfpsDirectionalFeedbackOnHoverEnterOrMove(MotionEvent motionEvent, boolean z) {
        CharSequence udfpsDirectionalFeedbackOnHoverEnterOrMove = getUdfpsDirectionalFeedbackOnHoverEnterOrMove(motionEvent);
        if (udfpsDirectionalFeedbackOnHoverEnterOrMove == null || !z) {
            return udfpsDirectionalFeedbackOnHoverEnterOrMove;
        }
        return this.customizeLockscreenString + OplusKeyguardSimInputViewController.LINE_BREAKS + ((Object) udfpsDirectionalFeedbackOnHoverEnterOrMove);
    }

    @Override // com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel
    public Flow isVisibleWhenTouchExplorationEnabled() {
        return FlowKt.combine(this.deviceEntryFgIconViewModel.getViewModel(), this.isDeviceEntryIconFullyVisible, new AnonymousClass1(3, null));
    }
}
