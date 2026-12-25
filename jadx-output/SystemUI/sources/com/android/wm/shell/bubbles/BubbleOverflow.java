package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BadgedImageView;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.bubbles.bar.BubbleBarLayerView;
import com.android.wm.shell.bubbles.model.BubbleIcon;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BubbleOverflow implements BubbleViewProvider {
    public static final Companion Companion = new Companion(null);
    public static final String KEY = "Overflow";
    private BubbleIcon.Custom bitmap;
    private BubbleBarExpandedView bubbleBarExpandedView;
    private final Context context;
    private int dotColor;
    private BubbleExpandedView expandedView;
    private final LayoutInflater inflater;
    private BadgedImageView overflowBtn;
    private int overflowIconInset;
    private final BubblePositioner positioner;
    private boolean showDot;

    public BubbleOverflow(Context context, BubblePositioner bubblePositioner) {
        this.context = context;
        this.positioner = bubblePositioner;
        this.inflater = LayoutInflater.from(context);
        updateResources();
        this.expandedView = null;
        this.overflowBtn = null;
    }

    private final BubbleBarExpandedView createBubbleBarExpandedView() {
        BubbleBarExpandedView bubbleBarExpandedView = (BubbleBarExpandedView) this.inflater.inflate(R.layout.bubble_bar_expanded_view, (ViewGroup) null, false);
        bubbleBarExpandedView.applyThemeAttrs();
        this.bubbleBarExpandedView = bubbleBarExpandedView;
        return bubbleBarExpandedView;
    }

    private final BubbleExpandedView createExpandedView() {
        BubbleExpandedView bubbleExpandedView = (BubbleExpandedView) this.inflater.inflate(R.layout.bubble_expanded_view, (ViewGroup) null, false);
        bubbleExpandedView.applyThemeAttrs();
        this.expandedView = bubbleExpandedView;
        updateResources();
        return bubbleExpandedView;
    }

    private final void updateBtnTheme() {
        Drawable iconDrawable;
        Resources resources = this.context.getResources();
        int color = this.context.getColor(android.R.color.profile_badge_3_dark);
        int color2 = this.context.getColor(android.R.color.primary_text_disable_only_holo_dark);
        this.dotColor = color;
        BadgedImageView badgedImageView = this.overflowBtn;
        if (badgedImageView != null && (iconDrawable = badgedImageView.getIconDrawable()) != null) {
            iconDrawable.setTint(color2);
        }
        BubbleIconFactory bubbleIconFactory = new BubbleIconFactory(this.context, resources.getDimensionPixelSize(R.dimen.bubble_size), resources.getDimensionPixelSize(R.dimen.bubble_badge_size), this.context.getColor(com.android.systemui.R.color.important_conversation), resources.getDimensionPixelSize(android.R.dimen.item_touch_helper_swipe_escape_max_velocity));
        BadgedImageView badgedImageView2 = this.overflowBtn;
        this.bitmap = new BubbleIcon.Custom(bubbleIconFactory.createBadgedIconBitmap(new AdaptiveIconDrawable(new ColorDrawable(color), new InsetDrawable(badgedImageView2 != null ? badgedImageView2.getIconDrawable() : null, this.overflowIconInset)), new BaseIconFactory.IconOptions().setBitmapGenerationMode(1).setExtractedColor(0)).icon);
        BadgedImageView badgedImageView3 = this.overflowBtn;
        if (badgedImageView3 != null) {
            badgedImageView3.setRenderedBubble(this);
        }
        BadgedImageView badgedImageView4 = this.overflowBtn;
        if (badgedImageView4 != null) {
            badgedImageView4.removeDotSuppressionFlag(BadgedImageView.SuppressionFlag.FLYOUT_VISIBLE);
        }
    }

    public final void cleanUpExpandedState() {
        BubbleExpandedView bubbleExpandedView = this.expandedView;
        if (bubbleExpandedView != null) {
            ViewParent parent = bubbleExpandedView.getParent();
            BubbleStackView bubbleStackView = parent instanceof BubbleStackView ? (BubbleStackView) parent : null;
            if (bubbleStackView != null) {
                bubbleStackView.removeView(bubbleExpandedView);
            }
            bubbleExpandedView.cleanUpExpandedState();
        }
        this.expandedView = null;
        BubbleBarExpandedView bubbleBarExpandedView = this.bubbleBarExpandedView;
        if (bubbleBarExpandedView != null) {
            ViewParent parent2 = bubbleBarExpandedView.getParent();
            BubbleBarLayerView bubbleBarLayerView = parent2 instanceof BubbleBarLayerView ? (BubbleBarLayerView) parent2 : null;
            if (bubbleBarLayerView != null) {
                bubbleBarLayerView.removeView(bubbleBarExpandedView);
            }
            bubbleBarExpandedView.cleanUpExpandedState();
        }
        this.bubbleBarExpandedView = null;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public /* bridge */ /* synthetic */ BitmapInfo getAppBadge() {
        return (BitmapInfo) m7165getAppBadge();
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public BubbleBarExpandedView getBubbleBarExpandedView() {
        return this.bubbleBarExpandedView;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public BubbleIcon.Custom getBubbleIcon() {
        BubbleIcon.Custom custom = this.bitmap;
        if (custom == null) {
            return null;
        }
        return custom;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public int getDotColor() {
        return this.dotColor;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public BubbleExpandedView getExpandedView() {
        return this.expandedView;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public BadgedImageView getIconView() {
        if (this.overflowBtn == null) {
            BadgedImageView badgedImageView = (BadgedImageView) this.inflater.inflate(R.layout.bubble_overflow_button, (ViewGroup) null, false);
            this.overflowBtn = badgedImageView;
            if (badgedImageView != null) {
                badgedImageView.initialize(this.positioner);
            }
            BadgedImageView badgedImageView2 = this.overflowBtn;
            if (badgedImageView2 != null) {
                badgedImageView2.setContentDescription(this.context.getResources().getString(R.string.bubble_overflow_button_content_description));
            }
            int bubbleSize = this.positioner.getBubbleSize();
            BadgedImageView badgedImageView3 = this.overflowBtn;
            if (badgedImageView3 != null) {
                badgedImageView3.setLayoutParams(new FrameLayout.LayoutParams(bubbleSize, bubbleSize));
            }
            updateBtnTheme();
        }
        return this.overflowBtn;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public String getKey() {
        return KEY;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public /* bridge */ /* synthetic */ BitmapInfo getRawAppBadge() {
        return (BitmapInfo) m7166getRawAppBadge();
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public int getTaskId() {
        return -1;
    }

    public final void initialize(BubbleExpandedViewManager bubbleExpandedViewManager, BubbleStackView bubbleStackView, BubblePositioner bubblePositioner) {
        createExpandedView().initialize(bubbleExpandedViewManager, bubbleStackView, bubblePositioner, true, null);
    }

    public final void initializeForBubbleBar(BubbleExpandedViewManager bubbleExpandedViewManager, BubblePositioner bubblePositioner) {
        createBubbleBarExpandedView().initialize(bubbleExpandedViewManager, bubblePositioner, true, null, null);
    }

    public final void setShowDot(boolean z) {
        BadgedImageView badgedImageView;
        this.showDot = z;
        BadgedImageView badgedImageView2 = this.overflowBtn;
        if (badgedImageView2 == null || badgedImageView2.getVisibility() != 0 || (badgedImageView = this.overflowBtn) == null) {
            return;
        }
        badgedImageView.updateDotVisibility(true);
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public void setTaskViewVisibility(boolean z) {
    }

    public final void setVisible(int i) {
        BadgedImageView badgedImageView = this.overflowBtn;
        if (badgedImageView != null) {
            badgedImageView.setVisibility(i);
        }
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public boolean showDot() {
        return this.showDot;
    }

    public final void update() {
        updateResources();
        BubbleExpandedView expandedView = getExpandedView();
        if (expandedView != null) {
            expandedView.applyThemeAttrs();
        }
        BubbleBarExpandedView bubbleBarExpandedView = getBubbleBarExpandedView();
        if (bubbleBarExpandedView != null) {
            bubbleBarExpandedView.applyThemeAttrs();
        }
        BadgedImageView iconView = getIconView();
        if (iconView != null) {
            iconView.setIconImageResource(R.drawable.bubble_ic_overflow_button);
        }
        updateBtnTheme();
    }

    public final void updateFontSize() {
        BubbleExpandedView bubbleExpandedView = this.expandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.updateFontSize();
        }
        BubbleBarExpandedView bubbleBarExpandedView = this.bubbleBarExpandedView;
        if (bubbleBarExpandedView != null) {
            bubbleBarExpandedView.updateFontSize();
        }
    }

    public final void updateLocale() {
        BubbleExpandedView bubbleExpandedView = this.expandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.updateLocale();
        }
        BubbleBarExpandedView bubbleBarExpandedView = this.bubbleBarExpandedView;
        if (bubbleBarExpandedView != null) {
            bubbleBarExpandedView.updateLocale();
        }
    }

    public final void updateResources() {
        this.overflowIconInset = this.context.getResources().getDimensionPixelSize(R.dimen.bubble_overflow_icon_inset);
        BadgedImageView badgedImageView = this.overflowBtn;
        if (badgedImageView != null) {
            badgedImageView.setLayoutParams(new FrameLayout.LayoutParams(this.positioner.getBubbleSize(), this.positioner.getBubbleSize()));
        }
        BubbleExpandedView bubbleExpandedView = this.expandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.updateDimensions();
        }
    }

    public final void updateTheme() {
        BubbleExpandedView bubbleExpandedView = this.expandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.updateTheme();
        }
        BubbleBarExpandedView bubbleBarExpandedView = this.bubbleBarExpandedView;
        if (bubbleBarExpandedView != null) {
            bubbleBarExpandedView.updateTheme();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* renamed from: getAppBadge, reason: collision with other method in class */
    public Void m7165getAppBadge() {
        return null;
    }

    /* renamed from: getRawAppBadge, reason: collision with other method in class */
    public Void m7166getRawAppBadge() {
        return null;
    }
}
