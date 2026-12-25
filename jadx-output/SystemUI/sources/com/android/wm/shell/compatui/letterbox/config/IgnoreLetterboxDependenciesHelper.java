package com.android.wm.shell.compatui.letterbox.config;

import android.window.TransitionInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class IgnoreLetterboxDependenciesHelper implements LetterboxDependenciesHelper {
    @Override // com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper
    public boolean shouldSupportInputSurface(TransitionInfo.Change change) {
        return true;
    }
}
