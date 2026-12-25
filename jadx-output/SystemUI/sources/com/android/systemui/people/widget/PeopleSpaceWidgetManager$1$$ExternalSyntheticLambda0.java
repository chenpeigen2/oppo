package com.android.systemui.people.widget;

import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import com.android.systemui.settings.UserTracker;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PeopleSpaceWidgetManager$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PeopleSpaceWidgetManager.AnonymousClass1 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        PeopleSpaceWidgetManager.AnonymousClass1 anonymousClass1 = this.f$0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        PeopleSpaceWidgetManager peopleSpaceWidgetManager = PeopleSpaceWidgetManager.this;
        UserTracker userTracker = peopleSpaceWidgetManager.mUserTracker;
        peopleSpaceWidgetManager.updateGeneratedPreviewForUser(userTracker.getUserHandle());
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "PeopleSpaceWidgetMgr", "onUserUnlocked " + userTracker.getUserId() + ", used " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }
}
