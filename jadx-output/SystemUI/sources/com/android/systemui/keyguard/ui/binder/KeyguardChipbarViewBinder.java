package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.CoreStartable;
import com.android.systemui.deviceentry.domain.interactor.OccludingAppDeviceEntryInteractor;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardChipbarViewBinder implements CoreStartable {
    private static final String CHIPBAR_BIOMETRIC_MSG_ID = "occluding_app_device_entry_unlock_msg";
    public static final Companion Companion = new Companion();
    private final CoroutineScope applicationScope;
    private final ChipbarCoordinator chipbarCoordinator;
    private final OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardChipbarViewBinder(CoroutineScope coroutineScope, ChipbarCoordinator chipbarCoordinator, OccludingAppDeviceEntryInteractor occludingAppDeviceEntryInteractor) {
        this.applicationScope = coroutineScope;
        this.chipbarCoordinator = chipbarCoordinator;
        this.occludingAppDeviceEntryInteractor = occludingAppDeviceEntryInteractor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportFpUnlock()) {
            return;
        }
        BuildersKt.launch$default(this.applicationScope, null, null, new KeyguardChipbarViewBinder$handleBiometricMessagesOverOccludingApps$1(this, null), 3);
    }
}
