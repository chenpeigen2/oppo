package androidx.slice.widget;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceActionImpl;
import com.android.systemui.R;
import com.android.systemui.volume.VolumePanelDialogDelegate$$ExternalSyntheticLambda0;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class ShortcutView extends SliceChildView {
    public SliceItem mActionItem;
    public IconCompat mIcon;
    public final int mLargeIconSize;
    public ListContent mListContent;
    public Set mLoadingActions;
    public final int mSmallIconSize;

    public ShortcutView(Context context) {
        super(context);
        Resources resources = getResources();
        this.mSmallIconSize = resources.getDimensionPixelSize(R.dimen.abc_slice_icon_size);
        this.mLargeIconSize = resources.getDimensionPixelSize(R.dimen.abc_slice_shortcut_size);
    }

    @Override // androidx.slice.widget.SliceChildView
    public Set<SliceItem> getLoadingActions() {
        return this.mLoadingActions;
    }

    @Override // androidx.slice.widget.SliceChildView
    public int getMode() {
        return 3;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.mListContent == null) {
            return false;
        }
        if (!callOnClick()) {
            try {
                SliceItem sliceItem = this.mActionItem;
                if (sliceItem != null) {
                    sliceItem.fireActionInternal(null, null);
                    if (this.mObserver != null) {
                        if (this.mActionItem == null) {
                            this.mListContent.getSliceItem();
                        }
                        ((VolumePanelDialogDelegate$$ExternalSyntheticLambda0) this.mObserver).f$0.dismiss();
                        return true;
                    }
                }
            } catch (PendingIntent.CanceledException e) {
                Log.e("ShortcutView", "PendingIntent for slice cannot be sent", e);
            }
        }
        return true;
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void resetView() {
        this.mListContent = null;
        this.mActionItem = null;
        this.mIcon = null;
        setBackground(null);
        removeAllViews();
    }

    @Override // androidx.slice.widget.SliceChildView
    public void setLoadingActions(Set<SliceItem> set) {
        this.mLoadingActions = set;
    }

    @Override // androidx.slice.widget.SliceChildView
    public void setSliceContent(ListContent listContent) {
        resetView();
        this.mListContent = listContent;
        if (listContent == null) {
            return;
        }
        SliceActionImpl shortcut = listContent.getShortcut(getContext());
        this.mActionItem = shortcut.getActionItem();
        this.mIcon = shortcut.getIcon();
        boolean z = shortcut.getImageMode() == 0;
        int accentColor = this.mListContent.getAccentColor();
        if (accentColor == -1) {
            accentColor = SliceViewUtil.getColorAttr(android.R.attr.colorAccent, getContext());
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.setTint(accentColor);
        ImageView imageView = new ImageView(getContext());
        if (this.mIcon != null && z) {
            imageView.setBackground(shapeDrawable);
        }
        addView(imageView);
        if (this.mIcon != null) {
            int i = z ? this.mSmallIconSize : this.mLargeIconSize;
            Context context = getContext();
            IconCompat iconCompat = this.mIcon;
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(iconCompat.loadDrawable(context));
            imageView2.setScaleType(!z ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.CENTER_INSIDE);
            addView(imageView2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView2.getLayoutParams();
            if (z) {
                imageView2.setColorFilter(-1);
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                imageView2.layout(0, 0, i, i);
                imageView2.draw(canvas);
                imageView2.setImageBitmap(SliceViewUtil.getCircularBitmap(bitmapCreateBitmap));
            }
            layoutParams.width = i;
            layoutParams.height = i;
            layoutParams.gravity = 17;
            setClickable(true);
        } else {
            setClickable(false);
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams2.gravity = 17;
        setLayoutParams(layoutParams2);
    }
}
