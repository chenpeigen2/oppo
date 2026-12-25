package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.runtime.State;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.ui.PromptIconState;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.shared.model.DisplayRotation;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import com.android.systemui.shared.customization.data.SensorLocation;
import com.oplus.keyguard.utils.KeyguardUtils;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricAuthIconViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final Companion Companion;
    public static final String TAG = "BiometricAuthIconViewModel";
    private final Flow activeBiometricAuthType;
    private final Context applicationContext;
    private final List<Integer> assetsReusedAcrossRotations;
    private final Flow contentDescription;
    private final Flow contentDescriptionId;
    private final DisplayStateInteractor displayStateInteractor;
    public final int faceIconHeight;
    public final int faceIconWidth;
    public final int fingerprintIconHeight;
    public final int fingerprintIconWidth;
    private final Flow hasSfps;
    private final Flow hasUdfps;
    private final State hasUdfpsState$delegate;
    private final State hydratedIconState$delegate;
    private final Flow iconAsset;
    private final Flow iconSize;
    private final State iconSizeState$delegate;
    private final Flow iconState;
    private final Flow iconViewRotation;
    private final Flow isAuthenticated;
    private final Flow isAuthenticating;
    private final Flow isPendingConfirmation;
    private final State isPendingConfirmationState$delegate;
    private final MutableStateFlow previousIconWasError;
    private final PromptViewModel promptViewModel;
    private final SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceViewModel;
    private final Flow shouldAnimateIconView;
    private final Flow shouldLoopIconView;
    private final Flow showingError;
    private final State showingErrorState$delegate;
    private final ReadOnlyProperty udfpsLocationState$delegate;
    private final StateFlow udfpsOverlayParams;
    private final Flow udfpsSensorBounds;
    private final Flow udfpsSensorHeight;
    private final Flow udfpsSensorWidth;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BiometricAuthModalities {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BiometricAuthModalities[] $VALUES;
        public static final BiometricAuthModalities Face;
        public static final BiometricAuthModalities NonSfps;
        public static final BiometricAuthModalities NonSfpsCoex;
        public static final BiometricAuthModalities None;
        public static final BiometricAuthModalities Sfps;
        public static final BiometricAuthModalities SfpsCoex;

        static {
            BiometricAuthModalities biometricAuthModalities = new BiometricAuthModalities("Sfps", 0);
            Sfps = biometricAuthModalities;
            BiometricAuthModalities biometricAuthModalities2 = new BiometricAuthModalities("NonSfps", 1);
            NonSfps = biometricAuthModalities2;
            BiometricAuthModalities biometricAuthModalities3 = new BiometricAuthModalities(KeyguardUtils.UNLOCK_BY_FA, 2);
            Face = biometricAuthModalities3;
            BiometricAuthModalities biometricAuthModalities4 = new BiometricAuthModalities("SfpsCoex", 3);
            SfpsCoex = biometricAuthModalities4;
            BiometricAuthModalities biometricAuthModalities5 = new BiometricAuthModalities("NonSfpsCoex", 4);
            NonSfpsCoex = biometricAuthModalities5;
            BiometricAuthModalities biometricAuthModalities6 = new BiometricAuthModalities("None", 5);
            None = biometricAuthModalities6;
            BiometricAuthModalities[] biometricAuthModalitiesArr = {biometricAuthModalities, biometricAuthModalities2, biometricAuthModalities3, biometricAuthModalities4, biometricAuthModalities5, biometricAuthModalities6};
            $VALUES = biometricAuthModalitiesArr;
            $ENTRIES = EnumEntriesKt.enumEntries(biometricAuthModalitiesArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static BiometricAuthModalities valueOf(String str) {
            return (BiometricAuthModalities) Enum.valueOf(BiometricAuthModalities.class, str);
        }

        public static BiometricAuthModalities[] values() {
            return (BiometricAuthModalities[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        BiometricAuthIconViewModel create(PromptViewModel promptViewModel, SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BiometricAuthIconViewModel.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(2, continuation);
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
                this.label = 1;
                if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BiometricAuthIconViewModel.class, "udfpsLocationState", "getUdfpsLocationState()Lcom/android/systemui/shared/customization/data/SensorLocation;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel(PromptViewModel promptViewModel, SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Context context, DisplayStateInteractor displayStateInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, UdfpsOverlayInteractor udfpsOverlayInteractor) {
        Flow flowFlowOf;
        Flow flowFlowOf2;
        Flow flowFlowOf3;
        Flow flowIsAuthenticating;
        Flow modalities;
        Flow modalities2;
        super(3, null, false);
        Integer numValueOf = Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_authenticating);
        int i = 0;
        int i2 = 3;
        this.promptViewModel = promptViewModel;
        this.secureLockDeviceViewModel = secureLockDeviceBiometricAuthContentViewModel;
        this.applicationContext = context;
        this.displayStateInteractor = displayStateInteractor;
        if (promptViewModel != null) {
            flowFlowOf = FlowKt.combine(promptViewModel.getModalities(), promptViewModel.getFaceMode(), new BiometricAuthIconViewModel$activeBiometricAuthType$1(3, null));
        } else if (secureLockDeviceBiometricAuthContentViewModel != null) {
            StateFlow enrolledStrongBiometrics = secureLockDeviceBiometricAuthContentViewModel.getEnrolledStrongBiometrics();
            BiometricAuthIconViewModel$special$$inlined$map$1 biometricAuthIconViewModel$special$$inlined$map$1 = new BiometricAuthIconViewModel$special$$inlined$map$1(i);
            biometricAuthIconViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = enrolledStrongBiometrics;
            VarHandle.storeStoreFence();
            flowFlowOf = biometricAuthIconViewModel$special$$inlined$map$1;
        } else {
            flowFlowOf = FlowKt.flowOf(BiometricAuthModalities.None);
        }
        this.activeBiometricAuthType = flowFlowOf;
        int i3 = 1;
        if (promptViewModel != null && (modalities2 = promptViewModel.getModalities()) != null) {
            BiometricAuthIconViewModel$special$$inlined$map$2 biometricAuthIconViewModel$special$$inlined$map$2 = new BiometricAuthIconViewModel$special$$inlined$map$2(0);
            biometricAuthIconViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = modalities2;
            VarHandle.storeStoreFence();
            flowFlowOf2 = biometricAuthIconViewModel$special$$inlined$map$2;
        } else if (secureLockDeviceBiometricAuthContentViewModel != null) {
            StateFlow enrolledStrongBiometrics2 = secureLockDeviceBiometricAuthContentViewModel.getEnrolledStrongBiometrics();
            BiometricAuthIconViewModel$special$$inlined$map$1 biometricAuthIconViewModel$special$$inlined$map$12 = new BiometricAuthIconViewModel$special$$inlined$map$1(i3);
            biometricAuthIconViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = enrolledStrongBiometrics2;
            VarHandle.storeStoreFence();
            flowFlowOf2 = biometricAuthIconViewModel$special$$inlined$map$12;
        } else {
            flowFlowOf2 = FlowKt.flowOf(Boolean.FALSE);
        }
        this.hasSfps = flowFlowOf2;
        int i4 = 2;
        if (promptViewModel != null && (modalities = promptViewModel.getModalities()) != null) {
            BiometricAuthIconViewModel$special$$inlined$map$2 biometricAuthIconViewModel$special$$inlined$map$22 = new BiometricAuthIconViewModel$special$$inlined$map$2(1);
            biometricAuthIconViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = modalities;
            VarHandle.storeStoreFence();
            flowFlowOf3 = biometricAuthIconViewModel$special$$inlined$map$22;
        } else if (secureLockDeviceBiometricAuthContentViewModel != null) {
            StateFlow enrolledStrongBiometrics3 = secureLockDeviceBiometricAuthContentViewModel.getEnrolledStrongBiometrics();
            BiometricAuthIconViewModel$special$$inlined$map$1 biometricAuthIconViewModel$special$$inlined$map$13 = new BiometricAuthIconViewModel$special$$inlined$map$1(i4);
            biometricAuthIconViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = enrolledStrongBiometrics3;
            VarHandle.storeStoreFence();
            flowFlowOf3 = biometricAuthIconViewModel$special$$inlined$map$13;
        } else {
            flowFlowOf3 = FlowKt.flowOf(Boolean.FALSE);
        }
        this.hasUdfps = flowFlowOf3;
        Boolean bool = Boolean.FALSE;
        this.hasUdfpsState$delegate = hydratedStateOf(flowFlowOf3, "hasUdfps", bool);
        this.isAuthenticating = (promptViewModel == null || (flowIsAuthenticating = promptViewModel.isAuthenticating()) == null) ? secureLockDeviceBiometricAuthContentViewModel != null ? secureLockDeviceBiometricAuthContentViewModel.isAuthenticating() : FlowKt.emptyFlow() : flowIsAuthenticating;
        Flow showingError = (promptViewModel == null || (showingError = promptViewModel.getShowingError()) == null) ? secureLockDeviceBiometricAuthContentViewModel != null ? secureLockDeviceBiometricAuthContentViewModel.getShowingError() : FlowKt.emptyFlow() : showingError;
        this.showingError = showingError;
        this.showingErrorState$delegate = hydratedStateOf(showingError, "showingError", bool);
        this.previousIconWasError = StateFlowKt.MutableStateFlow(bool);
        Flow flowIsAuthenticated = (promptViewModel == null || (flowIsAuthenticated = promptViewModel.isAuthenticated()) == null) ? secureLockDeviceBiometricAuthContentViewModel != null ? secureLockDeviceBiometricAuthContentViewModel.isAuthenticated() : FlowKt.emptyFlow() : flowIsAuthenticated;
        this.isAuthenticated = flowIsAuthenticated;
        BiometricAuthIconViewModel$special$$inlined$map$2 biometricAuthIconViewModel$special$$inlined$map$23 = new BiometricAuthIconViewModel$special$$inlined$map$2(2);
        biometricAuthIconViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = flowIsAuthenticated;
        VarHandle.storeStoreFence();
        this.isPendingConfirmation = biometricAuthIconViewModel$special$$inlined$map$23;
        this.isPendingConfirmationState$delegate = hydratedStateOf(biometricAuthIconViewModel$special$$inlined$map$23, "isPendingConfirmation", bool);
        Flow flowTransformLatest = FlowKt.transformLatest(flowFlowOf, new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$1(this, null));
        this.iconAsset = flowTransformLatest;
        this.fingerprintIconWidth = context.getResources().getDimensionPixelSize(R.dimen.biometric_dialog_fingerprint_icon_width);
        this.fingerprintIconHeight = context.getResources().getDimensionPixelSize(R.dimen.biometric_dialog_fingerprint_icon_height);
        this.faceIconWidth = context.getResources().getDimensionPixelSize(R.dimen.biometric_dialog_face_icon_size);
        this.faceIconHeight = context.getResources().getDimensionPixelSize(R.dimen.biometric_dialog_face_icon_size);
        StateFlow udfpsOverlayParams = udfpsOverlayInteractor.getUdfpsOverlayParams();
        this.udfpsOverlayParams = udfpsOverlayParams;
        BiometricAuthIconViewModel$special$$inlined$map$1 biometricAuthIconViewModel$special$$inlined$map$14 = new BiometricAuthIconViewModel$special$$inlined$map$1(i2);
        biometricAuthIconViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = udfpsOverlayParams;
        VarHandle.storeStoreFence();
        this.udfpsSensorWidth = biometricAuthIconViewModel$special$$inlined$map$14;
        BiometricAuthIconViewModel$special$$inlined$map$1 biometricAuthIconViewModel$special$$inlined$map$15 = new BiometricAuthIconViewModel$special$$inlined$map$1(4);
        biometricAuthIconViewModel$special$$inlined$map$15.$this_unsafeTransform$inlined = udfpsOverlayParams;
        VarHandle.storeStoreFence();
        this.udfpsSensorHeight = biometricAuthIconViewModel$special$$inlined$map$15;
        this.udfpsSensorBounds = FlowKt.distinctUntilChanged(FlowKt.combine(udfpsOverlayParams, displayStateInteractor.getCurrentRotation(), new BiometricAuthIconViewModel$udfpsSensorBounds$1(3, null)));
        this.udfpsLocationState$delegate = hydratedStateOf(deviceEntryUdfpsInteractor.getUdfpsLocation(), (Flow) null).provideDelegate(this, $$delegatedProperties[0]);
        Flow flowCombine = FlowKt.combine(flowFlowOf, flowFlowOf3, biometricAuthIconViewModel$special$$inlined$map$14, biometricAuthIconViewModel$special$$inlined$map$15, new BiometricAuthIconViewModel$iconSize$1(this, null));
        this.iconSize = flowCombine;
        this.iconSizeState$delegate = hydratedStateOf(flowCombine, "iconSize", new Pair(0, 0));
        Flow flowTransformLatest2 = FlowKt.transformLatest(flowFlowOf, new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2(this, null));
        this.contentDescriptionId = flowTransformLatest2;
        Flow flowFilterNotNull = FlowKt.filterNotNull(flowTransformLatest2);
        BiometricAuthIconViewModel$special$$inlined$map$9 biometricAuthIconViewModel$special$$inlined$map$9 = new BiometricAuthIconViewModel$special$$inlined$map$9();
        biometricAuthIconViewModel$special$$inlined$map$9.$this_unsafeTransform$inlined = flowFilterNotNull;
        biometricAuthIconViewModel$special$$inlined$map$9.this$0 = this;
        VarHandle.storeStoreFence();
        this.contentDescription = biometricAuthIconViewModel$special$$inlined$map$9;
        Flow flowTransformLatest3 = FlowKt.transformLatest(flowFlowOf, new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3(this, null));
        this.shouldAnimateIconView = flowTransformLatest3;
        Flow flowTransformLatest4 = FlowKt.transformLatest(flowFlowOf, new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4(this, null));
        this.shouldLoopIconView = flowTransformLatest4;
        Flow flowCombine2 = FlowKt.combine(flowTransformLatest, displayStateInteractor.getCurrentRotation(), new BiometricAuthIconViewModel$iconViewRotation$1(this, null));
        this.iconViewRotation = flowCombine2;
        BiometricAuthIconViewModel$special$$inlined$combine$1 biometricAuthIconViewModel$special$$inlined$combine$1 = new BiometricAuthIconViewModel$special$$inlined$combine$1(i);
        biometricAuthIconViewModel$special$$inlined$combine$1.$flows$inlined = new Flow[]{flowTransformLatest, flowTransformLatest3, flowTransformLatest4, flowTransformLatest2, flowCombine2, flowFlowOf, showingError};
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(biometricAuthIconViewModel$special$$inlined$combine$1);
        this.iconState = flowDistinctUntilChanged;
        this.hydratedIconState$delegate = hydratedStateOf(flowDistinctUntilChanged, "iconState", new PromptIconState(-1, false, false, -1, 0.0f, BiometricAuthModalities.None, false));
        this.assetsReusedAcrossRotations = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_authenticating), numValueOf, numValueOf});
    }

    public final boolean assetReusedAcrossRotations(int i) {
        return this.assetsReusedAcrossRotations.contains(Integer.valueOf(i));
    }

    public final Flow getActiveBiometricAuthType() {
        return this.activeBiometricAuthType;
    }

    public final List<Integer> getAssetsReusedAcrossRotations() {
        return this.assetsReusedAcrossRotations;
    }

    public final int getCoexIconViewAsset(boolean z, PromptAuthState promptAuthState, boolean z2, boolean z3, boolean z4) {
        return promptAuthState.isAuthenticatedAndExplicitlyConfirmed() ? R.raw.fingerprint_dialogue_unlocked_to_checkmark_success_lottie : z3 ? z ? R.raw.fingerprint_dialogue_error_to_unlock_lottie : R.raw.fingerprint_dialogue_fingerprint_to_unlock_lottie : promptAuthState.isAuthenticated ? z ? R.raw.fingerprint_dialogue_error_to_success_lottie : R.raw.fingerprint_dialogue_fingerprint_to_success_lottie : (z2 && z) ? R.raw.fingerprint_dialogue_error_to_fingerprint_lottie : R.raw.fingerprint_dialogue_fingerprint_to_error_lottie;
    }

    public final int getCoexSfpsIconViewAsset(boolean z, DisplayRotation displayRotation, boolean z2, PromptAuthState promptAuthState, boolean z3, boolean z4, boolean z5) {
        return -1;
    }

    public final Flow getContentDescription() {
        return this.contentDescription;
    }

    public final Flow getContentDescriptionId() {
        return this.contentDescriptionId;
    }

    public final int getFaceIconContentDescriptionId(PromptAuthState promptAuthState, boolean z, boolean z2) {
        return promptAuthState.isAuthenticatedAndExplicitlyConfirmed() ? R.string.biometric_dialog_face_icon_description_confirmed : promptAuthState.isAuthenticated ? R.string.biometric_dialog_face_icon_description_authenticated : z ? R.string.biometric_dialog_face_icon_description_authenticating : z2 ? R.string.keyguard_face_failed : R.string.biometric_dialog_face_icon_description_idle;
    }

    public final int getFaceIconViewAsset(boolean z, PromptAuthState promptAuthState, boolean z2, boolean z3, boolean z4) {
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewModel().getFaceIconViewAsset(promptAuthState, z2, z3, z4, z);
    }

    public final int getFingerprintIconContentDescriptionId(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (z4) {
            if (z) {
                return -1;
            }
            return this.secureLockDeviceViewModel != null ? R.string.accessibility_confirm_biometric_auth_to_unlock : R.string.biometric_dialog_confirm;
        }
        if (z3 || z2) {
            return z ? R.string.security_settings_sfps_enroll_find_sensor_message : R.string.accessibility_fingerprint_label;
        }
        if (z5) {
            return R.string.biometric_dialog_try_again;
        }
        return -1;
    }

    public final Flow getHasUdfps() {
        return this.hasUdfps;
    }

    public final boolean getHasUdfpsState() {
        return ((Boolean) this.hasUdfpsState$delegate.getValue()).booleanValue();
    }

    public final PromptIconState getHydratedIconState() {
        return (PromptIconState) this.hydratedIconState$delegate.getValue();
    }

    public final Flow getIconAsset() {
        return this.iconAsset;
    }

    public final Flow getIconSize() {
        return this.iconSize;
    }

    public final Pair<Integer, Integer> getIconSizeState() {
        return (Pair) this.iconSizeState$delegate.getValue();
    }

    public final Flow getIconState() {
        return this.iconState;
    }

    public final Flow getIconViewRotation() {
        return this.iconViewRotation;
    }

    public final MutableStateFlow getPreviousIconWasError$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.previousIconWasError;
    }

    public final PromptViewModel getPromptViewModel() {
        return this.promptViewModel;
    }

    public final SecureLockDeviceBiometricAuthContentViewModel getSecureLockDeviceViewModel() {
        return this.secureLockDeviceViewModel;
    }

    public final Flow getShouldAnimateIconView() {
        return this.shouldAnimateIconView;
    }

    public final Flow getShouldLoopIconView() {
        return this.shouldLoopIconView;
    }

    public final Flow getShowingError() {
        return this.showingError;
    }

    public final boolean getShowingErrorState() {
        return ((Boolean) this.showingErrorState$delegate.getValue()).booleanValue();
    }

    public final SensorLocation getUdfpsLocationState() {
        return (SensorLocation) this.udfpsLocationState$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final StateFlow getUdfpsOverlayParams() {
        return this.udfpsOverlayParams;
    }

    public final Flow getUdfpsSensorBounds() {
        return this.udfpsSensorBounds;
    }

    public final Flow isAuthenticated() {
        return this.isAuthenticated;
    }

    public final Flow isAuthenticating() {
        return this.isAuthenticating;
    }

    public final boolean isPendingConfirmationState() {
        return ((Boolean) this.isPendingConfirmationState$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$1 r0 = (com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$1 r0 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$1
            r0.<init>(r5)
        L18:
            java.lang.Object r4 = r0.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 == r3) goto L2c
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r2
        L2c:
            kotlin.ResultKt.throwOnFailure(r4)
            goto L42
        L30:
            kotlin.ResultKt.throwOnFailure(r4)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$2 r4 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$2
            r1 = 2
            r4.<init>(r1, r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r4, r0)
            if (r4 != r5) goto L42
            return r5
        L42:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onConfigurationChanged(Configuration configuration) {
        this.displayStateInteractor.onConfigurationChanged(configuration);
    }

    public final void setPreviousIconWasError(boolean z) {
        this.previousIconWasError.setValue(Boolean.valueOf(z));
    }
}
