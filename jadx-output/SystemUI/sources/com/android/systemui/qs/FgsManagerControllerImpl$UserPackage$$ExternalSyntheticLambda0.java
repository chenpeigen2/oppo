package com.android.systemui.qs;

import com.android.systemui.qs.FgsManagerControllerImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ FgsManagerControllerImpl f$0;
    public /* synthetic */ FgsManagerControllerImpl.UserPackage f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FgsManagerControllerImpl fgsManagerControllerImpl = this.f$0;
        FgsManagerControllerImpl.UserPackage userPackage = this.f$1;
        return Integer.valueOf(fgsManagerControllerImpl.packageManager.getPackageUidAsUser(userPackage.packageName, userPackage.userId));
    }
}
