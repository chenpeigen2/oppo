package com.android.systemui.supervision.data.repository;

import android.app.admin.DevicePolicyManager;
import android.app.role.RoleManager;
import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.supervision.data.model.SupervisionModel;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SupervisionRepositoryImpl implements SupervisionRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String LOG_TAG = "SupervisionRepository";
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private SupervisionModel currentModelForUser = new SupervisionModel(false, null, null, null, null);
    private final DevicePolicyManager devicePolicyManager;
    private final RoleManager roleManager;
    private final Flow supervision;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SupervisionRepositoryImpl(Provider provider, UserRepository userRepository, RoleManager roleManager, DevicePolicyManager devicePolicyManager, Context context, CoroutineDispatcher coroutineDispatcher) {
        this.roleManager = roleManager;
        this.devicePolicyManager = devicePolicyManager;
        this.context = context;
        this.backgroundDispatcher = coroutineDispatcher;
        this.supervision = FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(userRepository.selectedUserInfo(), new SupervisionRepositoryImpl$supervision$1(provider, this, null)), coroutineDispatcher);
    }

    public static final SupervisionModel access$createSupervisionMode(SupervisionRepositoryImpl supervisionRepositoryImpl, boolean z) {
        if (!z) {
            supervisionRepositoryImpl.getClass();
            return new SupervisionModel(false, null, null, null, null);
        }
        return new SupervisionModel(true, supervisionRepositoryImpl.context.getString(R.string.status_bar_supervision), supervisionRepositoryImpl.context.getDrawable(R.drawable.ic_pin_supervision), supervisionRepositoryImpl.context.getString(R.string.quick_settings_disclosure_parental_controls), supervisionRepositoryImpl.context.getString(R.string.monitoring_description_parental_controls));
    }

    @Override // com.android.systemui.supervision.data.repository.SupervisionRepository
    public Flow getSupervision() {
        return this.supervision;
    }
}
