package com.oplus.keyguard.settings;

import com.android.systemui.controls.controller.ControlsController;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AffordanceActivity$SettingsFragment$shouldEnableHomeControl$1$hasFavorites$1 implements Function {
    public static final AffordanceActivity$SettingsFragment$shouldEnableHomeControl$1$hasFavorites$1 INSTANCE = new AffordanceActivity$SettingsFragment$shouldEnableHomeControl$1$hasFavorites$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Boolean.valueOf(((ControlsController) obj).getFavorites().size() > 0);
    }
}
