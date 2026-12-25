package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardSmartspaceInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardSmartspaceViewModel {
    public static final Companion Companion = new Companion();
    private final StateFlow bcSmartspaceVisibility;
    private final StateFlow isDateVisible;
    private final StateFlow isDozing;
    private final StateFlow isFullWidthShade;
    public final boolean isSmartspaceEnabled;
    private final Flow isWeatherEnabled;
    private final StateFlow isWeatherVisible;
    private final StateFlow shadeMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final int getDateWeatherEndMargin(Context context) throws Resources.NotFoundException {
            return context.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal) + context.getResources().getDimensionPixelSize(R.dimen.below_clock_padding_end);
        }

        public final int getDateWeatherStartMargin(Context context) throws Resources.NotFoundException {
            return context.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal) + context.getResources().getDimensionPixelSize(R.dimen.below_clock_padding_start);
        }

        public final int getSmartspaceHorizontalMargin(Context context) throws Resources.NotFoundException {
            return context.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal) + context.getResources().getDimensionPixelSize(R.dimen.smartspace_padding_horizontal);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel$isDateVisible$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((z && z2) ? false : true);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel$isWeatherVisible$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C14231 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        public C14231(Continuation continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            C14231 c14231 = KeyguardSmartspaceViewModel.this.new C14231((Continuation) obj4);
            c14231.Z$0 = zBooleanValue;
            c14231.Z$1 = zBooleanValue2;
            c14231.Z$2 = zBooleanValue3;
            return c14231.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            KeyguardSmartspaceViewModel.this.getClass();
            return Boxing.boxBoolean(!(z2 && z3) && z);
        }
    }

    public KeyguardSmartspaceViewModel(CoroutineScope coroutineScope, LockscreenSmartspaceController lockscreenSmartspaceController, KeyguardClockViewModel keyguardClockViewModel, KeyguardSmartspaceInteractor keyguardSmartspaceInteractor, ShadeModeInteractor shadeModeInteractor, KeyguardInteractor keyguardInteractor) {
        this.isSmartspaceEnabled = lockscreenSmartspaceController.isEnabled;
        StateFlow stateFlowIsWeatherEnabled = keyguardSmartspaceInteractor.isWeatherEnabled();
        this.isWeatherEnabled = stateFlowIsWeatherEnabled;
        Flow flowCombine = FlowKt.combine(keyguardClockViewModel.getHasCustomWeatherDataDisplay(), keyguardClockViewModel.isLargeClockVisible(), new AnonymousClass1(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.isDateVisible = FlowKt.stateIn(flowCombine, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf((((Boolean) keyguardClockViewModel.getHasCustomWeatherDataDisplay().getValue()).booleanValue() && ((Boolean) keyguardClockViewModel.isLargeClockVisible().getValue()).booleanValue()) ? false : true));
        this.isWeatherVisible = FlowKt.stateIn(FlowKt.combine(stateFlowIsWeatherEnabled, keyguardClockViewModel.getHasCustomWeatherDataDisplay(), keyguardClockViewModel.isLargeClockVisible(), new C14231(null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(!(((Boolean) keyguardClockViewModel.getHasCustomWeatherDataDisplay().getValue()).booleanValue() && ((Boolean) keyguardClockViewModel.isLargeClockVisible().getValue()).booleanValue()) && ((Boolean) keyguardSmartspaceInteractor.isWeatherEnabled().getValue()).booleanValue()));
        this.isDozing = keyguardInteractor.isDozing();
        this.bcSmartspaceVisibility = keyguardSmartspaceInteractor.getBcSmartspaceVisibility();
        this.shadeMode = shadeModeInteractor.getShadeMode();
        this.isFullWidthShade = shadeModeInteractor.isFullWidthShade();
    }

    public final StateFlow getBcSmartspaceVisibility() {
        return this.bcSmartspaceVisibility;
    }

    public final StateFlow getShadeMode() {
        return this.shadeMode;
    }

    public final StateFlow isDateVisible() {
        return this.isDateVisible;
    }

    public final StateFlow isDozing() {
        return this.isDozing;
    }

    public final StateFlow isFullWidthShade() {
        return this.isFullWidthShade;
    }

    public final Flow isWeatherEnabled() {
        return this.isWeatherEnabled;
    }

    public final StateFlow isWeatherVisible() {
        return this.isWeatherVisible;
    }
}
