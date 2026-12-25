package com.oplus.systemui.inputmethod;

import android.content.DialogInterface;
import android.util.Slog;
import com.android.internal.inputmethod.IImeSwitcherMenu;
import com.android.systemui.inputmethod.shared.model.ImeSwitcherMenuModel;
import com.android.systemui.util.Assert;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ImeSwitcherMenuUiExtImpl$showCOUIDialog$builder$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ ImeSwitcherMenuModel $menuModel;
    public /* synthetic */ int $userId;
    public /* synthetic */ ImeSwitcherMenuUiExtImpl this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Assert.isMainThread();
        List<IImeSwitcherMenu.Item> items = this.$menuModel.getItems();
        if (i < 0 || i >= items.size()) {
            return;
        }
        IImeSwitcherMenu.Item item = items.get(i);
        Slog.d("ImeSwitcherMenuUiExt", "onClick: item = " + ((Object) item.imeName) + ", dialog = " + dialogInterface);
        this.this$0.repository.notifyImeAndSubtypeSelected(item.imeId, item.subtypeIndex, this.$userId);
    }
}
