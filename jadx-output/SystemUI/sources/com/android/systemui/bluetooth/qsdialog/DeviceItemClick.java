package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceItemClick {
    private final View clickedView;
    private final DeviceItem deviceItem;
    private final Target target;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Target {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Target[] $VALUES;
        public static final Target ACTION_ICON;
        public static final Target ENTIRE_ROW;

        static {
            Target target = new Target("ENTIRE_ROW", 0);
            ENTIRE_ROW = target;
            Target target2 = new Target("ACTION_ICON", 1);
            ACTION_ICON = target2;
            Target[] targetArr = {target, target2};
            $VALUES = targetArr;
            $ENTRIES = EnumEntriesKt.enumEntries(targetArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Target valueOf(String str) {
            return (Target) Enum.valueOf(Target.class, str);
        }

        public static Target[] values() {
            return (Target[]) $VALUES.clone();
        }
    }

    public DeviceItemClick(DeviceItem deviceItem, View view, Target target) {
        this.deviceItem = deviceItem;
        this.clickedView = view;
        this.target = target;
    }

    public final DeviceItem component1() {
        return this.deviceItem;
    }

    public final View component2() {
        return this.clickedView;
    }

    public final Target component3() {
        return this.target;
    }

    public final DeviceItemClick copy(DeviceItem deviceItem, View view, Target target) {
        return new DeviceItemClick(deviceItem, view, target);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceItemClick)) {
            return false;
        }
        DeviceItemClick deviceItemClick = (DeviceItemClick) obj;
        return Intrinsics.areEqual(this.deviceItem, deviceItemClick.deviceItem) && Intrinsics.areEqual(this.clickedView, deviceItemClick.clickedView) && this.target == deviceItemClick.target;
    }

    public final View getClickedView() {
        return this.clickedView;
    }

    public final DeviceItem getDeviceItem() {
        return this.deviceItem;
    }

    public final Target getTarget() {
        return this.target;
    }

    public final int hashCode() {
        return this.target.hashCode() + ((this.clickedView.hashCode() + (this.deviceItem.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "DeviceItemClick(deviceItem=" + this.deviceItem + ", clickedView=" + this.clickedView + ", target=" + this.target + ")";
    }
}
