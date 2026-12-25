package com.android.systemui.qs.tiles.impl.work.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.phone.ManagedProfileController;
import com.android.systemui.util.kotlin.ManagedProfileControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WorkModeTileDataInteractor implements QSTileDataInteractor {
    private final ManagedProfileController profileController;

    public WorkModeTileDataInteractor(ManagedProfileController managedProfileController) {
        this.profileController = managedProfileController;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return ManagedProfileControllerExtKt.getHasActiveWorkProfile(this.profileController);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        Flow hasActiveWorkProfile = ManagedProfileControllerExtKt.getHasActiveWorkProfile(this.profileController);
        WorkModeTileDataInteractor$tileData$$inlined$map$1 workModeTileDataInteractor$tileData$$inlined$map$1 = new WorkModeTileDataInteractor$tileData$$inlined$map$1();
        workModeTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = hasActiveWorkProfile;
        workModeTileDataInteractor$tileData$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return workModeTileDataInteractor$tileData$$inlined$map$1;
    }
}
