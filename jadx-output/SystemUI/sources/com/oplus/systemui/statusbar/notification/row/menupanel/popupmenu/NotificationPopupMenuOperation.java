package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NotificationPopupMenuOperation {
    public boolean isCloseChannel;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Operation {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Operation[] $VALUES;
        public static final Operation CANCEL_NOTIFICATION_SILENT;
        public static final Operation CANCEL_NOTIFICATION_TOP;
        public static final Operation CLOSE_NOTIFICATION;
        public static final Operation NOTIFICATION_CHANNEL_SILENT;
        public static final Operation NOTIFICATION_SETTING;
        public static final Operation NOTIFICATION_SILENT;
        public static final Operation NOTIFICATION_SNOOZE;
        public static final Operation NOTIFICATION_TOP;
        public static final Operation NOTIFICATION_TO_ZOOM;

        static {
            Operation operation = new Operation("NOTIFICATION_TOP", 0);
            NOTIFICATION_TOP = operation;
            Operation operation2 = new Operation("CANCEL_NOTIFICATION_TOP", 1);
            CANCEL_NOTIFICATION_TOP = operation2;
            Operation operation3 = new Operation("NOTIFICATION_SILENT", 2);
            NOTIFICATION_SILENT = operation3;
            Operation operation4 = new Operation("NOTIFICATION_CHANNEL_SILENT", 3);
            NOTIFICATION_CHANNEL_SILENT = operation4;
            Operation operation5 = new Operation("NOTIFICATION_TO_ZOOM", 4);
            NOTIFICATION_TO_ZOOM = operation5;
            Operation operation6 = new Operation("NOTIFICATION_SNOOZE", 5);
            NOTIFICATION_SNOOZE = operation6;
            Operation operation7 = new Operation("CANCEL_NOTIFICATION_SILENT", 6);
            CANCEL_NOTIFICATION_SILENT = operation7;
            Operation operation8 = new Operation("NOTIFICATION_SETTING", 7);
            NOTIFICATION_SETTING = operation8;
            Operation operation9 = new Operation("CLOSE_NOTIFICATION", 8);
            CLOSE_NOTIFICATION = operation9;
            Operation[] operationArr = {operation, operation2, operation3, operation4, operation5, operation6, operation7, operation8, operation9};
            $VALUES = operationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(operationArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Operation valueOf(String str) {
            return (Operation) Enum.valueOf(Operation.class, str);
        }

        public static Operation[] values() {
            return (Operation[]) $VALUES.clone();
        }
    }

    public void doOperation(Operation operation, ExpandableNotificationRow expandableNotificationRow) {
    }

    public boolean isCloseChannel() {
        return this.isCloseChannel;
    }

    public boolean isJumpActivity(Operation operation) {
        return false;
    }

    public void setCloseChannel(boolean z) {
        this.isCloseChannel = z;
    }
}
