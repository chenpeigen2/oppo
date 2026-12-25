package com.android.systemui.qs.tiles.base.ui.viewmodel;

import android.os.UserHandle;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StubQSTileViewModel implements QSTileViewModel {
    public static final StubQSTileViewModel INSTANCE = new StubQSTileViewModel();

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    /* renamed from: destroy, reason: merged with bridge method [inline-methods] */
    public Void mo6522destroy() {
        throw new IllegalStateException("Don't call stubs");
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    /* renamed from: forceUpdate, reason: merged with bridge method [inline-methods] */
    public Void mo6523forceUpdate() {
        throw new IllegalStateException("Don't call stubs");
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public QSTileConfig getConfig() {
        throw new IllegalStateException("Don't call stubs");
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public int getCurrentTileUser() {
        throw new IllegalStateException("Don't call stubs");
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public StateFlow getState() {
        throw new IllegalStateException("Don't call stubs");
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public /* bridge */ /* synthetic */ TileDetailsViewModel getTileDetailsViewModel() {
        return super.getTileDetailsViewModel();
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public StateFlow isAvailable() {
        throw new IllegalStateException("Don't call stubs");
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    /* renamed from: onActionPerformed, reason: merged with bridge method [inline-methods] */
    public Void mo6524onActionPerformed(QSTileUserAction qSTileUserAction) {
        throw new IllegalStateException("Don't call stubs");
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    /* renamed from: onUserChanged, reason: merged with bridge method [inline-methods] */
    public Void mo6525onUserChanged(UserHandle userHandle) {
        throw new IllegalStateException("Don't call stubs");
    }
}
