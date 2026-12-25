package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.items.ItemHierarchy;
import com.google.android.setupdesign.util.ItemStyler;
import com.google.android.setupdesign.util.PartnerStyleHelper;
import com.google.android.setupdesign.view.HeaderRecyclerView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RecyclerItemAdapter extends RecyclerView.Adapter implements ItemHierarchy.Observer {
    public final boolean applyPartnerHeavyThemeResource;
    public Float groupCornerRadiusExternal;
    public final ItemHierarchy itemHierarchy;
    public ItemHierarchy.Observer observer;
    public RecyclerView recyclerView = null;
    public final boolean useFullDynamicColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.items.RecyclerItemAdapter$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ RecyclerItemAdapter this$0;
        public /* synthetic */ ItemViewHolder val$viewHolder;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.val$viewHolder.getItem();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnItemSelectedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PatchedLayerDrawable extends LayerDrawable {
        @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
        public final boolean getPadding(Rect rect) {
            if (super.getPadding(rect)) {
                return (rect.left == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == 0) ? false : true;
            }
            return false;
        }
    }

    public RecyclerItemAdapter(ItemHierarchy itemHierarchy, boolean z, boolean z2) {
        this.applyPartnerHeavyThemeResource = z;
        this.useFullDynamicColor = z2;
        this.itemHierarchy = itemHierarchy;
        ((AbstractItemHierarchy) itemHierarchy).observers.add(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemHierarchy.getCount();
    }

    public ItemHierarchy.Observer getItemHierarchyObserver() {
        return this.observer;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        int id;
        IItem itemAt = this.itemHierarchy.getItemAt(i);
        if (!(itemAt instanceof AbstractItem) || (id = ((AbstractItem) itemAt).getId()) <= 0) {
            return -1L;
        }
        return id;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.itemHierarchy.getItemAt(i).getLayoutResource();
    }

    public ItemHierarchy getRootItemHierarchy() {
        return this.itemHierarchy;
    }

    public final boolean isFirstItemOfGroup(int i) {
        if (i != 0) {
            if (!this.itemHierarchy.getItemAt(i - 1).isGroupDivider()) {
                return false;
            }
        }
        return true;
    }

    public final boolean isLastItemOfGroup(int i) {
        if (i != getItemCount() - 1) {
            if (!this.itemHierarchy.getItemAt(i + 1).isGroupDivider()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Drawable drawable;
        ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
        ItemHierarchy itemHierarchy = this.itemHierarchy;
        IItem itemAt = itemHierarchy.getItemAt(i);
        itemViewHolder.setEnabled(itemAt.isEnabled());
        itemViewHolder.setItem(itemAt);
        if (itemViewHolder.isRecyclable() != itemAt.isRecyclable()) {
            itemViewHolder.setIsRecyclable(itemAt.isRecyclable());
        }
        if (PartnerConfigHelper.isGlifExpressiveEnabled(itemViewHolder.itemView.getContext())) {
            View view = itemViewHolder.itemView;
            if (!"noBackground".equals(view.getTag()) && !itemHierarchy.getItemAt(i).isGroupDivider()) {
                Float f = this.groupCornerRadiusExternal;
                float fFloatValue = f != null ? f.floatValue() : PartnerConfigHelper.get(view.getContext()).getDimension(view.getContext(), PartnerConfig.CONFIG_ITEMS_GROUP_CORNER_RADIUS, 0.0f);
                TypedArray typedArrayObtainStyledAttributes = view.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.sudItemCornerRadius});
                float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
                Drawable background = view.getBackground();
                if (background instanceof LayerDrawable) {
                    LayerDrawable layerDrawable = (LayerDrawable) background;
                    if (layerDrawable.getNumberOfLayers() >= 2) {
                        Drawable drawable2 = layerDrawable.getDrawable(1);
                        if (isFirstItemOfGroup(i) && isLastItemOfGroup(i)) {
                            Context context = view.getContext();
                            IItem itemAt2 = itemHierarchy.getItemAt(i);
                            Resources.Theme theme = context.getTheme();
                            itemAt2.getClass();
                            TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(!(itemAt2 instanceof NonActionableItem) ? new int[]{R.attr.sudItemBackgroundSingle} : new int[]{R.attr.sudNonActionableItemBackgroundSingle});
                            drawable = typedArrayObtainStyledAttributes2.getDrawable(0);
                            typedArrayObtainStyledAttributes2.recycle();
                        } else if (isFirstItemOfGroup(i)) {
                            Context context2 = view.getContext();
                            IItem itemAt3 = itemHierarchy.getItemAt(i);
                            Resources.Theme theme2 = context2.getTheme();
                            itemAt3.getClass();
                            TypedArray typedArrayObtainStyledAttributes3 = theme2.obtainStyledAttributes(!(itemAt3 instanceof NonActionableItem) ? new int[]{R.attr.sudItemBackgroundFirst} : new int[]{R.attr.sudNonActionableItemBackgroundFirst});
                            drawable = typedArrayObtainStyledAttributes3.getDrawable(0);
                            typedArrayObtainStyledAttributes3.recycle();
                        } else if (isLastItemOfGroup(i)) {
                            Context context3 = view.getContext();
                            IItem itemAt4 = itemHierarchy.getItemAt(i);
                            Resources.Theme theme3 = context3.getTheme();
                            itemAt4.getClass();
                            TypedArray typedArrayObtainStyledAttributes4 = theme3.obtainStyledAttributes(!(itemAt4 instanceof NonActionableItem) ? new int[]{R.attr.sudItemBackgroundLast} : new int[]{R.attr.sudNonActionableItemBackgroundLast});
                            drawable = typedArrayObtainStyledAttributes4.getDrawable(0);
                            typedArrayObtainStyledAttributes4.recycle();
                        } else {
                            Context context4 = view.getContext();
                            IItem itemAt5 = itemHierarchy.getItemAt(i);
                            Resources.Theme theme4 = context4.getTheme();
                            itemAt5.getClass();
                            TypedArray typedArrayObtainStyledAttributes5 = theme4.obtainStyledAttributes(!(itemAt5 instanceof NonActionableItem) ? new int[]{R.attr.sudItemBackground} : new int[]{R.attr.sudNonActionableItemBackground});
                            drawable = typedArrayObtainStyledAttributes5.getDrawable(0);
                            typedArrayObtainStyledAttributes5.recycle();
                        }
                        if (drawable instanceof GradientDrawable) {
                            float f2 = isFirstItemOfGroup(i) ? fFloatValue : dimension;
                            if (!isLastItemOfGroup(i)) {
                                fFloatValue = dimension;
                            }
                            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                            gradientDrawable.setCornerRadii(new float[]{f2, f2, f2, f2, fFloatValue, fFloatValue, fFloatValue, fFloatValue});
                            view.setBackgroundDrawable(new PatchedLayerDrawable(new Drawable[]{gradientDrawable, drawable2}));
                            view.setClipToOutline(true);
                            view.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                        }
                    }
                }
            }
            View view2 = itemViewHolder.itemView;
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView instanceof HeaderRecyclerView ? ((HeaderRecyclerView) recyclerView).shouldApplyAdditionalMargin : false) {
                Logger logger = ItemStyler.LOG;
                if (view2 != null) {
                    Context context5 = view2.getContext();
                    PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context5);
                    PartnerConfig partnerConfig = PartnerConfig.CONFIG_LAYOUT_MARGIN_START;
                    boolean zIsPartnerConfigAvailable = partnerConfigHelper.isPartnerConfigAvailable(partnerConfig);
                    PartnerConfigHelper partnerConfigHelper2 = PartnerConfigHelper.get(context5);
                    PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_LAYOUT_MARGIN_END;
                    boolean zIsPartnerConfigAvailable2 = partnerConfigHelper2.isPartnerConfigAvailable(partnerConfig2);
                    if (PartnerStyleHelper.shouldApplyPartnerResource(view2) && ((zIsPartnerConfigAvailable || zIsPartnerConfigAvailable2) && (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams))) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int dimension2 = zIsPartnerConfigAvailable ? (int) PartnerConfigHelper.get(context5).getDimension(context5, partnerConfig, 0.0f) : marginLayoutParams.leftMargin;
                        int dimension3 = zIsPartnerConfigAvailable2 ? (int) PartnerConfigHelper.get(context5).getDimension(context5, partnerConfig2, 0.0f) : marginLayoutParams.rightMargin;
                        marginLayoutParams.setMargins(dimension2, marginLayoutParams.topMargin, dimension3, marginLayoutParams.bottomMargin);
                        marginLayoutParams.setMarginStart(dimension2);
                        marginLayoutParams.setMarginEnd(dimension3);
                    }
                }
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                marginLayoutParams2.setMarginStart(0);
                marginLayoutParams2.setMarginEnd(0);
                view2.setLayoutParams(marginLayoutParams2);
            }
        }
        if (itemAt instanceof Item) {
            if (isFirstItemOfGroup(i) && isLastItemOfGroup(i)) {
                ((Item) itemAt).setFocusIndicatorShape(ItemStyler.FocusIndicatorShape.ROUNDED_RECTANGLE);
            } else if (isFirstItemOfGroup(i)) {
                ((Item) itemAt).setFocusIndicatorShape(ItemStyler.FocusIndicatorShape.TOP_ROUNDED_RECTANGLE);
            } else if (isLastItemOfGroup(i)) {
                ((Item) itemAt).setFocusIndicatorShape(ItemStyler.FocusIndicatorShape.BOTTOM_ROUNDED_RECTANGLE);
            } else {
                ((Item) itemAt).setFocusIndicatorShape(ItemStyler.FocusIndicatorShape.RECTANGLE);
            }
        }
        itemAt.onBindView(itemViewHolder.itemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Drawable background;
        View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, i, viewGroup, false);
        ItemViewHolder itemViewHolder = new ItemViewHolder(viewM);
        if (!TextUtils.equals("noBackground", String.valueOf(viewM.getTag()))) {
            TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes(R$styleable.SudRecyclerItemAdapter);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
            if (drawable == null) {
                drawable = typedArrayObtainStyledAttributes.getDrawable(2);
                background = null;
            } else {
                background = viewM.getBackground();
                if (background == null) {
                    background = (!this.applyPartnerHeavyThemeResource || this.useFullDynamicColor) ? typedArrayObtainStyledAttributes.getDrawable(0) : new ColorDrawable(PartnerConfigHelper.get(viewM.getContext()).getColor(viewM.getContext(), PartnerConfig.CONFIG_LAYOUT_BACKGROUND_COLOR));
                }
            }
            if (drawable == null || background == null) {
                Log.e("RecyclerItemAdapter", "Cannot resolve required attributes. selectableItemBackground=" + drawable + " background=" + background);
            } else {
                viewM.setBackgroundDrawable(new PatchedLayerDrawable(new Drawable[]{background, drawable}));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$viewHolder = itemViewHolder;
        VarHandle.storeStoreFence();
        viewM.setOnClickListener(anonymousClass1);
        return itemViewHolder;
    }

    @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
    public final void onItemRangeChanged(AbstractItemHierarchy abstractItemHierarchy, int i) {
        notifyItemRangeChanged(i, 1);
        ItemHierarchy.Observer observer = this.observer;
        if (observer != null) {
            observer.onItemRangeChanged(abstractItemHierarchy, i);
        }
    }

    @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
    public final void onItemRangeInserted(AbstractItemHierarchy abstractItemHierarchy, int i, int i2) {
        notifyItemRangeInserted(i, i2);
        ItemHierarchy.Observer observer = this.observer;
        if (observer != null) {
            observer.onItemRangeInserted(abstractItemHierarchy, i, i2);
        }
    }

    @Override // com.google.android.setupdesign.items.ItemHierarchy.Observer
    public final void onItemRangeRemoved(AbstractItemHierarchy abstractItemHierarchy, int i) {
        notifyItemRangeRemoved(i, 1);
        ItemHierarchy.Observer observer = this.observer;
        if (observer != null) {
            observer.onItemRangeRemoved(abstractItemHierarchy, i);
        }
    }

    public void setGroupCornerRadiusExternal(float f) {
        this.groupCornerRadiusExternal = Float.valueOf(f);
    }

    public void setItemHierarchyObserver(ItemHierarchy.Observer observer) {
        this.observer = observer;
    }

    public void setOnItemSelectedListener(OnItemSelectedListener onItemSelectedListener) {
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }
}
