package com.android.systemui.navigationbar;

import com.android.systemui.navigationbar.NavBarHelper;
import com.android.systemui.shared.rotation.RotationPolicyUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NavBarHelper$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ NavBarHelper$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NavBarHelper navBarHelper = (NavBarHelper) this.f$0;
                NavBarHelper.NavbarTaskbarStateUpdater navbarTaskbarStateUpdater = (NavBarHelper.NavbarTaskbarStateUpdater) this.f$1;
                Boolean boolIsRotationLocked = RotationPolicyUtil.isRotationLocked(navBarHelper.mContext);
                Executor executor = navBarHelper.mMainExecutor;
                NavBarHelper$$ExternalSyntheticLambda2 navBarHelper$$ExternalSyntheticLambda2 = new NavBarHelper$$ExternalSyntheticLambda2();
                navBarHelper$$ExternalSyntheticLambda2.f$0 = navBarHelper;
                navBarHelper$$ExternalSyntheticLambda2.f$1 = navbarTaskbarStateUpdater;
                navBarHelper$$ExternalSyntheticLambda2.f$2 = boolIsRotationLocked;
                VarHandle.storeStoreFence();
                executor.execute(navBarHelper$$ExternalSyntheticLambda2);
                break;
            default:
                ((NavBarHelper.AnonymousClass3) this.f$0).lambda$onRotationChanged$0((Boolean) this.f$1);
                break;
        }
    }
}
