package com.oplus.systemui.qs.base.dialog;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSTile;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.cardlist.COUICardListHelper;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.progressbar.COUILottieLoadingView;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.systemui.qs.base.util.FontSizeUtils;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.QsFontUtil;
import com.oplus.systemui.qs.tiles.ScreenRecorderTile;
import com.oplus.systemui.qs.tiles.ScreenshotTile;
import com.oplus.util.OplusContextUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusQSDetailItems extends FrameLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mActiveIndex;
    public Integer mActiveTitle;
    public Adapter mAdapter;
    public Integer mAvailableRefreshTitle;
    public Integer mAvailableTitle;
    public Callback mCallback;
    public View mEmpty;
    public ImageView mEmptyIcon;
    public TextView mEmptyText;
    public final H mHandler;
    public boolean mIsRefreshing;
    public COUIRecyclerView mItemList;
    public Item[] mItems;
    public boolean mItemsVisible;
    public List mListItems;
    public COUICompProgressIndicator mOplusLoadingView;
    public String mTag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.dialog.OplusQSDetailItems$1, reason: invalid class name */
    public final class AnonymousClass1 extends COUIRecyclerView.COUIRecyclerViewItemDecoration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIRecyclerViewItemDecoration
        public final int getDividerInsetEnd(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder instanceof COUIRecyclerView.ICOUIDividerDecorationInterface) {
                View view = viewHolder.itemView;
                int x = 0;
                boolean z = view.getLayoutDirection() == 1;
                View dividerEndAlignView = ((COUIRecyclerView.ICOUIDividerDecorationInterface) viewHolder).getDividerEndAlignView();
                if (dividerEndAlignView != null) {
                    View view2 = dividerEndAlignView;
                    while (true) {
                        x += (int) view2.getX();
                        Object parent = view2.getParent();
                        if (parent == view) {
                            break;
                        }
                        if (!(parent instanceof View)) {
                            x = -1;
                            break;
                        }
                        view2 = (View) parent;
                    }
                    if (x >= 0) {
                        if (z) {
                            return dividerEndAlignView.getPaddingEnd() + x;
                        }
                        return dividerEndAlignView.getPaddingEnd() + ((view.getWidth() - x) - dividerEndAlignView.getWidth());
                    }
                }
            }
            return super.getDividerInsetEnd(viewHolder);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIRecyclerViewItemDecoration
        public final int getDividerInsetStart(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder instanceof COUIRecyclerView.ICOUIDividerDecorationInterface) {
                View view = viewHolder.itemView;
                int x = 0;
                boolean z = view.getLayoutDirection() == 1;
                View dividerStartAlignView = ((COUIRecyclerView.ICOUIDividerDecorationInterface) viewHolder).getDividerStartAlignView();
                if (dividerStartAlignView != null) {
                    View view2 = dividerStartAlignView;
                    while (true) {
                        x += (int) view2.getX();
                        Object parent = view2.getParent();
                        if (parent == view) {
                            break;
                        }
                        if (!(parent instanceof View)) {
                            x = -1;
                            break;
                        }
                        view2 = (View) parent;
                    }
                    if (x >= 0) {
                        if (z) {
                            return dividerStartAlignView.getPaddingStart() + ((view.getWidth() - x) - dividerStartAlignView.getWidth());
                        }
                        return dividerStartAlignView.getPaddingStart() + x;
                    }
                }
            }
            return super.getDividerInsetStart(viewHolder);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Adapter extends OplusOptimizedListAdapter {
        public Adapter() {
            super(new ItemDiffer());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            Item item = (Item) getItem(i);
            if (item == null) {
                return 0;
            }
            return item.viewType;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            ((BaseHolder) viewHolder).bind((Item) getItem(i), i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            Context context = viewGroup.getContext();
            OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
            Context contextCreateDarkColorContext = QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(((FrameLayout) oplusQSDetailItems).mContext, false));
            switch (i) {
                case 2:
                    return oplusQSDetailItems.new TitleHolder(viewGroup, oplusQSDetailItems.mActiveTitle, contextCreateDarkColorContext);
                case 3:
                    return oplusQSDetailItems.new TitleHolder(viewGroup, oplusQSDetailItems.mAvailableTitle, contextCreateDarkColorContext);
                case 4:
                    return oplusQSDetailItems.new TitleWithRefreshHolder(viewGroup, oplusQSDetailItems.mAvailableTitle, contextCreateDarkColorContext);
                case 5:
                    return oplusQSDetailItems.new TitleCheckHolder(viewGroup, contextCreateDarkColorContext);
                case 6:
                    return oplusQSDetailItems.new HotspotHolder(viewGroup, contextCreateDarkColorContext);
                case 7:
                    return oplusQSDetailItems.new RoundContentHolder(viewGroup, contextCreateDarkColorContext);
                case 8:
                    return oplusQSDetailItems.new TitleMediaCheckHolder(viewGroup, contextCreateDarkColorContext);
                case 9:
                    TintHolder tintHolder = new TintHolder(LayoutInflater.from(contextCreateDarkColorContext).inflate(R.layout.qs_detail_hintview, viewGroup, false));
                    tintHolder.mTitleView = (TextView) tintHolder.itemView.findViewById(R.id.qs_hint_textview);
                    return tintHolder;
                case 10:
                    return oplusQSDetailItems.new ScreenshotHolder(viewGroup, contextCreateDarkColorContext);
                default:
                    return oplusQSDetailItems.new ContentHolder(viewGroup, contextCreateDarkColorContext);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class BaseHolder extends RecyclerView.ViewHolder implements COUIRecyclerView.ICOUIDividerDecorationInterface {
        public int mPositionInGroup;

        public BaseHolder(View view) {
            super(view);
            this.mPositionInGroup = 0;
        }

        public abstract void bind(Item item, int i);

        @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public final boolean drawDivider() {
            int i = this.mPositionInGroup;
            return i == 1 || i == 2;
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerEndAlignView() {
            return null;
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerEndInset() {
            return super.getDividerEndInset();
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerStartAlignView() {
            return null;
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerStartInset() {
            return super.getDividerStartInset();
        }

        public void onConfigurationChanged() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Callback {
        void onDetailItemClick(Item item);

        void onDetailItemDisconnect(Item item);

        default void onRefresh$1() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ContentHolder extends BaseHolder {
        public final COUIButton mActionBtn;
        public final TextView mFrequency;
        public final ImageView mImageView;
        public final ConstraintLayout mItemContentLayout;
        public final LinearLayout mItemLayout;
        public final TextView mSummary;
        public final TextView mTitle;

        public ContentHolder(ViewGroup viewGroup, Context context) {
            super(LayoutInflater.from(context).inflate(R.layout.qs_detail_item, viewGroup, false));
            this.mItemLayout = (LinearLayout) this.itemView.findViewById(R.id.qs_detail_item_layout);
            this.mItemContentLayout = (ConstraintLayout) this.itemView.findViewById(R.id.qs_detail_item_constraintlayout);
            this.mImageView = (ImageView) this.itemView.findViewById(android.R.id.icon);
            this.mTitle = (TextView) this.itemView.findViewById(android.R.id.title);
            this.mSummary = (TextView) this.itemView.findViewById(android.R.id.summary);
            this.mFrequency = (TextView) this.itemView.findViewById(R.id.frequency_tag);
            this.mActionBtn = (COUIButton) this.itemView.findViewById(R.id.action_btn);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public final void bind(Item item, int i) throws Resources.NotFoundException {
            if (item == null) {
                return;
            }
            this.mTitle.setAlpha(1.0f);
            this.mSummary.setAlpha(1.0f);
            this.itemView.setEnabled(true);
            View view = this.itemView;
            OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
            view.setVisibility(oplusQSDetailItems.mItemsVisible ? 0 : 4);
            QSTile.Icon icon = item.icon;
            ImageView imageView = this.mImageView;
            if (icon != null) {
                imageView.setImageDrawable(icon.getDrawable(imageView.getContext()));
            } else {
                imageView.setImageResource(item.iconResId);
                if (item.tint) {
                    this.mImageView.setImageTintList(ColorStateList.valueOf(((FrameLayout) oplusQSDetailItems).mContext.getColor(R.color.status_bar_qs_detail_item_icon)));
                }
            }
            this.mImageView.getOverlay().clear();
            this.mTitle.setText(item.line1);
            boolean zIsEmpty = TextUtils.isEmpty(item.line2);
            this.mTitle.setMaxLines(!zIsEmpty ? 1 : 2);
            this.mSummary.setVisibility(!zIsEmpty ? 0 : 8);
            this.mSummary.setText(!zIsEmpty ? item.line2 : null);
            this.mItemLayout.setMinimumHeight(!zIsEmpty ? ((FrameLayout) oplusQSDetailItems).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_active_item_height) : ((FrameLayout) oplusQSDetailItems).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_item_title_height));
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.mImageView.getLayoutParams();
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) this.itemView.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.mTitle.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) this.mSummary.getLayoutParams();
            if (!item.tint) {
                this.mImageView.setImageTintList(null);
            }
            layoutParams.setMarginStart(oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_item_icon_marginStart));
            int dimensionPixelSize = oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_icon_padding_horizontal);
            View view2 = this.itemView;
            view2.setPadding(dimensionPixelSize, view2.getPaddingTop(), dimensionPixelSize, this.itemView.getPaddingBottom());
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
            int dimensionPixelSize2 = oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_active_item_left_margin);
            ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = dimensionPixelSize2;
            ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = dimensionPixelSize2;
            this.mImageView.setLayoutParams(layoutParams);
            this.itemView.setLayoutParams(layoutParams2);
            this.mTitle.setLayoutParams(layoutParams3);
            this.mSummary.setLayoutParams(layoutParams4);
            boolean zIsEmpty2 = TextUtils.isEmpty(item.frequency);
            this.mFrequency.setText(!zIsEmpty2 ? item.frequency : null);
            this.mFrequency.setVisibility(!zIsEmpty2 ? 0 : 8);
            View view3 = this.itemView;
            OplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda0 oplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda0 = new OplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda0(0);
            oplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda0.f$0 = this;
            oplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda0.f$1 = item;
            VarHandle.storeStoreFence();
            view3.setOnClickListener(oplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda0);
            boolean zIsEmpty3 = TextUtils.isEmpty(item.action);
            COUIButton cOUIButton = this.mActionBtn;
            if (zIsEmpty3) {
                cOUIButton.setVisibility(8);
                cOUIButton.setOnClickListener(null);
            } else {
                cOUIButton.setText(item.action);
                cOUIButton.setVisibility(0);
                ((ConstraintLayout.LayoutParams) this.mTitle.getLayoutParams()).endToStart = R.id.action_btn;
                OplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda0 oplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda02 = new OplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda0(1);
                oplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda02.f$0 = this;
                oplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda02.f$1 = item;
                VarHandle.storeStoreFence();
                cOUIButton.setOnClickListener(oplusQSDetailItems$ContentHolder$$ExternalSyntheticLambda02);
            }
            if (cOUIButton.getTextSize() > 12.0f) {
                cOUIButton.setTextSize(2, 12.0f);
            }
            int iM10403$$Nest$mgetItemCardBackground = OplusQSDetailItems.m10403$$Nest$mgetItemCardBackground(oplusQSDetailItems, item);
            this.mPositionInGroup = iM10403$$Nest$mgetItemCardBackground;
            View view4 = this.itemView;
            if (view4 != null) {
                COUICardListHelper.setItemCardBackground(iM10403$$Nest$mgetItemCardBackground, view4);
                view4.invalidateOutline();
            }
            if (QsColorUtil.isNeedDarkThemeColor(((FrameLayout) oplusQSDetailItems).mContext, false) && QsColorUtil.getSeparateNotificationAndQSState()) {
                this.mImageView.setImageTintList(ColorStateList.valueOf(((FrameLayout) oplusQSDetailItems).mContext.getColor(R.color.status_bar_qs_detail_item_icon_night)));
            }
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerEndAlignView() {
            return this.mItemContentLayout;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerEndInset() {
            return super.getDividerEndInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerStartAlignView() {
            return this.mTitle;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerStartInset() {
            return super.getDividerStartInset();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class H extends Handler {
        public H() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
            if (i == 1) {
                Item[] itemArr = (Item[]) message.obj;
                int i2 = OplusQSDetailItems.$r8$clinit;
                int length = itemArr != null ? itemArr.length : 0;
                if (LogUtil.getNormalDebug()) {
                    MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(length, "handleSetItems: itemCount: ", LogUtil.TAG_QS, "OplusQSDetailItems");
                }
                oplusQSDetailItems.mEmpty.setVisibility(length == 0 ? 0 : 8);
                oplusQSDetailItems.mItemList.setVisibility(length != 0 ? 0 : 8);
                oplusQSDetailItems.mItems = itemArr;
                oplusQSDetailItems.notifyDataSetChanged(false);
                return;
            }
            if (i == 2) {
                oplusQSDetailItems.mCallback = (Callback) message.obj;
                return;
            }
            if (i == 3) {
                boolean z = message.arg1 != 0;
                if (oplusQSDetailItems.mItemsVisible == z) {
                    return;
                }
                oplusQSDetailItems.mItemsVisible = z;
                for (int i3 = 0; i3 < oplusQSDetailItems.mItemList.getChildCount(); i3++) {
                    oplusQSDetailItems.mItemList.getChildAt(i3).setVisibility(oplusQSDetailItems.mItemsVisible ? 0 : 4);
                }
                return;
            }
            if (i != 4) {
                if (i == 5) {
                    boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                    if (LogUtil.getNormalDebug()) {
                        MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("fireScanStateChanged: ", LogUtil.TAG_QS, "OplusQSDetailItems", zBooleanValue);
                    }
                    if (zBooleanValue) {
                        oplusQSDetailItems.mEmptyText.setVisibility(8);
                        oplusQSDetailItems.mEmptyIcon.setVisibility(8);
                        oplusQSDetailItems.mEmpty.setVisibility(0);
                    }
                    oplusQSDetailItems.mOplusLoadingView.setVisibility(zBooleanValue ? 0 : 8);
                    return;
                }
                return;
            }
            List list = (List) message.obj;
            int i4 = message.arg1;
            int i5 = OplusQSDetailItems.$r8$clinit;
            int size = list.size();
            oplusQSDetailItems.mEmptyText.setVisibility(oplusQSDetailItems.mOplusLoadingView.getVisibility() == 8 ? 0 : 8);
            oplusQSDetailItems.mEmptyIcon.setVisibility(oplusQSDetailItems.mOplusLoadingView.getVisibility() == 8 ? 0 : 8);
            oplusQSDetailItems.mEmpty.setVisibility(size == 0 ? 0 : 8);
            oplusQSDetailItems.mItemList.setVisibility(size != 0 ? 0 : 8);
            oplusQSDetailItems.mListItems = list;
            if (oplusQSDetailItems.isItemsList()) {
                oplusQSDetailItems.mActiveIndex = i4;
                if (i4 > 0) {
                    if (oplusQSDetailItems.hasTitle()) {
                        int i6 = oplusQSDetailItems.mActiveIndex;
                        oplusQSDetailItems.mActiveIndex = i6 + 1;
                        Item item = new Item();
                        if (oplusQSDetailItems.isEmpty(oplusQSDetailItems.mAvailableRefreshTitle)) {
                            item.viewType = 3;
                        } else {
                            item.viewType = 4;
                        }
                        oplusQSDetailItems.mListItems.add(i6, item);
                    }
                    if (!oplusQSDetailItems.isEmpty(oplusQSDetailItems.mActiveTitle)) {
                        Item item2 = new Item();
                        item2.viewType = 2;
                        oplusQSDetailItems.mListItems.add(0, item2);
                    }
                } else if (oplusQSDetailItems.hasTitle()) {
                    Item item3 = new Item();
                    if (oplusQSDetailItems.isEmpty(oplusQSDetailItems.mAvailableRefreshTitle)) {
                        item3.viewType = 3;
                    } else {
                        item3.viewType = 4;
                    }
                    oplusQSDetailItems.mListItems.add(0, item3);
                }
            }
            oplusQSDetailItems.notifyDataSetChanged(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HotspotHolder extends BaseHolder {
        public final LinearLayout mHotspotItemLayout;
        public final TextView mSummary;
        public final TextView mTitle;

        public HotspotHolder(ViewGroup viewGroup, Context context) {
            super(LayoutInflater.from(context).inflate(R.layout.qs_detail_item_hotspot, viewGroup, false));
            this.mHotspotItemLayout = (LinearLayout) this.itemView.findViewById(R.id.qs_detail_hotspot_item_layout);
            this.mTitle = (TextView) this.itemView.findViewById(android.R.id.title);
            this.mSummary = (TextView) this.itemView.findViewById(android.R.id.summary);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public final void bind(Item item, int i) throws Resources.NotFoundException {
            if (item == null) {
                return;
            }
            this.mTitle.setAlpha(1.0f);
            this.mSummary.setAlpha(1.0f);
            this.itemView.setEnabled(true);
            View view = this.itemView;
            OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
            view.setVisibility(oplusQSDetailItems.mItemsVisible ? 0 : 4);
            this.mTitle.setText(item.line1);
            boolean zIsEmpty = TextUtils.isEmpty(item.line2);
            if (zIsEmpty) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mTitle.getLayoutParams();
                layoutParams.topMargin = 0;
                layoutParams.weight = 1.0f;
                this.mTitle.setLayoutParams(layoutParams);
                this.mTitle.setGravity(16);
            }
            this.mSummary.setVisibility(!zIsEmpty ? 0 : 8);
            this.mSummary.setText(!zIsEmpty ? item.line2 : null);
            int positionInGroup = COUICardListHelper.getPositionInGroup(oplusQSDetailItems.mAdapter.getItemCount(), i);
            this.mPositionInGroup = positionInGroup;
            View view2 = this.itemView;
            if (view2 != null) {
                COUICardListHelper.setItemCardBackground(positionInGroup, view2);
                view2.invalidateOutline();
            }
            int dimensionPixelSize = oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_item_list_padding_horizontal);
            View view3 = this.itemView;
            view3.setPadding(dimensionPixelSize, view3.getPaddingTop(), dimensionPixelSize, this.itemView.getPaddingBottom());
            this.mTitle.setTextColor(OplusContextUtil.getAttrColor(QsColorUtil.createDarkColorContext(((FrameLayout) oplusQSDetailItems).mContext, QsColorUtil.isNeedDarkThemeColor(((FrameLayout) oplusQSDetailItems).mContext, false)), R.attr.couiColorLabelPrimary));
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerEndAlignView() {
            return this.mHotspotItemLayout;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerEndInset() {
            return super.getDividerEndInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerStartAlignView() {
            return this.mTitle;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerStartInset() {
            return super.getDividerStartInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public final void onConfigurationChanged() {
            FontSizeUtils.updateFontSize(this.mSummary, R.dimen.qs_detail_empty_text_size);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Item {
        public CharSequence action;
        public boolean active;
        public CharSequence frequency;
        public QSTile.Icon icon;
        public int iconResId;
        public CharSequence line1;
        public CharSequence line2;
        public CharSequence line3;
        public Object tag;
        public boolean tint;
        public String tintText;
        public int viewType = 0;
        public boolean activeLabel = false;
        public boolean isSaved = false;
        public boolean isCategoryFirstItem = false;
        public boolean isCategoryLastItem = false;
        public boolean select = false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ItemDiffer extends DiffUtil.ItemCallback {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(Object obj, Object obj2) {
            Item item = (Item) obj;
            Item item2 = (Item) obj2;
            return item.iconResId == item2.iconResId && item.select == item2.select && item.viewType == item2.viewType && item.active == item2.active && item.tint == item2.tint && item.activeLabel == item2.activeLabel && item.isSaved == item2.isSaved && item.isCategoryFirstItem == item2.isCategoryFirstItem && item.isCategoryLastItem == item2.isCategoryLastItem && Objects.equals(item.icon, item2.icon) && Objects.equals(item.line1, item2.line1) && Objects.equals(item.line2, item2.line2) && Objects.equals(item.line3, item2.line3) && Objects.equals(item.frequency, item2.frequency) && Objects.equals(item.action, item2.action);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(Object obj, Object obj2) {
            return Objects.equals(((Item) obj).tag, ((Item) obj2).tag);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RoundContentHolder extends BaseHolder {
        public final TextView mFrequency;
        public final ImageView mImageView;
        public final ConstraintLayout mItemLayout;
        public final TextView mSummary;
        public final TextView mTitle;
        public final ImageView mTitleRefresh;

        public RoundContentHolder(ViewGroup viewGroup, Context context) {
            super(LayoutInflater.from(context).inflate(R.layout.qs_detail_round_item, viewGroup, false));
            this.mItemLayout = (ConstraintLayout) this.itemView.findViewById(R.id.qs_detail_item_layout);
            this.mImageView = (ImageView) this.itemView.findViewById(android.R.id.icon);
            this.mTitle = (TextView) this.itemView.findViewById(android.R.id.title);
            this.mSummary = (TextView) this.itemView.findViewById(android.R.id.summary);
            this.mFrequency = (TextView) this.itemView.findViewById(R.id.frequency_tag);
            this.mTitleRefresh = (ImageView) this.itemView.findViewById(R.id.title_refresh);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public final void bind(Item item, int i) throws Resources.NotFoundException {
            if (item == null) {
                return;
            }
            this.mTitle.setAlpha(1.0f);
            this.mSummary.setAlpha(1.0f);
            this.itemView.setEnabled(true);
            View view = this.itemView;
            OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
            view.setVisibility(oplusQSDetailItems.mItemsVisible ? 0 : 4);
            QSTile.Icon icon = item.icon;
            ImageView imageView = this.mImageView;
            if (icon != null) {
                imageView.setImageDrawable(icon.getDrawable(imageView.getContext()));
            } else {
                imageView.setImageResource(item.iconResId);
                if (item.tint) {
                    this.mImageView.setImageTintList(ColorStateList.valueOf(((FrameLayout) oplusQSDetailItems).mContext.getColor(R.color.status_bar_qs_detail_item_icon)));
                }
            }
            this.mTitle.setText(item.line1);
            boolean zIsEmpty = TextUtils.isEmpty(item.line2);
            this.mTitle.setMaxLines(!zIsEmpty ? 1 : 2);
            this.mSummary.setVisibility(!zIsEmpty ? 0 : 8);
            this.mSummary.setText(!zIsEmpty ? item.line2 : null);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.mImageView.getLayoutParams();
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) this.itemView.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.mTitle.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) this.mSummary.getLayoutParams();
            if (item.activeLabel) {
                layoutParams.setMarginStart(oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_item_icon_marginStart));
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
                int dimensionPixelSize = oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_active_item_left_margin);
                ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = dimensionPixelSize;
                ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = dimensionPixelSize;
            } else if (item.isSaved) {
                if (!item.tint) {
                    this.mImageView.setImageTintList(null);
                }
                layoutParams.setMarginStart(oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_item_icon_marginStart));
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
                int dimensionPixelSize2 = oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_active_item_left_margin);
                ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = dimensionPixelSize2;
                ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = dimensionPixelSize2;
            }
            this.mImageView.setLayoutParams(layoutParams);
            this.itemView.setLayoutParams(layoutParams2);
            int dimensionPixelSize3 = oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_icon_padding_horizontal);
            View view2 = this.itemView;
            view2.setPadding(dimensionPixelSize3, view2.getPaddingTop(), dimensionPixelSize3, this.itemView.getPaddingBottom());
            this.mTitle.setLayoutParams(layoutParams3);
            this.mSummary.setLayoutParams(layoutParams4);
            boolean zIsEmpty2 = TextUtils.isEmpty(item.frequency);
            this.mFrequency.setText(zIsEmpty2 ? null : item.frequency);
            this.mFrequency.setVisibility(!zIsEmpty2 ? 0 : 8);
            View view3 = this.itemView;
            OplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0 oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0 = new OplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0(1);
            oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0.f$0 = this;
            oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0.f$1 = item;
            VarHandle.storeStoreFence();
            view3.setOnClickListener(oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0);
            this.mTitleRefresh.setVisibility(8);
            int iM10403$$Nest$mgetItemCardBackground = OplusQSDetailItems.m10403$$Nest$mgetItemCardBackground(oplusQSDetailItems, item);
            this.mPositionInGroup = iM10403$$Nest$mgetItemCardBackground;
            View view4 = this.itemView;
            if (view4 != null) {
                COUICardListHelper.setItemCardBackground(iM10403$$Nest$mgetItemCardBackground, view4);
                view4.invalidateOutline();
            }
            if (QsColorUtil.isGlobalThemeApplied(((FrameLayout) oplusQSDetailItems).mContext)) {
                this.mImageView.setImageTintList(ColorStateList.valueOf(OplusContextUtil.getAttrColor(((FrameLayout) oplusQSDetailItems).mContext, R.attr.couiColorLabelPrimary)));
            } else if (QsColorUtil.isNeedDarkThemeColor(((FrameLayout) oplusQSDetailItems).mContext, false) && QsColorUtil.getSeparateNotificationAndQSState()) {
                this.mImageView.setImageTintList(ColorStateList.valueOf(((FrameLayout) oplusQSDetailItems).mContext.getColor(R.color.status_bar_qs_detail_item_icon_night)));
            }
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerEndAlignView() {
            return this.mItemLayout;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerEndInset() {
            return super.getDividerEndInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerStartAlignView() {
            return this.mTitle;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerStartInset() {
            return super.getDividerStartInset();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScreenshotHolder extends BaseHolder {
        public final ImageView mIcon;
        public ListSelectedItemLayout mItemLayout;
        public final int mPaddingHorizontal;
        public final RelativeLayout mScreenshotItemLayout;
        public final TextView mTitle;

        public ScreenshotHolder(ViewGroup viewGroup, Context context) {
            super(LayoutInflater.from(context).inflate(R.layout.oplus_qs_screenshot_detail_item, viewGroup, false));
            this.mScreenshotItemLayout = (RelativeLayout) this.itemView.findViewById(R.id.qs_detail_screenshot_item_layout);
            this.mIcon = (ImageView) this.itemView.findViewById(R.id.screenshot_option_icon_image);
            this.mTitle = (TextView) this.itemView.findViewById(R.id.screenshot_option_description);
            this.mPaddingHorizontal = viewGroup.getResources().getDimensionPixelSize(R.dimen.qs_detail_item_list_padding_horizontal);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public final void bind(Item item, int i) {
            if (item == null) {
                return;
            }
            OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
            Context contextCreateDarkColorContext = QsColorUtil.createDarkColorContext(((FrameLayout) oplusQSDetailItems).mContext, QsColorUtil.isNeedDarkThemeColor(((FrameLayout) oplusQSDetailItems).mContext, false));
            this.mTitle.setTextColor(OplusContextUtil.getAttrColor(contextCreateDarkColorContext, R.attr.couiColorLabelPrimary));
            QSTile.Icon icon = item.icon;
            if (icon != null) {
                this.mIcon.setImageDrawable(icon.getDrawable(contextCreateDarkColorContext));
            }
            this.mTitle.setText(item.line1);
            int iM10403$$Nest$mgetItemCardBackground = OplusQSDetailItems.m10403$$Nest$mgetItemCardBackground(oplusQSDetailItems, item);
            if (i != oplusQSDetailItems.mAdapter.getItemCount() - 1) {
                this.mPositionInGroup = iM10403$$Nest$mgetItemCardBackground;
            }
            View view = this.itemView;
            if (view != null) {
                COUICardListHelper.setItemCardBackground(iM10403$$Nest$mgetItemCardBackground, view);
                view.invalidateOutline();
            }
            View view2 = this.itemView;
            int paddingTop = view2.getPaddingTop();
            int paddingBottom = this.itemView.getPaddingBottom();
            int i2 = this.mPaddingHorizontal;
            view2.setPadding(i2, paddingTop, i2, paddingBottom);
            View view3 = this.itemView;
            OplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0 oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0 = new OplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0(0);
            oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0.f$0 = this;
            oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0.f$1 = item;
            VarHandle.storeStoreFence();
            view3.setOnClickListener(oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerEndAlignView() {
            return this.mScreenshotItemLayout;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerEndInset() {
            return super.getDividerEndInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerStartAlignView() {
            return this.mIcon;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerStartInset() {
            return super.getDividerStartInset();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TintHolder extends BaseHolder {
        public TextView mTitleView;

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public final void bind(Item item, int i) {
            this.mTitleView.setText(item.tintText);
            FontSizeUtils.updateFontSize(this.mTitleView, R.dimen.qs_detail_hint_text_size);
            QsFontUtil.setTextFontVariation(this.mTitleView);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerEndInset() {
            return super.getDividerEndInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerStartInset() {
            return super.getDividerStartInset();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TitleCheckHolder extends BaseHolder {
        public final ImageView mImageView;
        public final ConstraintLayout mItemLayout;
        public final RadioButton mRadioButton;
        public final TextView mSecondSummary;
        public final TextView mSummary;
        public final TextView mTitleView;

        public TitleCheckHolder(ViewGroup viewGroup, Context context) {
            super(LayoutInflater.from(context).inflate(R.layout.status_bar_qs_detail_item_check, viewGroup, false));
            this.mItemLayout = (ConstraintLayout) this.itemView.findViewById(R.id.item_layout);
            this.mImageView = (ImageView) this.itemView.findViewById(android.R.id.icon);
            this.mTitleView = (TextView) this.itemView.findViewById(R.id.detail_items_title);
            this.mRadioButton = (RadioButton) this.itemView.findViewById(R.id.detail_radio_button);
            this.mSummary = (TextView) this.itemView.findViewById(R.id.detail_items_summary);
            this.mSecondSummary = (TextView) this.itemView.findViewById(R.id.detail_items_summary2);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public final void bind(Item item, int i) throws Resources.NotFoundException {
            if (item == null) {
                return;
            }
            this.mTitleView.setText(item.line1);
            boolean zIsEmpty = TextUtils.isEmpty(item.line2);
            this.mSummary.setVisibility(!zIsEmpty ? 0 : 8);
            this.mSummary.setText(!zIsEmpty ? item.line2 : null);
            this.mImageView.setImageResource(item.iconResId);
            OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
            if (QsColorUtil.isNeedDarkThemeColor(((FrameLayout) oplusQSDetailItems).mContext, false) && QsColorUtil.getSeparateNotificationAndQSState()) {
                this.mImageView.setImageTintList(ColorStateList.valueOf(((FrameLayout) oplusQSDetailItems).mContext.getColor(R.color.qs_icon_sim_color_night)));
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(item.line3);
            this.mSecondSummary.setVisibility(zIsEmpty2 ? 8 : 0);
            this.mSecondSummary.setText(zIsEmpty2 ? null : item.line3);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.mTitleView.getLayoutParams();
            ConstraintSet constraintSet = new ConstraintSet();
            ConstraintLayout constraintLayout = this.mItemLayout;
            constraintSet.clone(constraintLayout);
            if (zIsEmpty) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                constraintSet.connect(R.id.detail_items_title, 4, 0, 4);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_item_padding_top);
                constraintSet.connect(R.id.detail_items_title, 4, R.id.detail_items_summary, 3);
            }
            constraintSet.applyTo(constraintLayout);
            this.mTitleView.setLayoutParams(layoutParams);
            this.mRadioButton.setChecked(item.active);
            this.mRadioButton.setVisibility(0);
            this.mRadioButton.setClickable(false);
            View view = this.itemView;
            OplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0 oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0 = new OplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0(2);
            oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0.f$0 = this;
            oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0.f$1 = item;
            VarHandle.storeStoreFence();
            view.setOnClickListener(oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0);
            int dimensionPixelSize = ((FrameLayout) oplusQSDetailItems).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_mobile_data_padding_start);
            int dimensionPixelSize2 = ((FrameLayout) oplusQSDetailItems).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_mobile_data_padding_end);
            View view2 = this.itemView;
            view2.setPadding(dimensionPixelSize, view2.getPaddingTop(), dimensionPixelSize2, this.itemView.getPaddingBottom());
            int positionInGroup = COUICardListHelper.getPositionInGroup(oplusQSDetailItems.mAdapter.getItemCount(), i);
            this.mPositionInGroup = positionInGroup;
            View view3 = this.itemView;
            if (view3 == null) {
                return;
            }
            COUICardListHelper.setItemCardBackground(positionInGroup, view3);
            view3.invalidateOutline();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerEndAlignView() {
            return this.mItemLayout;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerEndInset() {
            return super.getDividerEndInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public View getDividerStartAlignView() {
            return null;
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public int getDividerStartInset() {
            return ((FrameLayout) OplusQSDetailItems.this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_detail_item_active_height);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class TitleHolder extends BaseHolder {
        public final int mHeadTitle;
        public final COUILottieLoadingView mLoadingView;
        public final TextView mRefreshView;
        public final TextView mTitleView;

        /* JADX WARN: Illegal instructions before constructor call */
        public TitleHolder(ViewGroup viewGroup, Integer num, Context context) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            int i = OplusQSDetailItems.$r8$clinit;
            super(layoutInflaterFrom.inflate(QsColorUtil.isNeedDarkThemeColor(context, false) ? R.layout.status_bar_qs_detail_items_title_night : R.layout.status_bar_qs_detail_items_title, viewGroup, false));
            TextView textView = (TextView) this.itemView.findViewById(R.id.detail_items_title);
            this.mTitleView = textView;
            TextView textView2 = (TextView) this.itemView.findViewById(R.id.detail_items_refresh);
            this.mRefreshView = textView2;
            COUILottieLoadingView cOUILottieLoadingView = (COUILottieLoadingView) this.itemView.findViewById(R.id.detail_items_refresh_progress);
            this.mLoadingView = cOUILottieLoadingView;
            textView.setText(num.intValue());
            this.mHeadTitle = num.intValue();
            OplusQSDetailItems$TitleHolder$$ExternalSyntheticLambda0 oplusQSDetailItems$TitleHolder$$ExternalSyntheticLambda0 = new OplusQSDetailItems$TitleHolder$$ExternalSyntheticLambda0();
            oplusQSDetailItems$TitleHolder$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            textView2.setOnClickListener(oplusQSDetailItems$TitleHolder$$ExternalSyntheticLambda0);
            textView2.setVisibility(8);
            cOUILottieLoadingView.setVisibility(8);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public void bind(Item item, int i) {
            OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
            if (QsColorUtil.isNeedDarkThemeColor(((FrameLayout) oplusQSDetailItems).mContext, false)) {
                this.mTitleView.setTextColor(((FrameLayout) oplusQSDetailItems).mContext.getColor(R.color.status_bar_qs_detail_items_title_color_night));
            }
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerEndInset() {
            return super.getDividerEndInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerStartInset() {
            return super.getDividerStartInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public final void onConfigurationChanged() {
            this.mTitleView.setText(this.mHeadTitle);
            FontSizeUtils.updateFontSize(this.mTitleView, R.dimen.qs_detail_items_title_text_size);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TitleMediaCheckHolder extends BaseHolder {
        public final ImageView mImageView;
        public final TextView mTitleView;

        public TitleMediaCheckHolder(ViewGroup viewGroup, Context context) {
            super(LayoutInflater.from(context).inflate(R.layout.status_bar_qs_detail_item_media_check, viewGroup, false));
            this.mImageView = (ImageView) this.itemView.findViewById(android.R.id.icon);
            this.mTitleView = (TextView) this.itemView.findViewById(R.id.detail_items_title);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public final void bind(Item item, int i) {
            if (item == null) {
                return;
            }
            OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
            if (i == 0) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.itemView.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = oplusQSDetailItems.getResources().getDimensionPixelSize(R.dimen.qs_detail_item_padding_horizontal);
                this.itemView.setLayoutParams(layoutParams);
            }
            this.mTitleView.setText(item.line1);
            this.itemView.setBackground(item.active ? oplusQSDetailItems.getResources().getDrawable(R.drawable.status_bar_qs_detail_item_activie_rectangle, ((FrameLayout) oplusQSDetailItems).mContext.getTheme()) : oplusQSDetailItems.getResources().getDrawable(R.drawable.status_bar_qs_detail_item_rectangle, ((FrameLayout) oplusQSDetailItems).mContext.getTheme()));
            View view = this.itemView;
            OplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0 oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0 = new OplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0(3);
            oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0.f$0 = this;
            oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0.f$1 = item;
            VarHandle.storeStoreFence();
            view.setOnClickListener(oplusQSDetailItems$ScreenshotHolder$$ExternalSyntheticLambda0);
            QSTile.Icon icon = item.icon;
            ImageView imageView = this.mImageView;
            if (icon != null) {
                imageView.setImageDrawable(icon.getDrawable(imageView.getContext()));
                return;
            }
            imageView.setImageResource(item.iconResId);
            if (item.tint) {
                this.mImageView.setImageTintList(ColorStateList.valueOf(((FrameLayout) oplusQSDetailItems).mContext.getColor(R.color.status_bar_qs_detail_item_icon)));
            }
            if (QsColorUtil.isNeedDarkThemeColor(((FrameLayout) oplusQSDetailItems).mContext, false) && QsColorUtil.getSeparateNotificationAndQSState()) {
                this.mImageView.setImageTintList(ColorStateList.valueOf(((FrameLayout) oplusQSDetailItems).mContext.getColor(R.color.status_bar_qs_detail_item_icon_night)));
            }
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerEndInset() {
            return super.getDividerEndInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerStartInset() {
            return super.getDividerStartInset();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TitleWithRefreshHolder extends TitleHolder {
        public TitleWithRefreshHolder(ViewGroup viewGroup, Integer num, Context context) {
            super(viewGroup, num, context);
            this.mRefreshView.setVisibility(OplusQSDetailItems.this.mIsRefreshing ? 8 : 0);
            int i = OplusQSDetailItems.this.mIsRefreshing ? 0 : 8;
            COUILottieLoadingView cOUILottieLoadingView = this.mLoadingView;
            if (i == 8 || i == 4) {
                cOUILottieLoadingView.getLoadingView().pauseAnimation();
            } else {
                cOUILottieLoadingView.getLoadingView().resumeAnimation();
            }
            cOUILottieLoadingView.setVisibility(i);
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.TitleHolder, com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder
        public final void bind(Item item, int i) {
            TextView textView = this.mRefreshView;
            OplusQSDetailItems oplusQSDetailItems = OplusQSDetailItems.this;
            textView.setVisibility(oplusQSDetailItems.mIsRefreshing ? 8 : 0);
            int i2 = oplusQSDetailItems.mIsRefreshing ? 0 : 8;
            COUILottieLoadingView cOUILottieLoadingView = this.mLoadingView;
            if (i2 == 8 || i2 == 4) {
                cOUILottieLoadingView.getLoadingView().pauseAnimation();
            } else {
                cOUILottieLoadingView.getLoadingView().resumeAnimation();
            }
            cOUILottieLoadingView.setVisibility(i2);
            if (QsColorUtil.isNeedDarkThemeColor(((FrameLayout) oplusQSDetailItems).mContext, false)) {
                this.mTitleView.setTextColor(((FrameLayout) oplusQSDetailItems).mContext.getColor(R.color.status_bar_qs_detail_items_title_color_night));
            }
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.TitleHolder, com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerEndInset() {
            return super.getDividerEndInset();
        }

        @Override // com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.TitleHolder, com.oplus.systemui.qs.base.dialog.OplusQSDetailItems.BaseHolder, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
        public /* bridge */ /* synthetic */ int getDividerStartInset() {
            return super.getDividerStartInset();
        }
    }

    /* renamed from: -$$Nest$mgetItemCardBackground, reason: not valid java name */
    public static int m10403$$Nest$mgetItemCardBackground(OplusQSDetailItems oplusQSDetailItems, Item item) {
        if (item == null) {
            return 0;
        }
        boolean z = item.isCategoryFirstItem;
        if (z && item.isCategoryLastItem) {
            return 4;
        }
        if (z) {
            return 1;
        }
        return item.isCategoryLastItem ? 3 : 2;
    }

    public OplusQSDetailItems(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mHandler = new H();
        this.mItemsVisible = true;
        this.mActiveIndex = -1;
        this.mIsRefreshing = false;
        COUIThemeOverlay.getInstance().applyThemeOverlays(((FrameLayout) this).mContext);
        this.mTag = "OplusQSDetailItems";
        getResources().getDimension(R.dimen.qs_detail_icon_overlay_size);
    }

    public static OplusQSDetailItems convertOrInflate(Context context, ViewGroup viewGroup, boolean z) {
        return (OplusQSDetailItems) LayoutInflater.from(context).inflate(R.layout.qs_detail_items, viewGroup, z);
    }

    private List<Item> getListItems() {
        if (isItemsList()) {
            return this.mListItems;
        }
        Item[] itemArr = this.mItems;
        if (itemArr != null) {
            return Arrays.asList(itemArr);
        }
        return null;
    }

    public final void fireScanStateChanged(boolean z) {
        this.mHandler.removeMessages(5);
        H h = this.mHandler;
        if (z) {
            h.sendMessage(h.obtainMessage(5, Boolean.TRUE));
        } else {
            h.obtainMessage(5, Boolean.FALSE).sendToTarget();
        }
    }

    public final boolean hasTitle() {
        if (getTag() != null) {
            return ("cellular".equals(getTag().toString()) || "hotspot".equals(getTag().toString()) || ScreenshotTile.TILE_SPEC.equals(getTag().toString()) || ScreenRecorderTile.TILE_SPEC.equals(getTag().toString())) ? false : true;
        }
        return true;
    }

    public final boolean isEmpty(Integer num) {
        return num == null || TextUtils.isEmpty(((FrameLayout) this).mContext.getString(num.intValue()));
    }

    public final boolean isItemsList() {
        List list = this.mListItems;
        return list != null && list.size() > 0;
    }

    public final void notifyDataSetChanged(boolean z) {
        String string = getTag() != null ? getTag().toString() : "";
        if ("cellular".equals(string)) {
            updateViewTypeInfo(5);
        } else if ("hotspot".equals(string)) {
            updateViewTypeInfo(6);
        } else {
            updateViewTypeInfo(0);
            updateViewTypeInfo(7);
        }
        Adapter adapter = this.mAdapter;
        if (z) {
            adapter.notifyDataSetChanged();
        } else {
            adapter.submitList(getListItems());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, this.mTag, "onAttachedToWindow");
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        FontSizeUtils.updateFontSize(this.mEmptyText, R.dimen.qs_detail_empty_text_size);
        int childCount = this.mItemList.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.mItemList.getChildAt(i);
            FontSizeUtils.updateFontSize((TextView) childAt.findViewById(android.R.id.title), R.dimen.qs_detail_item_primary_text_size);
            FontSizeUtils.updateFontSize((TextView) childAt.findViewById(android.R.id.summary), R.dimen.qs_detail_item_secondary_text_size);
            RecyclerView.ViewHolder childViewHolder = this.mItemList.getChildViewHolder(childAt);
            if (childViewHolder instanceof BaseHolder) {
                ((BaseHolder) childViewHolder).onConfigurationChanged();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, this.mTag, "onDetachedFromWindow");
        }
        this.mCallback = null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        Drawable drawableMutate;
        super.onFinishInflate();
        boolean zIsNeedDarkThemeColor = QsColorUtil.isNeedDarkThemeColor(((FrameLayout) this).mContext, false);
        Context contextCreateDarkColorContext = QsColorUtil.createDarkColorContext(((FrameLayout) this).mContext, zIsNeedDarkThemeColor);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) findViewById(android.R.id.list);
        this.mItemList = cOUIRecyclerView;
        cOUIRecyclerView.setVisibility(8);
        this.mItemList.setLayoutManager(new LinearLayoutManager(1));
        if (zIsNeedDarkThemeColor && (drawableMutate = this.mItemList.getVerticalScrollbarThumbDrawable().mutate()) != null) {
            drawableMutate.setTintList(ColorStateList.valueOf(COUIContextUtil.getAttrColor(contextCreateDarkColorContext, R.attr.couiColorPrimaryNeutral)));
            this.mItemList.setVerticalScrollbarThumbDrawable(drawableMutate);
        }
        Adapter adapter = new Adapter();
        this.mAdapter = adapter;
        this.mItemList.setAdapter(adapter);
        this.mItemList.setItemAnimator(null);
        this.mItemList.setForceDarkAllowed(false);
        this.mItemList.addItemDecoration(new AnonymousClass1(contextCreateDarkColorContext));
        View viewFindViewById = findViewById(android.R.id.empty);
        this.mEmpty = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.mEmptyText = (TextView) this.mEmpty.findViewById(android.R.id.title);
        this.mEmptyIcon = (ImageView) this.mEmpty.findViewById(android.R.id.icon);
        this.mOplusLoadingView = (COUICompProgressIndicator) this.mEmpty.findViewById(R.id.detail_loading);
        if (QsColorUtil.isNeedDarkThemeColor(((FrameLayout) this).mContext, false)) {
            this.mEmptyText.setTextColor(((FrameLayout) this).mContext.getColor(R.color.status_bar_qs_detail_empty_title_night));
        }
    }

    public void setCallback(Callback callback) {
        this.mHandler.removeMessages(2);
        this.mHandler.obtainMessage(2, callback).sendToTarget();
    }

    public final void setEmptyState(int i, int i2) {
        ImageView imageView = this.mEmptyIcon;
        OplusQSDetailItems$$ExternalSyntheticLambda1 oplusQSDetailItems$$ExternalSyntheticLambda1 = new OplusQSDetailItems$$ExternalSyntheticLambda1();
        oplusQSDetailItems$$ExternalSyntheticLambda1.f$0 = this;
        oplusQSDetailItems$$ExternalSyntheticLambda1.f$1 = i;
        oplusQSDetailItems$$ExternalSyntheticLambda1.f$2 = i2;
        VarHandle.storeStoreFence();
        imageView.post(oplusQSDetailItems$$ExternalSyntheticLambda1);
    }

    public void setItems(Item[] itemArr) {
        this.mHandler.removeMessages(1);
        this.mHandler.obtainMessage(1, itemArr).sendToTarget();
    }

    public void setItemsVisible(boolean z) {
        this.mHandler.removeMessages(3);
        this.mHandler.obtainMessage(3, z ? 1 : 0, 0).sendToTarget();
    }

    public final void setListItems(int i, List list, boolean z) {
        this.mHandler.removeMessages(4);
        Message messageObtainMessage = this.mHandler.obtainMessage(4, i, 0, list);
        if (z || Thread.currentThread() != this.mHandler.getLooper().getThread()) {
            messageObtainMessage.sendToTarget();
        } else {
            this.mHandler.handleMessage(messageObtainMessage);
        }
    }

    public void setRefreshing(boolean z) {
        this.mIsRefreshing = z;
        COUIRecyclerView cOUIRecyclerView = this.mItemList;
        OplusQSDetailItems$$ExternalSyntheticLambda0 oplusQSDetailItems$$ExternalSyntheticLambda0 = new OplusQSDetailItems$$ExternalSyntheticLambda0();
        oplusQSDetailItems$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUIRecyclerView.post(oplusQSDetailItems$$ExternalSyntheticLambda0);
    }

    public void setTagSuffix(String str) {
        this.mTag = FileProvider$$ExternalSyntheticOutline0.m("OplusQSDetailItems.", str);
    }

    public final void updateViewTypeInfo(int i) {
        if (isItemsList()) {
            int size = this.mListItems.size();
            int i2 = 0;
            int i3 = -1;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                Item item = (Item) this.mListItems.get(i2);
                if (i == item.viewType) {
                    item.isCategoryFirstItem = false;
                    item.isCategoryLastItem = false;
                    if (i3 == -1) {
                        i3 = i2;
                    }
                    int i4 = i2 + 1;
                    if (i4 == size || ((Item) this.mListItems.get(i4)).viewType != i) {
                        break;
                    }
                }
                i2++;
            }
            if (i3 != -1) {
                ((Item) this.mListItems.get(i3)).isCategoryFirstItem = true;
            }
            if (i2 != -1) {
                ((Item) this.mListItems.get(i2)).isCategoryLastItem = true;
                return;
            }
            return;
        }
        Item[] itemArr = this.mItems;
        if (itemArr == null) {
            return;
        }
        int length = itemArr.length;
        int i5 = 0;
        int i6 = -1;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            }
            Item[] itemArr2 = this.mItems;
            Item item2 = itemArr2[i5];
            if (i == item2.viewType) {
                item2.isCategoryFirstItem = false;
                item2.isCategoryLastItem = false;
                if (i6 == -1) {
                    i6 = i5;
                }
                int i7 = i5 + 1;
                if (i7 == length || itemArr2[i7].viewType != i) {
                    break;
                }
            }
            i5++;
        }
        if (i6 != -1) {
            ((Item) this.mListItems.get(i6)).isCategoryFirstItem = true;
        }
        if (i5 != -1) {
            ((Item) this.mListItems.get(i5)).isCategoryLastItem = true;
        }
    }
}
