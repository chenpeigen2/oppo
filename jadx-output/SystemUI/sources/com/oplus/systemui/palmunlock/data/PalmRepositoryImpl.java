package com.oplus.systemui.palmunlock.data;

import android.content.Context;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.palmunlock.PalmEnrollManager;
import com.oplus.systemui.palmunlock.utils.CoroutineScopeProvider;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PalmRepositoryImpl implements PalmRepository {
    private static final String ACTION_GESTURE_PRESS_SLEEP = "oplus.intent.action.GESTURE_PRESS_SLEEP";
    public static final Companion Companion = new Companion();
    private static final String TAG = "PalmRepositoryImpl";
    private final SharedFlow faceErrorStateModel;
    private final StateFlow gesturePressSleepTimeStamp;
    private final SharedFlow handUpSensorTrigger;
    private final StateFlow lightSensorModel;
    private final StateFlow palmAcquireStateModel;
    private final PalmEnrollManager palmEnrollManager;
    private final StateFlow palmStateModel;
    private final StateFlow palmUnlockRunningStateModel;
    private final Flow selectedUserId;
    private final StateFlow sysStateModel;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PalmRepositoryImpl(Context context, PalmEnrollManager palmEnrollManager, UserRepository userRepository) {
        this.palmEnrollManager = palmEnrollManager;
        this.userRepository = userRepository;
        Flow flowSelectedUserInfo = userRepository.selectedUserInfo();
        PalmRepositoryImpl$special$$inlined$map$1 palmRepositoryImpl$special$$inlined$map$1 = new PalmRepositoryImpl$special$$inlined$map$1();
        palmRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowSelectedUserInfo;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(palmRepositoryImpl$special$$inlined$map$1);
        this.selectedUserId = flowDistinctUntilChanged;
        Flow flowTransformLatest = FlowKt.transformLatest(flowDistinctUntilChanged, new PalmRepositoryImpl$special$$inlined$flatMapLatest$1(null, this, context));
        CoroutineScopeProvider coroutineScopeProvider = CoroutineScopeProvider.INSTANCE;
        CoroutineScope mainScope = coroutineScopeProvider.getMainScope();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.palmStateModel = FlowKt.stateIn(flowTransformLatest, mainScope, companion.getEagerly(), getInitPalmState(userRepository.getSelectedUserInfo().id, context));
        this.sysStateModel = FlowKt.stateIn(FlowKt.transformLatest(flowDistinctUntilChanged, new PalmRepositoryImpl$special$$inlined$flatMapLatest$2(3, null)), coroutineScopeProvider.getMainScope(), companion.getEagerly(), new SysStateModel(false, false));
        this.handUpSensorTrigger = FlowKt.shareIn(FlowConflatedKt.conflatedCallbackFlow(new PalmRepositoryImpl$handUpSensorTrigger$1(context, null)), coroutineScopeProvider.getMainScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 1), 0);
        this.lightSensorModel = FlowKt.stateIn(FlowKt.callbackFlow(new PalmRepositoryImpl$lightSensorModel$1(context, null)), coroutineScopeProvider.getMainScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 1), Float.valueOf(-1.0f));
        this.palmAcquireStateModel = FlowKt.stateIn(FlowKt.callbackFlow(new PalmRepositoryImpl$palmAcquireStateModel$1(2, null)), coroutineScopeProvider.getMainScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 1), -1);
        this.palmUnlockRunningStateModel = FlowKt.stateIn(FlowKt.callbackFlow(new PalmRepositoryImpl$palmUnlockRunningStateModel$1(2, null)), coroutineScopeProvider.getMainScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 1), Boolean.FALSE);
        this.gesturePressSleepTimeStamp = FlowKt.stateIn(FlowKt.callbackFlow(new PalmRepositoryImpl$gesturePressSleepTimeStamp$1(2, null)), coroutineScopeProvider.getMainScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0L);
        this.faceErrorStateModel = FlowKt.shareIn(FlowConflatedKt.conflatedCallbackFlow(new PalmRepositoryImpl$faceErrorStateModel$1(2, null)), coroutineScopeProvider.getMainScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 1), 0);
    }

    @Override // com.oplus.systemui.palmunlock.data.PalmRepository
    public SharedFlow getFaceErrorStateModel() {
        return this.faceErrorStateModel;
    }

    @Override // com.oplus.systemui.palmunlock.data.PalmRepository
    public StateFlow getGesturePressSleepTimeStamp() {
        return this.gesturePressSleepTimeStamp;
    }

    @Override // com.oplus.systemui.palmunlock.data.PalmRepository
    public SharedFlow getHandUpSensorTrigger() {
        return this.handUpSensorTrigger;
    }

    public final PalmStateModel getInitPalmState(int i, Context context) {
        boolean z = AbsSettingsValueProxy.getSecureIntValue(context, "oplus_customize_palm_unlock_switch", -1) == 1;
        boolean z2 = AbsSettingsValueProxy.getSecureIntValue(context, "oplus_customize_gesture_wake_up", 1) == 1;
        boolean z3 = AbsSettingsValueProxy.getSecureIntValue(context, "oplus_customize_palm_unlock_screen_fill_light", -1) == 1;
        boolean z4 = AbsSettingsValueProxy.getSecureIntValue(context, "oplus_customize_palm_unlock_remain_unlock_switch", -1) == 1;
        boolean zIsPalmEnrolled = this.palmEnrollManager.isPalmEnrolled(i);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("getInitPalmState() called with: unlockSwitchEnabled = ", " , handUpSwitchEnabled = ", " , unlockFillLightSwitchEnabled = ", z, z2);
            KeyguardLogger$$ExternalSyntheticOutline0.m(" , stayOnSwitchEnabled = ", " , hasEnrolled = ", sbM, z3, z4);
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("PalmRepositoryImpl-->", "SystemUi--Keyguard", sbM, zIsPalmEnrolled);
        }
        return new PalmStateModel(z, z2, z4, z3, zIsPalmEnrolled);
    }

    @Override // com.oplus.systemui.palmunlock.data.PalmRepository
    public StateFlow getLightSensorModel() {
        return this.lightSensorModel;
    }

    @Override // com.oplus.systemui.palmunlock.data.PalmRepository
    public StateFlow getPalmAcquireStateModel() {
        return this.palmAcquireStateModel;
    }

    @Override // com.oplus.systemui.palmunlock.data.PalmRepository
    public StateFlow getPalmStateModel() {
        return this.palmStateModel;
    }

    @Override // com.oplus.systemui.palmunlock.data.PalmRepository
    public StateFlow getPalmUnlockRunningStateModel() {
        return this.palmUnlockRunningStateModel;
    }

    @Override // com.oplus.systemui.palmunlock.data.PalmRepository
    public StateFlow getSysStateModel() {
        return this.sysStateModel;
    }
}
