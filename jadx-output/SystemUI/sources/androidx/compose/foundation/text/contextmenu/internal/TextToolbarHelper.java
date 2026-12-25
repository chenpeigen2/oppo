package androidx.compose.foundation.text.contextmenu.internal;

import android.view.ActionMode;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextToolbarHelper {
    public static final TextToolbarHelper INSTANCE = new TextToolbarHelper();

    public final void invalidateContentRect(ActionMode actionMode) {
        TextToolbarHelperApi23.INSTANCE.invalidateContentRect(actionMode);
    }

    public final ActionMode startActionMode(View view, TextActionModeCallback textActionModeCallback) {
        return TextToolbarHelperApi23.INSTANCE.startActionMode(view, new FloatingTextActionModeCallback(textActionModeCallback), 1);
    }
}
