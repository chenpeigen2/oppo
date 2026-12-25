package com.google.android.setupdesign.data;

import android.os.RemoteException;
import com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RestoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ RestoreProgressRepository$serviceFlow$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                RestoreProgressRepository restoreProgressRepository = (RestoreProgressRepository) this.f$0;
                RestoreProgressRepository$serviceFlow$1$connection$1 restoreProgressRepository$serviceFlow$1$connection$1 = (RestoreProgressRepository$serviceFlow$1$connection$1) this.f$1;
                RestoreProgressRepository.logger.atInfo("Unbinding from RestoreProgressService");
                try {
                    try {
                        restoreProgressRepository.context.unbindService(restoreProgressRepository$serviceFlow$1$connection$1);
                    } catch (IllegalArgumentException e) {
                        RestoreProgressRepository.logger.w("Error while unbinding: " + e.getMessage());
                    }
                    return Unit.INSTANCE;
                } finally {
                    restoreProgressRepository.currentService.set(null);
                }
            default:
                IRestoreProgressService iRestoreProgressService = (IRestoreProgressService) this.f$0;
                RestoreProgressRepository$createRestoreProgressFlow$1$callback$1 restoreProgressRepository$createRestoreProgressFlow$1$callback$1 = (RestoreProgressRepository$createRestoreProgressFlow$1$callback$1) this.f$1;
                try {
                    RestoreProgressRepository.logger.atInfo("Unregistering AIDL callback");
                    iRestoreProgressService.unregisterCallbackForProgressUpdates(restoreProgressRepository$createRestoreProgressFlow$1$callback$1);
                } catch (RemoteException e2) {
                    RestoreProgressRepository.logger.w("Failed to unregister AIDL callback: " + e2.getMessage());
                }
                return Unit.INSTANCE;
        }
    }
}
