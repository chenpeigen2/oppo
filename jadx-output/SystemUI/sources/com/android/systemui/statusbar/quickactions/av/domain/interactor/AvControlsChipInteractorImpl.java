package com.android.systemui.statusbar.quickactions.av.domain.interactor;

import android.app.AppOpsManager;
import android.app.IActivityManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.permission.PermissionManager;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shade.data.repository.PrivacyChipRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.statusbar.quickactions.av.shared.model.AvControlsChipModel;
import com.android.systemui.statusbar.quickactions.av.shared.model.SensorActivityModel;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AvControlsChipInteractorImpl implements AvControlsChipInteractor {
    private final Flow _sensorAccessList;
    private final StateFlow _sensorsState;
    private final IActivityManager activityManager;
    private final ActivityStarter activityStarter;
    private final AppIconProvider appIconProvider;
    private final AppOpsManager appOpsManager;
    private final CoroutineScope backgroundScope;
    private final CoroutineDispatcher bgDispatcher;
    private final StateFlow cameraBlocked;
    private final StateFlow isShowingAvChip;
    private final Flow isStatusBarModeFullScreen;
    private final StateFlow microphoneBlocked;
    private final StateFlow model;
    private final PackageManager packageManager;
    private final PermissionManager permissionManager;
    private final SelectedUserInteractor selectedUserInteractor;
    private final IndividualSensorPrivacyController sensorPrivacyController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BlockedSensorInfo {
        public final boolean cameraBlocked;
        public final boolean micBlocked;

        public BlockedSensorInfo(boolean z, boolean z2) {
            this.cameraBlocked = z;
            this.micBlocked = z2;
        }

        public final BlockedSensorInfo copy(boolean z, boolean z2) {
            return new BlockedSensorInfo(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BlockedSensorInfo)) {
                return false;
            }
            BlockedSensorInfo blockedSensorInfo = (BlockedSensorInfo) obj;
            return this.cameraBlocked == blockedSensorInfo.cameraBlocked && this.micBlocked == blockedSensorInfo.micBlocked;
        }

        public final boolean getCameraBlocked() {
            return this.cameraBlocked;
        }

        public final boolean getMicBlocked() {
            return this.micBlocked;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.micBlocked) + (Boolean.hashCode(this.cameraBlocked) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("BlockedSensorInfo(cameraBlocked=", ", micBlocked=", ")", this.cameraBlocked, this.micBlocked);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        AvControlsChipInteractorImpl create(CoroutineScope coroutineScope, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl$closeApp$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $packageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation continuation) {
            super(2, continuation);
            this.$packageName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AvControlsChipInteractorImpl.this.new AnonymousClass1(this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AvControlsChipInteractorImpl.this.activityManager.stopAppForUser(this.$packageName, AvControlsChipInteractorImpl.this.selectedUserInteractor.getSelectedUserId());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl$isShowingAvChip$1, reason: invalid class name and case insensitive filesystem */
    final class C16721 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            C16721 c16721 = new C16721(3, (Continuation) obj3);
            c16721.L$0 = (AvControlsChipModel) obj;
            c16721.Z$0 = zBooleanValue;
            return c16721.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AvControlsChipModel avControlsChipModel = (AvControlsChipModel) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SensorActivityModel sensorActivityModel = avControlsChipModel.getSensorActivityModel();
            boolean z2 = false;
            if (!(sensorActivityModel instanceof SensorActivityModel.Inactive)) {
                if (!(sensorActivityModel instanceof SensorActivityModel.Active)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                if (!z) {
                    z2 = true;
                }
            }
            return Boxing.boxBoolean(z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl$manageApp$1, reason: invalid class name and case insensitive filesystem */
    final class C16731 extends SuspendLambda implements Function2 {
        final /* synthetic */ Intent $navigationIntent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16731(Intent intent, Continuation continuation) {
            super(2, continuation);
            this.$navigationIntent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AvControlsChipInteractorImpl.this.new C16731(this.$navigationIntent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16731) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AvControlsChipInteractorImpl.this.activityStarter.startActivity(this.$navigationIntent, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl$openPrivacyDashboard$1, reason: invalid class name and case insensitive filesystem */
    final class C16741 extends SuspendLambda implements Function2 {
        int label;

        public C16741(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AvControlsChipInteractorImpl.this.new C16741(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16741) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            AvControlsChipInteractorImpl.this.activityStarter.startActivity(new Intent("android.intent.action.REVIEW_PERMISSION_USAGE"), true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl$setCameraBlocked$1, reason: invalid class name and case insensitive filesystem */
    final class C16751 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16751(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$value = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AvControlsChipInteractorImpl.this.new C16751(this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16751) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ((IndividualSensorPrivacyControllerImpl) AvControlsChipInteractorImpl.this.sensorPrivacyController).setSensorBlocked(5, 2, this.$value);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl$setMicrophoneBlocked$1, reason: invalid class name and case insensitive filesystem */
    final class C16761 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16761(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$value = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AvControlsChipInteractorImpl.this.new C16761(this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16761) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ((IndividualSensorPrivacyControllerImpl) AvControlsChipInteractorImpl.this.sensorPrivacyController).setSensorBlocked(5, 1, this.$value);
            return Unit.INSTANCE;
        }
    }

    public AvControlsChipInteractorImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, PrivacyChipRepository privacyChipRepository, StatusBarModePerDisplayRepository statusBarModePerDisplayRepository, IndividualSensorPrivacyController individualSensorPrivacyController, PermissionManager permissionManager, PackageManager packageManager, SelectedUserInteractor selectedUserInteractor, AppIconProvider appIconProvider, AppOpsManager appOpsManager, IActivityManager iActivityManager, ActivityStarter activityStarter) {
        this.backgroundScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.sensorPrivacyController = individualSensorPrivacyController;
        this.permissionManager = permissionManager;
        this.packageManager = packageManager;
        this.selectedUserInteractor = selectedUserInteractor;
        this.appIconProvider = appIconProvider;
        this.appOpsManager = appOpsManager;
        this.activityManager = iActivityManager;
        this.activityStarter = activityStarter;
        Flow flowScan = FlowKt.scan(FlowKt.callbackFlow(new AvControlsChipInteractorImpl$_sensorsState$1(this, null)), new BlockedSensorInfo(false, false), new AvControlsChipInteractorImpl$_sensorsState$2(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowScan, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new BlockedSensorInfo(false, false));
        this._sensorsState = stateFlowStateIn;
        Flow flowOnStart = FlowKt.onStart(FlowKt.callbackFlow(new AvControlsChipInteractorImpl$_sensorAccessList$1(this, null)), new AvControlsChipInteractorImpl$_sensorAccessList$2(2, null));
        AvControlsChipInteractorImpl$special$$inlined$map$1 avControlsChipInteractorImpl$special$$inlined$map$1 = new AvControlsChipInteractorImpl$special$$inlined$map$1();
        avControlsChipInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        avControlsChipInteractorImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(avControlsChipInteractorImpl$special$$inlined$map$1, coroutineDispatcher);
        this._sensorAccessList = flowFlowOn;
        AvControlsChipInteractorImpl$special$$inlined$map$2 avControlsChipInteractorImpl$special$$inlined$map$2 = new AvControlsChipInteractorImpl$special$$inlined$map$2(0);
        avControlsChipInteractorImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.cameraBlocked = FlowKt.stateIn(avControlsChipInteractorImpl$special$$inlined$map$2, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        AvControlsChipInteractorImpl$special$$inlined$map$2 avControlsChipInteractorImpl$special$$inlined$map$22 = new AvControlsChipInteractorImpl$special$$inlined$map$2(1);
        avControlsChipInteractorImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.microphoneBlocked = FlowKt.stateIn(avControlsChipInteractorImpl$special$$inlined$map$22, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.model = FlowKt.stateIn(FlowKt.combine(flowFlowOn, privacyChipRepository.getPrivacyItems(), new AvControlsChipInteractorImpl$model$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new AvControlsChipModel(SensorActivityModel.Inactive.INSTANCE, 2));
        Flow flowIsInFullscreenMode = statusBarModePerDisplayRepository.isInFullscreenMode();
        flowIsInFullscreenMode = flowIsInFullscreenMode == null ? FlowKt.flowOf(bool) : flowIsInFullscreenMode;
        this.isStatusBarModeFullScreen = flowIsInFullscreenMode;
        this.isShowingAvChip = FlowKt.stateIn(FlowKt.combine(getModel(), flowIsInFullscreenMode, new C16721(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public void closeApp(String str) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(str, null), 3);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public StateFlow getCameraBlocked() {
        return this.cameraBlocked;
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public StateFlow getMicrophoneBlocked() {
        return this.microphoneBlocked;
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public StateFlow getModel() {
        return this.model;
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public StateFlow isShowingAvChip() {
        return this.isShowingAvChip;
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public void manageApp(String str) {
        int selectedUserId = this.selectedUserInteractor.getSelectedUserId();
        Intent intent = new Intent("android.settings.APP_PERMISSIONS_SETTINGS");
        intent.putExtra("android.intent.extra.PACKAGE_NAME", str);
        intent.putExtra("android.intent.extra.USER", UserHandle.of(selectedUserId));
        BuildersKt.launch$default(this.backgroundScope, null, null, new C16731(intent, null), 3);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public final void openPrivacyDashboard() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new C16741(null), 3);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public void setCameraBlocked(boolean z) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new C16751(z, null), 3);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public void setMicrophoneBlocked(boolean z) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new C16761(z, null), 3);
    }
}
