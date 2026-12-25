package com.oplus.systemui.qs.base.res.drawable;

import android.graphics.Canvas;
import android.graphics.drawable.StateListDrawable;
import android.os.SystemClock;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.graphics.OplusPath;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.res.model.QSDrawableConfig;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StateListTileDrawable extends TileDrawableWrapper {
    private final OplusPath oplusPath;
    public final boolean supportOutline;

    public StateListTileDrawable(boolean z, StateListDrawable stateListDrawable) {
        super(stateListDrawable);
        this.supportOutline = z;
        this.oplusPath = new OplusPath(getPath());
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.supportOutline) {
            int iSave = canvas.save();
            try {
                canvas.clipPath(getPath());
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper, com.oplusos.systemui.common.outline.PathCornerDrawable
    public final void invalidatePath() {
        super.invalidatePath();
        if (this.supportOutline) {
            getPathProvider().updatePath(this, getPath(), this.oplusPath, ensureOplusPathAdapter());
            invalidateSelf();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TileTypeConfig implements QSDrawableConfig {
        public final int activeDrawableRes;
        private final Lazy defaultTypeBuilder$delegate;
        public final long id;
        public final int inactiveDrawableRes;
        private final Lazy staticTypeBgBuilder$delegate;
        private final Lazy stdTileTypeBuilder$delegate;
        public final boolean supportOutline;

        public TileTypeConfig(int i, int i2, boolean z, long j) {
            this.activeDrawableRes = i;
            this.inactiveDrawableRes = i2;
            this.supportOutline = z;
            this.id = j;
            StateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 stateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 = new StateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0(0);
            stateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.defaultTypeBuilder$delegate = LazyKt__LazyJVMKt.lazy(stateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0);
            StateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 stateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda02 = new StateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0(1);
            stateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            this.stdTileTypeBuilder$delegate = LazyKt__LazyJVMKt.lazy(stateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda02);
            StateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0 stateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda03 = new StateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda0(2);
            stateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda03.f$0 = this;
            VarHandle.storeStoreFence();
            this.staticTypeBgBuilder$delegate = LazyKt__LazyJVMKt.lazy(stateListTileDrawable$TileTypeConfig$$ExternalSyntheticLambda03);
        }

        public final TileTypeConfig copy(int i, int i2, boolean z, long j) {
            return new TileTypeConfig(i, i2, z, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TileTypeConfig)) {
                return false;
            }
            TileTypeConfig tileTypeConfig = (TileTypeConfig) obj;
            return this.activeDrawableRes == tileTypeConfig.activeDrawableRes && this.inactiveDrawableRes == tileTypeConfig.inactiveDrawableRes && this.supportOutline == tileTypeConfig.supportOutline && this.id == tileTypeConfig.id;
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public QSDrawableBuilder getDefaultTypeBuilder() {
            return (QSDrawableBuilder) this.defaultTypeBuilder$delegate.getValue();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getSepHighlightIconBgBuilder() {
            return super.getSepHighlightIconBgBuilder();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getSepHighlightTypeBuilder() {
            return super.getSepHighlightTypeBuilder();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getSepTileTypeBuilder() {
            return super.getSepTileTypeBuilder();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public QSDrawableBuilder getStaticTypeBgBuilder() {
            return (QSDrawableBuilder) this.staticTypeBgBuilder$delegate.getValue();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public /* bridge */ /* synthetic */ QSDrawableBuilder getStdHighLightTypeBuilder() {
            return super.getStdHighLightTypeBuilder();
        }

        @Override // com.oplus.systemui.qs.base.res.model.QSDrawableConfig
        public QSDrawableBuilder getStdTileTypeBuilder() {
            return (QSDrawableBuilder) this.stdTileTypeBuilder$delegate.getValue();
        }

        public final int hashCode() {
            return Long.hashCode(this.id) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.inactiveDrawableRes, Integer.hashCode(this.activeDrawableRes) * 31, 31), 31, this.supportOutline);
        }

        public String toString() {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("TileTypeConfig(activeDrawableRes=", this.activeDrawableRes, this.inactiveDrawableRes, ", inactiveDrawableRes=", ", supportOutline=");
            sbM.append(this.supportOutline);
            sbM.append(", id=");
            sbM.append(this.id);
            sbM.append(")");
            return sbM.toString();
        }

        public /* synthetic */ TileTypeConfig(int i, int i2, int i3, boolean z) {
            this(i, (i3 & 2) != 0 ? i : i2, z, SystemClock.uptimeMillis());
        }
    }
}
