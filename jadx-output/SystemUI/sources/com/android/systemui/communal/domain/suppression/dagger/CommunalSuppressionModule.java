package com.android.systemui.communal.domain.suppression.dagger;

import android.os.UserHandle;
import com.android.systemui.communal.data.model.SuppressionReason;
import com.android.systemui.communal.domain.interactor.CarProjectionInteractor;
import com.android.systemui.communal.domain.interactor.CommunalAutoOpenInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.domain.suppression.FlowExtKt;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.user.domain.interactor.UserLockedInteractor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalSuppressionModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final Flow bindUserLockedSuppressor(UserLockedInteractor userLockedInteractor) {
            return FlowExtKt.mapToReasonIfNotAllowed(userLockedInteractor.isUserUnlocked(UserHandle.CURRENT), SuppressionReason.ReasonUserLocked.INSTANCE);
        }

        public final Flow provideAutoOpenSuppressor(CommunalAutoOpenInteractor communalAutoOpenInteractor) {
            return communalAutoOpenInteractor.getSuppressionReason();
        }

        public final Flow provideCarProjectionSuppressor(CarProjectionInteractor carProjectionInteractor) {
            return FlowExtKt.mapToReasonIfNotAllowed(BooleanFlowOperators.not(carProjectionInteractor.getProjectionActive()), SuppressionReason.ReasonCarProjection.INSTANCE);
        }

        public final Flow provideDevicePolicySuppressor(CommunalSettingsInteractor communalSettingsInteractor) {
            return FlowExtKt.mapToReasonIfNotAllowed(communalSettingsInteractor.getAllowedForCurrentUserByDevicePolicy(), SuppressionReason.ReasonDevicePolicy.INSTANCE);
        }

        public final Flow provideMainUserSuppressor(SelectedUserInteractor selectedUserInteractor) {
            Flow selectedUserInfo = selectedUserInteractor.getSelectedUserInfo();
            CommunalSuppressionModule$Companion$provideMainUserSuppressor$$inlined$map$1 communalSuppressionModule$Companion$provideMainUserSuppressor$$inlined$map$1 = new CommunalSuppressionModule$Companion$provideMainUserSuppressor$$inlined$map$1();
            communalSuppressionModule$Companion$provideMainUserSuppressor$$inlined$map$1.$this_unsafeTransform$inlined = selectedUserInfo;
            VarHandle.storeStoreFence();
            return FlowExtKt.mapToReasonIfNotAllowed(communalSuppressionModule$Companion$provideMainUserSuppressor$$inlined$map$1, SuppressionReason.ReasonSecondaryUser.INSTANCE);
        }

        public final Flow provideSettingDisabledSuppressor(CommunalSettingsInteractor communalSettingsInteractor) {
            return FlowExtKt.mapToReasonIfNotAllowed(communalSettingsInteractor.getSettingEnabledForCurrentUser(), SuppressionReason.ReasonSettingDisabled.INSTANCE);
        }
    }
}
