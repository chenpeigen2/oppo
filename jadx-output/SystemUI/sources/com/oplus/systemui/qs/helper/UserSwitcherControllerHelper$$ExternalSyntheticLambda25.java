package com.oplus.systemui.qs.helper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda25 implements Runnable {
    public /* synthetic */ UserSwitcherControllerHelper f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        UserSwitcherControllerHelper userSwitcherControllerHelper = this.f$0;
        userSwitcherControllerHelper.mUserInteractor.exitGuestUser(this.f$1, this.f$2, true);
    }
}
