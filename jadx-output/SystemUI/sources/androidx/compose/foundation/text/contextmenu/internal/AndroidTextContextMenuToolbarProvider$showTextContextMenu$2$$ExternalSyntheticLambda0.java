package androidx.compose.foundation.text.contextmenu.internal;

import android.view.ActionMode;
import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AndroidTextContextMenuToolbarProvider f$0;
    public /* synthetic */ TextActionModeCallback f$1;
    public /* synthetic */ AndroidTextContextMenuToolbarProvider.TextContextMenuSessionImpl f$2;

    @Override // java.lang.Runnable
    public final void run() {
        AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider = this.f$0;
        TextActionModeCallback textActionModeCallback = this.f$1;
        AndroidTextContextMenuToolbarProvider.TextContextMenuSessionImpl textContextMenuSessionImpl = this.f$2;
        ActionMode actionModeStartActionMode = TextToolbarHelper.INSTANCE.startActionMode(androidTextContextMenuToolbarProvider.view, textActionModeCallback);
        Intrinsics.areEqual(androidTextContextMenuToolbarProvider.actionMode, actionModeStartActionMode);
        if (actionModeStartActionMode == null) {
            textContextMenuSessionImpl.close();
        }
    }
}
