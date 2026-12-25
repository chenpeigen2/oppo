package com.android.systemui.media;

import com.android.systemui.keyguard.KeyguardSliceProvider;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationMediaManager$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ NotificationMediaManager f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationMediaManager notificationMediaManager = this.f$0;
        List list = this.f$1;
        int i = this.f$2;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((KeyguardSliceProvider) arrayList.get(i2)).onPrimaryMetadataOrStateChanged(notificationMediaManager.mMediaMetadata, i);
            i2++;
        }
    }
}
