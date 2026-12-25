package com.oplus.pantaconnect.sdk.discovery;

import com.oplus.pantaconnect.agents.InternalDiscoverableDeviceLevel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DiscoverableDeviceLevelKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DiscoverableDeviceLevel.values().length];
            try {
                iArr[DiscoverableDeviceLevel.SAME_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DiscoverableDeviceLevel.ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final InternalDiscoverableDeviceLevel toInternalDiscoverableDeviceLevel(DiscoverableDeviceLevel discoverableDeviceLevel) {
        int i = WhenMappings.$EnumSwitchMapping$0[discoverableDeviceLevel.ordinal()];
        if (i == 1) {
            return InternalDiscoverableDeviceLevel.SAME_ACCOUNT_DEVICE;
        }
        if (i == 2) {
            return InternalDiscoverableDeviceLevel.ALL_DEVICE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
