package com.android.systemui.qs.tiles.base.shared.model;

import com.android.systemui.animation.Expandable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface QSTileUserAction {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Click implements QSTileUserAction {
        private final Expandable expandable;

        public Click(Expandable expandable) {
            this.expandable = expandable;
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction
        public Expandable getExpandable() {
            return this.expandable;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LongClick implements QSTileUserAction {
        private final Expandable expandable;

        public LongClick(Expandable expandable) {
            this.expandable = expandable;
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction
        public Expandable getExpandable() {
            return this.expandable;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ToggleClick implements QSTileUserAction {
        private final Expandable expandable;

        public ToggleClick(Expandable expandable) {
            this.expandable = expandable;
        }

        @Override // com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction
        public Expandable getExpandable() {
            return this.expandable;
        }
    }

    Expandable getExpandable();
}
