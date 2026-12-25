package com.android.systemui.bouncer.data.repository;

import android.hardware.biometrics.BiometricSourceType;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BouncerMessageRepositoryImpl implements BouncerMessageRepository {
    private final MutableStateFlow _bouncerMessage;
    private final Flow bouncerMessage;
    private BiometricSourceType messageSource;

    public BouncerMessageRepositoryImpl() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new BouncerMessageModel(null, null));
        this._bouncerMessage = MutableStateFlow;
        this.bouncerMessage = MutableStateFlow;
    }

    @Override // com.android.systemui.bouncer.data.repository.BouncerMessageRepository
    public Flow getBouncerMessage() {
        return this.bouncerMessage;
    }

    @Override // com.android.systemui.bouncer.data.repository.BouncerMessageRepository
    public BiometricSourceType getMessageSource() {
        return this.messageSource;
    }

    @Override // com.android.systemui.bouncer.data.repository.BouncerMessageRepository
    public void setMessage(BouncerMessageModel bouncerMessageModel, BiometricSourceType biometricSourceType) {
        this._bouncerMessage.setValue(bouncerMessageModel);
        this.messageSource = biometricSourceType;
    }
}
