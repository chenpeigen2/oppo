package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.notifcollection.CollectionReadyForBuildListener;
import com.android.systemui.util.Assert;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ NotifCollection f$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotifCollection notifCollection = this.f$0;
        CollectionReadyForBuildListener collectionReadyForBuildListener = notifCollection.mBuildListener;
        if (collectionReadyForBuildListener != null) {
            Collection collection = notifCollection.mReadOnlyNotificationSet;
            Assert.isMainThread();
            ShadeListBuilder shadeListBuilder = ((ShadeListBuilder.AnonymousClass1) collectionReadyForBuildListener).this$0;
            shadeListBuilder.mPendingEntries = new ArrayList(collection);
            shadeListBuilder.mLogger.logOnBuildList("asynchronousUpdate");
            shadeListBuilder.rebuildListIfBefore(1);
        }
    }
}
