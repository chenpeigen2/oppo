package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.content.Context;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EditableTileViewHolder$qsTileClickListener$1 implements OplusQSResizeableTileView.TileClickListener {
    public /* synthetic */ Context $context;
    public /* synthetic */ TileEditViewModel $viewModel;

    @Override // com.oplus.systemui.plugins.qs.customize.view.tile.OplusQSResizeableTileView.TileClickListener
    public final void tileOnClick(String str, QSTile.State state) {
        String str2 = state != null ? state.spec : null;
        if (str2 != null) {
            Pair<String, String> specSizeAndLoc = this.$viewModel.getSpecSizeAndLoc(str2);
            SeparateQSStatisicUtil.collectShortcutsCenterEvent(this.$context, str + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + ((Object) specSizeAndLoc.getFirst()), false, specSizeAndLoc.getSecond());
        }
    }
}
