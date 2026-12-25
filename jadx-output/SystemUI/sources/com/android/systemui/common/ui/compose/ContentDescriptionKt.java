package com.android.systemui.common.ui.compose;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.systemui.common.shared.model.ContentDescription;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ContentDescriptionKt {
    public static final String load(ContentDescription contentDescription, Composer composer, int i) {
        String strStringResource;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(838940219, i, -1, "com.android.systemui.common.ui.compose.load (ContentDescription.kt:26)");
        }
        if (contentDescription instanceof ContentDescription.Loaded) {
            composer.startReplaceGroup(-1232296538);
            composer.endReplaceGroup();
            strStringResource = ((ContentDescription.Loaded) contentDescription).getDescription();
        } else {
            if (!(contentDescription instanceof ContentDescription.Resource)) {
                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, -1232298144);
            }
            composer.startReplaceGroup(-1232294802);
            strStringResource = StringResources_androidKt.stringResource(((ContentDescription.Resource) contentDescription).getRes(), composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return strStringResource;
    }
}
