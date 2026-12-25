package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.ui.platform.Clipboard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ClipboardPasteState {
    public boolean _hasClip;
    public boolean _hasText;
    private final Clipboard clipboard;

    public ClipboardPasteState(Clipboard clipboard) {
        this.clipboard = clipboard;
    }

    public final boolean getHasClip() {
        return this._hasClip;
    }

    public final boolean getHasText() {
        return this._hasText;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object update(kotlin.coroutines.Continuation r2) {
        /*
            r1 = this;
            androidx.compose.ui.platform.Clipboard r2 = r1.clipboard
            android.content.ClipboardManager r2 = r2.getNativeClipboard()
            boolean r2 = r2.hasPrimaryClip()
            r1._hasClip = r2
            if (r2 == 0) goto L24
            androidx.compose.ui.platform.Clipboard r2 = r1.clipboard
            android.content.ClipboardManager r2 = r2.getNativeClipboard()
            android.content.ClipDescription r2 = r2.getPrimaryClipDescription()
            if (r2 == 0) goto L24
            java.lang.String r0 = "text/*"
            boolean r2 = r2.hasMimeType(r0)
            r0 = 1
            if (r2 != r0) goto L24
            goto L25
        L24:
            r0 = 0
        L25:
            r1._hasText = r0
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.ClipboardPasteState.update(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
