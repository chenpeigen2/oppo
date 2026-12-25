package com.android.systemui.common.data.repository;

import android.os.UserHandle;
import com.android.systemui.common.data.repository.PackageUpdateMonitor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PackageChangeRepositoryImpl implements PackageChangeRepository {
    private final Lazy monitor$delegate;
    private final PackageUpdateMonitor.Factory monitorFactory;
    private final Flow packageInstallSessionsForPrimaryUser;

    public PackageChangeRepositoryImpl(PackageInstallerMonitor packageInstallerMonitor, PackageUpdateMonitor.Factory factory) {
        this.monitorFactory = factory;
        PackageChangeRepositoryImpl$$ExternalSyntheticLambda0 packageChangeRepositoryImpl$$ExternalSyntheticLambda0 = new PackageChangeRepositoryImpl$$ExternalSyntheticLambda0();
        packageChangeRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.monitor$delegate = LazyKt__LazyJVMKt.lazy(packageChangeRepositoryImpl$$ExternalSyntheticLambda0);
        this.packageInstallSessionsForPrimaryUser = packageInstallerMonitor.getInstallSessionsForPrimaryUser();
    }

    private final PackageUpdateMonitor getMonitor() {
        return (PackageUpdateMonitor) this.monitor$delegate.getValue();
    }

    @Override // com.android.systemui.common.data.repository.PackageChangeRepository
    public Flow getPackageInstallSessionsForPrimaryUser() {
        return this.packageInstallSessionsForPrimaryUser;
    }

    @Override // com.android.systemui.common.data.repository.PackageChangeRepository
    public Flow packageChanged(UserHandle userHandle) {
        Flow packageChanged = getMonitor().getPackageChanged();
        PackageChangeRepositoryImpl$packageChanged$$inlined$filter$1 packageChangeRepositoryImpl$packageChanged$$inlined$filter$1 = new PackageChangeRepositoryImpl$packageChanged$$inlined$filter$1();
        packageChangeRepositoryImpl$packageChanged$$inlined$filter$1.$this_unsafeTransform$inlined = packageChanged;
        packageChangeRepositoryImpl$packageChanged$$inlined$filter$1.$user$inlined = userHandle;
        VarHandle.storeStoreFence();
        return packageChangeRepositoryImpl$packageChanged$$inlined$filter$1;
    }
}
