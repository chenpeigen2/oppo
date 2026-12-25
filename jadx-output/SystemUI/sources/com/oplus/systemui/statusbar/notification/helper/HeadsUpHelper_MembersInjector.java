package com.oplus.systemui.statusbar.notification.helper;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.oplus.systemui.notification.envelope.EnvelopeHelper;
import dagger.Lazy;
import dagger.MembersInjector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class HeadsUpHelper_MembersInjector implements MembersInjector {
    public static void injectMDisplaySubComponentRepository(HeadsUpHelper headsUpHelper, PerDisplayRepository perDisplayRepository) {
        headsUpHelper.mDisplaySubComponentRepository = perDisplayRepository;
    }

    public static void injectMEnvelopeHelper(HeadsUpHelper headsUpHelper, EnvelopeHelper envelopeHelper) {
        headsUpHelper.mEnvelopeHelper = envelopeHelper;
    }

    public static void injectMNotificationCenterHelper(HeadsUpHelper headsUpHelper, NotificationCenterHelper notificationCenterHelper) {
        headsUpHelper.mNotificationCenterHelper = notificationCenterHelper;
    }

    public static void injectMNotificationDependOnKeyguard(HeadsUpHelper headsUpHelper, Lazy lazy) {
        headsUpHelper.mNotificationDependOnKeyguard = lazy;
    }

    public static void injectMShadeDisplaysRepository(HeadsUpHelper headsUpHelper, ShadeDisplaysRepository shadeDisplaysRepository) {
        headsUpHelper.mShadeDisplaysRepository = shadeDisplaysRepository;
    }

    public static void injectMSmallAppHelper(HeadsUpHelper headsUpHelper, SmallAppHelper smallAppHelper) {
        headsUpHelper.mSmallAppHelper = smallAppHelper;
    }
}
