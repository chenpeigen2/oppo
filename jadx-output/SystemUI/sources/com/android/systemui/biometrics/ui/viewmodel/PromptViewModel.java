package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.AuthInteractionProperties;
import com.android.systemui.R;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.biometrics.UdfpsUtils;
import com.android.systemui.biometrics.domain.interactor.BiometricStatusInteractor;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.BiometricModality;
import com.android.systemui.biometrics.ui.BiometricPromptLogoProvider;
import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import com.android.systemui.biometrics.ui.binder.Spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptIconViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptMessage;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.InteractionProperties;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptViewModel {
    public static final Companion Companion = new Companion();
    public static final String TAG = "PromptViewModel";
    private final MutableStateFlow _canTryAgainNow;
    private final MutableStateFlow _fingerprintStartMode;
    private final MutableStateFlow _forceMediumSize;
    private final MutableStateFlow _hapticsToPlay;
    private final MutableStateFlow _isAuthenticated;
    private final MutableStateFlow _isAuthenticating;
    private final MutableStateFlow _isIconViewLoaded;
    private final MutableStateFlow _isOverlayTouched;
    private final MutableStateFlow _message;
    private final AuthInteractionProperties authInteractionProperties;
    private final Flow canTryAgainNow;
    private final Flow contentView;
    private final Context context;
    private final Flow credentialKind;
    private final Flow currentView;
    private final Flow description;
    private final Flow faceMode;
    private final Flow fallbackShowing;
    private final StateFlow fingerprintStartMode;
    private final Flow forceLargeSize;
    private final Flow guidelineBounds;
    private final StateFlow hapticsToPlay;
    private final Flow hasFingerBeenAcquired;
    private final Flow hasFingerOnSensor;
    private final Flow hasOnlyOneLineTitle;
    private final Flow hideSensorIcon;
    private final PromptHistoryImpl history;
    private final Lazy iconViewModel$delegate;
    private final Flow isAuthenticated;
    private final Flow isAuthenticating;
    private final Flow isBiometricButtonCancel;
    private final Flow isCancelButtonVisible;
    private final Flow isConfirmButtonVisible;
    private final Flow isConfirmationRequired;
    private final Flow isCredentialButtonVisible;
    private final Flow isFallbackButtonVisible;
    private final Flow isIconConfirmButton;
    private final Flow isIconViewLoaded;
    private final Flow isIdentityCheckEnabled;
    private final Flow isIndicatorMessageVisible;
    private final Flow isNegativeButtonVisible;
    private final Flow isPendingConfirmation;
    private final Flow isRetrySupported;
    private final StateFlow isShadeInteracted;
    private final Flow isTryAgainButtonVisible;
    private final Flow layoutState;
    private final Flow logoInfo;
    public final int mediumHorizontalGuidelinePadding;
    public final int mediumTopGuidelinePadding;
    private final Flow message;
    public final long messageDelay;
    private Job messageJob;
    private final Flow modalities;
    private final Flow negativeButtonState;
    private final Flow negativeButtonText;
    private final Flow originalDescription;
    private final Flow position;
    private final Flow positiveButtonState;
    private final PromptFallbackViewModel promptFallbackViewModel;
    private final StateFlow promptKind;
    private final BiometricPromptLogoProvider promptLogoProvider;
    private final PromptSelectorInteractor promptSelectorInteractor;
    private final Flow showingError;
    private final Flow size;
    public final int smallHorizontalGuidelinePadding;
    private final Flow subtitle;
    private final Flow title;
    private final BiometricPromptUdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel;
    public final int udfpsHorizontalGuidelinePadding;
    public final int udfpsHorizontalShorterGuidelinePadding;
    private final StateFlow udfpsOverlayParams;
    private final Flow usingFallbackAsNegative;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface HapticsToPlay {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class HapticConstant implements HapticsToPlay {
            public final int constant;
            private final Integer flag;

            public HapticConstant(int i, Integer num) {
                this.constant = i;
                this.flag = num;
            }

            public final Integer component2() {
                return this.flag;
            }

            public final HapticConstant copy(int i, Integer num) {
                return new HapticConstant(i, num);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof HapticConstant)) {
                    return false;
                }
                HapticConstant hapticConstant = (HapticConstant) obj;
                return this.constant == hapticConstant.constant && Intrinsics.areEqual(this.flag, hapticConstant.flag);
            }

            public final int getConstant() {
                return this.constant;
            }

            public final Integer getFlag() {
                return this.flag;
            }

            public final int hashCode() {
                int iHashCode = Integer.hashCode(this.constant) * 31;
                Integer num = this.flag;
                return iHashCode + (num == null ? 0 : num.hashCode());
            }

            public String toString() {
                return "HapticConstant(constant=" + this.constant + ", flag=" + this.flag + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class MSDL implements HapticsToPlay {
            private final InteractionProperties properties;
            private final MSDLToken token;

            public MSDL(MSDLToken mSDLToken, InteractionProperties interactionProperties) {
                this.token = mSDLToken;
                this.properties = interactionProperties;
            }

            public final MSDLToken component1() {
                return this.token;
            }

            public final InteractionProperties component2() {
                return this.properties;
            }

            public final MSDL copy(MSDLToken mSDLToken, InteractionProperties interactionProperties) {
                return new MSDL(mSDLToken, interactionProperties);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MSDL)) {
                    return false;
                }
                MSDL msdl = (MSDL) obj;
                return this.token == msdl.token && Intrinsics.areEqual(this.properties, msdl.properties);
            }

            public final InteractionProperties getProperties() {
                return this.properties;
            }

            public final MSDLToken getToken() {
                return this.token;
            }

            public final int hashCode() {
                int iHashCode = this.token.hashCode() * 31;
                InteractionProperties interactionProperties = this.properties;
                return iHashCode + (interactionProperties == null ? 0 : interactionProperties.hashCode());
            }

            public String toString() {
                return "MSDL(token=" + this.token + ", properties=" + this.properties + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class None implements HapticsToPlay {
            public static final None INSTANCE = new None();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof None);
            }

            public final int hashCode() {
                return -1012995335;
            }

            public String toString() {
                return "None";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isBiometricButtonCancel$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function5 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(5, (Continuation) obj5);
            anonymousClass1.L$0 = (PromptSize) obj;
            anonymousClass1.L$1 = (PromptAuthState) obj3;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PromptSize promptSize = (PromptSize) this.L$0;
            PromptAuthState promptAuthState = (PromptAuthState) this.L$1;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(PromptSizeKt.isMedium(promptSize) && !promptAuthState.isAuthenticated && z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isCancelButtonVisible$1, reason: invalid class name and case insensitive filesystem */
    final class C12181 extends SuspendLambda implements Function6 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C12181(Continuation continuation) {
            super(6, continuation);
        }

        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
            C12181 c12181 = new C12181((Continuation) obj6);
            c12181.L$0 = (PromptSize) obj;
            c12181.L$1 = (PromptAuthState) obj3;
            c12181.Z$0 = zBooleanValue;
            c12181.Z$1 = zBooleanValue2;
            return c12181.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PromptSize promptSize = (PromptSize) this.L$0;
            PromptAuthState promptAuthState = (PromptAuthState) this.L$1;
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(PromptSizeKt.isNotSmall(promptSize) && promptAuthState.isAuthenticated && !z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isConfirmButtonVisible$1, reason: invalid class name and case insensitive filesystem */
    final class C12191 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
            C12191 c12191 = new C12191(4, (Continuation) obj4);
            c12191.L$0 = (PromptSize) obj;
            c12191.Z$0 = zBooleanValue;
            return c12191.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PromptSize promptSize = (PromptSize) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(PromptSizeKt.isNotSmall(promptSize) && z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isConfirmationRequired$1, reason: invalid class name and case insensitive filesystem */
    final class C12201 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            C12201 c12201 = new C12201(3, (Continuation) obj3);
            c12201.Z$0 = zBooleanValue;
            c12201.L$0 = (PromptSize) obj2;
            return c12201.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            PromptSize promptSize = (PromptSize) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!z && PromptSizeKt.isNotSmall(promptSize));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isCredentialButtonVisible$1, reason: invalid class name and case insensitive filesystem */
    final class C12211 extends SuspendLambda implements Function6 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C12211(Continuation continuation) {
            super(6, continuation);
        }

        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
            C12211 c12211 = new C12211((Continuation) obj6);
            c12211.L$0 = (PromptSize) obj;
            c12211.L$1 = (PromptAuthState) obj3;
            c12211.Z$0 = zBooleanValue;
            c12211.Z$1 = zBooleanValue2;
            return c12211.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PromptSize promptSize = (PromptSize) this.L$0;
            PromptAuthState promptAuthState = (PromptAuthState) this.L$1;
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(PromptSizeKt.isMedium(promptSize) && !promptAuthState.isAuthenticated && z && !z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isIconConfirmButton$1, reason: invalid class name and case insensitive filesystem */
    final class C12221 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C12221 c12221 = new C12221(3, (Continuation) obj3);
            c12221.L$0 = (BiometricModalities) obj;
            c12221.L$1 = (PromptSize) obj2;
            return c12221.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BiometricModalities biometricModalities = (BiometricModalities) this.L$0;
            PromptSize promptSize = (PromptSize) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(biometricModalities.getHasUdfps() && PromptSizeKt.isNotSmall(promptSize));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isIconViewLoaded$1, reason: invalid class name and case insensitive filesystem */
    final class C12231 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C12231 c12231 = new C12231(3, (Continuation) obj3);
            c12231.Z$0 = zBooleanValue;
            c12231.Z$1 = zBooleanValue2;
            return c12231.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z || z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isIndicatorMessageVisible$1, reason: invalid class name and case insensitive filesystem */
    final class C12241 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            C12241 c12241 = new C12241(4, (Continuation) obj4);
            c12241.L$0 = (PromptSize) obj;
            c12241.L$1 = (PromptMessage) obj3;
            return c12241.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PromptSize promptSize = (PromptSize) this.L$0;
            PromptMessage promptMessage = (PromptMessage) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(PromptSizeKt.isMedium(promptSize) && !StringsKt__StringsKt.isBlank(promptMessage.getMessage()));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isNegativeButtonVisible$1, reason: invalid class name and case insensitive filesystem */
    final class C12251 extends SuspendLambda implements Function6 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C12251(Continuation continuation) {
            super(6, continuation);
        }

        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            boolean zBooleanValue = ((Boolean) obj4).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
            C12251 c12251 = new C12251((Continuation) obj6);
            c12251.L$0 = (PromptSize) obj;
            c12251.L$1 = (PromptAuthState) obj3;
            c12251.Z$0 = zBooleanValue;
            c12251.Z$1 = zBooleanValue2;
            return c12251.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PromptSize promptSize = (PromptSize) this.L$0;
            PromptAuthState promptAuthState = (PromptAuthState) this.L$1;
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((!PromptSizeKt.isNotSmall(promptSize) || promptAuthState.isAuthenticated || z2 || z) ? false : true);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$isTryAgainButtonVisible$1, reason: invalid class name and case insensitive filesystem */
    final class C12261 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            C12261 c12261 = new C12261(3, (Continuation) obj3);
            c12261.Z$0 = zBooleanValue;
            c12261.L$0 = (BiometricModalities) obj2;
            return c12261.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            BiometricModalities biometricModalities = (BiometricModalities) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && biometricModalities.getHasFaceOnly());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$needsExplicitConfirmation$1, reason: invalid class name and case insensitive filesystem */
    final class C12271 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12271(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PromptViewModel.this.needsExplicitConfirmation(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$showAuthenticated$1, reason: invalid class name and case insensitive filesystem */
    final class C12281 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C12281(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PromptViewModel.this.showAuthenticated(null, 0L, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$showTemporaryError$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $authenticateAfterError;
        final /* synthetic */ BiometricModality $failedModality;
        final /* synthetic */ boolean $hapticFeedback;
        final /* synthetic */ String $message;
        final /* synthetic */ String $messageAfterError;
        final /* synthetic */ Function2 $suppressIf;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$showTemporaryError$3$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $authenticateAfterError;
            final /* synthetic */ String $messageAfterError;
            int label;
            final /* synthetic */ PromptViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PromptViewModel promptViewModel, boolean z, String str, Continuation continuation) {
                super(2, continuation);
                this.this$0 = promptViewModel;
                this.$authenticateAfterError = z;
                this.$messageAfterError = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$authenticateAfterError, this.$messageAfterError, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
            
                if (r1.showHelp(r2, r6) == r0) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r6.label
                    r2 = 1
                    r3 = 2
                    if (r1 == 0) goto L1d
                    if (r1 == r2) goto L19
                    if (r1 != r3) goto L12
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L42
                L12:
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                    r6 = 0
                    return r6
                L19:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L2d
                L1d:
                    kotlin.ResultKt.throwOnFailure(r7)
                    com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r7 = r6.this$0
                    long r4 = r7.messageDelay
                    r6.label = r2
                    java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r6)
                    if (r7 != r0) goto L2d
                    goto L41
                L2d:
                    boolean r7 = r6.$authenticateAfterError
                    com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r1 = r6.this$0
                    java.lang.String r2 = r6.$messageAfterError
                    if (r7 == 0) goto L39
                    com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.showAuthenticating$default(r1, r2, r3)
                    goto L42
                L39:
                    r6.label = r3
                    java.lang.Object r6 = r1.showHelp(r2, r6)
                    if (r6 != r0) goto L42
                L41:
                    return r0
                L42:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.AnonymousClass3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(boolean z, BiometricModality biometricModality, Function2 function2, String str, String str2, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.$hapticFeedback = z;
            this.$failedModality = biometricModality;
            this.$suppressIf = function2;
            this.$message = str;
            this.$messageAfterError = str2;
            this.$authenticateAfterError = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = PromptViewModel.this.new AnonymousClass3(this.$hapticFeedback, this.$failedModality, this.$suppressIf, this.$message, this.$messageAfterError, this.$authenticateAfterError, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            boolean z = ((PromptAuthState) PromptViewModel.this._isAuthenticated.getValue()).isAuthenticated;
            PromptViewModel promptViewModel = PromptViewModel.this;
            if (z) {
                if (((PromptAuthState) promptViewModel._isAuthenticated.getValue()).getNeedsUserConfirmation() && this.$hapticFeedback) {
                    PromptViewModel.access$vibrateOnError(PromptViewModel.this);
                }
                return Unit.INSTANCE;
            }
            MutableStateFlow mutableStateFlow = promptViewModel._canTryAgainNow;
            PromptViewModel promptViewModel2 = PromptViewModel.this;
            BiometricModality biometricModality = this.$failedModality;
            promptViewModel2.getClass();
            mutableStateFlow.setValue(Boxing.boxBoolean(biometricModality == BiometricModality.Face));
            boolean zBooleanValue = ((Boolean) this.$suppressIf.invoke(PromptViewModel.this._message.getValue(), PromptViewModel.this.history)).booleanValue();
            PromptViewModel.this.history.failure(this.$failedModality);
            if (zBooleanValue) {
                return Unit.INSTANCE;
            }
            PromptViewModel.this._isAuthenticating.setValue(Boxing.boxBoolean(false));
            PromptViewModel.this._isAuthenticated.setValue(new PromptAuthState(false, (BiometricModality) null, false, 14));
            PromptViewModel.this._forceMediumSize.setValue(Boxing.boxBoolean(true));
            PromptViewModel.this._message.setValue(new PromptMessage.Error(this.$message));
            if (this.$hapticFeedback) {
                PromptViewModel.access$vibrateOnError(PromptViewModel.this);
            }
            Job job = PromptViewModel.this.messageJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            if (TextUtils.isEmpty(this.$messageAfterError)) {
                return Unit.INSTANCE;
            }
            PromptViewModel promptViewModel3 = PromptViewModel.this;
            promptViewModel3.messageJob = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(promptViewModel3, this.$authenticateAfterError, this.$messageAfterError, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$showTemporaryHelp$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $message;
        final /* synthetic */ String $messageAfterHelp;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$showTemporaryHelp$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ String $messageAfterHelp;
            int label;
            final /* synthetic */ PromptViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PromptViewModel promptViewModel, String str, Continuation continuation) {
                super(2, continuation);
                this.this$0 = promptViewModel;
                this.$messageAfterHelp = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$messageAfterHelp, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.this$0.messageDelay;
                    this.label = 1;
                    if (DelayKt.delay(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                PromptViewModel.showAuthenticating$default(this.this$0, this.$messageAfterHelp, 2);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$message = str;
            this.$messageAfterHelp = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = PromptViewModel.this.new AnonymousClass2(this.$message, this.$messageAfterHelp, continuation);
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
            if (((PromptAuthState) PromptViewModel.this._isAuthenticated.getValue()).isAuthenticated) {
                return Unit.INSTANCE;
            }
            PromptViewModel.this._isAuthenticating.setValue(Boxing.boxBoolean(false));
            PromptViewModel.this._isAuthenticated.setValue(new PromptAuthState(false, (BiometricModality) null, false, 14));
            PromptViewModel.this._message.setValue(!StringsKt__StringsKt.isBlank(this.$message) ? new PromptMessage.Help(this.$message) : PromptMessage.Empty.INSTANCE);
            PromptViewModel.this._forceMediumSize.setValue(Boxing.boxBoolean(true));
            Job job = PromptViewModel.this.messageJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            PromptViewModel promptViewModel = PromptViewModel.this;
            promptViewModel.messageJob = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(promptViewModel, this.$messageAfterHelp, null), 7);
            return Unit.INSTANCE;
        }
    }

    public PromptViewModel(DisplayStateInteractor displayStateInteractor, PromptSelectorInteractor promptSelectorInteractor, Context context, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, UdfpsOverlayInteractor udfpsOverlayInteractor, BiometricStatusInteractor biometricStatusInteractor, UdfpsUtils udfpsUtils, AccessibilityInteractor accessibilityInteractor, AccessibilityManager accessibilityManager, PromptFallbackViewModel.Factory factory, ShadeInteractor shadeInteractor, PromptIconViewModel.Factory factory2, BiometricAuthIconViewModel.Factory factory3, BiometricPromptLogoProvider biometricPromptLogoProvider) {
        this.promptSelectorInteractor = promptSelectorInteractor;
        this.context = context;
        this.promptLogoProvider = biometricPromptLogoProvider;
        this.promptFallbackViewModel = factory.create();
        this.messageDelay = accessibilityManager.getRecommendedTimeoutMillis(2000, 6);
        Flow modalities = promptSelectorInteractor.getModalities();
        this.modalities = modalities;
        this.isShadeInteracted = shadeInteractor.isUserInteracting();
        this.udfpsAccessibilityOverlayViewModel = new BiometricPromptUdfpsAccessibilityOverlayViewModel(context, deviceEntryUdfpsInteractor, udfpsOverlayInteractor, udfpsUtils, accessibilityInteractor, this);
        this.udfpsOverlayParams = udfpsOverlayInteractor.getUdfpsOverlayParams();
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isOverlayTouched = MutableStateFlow;
        Flow credentialKind = promptSelectorInteractor.getCredentialKind();
        this.credentialKind = credentialKind;
        StateFlow promptKind = promptSelectorInteractor.getPromptKind();
        this.promptKind = promptKind;
        int i = 0;
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$1 = new PromptViewModel$special$$inlined$map$1(i);
        promptViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = modalities;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$1);
        this.hideSensorIcon = flowDistinctUntilChanged;
        Flow prompt = promptSelectorInteractor.getPrompt();
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$12 = new PromptViewModel$special$$inlined$map$1(6);
        promptViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = prompt;
        VarHandle.storeStoreFence();
        this.usingFallbackAsNegative = promptViewModel$special$$inlined$map$12;
        Flow prompt2 = promptSelectorInteractor.getPrompt();
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$13 = new PromptViewModel$special$$inlined$map$1(7);
        promptViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = prompt2;
        VarHandle.storeStoreFence();
        this.negativeButtonText = promptViewModel$special$$inlined$map$13;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(PromptMessage.Empty.INSTANCE);
        this._message = MutableStateFlow2;
        StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow2);
        this.message = stateFlowAsStateFlow;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isAuthenticating = MutableStateFlow3;
        this.isAuthenticating = FlowKt.asStateFlow(MutableStateFlow3);
        PromptViewModel$special$$inlined$map$4 promptViewModel$special$$inlined$map$4 = new PromptViewModel$special$$inlined$map$4(i);
        promptViewModel$special$$inlined$map$4.$this_unsafeTransform$inlined = stateFlowAsStateFlow;
        VarHandle.storeStoreFence();
        this.showingError = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$4);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(new PromptAuthState(false, (BiometricModality) null, false, 14));
        this._isAuthenticated = MutableStateFlow4;
        StateFlow stateFlowAsStateFlow2 = FlowKt.asStateFlow(MutableStateFlow4);
        this.isAuthenticated = stateFlowAsStateFlow2;
        PromptViewModel$special$$inlined$map$4 promptViewModel$special$$inlined$map$42 = new PromptViewModel$special$$inlined$map$4(1);
        promptViewModel$special$$inlined$map$42.$this_unsafeTransform$inlined = stateFlowAsStateFlow2;
        VarHandle.storeStoreFence();
        this.isPendingConfirmation = promptViewModel$special$$inlined$map$42;
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$14 = new PromptViewModel$special$$inlined$map$1(8);
        promptViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = modalities;
        VarHandle.storeStoreFence();
        this.isRetrySupported = promptViewModel$special$$inlined$map$14;
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(FingerprintStartMode.Pending);
        this._fingerprintStartMode = MutableStateFlow5;
        StateFlow stateFlowAsStateFlow3 = FlowKt.asStateFlow(MutableStateFlow5);
        this.fingerprintStartMode = stateFlowAsStateFlow3;
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.combine(biometricStatusInteractor.getFingerprintAcquiredStatus(), modalities, new PromptViewModel$hasFingerBeenAcquired$1(3, null)));
        this.hasFingerBeenAcquired = flowDistinctUntilChanged2;
        this.hasFingerOnSensor = FlowKt.combine(flowDistinctUntilChanged2, MutableStateFlow, new PromptViewModel$hasFingerOnSensor$1(3, null));
        Flow currentView = promptSelectorInteractor.getCurrentView();
        this.currentView = currentView;
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$15 = new PromptViewModel$special$$inlined$map$1(9);
        promptViewModel$special$$inlined$map$15.$this_unsafeTransform$inlined = currentView;
        VarHandle.storeStoreFence();
        this.fallbackShowing = promptViewModel$special$$inlined$map$15;
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$16 = new PromptViewModel$special$$inlined$map$1(10);
        promptViewModel$special$$inlined$map$16.$this_unsafeTransform$inlined = currentView;
        VarHandle.storeStoreFence();
        this.forceLargeSize = promptViewModel$special$$inlined$map$16;
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        this._forceMediumSize = MutableStateFlow6;
        this.authInteractionProperties = new AuthInteractionProperties();
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(HapticsToPlay.None.INSTANCE);
        this._hapticsToPlay = MutableStateFlow7;
        this.hapticsToPlay = FlowKt.asStateFlow(MutableStateFlow7);
        Flow[] flowArr = {promptViewModel$special$$inlined$map$16, promptKind, displayStateInteractor.isLargeScreen(), displayStateInteractor.isExtraLargeScreen(), displayStateInteractor.getCurrentRotation(), promptViewModel$special$$inlined$map$15, modalities};
        PromptViewModel$special$$inlined$combine$1 promptViewModel$special$$inlined$combine$1 = new PromptViewModel$special$$inlined$combine$1(0);
        promptViewModel$special$$inlined$combine$1.$flows$inlined = flowArr;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged3 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$combine$1);
        this.position = flowDistinctUntilChanged3;
        Flow[] flowArr2 = {promptViewModel$special$$inlined$map$16, MutableStateFlow6, modalities, currentView, promptSelectorInteractor.isConfirmationRequired(), stateFlowAsStateFlow3};
        PromptViewModel$special$$inlined$combine$1 promptViewModel$special$$inlined$combine$12 = new PromptViewModel$special$$inlined$combine$1(1);
        promptViewModel$special$$inlined$combine$12.$flows$inlined = flowArr2;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged4 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$combine$12);
        this.size = flowDistinctUntilChanged4;
        this.smallHorizontalGuidelinePadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_land_small_horizontal_guideline_padding);
        this.udfpsHorizontalGuidelinePadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_two_pane_udfps_horizontal_guideline_padding);
        this.udfpsHorizontalShorterGuidelinePadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_two_pane_udfps_shorter_horizontal_guideline_padding);
        this.mediumTopGuidelinePadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_one_pane_medium_top_guideline_padding);
        this.mediumHorizontalGuidelinePadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_two_pane_medium_horizontal_guideline_padding);
        Flow flowCombine = FlowKt.combine(MutableStateFlow, flowDistinctUntilChanged4, new C12201(3, null));
        this.isConfirmationRequired = flowCombine;
        this.faceMode = FlowKt.distinctUntilChanged(FlowKt.combine(modalities, flowCombine, stateFlowAsStateFlow3, new PromptViewModel$faceMode$1(4, null)));
        MutableStateFlow MutableStateFlow8 = StateFlowKt.MutableStateFlow(bool);
        this._isIconViewLoaded = MutableStateFlow8;
        this.isIconViewLoaded = FlowKt.distinctUntilChanged(FlowKt.combine(flowDistinctUntilChanged, FlowKt.asStateFlow(MutableStateFlow8), new C12231(3, null)));
        Flow prompt3 = promptSelectorInteractor.getPrompt();
        PromptViewModel$special$$inlined$map$10 promptViewModel$special$$inlined$map$10 = new PromptViewModel$special$$inlined$map$10(0);
        promptViewModel$special$$inlined$map$10.$this_unsafeTransform$inlined = prompt3;
        promptViewModel$special$$inlined$map$10.this$0 = this;
        VarHandle.storeStoreFence();
        this.logoInfo = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$10);
        Flow prompt4 = promptSelectorInteractor.getPrompt();
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$17 = new PromptViewModel$special$$inlined$map$1(1);
        promptViewModel$special$$inlined$map$17.$this_unsafeTransform$inlined = prompt4;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged5 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$17);
        this.title = flowDistinctUntilChanged5;
        Flow prompt5 = promptSelectorInteractor.getPrompt();
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$18 = new PromptViewModel$special$$inlined$map$1(2);
        promptViewModel$special$$inlined$map$18.$this_unsafeTransform$inlined = prompt5;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged6 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$18);
        this.subtitle = flowDistinctUntilChanged6;
        Flow prompt6 = promptSelectorInteractor.getPrompt();
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$19 = new PromptViewModel$special$$inlined$map$1(3);
        promptViewModel$special$$inlined$map$19.$this_unsafeTransform$inlined = prompt6;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged7 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$19);
        this.contentView = flowDistinctUntilChanged7;
        PromptViewModel$$ExternalSyntheticLambda0 promptViewModel$$ExternalSyntheticLambda0 = new PromptViewModel$$ExternalSyntheticLambda0();
        promptViewModel$$ExternalSyntheticLambda0.f$0 = factory2;
        promptViewModel$$ExternalSyntheticLambda0.f$1 = this;
        promptViewModel$$ExternalSyntheticLambda0.f$2 = factory3;
        VarHandle.storeStoreFence();
        this.iconViewModel$delegate = LazyKt__LazyJVMKt.lazy(promptViewModel$$ExternalSyntheticLambda0);
        Flow prompt7 = promptSelectorInteractor.getPrompt();
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$110 = new PromptViewModel$special$$inlined$map$1(4);
        promptViewModel$special$$inlined$map$110.$this_unsafeTransform$inlined = prompt7;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged8 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$110);
        this.originalDescription = flowDistinctUntilChanged8;
        Flow flowCombine2 = FlowKt.combine(flowDistinctUntilChanged7, flowDistinctUntilChanged8, new PromptViewModel$description$1(3, null));
        this.description = flowCombine2;
        Flow flowIsIdentityCheckActive = promptSelectorInteractor.isIdentityCheckActive();
        this.isIdentityCheckEnabled = flowIsIdentityCheckActive;
        MutableStateFlow MutableStateFlow9 = StateFlowKt.MutableStateFlow(bool);
        this._canTryAgainNow = MutableStateFlow9;
        Flow flowCombine3 = FlowKt.combine(MutableStateFlow9, flowDistinctUntilChanged4, flowDistinctUntilChanged3, stateFlowAsStateFlow2, promptViewModel$special$$inlined$map$14, new PromptViewModel$canTryAgainNow$1(null));
        this.canTryAgainNow = flowCombine3;
        Flow flowDistinctUntilChanged9 = FlowKt.distinctUntilChanged(FlowKt.combine(flowDistinctUntilChanged4, promptViewModel$special$$inlined$map$42, flowCombine3, modalities, new PromptViewModel$positiveButtonState$1(5, null)));
        this.positiveButtonState = flowDistinctUntilChanged9;
        Flow[] flowArr3 = {flowDistinctUntilChanged4, stateFlowAsStateFlow2, promptSelectorInteractor.isCredentialAllowed(), flowIsIdentityCheckActive, promptSelectorInteractor.getPrompt(), credentialKind, flowDistinctUntilChanged9};
        PromptViewModel$special$$inlined$map$10 promptViewModel$special$$inlined$map$102 = new PromptViewModel$special$$inlined$map$10(1);
        promptViewModel$special$$inlined$map$102.$this_unsafeTransform$inlined = flowArr3;
        promptViewModel$special$$inlined$map$102.this$0 = this;
        VarHandle.storeStoreFence();
        this.negativeButtonState = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$102);
        Flow flowCombine4 = FlowKt.combine(flowDistinctUntilChanged5, flowDistinctUntilChanged6, flowDistinctUntilChanged7, flowCombine2, new PromptViewModel$hasOnlyOneLineTitle$1(this, null));
        this.hasOnlyOneLineTitle = flowCombine4;
        Flow[] flowArr4 = {getIconViewModel().getIconPosition(), promptKind, flowDistinctUntilChanged4, flowDistinctUntilChanged3, modalities, flowCombine4};
        PromptViewModel$special$$inlined$map$10 promptViewModel$special$$inlined$map$103 = new PromptViewModel$special$$inlined$map$10(2);
        promptViewModel$special$$inlined$map$103.$this_unsafeTransform$inlined = flowArr4;
        promptViewModel$special$$inlined$map$103.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged10 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$103);
        this.guidelineBounds = flowDistinctUntilChanged10;
        Flow[] flowArr5 = {currentView, flowDistinctUntilChanged3, flowDistinctUntilChanged4, flowDistinctUntilChanged, flowDistinctUntilChanged10, getIconViewModel().getIconPosition(), getIconViewModel().getIconSize()};
        PromptViewModel$special$$inlined$combine$1 promptViewModel$special$$inlined$combine$13 = new PromptViewModel$special$$inlined$combine$1(2);
        promptViewModel$special$$inlined$combine$13.$flows$inlined = flowArr5;
        VarHandle.storeStoreFence();
        this.layoutState = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$combine$13);
        this.isIndicatorMessageVisible = FlowKt.combine(flowDistinctUntilChanged4, flowDistinctUntilChanged3, stateFlowAsStateFlow, new C12241(4, null));
        Flow flowCombine5 = FlowKt.combine(flowDistinctUntilChanged4, flowDistinctUntilChanged3, promptViewModel$special$$inlined$map$42, new C12191(4, null));
        this.isConfirmButtonVisible = flowCombine5;
        this.isIconConfirmButton = FlowKt.combine(modalities, flowDistinctUntilChanged4, new C12221(3, null));
        Flow flowIsCredentialAllowed = promptSelectorInteractor.isCredentialAllowed();
        Flow prompt8 = promptSelectorInteractor.getPrompt();
        PromptViewModel$special$$inlined$map$1 promptViewModel$special$$inlined$map$111 = new PromptViewModel$special$$inlined$map$1(5);
        promptViewModel$special$$inlined$map$111.$this_unsafeTransform$inlined = prompt8;
        VarHandle.storeStoreFence();
        Flow[] flowArr6 = {flowDistinctUntilChanged4, flowDistinctUntilChanged3, stateFlowAsStateFlow2, flowIsCredentialAllowed, flowIsIdentityCheckActive, promptViewModel$special$$inlined$map$111};
        PromptViewModel$special$$inlined$combine$1 promptViewModel$special$$inlined$combine$14 = new PromptViewModel$special$$inlined$combine$1(3);
        promptViewModel$special$$inlined$combine$14.$flows$inlined = flowArr6;
        VarHandle.storeStoreFence();
        this.isFallbackButtonVisible = promptViewModel$special$$inlined$combine$14;
        Flow flowCombine6 = FlowKt.combine(flowDistinctUntilChanged4, flowDistinctUntilChanged3, stateFlowAsStateFlow2, promptViewModel$special$$inlined$combine$14, promptSelectorInteractor.isCredentialAllowed(), new C12251(null));
        this.isNegativeButtonVisible = flowCombine6;
        this.isCancelButtonVisible = FlowKt.combine(flowDistinctUntilChanged4, flowDistinctUntilChanged3, stateFlowAsStateFlow2, flowCombine6, flowCombine5, new C12181(null));
        this.isBiometricButtonCancel = FlowKt.combine(flowDistinctUntilChanged4, flowDistinctUntilChanged3, stateFlowAsStateFlow2, promptSelectorInteractor.isCredentialAllowed(), new AnonymousClass1(5, null));
        this.isTryAgainButtonVisible = FlowKt.combine(flowCombine3, modalities, new C12261(3, null));
        this.isCredentialButtonVisible = FlowKt.combine(flowDistinctUntilChanged4, flowDistinctUntilChanged3, stateFlowAsStateFlow2, promptSelectorInteractor.isCredentialAllowed(), promptViewModel$special$$inlined$combine$14, new C12211(null));
        this.history = new PromptHistoryImpl();
    }

    public static final int access$getHorizontalPadding(PromptViewModel promptViewModel, PromptSize promptSize, BiometricModalities biometricModalities, boolean z) {
        int i;
        promptViewModel.getClass();
        if (PromptSizeKt.isSmall(promptSize)) {
            i = promptViewModel.smallHorizontalGuidelinePadding;
        } else if (!biometricModalities.getHasUdfps()) {
            i = promptViewModel.mediumHorizontalGuidelinePadding;
        } else {
            if (!z) {
                return promptViewModel.udfpsHorizontalGuidelinePadding;
            }
            i = promptViewModel.udfpsHorizontalShorterGuidelinePadding;
        }
        return -i;
    }

    public static final void access$vibrateOnError(PromptViewModel promptViewModel) {
        promptViewModel.getClass();
        promptViewModel._hapticsToPlay.setValue(new HapticsToPlay.HapticConstant(10005, null));
    }

    public static /* synthetic */ void showAuthenticating$default(PromptViewModel promptViewModel, String str, int i) {
        if ((i & 1) != 0) {
            str = "";
        }
        promptViewModel.showAuthenticating(str, (i & 2) == 0);
    }

    public static /* synthetic */ Object showTemporaryError$default(PromptViewModel promptViewModel, String str, String str2, boolean z, Spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0 spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0, BiometricModality biometricModality, SuspendLambda suspendLambda, int i) {
        Function2 promptViewModel$$ExternalSyntheticLambda1 = spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0;
        if ((i & 8) != 0) {
            promptViewModel$$ExternalSyntheticLambda1 = new PromptViewModel$$ExternalSyntheticLambda1();
        }
        Function2 function2 = promptViewModel$$ExternalSyntheticLambda1;
        boolean z2 = (i & 16) != 0;
        if ((i & 32) != 0) {
            biometricModality = BiometricModality.None;
        }
        return promptViewModel.showTemporaryError(str, str2, z, function2, z2, biometricModality, suspendLambda);
    }

    public final void clearHaptics() {
        Object value;
        MutableStateFlow mutableStateFlow = this._hapticsToPlay;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, HapticsToPlay.None.INSTANCE));
    }

    public final void confirmAuthenticated() {
        PromptAuthState promptAuthState = (PromptAuthState) this._isAuthenticated.getValue();
        if (!promptAuthState.isAuthenticated) {
            Log.w(TAG, "Cannot confirm authenticated when not authenticated");
            return;
        }
        this._isAuthenticated.setValue(promptAuthState.asExplicitlyConfirmed());
        this._message.setValue(PromptMessage.Empty.INSTANCE);
        this._hapticsToPlay.setValue(new HapticsToPlay.HapticConstant(10004, null));
        Job job = this.messageJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.messageJob = null;
    }

    public final void ensureFingerprintHasStarted(boolean z) {
        if (this._fingerprintStartMode.getValue() == FingerprintStartMode.Pending) {
            this._fingerprintStartMode.setValue(z ? FingerprintStartMode.Delayed : FingerprintStartMode.Normal);
        }
    }

    public final Flow getCanTryAgainNow() {
        return this.canTryAgainNow;
    }

    public final Flow getContentView() {
        return this.contentView;
    }

    public final Context getContext$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.context;
    }

    public final Flow getCredentialKind() {
        return this.credentialKind;
    }

    public final Flow getCurrentView() {
        return this.currentView;
    }

    public final Flow getDescription() {
        return this.description;
    }

    public final Flow getFaceMode() {
        return this.faceMode;
    }

    public final Flow getFallbackShowing() {
        return this.fallbackShowing;
    }

    public final StateFlow getFingerprintStartMode() {
        return this.fingerprintStartMode;
    }

    public final Flow getGuidelineBounds() {
        return this.guidelineBounds;
    }

    public final StateFlow getHapticsToPlay() {
        return this.hapticsToPlay;
    }

    public final Flow getHasFingerBeenAcquired() {
        return this.hasFingerBeenAcquired;
    }

    public final Flow getHasFingerOnSensor() {
        return this.hasFingerOnSensor;
    }

    public final Flow getHideSensorIcon() {
        return this.hideSensorIcon;
    }

    public final PromptIconViewModel getIconViewModel() {
        return (PromptIconViewModel) this.iconViewModel$delegate.getValue();
    }

    public final Flow getLayoutState() {
        return this.layoutState;
    }

    public final Flow getLogoInfo() {
        return this.logoInfo;
    }

    public final Flow getMessage() {
        return this.message;
    }

    public final Flow getModalities() {
        return this.modalities;
    }

    public final Flow getNegativeButtonState() {
        return this.negativeButtonState;
    }

    public final Flow getNegativeButtonText() {
        return this.negativeButtonText;
    }

    public final Flow getPosition() {
        return this.position;
    }

    public final Flow getPositiveButtonState() {
        return this.positiveButtonState;
    }

    public final PromptFallbackViewModel getPromptFallbackViewModel() {
        return this.promptFallbackViewModel;
    }

    public final StateFlow getPromptKind() {
        return this.promptKind;
    }

    public final Flow getShowingError() {
        return this.showingError;
    }

    public final Flow getSize() {
        return this.size;
    }

    public final Flow getSubtitle() {
        return this.subtitle;
    }

    public final Flow getTitle() {
        return this.title;
    }

    public final BiometricPromptUdfpsAccessibilityOverlayViewModel getUdfpsAccessibilityOverlayViewModel() {
        return this.udfpsAccessibilityOverlayViewModel;
    }

    public final StateFlow getUdfpsOverlayParams() {
        return this.udfpsOverlayParams;
    }

    public final Flow getUsingFallbackAsNegative() {
        return this.usingFallbackAsNegative;
    }

    public final Flow isAuthenticated() {
        return this.isAuthenticated;
    }

    public final Flow isAuthenticating() {
        return this.isAuthenticating;
    }

    public final Flow isBiometricButtonCancel() {
        return this.isBiometricButtonCancel;
    }

    public final Flow isCancelButtonVisible() {
        return this.isCancelButtonVisible;
    }

    public final Flow isConfirmButtonVisible() {
        return this.isConfirmButtonVisible;
    }

    public final Flow isConfirmationRequired() {
        return this.isConfirmationRequired;
    }

    public final Flow isCredentialButtonVisible() {
        return this.isCredentialButtonVisible;
    }

    public final Flow isFallbackButtonVisible() {
        return this.isFallbackButtonVisible;
    }

    public final Flow isIconConfirmButton() {
        return this.isIconConfirmButton;
    }

    public final Flow isIconViewLoaded() {
        return this.isIconViewLoaded;
    }

    public final Flow isIndicatorMessageVisible() {
        return this.isIndicatorMessageVisible;
    }

    public final Flow isNegativeButtonVisible() {
        return this.isNegativeButtonVisible;
    }

    public final Flow isPendingConfirmation() {
        return this.isPendingConfirmation;
    }

    public final StateFlow isShadeInteracted() {
        return this.isShadeInteracted;
    }

    public final Flow isTryAgainButtonVisible() {
        return this.isTryAgainButtonVisible;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object needsExplicitConfirmation(com.android.systemui.biometrics.shared.model.BiometricModality r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.C12271
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$needsExplicitConfirmation$1 r0 = (com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.C12271) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$needsExplicitConfirmation$1 r0 = new com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$needsExplicitConfirmation$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.biometrics.shared.model.BiometricModality r5 = (com.android.systemui.biometrics.shared.model.BiometricModality) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.Flow r4 = r4.isConfirmationRequired
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r4, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r4 = r6.booleanValue()
            com.android.systemui.biometrics.shared.model.BiometricModality r6 = com.android.systemui.biometrics.shared.model.BiometricModality.Face
            if (r5 != r6) goto L54
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        L54:
            r4 = 0
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.needsExplicitConfirmation(com.android.systemui.biometrics.shared.model.BiometricModality, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final boolean onOverlayTouch(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this._isOverlayTouched.setValue(Boolean.TRUE);
            if (((PromptAuthState) this._isAuthenticated.getValue()).getNeedsUserConfirmation()) {
                confirmAuthenticated();
            }
            return true;
        }
        if (motionEvent.getActionMasked() != 1) {
            return false;
        }
        this._isOverlayTouched.setValue(Boolean.FALSE);
        return false;
    }

    public final void onSwitchToAuth() {
        ((PromptSelectorInteractorImpl) this.promptSelectorInteractor).onSwitchToAuth();
    }

    public final void onSwitchToCredential() {
        ((PromptSelectorInteractorImpl) this.promptSelectorInteractor).onSwitchToCredential();
    }

    public final void onSwitchToFallback() {
        ((PromptSelectorInteractorImpl) this.promptSelectorInteractor).onSwitchToFallback();
    }

    public final void setIsIconViewLoaded(boolean z) {
        this._isIconViewLoaded.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f7, code lost:
    
        if (showHelp(r13, r1) == r2) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object showAuthenticated(com.android.systemui.biometrics.shared.model.BiometricModality r13, long r14, java.lang.String r16, kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.showAuthenticated(com.android.systemui.biometrics.shared.model.BiometricModality, long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void showAuthenticating(String str, boolean z) {
        if (((PromptAuthState) this._isAuthenticated.getValue()).isAuthenticated) {
            Log.w(TAG, "Cannot show authenticating after authenticated");
            return;
        }
        this._isAuthenticating.setValue(Boolean.TRUE);
        this._isAuthenticated.setValue(new PromptAuthState(false, (BiometricModality) null, false, 14));
        this._message.setValue(StringsKt__StringsKt.isBlank(str) ? PromptMessage.Empty.INSTANCE : new PromptMessage.Help(str));
        if (z) {
            this._canTryAgainNow.setValue(Boolean.FALSE);
        }
        Job job = this.messageJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.messageJob = null;
    }

    public final Object showHelp(String str, Continuation continuation) {
        if (!((PromptAuthState) this._isAuthenticated.getValue()).isAuthenticated) {
            this._isAuthenticating.setValue(Boxing.boxBoolean(false));
            this._isAuthenticated.setValue(new PromptAuthState(false, (BiometricModality) null, false, 14));
        }
        this._message.setValue(!StringsKt__StringsKt.isBlank(str) ? new PromptMessage.Help(str) : PromptMessage.Empty.INSTANCE);
        this._forceMediumSize.setValue(Boxing.boxBoolean(true));
        Job job = this.messageJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.messageJob = null;
        return Unit.INSTANCE;
    }

    public final Object showTemporaryError(String str, String str2, boolean z, Function2 function2, boolean z2, BiometricModality biometricModality, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass3(z2, biometricModality, function2, str, str2, z, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final Object showTemporaryHelp(String str, String str2, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(str, str2, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
