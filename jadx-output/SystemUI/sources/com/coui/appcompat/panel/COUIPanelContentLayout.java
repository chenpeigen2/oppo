package com.coui.appcompat.panel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.systemui.R;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.poplist.PopupMenuConfigRule;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class COUIPanelContentLayout extends LinearLayout implements PopupMenuConfigRule {
    private static final Rect PANEL_OUTSETS = new Rect();
    private COUIPanelPressHelper mCOUIPanelPressHelper;
    private Rect mDisplayFrame;
    private boolean mIsLayoutAtMaxHeight;
    public boolean mIsTurnOnAnim;
    private int mPaddingBottomTemp;
    private final int mPanelHorizontalPadding;
    private boolean mPopupRuleEnable;
    private boolean mPopupVerticalRuleEnable;
    private Rect mWindowFrame;

    public COUIPanelContentLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPopupRuleEnable = true;
        this.mPopupVerticalRuleEnable = true;
        this.mWindowFrame = null;
        this.mCOUIPanelPressHelper = new COUIPanelPressHelper();
        this.mPanelHorizontalPadding = context.getResources().getDimensionPixelOffset(R.dimen.coui_bottom_sheet_content_horizontal_padding_with_card);
        this.mPaddingBottomTemp = -1;
    }

    private int getNavigationBarHeight(WindowInsets windowInsets, Configuration configuration) {
        if (windowInsets != null) {
            return windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        }
        int identifier = getContext().getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        return configuration != null ? getContext().createConfigurationContext(configuration).getResources().getDimensionPixelSize(identifier) : getContext().getResources().getDimensionPixelSize(identifier);
    }

    private void initButton(Button button, String str, View.OnClickListener onClickListener) {
        if (button != null) {
            if (TextUtils.isEmpty(str)) {
                button.setVisibility(8);
                return;
            }
            button.setVisibility(0);
            button.setText(str);
            button.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setDragViewPressAnim$0(View view, boolean z, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (view != null) {
                view.setVisibility(0);
            }
            if (z) {
                this.mIsTurnOnAnim = true;
                this.mCOUIPanelPressHelper.startAnim(view);
            }
        }
        return true;
    }

    private void setSpecifyViewPaddingButton(boolean z, int i) {
        View viewFindViewById = getRootView().findViewById(R.id.coui_need_set_paddingbottom_id);
        if (viewFindViewById != null) {
            if (!z) {
                if (this.mPaddingBottomTemp != -1) {
                    viewFindViewById.setPadding(viewFindViewById.getPaddingStart(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingEnd(), this.mPaddingBottomTemp);
                    this.mPaddingBottomTemp = -1;
                    return;
                }
                return;
            }
            int i2 = this.mPaddingBottomTemp;
            if (i > 0) {
                if (i2 == -1) {
                    this.mPaddingBottomTemp = viewFindViewById.getPaddingBottom();
                    viewFindViewById.setPadding(viewFindViewById.getPaddingStart(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingEnd(), i + this.mPaddingBottomTemp);
                    return;
                }
                return;
            }
            if (i2 != -1) {
                viewFindViewById.setPadding(viewFindViewById.getPaddingStart(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingEnd(), this.mPaddingBottomTemp);
                this.mPaddingBottomTemp = -1;
            }
        }
    }

    public void addContentView(View view) {
        LinearLayout linearLayout;
        if (view == null || (linearLayout = (LinearLayout) findViewById(R.id.panel_content)) == null) {
            return;
        }
        linearLayout.setClipChildren(false);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, -1));
    }

    public void dragBgEndAnim() {
        this.mCOUIPanelPressHelper.endAnim(findViewById(R.id.tv_drag_press_bg));
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getBarrierDirection() {
        return getDisplayFrame().isEmpty() ? -1 : 4;
    }

    public COUIButtonBarLayout getBtnBarLayout() {
        return (COUIButtonBarLayout) findViewById(R.id.bottom_bar);
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public Rect getDisplayFrame() {
        if (this.mDisplayFrame == null) {
            this.mDisplayFrame = new Rect();
        }
        getGlobalVisibleRect(this.mDisplayFrame);
        Rect rect = this.mDisplayFrame;
        int i = rect.left;
        int i2 = this.mPanelHorizontalPadding;
        rect.left = i + i2;
        rect.right -= i2;
        return rect;
    }

    public View getDivider() {
        return findViewById(R.id.divider_line);
    }

    public View getDragBgView() {
        return findViewById(R.id.tv_drag_press_bg);
    }

    public ImageView getDragView() {
        return (ImageView) findViewById(R.id.drag_img);
    }

    public FrameLayout getDrawLayout() {
        return (FrameLayout) findViewById(R.id.drag_layout);
    }

    public boolean getLayoutAtMaxHeight() {
        return this.mIsLayoutAtMaxHeight;
    }

    public int getMaxHeight() {
        return COUIPanelMultiWindowUtils.getPanelMaxHeight(getContext(), null);
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public Rect getOutsets() {
        return PANEL_OUTSETS;
    }

    public COUIPanelBarView getPanelBarView() {
        return (COUIPanelBarView) findViewById(R.id.panel_drag_bar);
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public boolean getPopupMenuRuleEnabled() {
        return this.mPopupRuleEnable;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public boolean getPopupMenuVerticalRuleEnabled() {
        if (!this.mPopupVerticalRuleEnable) {
            return false;
        }
        if (this.mWindowFrame == null) {
            this.mWindowFrame = new Rect();
        }
        getGlobalVisibleRect(this.mWindowFrame);
        if (this.mWindowFrame.isEmpty()) {
            return false;
        }
        return this.mWindowFrame.height() > getContext().getResources().getDimensionPixelSize(R.dimen.coui_popup_list_window_min_window_height_to_apply_vertical_barrier);
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getType() {
        return 2;
    }

    public void refresh() {
        findViewById(R.id.tv_drag_press_bg).setBackground(AppCompatResources.getDrawable(getContext(), R.drawable.coui_pannel_press_shadow_bg));
    }

    public void removeContentView() {
        ((LinearLayout) findViewById(R.id.panel_content)).removeAllViews();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void removeDragViewPressAnim() {
        View viewFindViewById = findViewById(R.id.tv_drag_press_bg);
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(null);
        }
    }

    public void setCenterButton(String str, View.OnClickListener onClickListener) {
        initButton((Button) findViewById(android.R.id.button3), str, onClickListener);
    }

    public void setDividerVisibility(boolean z) {
        View viewFindViewById = findViewById(R.id.divider_line);
        if (z) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void setDragViewDrawable(Drawable drawable) {
        if (drawable != null) {
            ((ImageView) findViewById(R.id.drag_img)).setImageDrawable(drawable);
        }
    }

    public void setDragViewDrawableTintColor(int i) {
        ((AppCompatImageView) findViewById(R.id.drag_img)).getDrawable().setTint(i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setDragViewPressAnim(boolean z) {
        View viewFindViewById = findViewById(R.id.tv_drag_press_bg);
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(null);
            COUIPanelContentLayout$$ExternalSyntheticLambda0 cOUIPanelContentLayout$$ExternalSyntheticLambda0 = new COUIPanelContentLayout$$ExternalSyntheticLambda0();
            cOUIPanelContentLayout$$ExternalSyntheticLambda0.f$0 = this;
            cOUIPanelContentLayout$$ExternalSyntheticLambda0.f$1 = viewFindViewById;
            cOUIPanelContentLayout$$ExternalSyntheticLambda0.f$2 = z;
            VarHandle.storeStoreFence();
            viewFindViewById.setOnTouchListener(cOUIPanelContentLayout$$ExternalSyntheticLambda0);
        }
    }

    public void setLayoutAtMaxHeight(boolean z) {
        this.mIsLayoutAtMaxHeight = z;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            if (z) {
                layoutParams.height = -1;
            } else {
                layoutParams.height = -2;
            }
            requestLayout();
        }
    }

    public void setLeftButton(String str, View.OnClickListener onClickListener) {
        initButton((Button) findViewById(android.R.id.button2), str, onClickListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setNavigationMargin(android.content.res.Configuration r6, android.view.WindowInsets r7, boolean r8, boolean r9) {
        /*
            r5 = this;
            android.content.Context r0 = r5.getContext()
            android.app.Activity r0 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.contextToActivity(r0)
            boolean r0 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.isDisplayInUpperWindow(r0)
            android.content.Context r1 = r5.getContext()
            android.app.Activity r1 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.contextToActivity(r1)
            boolean r1 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.isInMultiWindowMode(r1)
            android.content.Context r2 = r5.getContext()
            r3 = 0
            boolean r2 = com.coui.appcompat.panel.COUIPanelMultiWindowUtils.isSmallScreen(r2, r3)
            int r6 = r5.getNavigationBarHeight(r7, r6)
            android.view.View r7 = r5.getRootView()
            r3 = 2131362696(0x7f0a0388, float:1.834518E38)
            android.view.View r7 = r7.findViewById(r3)
            r3 = 0
            if (r7 == 0) goto L45
            r4 = 2131362827(0x7f0a040b, float:1.8345446E38)
            android.view.View r7 = r7.findViewById(r4)
            boolean r4 = r7 instanceof com.coui.appcompat.panel.COUIPanelPercentFrameLayout
            if (r4 == 0) goto L45
            com.coui.appcompat.panel.COUIPanelPercentFrameLayout r7 = (com.coui.appcompat.panel.COUIPanelPercentFrameLayout) r7
            boolean r7 = r7.isIsHandlePanel()
            goto L46
        L45:
            r7 = r3
        L46:
            if (r0 == 0) goto L4b
            if (r1 == 0) goto L4b
            goto L51
        L4b:
            if (r2 != 0) goto L51
            if (r7 == 0) goto L50
            goto L51
        L50:
            r6 = r3
        L51:
            android.content.Context r7 = r5.getContext()
            boolean r7 = com.coui.appcompat.panel.COUINavigationBarUtil.isGestureNavigation(r7)
            if (r7 != 0) goto L69
            android.content.Context r7 = r5.getContext()
            boolean r7 = com.coui.appcompat.uiutil.UIUtil.isInFreeFormModeWindowMode(r7)
            if (r7 != 0) goto L69
            if (r9 == 0) goto L68
            goto L69
        L68:
            return
        L69:
            r5.setSpecifyViewPaddingButton(r8, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.panel.COUIPanelContentLayout.setNavigationMargin(android.content.res.Configuration, android.view.WindowInsets, boolean, boolean):void");
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public void setPopupMenuRuleEnabled(boolean z) {
        this.mPopupRuleEnable = z;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public void setPopupMenuVerticalRuleEnabled(boolean z) {
        this.mPopupVerticalRuleEnable = z;
    }

    public void setRightButton(String str, View.OnClickListener onClickListener) {
        initButton((Button) findViewById(android.R.id.button1), str, onClickListener);
    }

    public void setUpBottomBar(boolean z, String str, View.OnClickListener onClickListener, String str2, View.OnClickListener onClickListener2, String str3, View.OnClickListener onClickListener3) {
        setDividerVisibility(z);
        COUIButtonBarLayout cOUIButtonBarLayout = (COUIButtonBarLayout) findViewById(R.id.bottom_bar);
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            cOUIButtonBarLayout.setVisibility(8);
            return;
        }
        cOUIButtonBarLayout.setVisibility(0);
        cOUIButtonBarLayout.setVerButDividerVerMargin(getContext().getResources().getDimensionPixelOffset(R.dimen.coui_panel_bottom_bar_padding_top));
        cOUIButtonBarLayout.setVerButVerPadding(getContext().getResources().getDimensionPixelOffset(R.dimen.coui_panel_bottom_button_vertical_padding));
        cOUIButtonBarLayout.setVerPaddingBottom(getContext().getResources().getDimensionPixelOffset(R.dimen.coui_panel_bottom_bar_padding_bottom));
        cOUIButtonBarLayout.setVerButPaddingOffset(0);
        Button button = (Button) findViewById(android.R.id.button2);
        Button button2 = (Button) findViewById(android.R.id.button3);
        Button button3 = (Button) findViewById(android.R.id.button1);
        initButton(button, str, onClickListener);
        initButton(button2, str2, onClickListener2);
        initButton(button3, str3, onClickListener3);
    }

    public COUIPanelContentLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIPanelContentLayout(Context context) {
        this(context, null);
    }

    @Deprecated
    public void setNavigationMargin(Configuration configuration, int i, WindowInsets windowInsets) {
        setNavigationMargin(configuration, windowInsets, true, false);
    }
}
