package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileViewModel {
    private final Expandable expandable;
    private final TileSpec spec;
    private final Flow state = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new TileViewModel$state$1(this, null)), new TileViewModel$state$2(this, null))));
    private final QSTile tile;

    public TileViewModel(QSTile qSTile, TileSpec tileSpec, Expandable expandable) {
        this.tile = qSTile;
        this.spec = tileSpec;
        this.expandable = expandable;
    }

    public final TileSpec component2() {
        return this.spec;
    }

    public final Expandable component3() {
        return this.expandable;
    }

    public final TileViewModel copy(QSTile qSTile, TileSpec tileSpec, Expandable expandable) {
        return new TileViewModel(qSTile, tileSpec, expandable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileViewModel)) {
            return false;
        }
        TileViewModel tileViewModel = (TileViewModel) obj;
        return Intrinsics.areEqual(this.tile, tileViewModel.tile) && Intrinsics.areEqual(this.spec, tileViewModel.spec) && Intrinsics.areEqual(this.expandable, tileViewModel.expandable);
    }

    public final QSTile.State getCurrentState() {
        return this.tile.getState();
    }

    public final Expandable getExpandable() {
        return this.expandable;
    }

    public final TileSpec getSpec() {
        return this.spec;
    }

    public final Flow getState() {
        return this.state;
    }

    public final int hashCode() {
        return this.expandable.hashCode() + ((this.spec.hashCode() + (this.tile.hashCode() * 31)) * 31);
    }

    public final void mainClick(Expandable expandable) {
        this.tile.click(expandable);
    }

    public final void settingsClick(Expandable expandable) {
        this.tile.longClick(expandable);
    }

    public final void startListening(Object obj) {
        this.tile.setListening(obj, true);
    }

    public final void stopListening(Object obj) {
        this.tile.setListening(obj, false);
    }

    public String toString() {
        return "TileViewModel(tile=" + this.tile + ", spec=" + this.spec + ", expandable=" + this.expandable + ")";
    }

    public final void toggleClick() {
        this.tile.secondaryClick(null);
    }
}
