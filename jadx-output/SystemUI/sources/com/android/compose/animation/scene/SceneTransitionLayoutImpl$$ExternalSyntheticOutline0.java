package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.res.StringResources_androidKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract /* synthetic */ class SceneTransitionLayoutImpl$$ExternalSyntheticOutline0 {
    public static String m(Composer composer, int i, int i2, Composer composer2, int i3) {
        composer.startReplaceGroup(i);
        String strStringResource = StringResources_androidKt.stringResource(i2, composer2, i3);
        composer.endReplaceGroup();
        return strStringResource;
    }
}
