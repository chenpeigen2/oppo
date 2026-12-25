package com.android.systemui.desktop;

import com.android.wm.shell.desktopmode.api.DesktopMode;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DesktopModeRepository$isDisplayInDesktopMode$1$1 implements Function {
    public /* synthetic */ int $displayId;
    public /* synthetic */ DesktopModeRepository this$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        boolean zIsDisplayInDesktopMode = ((DesktopMode) obj).isDisplayInDesktopMode(this.$displayId);
        this.this$0.displayDesktopState.put(Integer.valueOf(this.$displayId), Boolean.valueOf(zIsDisplayInDesktopMode));
        return Boolean.valueOf(zIsDisplayInDesktopMode);
    }
}
