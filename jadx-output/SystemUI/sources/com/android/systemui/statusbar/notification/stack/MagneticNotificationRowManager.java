package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MagneticNotificationRowManager {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static /* synthetic */ void getEmpty$annotations() {
        }

        public final MagneticNotificationRowManager getEmpty() {
            return new MagneticNotificationRowManager$Companion$Empty$1();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SwipeInfoProvider {
        float getCurrentSwipeVelocity();
    }

    static MagneticNotificationRowManager getEmpty() {
        return Companion.getEmpty();
    }

    int getDetachDirection(ExpandableNotificationRow expandableNotificationRow);

    boolean isMagneticRowSwipedDismissible(ExpandableNotificationRow expandableNotificationRow, float f);

    void onDensityChange(float f);

    void onMagneticInteractionEnd(ExpandableNotificationRow expandableNotificationRow, boolean z, Float f);

    void reset();

    void resetRoundness();

    void setInfoProvider(SwipeInfoProvider swipeInfoProvider);

    void setMagneticAndRoundableTargets(ExpandableNotificationRow expandableNotificationRow, NotificationStackScrollLayout notificationStackScrollLayout, NotificationSectionsManager notificationSectionsManager);

    boolean setMagneticRowTranslation(ExpandableNotificationRow expandableNotificationRow, float f);
}
