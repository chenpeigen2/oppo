package androidx.compose.foundation.text.contextmenu.internal;

import android.view.MenuItem;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem;
import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0 implements MenuItem.OnMenuItemClickListener {
    public /* synthetic */ TextContextMenuItem f$0;
    public /* synthetic */ AndroidTextContextMenuToolbarProvider.TextActionModeCallbackImpl f$1;

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        this.f$0.getOnClick().invoke(this.f$1.session);
        return true;
    }
}
