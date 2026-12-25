package com.android.systemui.biometrics.data.repository;

import android.database.ContentObserver;
import android.os.Handler;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FaceUserSettingsRepositoryImpl implements FaceUserSettingsRepository {
    private MutableStateFlow _alwaysRequireConfirmationInApps;
    private final Flow alwaysRequireConfirmationInApps;
    private final Handler mainHandler;
    private final SecureSettings secureSettings;
    public final int userId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Empty implements FaceUserSettingsRepository {
        public static final Empty INSTANCE = new Empty();
        private static final Flow alwaysRequireConfirmationInApps = FlowKt.flowOf(Boolean.FALSE);

        @Override // com.android.systemui.biometrics.data.repository.FaceUserSettingsRepository
        public Flow getAlwaysRequireConfirmationInApps() {
            return alwaysRequireConfirmationInApps;
        }

        @Override // com.android.systemui.biometrics.data.repository.FaceUserSettingsRepository
        public int getUserId() {
            return -1;
        }
    }

    public FaceUserSettingsRepositoryImpl(int i, Handler handler, SecureSettings secureSettings) {
        this.userId = i;
        this.mainHandler = handler;
        this.secureSettings = secureSettings;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._alwaysRequireConfirmationInApps = MutableStateFlow;
        this.alwaysRequireConfirmationInApps = FlowKt.asStateFlow(MutableStateFlow);
    }

    @Override // com.android.systemui.biometrics.data.repository.FaceUserSettingsRepository
    public Flow getAlwaysRequireConfirmationInApps() {
        return this.alwaysRequireConfirmationInApps;
    }

    @Override // com.android.systemui.biometrics.data.repository.FaceUserSettingsRepository
    public int getUserId() {
        return this.userId;
    }

    public final void start() {
        MutableStateFlow mutableStateFlow = this._alwaysRequireConfirmationInApps;
        final SecureSettings secureSettings = this.secureSettings;
        final int userId = getUserId();
        final Handler handler = this.mainHandler;
        final FaceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0 faceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0 = new FaceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0();
        faceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0.f$0 = mutableStateFlow;
        VarHandle.storeStoreFence();
        secureSettings.registerContentObserverForUserSync("face_unlock_always_require_confirmation", false, new ContentObserver(handler) { // from class: com.android.systemui.biometrics.data.repository.FaceUserSettingsRepositoryKt$watch$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                faceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0.invoke(Boolean.valueOf(secureSettings.getIntForUser("face_unlock_always_require_confirmation", 0, userId) > 0));
            }
        }, userId);
        faceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0.invoke(Boolean.valueOf(secureSettings.getIntForUser("face_unlock_always_require_confirmation", 0, userId) > 0));
    }
}
