package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NewTilesAvailabilityInteractor {
    private final Map<String, QSTileAvailabilityInteractor> availabilityInteractors;
    private final Flow newTilesAvailable;

    public NewTilesAvailabilityInteractor(Map<String, QSTileAvailabilityInteractor> map, UserRepository userRepository) {
        this.availabilityInteractors = map;
        Flow flowSelectedUserInfo = userRepository.selectedUserInfo();
        NewTilesAvailabilityInteractor$special$$inlined$map$1 newTilesAvailabilityInteractor$special$$inlined$map$1 = new NewTilesAvailabilityInteractor$special$$inlined$map$1(0);
        newTilesAvailabilityInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowSelectedUserInfo;
        VarHandle.storeStoreFence();
        this.newTilesAvailable = LatestConflatedKt.flatMapLatestConflated(newTilesAvailabilityInteractor$special$$inlined$map$1, new NewTilesAvailabilityInteractor$newTilesAvailable$2(this, null));
    }

    public final Flow getNewTilesAvailable() {
        return this.newTilesAvailable;
    }
}
