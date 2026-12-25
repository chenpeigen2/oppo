package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DeviceEntryIconViewModelKt {
    public static final DeviceEntryIconView.AccessibilityHintType toAccessibilityHintType(DeviceEntryIconView.IconType iconType) {
        int iOrdinal = iconType.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return DeviceEntryIconView.AccessibilityHintType.ENTER;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return DeviceEntryIconView.AccessibilityHintType.NONE;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        }
        return DeviceEntryIconView.AccessibilityHintType.BOUNCER;
    }
}
