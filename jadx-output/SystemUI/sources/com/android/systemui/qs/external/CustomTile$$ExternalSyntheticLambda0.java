package com.android.systemui.qs.external;

import android.os.RemoteException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CustomTile$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CustomTile f$0;

    public /* synthetic */ CustomTile$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        CustomTile customTile = this.f$0;
        switch (i) {
            case 0:
                customTile.updateDefaultTileAndIcon();
                break;
            default:
                try {
                    customTile.mService.onUnlockComplete();
                    break;
                } catch (RemoteException unused) {
                    return;
                }
        }
    }
}
