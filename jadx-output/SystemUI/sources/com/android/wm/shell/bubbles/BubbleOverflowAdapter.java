package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BadgedImageView;
import com.android.wm.shell.shared.TypefaceUtils;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class BubbleOverflowAdapter extends RecyclerView.Adapter {
    private static final String TAG = "Bubbles";
    private List<Bubble> mBubbles;
    private Context mContext;
    private BubblePositioner mPositioner;
    private Consumer<Bubble> mPromoteBubbleFromOverflow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class ViewHolder extends RecyclerView.ViewHolder {
        public BadgedImageView iconView;
        public LinearLayout overflowItem;
        public TextView textView;

        public ViewHolder(LinearLayout linearLayout, BubblePositioner bubblePositioner) {
            super(linearLayout);
            this.overflowItem = linearLayout;
            BadgedImageView badgedImageView = (BadgedImageView) linearLayout.findViewById(R.id.bubble_view);
            this.iconView = badgedImageView;
            badgedImageView.initialize(bubblePositioner);
            this.textView = (TextView) linearLayout.findViewById(R.id.bubble_view_name);
        }
    }

    public BubbleOverflowAdapter(Context context, List<Bubble> list, Consumer<Bubble> consumer, BubblePositioner bubblePositioner) {
        this.mContext = context;
        this.mBubbles = list;
        this.mPromoteBubbleFromOverflow = consumer;
        this.mPositioner = bubblePositioner;
    }

    private int getItemTextColor() {
        return this.mContext.getColor(android.R.color.primary_text_holo_light);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(Bubble bubble, View view) {
        this.mBubbles.remove(bubble);
        notifyDataSetChanged();
        this.mPromoteBubbleFromOverflow.accept(bubble);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mBubbles.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        Bubble bubble = this.mBubbles.get(i);
        viewHolder.iconView.setRenderedBubble(bubble);
        viewHolder.iconView.removeDotSuppressionFlag(BadgedImageView.SuppressionFlag.FLYOUT_VISIBLE);
        viewHolder.iconView.setClickable(false);
        viewHolder.iconView.setImportantForAccessibility(2);
        LinearLayout linearLayout = viewHolder.overflowItem;
        BubbleOverflowAdapter$$ExternalSyntheticLambda0 bubbleOverflowAdapter$$ExternalSyntheticLambda0 = new BubbleOverflowAdapter$$ExternalSyntheticLambda0();
        bubbleOverflowAdapter$$ExternalSyntheticLambda0.f$0 = this;
        bubbleOverflowAdapter$$ExternalSyntheticLambda0.f$1 = bubble;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(bubbleOverflowAdapter$$ExternalSyntheticLambda0);
        String title = bubble.getTitle();
        if (title == null) {
            title = this.mContext.getResources().getString(R.string.notification_bubble_title);
        }
        viewHolder.overflowItem.setContentDescription(this.mContext.getResources().getString(R.string.bubble_content_description_single, title, bubble.getAppName()));
        viewHolder.overflowItem.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.bubbles.BubbleOverflowAdapter.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, BubbleOverflowAdapter.this.mContext.getResources().getString(R.string.bubble_accessibility_action_add_back)));
            }
        });
        viewHolder.textView.setText(bubble.getShortcutInfo() != null ? bubble.getShortcutInfo().getLabel() : bubble.getAppName());
        viewHolder.textView.setTextColor(getItemTextColor());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bubble_overflow_view, viewGroup, false);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        TypefaceUtils.setTypeface((TextView) linearLayout.findViewById(R.id.bubble_view_name), TypefaceUtils.FontFamily.GSF_LABEL_LARGE);
        return new ViewHolder(linearLayout, this.mPositioner);
    }
}
