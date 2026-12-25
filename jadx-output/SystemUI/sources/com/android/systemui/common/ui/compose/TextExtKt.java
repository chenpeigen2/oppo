package com.android.systemui.common.ui.compose;

import android.content.Context;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import com.android.systemui.common.shared.model.Text;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TextExtKt {
    public static final String load(Text text, Composer composer, int i) {
        String strStringResource;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1934441318, i, -1, "com.android.systemui.common.ui.compose.load (TextExt.kt:30)");
        }
        if (text instanceof Text.Loaded) {
            composer.startReplaceGroup(-722728822);
            composer.endReplaceGroup();
            strStringResource = ((Text.Loaded) text).getText();
        } else {
            if (!(text instanceof Text.Resource)) {
                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, -722730008);
            }
            composer.startReplaceGroup(-722727751);
            strStringResource = StringResources_androidKt.stringResource(((Text.Resource) text).getRes(), composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return strStringResource;
    }

    public static final AnnotatedString toAnnotatedString(Text text, Context context) {
        String strLoadText = Text.Companion.loadText(text, context);
        if (strLoadText != null) {
            return new AnnotatedString(strLoadText);
        }
        return null;
    }
}
