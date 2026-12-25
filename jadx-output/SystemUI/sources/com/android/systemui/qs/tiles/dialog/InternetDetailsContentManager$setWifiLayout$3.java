package com.android.systemui.qs.tiles.dialog;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager$setWifiLayout$3 extends RecyclerView.ItemDecoration {
    public /* synthetic */ int $verticalSpacing;
    public /* synthetic */ InternetDetailsContentManager this$0;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.top = this.$verticalSpacing;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition;
        InternetDetailsContentManager internetDetailsContentManager = this.this$0;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return;
        }
        int itemCount = adapter.getItemCount();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != null && (childAdapterPosition = recyclerView.getChildAdapterPosition(childAt)) != -1) {
                LinearLayout linearLayout = (LinearLayout) childAt.requireViewById(R.id.wifi_list);
                Drawable drawable = itemCount == 1 ? internetDetailsContentManager.entryBackgroundInactive : childAdapterPosition == 0 ? internetDetailsContentManager.entryBackgroundStart : (childAdapterPosition != itemCount + (-1) || internetDetailsContentManager.getHasMoreWifiEntries$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()) ? internetDetailsContentManager.entryBackgroundMiddle : internetDetailsContentManager.entryBackgroundEnd;
                int left = linearLayout.getLeft() + childAt.getLeft();
                int top = linearLayout.getTop() + childAt.getTop();
                int right = linearLayout.getRight() + childAt.getLeft();
                int bottom = linearLayout.getBottom() + childAt.getTop();
                if (drawable != null) {
                    drawable.setBounds(left, top, right, bottom);
                }
                if (drawable != null) {
                    drawable.draw(canvas);
                }
            }
        }
    }
}
