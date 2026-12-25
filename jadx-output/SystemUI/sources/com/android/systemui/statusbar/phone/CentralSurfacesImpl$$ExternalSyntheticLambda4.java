package com.android.systemui.statusbar.phone;

import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.logging.UiEventLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda4 implements ColorExtractor.OnColorsChangedListener {
    public /* synthetic */ CentralSurfacesImpl f$0;

    public final void onColorsChanged(ColorExtractor colorExtractor, int i) {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
        centralSurfacesImpl.updateTheme();
    }
}
