package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface EditAction {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AddTile implements EditAction {
        private final TileSpec tileSpec;

        public AddTile(TileSpec tileSpec) {
            this.tileSpec = tileSpec;
        }

        public final TileSpec component1() {
            return this.tileSpec;
        }

        public final AddTile copy(TileSpec tileSpec) {
            return new AddTile(tileSpec);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AddTile) && Intrinsics.areEqual(this.tileSpec, ((AddTile) obj).tileSpec);
        }

        public final TileSpec getTileSpec() {
            return this.tileSpec;
        }

        public final int hashCode() {
            return this.tileSpec.hashCode();
        }

        public String toString() {
            return "AddTile(tileSpec=" + this.tileSpec + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InsertTile implements EditAction {
        public final int position;
        private final TileSpec tileSpec;

        public InsertTile(TileSpec tileSpec, int i) {
            this.tileSpec = tileSpec;
            this.position = i;
        }

        public final TileSpec component1() {
            return this.tileSpec;
        }

        public final InsertTile copy(TileSpec tileSpec, int i) {
            return new InsertTile(tileSpec, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InsertTile)) {
                return false;
            }
            InsertTile insertTile = (InsertTile) obj;
            return Intrinsics.areEqual(this.tileSpec, insertTile.tileSpec) && this.position == insertTile.position;
        }

        public final int getPosition() {
            return this.position;
        }

        public final TileSpec getTileSpec() {
            return this.tileSpec;
        }

        public final int hashCode() {
            return Integer.hashCode(this.position) + (this.tileSpec.hashCode() * 31);
        }

        public String toString() {
            return "InsertTile(tileSpec=" + this.tileSpec + ", position=" + this.position + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoveTile implements EditAction {
        private final TileSpec tileSpec;

        public RemoveTile(TileSpec tileSpec) {
            this.tileSpec = tileSpec;
        }

        public final TileSpec component1() {
            return this.tileSpec;
        }

        public final RemoveTile copy(TileSpec tileSpec) {
            return new RemoveTile(tileSpec);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RemoveTile) && Intrinsics.areEqual(this.tileSpec, ((RemoveTile) obj).tileSpec);
        }

        public final TileSpec getTileSpec() {
            return this.tileSpec;
        }

        public final int hashCode() {
            return this.tileSpec.hashCode();
        }

        public String toString() {
            return "RemoveTile(tileSpec=" + this.tileSpec + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResetGrid implements EditAction {
        public static final ResetGrid INSTANCE = new ResetGrid();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetGrid);
        }

        public final int hashCode() {
            return 795686071;
        }

        public String toString() {
            return "ResetGrid";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResizeTile implements EditAction {
        private final TileSpec tileSpec;
        public final boolean toIcon;

        public ResizeTile(TileSpec tileSpec, boolean z) {
            this.tileSpec = tileSpec;
            this.toIcon = z;
        }

        public final TileSpec component1() {
            return this.tileSpec;
        }

        public final ResizeTile copy(TileSpec tileSpec, boolean z) {
            return new ResizeTile(tileSpec, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResizeTile)) {
                return false;
            }
            ResizeTile resizeTile = (ResizeTile) obj;
            return Intrinsics.areEqual(this.tileSpec, resizeTile.tileSpec) && this.toIcon == resizeTile.toIcon;
        }

        public final TileSpec getTileSpec() {
            return this.tileSpec;
        }

        public final boolean getToIcon() {
            return this.toIcon;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.toIcon) + (this.tileSpec.hashCode() * 31);
        }

        public String toString() {
            return "ResizeTile(tileSpec=" + this.tileSpec + ", toIcon=" + this.toIcon + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SetTiles implements EditAction {
        private final List<TileSpec> tileSpecs;

        /* JADX WARN: Multi-variable type inference failed */
        public SetTiles(List<? extends TileSpec> list) {
            this.tileSpecs = list;
        }

        public final List<TileSpec> component1() {
            return this.tileSpecs;
        }

        public final SetTiles copy(List<? extends TileSpec> list) {
            return new SetTiles(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetTiles) && Intrinsics.areEqual(this.tileSpecs, ((SetTiles) obj).tileSpecs);
        }

        public final List<TileSpec> getTileSpecs() {
            return this.tileSpecs;
        }

        public final int hashCode() {
            return this.tileSpecs.hashCode();
        }

        public String toString() {
            return MessageTemplateData$$ExternalSyntheticOutline0.m("SetTiles(tileSpecs=", this.tileSpecs, ")");
        }
    }
}
