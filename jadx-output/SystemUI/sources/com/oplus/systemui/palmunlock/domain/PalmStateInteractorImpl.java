package com.oplus.systemui.palmunlock.domain;

import com.oplus.systemui.palmunlock.data.PalmRepository;
import com.oplus.systemui.palmunlock.utils.CoroutineScopeProvider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PalmStateInteractorImpl implements PalmStateInteractor {
    private final Flow faceErrorByCancel;
    private final StateFlow isEnrolled;
    private final StateFlow isFillLightSwitchOn;
    private final StateFlow isFillLightValid;
    private final StateFlow isHandUpSwitchOn;
    private final StateFlow isHandUpValid;
    private final StateFlow isScreenOn;
    private final StateFlow isStayOnSwitchOn;
    private final StateFlow isStayOnValid;
    private final StateFlow isUnlockSwitchOn;
    private final StateFlow isUnlockValid;
    private final StateFlow palmHandUpUnlockEnableModel;

    public PalmStateInteractorImpl(PalmRepository palmRepository) {
        StateFlow palmStateModel = palmRepository.getPalmStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$1 = new PalmStateInteractorImpl$special$$inlined$map$1(0);
        palmStateInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = palmStateModel;
        VarHandle.storeStoreFence();
        CoroutineScopeProvider coroutineScopeProvider = CoroutineScopeProvider.INSTANCE;
        CoroutineScope mainScope = coroutineScopeProvider.getMainScope();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isUnlockSwitchOn = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$1, mainScope, eagerly, bool);
        StateFlow palmStateModel2 = palmRepository.getPalmStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$12 = new PalmStateInteractorImpl$special$$inlined$map$1(3);
        palmStateInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = palmStateModel2;
        VarHandle.storeStoreFence();
        this.isFillLightSwitchOn = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$12, coroutineScopeProvider.getMainScope(), companion.getEagerly(), bool);
        StateFlow palmStateModel3 = palmRepository.getPalmStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$13 = new PalmStateInteractorImpl$special$$inlined$map$1(4);
        palmStateInteractorImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = palmStateModel3;
        VarHandle.storeStoreFence();
        this.isStayOnSwitchOn = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$13, coroutineScopeProvider.getMainScope(), companion.getEagerly(), bool);
        StateFlow palmStateModel4 = palmRepository.getPalmStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$14 = new PalmStateInteractorImpl$special$$inlined$map$1(5);
        palmStateInteractorImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = palmStateModel4;
        VarHandle.storeStoreFence();
        this.isEnrolled = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$14, coroutineScopeProvider.getMainScope(), companion.getEagerly(), bool);
        StateFlow palmStateModel5 = palmRepository.getPalmStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$15 = new PalmStateInteractorImpl$special$$inlined$map$1(6);
        palmStateInteractorImpl$special$$inlined$map$15.$this_unsafeTransform$inlined = palmStateModel5;
        VarHandle.storeStoreFence();
        this.isHandUpSwitchOn = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$15, coroutineScopeProvider.getMainScope(), companion.getEagerly(), bool);
        StateFlow palmStateModel6 = palmRepository.getPalmStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$16 = new PalmStateInteractorImpl$special$$inlined$map$1(7);
        palmStateInteractorImpl$special$$inlined$map$16.$this_unsafeTransform$inlined = palmStateModel6;
        VarHandle.storeStoreFence();
        this.isUnlockValid = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$16, coroutineScopeProvider.getMainScope(), companion.getEagerly(), bool);
        StateFlow palmStateModel7 = palmRepository.getPalmStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$17 = new PalmStateInteractorImpl$special$$inlined$map$1(8);
        palmStateInteractorImpl$special$$inlined$map$17.$this_unsafeTransform$inlined = palmStateModel7;
        VarHandle.storeStoreFence();
        this.isFillLightValid = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$17, coroutineScopeProvider.getMainScope(), companion.getEagerly(), bool);
        StateFlow palmStateModel8 = palmRepository.getPalmStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$18 = new PalmStateInteractorImpl$special$$inlined$map$1(9);
        palmStateInteractorImpl$special$$inlined$map$18.$this_unsafeTransform$inlined = palmStateModel8;
        VarHandle.storeStoreFence();
        this.isStayOnValid = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$18, coroutineScopeProvider.getMainScope(), companion.getEagerly(), bool);
        StateFlow palmStateModel9 = palmRepository.getPalmStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$19 = new PalmStateInteractorImpl$special$$inlined$map$1(10);
        palmStateInteractorImpl$special$$inlined$map$19.$this_unsafeTransform$inlined = palmStateModel9;
        VarHandle.storeStoreFence();
        this.isHandUpValid = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$19, coroutineScopeProvider.getMainScope(), companion.getEagerly(), bool);
        this.faceErrorByCancel = palmRepository.getFaceErrorStateModel();
        StateFlow palmStateModel10 = palmRepository.getPalmStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$110 = new PalmStateInteractorImpl$special$$inlined$map$1(1);
        palmStateInteractorImpl$special$$inlined$map$110.$this_unsafeTransform$inlined = palmStateModel10;
        VarHandle.storeStoreFence();
        this.palmHandUpUnlockEnableModel = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$110, coroutineScopeProvider.getMainScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        StateFlow sysStateModel = palmRepository.getSysStateModel();
        PalmStateInteractorImpl$special$$inlined$map$1 palmStateInteractorImpl$special$$inlined$map$111 = new PalmStateInteractorImpl$special$$inlined$map$1(2);
        palmStateInteractorImpl$special$$inlined$map$111.$this_unsafeTransform$inlined = sysStateModel;
        VarHandle.storeStoreFence();
        this.isScreenOn = FlowKt.stateIn(palmStateInteractorImpl$special$$inlined$map$111, coroutineScopeProvider.getMainScope(), companion.getEagerly(), bool);
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public Flow getFaceErrorByCancel() {
        return this.faceErrorByCancel;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow getPalmHandUpUnlockEnableModel() {
        return this.palmHandUpUnlockEnableModel;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow isEnrolled() {
        return this.isEnrolled;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow isFillLightSwitchOn() {
        return this.isFillLightSwitchOn;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow isFillLightValid() {
        return this.isFillLightValid;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow isHandUpSwitchOn() {
        return this.isHandUpSwitchOn;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow isHandUpValid() {
        return this.isHandUpValid;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow isScreenOn() {
        return this.isScreenOn;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow isStayOnSwitchOn() {
        return this.isStayOnSwitchOn;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow isStayOnValid() {
        return this.isStayOnValid;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow isUnlockSwitchOn() {
        return this.isUnlockSwitchOn;
    }

    @Override // com.oplus.systemui.palmunlock.domain.PalmStateInteractor
    public StateFlow isUnlockValid() {
        return this.isUnlockValid;
    }
}
