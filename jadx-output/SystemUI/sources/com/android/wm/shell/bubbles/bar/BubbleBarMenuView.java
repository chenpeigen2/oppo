package com.android.wm.shell.bubbles.bar;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.shared.TypefaceUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleBarMenuView extends LinearLayout {
    private static final int SHOW_MENU_STAGES_COUNT = 3;
    private ViewGroup mActionsSectionView;
    private ImageView mBubbleDismissIconView;
    private ImageView mBubbleIconView;
    private ViewGroup mBubbleSectionView;
    private TextView mBubbleTitleView;

    public BubbleBarMenuView(Context context) {
        this(context, null);
    }

    private void setAlphaForTitleViews(float f) {
        this.mBubbleIconView.setAlpha(f);
        this.mBubbleTitleView.setAlpha(f);
        this.mBubbleDismissIconView.setAlpha(f);
    }

    private void setMenuItemViewsAlpha(float f) {
        for (int childCount = this.mActionsSectionView.getChildCount() - 1; childCount >= 0; childCount--) {
            this.mActionsSectionView.getChildAt(childCount).setAlpha(f);
        }
    }

    private void updateThemeColors() {
        this.mActionsSectionView.getBackground().setTint(((LinearLayout) this).mContext.getColor(R.color.ripple_material_dark));
        this.mBubbleDismissIconView.setImageTintList(ColorStateList.valueOf(((LinearLayout) this).mContext.getColor(R.color.primary_text_holo_light)));
    }

    public void animateFromStartScale(float f, float f2) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_manage_menu_elevation);
        setScaleX(f);
        setScaleY(f);
        setAlphaForTitleViews(f2);
        float f3 = dimensionPixelSize;
        this.mBubbleSectionView.setElevation(f3 * f2);
        float fMax = Math.max(0.0f, (f2 - 0.33333334f) * 2.0f);
        float fMax2 = Math.max(0.0f, (f2 - 0.6666667f) * 3.0f);
        this.mActionsSectionView.setAlpha(fMax);
        this.mActionsSectionView.setElevation(f3 * fMax);
        setMenuItemViewsAlpha(fMax2);
    }

    @Override // android.view.View
    public float getAlpha() {
        return this.mBubbleSectionView.getAlpha();
    }

    public float getTitleItemHeight() {
        return this.mBubbleSectionView.getHeight();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mBubbleSectionView = (ViewGroup) findViewById(com.android.wm.shell.R.id.bubble_bar_manage_menu_bubble_section);
        this.mActionsSectionView = (ViewGroup) findViewById(com.android.wm.shell.R.id.bubble_bar_manage_menu_actions_section);
        this.mBubbleIconView = (ImageView) findViewById(com.android.wm.shell.R.id.bubble_bar_manage_menu_bubble_icon);
        TextView textView = (TextView) findViewById(com.android.wm.shell.R.id.bubble_bar_manage_menu_bubble_title);
        this.mBubbleTitleView = textView;
        TypefaceUtils.setTypeface(textView, TypefaceUtils.FontFamily.GSF_TITLE_MEDIUM);
        this.mBubbleDismissIconView = (ImageView) findViewById(com.android.wm.shell.R.id.bubble_bar_manage_menu_dismiss_icon);
        updateThemeColors();
        this.mBubbleSectionView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarMenuView.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, BubbleBarMenuView.this.getResources().getString(com.android.wm.shell.R.string.bubble_accessibility_action_collapse_menu)));
            }
        });
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        this.mBubbleSectionView.setAlpha(f);
        this.mActionsSectionView.setAlpha(f);
    }

    public void setOnCloseListener(Runnable runnable) {
        ViewGroup viewGroup = this.mBubbleSectionView;
        BubbleBarMenuView$$ExternalSyntheticLambda0 bubbleBarMenuView$$ExternalSyntheticLambda0 = new BubbleBarMenuView$$ExternalSyntheticLambda0();
        bubbleBarMenuView$$ExternalSyntheticLambda0.f$0 = runnable;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(bubbleBarMenuView$$ExternalSyntheticLambda0);
    }

    public void updateActions(ArrayList<MenuAction> arrayList) {
        this.mActionsSectionView.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(((LinearLayout) this).mContext);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            MenuAction menuAction = arrayList.get(i);
            i++;
            MenuAction menuAction2 = menuAction;
            BubbleBarMenuItemView bubbleBarMenuItemView = (BubbleBarMenuItemView) layoutInflaterFrom.inflate(com.android.wm.shell.R.layout.bubble_bar_menu_item, this.mActionsSectionView, false);
            bubbleBarMenuItemView.update(menuAction2.mIcon, menuAction2.mTitle, menuAction2.mTint);
            bubbleBarMenuItemView.setOnClickListener(menuAction2.mOnClick);
            this.mActionsSectionView.addView(bubbleBarMenuItemView);
        }
    }

    public void updateInfo(Bubble bubble) {
        if (bubble.getIcon() != null) {
            this.mBubbleIconView.setImageIcon(bubble.getIcon());
        } else {
            bubble.getBubbleIcon().setOnImageView(this.mBubbleIconView);
        }
        this.mBubbleTitleView.setText(bubble.getTitle());
    }

    public BubbleBarMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleBarMenuView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleBarMenuView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class MenuAction {
        private DrawableProvider mIcon;
        private View.OnClickListener mOnClick;
        private int mTint;
        private String mTitle;

        public MenuAction(DrawableProvider drawableProvider, String str, int i, View.OnClickListener onClickListener) {
            this.mIcon = drawableProvider;
            this.mTitle = str;
            this.mTint = i;
            this.mOnClick = onClickListener;
        }

        public MenuAction(DrawableProvider drawableProvider, String str, View.OnClickListener onClickListener) {
            this(drawableProvider, str, 0, onClickListener);
        }
    }
}
