package com.android.keyguard;

import com.android.systemui.plugins.keyguard.ui.clocks.ThemeConfig;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ClockEventController$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        boolean z = this.f$0;
        ThemeConfig themeConfig = (ThemeConfig) obj;
        switch (i) {
        }
        return ThemeConfig.copy$default(themeConfig, z, null, 2, null);
    }
}
