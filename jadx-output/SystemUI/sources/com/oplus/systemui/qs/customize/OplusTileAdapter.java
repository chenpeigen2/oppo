package com.oplus.systemui.qs.customize;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTileQueryHelper;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.qs.base.customizer.IQSCustomizer$EditType;
import com.oplus.systemui.qs.base.customizer.OplusQSBaseDragAdapter;
import com.oplus.systemui.qs.base.customizer.OplusQSPagerDragAdapter;
import com.oplus.systemui.qs.tileimpl.OplusQSIconViewImpl;
import com.oplus.systemui.qs.utils.OplusQSDisplayModeUtils;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusTileAdapter extends OplusQSPagerDragAdapter {
    private final IQSCustomizer$EditType editType;
    private Context mContext;
    private final String mTag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Holder extends OplusQSBaseDragAdapter.BaseHolder {
        public static final Companion Companion = new Companion();
        private static final String TAG = "OplusTileAdapter";
        private final ImageView addRemoveIconView;
        private final IQSCustomizer$EditType editType;
        private final Handler handler;
        private OplusQSPagerDragAdapter.Callback mHolderTileCallback;
        private QSTileQueryHelper.OplusTileInfo mTileInfo;
        private final OplusCustomizeTileViewImpl mTileView;
        private final String tag;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public Holder(View view, String str, IQSCustomizer$EditType iQSCustomizer$EditType) {
            super(view);
            this.tag = str;
            this.editType = iQSCustomizer$EditType;
            FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
            View childAt = frameLayout != null ? frameLayout.getChildAt(0) : null;
            OplusCustomizeTileViewImpl oplusCustomizeTileViewImpl = childAt instanceof OplusCustomizeTileViewImpl ? (OplusCustomizeTileViewImpl) childAt : null;
            if (oplusCustomizeTileViewImpl != null) {
                oplusCustomizeTileViewImpl.setBackground(null);
                oplusCustomizeTileViewImpl.getIcon().disableAnimation();
            } else {
                oplusCustomizeTileViewImpl = null;
            }
            this.mTileView = oplusCustomizeTileViewImpl;
            ImageView imageView = oplusCustomizeTileViewImpl != null ? (ImageView) oplusCustomizeTileViewImpl.findViewById(R.id.oplus_qs_tile_custom_add_remove_icon) : null;
            this.addRemoveIconView = imageView != null ? imageView : null;
            this.handler = new Handler(Looper.getMainLooper());
        }

        @Override // com.oplus.systemui.qs.base.customizer.OplusQSBaseDragAdapter.BaseHolder
        public void bind(QSTileQueryHelper.OplusTileInfo oplusTileInfo, boolean z) {
            CharSequence text;
            boolean z2 = false;
            this.itemView.setVisibility((oplusTileInfo == null || !oplusTileInfo.getVisible()) ? 4 : 0);
            if (oplusTileInfo == null) {
                return;
            }
            this.mTileInfo = oplusTileInfo;
            OplusCustomizeTileViewImpl oplusCustomizeTileViewImpl = this.mTileView;
            if (oplusCustomizeTileViewImpl != null) {
                if (z && !oplusTileInfo.isSystem()) {
                    z2 = true;
                }
                oplusCustomizeTileViewImpl.setShowAppLabel(z2);
            }
            OplusCustomizeTileViewImpl oplusCustomizeTileViewImpl2 = this.mTileView;
            String string = null;
            if (oplusCustomizeTileViewImpl2 != null) {
                oplusCustomizeTileViewImpl2.onDrawableUpdate(null, true);
                oplusCustomizeTileViewImpl2.onOutlineUpdate(null);
                oplusCustomizeTileViewImpl2.getIcon().onIconTintUpdate();
                oplusCustomizeTileViewImpl2.refreshColorWhenUiModeChanged(oplusTileInfo.getState());
                oplusCustomizeTileViewImpl2.handleStateChanged(oplusTileInfo.getState());
            }
            ImageView imageView = this.addRemoveIconView;
            if (imageView != null) {
                imageView.setImageResource(this.editType == IQSCustomizer$EditType.BOTTOM ? R.drawable.qs_ic_tile_add_icon : R.drawable.qs_ic_tile_remove_icon);
            }
            OplusCustomizeTileViewImpl oplusCustomizeTileViewImpl3 = this.mTileView;
            TextView textView = oplusCustomizeTileViewImpl3 != null ? (TextView) oplusCustomizeTileViewImpl3.findViewById(R.id.tile_label) : null;
            if (textView == null) {
                textView = null;
            }
            int i = this.editType == IQSCustomizer$EditType.BOTTOM ? R.string.oplus_qs_content_description_add_tile : R.string.oplus_qs_content_description_remove_tile;
            OplusCustomizeTileViewImpl oplusCustomizeTileViewImpl4 = this.mTileView;
            if (oplusCustomizeTileViewImpl4 != null) {
                Context context = this.itemView.getContext();
                if (textView != null && (text = textView.getText()) != null) {
                    string = text.toString();
                }
                oplusCustomizeTileViewImpl4.setContentDescription(context.getString(i, TextUtils.emptyIfNull(string), ""));
            }
            OplusCustomizeTileViewImpl oplusCustomizeTileViewImpl5 = this.mTileView;
            if (oplusCustomizeTileViewImpl5 != null) {
                OplusTileAdapter$Holder$bind$2 oplusTileAdapter$Holder$bind$2 = new OplusTileAdapter$Holder$bind$2();
                oplusTileAdapter$Holder$bind$2.this$0 = this;
                VarHandle.storeStoreFence();
                oplusCustomizeTileViewImpl5.setOnClickListener(oplusTileAdapter$Holder$bind$2);
            }
            OplusCustomizeTileViewImpl oplusCustomizeTileViewImpl6 = this.mTileView;
            if (oplusCustomizeTileViewImpl6 != null) {
                OplusTileAdapter$Holder$bind$3 oplusTileAdapter$Holder$bind$3 = new OplusTileAdapter$Holder$bind$3();
                oplusTileAdapter$Holder$bind$3.this$0 = this;
                VarHandle.storeStoreFence();
                oplusCustomizeTileViewImpl6.setOnLongClickListener(oplusTileAdapter$Holder$bind$3);
            }
        }

        public final void setHolderTileCallback(OplusQSPagerDragAdapter.Callback callback) {
            this.mHolderTileCallback = callback;
        }
    }

    public OplusTileAdapter(Context context, IQSCustomizer$EditType iQSCustomizer$EditType) {
        super(context, iQSCustomizer$EditType);
        this.mContext = context;
        this.editType = iQSCustomizer$EditType;
        this.mTag = iQSCustomizer$EditType.name();
    }

    @Override // com.oplus.systemui.qs.base.customizer.OplusQSPagerDragAdapter
    public void onBind(OplusQSBaseDragAdapter.BaseHolder baseHolder) {
        Holder holder = baseHolder instanceof Holder ? (Holder) baseHolder : null;
        if (holder != null) {
            holder.setHolderTileCallback(getMEditModeCallback());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public OplusQSBaseDragAdapter.BaseHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        Context context = viewGroup.getContext();
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.qs_customize_tile_frame, viewGroup, false);
        context.getClass();
        OplusCustomizeTileViewImpl oplusCustomizeTileViewImpl = new OplusCustomizeTileViewImpl(context, new OplusQSIconViewImpl(context));
        oplusCustomizeTileViewImpl.setEditType(this.editType);
        frameLayout.addView(oplusCustomizeTileViewImpl);
        ImageView imageView = new ImageView(context);
        imageView.setVisibility(0);
        imageView.setId(R.id.oplus_qs_tile_custom_add_remove_icon);
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.qs_customizer_tile_add_remove_icon_size);
        int dimensionPixelSize2 = (KeyguardUtils.Companion.isSimpleMode(this.mContext) || OplusQSDisplayModeUtils.isBigDisplayMode(context)) ? this.mContext.getResources().getDimensionPixelSize(R.dimen.qs_customizer_tile_simple_add_remove_padding) : this.mContext.getResources().getDimensionPixelSize(R.dimen.qs_customizer_tile_add_remove_padding);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        if (this.editType != IQSCustomizer$EditType.HIGHLIGHT) {
            OplusQSPagerDragAdapter.Companion.getClass();
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                layoutParams.gravity = 51;
            } else {
                layoutParams.gravity = 53;
            }
            layoutParams.setMarginsRelative(0, 0, dimensionPixelSize2, 0);
            int dimensionPixelSize3 = this.mContext.getResources().getDimensionPixelSize(R.dimen.qs_quick_tile_size);
            oplusCustomizeTileViewImpl.getIconWithBackground().setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize3, dimensionPixelSize3));
            oplusCustomizeTileViewImpl.getBackgroundView().setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize3, dimensionPixelSize3, 17));
        } else {
            oplusCustomizeTileViewImpl.getIconWithBackground().setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            oplusCustomizeTileViewImpl.getBackgroundView().setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
            OplusQSPagerDragAdapter.Companion.getClass();
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                layoutParams.gravity = 51;
            } else {
                layoutParams.gravity = 53;
            }
            layoutParams.setMarginsRelative(0, 0, 0, 0);
        }
        oplusCustomizeTileViewImpl.getIconWithBackground().addView(imageView, layoutParams);
        return new Holder(frameLayout, this.mTag, this.editType);
    }

    @Override // com.oplus.systemui.qs.base.customizer.OplusQSPagerDragAdapter, com.oplus.systemui.qs.base.customizer.OplusQSBaseDragAdapter
    public final void setTileVisible(int i, boolean z) {
        super.setTileVisible(i, z);
        QSTileQueryHelper.OplusTileInfo tile = getTile(i);
        if (tile == null) {
            return;
        }
        String strName = this.editType.name();
        if (z) {
            QsStatisticUtil.getEditTitleData().setAreaAfter(strName);
            QsStatisticUtil.getEditTitleData().setPositionAfter(i);
        } else {
            QsStatisticUtil.getEditTitleData().setAreaBefore(strName);
            QsStatisticUtil.getEditTitleData().setPositionBefore(i);
        }
        QsStatisticUtil.getEditTitleData().setType(String.valueOf(tile.getSpec()));
    }
}
