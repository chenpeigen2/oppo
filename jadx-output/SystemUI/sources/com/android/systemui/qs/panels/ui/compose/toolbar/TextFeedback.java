package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.ui.Modifier;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TextFeedback {
    public static final TextFeedback INSTANCE = new TextFeedback();
    public static final String TAG = "text_feedback";

    public final Modifier tag(Modifier modifier) {
        return SysuiTestTagKt.sysuiResTag(modifier, TAG);
    }
}
