package com.android.systemui.statusbar.notification;

import android.content.Intent;
import android.view.View;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface NotificationActivityStarter {
    void onDragSuccess(NotificationEntry notificationEntry);

    void onNotificationBubbleIconClicked(NotificationEntry notificationEntry);

    void onNotificationClicked(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow);

    void startNotificationGutsIntent(Intent intent, int i, ExpandableNotificationRow expandableNotificationRow);

    void startSettingsIntent(View view, SettingsIntent settingsIntent);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingsIntent {
        public static final Companion Companion = new Companion();
        private List<? extends Intent> backStack;
        private Integer cujType;
        private Intent targetIntent;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final SettingsIntent forModeSettings(String str, Integer num) {
                return new SettingsIntent(new Intent("android.settings.AUTOMATIC_ZEN_RULE_SETTINGS").putExtra("android.provider.extra.AUTOMATIC_ZEN_RULE_ID", str), (List<? extends Intent>) CollectionsKt__CollectionsJVMKt.listOf(new Intent("android.settings.ZEN_MODE_SETTINGS")), num);
            }

            public final SettingsIntent forModesSettings(Integer num) {
                return new SettingsIntent(new Intent("android.settings.ZEN_MODE_SETTINGS"), num, 2);
            }

            public final SettingsIntent forNotificationHistory(Integer num) {
                return new SettingsIntent(new Intent("android.settings.NOTIFICATION_HISTORY"), (List<? extends Intent>) CollectionsKt__CollectionsJVMKt.listOf(new Intent("android.settings.NOTIFICATION_SETTINGS")), num);
            }

            public final SettingsIntent forNotificationSettings(Integer num) {
                return new SettingsIntent(new Intent("android.settings.NOTIFICATION_SETTINGS"), num, 2);
            }
        }

        public /* synthetic */ SettingsIntent(Intent intent, Integer num, int i) {
            this(intent, (List<? extends Intent>) CollectionsKt__CollectionsKt.emptyList(), (i & 4) != 0 ? null : num);
        }

        public final Intent component1() {
            return this.targetIntent;
        }

        public final List<Intent> component2() {
            return this.backStack;
        }

        public final Integer component3() {
            return this.cujType;
        }

        public final SettingsIntent copy(Intent intent, List<? extends Intent> list, Integer num) {
            return new SettingsIntent(intent, list, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SettingsIntent)) {
                return false;
            }
            SettingsIntent settingsIntent = (SettingsIntent) obj;
            return Intrinsics.areEqual(this.targetIntent, settingsIntent.targetIntent) && Intrinsics.areEqual(this.backStack, settingsIntent.backStack) && Intrinsics.areEqual(this.cujType, settingsIntent.cujType);
        }

        public final List<Intent> getBackStack() {
            return this.backStack;
        }

        public final Integer getCujType() {
            return this.cujType;
        }

        public final Intent getTargetIntent() {
            return this.targetIntent;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.targetIntent.hashCode() * 31, 31, this.backStack);
            Integer num = this.cujType;
            return iM + (num == null ? 0 : num.hashCode());
        }

        public final void setBackStack(List<? extends Intent> list) {
            this.backStack = list;
        }

        public final void setCujType(Integer num) {
            this.cujType = num;
        }

        public final void setTargetIntent(Intent intent) {
            this.targetIntent = intent;
        }

        public String toString() {
            return "SettingsIntent(targetIntent=" + this.targetIntent + ", backStack=" + this.backStack + ", cujType=" + this.cujType + ")";
        }

        public SettingsIntent(Intent intent, List<? extends Intent> list, Integer num) {
            this.targetIntent = intent;
            this.backStack = list;
            this.cujType = num;
        }
    }
}
