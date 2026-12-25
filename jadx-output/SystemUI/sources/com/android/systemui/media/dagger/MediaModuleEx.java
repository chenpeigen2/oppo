package com.android.systemui.media.dagger;

import com.android.systemui.media.MediaSeedlingControlEx;
import com.android.systemui.media.controls.ui.MediaCarouselScrollHandlerExt;
import com.android.systemui.media.controls.ui.MediaControlPanelExt;
import com.android.systemui.media.controls.ui.MediaViewControllerExt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaModuleEx {
    static MediaCarouselScrollHandlerExt provideMediaCarouselScrollHandlerExt() {
        return new MediaCarouselScrollHandlerExt();
    }

    static MediaControlPanelExt provideMediaPanelExt() {
        return new MediaControlPanelExt();
    }

    static MediaSeedlingControlEx provideMediaSeedlingControlEx() {
        return new MediaSeedlingControlEx();
    }

    static MediaViewControllerExt provideMediaViewControllerExt() {
        return new MediaViewControllerExt();
    }
}
