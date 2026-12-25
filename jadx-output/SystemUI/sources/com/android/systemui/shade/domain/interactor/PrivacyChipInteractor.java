package com.android.systemui.shade.domain.interactor;

import com.android.systemui.privacy.AbstractOngoingPrivacyChip;
import com.android.systemui.privacy.PrivacyDialogController;
import com.android.systemui.privacy.PrivacyDialogControllerV2;
import com.android.systemui.shade.data.repository.PrivacyChipRepository;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyChipInteractor {
    private final CoroutineScope applicationScope;
    private final DeviceProvisionedController deviceProvisionedController;
    private final StateFlow isLocationIndicationEnabled;
    private final StateFlow isMicCameraIndicationEnabled;
    private final PrivacyDialogController privacyDialogController;
    private final PrivacyDialogControllerV2 privacyDialogControllerV2;
    private final StateFlow privacyItems;
    private final PrivacyChipRepository repository;
    private final ShadeDialogContextInteractor shadeDialogContextInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.domain.interactor.PrivacyChipInteractor$onPrivacyChipClicked$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AbstractOngoingPrivacyChip $privacyChip;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AbstractOngoingPrivacyChip abstractOngoingPrivacyChip, Continuation continuation) {
            super(2, continuation);
            this.$privacyChip = abstractOngoingPrivacyChip;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PrivacyChipInteractor.this.new AnonymousClass1(this.$privacyChip, continuation);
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
                PrivacyChipRepository privacyChipRepository = PrivacyChipInteractor.this.repository;
                this.label = 1;
                obj = privacyChipRepository.isSafetyCenterEnabled(this);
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
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            PrivacyChipInteractor privacyChipInteractor = PrivacyChipInteractor.this;
            if (zBooleanValue) {
                privacyChipInteractor.privacyDialogControllerV2.showDialog(PrivacyChipInteractor.this.shadeDialogContextInteractor.getContext(), this.$privacyChip);
            } else {
                privacyChipInteractor.privacyDialogController.showDialog(PrivacyChipInteractor.this.shadeDialogContextInteractor.getContext());
            }
            return Unit.INSTANCE;
        }
    }

    public PrivacyChipInteractor(CoroutineScope coroutineScope, PrivacyChipRepository privacyChipRepository, PrivacyDialogController privacyDialogController, PrivacyDialogControllerV2 privacyDialogControllerV2, DeviceProvisionedController deviceProvisionedController, ShadeDialogContextInteractor shadeDialogContextInteractor) {
        this.applicationScope = coroutineScope;
        this.repository = privacyChipRepository;
        this.privacyDialogController = privacyDialogController;
        this.privacyDialogControllerV2 = privacyDialogControllerV2;
        this.deviceProvisionedController = deviceProvisionedController;
        this.shadeDialogContextInteractor = shadeDialogContextInteractor;
        this.privacyItems = privacyChipRepository.getPrivacyItems();
        this.isMicCameraIndicationEnabled = privacyChipRepository.isMicCameraIndicationEnabled();
        this.isLocationIndicationEnabled = privacyChipRepository.isLocationIndicationEnabled();
    }

    public final CoroutineScope getApplicationScope() {
        return this.applicationScope;
    }

    public final StateFlow getPrivacyItems() {
        return this.privacyItems;
    }

    public final StateFlow isLocationIndicationEnabled() {
        return this.isLocationIndicationEnabled;
    }

    public final StateFlow isMicCameraIndicationEnabled() {
        return this.isMicCameraIndicationEnabled;
    }

    public final void onPrivacyChipClicked(AbstractOngoingPrivacyChip abstractOngoingPrivacyChip) {
        if (((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isDeviceProvisioned()) {
            BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(abstractOngoingPrivacyChip, null), 3);
        }
    }
}
