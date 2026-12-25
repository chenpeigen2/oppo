package androidx.compose.foundation.text.selection;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DefaultTextSelectionColors_androidKt {
    private static final TextSelectionColors DefaultTextSelectionColors;

    static {
        long jColor = ColorKt.Color(4282550004L);
        DefaultTextSelectionColors = new TextSelectionColors(jColor, ColorKt.Color(Color.m3002getRedimpl(jColor), Color.m3001getGreenimpl(jColor), Color.m2999getBlueimpl(jColor), 0.4f, Color.m3000getColorSpaceimpl(jColor)));
    }

    public static final TextSelectionColors getDefaultTextSelectionColors() {
        return DefaultTextSelectionColors;
    }

    public static /* synthetic */ void getDefaultTextSelectionColors$annotations() {
    }
}
