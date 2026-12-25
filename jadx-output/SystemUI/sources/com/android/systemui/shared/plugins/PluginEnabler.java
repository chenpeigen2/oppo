package com.android.systemui.shared.plugins;

import android.content.ComponentName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PluginEnabler {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DisableReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DisableReason[] $VALUES;
        public static final Companion Companion;
        public static final DisableReason DISABLED_FROM_EXPLICIT_CRASH;
        public static final DisableReason DISABLED_FROM_SYSTEM_CRASH;
        public static final DisableReason DISABLED_INVALID_VERSION;
        public static final DisableReason DISABLED_MANUALLY;
        public static final DisableReason DISABLED_UNKNOWN;
        public static final DisableReason ENABLED;
        private static final Lazy valueMap$delegate;
        private final boolean autoEnable;
        private final int value;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            private final Map<Integer, DisableReason> getValueMap() {
                return (Map) DisableReason.valueMap$delegate.getValue();
            }

            public final DisableReason fromValue(int i) {
                DisableReason disableReason = getValueMap().get(Integer.valueOf(i));
                return disableReason == null ? DisableReason.DISABLED_UNKNOWN : disableReason;
            }
        }

        public static Map $r8$lambda$7hkUDphBYzQOI0wvhpHXHW3Ijvk() {
            EnumEntries entries = getEntries();
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(entries, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (Object obj : entries) {
                linkedHashMap.put(Integer.valueOf(((DisableReason) obj).value), obj);
            }
            return linkedHashMap;
        }

        static {
            DisableReason disableReason = new DisableReason(0, 0, "ENABLED", true);
            ENABLED = disableReason;
            DisableReason disableReason2 = new DisableReason(1, 1, "DISABLED_MANUALLY", false);
            DISABLED_MANUALLY = disableReason2;
            DisableReason disableReason3 = new DisableReason(2, 2, "DISABLED_INVALID_VERSION", true);
            DISABLED_INVALID_VERSION = disableReason3;
            DisableReason disableReason4 = new DisableReason(3, 3, "DISABLED_FROM_EXPLICIT_CRASH", true);
            DISABLED_FROM_EXPLICIT_CRASH = disableReason4;
            DisableReason disableReason5 = new DisableReason(4, 4, "DISABLED_FROM_SYSTEM_CRASH", true);
            DISABLED_FROM_SYSTEM_CRASH = disableReason5;
            DisableReason disableReason6 = new DisableReason(5, 100, "DISABLED_UNKNOWN", false);
            DISABLED_UNKNOWN = disableReason6;
            DisableReason[] disableReasonArr = {disableReason, disableReason2, disableReason3, disableReason4, disableReason5, disableReason6};
            $VALUES = disableReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(disableReasonArr);
            Companion = new Companion();
            valueMap$delegate = LazyKt__LazyJVMKt.lazy(new PluginEnabler$DisableReason$$ExternalSyntheticLambda0());
        }

        public DisableReason(int i, int i2, String str, boolean z) {
            this.value = i2;
            this.autoEnable = z;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static DisableReason valueOf(String str) {
            return (DisableReason) Enum.valueOf(DisableReason.class, str);
        }

        public static DisableReason[] values() {
            return (DisableReason[]) $VALUES.clone();
        }

        public final boolean getAutoEnable() {
            return this.autoEnable;
        }

        public final int getValue() {
            return this.value;
        }
    }

    DisableReason getDisableReason(ComponentName componentName);

    boolean isEnabled(ComponentName componentName);

    void setDisabled(ComponentName componentName, DisableReason disableReason);

    void setEnabled(ComponentName componentName);
}
