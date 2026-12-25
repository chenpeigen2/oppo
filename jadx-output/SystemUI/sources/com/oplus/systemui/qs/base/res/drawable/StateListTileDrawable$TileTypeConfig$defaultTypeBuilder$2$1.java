package com.oplus.systemui.qs.base.res.drawable;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import com.oplus.systemui.qs.base.res.drawable.StateListTileDrawable;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.res.model.TileViewFlag;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StateListTileDrawable$TileTypeConfig$defaultTypeBuilder$2$1 implements QSDrawableBuilder {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateListTileDrawable.TileTypeConfig this$0;

    @Override // com.oplus.systemui.qs.base.res.model.QSDrawableBuilder
    public final Drawable build(View view, boolean z, Integer num) {
        switch (this.$r8$classId) {
            case 0:
                StateListDrawable stateListDrawable = new StateListDrawable();
                Context context = view.getContext();
                StateListTileDrawable.TileTypeConfig tileTypeConfig = this.this$0;
                stateListDrawable.addState(StateSet.WILD_CARD, AppCompatResources.getDrawable(context, tileTypeConfig.inactiveDrawableRes));
                return new StateListTileDrawable(tileTypeConfig.supportOutline, stateListDrawable);
            case 1:
                StateListDrawable stateListDrawable2 = new StateListDrawable();
                Context context2 = view.getContext();
                StateListTileDrawable.TileTypeConfig tileTypeConfig2 = this.this$0;
                stateListDrawable2.addState(StateSet.WILD_CARD, AppCompatResources.getDrawable(context2, tileTypeConfig2.activeDrawableRes));
                return new StateListTileDrawable(tileTypeConfig2.supportOutline, stateListDrawable2);
            default:
                StateListDrawable stateListDrawable3 = new StateListDrawable();
                Context context3 = view.getContext();
                StateListTileDrawable.TileTypeConfig tileTypeConfig3 = this.this$0;
                Drawable drawable = AppCompatResources.getDrawable(context3, tileTypeConfig3.activeDrawableRes);
                Drawable drawable2 = AppCompatResources.getDrawable(view.getContext(), tileTypeConfig3.inactiveDrawableRes);
                stateListDrawable3.addState(TileViewFlag.Active.getFlag(), drawable);
                stateListDrawable3.addState(TileViewFlag.Inoperable.getFlag(), drawable);
                stateListDrawable3.addState(StateSet.WILD_CARD, drawable2);
                return new StateListTileDrawable(tileTypeConfig3.supportOutline, stateListDrawable3);
        }
    }
}
