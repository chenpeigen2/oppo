package com.android.systemui.statusbar.quickactions.ime.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.inputmethod.data.repository.InputMethodRepository;
import com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.UserSetupInteractor;
import com.android.systemui.statusbar.quickactions.ime.shared.model.ImeIndicatorChipModel;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ImeIndicatorChipInteractor {
    private final StateFlow chipModel;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final DeviceProvisioningInteractor deviceProvisioningInteractor;
    private final InputMethodInteractor inputMethodInteractor;
    private final InputMethodRepository inputMethodRepository;
    private final Flow isUnlockedOrInSetup;
    private final CoroutineScope scope;
    private final SecureSettings secureSettings;
    private final UserLogoutInteractor userLogoutInteractor;
    private final UserRepository userRepository;
    private final UserSetupInteractor userSetupInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.ime.domain.interactor.ImeIndicatorChipInteractor$hideInputMethodPicker$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ImeIndicatorChipInteractor.this.new AnonymousClass1(this.$displayId, continuation);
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
                InputMethodRepository inputMethodRepository = ImeIndicatorChipInteractor.this.inputMethodRepository;
                int i2 = this.$displayId;
                this.label = 1;
                if (inputMethodRepository.hideInputMethodPicker(i2, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.quickactions.ime.domain.interactor.ImeIndicatorChipInteractor$toggleInputMethodPicker$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C16821 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16821(int i, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ImeIndicatorChipInteractor.this.new C16821(this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16821) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InputMethodRepository inputMethodRepository = ImeIndicatorChipInteractor.this.inputMethodRepository;
                int i2 = this.$displayId;
                this.label = 1;
                if (inputMethodRepository.toggleInputMethodPicker(true, 1, i2, this) == coroutine_suspended) {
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

    public ImeIndicatorChipInteractor(CoroutineScope coroutineScope, InputMethodInteractor inputMethodInteractor, InputMethodRepository inputMethodRepository, UserRepository userRepository, SecureSettings secureSettings, UserSetupInteractor userSetupInteractor, UserLogoutInteractor userLogoutInteractor, DeviceProvisioningInteractor deviceProvisioningInteractor, DeviceEntryInteractor deviceEntryInteractor) {
        this.scope = coroutineScope;
        this.inputMethodInteractor = inputMethodInteractor;
        this.inputMethodRepository = inputMethodRepository;
        this.userRepository = userRepository;
        this.secureSettings = secureSettings;
        this.userSetupInteractor = userSetupInteractor;
        this.userLogoutInteractor = userLogoutInteractor;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        Flow flowCombine = FlowKt.combine(userSetupInteractor.isUserSetUp(), userLogoutInteractor.isLogoutEnabled(), deviceProvisioningInteractor.isDeviceProvisioned(), deviceEntryInteractor.isDeviceEntered(), new ImeIndicatorChipInteractor$isUnlockedOrInSetup$1(5, null));
        this.isUnlockedOrInSetup = flowCombine;
        ImeIndicatorChipInteractor$special$$inlined$map$1 imeIndicatorChipInteractor$special$$inlined$map$1 = new ImeIndicatorChipInteractor$special$$inlined$map$1();
        imeIndicatorChipInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        imeIndicatorChipInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.chipModel = FlowKt.stateIn(FlowKt.transformLatest(imeIndicatorChipInteractor$special$$inlined$map$1, new ImeIndicatorChipInteractor$special$$inlined$flatMapLatest$1(null, this)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), new ImeIndicatorChipModel(false, null));
    }

    public final StateFlow getChipModel() {
        return this.chipModel;
    }

    public final void hideInputMethodPicker(int i) {
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(i, null), 3);
    }

    public final void toggleInputMethodPicker(int i) {
        BuildersKt.launch$default(this.scope, null, null, new C16821(i, null), 3);
    }
}
