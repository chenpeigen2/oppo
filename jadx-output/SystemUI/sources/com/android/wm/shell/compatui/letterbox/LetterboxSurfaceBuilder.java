package com.android.wm.shell.compatui.letterbox;

import android.view.SurfaceControl;
import com.android.wm.shell.dagger.WMSingleton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class LetterboxSurfaceBuilder {
    private final LetterboxConfiguration letterboxConfiguration;

    public LetterboxSurfaceBuilder(LetterboxConfiguration letterboxConfiguration) {
        this.letterboxConfiguration = letterboxConfiguration;
    }

    public static /* synthetic */ SurfaceControl createSurface$default(LetterboxSurfaceBuilder letterboxSurfaceBuilder, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, String str, String str2, SurfaceControl.Builder builder, int i, Object obj) {
        if ((i & 16) != 0) {
            builder = new SurfaceControl.Builder();
        }
        return letterboxSurfaceBuilder.createSurface(transaction, surfaceControl, str, str2, builder);
    }

    public final SurfaceControl createSurface(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, String str, String str2, SurfaceControl.Builder builder) {
        SurfaceControl surfaceControlBuild = builder.setName(str).setHidden(true).setColorLayer().setParent(surfaceControl).setCallsite(str2).build();
        transaction.setLayer(surfaceControlBuild, -10000).setColorSpaceAgnostic(surfaceControlBuild, true).setColor(surfaceControlBuild, this.letterboxConfiguration.getBackgroundColorRgbArray());
        return surfaceControlBuild;
    }
}
