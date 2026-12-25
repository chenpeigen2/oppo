package com.android.wm.shell.hierarchy.properties;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.wm.shell.hierarchy.updates.HierarchyChangeFlags;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceState {
    private boolean isFolded;
    private KeyguardState keyguardState = KeyguardState.Unlocked;
    private OnFoldSetting onFoldSetting = OnFoldSetting.Sleep;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class KeyguardState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ KeyguardState[] $VALUES;
        public static final KeyguardState Unlocked = new KeyguardState("Unlocked", 0);
        public static final KeyguardState Locked = new KeyguardState("Locked", 1);
        public static final KeyguardState Occluded = new KeyguardState("Occluded", 2);

        private static final /* synthetic */ KeyguardState[] $values() {
            return new KeyguardState[]{Unlocked, Locked, Occluded};
        }

        static {
            KeyguardState[] keyguardStateArr$values = $values();
            $VALUES = keyguardStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(keyguardStateArr$values);
        }

        private KeyguardState(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static KeyguardState valueOf(String str) {
            return (KeyguardState) Enum.valueOf(KeyguardState.class, str);
        }

        public static KeyguardState[] values() {
            return (KeyguardState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnFoldSetting {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OnFoldSetting[] $VALUES;
        public static final OnFoldSetting StayAwake = new OnFoldSetting("StayAwake", 0);
        public static final OnFoldSetting SelectiveStayAwake = new OnFoldSetting("SelectiveStayAwake", 1);
        public static final OnFoldSetting Sleep = new OnFoldSetting("Sleep", 2);

        private static final /* synthetic */ OnFoldSetting[] $values() {
            return new OnFoldSetting[]{StayAwake, SelectiveStayAwake, Sleep};
        }

        static {
            OnFoldSetting[] onFoldSettingArr$values = $values();
            $VALUES = onFoldSettingArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(onFoldSettingArr$values);
        }

        private OnFoldSetting(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static OnFoldSetting valueOf(String str) {
            return (OnFoldSetting) Enum.valueOf(OnFoldSetting.class, str);
        }

        public static OnFoldSetting[] values() {
            return (OnFoldSetting[]) $VALUES.clone();
        }
    }

    public final void copyFrom(DeviceState deviceState) {
        this.keyguardState = deviceState.keyguardState;
        this.isFolded = deviceState.isFolded;
    }

    public final void diff(DeviceState deviceState, HierarchyChangeFlags hierarchyChangeFlags) {
        hierarchyChangeFlags.compareAndSet(this.keyguardState, deviceState.keyguardState, 204);
        hierarchyChangeFlags.compareAndSet(Boolean.valueOf(this.isFolded), Boolean.valueOf(deviceState.isFolded), 205);
    }

    public final KeyguardState getKeyguardState() {
        return this.keyguardState;
    }

    public final OnFoldSetting getOnFoldSetting() {
        return this.onFoldSetting;
    }

    public final boolean isFolded() {
        return this.isFolded;
    }

    public final void setFolded(boolean z) {
        this.isFolded = z;
    }

    public final void setKeyguardState(KeyguardState keyguardState) {
        this.keyguardState = keyguardState;
    }

    public final void setOnFoldSetting(OnFoldSetting onFoldSetting) {
        this.onFoldSetting = onFoldSetting;
    }

    public String toString() {
        KeyguardState keyguardState = this.keyguardState;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{keyguardState != KeyguardState.Unlocked ? FileProvider$$ExternalSyntheticOutline0.m("keyguard=", keyguardState.name()) : "", this.isFolded ? "isFolded" : ""});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, null, 63);
        return strJoinToString$default.length() > 0 ? "DEVICE ".concat(strJoinToString$default) : "";
    }
}
