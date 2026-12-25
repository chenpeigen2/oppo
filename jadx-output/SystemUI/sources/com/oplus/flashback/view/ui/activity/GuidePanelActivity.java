package com.oplus.flashback.view.ui.activity;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIGuideBehavior;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.flashback.FlashBackModule;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.flashback.manager.FlavorsHelper;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import com.support.statement.R$styleable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GuidePanelActivity extends Activity implements ViewTreeObserver.OnPreDrawListener {
    public static final Companion Companion = new Companion();
    public static final String INTENT_ALIGN_LEFT = "align_left";
    public static final String INTENT_EXTRA_KEY = "guide_type";
    public static final String INTENT_FROM_ACTIVITY = "flashback_from_activity";
    public static final String TAG = "GuidePanelActivity";
    private FrameLayout bottomSheetDialogView;
    public COUIButton guide_button;
    public ViewPager2 guide_content_container;
    public COUIPageIndicator guide_content_indicator;
    public FrameLayout guide_layout;
    private COUIBottomSheetDialog mBottomSheetDialog;
    private COUIToolTips mCOUIToolTips;
    private COUIGuideBehavior<FrameLayout> mPanelGuideBehavior;
    private GuidePanelActivity$mPanelListener$1 mPanelListener;
    public TextView txt_exit;
    public int mGuideType = 1;
    public boolean mCouldShowTips = true;
    public boolean shouldShowGuide = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ImagePagerAdapter extends RecyclerView.Adapter {
        public final int mSize;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ViewHolder extends RecyclerView.ViewHolder {
            private EffectiveAnimationView mAnimationView;
            private TextView mDescriptionView;

            public ViewHolder(ImagePagerAdapter imagePagerAdapter, View view) {
                super(view);
                this.mDescriptionView = (TextView) view.findViewById(R.id.guide_tips_description);
                this.mAnimationView = (EffectiveAnimationView) view.findViewById(R.id.pager_item_im);
                COUIChangeTextUtil.adaptFontSize(this.mDescriptionView, 4);
                COUIDarkModeUtil.isNightMode(GuidePanelActivity.this);
            }

            public final EffectiveAnimationView getMAnimationView() {
                return this.mAnimationView;
            }

            public final TextView getMDescriptionView() {
                return this.mDescriptionView;
            }

            public final void setMAnimationView(EffectiveAnimationView effectiveAnimationView) {
                this.mAnimationView = effectiveAnimationView;
            }

            public final void setMDescriptionView(TextView textView) {
                this.mDescriptionView = textView;
            }
        }

        public ImagePagerAdapter(int i) {
            this.mSize = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder viewHolder, int i) {
            GuidePanelActivity guidePanelActivity = GuidePanelActivity.this;
            if (i == 0) {
                viewHolder.getMDescriptionView().setText(guidePanelActivity.getResources().getString(R.string.tips_description_second));
                if (COUIDarkModeUtil.isNightMode(guidePanelActivity)) {
                    viewHolder.getMAnimationView().setAnimation(FlashBackModule.isTablet ? R.raw.flashback_key_delete_dark_tablet : R.raw.flashback_key_delete_dark);
                    return;
                } else {
                    viewHolder.getMAnimationView().setAnimation(FlashBackModule.isTablet ? R.raw.flashback_key_delete_tablet : R.raw.flashback_key_delete);
                    return;
                }
            }
            if (i != 1) {
                return;
            }
            viewHolder.getMDescriptionView().setText(guidePanelActivity.getResources().getString(R.string.tips_description_first));
            if (COUIDarkModeUtil.isNightMode(guidePanelActivity)) {
                viewHolder.getMAnimationView().setAnimation(FlashBackModule.isTablet ? R.raw.flashback_key_open_dark_tablet : R.raw.flashback_key_open_dark);
            } else {
                viewHolder.getMAnimationView().setAnimation(FlashBackModule.isTablet ? R.raw.flashback_key_open_tablet : R.raw.flashback_key_open);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new ViewHolder(this, OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.flashback_panel_guides_pager_item, viewGroup, false));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.view.ui.activity.GuidePanelActivity$showGuideDialog$1, reason: invalid class name */
    public final class AnonymousClass1 implements COUIBottomSheetDialog.OnAnimationListener {
        public /* synthetic */ GuidePanelActivity this$0;

        @Override // com.coui.appcompat.panel.COUIBottomSheetDialog.OnAnimationListener
        public final void onDismissAnimationEnd() {
            super.onDismissAnimationEnd();
            LogUtils.d(GuidePanelActivity.TAG, "showGuideDialog OnDismissAnimationEnd to showTips !");
            GuidePanelActivity guidePanelActivity = this.this$0;
            guidePanelActivity.getWindow().setNavigationBarContrastEnforced(false);
            guidePanelActivity.getWindow().setNavigationBarColor(0);
            guidePanelActivity.showTips();
        }
    }

    public static void $r8$lambda$ZpuF1SZ_jIHMKNBe8htifeSpgTU(GuidePanelActivity guidePanelActivity, View view, boolean z) {
        COUIToolTips cOUIToolTips = new COUIToolTips(guidePanelActivity);
        cOUIToolTips.setClippingEnabled(false);
        cOUIToolTips.setDismissOnTouchOutside(true);
        cOUIToolTips.setContent(guidePanelActivity.getResources().getString(R.string.slide_to_hide));
        ConfigurationManager.INSTANCE.hasShowHideTips(guidePanelActivity);
        if (guidePanelActivity.mCouldShowTips) {
            cOUIToolTips.showWithDirection(view, z ? 16 : 8, true);
            GuidePanelActivity$$ExternalSyntheticLambda1 guidePanelActivity$$ExternalSyntheticLambda1 = new GuidePanelActivity$$ExternalSyntheticLambda1(1);
            guidePanelActivity$$ExternalSyntheticLambda1.f$0 = guidePanelActivity;
            VarHandle.storeStoreFence();
            cOUIToolTips.setOnDismissListener(guidePanelActivity$$ExternalSyntheticLambda1);
        } else {
            guidePanelActivity.finish();
        }
        guidePanelActivity.mCOUIToolTips = cOUIToolTips;
    }

    public GuidePanelActivity() {
        GuidePanelActivity$mPanelListener$1 guidePanelActivity$mPanelListener$1 = new GuidePanelActivity$mPanelListener$1();
        guidePanelActivity$mPanelListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPanelListener = guidePanelActivity$mPanelListener$1;
    }

    public final void hideGuide() {
        LogUtils.d(TAG, "hideGuide !");
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog == null || !cOUIBottomSheetDialog.isShowing()) {
            return;
        }
        LogUtils.d(TAG, "hideGuide to dismiss mBottomSheetDialog!");
        COUIBottomSheetDialog cOUIBottomSheetDialog2 = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog2 != null) {
            cOUIBottomSheetDialog2.dismiss();
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        hideGuide();
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        if (configuration != null) {
            LogUtils.d(TAG, "onConfigurationChanged smallestScreenWidthDp: " + configuration.smallestScreenWidthDp + " orientation: " + configuration.orientation);
        }
        if (this.mBottomSheetDialog == null || configuration == null) {
            return;
        }
        LogUtils.d(TAG, "onConfigurationChanged to re show guide dialog !");
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setAnimationListener(null);
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog2 = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog2 != null) {
            cOUIBottomSheetDialog2.dismiss(false);
        }
        this.mBottomSheetDialog = null;
        showGuideDialog();
    }

    @Override // android.app.Activity
    @SuppressLint({"ResourceAsColor"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.fb_activity_guide_panel);
        getWindow().setStatusBarColor(0);
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        this.mGuideType = getIntent().getIntExtra(INTENT_EXTRA_KEY, 1);
        this.guide_layout = (FrameLayout) findViewById(R.id.guide_layout);
        this.txt_exit = (TextView) findViewById(R.id.txt_exit);
        this.guide_button = (COUIButton) findViewById(R.id.guide_button);
        this.guide_content_indicator = (COUIPageIndicator) findViewById(R.id.guide_content_indicator);
        this.guide_content_container = (ViewPager2) findViewById(R.id.guide_content_container);
        FrameLayout frameLayout = this.guide_layout;
        if (frameLayout == null) {
            frameLayout = null;
        }
        this.bottomSheetDialogView = frameLayout;
        FlavorsHelper.INSTANCE.getClass();
        if (FlavorsHelper.isExpRegion || (getApplicationContext() != null && SeedlingTool.isSupportSeedlingCard(getApplicationContext()))) {
            COUIButton cOUIButton = this.guide_button;
            if (cOUIButton == null) {
                cOUIButton = null;
            }
            cOUIButton.setVisibility(8);
        }
        COUIToolTips cOUIToolTips = new COUIToolTips(this);
        cOUIToolTips.setDismissOnTouchOutside(true);
        this.mCOUIToolTips = cOUIToolTips;
        this.shouldShowGuide = ConfigurationManager.INSTANCE.shouldShowGuide(this);
        getWindow().getDecorView().getViewTreeObserver().addOnPreDrawListener(this);
        if (getResources().getConfiguration().orientation == 2 && !COUIPanelMultiWindowUtils.isInMultiWindowMode(this)) {
            FrameLayout frameLayout2 = this.guide_layout;
            if (frameLayout2 == null) {
                frameLayout2 = null;
            }
            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) getResources().getDimension(R.dimen.panel_guide_landscape_width);
                layoutParams2.gravity = 1;
            }
        }
        ViewPager2 viewPager2 = this.guide_content_container;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        if (this.mGuideType != 0) {
            viewPager2.setAdapter(new ImagePagerAdapter(2));
            GuidePanelActivity$initPager$1$1 guidePanelActivity$initPager$1$1 = new GuidePanelActivity$initPager$1$1();
            guidePanelActivity$initPager$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            viewPager2.registerOnPageChangeCallback(guidePanelActivity$initPager$1$1);
        } else {
            viewPager2.setAdapter(new ImagePagerAdapter(1));
        }
        COUIPageIndicator cOUIPageIndicator = this.guide_content_indicator;
        if (cOUIPageIndicator == null) {
            cOUIPageIndicator = null;
        }
        if (this.mGuideType != 0) {
            ViewPager2 viewPager22 = this.guide_content_container;
            if (viewPager22 == null) {
                viewPager22 = null;
            }
            RecyclerView.Adapter adapter = viewPager22.getAdapter();
            cOUIPageIndicator.setDotsCount(adapter != null ? adapter.getItemCount() : 0);
            GuidePanelActivity$$ExternalSyntheticLambda2 guidePanelActivity$$ExternalSyntheticLambda2 = new GuidePanelActivity$$ExternalSyntheticLambda2();
            guidePanelActivity$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            cOUIPageIndicator.setOnDotClickListener(guidePanelActivity$$ExternalSyntheticLambda2);
        } else {
            cOUIPageIndicator.setVisibility(8);
        }
        COUIButton cOUIButton2 = this.guide_button;
        if (cOUIButton2 == null) {
            cOUIButton2 = null;
        }
        GuidePanelActivity$$ExternalSyntheticLambda3 guidePanelActivity$$ExternalSyntheticLambda3 = new GuidePanelActivity$$ExternalSyntheticLambda3(0);
        guidePanelActivity$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        cOUIButton2.setOnClickListener(guidePanelActivity$$ExternalSyntheticLambda3);
        obtainStyledAttributes(null, R$styleable.COUIFullPageStatement, R.attr.couiFullPageStatementStyle, 0);
        TextView textView = this.txt_exit;
        if (textView == null) {
            textView = null;
        }
        textView.setText(getResources().getText(R.string.button_txt_exit));
        TextView textView2 = this.txt_exit;
        if (textView2 == null) {
            textView2 = null;
        }
        GuidePanelActivity$$ExternalSyntheticLambda3 guidePanelActivity$$ExternalSyntheticLambda32 = new GuidePanelActivity$$ExternalSyntheticLambda3(1);
        guidePanelActivity$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        textView2.setOnClickListener(guidePanelActivity$$ExternalSyntheticLambda32);
        TextView textView3 = this.txt_exit;
        TextView textView4 = textView3 == null ? null : textView3;
        if (textView3 == null) {
            textView3 = null;
        }
        textView4.setBackground(AppCompatResources.getDrawable(textView3.getContext(), R.drawable.recommended_text_ripple_bg));
        FlashViewsWindowManager flashViewsWindowManager = FlashViewsWindowManager.getInstance(null);
        GuidePanelActivity$mPanelListener$1 guidePanelActivity$mPanelListener$1 = this.mPanelListener;
        synchronized (flashViewsWindowManager.mResourceListeners) {
            flashViewsWindowManager.mResourceListeners.add(guidePanelActivity$mPanelListener$1);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        FlashViewsWindowManager flashViewsWindowManager = FlashViewsWindowManager.getInstance(null);
        GuidePanelActivity$mPanelListener$1 guidePanelActivity$mPanelListener$1 = this.mPanelListener;
        synchronized (flashViewsWindowManager.mResourceListeners) {
            flashViewsWindowManager.mResourceListeners.remove(guidePanelActivity$mPanelListener$1);
        }
        LogUtils.d(TAG, "onDestroy to dismiss mBottomSheetDialog!");
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setAnimationListener(null);
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog2 = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog2 != null) {
            cOUIBottomSheetDialog2.dismiss(false);
        }
        this.mBottomSheetDialog = null;
        super.onDestroy();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() throws Resources.NotFoundException {
        LogUtils.d(TAG, "onPreDraw !");
        getWindow().getDecorView().getViewTreeObserver().removeOnPreDrawListener(this);
        if (this.shouldShowGuide) {
            showGuideDialog();
            ConfigurationManager.INSTANCE.hasShowGuide(this);
            return true;
        }
        getWindow().setNavigationBarContrastEnforced(false);
        getWindow().setNavigationBarColor(0);
        showTips();
        return true;
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.mCouldShowTips = true;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        ViewPager2 viewPager2 = this.guide_content_container;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(0);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.mCouldShowTips = false;
    }

    public final void showGuideDialog() throws Resources.NotFoundException {
        COUIBottomSheetDialog cOUIBottomSheetDialog;
        LogUtils.d(TAG, "showGuideDialog mBottomSheetDialog: " + this.mBottomSheetDialog);
        COUIBottomSheetDialog cOUIBottomSheetDialog2 = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog2 != null && cOUIBottomSheetDialog2.isShowing() && (cOUIBottomSheetDialog = this.mBottomSheetDialog) != null) {
            cOUIBottomSheetDialog.dismiss(false);
        }
        if (COUIResponsiveUtils.isSmallScreenDp(getResources().getConfiguration().smallestScreenWidthDp)) {
            LogUtils.d(TAG, "showGuideDialog small screen !");
            this.mBottomSheetDialog = new COUIBottomSheetDialog(this, R.style.DefaultBottomSheetDialog);
        } else {
            LogUtils.d(TAG, "showGuideDialog middle or large screen !");
            this.mBottomSheetDialog = new COUIBottomSheetDialog(this, R.style.FlashBottomSheetDialog);
            getWindow().setNavigationBarColor(0);
        }
        FrameLayout frameLayout = this.guide_layout;
        if (frameLayout == null) {
            frameLayout = null;
        }
        ViewParent parent = frameLayout.getParent();
        LogUtils.d(TAG, "showGuideDialog parent : " + parent);
        if (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            FrameLayout frameLayout2 = this.guide_layout;
            if (frameLayout2 == null) {
                frameLayout2 = null;
            }
            viewGroup.removeView(frameLayout2);
        }
        FrameLayout frameLayout3 = this.bottomSheetDialogView;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog3 = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog3 != null) {
            cOUIBottomSheetDialog3.setContentView(this.bottomSheetDialogView);
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog4 = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog4 != null) {
            cOUIBottomSheetDialog4.hideDragView();
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog5 = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog5 != null) {
            cOUIBottomSheetDialog5.setCanceledOnTouchOutside(false);
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog6 = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog6 != null) {
            cOUIBottomSheetDialog6.setGlobalDrag(false);
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog7 = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog7 != null) {
            cOUIBottomSheetDialog7.setFinalNavColorAfterDismiss(0);
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog8 = this.mBottomSheetDialog;
        cOUIBottomSheetDialog8.getClass();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIBottomSheetDialog8.setAnimationListener(anonymousClass1);
        COUIBottomSheetDialog cOUIBottomSheetDialog9 = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog9 != null) {
            cOUIBottomSheetDialog9.show();
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_larger_btn_width);
        LogUtils.d(TAG, "showGuideDialog guideButtonWidth: " + dimensionPixelSize);
        COUIButton cOUIButton = this.guide_button;
        (cOUIButton != null ? cOUIButton : null).setMinimumWidth(dimensionPixelSize);
    }

    public final void showTips() {
        COUIToolTips cOUIToolTips = this.mCOUIToolTips;
        if (cOUIToolTips == null || cOUIToolTips.isShowing()) {
            return;
        }
        COUIToolTips cOUIToolTips2 = null;
        View topHolderLayoutView = FlashViewsWindowManager.getInstance(null).getTopHolderLayoutView();
        if (topHolderLayoutView != null) {
            boolean booleanExtra = getIntent().getBooleanExtra(INTENT_ALIGN_LEFT, true);
            COUIToolTips cOUIToolTips3 = this.mCOUIToolTips;
            if (cOUIToolTips3 != null) {
                cOUIToolTips3.setClippingEnabled(false);
                cOUIToolTips3.setDismissOnTouchOutside(true);
                ConfigurationManager configurationManager = ConfigurationManager.INSTANCE;
                if (configurationManager.shouldShowReturnTips(this)) {
                    if (getIntent().getBooleanExtra(INTENT_FROM_ACTIVITY, true)) {
                        cOUIToolTips3.setContent(getResources().getString(R.string.tip_return_to_app));
                    } else {
                        cOUIToolTips3.setContent(getResources().getString(R.string.tip_return_to_app_zoom));
                    }
                    if (this.mCouldShowTips) {
                        cOUIToolTips3.showWithDirection(topHolderLayoutView, booleanExtra ? 16 : 8, true);
                        configurationManager.hasShowReturnTips(this);
                    }
                    GuidePanelActivity$$ExternalSyntheticLambda0 guidePanelActivity$$ExternalSyntheticLambda0 = new GuidePanelActivity$$ExternalSyntheticLambda0();
                    guidePanelActivity$$ExternalSyntheticLambda0.f$0 = this;
                    guidePanelActivity$$ExternalSyntheticLambda0.f$1 = topHolderLayoutView;
                    guidePanelActivity$$ExternalSyntheticLambda0.f$2 = booleanExtra;
                    VarHandle.storeStoreFence();
                    cOUIToolTips3.setOnDismissListener(guidePanelActivity$$ExternalSyntheticLambda0);
                } else if (configurationManager.shouldShowHideTips(this)) {
                    cOUIToolTips3.setContent(getResources().getString(R.string.slide_to_hide));
                    if (this.mCouldShowTips) {
                        cOUIToolTips3.showWithDirection(topHolderLayoutView, booleanExtra ? 16 : 8, true);
                        configurationManager.hasShowHideTips(this);
                    }
                    GuidePanelActivity$$ExternalSyntheticLambda1 guidePanelActivity$$ExternalSyntheticLambda1 = new GuidePanelActivity$$ExternalSyntheticLambda1(0);
                    guidePanelActivity$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    cOUIToolTips3.setOnDismissListener(guidePanelActivity$$ExternalSyntheticLambda1);
                } else {
                    finish();
                }
                cOUIToolTips2 = cOUIToolTips3;
            }
            if (cOUIToolTips2 != null) {
                return;
            }
        }
        finish();
    }
}
