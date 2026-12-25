package com.android.systemui.common.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.common.data.repository.PackageChangeRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PackageChangeInteractor {
    private final PackageChangeRepository packageChangeRepository;
    private final SelectedUserInteractor userInteractor;

    public PackageChangeInteractor(PackageChangeRepository packageChangeRepository, SelectedUserInteractor selectedUserInteractor) {
        this.packageChangeRepository = packageChangeRepository;
        this.userInteractor = selectedUserInteractor;
    }

    public final Flow packageChanged(UserHandle userHandle, String str) {
        return Intrinsics.areEqual(userHandle, UserHandle.CURRENT) ? FlowKt.transformLatest(this.userInteractor.getSelectedUser(), new PackageChangeInteractor$packageChanged$$inlined$flatMapLatest$1(null, this, str)) : packageChangedInternal(userHandle, str);
    }

    public final PackageChangeInteractor$packageChangedInternal$$inlined$filter$1 packageChangedInternal(UserHandle userHandle, String str) {
        Flow flowPackageChanged = this.packageChangeRepository.packageChanged(userHandle);
        PackageChangeInteractor$packageChangedInternal$$inlined$filter$1 packageChangeInteractor$packageChangedInternal$$inlined$filter$1 = new PackageChangeInteractor$packageChangedInternal$$inlined$filter$1();
        packageChangeInteractor$packageChangedInternal$$inlined$filter$1.$this_unsafeTransform$inlined = flowPackageChanged;
        packageChangeInteractor$packageChangedInternal$$inlined$filter$1.$packageName$inlined = str;
        VarHandle.storeStoreFence();
        return packageChangeInteractor$packageChangedInternal$$inlined$filter$1;
    }
}
