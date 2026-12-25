package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import java.lang.invoke.VarHandle;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HeadsUpAppearanceController$$ExternalSyntheticLambda1 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HeadsUpAppearanceController f$0;

    public /* synthetic */ HeadsUpAppearanceController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.$r8$classId;
        HeadsUpAppearanceController headsUpAppearanceController = this.f$0;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                boolean z = fFloatValue != headsUpAppearanceController.mExpandedHeight;
                headsUpAppearanceController.mExpandedHeight = fFloatValue;
                headsUpAppearanceController.mAppearFraction = fFloatValue2;
                if (z) {
                    Stream<NotificationEntry> allEntries = headsUpAppearanceController.mHeadsUpManager.getAllEntries();
                    HeadsUpAppearanceController$$ExternalSyntheticLambda2 headsUpAppearanceController$$ExternalSyntheticLambda2 = new HeadsUpAppearanceController$$ExternalSyntheticLambda2();
                    headsUpAppearanceController$$ExternalSyntheticLambda2.f$0 = headsUpAppearanceController;
                    VarHandle.storeStoreFence();
                    allEntries.forEach(headsUpAppearanceController$$ExternalSyntheticLambda2);
                    break;
                }
                break;
            default:
                ExpandableNotificationRow expandableNotificationRow = headsUpAppearanceController.mTrackedChild;
                headsUpAppearanceController.mTrackedChild = (ExpandableNotificationRow) obj;
                if (expandableNotificationRow != null) {
                    HeadsUpAppearanceController.updateHeader(expandableNotificationRow);
                    headsUpAppearanceController.updateHeadsUpAndPulsingRoundness(expandableNotificationRow);
                    break;
                }
                break;
        }
    }
}
