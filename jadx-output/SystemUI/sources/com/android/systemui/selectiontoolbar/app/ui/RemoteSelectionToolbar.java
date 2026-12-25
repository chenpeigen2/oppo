package com.android.systemui.selectiontoolbar.app.ui;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.service.selectiontoolbar.SelectionToolbarRenderService;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.util.Size;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.selectiontoolbar.ShowInfo;
import android.view.selectiontoolbar.ToolbarMenuItem;
import android.view.selectiontoolbar.WidgetInfo;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.window.InputTransferToken;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.systemui.selectiontoolbar.app.ui.RemoteSelectionToolbar;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteSelectionToolbar {
    public static final Companion Companion = new Companion();
    private static final String TAG = "RemoteSelectionToolbar";
    public final Drawable arrow;
    private final SelectionToolbarRenderService.RemoteCallbackWrapper callbackWrapper;
    private final AnimationSet closeOverflowAnimation;
    private final ViewGroup contentContainer;
    private final FrameLayout contentHolder;
    private final Context context;
    private final AnimatorSet delayedHideAnimation;
    public final Interpolator fastOutLinearInInterpolator;
    public final Interpolator fastOutSlowInInterpolator;
    private final Handler handler;
    private final InputTransferToken hostInputToken;
    public final int hostUid;
    public final int iconTextSpacing;
    private final AnimatorSet immediateHideAnimation;
    private final ViewTreeObserver.OnComputeInternalInsetsListener insetsComputer;
    public boolean isOverflowOpen;
    public final int lineHeight;
    public final Interpolator linearOutSlowInInterpolator;
    private final LogAccelerateInterpolator logAccelerateInterpolator;
    private final ViewGroup mainPanel;
    private Size mainPanelSize;
    public final int marginHorizontal;
    public final int marginVertical;
    private final View.OnClickListener menuItemButtonOnClickListener;
    private List<ToolbarMenuItem> menuItems;
    private final AnimationSet openOverflowAnimation;
    public boolean openOverflowUpwards;
    public final Drawable overflow;
    private final Animation.AnimationListener overflowAnimationListener;
    private final ImageButton overflowButton;
    private final Size overflowButtonSize;
    private final OverflowPanel overflowPanel;
    private Size overflowPanelSize;
    private final OverflowPanelViewHelper overflowPanelViewHelper;
    public int popupHeight;
    public int popupWidth;
    private final Function0 preparePopupContentRTLHelper;
    private final Rect previousContentRect;
    private final Point relativeCoordsForToolbar;
    public int sequenceNumber;
    private final AnimatorSet showAnimation;
    public int state;
    private SurfaceControlViewHost surfaceControlViewHost;
    private SurfaceControlViewHost.SurfacePackage surfacePackage;
    private final Rect tempContentRect;
    private final Rect tempContentRectForRoot;
    private final int[] tempCoords;
    private final AnimatedVectorDrawable toArrow;
    private final AnimatedVectorDrawable toOverflow;
    public int transitionDurationScale;
    private final Rect viewPortOnScreen;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final AnimatorSet access$createExitAnimation(Companion companion, View view, int i, Animator.AnimatorListener animatorListener) {
            companion.getClass();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f).setDuration(100L));
            animatorSet.setStartDelay(i);
            animatorSet.addListener(animatorListener);
            return animatorSet;
        }

        public static final Size access$measure(Companion companion, View view) {
            companion.getClass();
            Preconditions.checkState(view.getParent() == null);
            view.measure(0, 0);
            return new Size(view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        public static final void access$setSize(Companion companion, View view, Size size) {
            companion.getClass();
            setSize(view, size.getWidth(), size.getHeight());
        }

        public static void setSize(View view, int i, int i2) {
            view.setMinimumWidth(i);
            view.setMinimumHeight(i2);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(0, 0);
            }
            view.setLayoutParams(layoutParams);
            view.getLayoutParams().width = i;
            view.getLayoutParams().height = i2;
        }

        public static void updateMenuItemButton(View view, ToolbarMenuItem toolbarMenuItem, int i, boolean z) {
            TextView textView = (TextView) view.findViewById(R.id.input_mode);
            textView.setEllipsize(null);
            if (TextUtils.isEmpty(toolbarMenuItem.title)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(toolbarMenuItem.title);
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.input_method_navigation_bar_view);
            if (toolbarMenuItem.icon == null || !z) {
                imageView.setVisibility(8);
                textView.setPaddingRelative(0, 0, 0, 0);
            } else {
                imageView.setVisibility(0);
                imageView.setImageDrawable(toolbarMenuItem.icon.loadDrawable(view.getContext()));
                textView.setPaddingRelative(i, 0, 0, 0);
            }
            CharSequence charSequence = toolbarMenuItem.contentDescription;
            if (TextUtils.isEmpty(charSequence)) {
                view.setContentDescription(toolbarMenuItem.title);
            } else {
                view.setContentDescription(charSequence);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LogAccelerateInterpolator implements Interpolator {
        public static final Companion Companion = new Companion();
        public static final float LOGS_SCALE = 1.0f / ((float) (1.0d - Math.pow(100.0d, -1.0d)));

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            Companion.getClass();
            return 1.0f - (((float) (1.0d - Math.pow(100.0d, -(1.0f - f)))) * LOGS_SCALE);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OverflowPanel extends ListView {
        private final RemoteSelectionToolbar mPopup;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OverflowPanel(RemoteSelectionToolbar remoteSelectionToolbar) {
            super(remoteSelectionToolbar.context);
            Objects.requireNonNull(remoteSelectionToolbar);
            this.mPopup = remoteSelectionToolbar;
            setScrollBarDefaultDelayBeforeFade(ViewConfiguration.getScrollDefaultDelay() * 3);
            setScrollIndicators(3);
        }

        @Override // android.view.View
        public final boolean awakenScrollBars() {
            return super.awakenScrollBars();
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            if (RemoteSelectionToolbar.access$isOverflowAnimating(RemoteSelectionToolbar.this)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
        public final void onMeasure(int i, int i2) {
            Size size = this.mPopup.overflowPanelSize;
            size.getClass();
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size.getHeight() - this.mPopup.overflowButtonSize.getHeight(), 1073741824));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OverflowPanelViewHelper {
        private final View mCalculator;
        public final Context mContext;
        public final int mIconTextSpacing;
        public final int mSidePadding;

        public OverflowPanelViewHelper(Context context, int i) {
            this.mIconTextSpacing = i;
            Objects.requireNonNull(context);
            this.mContext = context;
            this.mSidePadding = context.getResources().getDimensionPixelSize(R.dimen.indeterminate_progress_alpha_37);
            this.mCalculator = createMenuButton(null);
        }

        public final int calculateWidth(ToolbarMenuItem toolbarMenuItem) {
            Companion companion = RemoteSelectionToolbar.Companion;
            View view = this.mCalculator;
            boolean zShouldShowIcon = shouldShowIcon(toolbarMenuItem);
            companion.getClass();
            Companion.updateMenuItemButton(view, toolbarMenuItem, this.mIconTextSpacing, zShouldShowIcon);
            this.mCalculator.measure(0, 0);
            return this.mCalculator.getMeasuredWidth();
        }

        public final View createMenuButton(ToolbarMenuItem toolbarMenuItem) {
            Companion companion = RemoteSelectionToolbar.Companion;
            Context context = this.mContext;
            boolean zShouldShowIcon = shouldShowIcon(toolbarMenuItem);
            companion.getClass();
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.harmful_app_warning_dialog, (ViewGroup) null);
            if (toolbarMenuItem != null) {
                viewInflate.getClass();
                companion.getClass();
                Companion.updateMenuItemButton(viewInflate, toolbarMenuItem, this.mIconTextSpacing, zShouldShowIcon);
            }
            viewInflate.getClass();
            int i = this.mSidePadding;
            viewInflate.setPadding(i, 0, i, 0);
            return viewInflate;
        }

        public final View getView(ToolbarMenuItem toolbarMenuItem, int i, View view) {
            if (view != null) {
                Companion companion = RemoteSelectionToolbar.Companion;
                boolean zShouldShowIcon = shouldShowIcon(toolbarMenuItem);
                companion.getClass();
                Companion.updateMenuItemButton(view, toolbarMenuItem, this.mIconTextSpacing, zShouldShowIcon);
            } else {
                view = createMenuButton(toolbarMenuItem);
            }
            view.setMinimumWidth(i);
            return view;
        }

        public final boolean shouldShowIcon(ToolbarMenuItem toolbarMenuItem) {
            return toolbarMenuItem != null && toolbarMenuItem.groupId == 16908353;
        }
    }

    public static Unit $r8$lambda$bTYYy14T1HiABCqa2nzGVIbPwp4(RemoteSelectionToolbar remoteSelectionToolbar) {
        remoteSelectionToolbar.setPanelsStatesAtRestingPosition();
        remoteSelectionToolbar.contentContainer.setAlpha(1.0f);
        return Unit.INSTANCE;
    }

    public RemoteSelectionToolbar(int i, Context context, ShowInfo showInfo, SelectionToolbarRenderService.RemoteCallbackWrapper remoteCallbackWrapper, SelectionToolbarRenderService.TransferTouchListener transferTouchListener, SelectionToolbarRenderService.OnPasteActionCallback onPasteActionCallback) throws Resources.NotFoundException {
        this.hostUid = i;
        this.callbackWrapper = remoteCallbackWrapper;
        Companion companion = Companion;
        companion.getClass();
        final Context contextCreateConfigurationContext = new ContextThemeWrapper(context, showInfo.isLightTheme ? R.style.Theme.DeviceDefault.Light : R.style.Theme.DeviceDefault).createConfigurationContext(showInfo.configuration);
        this.context = contextCreateConfigurationContext;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("RemoteSelectionToolbar must be created on a looper thread");
            throw null;
        }
        this.handler = new Handler(looperMyLooper);
        this.hostInputToken = new InputTransferToken(showInfo.hostInputToken);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(contextCreateConfigurationContext).inflate(R.layout.grant_credentials_permission, (ViewGroup) null);
        viewGroup.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        viewGroup.setTag("floating_toolbar");
        viewGroup.setClipToOutline(true);
        RemoteSelectionToolbar$contentContainer$1$1 remoteSelectionToolbar$contentContainer$1$1 = new RemoteSelectionToolbar$contentContainer$1$1();
        remoteSelectionToolbar$contentContainer$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.addOnLayoutChangeListener(remoteSelectionToolbar$contentContainer$1$1);
        this.contentContainer = viewGroup;
        RemoteSelectionToolbar$insetsComputer$1 remoteSelectionToolbar$insetsComputer$1 = new RemoteSelectionToolbar$insetsComputer$1();
        remoteSelectionToolbar$insetsComputer$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.insetsComputer = remoteSelectionToolbar$insetsComputer$1;
        FrameLayout frameLayout = new FrameLayout(contextCreateConfigurationContext);
        frameLayout.addView(viewGroup);
        RemoteSelectionToolbar$contentHolder$1$1 remoteSelectionToolbar$contentHolder$1$1 = new RemoteSelectionToolbar$contentHolder$1$1();
        remoteSelectionToolbar$contentHolder$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        frameLayout.addOnAttachStateChangeListener(remoteSelectionToolbar$contentHolder$1$1);
        this.contentHolder = frameLayout;
        this.marginHorizontal = contextCreateConfigurationContext.getResources().getDimensionPixelSize(R.dimen.indeterminate_progress_alpha_27);
        this.marginVertical = contextCreateConfigurationContext.getResources().getDimensionPixelSize(R.dimen.indeterminate_progress_alpha_40);
        this.lineHeight = contextCreateConfigurationContext.getResources().getDimensionPixelSize(R.dimen.indeterminate_progress_alpha_26);
        int dimensionPixelSize = contextCreateConfigurationContext.getResources().getDimensionPixelSize(R.dimen.indeterminate_progress_alpha_28);
        this.iconTextSpacing = dimensionPixelSize;
        this.logAccelerateInterpolator = new LogAccelerateInterpolator();
        this.fastOutSlowInInterpolator = AnimationUtils.loadInterpolator(contextCreateConfigurationContext, R.interpolator.fast_out_slow_in);
        this.linearOutSlowInInterpolator = AnimationUtils.loadInterpolator(contextCreateConfigurationContext, R.interpolator.linear_out_slow_in);
        this.fastOutLinearInInterpolator = AnimationUtils.loadInterpolator(contextCreateConfigurationContext, R.interpolator.fast_out_linear_in);
        Drawable drawable = contextCreateConfigurationContext.getResources().getDrawable(R.drawable.ic_battery_80_24dp, contextCreateConfigurationContext.getTheme());
        drawable.setAutoMirrored(true);
        this.arrow = drawable;
        Drawable drawable2 = contextCreateConfigurationContext.getResources().getDrawable(R.drawable.ic_audio_vol_mute, contextCreateConfigurationContext.getTheme());
        drawable2.setAutoMirrored(true);
        this.overflow = drawable2;
        Drawable drawable3 = contextCreateConfigurationContext.getResources().getDrawable(R.drawable.ic_battery, contextCreateConfigurationContext.getTheme());
        drawable3.setAutoMirrored(true);
        this.toArrow = (AnimatedVectorDrawable) drawable3;
        Drawable drawable4 = contextCreateConfigurationContext.getResources().getDrawable(R.drawable.ic_bluetooth_transient_animation, contextCreateConfigurationContext.getTheme());
        drawable4.setAutoMirrored(true);
        this.toOverflow = (AnimatedVectorDrawable) drawable4;
        ImageButton imageButton = (ImageButton) LayoutInflater.from(contextCreateConfigurationContext).inflate(R.layout.icon_menu_item_layout, (ViewGroup) null);
        imageButton.setImageDrawable(drawable2);
        RemoteSelectionToolbar$createOverflowButton$1 remoteSelectionToolbar$createOverflowButton$1 = new RemoteSelectionToolbar$createOverflowButton$1(0);
        remoteSelectionToolbar$createOverflowButton$1.this$0 = this;
        remoteSelectionToolbar$createOverflowButton$1.$overflowButton = imageButton;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(remoteSelectionToolbar$createOverflowButton$1);
        this.overflowButton = imageButton;
        this.overflowButtonSize = Companion.access$measure(companion, imageButton);
        this.mainPanel = new LinearLayout(contextCreateConfigurationContext) { // from class: com.android.systemui.selectiontoolbar.app.ui.RemoteSelectionToolbar$createMainPanel$1
            @Override // android.view.ViewGroup
            public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                return RemoteSelectionToolbar.access$isOverflowAnimating(this.this$0);
            }

            @Override // android.widget.LinearLayout, android.view.View
            public final void onMeasure(int i2, int i3) {
                if (RemoteSelectionToolbar.access$isOverflowAnimating(this.this$0)) {
                    Size size = this.this$0.mainPanelSize;
                    size.getClass();
                    i2 = View.MeasureSpec.makeMeasureSpec(size.getWidth(), 1073741824);
                }
                super.onMeasure(i2, i3);
            }
        };
        this.overflowPanelViewHelper = new OverflowPanelViewHelper(contextCreateConfigurationContext, dimensionPixelSize);
        OverflowPanel overflowPanel = new OverflowPanel(this);
        overflowPanel.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        overflowPanel.setDivider(null);
        overflowPanel.setDividerHeight(0);
        overflowPanel.setAdapter((ListAdapter) new ArrayAdapter(contextCreateConfigurationContext) { // from class: com.android.systemui.selectiontoolbar.app.ui.RemoteSelectionToolbar$createOverflowPanel$adapter$1
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public final View getView(int i2, View view, ViewGroup viewGroup2) {
                RemoteSelectionToolbar.OverflowPanelViewHelper overflowPanelViewHelper = this.this$0.overflowPanelViewHelper;
                Object item = getItem(i2);
                item.getClass();
                Size size = this.this$0.overflowPanelSize;
                size.getClass();
                return overflowPanelViewHelper.getView((ToolbarMenuItem) item, size.getWidth(), view);
            }
        });
        RemoteSelectionToolbar$createOverflowPanel$1 remoteSelectionToolbar$createOverflowPanel$1 = new RemoteSelectionToolbar$createOverflowPanel$1();
        remoteSelectionToolbar$createOverflowPanel$1.$overflowPanel = overflowPanel;
        remoteSelectionToolbar$createOverflowPanel$1.this$0 = this;
        VarHandle.storeStoreFence();
        overflowPanel.setOnItemClickListener(remoteSelectionToolbar$createOverflowPanel$1);
        this.overflowPanel = overflowPanel;
        RemoteSelectionToolbar$createOverflowAnimationListener$1 remoteSelectionToolbar$createOverflowAnimationListener$1 = new RemoteSelectionToolbar$createOverflowAnimationListener$1();
        remoteSelectionToolbar$createOverflowAnimationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.overflowAnimationListener = remoteSelectionToolbar$createOverflowAnimationListener$1;
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setAnimationListener(remoteSelectionToolbar$createOverflowAnimationListener$1);
        this.openOverflowAnimation = animationSet;
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.setAnimationListener(remoteSelectionToolbar$createOverflowAnimationListener$1);
        this.closeOverflowAnimation = animationSet2;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(150L));
        this.showAnimation = animatorSet;
        this.delayedHideAnimation = Companion.access$createExitAnimation(companion, viewGroup, 150, new AnimatorListenerAdapter() { // from class: com.android.systemui.selectiontoolbar.app.ui.RemoteSelectionToolbar$delayedHideAnimation$1
            public boolean mCanceled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mCanceled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (this.mCanceled) {
                    this.mCanceled = false;
                } else {
                    RemoteSelectionToolbar.access$releaseSurfaceControlViewHost(this.this$0);
                    this.this$0.callbackWrapper.onInvisible();
                }
            }
        });
        this.immediateHideAnimation = Companion.access$createExitAnimation(companion, viewGroup, 0, new AnimatorListenerAdapter() { // from class: com.android.systemui.selectiontoolbar.app.ui.RemoteSelectionToolbar$immediateHideAnimation$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                RemoteSelectionToolbar.access$releaseSurfaceControlViewHost(this.this$0);
                this.this$0.callbackWrapper.onInvisible();
            }
        });
        RemoteSelectionToolbar$createOverflowButton$1 remoteSelectionToolbar$createOverflowButton$12 = new RemoteSelectionToolbar$createOverflowButton$1(1);
        remoteSelectionToolbar$createOverflowButton$12.this$0 = this;
        remoteSelectionToolbar$createOverflowButton$12.$overflowButton = onPasteActionCallback;
        VarHandle.storeStoreFence();
        this.menuItemButtonOnClickListener = remoteSelectionToolbar$createOverflowButton$12;
        this.viewPortOnScreen = new Rect();
        this.relativeCoordsForToolbar = new Point();
        RemoteSelectionToolbar$$ExternalSyntheticLambda0 remoteSelectionToolbar$$ExternalSyntheticLambda0 = new RemoteSelectionToolbar$$ExternalSyntheticLambda0();
        remoteSelectionToolbar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.preparePopupContentRTLHelper = remoteSelectionToolbar$$ExternalSyntheticLambda0;
        this.state = 3;
        this.previousContentRect = new Rect();
        this.tempContentRect = new Rect();
        this.tempContentRectForRoot = new Rect();
        this.tempCoords = new int[2];
    }

    public static final void access$closeOverflow(RemoteSelectionToolbar remoteSelectionToolbar) {
        Size size = remoteSelectionToolbar.mainPanelSize;
        size.getClass();
        int width = size.getWidth();
        int width2 = remoteSelectionToolbar.contentContainer.getWidth();
        float x = remoteSelectionToolbar.contentContainer.getX();
        RemoteSelectionToolbar$openOverflow$widthAnimation$1 remoteSelectionToolbar$openOverflow$widthAnimation$1 = new RemoteSelectionToolbar$openOverflow$widthAnimation$1(width, width2, remoteSelectionToolbar, x, x + remoteSelectionToolbar.contentContainer.getWidth(), 1);
        Size size2 = remoteSelectionToolbar.mainPanelSize;
        size2.getClass();
        RemoteSelectionToolbar$openOverflow$heightAnimation$1 remoteSelectionToolbar$openOverflow$heightAnimation$1 = new RemoteSelectionToolbar$openOverflow$heightAnimation$1(size2.getHeight(), remoteSelectionToolbar.contentContainer.getHeight(), remoteSelectionToolbar, remoteSelectionToolbar.contentContainer.getY() + remoteSelectionToolbar.contentContainer.getHeight(), 1);
        float x2 = remoteSelectionToolbar.overflowButton.getX();
        boolean zIsInRtlMode = remoteSelectionToolbar.isInRtlMode();
        ImageButton imageButton = remoteSelectionToolbar.overflowButton;
        RemoteSelectionToolbar$openOverflow$overflowButtonAnimation$1 remoteSelectionToolbar$openOverflow$overflowButtonAnimation$1 = new RemoteSelectionToolbar$openOverflow$overflowButtonAnimation$1(x2, zIsInRtlMode ? (x2 - width2) + imageButton.getWidth() : (width2 + x2) - imageButton.getWidth(), remoteSelectionToolbar, width2, 1);
        remoteSelectionToolbar$openOverflow$widthAnimation$1.setInterpolator(remoteSelectionToolbar.fastOutSlowInInterpolator);
        remoteSelectionToolbar$openOverflow$widthAnimation$1.setDuration(remoteSelectionToolbar.getAnimationDuration());
        remoteSelectionToolbar$openOverflow$heightAnimation$1.setInterpolator(remoteSelectionToolbar.logAccelerateInterpolator);
        remoteSelectionToolbar$openOverflow$heightAnimation$1.setDuration(remoteSelectionToolbar.getAnimationDuration());
        remoteSelectionToolbar$openOverflow$overflowButtonAnimation$1.setInterpolator(remoteSelectionToolbar.fastOutSlowInInterpolator);
        remoteSelectionToolbar$openOverflow$overflowButtonAnimation$1.setDuration(remoteSelectionToolbar.getAnimationDuration());
        remoteSelectionToolbar.closeOverflowAnimation.getAnimations().clear();
        remoteSelectionToolbar.closeOverflowAnimation.addAnimation(remoteSelectionToolbar$openOverflow$widthAnimation$1);
        remoteSelectionToolbar.closeOverflowAnimation.addAnimation(remoteSelectionToolbar$openOverflow$heightAnimation$1);
        remoteSelectionToolbar.closeOverflowAnimation.addAnimation(remoteSelectionToolbar$openOverflow$overflowButtonAnimation$1);
        remoteSelectionToolbar.contentContainer.startAnimation(remoteSelectionToolbar.closeOverflowAnimation);
        remoteSelectionToolbar.isOverflowOpen = false;
        remoteSelectionToolbar.mainPanel.animate().alpha(1.0f).withLayer().setInterpolator(remoteSelectionToolbar.fastOutLinearInInterpolator).setDuration(100L).start();
        remoteSelectionToolbar.overflowPanel.animate().alpha(0.0f).withLayer().setInterpolator(remoteSelectionToolbar.linearOutSlowInInterpolator).setDuration(150L).start();
    }

    public static final boolean access$isOverflowAnimating(RemoteSelectionToolbar remoteSelectionToolbar) {
        return (remoteSelectionToolbar.openOverflowAnimation.hasStarted() && !remoteSelectionToolbar.openOverflowAnimation.hasEnded()) || (remoteSelectionToolbar.closeOverflowAnimation.hasStarted() && !remoteSelectionToolbar.closeOverflowAnimation.hasEnded());
    }

    public static final void access$openOverflow(RemoteSelectionToolbar remoteSelectionToolbar) {
        Size size = remoteSelectionToolbar.overflowPanelSize;
        size.getClass();
        int width = size.getWidth();
        Size size2 = remoteSelectionToolbar.overflowPanelSize;
        size2.getClass();
        int height = size2.getHeight();
        int width2 = remoteSelectionToolbar.contentContainer.getWidth();
        int height2 = remoteSelectionToolbar.contentContainer.getHeight();
        float y = remoteSelectionToolbar.contentContainer.getY();
        float x = remoteSelectionToolbar.contentContainer.getX();
        RemoteSelectionToolbar$openOverflow$widthAnimation$1 remoteSelectionToolbar$openOverflow$widthAnimation$1 = new RemoteSelectionToolbar$openOverflow$widthAnimation$1(width, width2, remoteSelectionToolbar, x, x + remoteSelectionToolbar.contentContainer.getWidth(), 0);
        RemoteSelectionToolbar$openOverflow$heightAnimation$1 remoteSelectionToolbar$openOverflow$heightAnimation$1 = new RemoteSelectionToolbar$openOverflow$heightAnimation$1(height, height2, remoteSelectionToolbar, y, 0);
        float x2 = remoteSelectionToolbar.overflowButton.getX();
        boolean zIsInRtlMode = remoteSelectionToolbar.isInRtlMode();
        ImageButton imageButton = remoteSelectionToolbar.overflowButton;
        RemoteSelectionToolbar$openOverflow$overflowButtonAnimation$1 remoteSelectionToolbar$openOverflow$overflowButtonAnimation$1 = new RemoteSelectionToolbar$openOverflow$overflowButtonAnimation$1(x2, zIsInRtlMode ? (width + x2) - imageButton.getWidth() : (x2 - width) + imageButton.getWidth(), remoteSelectionToolbar, width2, 0);
        remoteSelectionToolbar$openOverflow$widthAnimation$1.setInterpolator(remoteSelectionToolbar.logAccelerateInterpolator);
        remoteSelectionToolbar$openOverflow$widthAnimation$1.setDuration(remoteSelectionToolbar.getAnimationDuration());
        remoteSelectionToolbar$openOverflow$heightAnimation$1.setInterpolator(remoteSelectionToolbar.fastOutSlowInInterpolator);
        remoteSelectionToolbar$openOverflow$heightAnimation$1.setDuration(remoteSelectionToolbar.getAnimationDuration());
        remoteSelectionToolbar$openOverflow$overflowButtonAnimation$1.setInterpolator(remoteSelectionToolbar.fastOutSlowInInterpolator);
        remoteSelectionToolbar$openOverflow$overflowButtonAnimation$1.setDuration(remoteSelectionToolbar.getAnimationDuration());
        remoteSelectionToolbar.openOverflowAnimation.getAnimations().clear();
        remoteSelectionToolbar.openOverflowAnimation.addAnimation(remoteSelectionToolbar$openOverflow$widthAnimation$1);
        remoteSelectionToolbar.openOverflowAnimation.addAnimation(remoteSelectionToolbar$openOverflow$heightAnimation$1);
        remoteSelectionToolbar.openOverflowAnimation.addAnimation(remoteSelectionToolbar$openOverflow$overflowButtonAnimation$1);
        remoteSelectionToolbar.contentContainer.startAnimation(remoteSelectionToolbar.openOverflowAnimation);
        remoteSelectionToolbar.isOverflowOpen = true;
        remoteSelectionToolbar.mainPanel.animate().alpha(0.0f).withLayer().setInterpolator(remoteSelectionToolbar.linearOutSlowInInterpolator).setDuration(250L).start();
        remoteSelectionToolbar.overflowPanel.setAlpha(1.0f);
    }

    public static final void access$positionContentYCoordinatesIfOpeningOverflowUpwards(RemoteSelectionToolbar remoteSelectionToolbar) {
        if (remoteSelectionToolbar.openOverflowUpwards) {
            ViewGroup viewGroup = remoteSelectionToolbar.mainPanel;
            int height = remoteSelectionToolbar.contentContainer.getHeight();
            remoteSelectionToolbar.mainPanelSize.getClass();
            viewGroup.setY(height - r2.getHeight());
            remoteSelectionToolbar.overflowButton.setY(remoteSelectionToolbar.contentContainer.getHeight() - remoteSelectionToolbar.overflowButton.getHeight());
            OverflowPanel overflowPanel = remoteSelectionToolbar.overflowPanel;
            int height2 = remoteSelectionToolbar.contentContainer.getHeight();
            remoteSelectionToolbar.overflowPanelSize.getClass();
            overflowPanel.setY(height2 - r3.getHeight());
        }
    }

    public static final void access$releaseSurfaceControlViewHost(RemoteSelectionToolbar remoteSelectionToolbar) {
        remoteSelectionToolbar.contentContainer.removeAllViews();
        SurfaceControlViewHost surfaceControlViewHost = remoteSelectionToolbar.surfaceControlViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        remoteSelectionToolbar.surfaceControlViewHost = null;
        remoteSelectionToolbar.surfacePackage = null;
    }

    public static final void access$updateFloatingToolbarRootContentRect(RemoteSelectionToolbar remoteSelectionToolbar) {
        if (remoteSelectionToolbar.surfaceControlViewHost == null) {
            return;
        }
        remoteSelectionToolbar.contentContainer.getLocationOnScreen(remoteSelectionToolbar.tempCoords);
        int[] iArr = remoteSelectionToolbar.tempCoords;
        int i = iArr[0];
        int i2 = iArr[1];
        remoteSelectionToolbar.tempContentRectForRoot.set(i, i2, remoteSelectionToolbar.contentContainer.getWidth() + i, remoteSelectionToolbar.contentContainer.getHeight() + i2);
    }

    private final int getAnimationDuration() {
        int i = this.transitionDurationScale;
        if (i < 150) {
            return 200;
        }
        if (i > 300) {
            return 300;
        }
        return (int) (ValueAnimator.getDurationScale() * 250.0f);
    }

    private final int getOverflowWidth() {
        int count = this.overflowPanel.getAdapter().getCount();
        int iMax = 0;
        for (int i = 0; i < count; i++) {
            iMax = Math.max(this.overflowPanelViewHelper.calculateWidth((ToolbarMenuItem) this.overflowPanel.getAdapter().getItem(i)), iMax);
        }
        return iMax;
    }

    private final SurfaceControlViewHost.SurfacePackage getSurfacePackage() {
        if (this.surfaceControlViewHost == null) {
            if (this.handler.getLooper().getThread() != Thread.currentThread()) {
                JobSupport$$ExternalSyntheticBUOutline0.m("UI operations must be called on the same thread as the constructor.thisThread = ", Thread.currentThread(), " handlerThread = ", this.handler.getLooper().getThread());
                return null;
            }
            Context context = this.context;
            SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(context, context.getDisplay(), this.hostInputToken, TAG);
            this.surfaceControlViewHost = surfaceControlViewHost;
            surfaceControlViewHost.setView(this.contentHolder, this.popupWidth, this.popupHeight);
        }
        if (this.surfacePackage == null) {
            SurfaceControlViewHost surfaceControlViewHost2 = this.surfaceControlViewHost;
            surfaceControlViewHost2.getClass();
            this.surfacePackage = surfaceControlViewHost2.getSurfacePackage();
        }
        SurfaceControlViewHost.SurfacePackage surfacePackage = this.surfacePackage;
        surfacePackage.getClass();
        return surfacePackage;
    }

    public final int calculateOverflowHeight(int i) {
        int iMin = Math.min(4, Math.min(Math.max(2, i), this.overflowPanel.getCount()));
        int count = this.overflowPanel.getCount();
        int i2 = this.lineHeight;
        return this.overflowButtonSize.getHeight() + (iMin * i2) + (iMin < count ? (int) (i2 * 0.5f) : 0);
    }

    public final void cancelOverflowAnimations() {
        this.contentContainer.clearAnimation();
        this.mainPanel.animate().cancel();
        this.overflowPanel.animate().cancel();
        this.toArrow.stop();
        this.toOverflow.stop();
    }

    public final WidgetInfo createWidgetInfo() {
        int width;
        int height;
        Rect rect = this.tempContentRect;
        Point point = this.relativeCoordsForToolbar;
        int i = point.x;
        int i2 = point.y;
        rect.set(i, i2, this.popupWidth + i, this.popupHeight + i2);
        WidgetInfo widgetInfo = new WidgetInfo();
        widgetInfo.sequenceNumber = this.sequenceNumber;
        widgetInfo.contentRect = this.tempContentRect;
        if (this.isOverflowOpen) {
            Size size = this.overflowPanelSize;
            size.getClass();
            width = size.getWidth();
            Size size2 = this.overflowPanelSize;
            size2.getClass();
            height = size2.getHeight();
        } else {
            Size size3 = this.mainPanelSize;
            size3.getClass();
            width = size3.getWidth();
            Size size4 = this.mainPanelSize;
            size4.getClass();
            height = size4.getHeight();
        }
        widgetInfo.touchableRegion = new Region(this.relativeCoordsForToolbar.x + ((int) this.contentContainer.getX()), this.relativeCoordsForToolbar.y + ((int) this.contentContainer.getY()), this.relativeCoordsForToolbar.x + ((int) this.contentContainer.getX()) + width, this.relativeCoordsForToolbar.y + ((int) this.contentContainer.getY()) + height);
        widgetInfo.surfacePackage = getSurfacePackage();
        return widgetInfo;
    }

    public final void dismiss(int i) {
        String str = "dismiss for uid: " + i;
        Companion.getClass();
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, str);
        }
        if (this.state == 3) {
            return;
        }
        if (!this.immediateHideAnimation.isStarted()) {
            this.delayedHideAnimation.start();
        }
        this.state = 3;
    }

    public final void dump(String str, PrintWriter printWriter) {
        printWriter.print(str);
        printWriter.print("state: ");
        int i = this.state;
        printWriter.println(i != 1 ? i != 2 ? i != 3 ? "UNKNOWN" : "DISMISSED" : "HIDDEN" : "SHOWN");
        printWriter.print(str);
        printWriter.print("popup width: ");
        printWriter.println(this.popupWidth);
        printWriter.print(str);
        printWriter.print("popup height: ");
        printWriter.println(this.popupHeight);
        printWriter.print(str);
        printWriter.print("relative coords: ");
        printWriter.println(this.relativeCoordsForToolbar);
        printWriter.print(str);
        printWriter.print("main panel size: ");
        printWriter.println(this.mainPanelSize);
        boolean zHasOverflow = hasOverflow();
        printWriter.print(str);
        printWriter.print("has overflow: ");
        printWriter.println(zHasOverflow);
        if (zHasOverflow) {
            printWriter.print(str);
            printWriter.print("overflow open: ");
            printWriter.println(this.isOverflowOpen);
            printWriter.print(str);
            printWriter.print("overflow size: ");
            printWriter.println(this.overflowPanelSize);
        }
        List<ToolbarMenuItem> list = this.menuItems;
        if (list != null) {
            int size = list.size();
            printWriter.print(str);
            printWriter.print("number menu items: ");
            printWriter.println(size);
            for (int i2 = 0; i2 < size; i2++) {
                printWriter.print(str);
                printWriter.print("#");
                printWriter.println(i2);
                printWriter.print(str + "  ");
                List<ToolbarMenuItem> list2 = this.menuItems;
                list2.getClass();
                printWriter.println(list2.get(i2));
            }
        }
    }

    public final boolean hasOverflow() {
        return this.overflowPanelSize != null;
    }

    public final void hide(int i) {
        String str = "hide for uid: " + i;
        Companion.getClass();
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, str);
        }
        if (this.state == 1) {
            this.delayedHideAnimation.cancel();
            this.immediateHideAnimation.start();
            this.state = 2;
        }
    }

    public final boolean isInRtlMode() {
        return this.context.getApplicationInfo().hasRtlSupport() && ListPopupWindow$$ExternalSyntheticOutline0.m(this.context) == 1;
    }

    public final void preparePopupContent() {
        this.contentContainer.removeAllViews();
        if (hasOverflow()) {
            this.contentContainer.addView(this.overflowPanel);
        }
        this.contentContainer.addView(this.mainPanel);
        if (hasOverflow()) {
            this.contentContainer.addView(this.overflowButton);
        }
        setPanelsStatesAtRestingPosition();
        if (isInRtlMode()) {
            this.contentContainer.setAlpha(0.0f);
            ViewGroup viewGroup = this.contentContainer;
            Function0 function0 = this.preparePopupContentRTLHelper;
            RemoteSelectionToolbar$sam$java_lang_Runnable$0 remoteSelectionToolbar$sam$java_lang_Runnable$0 = new RemoteSelectionToolbar$sam$java_lang_Runnable$0(0);
            remoteSelectionToolbar$sam$java_lang_Runnable$0.function = function0;
            VarHandle.storeStoreFence();
            viewGroup.post(remoteSelectionToolbar$sam$java_lang_Runnable$0);
        }
    }

    public final void setPanelsStatesAtRestingPosition() {
        this.overflowButton.setEnabled(true);
        this.overflowPanel.awakenScrollBars();
        boolean z = this.isOverflowOpen;
        int i = this.marginVertical;
        int i2 = this.marginHorizontal;
        if (z) {
            Size size = this.overflowPanelSize;
            Companion companion = Companion;
            ViewGroup viewGroup = this.contentContainer;
            size.getClass();
            Companion.access$setSize(companion, viewGroup, size);
            this.mainPanel.setAlpha(0.0f);
            this.mainPanel.setVisibility(4);
            this.overflowPanel.setAlpha(1.0f);
            this.overflowPanel.setVisibility(0);
            this.overflowButton.setImageDrawable(this.arrow);
            this.overflowButton.setContentDescription(this.context.getString(R.string.issued_by));
            boolean zIsInRtlMode = isInRtlMode();
            ViewGroup viewGroup2 = this.contentContainer;
            if (zIsInRtlMode) {
                viewGroup2.setX(i2);
                this.mainPanel.setX(0.0f);
                this.overflowButton.setX(size.getWidth() - this.overflowButtonSize.getWidth());
                this.overflowPanel.setX(0.0f);
            } else {
                viewGroup2.setX((this.popupWidth - size.getWidth()) - i2);
                this.mainPanel.setX(-this.contentContainer.getX());
                this.overflowButton.setX(0.0f);
                this.overflowPanel.setX(0.0f);
            }
            boolean z2 = this.openOverflowUpwards;
            ViewGroup viewGroup3 = this.contentContainer;
            if (z2) {
                viewGroup3.setY(i);
                this.mainPanel.setY(size.getHeight() - this.contentContainer.getHeight());
                this.overflowButton.setY(size.getHeight() - this.overflowButtonSize.getHeight());
                this.overflowPanel.setY(0.0f);
                return;
            }
            viewGroup3.setY(i);
            this.mainPanel.setY(0.0f);
            this.overflowButton.setY(0.0f);
            this.overflowPanel.setY(this.overflowButtonSize.getHeight());
            return;
        }
        Size size2 = this.mainPanelSize;
        Companion companion2 = Companion;
        ViewGroup viewGroup4 = this.contentContainer;
        size2.getClass();
        Companion.access$setSize(companion2, viewGroup4, size2);
        this.mainPanel.setAlpha(1.0f);
        this.mainPanel.setVisibility(0);
        this.overflowPanel.setAlpha(0.0f);
        this.overflowPanel.setVisibility(4);
        this.overflowButton.setImageDrawable(this.overflow);
        this.overflowButton.setContentDescription(this.context.getString(R.string.issued_on));
        if (!hasOverflow()) {
            this.contentContainer.setX(i2);
            this.contentContainer.setY(i);
            this.mainPanel.setX(0.0f);
            this.mainPanel.setY(0.0f);
            return;
        }
        boolean zIsInRtlMode2 = isInRtlMode();
        ViewGroup viewGroup5 = this.contentContainer;
        if (zIsInRtlMode2) {
            viewGroup5.setX(i2);
            this.mainPanel.setX(0.0f);
            this.overflowButton.setX(0.0f);
            this.overflowPanel.setX(0.0f);
        } else {
            viewGroup5.setX((this.popupWidth - size2.getWidth()) - i2);
            this.mainPanel.setX(0.0f);
            this.overflowButton.setX(size2.getWidth() - this.overflowButtonSize.getWidth());
            OverflowPanel overflowPanel = this.overflowPanel;
            int width = size2.getWidth();
            this.overflowPanelSize.getClass();
            overflowPanel.setX(width - r3.getWidth());
        }
        boolean z3 = this.openOverflowUpwards;
        ViewGroup viewGroup6 = this.contentContainer;
        if (!z3) {
            viewGroup6.setY(i);
            this.mainPanel.setY(0.0f);
            this.overflowButton.setY(0.0f);
            this.overflowPanel.setY(this.overflowButtonSize.getHeight());
            return;
        }
        this.overflowPanelSize.getClass();
        viewGroup6.setY((r1.getHeight() + i) - size2.getHeight());
        this.mainPanel.setY(0.0f);
        this.overflowButton.setY(0.0f);
        OverflowPanel overflowPanel2 = this.overflowPanel;
        int height = size2.getHeight();
        this.overflowPanelSize.getClass();
        overflowPanel2.setY(height - r9.getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void show(ShowInfo showInfo) throws Resources.NotFoundException {
        int iCoerceIn;
        int iMax;
        int i;
        int i2;
        int i3;
        int i4;
        double d;
        ToolbarMenuItem toolbarMenuItem;
        String str = "show() for " + showInfo;
        Companion.getClass();
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, str);
        }
        this.sequenceNumber = showInfo.sequenceNumber;
        Context context = this.context;
        List list = showInfo.menuItems;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            ToolbarMenuItem toolbarMenuItem2 = (ToolbarMenuItem) list.get(i5);
            int i6 = toolbarMenuItem2.itemId;
            if (i6 == 16908322) {
                toolbarMenuItem = new ToolbarMenuItem();
                toolbarMenuItem.groupId = toolbarMenuItem2.groupId;
                toolbarMenuItem.priority = toolbarMenuItem2.priority;
                toolbarMenuItem.itemIndex = toolbarMenuItem2.itemIndex;
                toolbarMenuItem.itemId = R.id.paste;
                toolbarMenuItem.title = context.getString(R.string.paste);
                toolbarMenuItem.contentDescription = context.getString(R.string.paste);
            } else if (i6 != 16908337) {
                arrayList.add(toolbarMenuItem2);
            } else {
                toolbarMenuItem = new ToolbarMenuItem();
                toolbarMenuItem.groupId = toolbarMenuItem2.groupId;
                toolbarMenuItem.priority = toolbarMenuItem2.priority;
                toolbarMenuItem.itemIndex = toolbarMenuItem2.itemIndex;
                toolbarMenuItem.itemId = R.id.pasteAsPlainText;
                toolbarMenuItem.title = context.getString(R.string.paste_as_plain_text);
                toolbarMenuItem.contentDescription = context.getString(R.string.paste_as_plain_text);
            }
            toolbarMenuItem2 = toolbarMenuItem;
            arrayList.add(toolbarMenuItem2);
        }
        this.menuItems = arrayList;
        this.viewPortOnScreen.set(showInfo.viewPortOnScreen);
        int i7 = 2;
        int i8 = 1;
        if (showInfo.layoutRequired) {
            List<ToolbarMenuItem> list2 = this.menuItems;
            list2.getClass();
            int dimensionPixelSize = showInfo.suggestedWidth;
            cancelOverflowAnimations();
            this.isOverflowOpen = false;
            this.mainPanelSize = null;
            this.mainPanel.removeAllViews();
            this.overflowPanelSize = null;
            ArrayAdapter arrayAdapter = (ArrayAdapter) this.overflowPanel.getAdapter();
            arrayAdapter.clear();
            this.overflowPanel.setAdapter((ListAdapter) arrayAdapter);
            this.contentContainer.removeAllViews();
            int iWidth = this.viewPortOnScreen.width() - (this.context.getResources().getDimensionPixelSize(R.dimen.indeterminate_progress_alpha_27) * 2);
            if (dimensionPixelSize <= 0) {
                dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.indeterminate_progress_alpha_38);
            }
            int iMin = Math.min(dimensionPixelSize, iWidth);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator<ToolbarMenuItem> it = list2.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                i4 = R.id.textAssist;
                if (!zHasNext) {
                    break;
                }
                ToolbarMenuItem next = it.next();
                if (next.itemId == 16908353 || next.priority != 2) {
                    arrayList2.add(next);
                } else {
                    arrayList3.add(next);
                }
            }
            arrayList2.addAll(arrayList3);
            this.mainPanel.removeAllViews();
            this.mainPanel.setPaddingRelative(0, 0, 0, 0);
            boolean z = true;
            int i9 = iMin;
            while (!arrayList2.isEmpty()) {
                ToolbarMenuItem toolbarMenuItem3 = (ToolbarMenuItem) arrayList2.get(0);
                if (!z && toolbarMenuItem3.priority == i7) {
                    break;
                }
                boolean z2 = (z && toolbarMenuItem3.itemId == i4) ? i8 : 0;
                Companion companion = Companion;
                Context context2 = this.context;
                companion.getClass();
                View viewInflate = LayoutInflater.from(context2).inflate(R.layout.harmful_app_warning_dialog, (ViewGroup) null);
                if (toolbarMenuItem3 != null) {
                    viewInflate.getClass();
                    companion.getClass();
                    Companion.updateMenuItemButton(viewInflate, toolbarMenuItem3, this.iconTextSpacing, z2);
                }
                viewInflate.getClass();
                if (z2 == 0 && (viewInflate instanceof LinearLayout)) {
                    ((LinearLayout) viewInflate).setGravity(17);
                }
                if (z) {
                    d = 1.5d;
                    viewInflate.setPaddingRelative((int) (viewInflate.getPaddingStart() * 1.5d), viewInflate.getPaddingTop(), viewInflate.getPaddingEnd(), viewInflate.getPaddingBottom());
                } else {
                    d = 1.5d;
                }
                int i10 = arrayList2.size() == i8 ? i8 : 0;
                if (i10 != 0) {
                    viewInflate.setPaddingRelative(viewInflate.getPaddingStart(), viewInflate.getPaddingTop(), (int) (viewInflate.getPaddingEnd() * d), viewInflate.getPaddingBottom());
                }
                viewInflate.measure(0, 0);
                int iMin2 = Math.min(viewInflate.getMeasuredWidth(), iMin);
                boolean z3 = iMin2 <= i9 - this.overflowButtonSize.getWidth();
                boolean z4 = i10 != 0 && iMin2 <= i9;
                if (!z3 && !z4) {
                    break;
                }
                viewInflate.setTag(toolbarMenuItem3);
                viewInflate.setOnClickListener(this.menuItemButtonOnClickListener);
                viewInflate.setTooltipText(toolbarMenuItem3.tooltipText);
                this.mainPanel.addView(viewInflate);
                ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                layoutParams.width = iMin2;
                viewInflate.setLayoutParams(layoutParams);
                i9 -= iMin2;
                z = false;
                i7 = 2;
                i8 = 1;
                i4 = R.id.textAssist;
            }
            if (!arrayList2.isEmpty()) {
                this.mainPanel.setPaddingRelative(0, 0, this.overflowButtonSize.getWidth(), 0);
            }
            this.mainPanelSize = Companion.access$measure(Companion, this.mainPanel);
            if (!arrayList2.isEmpty()) {
                ArrayAdapter arrayAdapter2 = (ArrayAdapter) this.overflowPanel.getAdapter();
                arrayAdapter2.clear();
                int size2 = arrayList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    arrayAdapter2.add(arrayList2.get(i11));
                }
                this.overflowPanel.setAdapter((ListAdapter) arrayAdapter2);
                boolean z5 = this.openOverflowUpwards;
                OverflowPanel overflowPanel = this.overflowPanel;
                if (z5) {
                    overflowPanel.setY(0.0f);
                } else {
                    overflowPanel.setY(this.overflowButtonSize.getHeight());
                }
                Size size3 = new Size(Math.max(getOverflowWidth(), this.overflowButtonSize.getWidth()), calculateOverflowHeight(4));
                this.overflowPanelSize = size3;
                Companion.access$setSize(Companion, this.overflowPanel, size3);
            }
            updatePopupSize();
        }
        if (this.state == 2) {
            this.delayedHideAnimation.cancel();
            this.immediateHideAnimation.cancel();
        }
        cancelOverflowAnimations();
        Rect rect = showInfo.contentRect;
        if (this.popupWidth > this.viewPortOnScreen.width()) {
            iCoerceIn = this.viewPortOnScreen.left;
        } else {
            int iCenterX = rect.centerX();
            int i12 = this.popupWidth;
            Rect rect2 = this.viewPortOnScreen;
            iCoerceIn = RangesKt___RangesKt.coerceIn(iCenterX - (i12 / 2), rect2.left, rect2.right - i12);
        }
        int i13 = rect.top;
        Rect rect3 = this.viewPortOnScreen;
        int i14 = i13 - rect3.top;
        int i15 = rect3.bottom - rect.bottom;
        int i16 = this.marginVertical;
        int i17 = i16 * 2;
        int i18 = this.lineHeight;
        int i19 = i18 + i17;
        if (hasOverflow()) {
            int iCalculateOverflowHeight = calculateOverflowHeight(2) + i17;
            Rect rect4 = this.viewPortOnScreen;
            int i20 = (rect4.bottom - rect.top) + i19;
            int i21 = (rect.bottom - rect4.top) + i19;
            if (i14 >= iCalculateOverflowHeight) {
                updateOverflowHeight(i14 - i17);
                this.openOverflowUpwards = true;
                i2 = rect.top;
                i3 = this.popupHeight;
            } else if (i14 >= i19 && i20 >= iCalculateOverflowHeight) {
                updateOverflowHeight(i20 - i17);
                this.openOverflowUpwards = false;
                i = rect.top;
                iMax = i - i19;
            } else if (i15 >= iCalculateOverflowHeight) {
                updateOverflowHeight(i15 - i17);
                this.openOverflowUpwards = false;
                iMax = rect.bottom;
            } else if (i15 < i19 || rect4.height() < iCalculateOverflowHeight) {
                updateOverflowHeight(this.viewPortOnScreen.height() - i17);
                this.openOverflowUpwards = false;
                iMax = this.viewPortOnScreen.top;
            } else {
                updateOverflowHeight(i21 - i17);
                this.openOverflowUpwards = true;
                i2 = rect.bottom + i19;
                i3 = this.popupHeight;
            }
            iMax = i2 - i3;
        } else if (i14 >= i19) {
            i = rect.top;
            iMax = i - i19;
        } else {
            iMax = i15 >= i19 ? rect.bottom : i15 >= i18 ? rect.bottom - i16 : Math.max(this.viewPortOnScreen.top, rect.top - i19);
        }
        this.relativeCoordsForToolbar.set(iCoerceIn, iMax);
        preparePopupContent();
        if (this.state == 1) {
            this.callbackWrapper.onWidgetUpdated(createWidgetInfo());
        } else {
            this.showAnimation.start();
            this.callbackWrapper.onShown(createWidgetInfo());
        }
        SurfaceControlViewHost surfaceControlViewHost = this.surfaceControlViewHost;
        surfaceControlViewHost.getClass();
        surfaceControlViewHost.relayout(this.popupWidth, this.popupHeight);
        this.state = 1;
        this.previousContentRect.set(showInfo.contentRect);
    }

    public final void updateOverflowHeight(int i) {
        if (hasOverflow()) {
            int iCalculateOverflowHeight = calculateOverflowHeight((i - this.overflowButtonSize.getHeight()) / this.lineHeight);
            Size size = this.overflowPanelSize;
            size.getClass();
            if (size.getHeight() != iCalculateOverflowHeight) {
                Size size2 = this.overflowPanelSize;
                size2.getClass();
                this.overflowPanelSize = new Size(size2.getWidth(), iCalculateOverflowHeight);
            }
            Companion companion = Companion;
            OverflowPanel overflowPanel = this.overflowPanel;
            Size size3 = this.overflowPanelSize;
            size3.getClass();
            Companion.access$setSize(companion, overflowPanel, size3);
            boolean z = this.isOverflowOpen;
            ViewGroup viewGroup = this.contentContainer;
            if (z) {
                Size size4 = this.overflowPanelSize;
                size4.getClass();
                Companion.access$setSize(companion, viewGroup, size4);
                if (this.openOverflowUpwards) {
                    Size size5 = this.overflowPanelSize;
                    size5.getClass();
                    int height = size5.getHeight() - iCalculateOverflowHeight;
                    ViewGroup viewGroup2 = this.contentContainer;
                    float f = height;
                    viewGroup2.setY(viewGroup2.getY() + f);
                    ImageButton imageButton = this.overflowButton;
                    imageButton.setY(imageButton.getY() - f);
                }
            } else {
                Size size6 = this.mainPanelSize;
                size6.getClass();
                Companion.access$setSize(companion, viewGroup, size6);
            }
            updatePopupSize();
        }
    }

    public final void updatePopupSize() {
        int iMax;
        Size size = this.mainPanelSize;
        int iMax2 = 0;
        if (size != null) {
            size.getClass();
            int iMax3 = Math.max(0, size.getWidth());
            Size size2 = this.mainPanelSize;
            size2.getClass();
            iMax2 = iMax3;
            iMax = Math.max(0, size2.getHeight());
        } else {
            iMax = 0;
        }
        Size size3 = this.overflowPanelSize;
        if (size3 != null) {
            size3.getClass();
            iMax2 = Math.max(iMax2, size3.getWidth());
            Size size4 = this.overflowPanelSize;
            size4.getClass();
            iMax = Math.max(iMax, size4.getHeight());
        }
        this.popupWidth = (this.marginHorizontal * 2) + iMax2;
        this.popupHeight = (this.marginVertical * 2) + iMax;
        Size size5 = this.mainPanelSize;
        if (size5 == null || this.overflowPanelSize == null) {
            return;
        }
        int width = size5.getWidth();
        Size size6 = this.overflowPanelSize;
        size6.getClass();
        int width2 = width - size6.getWidth();
        Size size7 = this.overflowPanelSize;
        size7.getClass();
        int height = size7.getHeight();
        Size size8 = this.mainPanelSize;
        size8.getClass();
        int height2 = height - size8.getHeight();
        this.transitionDurationScale = (int) (Math.sqrt((height2 * height2) + (width2 * width2)) / this.contentContainer.getContext().getResources().getDisplayMetrics().density);
    }
}
