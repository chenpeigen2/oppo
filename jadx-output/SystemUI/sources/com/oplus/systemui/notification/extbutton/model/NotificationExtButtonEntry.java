package com.oplus.systemui.notification.extbutton.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationExtButtonEntry {
    private final List<ExtButtonInfo> buttons;
    private final String prompt;

    public NotificationExtButtonEntry(String str, List<ExtButtonInfo> list) {
        this.prompt = str;
        this.buttons = list;
    }

    public final String component1() {
        return this.prompt;
    }

    public final List<ExtButtonInfo> component2() {
        return this.buttons;
    }

    public final NotificationExtButtonEntry copy(String str, List<ExtButtonInfo> list) {
        return new NotificationExtButtonEntry(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationExtButtonEntry)) {
            return false;
        }
        NotificationExtButtonEntry notificationExtButtonEntry = (NotificationExtButtonEntry) obj;
        return Intrinsics.areEqual(this.prompt, notificationExtButtonEntry.prompt) && Intrinsics.areEqual(this.buttons, notificationExtButtonEntry.buttons);
    }

    public final List<ExtButtonInfo> getButtons() {
        return this.buttons;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public final int hashCode() {
        return this.buttons.hashCode() + (this.prompt.hashCode() * 31);
    }

    public String toString() {
        return "NotificationExtButtonEntry(prompt=" + this.prompt + ", buttons=" + this.buttons + ")";
    }
}
