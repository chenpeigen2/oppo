package com.android.systemui.desktop.dagger;

import android.content.Context;
import com.android.wm.shell.shared.desktopmode.DesktopState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DesktopModule {
    public final DesktopState provideDesktopState(Context context) {
        return DesktopState.Companion.fromContext(context);
    }
}
