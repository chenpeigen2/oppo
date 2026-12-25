package com.android.systemui.statusbar.notification;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BundleInteractedEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BundleInteractedEvent[] $VALUES;
    public static final BundleInteractedEvent NOTIF_BUNDLE_COLLAPSED;
    public static final BundleInteractedEvent NOTIF_BUNDLE_DISMISSED;
    public static final BundleInteractedEvent NOTIF_BUNDLE_EXPANDED;
    private final int _id;

    static {
        BundleInteractedEvent bundleInteractedEvent = new BundleInteractedEvent("NOTIF_BUNDLE_DISMISSED", 0, 2264);
        NOTIF_BUNDLE_DISMISSED = bundleInteractedEvent;
        BundleInteractedEvent bundleInteractedEvent2 = new BundleInteractedEvent("NOTIF_BUNDLE_EXPANDED", 1, 2343);
        NOTIF_BUNDLE_EXPANDED = bundleInteractedEvent2;
        BundleInteractedEvent bundleInteractedEvent3 = new BundleInteractedEvent("NOTIF_BUNDLE_COLLAPSED", 2, 2344);
        NOTIF_BUNDLE_COLLAPSED = bundleInteractedEvent3;
        BundleInteractedEvent[] bundleInteractedEventArr = {bundleInteractedEvent, bundleInteractedEvent2, bundleInteractedEvent3};
        $VALUES = bundleInteractedEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bundleInteractedEventArr);
    }

    public BundleInteractedEvent(String str, int i, int i2) {
        this._id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BundleInteractedEvent valueOf(String str) {
        return (BundleInteractedEvent) Enum.valueOf(BundleInteractedEvent.class, str);
    }

    public static BundleInteractedEvent[] values() {
        return (BundleInteractedEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this._id;
    }
}
