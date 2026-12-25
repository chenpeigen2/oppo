package com.android.systemui.wallpapers.domain.presentation;

import android.view.Display;
import android.view.DisplayInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ProvisioningPresentationCompatibility {
    public static final ProvisioningPresentationCompatibility INSTANCE = new ProvisioningPresentationCompatibility();

    public final boolean isCompatibleForDisplay(Display display) {
        if (display.getDisplayId() == 0) {
            return false;
        }
        DisplayInfo displayInfo = new DisplayInfo();
        display.getDisplayInfo(displayInfo);
        return (displayInfo.flags & 4) != 4;
    }
}
