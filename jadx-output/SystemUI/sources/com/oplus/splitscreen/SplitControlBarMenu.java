package com.oplus.splitscreen;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.oplus.splitscreen.observer.CloseSystemDialogObserver;
import com.oplus.splitscreen.observer.DisplayConfigurationObserver;
import com.oplus.splitscreen.util.SplitScreenUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SplitControlBarMenu implements CloseSystemDialogObserver.OnCloseSystemDialogListener, DisplayConfigurationObserver.OnDisplayConfigChangeListener {
    public List mAppItems;
    public Context mContext;
    public AppIconListAdapter mIconAdapter;
    public ShellExecutor mMainExecutor;
    public Executor mMainExecutor$1;
    public SplitControlBarMenuHandler mMenuHandler;
    public COUIPopupWindow mMenuPopup;
    public RecyclerView mRv;
    public boolean mShowForMainStage;
    public Binder mWindowToken;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppIconListAdapter extends RecyclerView.Adapter {
        public AppIconListAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return ((ArrayList) SplitControlBarMenu.this.mAppItems).size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            return 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            IconViewHolder iconViewHolder = (IconViewHolder) viewHolder;
            AppMenuItem appMenuItem = (AppMenuItem) ((ArrayList) SplitControlBarMenu.this.mAppItems).get(i);
            SplitControlBarMenu splitControlBarMenu = SplitControlBarMenu.this;
            if ("allApps".equals(appMenuItem.mPkg)) {
                ImageView imageView = iconViewHolder.mIconImg;
                splitControlBarMenu.getClass();
                imageView.setPadding(0, 0, 0, 0);
            }
            iconViewHolder.mIconImg.setImageDrawable(appMenuItem.mIcon);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            SplitControlBarMenu splitControlBarMenu = SplitControlBarMenu.this;
            return splitControlBarMenu.new IconViewHolder(LayoutInflater.from(splitControlBarMenu.mContext).inflate(R.layout.split_screen_control_bar_menu_icon_item, viewGroup, false));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppMenuItem {
        public final Drawable mIcon;
        public final String mPkg;

        public AppMenuItem(String str, Drawable drawable) {
            this.mPkg = str;
            this.mIcon = drawable;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconViewHolder extends RecyclerView.ViewHolder {
        public final ImageView mIconImg;

        public IconViewHolder(View view) {
            super(view);
            ImageView imageView = (ImageView) view;
            this.mIconImg = imageView;
            SplitControlBarMenu$$ExternalSyntheticLambda3 splitControlBarMenu$$ExternalSyntheticLambda3 = new SplitControlBarMenu$$ExternalSyntheticLambda3(1);
            splitControlBarMenu$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            imageView.setOnClickListener(splitControlBarMenu$$ExternalSyntheticLambda3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ItemDecoration extends RecyclerView.ItemDecoration {
        public Drawable mDivider;
        public int mItemSpacing;
        public /* synthetic */ SplitControlBarMenu this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            SplitControlBarMenu splitControlBarMenu = this.this$0;
            int size = ((ArrayList) splitControlBarMenu.mAppItems).size();
            int i = this.mItemSpacing;
            int i2 = i / 2;
            rect.left = i2;
            rect.right = i2;
            boolean zIsLayoutDirectionRtl = SplitScreenUtils.isLayoutDirectionRtl();
            if (size >= 2) {
                if (zIsLayoutDirectionRtl) {
                    if (recyclerView.getChildAdapterPosition(view) == size - 1) {
                        rect.right = DividerUtils.dpToPx(2.0f, splitControlBarMenu.mContext.getResources()) + i;
                        rect.left = i2;
                    }
                    if (recyclerView.getChildAdapterPosition(view) == size - 2) {
                        rect.right = i2;
                        rect.left = DividerUtils.dpToPx(3.0f, splitControlBarMenu.mContext.getResources()) + i;
                        return;
                    }
                    return;
                }
                if (recyclerView.getChildAdapterPosition(view) == size - 1) {
                    rect.left = DividerUtils.dpToPx(2.0f, splitControlBarMenu.mContext.getResources()) + i;
                    rect.right = i2;
                }
                if (recyclerView.getChildAdapterPosition(view) == size - 2) {
                    rect.left = i2;
                    rect.right = DividerUtils.dpToPx(3.0f, splitControlBarMenu.mContext.getResources()) + i;
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            SplitControlBarMenu splitControlBarMenu = this.this$0;
            int size = ((ArrayList) splitControlBarMenu.mAppItems).size();
            if (size >= 2) {
                View childAt = SplitScreenUtils.isLayoutDirectionRtl() ? recyclerView.getChildAt(size - 1) : recyclerView.getChildAt(size - 2);
                int iDpToPx = DividerUtils.dpToPx(2.0f, splitControlBarMenu.mContext.getResources()) + childAt.getRight() + this.mItemSpacing;
                int iDpToPx2 = DividerUtils.dpToPx(6.0f, splitControlBarMenu.mContext.getResources()) + childAt.getTop();
                this.mDivider.setBounds(iDpToPx, iDpToPx2, DividerUtils.dpToPx(1.0f, splitControlBarMenu.mContext.getResources()) + iDpToPx, DividerUtils.dpToPx(24.0f, splitControlBarMenu.mContext.getResources()) + iDpToPx2);
                this.mDivider.draw(canvas);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SplitControlBarMenuHandler {
        void onAppIconClick(String str, boolean z);

        void onControlBarClicked(boolean z);

        void onFullscreenClick(boolean z);
    }

    public final void hidePopupInMainThread() {
        ShellExecutor shellExecutor = this.mMainExecutor;
        SplitControlBarMenu$$ExternalSyntheticLambda1 splitControlBarMenu$$ExternalSyntheticLambda1 = new SplitControlBarMenu$$ExternalSyntheticLambda1();
        splitControlBarMenu$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(splitControlBarMenu$$ExternalSyntheticLambda1);
    }

    @Override // com.oplus.splitscreen.observer.CloseSystemDialogObserver.OnCloseSystemDialogListener
    public final void onCloseSystemDialog() {
        Executor executor = this.mMainExecutor$1;
        SplitControlBarMenu$$ExternalSyntheticLambda1 splitControlBarMenu$$ExternalSyntheticLambda1 = new SplitControlBarMenu$$ExternalSyntheticLambda1();
        splitControlBarMenu$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(splitControlBarMenu$$ExternalSyntheticLambda1);
    }

    @Override // com.oplus.splitscreen.observer.DisplayConfigurationObserver.OnDisplayConfigChangeListener
    public final void onDisplayRotationChange(int i, int i2) {
        Executor executor = this.mMainExecutor$1;
        SplitControlBarMenu$$ExternalSyntheticLambda1 splitControlBarMenu$$ExternalSyntheticLambda1 = new SplitControlBarMenu$$ExternalSyntheticLambda1();
        splitControlBarMenu$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(splitControlBarMenu$$ExternalSyntheticLambda1);
    }
}
