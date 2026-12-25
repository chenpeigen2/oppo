package com.android.systemui.controls.management;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.android.systemui.controls.ControlInterface;
import com.android.systemui.controls.management.ControlsModel;
import com.android.systemui.utils.SafeIconLoader;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlAdapter extends RecyclerView.Adapter {
    public static final Companion Companion = new Companion();
    public final int currentUserId;
    public final float elevation;
    private ControlsModel model;
    private final SafeIconLoader safeIconLoader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int findMaxColumns(Resources resources) {
            int i;
            int integer = resources.getInteger(R.integer.controls_max_columns);
            int integer2 = resources.getInteger(R.integer.controls_max_columns_adjust_below_width_dp);
            TypedValue typedValue = new TypedValue();
            resources.getValue(R.dimen.controls_max_columns_adjust_above_font_scale, typedValue, true);
            float f = typedValue.getFloat();
            Configuration configuration = resources.getConfiguration();
            return (configuration.orientation != 1 || (i = configuration.screenWidthDp) == 0 || i > integer2 || configuration.fontScale < f) ? integer : integer - 1;
        }
    }

    /* renamed from: $r8$lambda$UFbrXOCx48L-zI1LNpds0fT0Bb4, reason: not valid java name */
    public static Unit m5687$r8$lambda$UFbrXOCx48LzI1LNpds0fT0Bb4(ControlAdapter controlAdapter, String str, boolean z) {
        ControlsModel controlsModel = controlAdapter.model;
        if (controlsModel != null) {
            controlsModel.changeFavoriteStatus(str, z);
        }
        return Unit.INSTANCE;
    }

    public ControlAdapter(float f, int i, SafeIconLoader safeIconLoader) {
        this.elevation = f;
        this.currentUserId = i;
        this.safeIconLoader = safeIconLoader;
    }

    public static final int findMaxColumns(Resources resources) {
        return Companion.findMaxColumns(resources);
    }

    public final void changeModel(ControlsModel controlsModel) {
        this.model = controlsModel;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ElementWrapper> elements;
        ControlsModel controlsModel = this.model;
        if (controlsModel == null || (elements = controlsModel.getElements()) == null) {
            return 0;
        }
        return elements.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        ControlsModel controlsModel = this.model;
        if (controlsModel == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Getting item type for null model");
            return 0;
        }
        ElementWrapper elementWrapper = controlsModel.getElements().get(i);
        if (elementWrapper instanceof ZoneNameWrapper) {
            return 0;
        }
        if ((elementWrapper instanceof ControlStatusWrapper) || (elementWrapper instanceof ControlInfoWrapper)) {
            return 1;
        }
        if (elementWrapper instanceof DividerWrapper) {
            return 2;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public void onBindViewHolder(Holder holder, int i, List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder((RecyclerView.ViewHolder) holder, i, list);
            return;
        }
        ControlsModel controlsModel = this.model;
        if (controlsModel != null) {
            Object obj = (ElementWrapper) controlsModel.getElements().get(i);
            if (obj instanceof ControlInterface) {
                holder.updateFavorite(((ControlInterface) obj).getFavorite());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public Holder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            return new ZoneHolder(layoutInflaterFrom.inflate(R.layout.controls_zone_header, viewGroup, false));
        }
        if (i != 1) {
            if (i == 2) {
                return new DividerHolder(layoutInflaterFrom.inflate(R.layout.controls_horizontal_divider_with_empty, viewGroup, false));
            }
            Path$$ExternalSyntheticBUOutline0.m$1(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Wrong viewType: "));
            return null;
        }
        View viewInflate = layoutInflaterFrom.inflate(R.layout.controls_base_item, viewGroup, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewInflate.getLayoutParams();
        marginLayoutParams.width = -1;
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.bottomMargin = 0;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        viewInflate.setElevation(this.elevation);
        viewInflate.setBackground(viewGroup.getContext().getDrawable(R.drawable.control_background_ripple));
        ControlsModel controlsModel = this.model;
        ControlsModel.MoveHelper moveHelper = controlsModel != null ? controlsModel.getMoveHelper() : null;
        SafeIconLoader safeIconLoader = this.safeIconLoader;
        ControlAdapter$$ExternalSyntheticLambda0 controlAdapter$$ExternalSyntheticLambda0 = new ControlAdapter$$ExternalSyntheticLambda0();
        controlAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return new ControlHolder(viewInflate, this.currentUserId, moveHelper, safeIconLoader, controlAdapter$$ExternalSyntheticLambda0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((Holder) viewHolder, i, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(Holder holder, int i) {
        ControlsModel controlsModel = this.model;
        if (controlsModel != null) {
            holder.bindData(controlsModel.getElements().get(i));
        }
    }
}
