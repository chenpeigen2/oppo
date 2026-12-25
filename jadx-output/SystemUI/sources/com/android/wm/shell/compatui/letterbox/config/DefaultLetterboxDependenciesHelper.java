package com.android.wm.shell.compatui.letterbox.config;

import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.data.DesktopRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultLetterboxDependenciesHelper implements LetterboxDependenciesHelper {
    private final DesktopRepository desktopRepository;

    public DefaultLetterboxDependenciesHelper(DesktopRepository desktopRepository) {
        this.desktopRepository = desktopRepository;
    }

    public final DesktopRepository getDesktopRepository() {
        return this.desktopRepository;
    }

    @Override // com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper
    public boolean shouldSupportInputSurface(TransitionInfo.Change change) {
        return !this.desktopRepository.isAnyDeskActive(change.getEndDisplayId());
    }
}
