package com.android.systemui.globalactions.domain.interactor;

import android.app.ActivityManager;
import android.os.UserManager;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.globalactions.data.repository.GlobalActionsRepository;
import com.android.systemui.globalactions.shared.model.GlobalActionType;
import com.android.systemui.plugins.GlobalActions;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepository;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlobalActionsInteractor {
    private final Flow availableGlobalActions;
    private final CoroutineDispatcher bgDispatcher;
    private final GlobalActions.GlobalActionsManager globalActionsManager;
    private final StateFlow isVisible;
    private final GlobalActionsRepository repository;
    private final UserManager userManager;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.globalactions.domain.interactor.GlobalActionsInteractor$reboot$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $safeMode;
        int label;
        final /* synthetic */ GlobalActionsInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, GlobalActionsInteractor globalActionsInteractor, Continuation continuation) {
            super(2, continuation);
            this.$safeMode = z;
            this.this$0 = globalActionsInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$safeMode, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (ActivityManager.isUserAMonkey()) {
                return Boxing.boxBoolean(false);
            }
            if (this.$safeMode && GlobalActionsInteractor.access$isSafeBootRestricted(this.this$0)) {
                return Boxing.boxBoolean(false);
            }
            this.this$0.globalActionsManager.reboot(this.$safeMode);
            return Boxing.boxBoolean(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.globalactions.domain.interactor.GlobalActionsInteractor$shutdown$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13332 extends SuspendLambda implements Function2 {
        int label;

        public C13332(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GlobalActionsInteractor.this.new C13332(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13332) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (ActivityManager.isUserAMonkey()) {
                return Boxing.boxBoolean(false);
            }
            GlobalActionsInteractor.this.globalActionsManager.shutdown();
            return Boxing.boxBoolean(true);
        }
    }

    public GlobalActionsInteractor(CoroutineDispatcher coroutineDispatcher, GlobalActionsRepository globalActionsRepository, GlobalActions.GlobalActionsManager globalActionsManager, UserManager userManager, UserRepository userRepository, DeviceUnlockedInteractor deviceUnlockedInteractor, DeviceProvisioningInteractor deviceProvisioningInteractor) {
        this.bgDispatcher = coroutineDispatcher;
        this.repository = globalActionsRepository;
        this.globalActionsManager = globalActionsManager;
        this.userManager = userManager;
        this.userRepository = userRepository;
        this.isVisible = globalActionsRepository.isVisible();
        this.availableGlobalActions = FlowKt.combine(deviceProvisioningInteractor.isDeviceProvisioned(), deviceUnlockedInteractor.getDeviceUnlockStatus(), new GlobalActionsInteractor$availableGlobalActions$1(this, null));
    }

    public static final boolean access$isSafeBootRestricted(GlobalActionsInteractor globalActionsInteractor) {
        return globalActionsInteractor.userManager.hasUserRestrictionForUser("no_safe_boot", ((SelectedUserModel) globalActionsInteractor.userRepository.getSelectedUser().getValue()).getUserInfo().getUserHandle());
    }

    public final Flow getAvailableGlobalActions() {
        return this.availableGlobalActions;
    }

    public final List<GlobalActionType> getPossibleGlobalActions() {
        return this.repository.getPossibleGlobalActions();
    }

    public final StateFlow isVisible() {
        return this.isVisible;
    }

    public final void onDismissed() {
        this.repository.setVisible(false);
    }

    public final void onShown() {
        this.repository.setVisible(true);
    }

    public final Object reboot(boolean z, Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(z, this, null), continuation);
    }

    public final Object shutdown(Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new C13332(null), continuation);
    }
}
