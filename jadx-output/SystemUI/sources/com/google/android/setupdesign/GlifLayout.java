package com.google.android.setupdesign;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.insets.GradientProtection;
import androidx.core.view.insets.ProtectionLayout;
import androidx.window.embedding.ActivityEmbeddingController;
import com.airbnb.lottie.LottieAnimationView;
import com.android.systemui.R;
import com.google.android.setupcompat.PartnerCustomizationLayout;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.MetricKey;
import com.google.android.setupcompat.logging.SetupMetricsLogger;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.template.FooterBarMixin;
import com.google.android.setupcompat.template.FooterBarMixin$$ExternalSyntheticLambda5;
import com.google.android.setupcompat.template.FooterBarMixin$$ExternalSyntheticLambda7;
import com.google.android.setupcompat.template.StatusBarMixin;
import com.google.android.setupcompat.template.SystemNavBarMixin;
import com.google.android.setupcompat.util.KeyboardHelper;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupcompat.util.WizardManagerHelper;
import com.google.android.setupcompat.view.ButtonBarLayout;
import com.google.android.setupdesign.template.DescriptionMixin;
import com.google.android.setupdesign.template.FloatingActionButtonMixin;
import com.google.android.setupdesign.template.FloatingBackButtonMixin;
import com.google.android.setupdesign.template.FloatingSetupProgressIndicatorMixin;
import com.google.android.setupdesign.template.HeaderMixin;
import com.google.android.setupdesign.template.IconMixin;
import com.google.android.setupdesign.template.IconMixin$$ExternalSyntheticLambda0;
import com.google.android.setupdesign.template.IllustrationProgressMixin;
import com.google.android.setupdesign.template.ProfileMixin;
import com.google.android.setupdesign.template.ProgressBarMixin;
import com.google.android.setupdesign.template.RequireScrollMixin;
import com.google.android.setupdesign.template.ScrollViewScrollHandlingDelegate;
import com.google.android.setupdesign.util.DescriptionStyler;
import com.google.android.setupdesign.util.HeaderAreaStyler;
import com.google.android.setupdesign.util.ItemStyler;
import com.google.android.setupdesign.util.LayoutStyler;
import com.google.android.setupdesign.util.PartnerStyleHelper;
import com.google.android.setupdesign.util.TextViewPartnerStyler;
import com.google.android.setupdesign.view.BottomScrollView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class GlifLayout extends PartnerCustomizationLayout {
    public static final Logger LOG = new Logger("GlifLayout");
    public boolean applyPartnerHeavyThemeResource;
    public ColorStateList backgroundBaseColor;
    public boolean backgroundPatterned;
    public final AnonymousClass2 onGlobalLayoutListener;
    ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;
    public ColorStateList primaryColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.GlifLayout$3, reason: invalid class name */
    public final class AnonymousClass3 implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ GlifLayout this$0;
        public /* synthetic */ ScrollView val$scrollView;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.val$scrollView.getViewTreeObserver().isAlive()) {
                        this.val$scrollView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                    GlifLayout glifLayout = this.this$0;
                    Logger logger = GlifLayout.LOG;
                    GlifLayout$$ExternalSyntheticLambda2 glifLayout$$ExternalSyntheticLambda2 = new GlifLayout$$ExternalSyntheticLambda2();
                    glifLayout$$ExternalSyntheticLambda2.f$0 = glifLayout;
                    VarHandle.storeStoreFence();
                    glifLayout.postDelayed(glifLayout$$ExternalSyntheticLambda2, 100L);
                    break;
                default:
                    if (this.val$scrollView.getViewTreeObserver().isAlive()) {
                        this.val$scrollView.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                    GlifLayout glifLayout2 = this.this$0;
                    Logger logger2 = GlifLayout.LOG;
                    GlifLayout$$ExternalSyntheticLambda2 glifLayout$$ExternalSyntheticLambda22 = new GlifLayout$$ExternalSyntheticLambda2();
                    glifLayout$$ExternalSyntheticLambda22.f$0 = glifLayout2;
                    VarHandle.storeStoreFence();
                    glifLayout2.postDelayed(glifLayout$$ExternalSyntheticLambda22, 100L);
                    break;
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GlifSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<GlifSavedState> CREATOR = new AnonymousClass1();
        public boolean everScrolledToBottom;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.android.setupdesign.GlifLayout$GlifSavedState$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                GlifSavedState glifSavedState = new GlifSavedState(parcel);
                glifSavedState.everScrolledToBottom = false;
                glifSavedState.everScrolledToBottom = parcel.readInt() == 1;
                return glifSavedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new GlifSavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.everScrolledToBottom ? 1 : 0);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.setupdesign.GlifLayout$2] */
    public GlifLayout(Context context, int i, int i2) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        super(context, i, i2);
        this.backgroundPatterned = true;
        this.applyPartnerHeavyThemeResource = false;
        this.onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.setupdesign.GlifLayout.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                GlifLayout glifLayout = GlifLayout.this;
                Logger logger = GlifLayout.LOG;
                if (glifLayout.canWholeViewsScrollDown().isPresent()) {
                    glifLayout.updateBackgroundColor(!((Boolean) r0.get()).booleanValue());
                }
            }
        };
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.setupdesign.GlifLayout.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlifLayout glifLayout = GlifLayout.this;
                Logger logger = GlifLayout.LOG;
                if (glifLayout.canWholeViewsScrollDown().isPresent()) {
                    glifLayout.updateBackgroundColor(!((Boolean) r0.get()).booleanValue());
                }
            }
        };
        init$2(null, R.attr.sudLayoutTheme);
    }

    public static boolean isEmbeddedActivityOnePaneEnabled(Context context) {
        boolean zIsEmbeddedActivityOnePaneEnabled = PartnerConfigHelper.isEmbeddedActivityOnePaneEnabled(context);
        boolean zIsActivityEmbedded = ActivityEmbeddingController.getInstance(context).isActivityEmbedded(PartnerConfigHelper.lookupActivityFromContext(context));
        LOG.getClass();
        return zIsEmbeddedActivityOnePaneEnabled && zIsActivityEmbedded;
    }

    public final Optional canWholeViewsScrollDown() {
        ScrollView scrollView = getScrollView();
        ScrollView headerScrollView = getHeaderScrollView();
        if (scrollView == null && headerScrollView == null) {
            return Optional.empty();
        }
        return Optional.of(Boolean.valueOf((headerScrollView != null && headerScrollView.canScrollVertically(1)) || (scrollView != null && scrollView.canScrollVertically(1))));
    }

    @Override // com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public ViewGroup findContainer(int i) {
        if (i == 0) {
            i = R.id.sud_layout_content;
        }
        return super.findContainer(i);
    }

    public ColorStateList getBackgroundBaseColor() {
        return this.backgroundBaseColor;
    }

    public final int getColorFromTheme(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }

    public int getContentBackgroundColorFromStyle() {
        return getColorFromTheme(android.R.attr.colorBackground);
    }

    public CharSequence getDescriptionText() {
        return ((DescriptionMixin) getMixin(DescriptionMixin.class)).getText();
    }

    public TextView getDescriptionTextView() {
        return ((DescriptionMixin) getMixin(DescriptionMixin.class)).getTextView();
    }

    public int getFooterBackgroundColor() {
        if (!shouldApplyPartnerResource()) {
            LOG.atDebug("Set footer background color as transparent");
            return 0;
        }
        if (useFullDynamicColor()) {
            LOG.atDebug("Set footer background color as content background color");
            return getContentBackgroundColorFromStyle();
        }
        LOG.atDebug("Set footer background color as partner config color");
        return PartnerConfigHelper.get(getContext()).getColor(getContext(), PartnerConfig.CONFIG_FOOTER_BAR_BG_COLOR);
    }

    @Deprecated
    public int getFooterBackgroundColorFromStyle() {
        return getColorFromTheme(R.attr.sudFooterBackgroundColor);
    }

    public int getFooterBarMoreToScrollBackgroundColor() {
        int color;
        if (shouldApplyDynamicColor()) {
            LOG.atDebug("In scrolling state, dynamic color is enabled, using theme footer background color");
            return getColorFromTheme(R.attr.sudFooterBackgroundColor);
        }
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(getContext());
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_FOOTER_BAR_MORE_TO_SCROLL_BG_COLOR;
        if (!partnerConfigHelper.isPartnerConfigAvailable(partnerConfig) || (color = partnerConfigHelper.getColor(getContext(), partnerConfig)) == 0) {
            LOG.atDebug("In scrolling state, partner color is transparent or unavailable, using theme footer background color");
            return getColorFromTheme(R.attr.sudFooterBackgroundColor);
        }
        LOG.atDebug("In scrolling state, using partner-configured color for footer");
        return color;
    }

    public ColorStateList getHeaderColor() {
        return ((HeaderMixin) getMixin(HeaderMixin.class)).getTextColor();
    }

    public ScrollView getHeaderScrollView() {
        View viewFindManagedViewById = findManagedViewById(R.id.sud_header_scroll_view);
        if (viewFindManagedViewById instanceof ScrollView) {
            return (ScrollView) viewFindManagedViewById;
        }
        return null;
    }

    public CharSequence getHeaderText() {
        return ((HeaderMixin) getMixin(HeaderMixin.class)).getText();
    }

    public TextView getHeaderTextView() {
        return ((HeaderMixin) getMixin(HeaderMixin.class)).getTextView();
    }

    public Drawable getIcon() {
        return ((IconMixin) getMixin(IconMixin.class)).getIcon();
    }

    public ColorStateList getPrimaryColor() {
        return this.primaryColor;
    }

    public ScrollView getScrollView() {
        View viewFindManagedViewById = findManagedViewById(R.id.sud_scroll_view);
        if (viewFindManagedViewById instanceof ScrollView) {
            return (ScrollView) viewFindManagedViewById;
        }
        return null;
    }

    public final void init$2(AttributeSet attributeSet, int i) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        boolean z;
        if (isInEditMode()) {
            return;
        }
        int i2 = 0;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SudGlifLayout, i, 0);
        this.applyPartnerHeavyThemeResource = shouldApplyPartnerResource() && typedArrayObtainStyledAttributes.getBoolean(4, false);
        registerMixin(HeaderMixin.class, new HeaderMixin(this, attributeSet, i));
        DescriptionMixin descriptionMixin = new DescriptionMixin();
        descriptionMixin.templateLayout = this;
        TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, R$styleable.SudDescriptionMixin, i, 0);
        CharSequence text = typedArrayObtainStyledAttributes2.getText(0);
        if (text != null) {
            descriptionMixin.setText(text);
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(1);
        if (colorStateList != null) {
            descriptionMixin.setTextColor(colorStateList);
        }
        typedArrayObtainStyledAttributes2.recycle();
        VarHandle.storeStoreFence();
        registerMixin(DescriptionMixin.class, descriptionMixin);
        IconMixin iconMixin = new IconMixin();
        iconMixin.isAnimatedIconDelayed = true;
        iconMixin.staticResIcon = 0;
        iconMixin.isSetAnimatedIcon = false;
        iconMixin.handler = new Handler(Looper.getMainLooper());
        IconMixin$$ExternalSyntheticLambda0 iconMixin$$ExternalSyntheticLambda0 = new IconMixin$$ExternalSyntheticLambda0();
        iconMixin$$ExternalSyntheticLambda0.f$0 = iconMixin;
        VarHandle.storeStoreFence();
        iconMixin.playAnimationRunnable = iconMixin$$ExternalSyntheticLambda0;
        new HashMap();
        iconMixin.templateLayout = this;
        Context context = getContext();
        iconMixin.context = context;
        ImageView view = iconMixin.getView();
        if (view != null) {
            iconMixin.originalHeight = view.getLayoutParams().height;
            iconMixin.originalScaleType = view.getScaleType();
        } else {
            iconMixin.originalHeight = 0;
            iconMixin.originalScaleType = null;
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, R$styleable.SudIconMixin, i, 0);
        int resourceId = typedArrayObtainStyledAttributes3.getResourceId(0, 0);
        iconMixin.staticResIcon = resourceId;
        if (resourceId != 0 || PartnerConfigHelper.isGlifExpressiveEnabled(context)) {
            iconMixin.setIcon(resourceId);
        }
        int resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(1, 0);
        iconMixin.isAnimatedIconDelayed = typedArrayObtainStyledAttributes3.getBoolean(3, true);
        iconMixin.setUpscaleIcon(typedArrayObtainStyledAttributes3.getBoolean(4, false));
        int color = typedArrayObtainStyledAttributes3.getColor(2, 0);
        if (PartnerConfigHelper.isGlifExpressiveEnabled(context) && PartnerConfigHelper.isSetupWizardDynamicColorEnabled(context)) {
            PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
            PartnerConfig partnerConfig = PartnerConfig.CONFIG_ICON_COLOR;
            if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
                color = PartnerConfigHelper.get(context).getColor(context, partnerConfig);
            }
        }
        if (color != 0) {
            iconMixin.setIconTint(color);
        }
        iconMixin.lottieView = (LottieAnimationView) findManagedViewById(R.id.sud_layout_animation_icon);
        iconMixin.updateLottieView(resourceId2, true);
        typedArrayObtainStyledAttributes3.recycle();
        VarHandle.storeStoreFence();
        registerMixin(IconMixin.class, iconMixin);
        ProfileMixin profileMixin = new ProfileMixin();
        profileMixin.templateLayout = this;
        VarHandle.storeStoreFence();
        registerMixin(ProfileMixin.class, profileMixin);
        ProgressBarMixin progressBarMixin = new ProgressBarMixin();
        progressBarMixin.templateLayout = this;
        Context context2 = getContext();
        progressBarMixin.context = context2;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, R$styleable.SudProgressBarMixin, i, 0);
            z = typedArrayObtainStyledAttributes4.hasValue(0) ? typedArrayObtainStyledAttributes4.getBoolean(0, false) : false;
            typedArrayObtainStyledAttributes4.recycle();
            progressBarMixin.setShown(false);
        } else {
            z = false;
        }
        progressBarMixin.useBottomProgressBar = z;
        boolean zIsGlifExpressiveEnabled = PartnerConfigHelper.isGlifExpressiveEnabled(context2);
        PartnerConfigHelper partnerConfigHelper2 = PartnerConfigHelper.get(context2);
        PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_HEADER_PROGRESS_BAR_COMMON_STYLE;
        progressBarMixin.useAnimatedProgressBar = !(partnerConfigHelper2.isPartnerConfigAvailable(partnerConfig2) ? PartnerConfigHelper.get(context2).getBoolean(context2, partnerConfig2, true) : true) && zIsGlifExpressiveEnabled;
        VarHandle.storeStoreFence();
        registerMixin(ProgressBarMixin.class, progressBarMixin);
        IllustrationProgressMixin illustrationProgressMixin = new IllustrationProgressMixin();
        illustrationProgressMixin.progressConfig = IllustrationProgressMixin.ProgressConfig.CONFIG_DEFAULT;
        illustrationProgressMixin.glifLayout = this;
        illustrationProgressMixin.context = getContext();
        VarHandle.storeStoreFence();
        registerMixin(IllustrationProgressMixin.class, illustrationProgressMixin);
        registerMixin(FloatingBackButtonMixin.class, new FloatingBackButtonMixin(this));
        registerMixin(FloatingActionButtonMixin.class, new FloatingActionButtonMixin(this, attributeSet, i));
        registerMixin(FloatingSetupProgressIndicatorMixin.class, new FloatingSetupProgressIndicatorMixin(this, attributeSet, i));
        RequireScrollMixin requireScrollMixin = new RequireScrollMixin();
        requireScrollMixin.handler = new Handler(Looper.getMainLooper());
        requireScrollMixin.requiringScrollToBottom = false;
        requireScrollMixin.everScrolledToBottom = false;
        requireScrollMixin.templateLayout = this;
        VarHandle.storeStoreFence();
        registerMixin(RequireScrollMixin.class, requireScrollMixin);
        ScrollView scrollView = getScrollView();
        if (scrollView != null) {
            ScrollViewScrollHandlingDelegate scrollViewScrollHandlingDelegate = new ScrollViewScrollHandlingDelegate();
            scrollViewScrollHandlingDelegate.requireScrollMixin = requireScrollMixin;
            if (scrollView instanceof BottomScrollView) {
            } else {
                Log.w("ScrollViewDelegate", "Cannot set non-BottomScrollView. Found=" + scrollView);
            }
            VarHandle.storeStoreFence();
            requireScrollMixin.setScrollHandlingDelegate(scrollViewScrollHandlingDelegate);
        }
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(2);
        if (colorStateList2 != null) {
            setPrimaryColor(colorStateList2);
        }
        if (shouldApplyPartnerHeavyThemeResource() && !useFullDynamicColor()) {
            int color2 = PartnerConfigHelper.get(getContext()).getColor(getContext(), PartnerConfig.CONFIG_LAYOUT_BACKGROUND_COLOR);
            getRootView().setBackgroundColor(color2);
            View viewFindManagedViewById = findManagedViewById(R.id.suc_intrinsic_size_layout);
            if (viewFindManagedViewById != null) {
                viewFindManagedViewById.setBackgroundColor(color2);
            }
        }
        View viewFindManagedViewById2 = findManagedViewById(R.id.sud_layout_content);
        if (viewFindManagedViewById2 != null) {
            if (shouldApplyPartnerResource()) {
                LayoutStyler.applyPartnerCustomizationExtraPaddingStyle(viewFindManagedViewById2);
            }
            if (!(this instanceof GlifPreferenceLayout)) {
                tryApplyPartnerCustomizationContentPaddingTopStyle(viewFindManagedViewById2);
            }
        }
        updateLandscapeMiddleHorizontalSpacing();
        if (KeyboardHelper.isKeyboardFocusEnhancementEnabled(getContext())) {
            View viewFindManagedViewById3 = findManagedViewById(R.id.sud_header_scroll_view);
            if (viewFindManagedViewById3 != null) {
                viewFindManagedViewById3.setFocusable(false);
            }
            View viewFindManagedViewById4 = findManagedViewById(R.id.sud_scroll_view);
            if (viewFindManagedViewById4 != null) {
                viewFindManagedViewById4.setFocusable(false);
            }
        }
        setBackgroundBaseColor(typedArrayObtainStyledAttributes.getColorStateList(0));
        setBackgroundPatterned(typedArrayObtainStyledAttributes.getBoolean(1, true));
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        if (resourceId3 != 0) {
            ViewStub viewStub = (ViewStub) findManagedViewById(R.id.sud_layout_sticky_header);
            viewStub.setLayoutResource(resourceId3);
            viewStub.inflate();
        }
        if (PartnerConfigHelper.isGlifExpressiveEnabled(getContext())) {
            initScrollingListener();
            View viewFindViewById = findViewById(R.id.sud_layout_protection);
            if (viewFindViewById != null && (viewFindViewById instanceof ProtectionLayout)) {
                ProtectionLayout protectionLayout = (ProtectionLayout) viewFindViewById;
                if (this.backgroundBaseColor != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new GradientProtection(2, this.backgroundBaseColor.getDefaultColor()));
                    protectionLayout.setProtections(arrayList);
                }
            }
        }
        initBackButton();
        ImageButton imageButton = (ImageButton) findManagedViewById(R.id.accessibility_button);
        Bundle partnerBundle = PartnerConfigHelper.getPartnerBundle(getContext(), PartnerConfigHelper.IS_SUW_USE_A11Y_SHORTCUT_ENABLED, PartnerConfigHelper.suwUseA11yShortcutBundle);
        PartnerConfigHelper.suwUseA11yShortcutBundle = partnerBundle;
        boolean z2 = (partnerBundle == null || partnerBundle.isEmpty()) ? false : PartnerConfigHelper.suwUseA11yShortcutBundle.getBoolean(PartnerConfigHelper.IS_SUW_USE_A11Y_SHORTCUT_ENABLED, false);
        boolean zShouldApplyModalDialog = PartnerConfigHelper.shouldApplyModalDialog(getContext());
        if (imageButton != null && z2 && zShouldApplyModalDialog) {
            imageButton.setVisibility(0);
            ItemStyler.applyFocusRingDrawable(getContext(), imageButton, ItemStyler.FocusIndicatorShape.CIRCLE);
            GlifLayout$$ExternalSyntheticLambda0 glifLayout$$ExternalSyntheticLambda0 = new GlifLayout$$ExternalSyntheticLambda0(i2);
            glifLayout$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            imageButton.setOnClickListener(glifLayout$$ExternalSyntheticLambda0);
        }
        if (this.activity != null) {
            LOG.atInfo("Using setup design " + getClass().getSimpleName() + " to init for " + this.activity.getClass().getSimpleName());
        } else {
            LOG.atInfo("Using setup design " + getClass().getSimpleName() + " to init for null activity");
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void initBackButton() {
        if (!PartnerConfigHelper.isGlifExpressiveEnabled(getContext())) {
            LOG.atDebug("isGlifExpressiveEnabled is false");
            return;
        }
        Activity activityLookupActivityFromContext = PartnerConfigHelper.lookupActivityFromContext(getContext());
        FloatingBackButtonMixin floatingBackButtonMixin = (FloatingBackButtonMixin) getMixin(FloatingBackButtonMixin.class);
        if (floatingBackButtonMixin == null) {
            LOG.w("FloatingBackButtonMixin button is null");
            return;
        }
        floatingBackButtonMixin.setVisibility(0);
        GlifLayout$$ExternalSyntheticLambda0 glifLayout$$ExternalSyntheticLambda0 = new GlifLayout$$ExternalSyntheticLambda0(1);
        glifLayout$$ExternalSyntheticLambda0.f$0 = activityLookupActivityFromContext;
        VarHandle.storeStoreFence();
        floatingBackButtonMixin.setOnClickListener(glifLayout$$ExternalSyntheticLambda0);
    }

    public void initScrollingListener() {
        ScrollView scrollView = getScrollView();
        ScrollView headerScrollView = getHeaderScrollView();
        if (scrollView != null) {
            scrollView.getViewTreeObserver().addOnScrollChangedListener(this.onScrollChangedListener);
            scrollView.getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
        }
        if (headerScrollView != null) {
            headerScrollView.getViewTreeObserver().addOnScrollChangedListener(this.onScrollChangedListener);
            headerScrollView.getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
        }
        if (scrollView != null) {
            ViewTreeObserver viewTreeObserver = scrollView.getViewTreeObserver();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
            anonymousClass3.this$0 = this;
            anonymousClass3.val$scrollView = scrollView;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnPreDrawListener(anonymousClass3);
        }
        if (headerScrollView != null) {
            ViewTreeObserver viewTreeObserver2 = headerScrollView.getViewTreeObserver();
            AnonymousClass3 anonymousClass32 = new AnonymousClass3(1);
            anonymousClass32.this$0 = this;
            anonymousClass32.val$scrollView = headerScrollView;
            VarHandle.storeStoreFence();
            viewTreeObserver2.addOnPreDrawListener(anonymousClass32);
        }
    }

    public final boolean isGlifExpressiveEnabled() {
        return PartnerConfigHelper.isGlifExpressiveEnabled(getContext());
    }

    @Override // com.google.android.setupcompat.PartnerCustomizationLayout, android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) throws Resources.NotFoundException {
        LinearLayout linearLayout;
        if (isGlifExpressiveEnabled()) {
            View viewFindManagedViewById = findManagedViewById(R.id.sud_layout_container);
            if (viewFindManagedViewById != null) {
                viewFindManagedViewById.setPadding(windowInsets.getSystemWindowInsetLeft(), viewFindManagedViewById.getPaddingTop(), windowInsets.getSystemWindowInsetRight(), viewFindManagedViewById.getPaddingBottom());
            }
            FooterBarMixin footerBarMixin = (FooterBarMixin) getMixin(FooterBarMixin.class);
            if (footerBarMixin != null) {
                footerBarMixin.setWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetRight());
                if (canWholeViewsScrollDown().isPresent()) {
                    updateBackgroundColor(!((Boolean) r1.get()).booleanValue());
                }
                PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(footerBarMixin.context);
                PartnerConfig partnerConfig = PartnerConfig.CONFIG_FOOTER_BAR_HIDE_WHEN_IME_SHOWN;
                if ((partnerConfigHelper.isPartnerConfigAvailable(partnerConfig) ? PartnerConfigHelper.get(footerBarMixin.context).getBoolean(footerBarMixin.context, partnerConfig, false) : false) && (linearLayout = footerBarMixin.buttonContainer) != null) {
                    boolean zIsVisible = WindowInsetsCompat.toWindowInsetsCompat(linearLayout, windowInsets).mImpl.isVisible(8);
                    LinearLayout linearLayout2 = footerBarMixin.buttonContainer;
                    if (linearLayout2 != null && (linearLayout2 instanceof ButtonBarLayout)) {
                        FooterBarMixin$$ExternalSyntheticLambda5 footerBarMixin$$ExternalSyntheticLambda5 = new FooterBarMixin$$ExternalSyntheticLambda5();
                        footerBarMixin$$ExternalSyntheticLambda5.f$0 = footerBarMixin;
                        VarHandle.storeStoreFence();
                        ((ButtonBarLayout) linearLayout2).setOnVisibilityChangeListener(footerBarMixin$$ExternalSyntheticLambda5);
                    }
                    boolean z = footerBarMixin.footerBarHiddenByIme;
                    if (zIsVisible) {
                        if (!z) {
                            if (footerBarMixin.buttonContainer.getVisibility() != 8) {
                                footerBarMixin.originalFooterVisibility = footerBarMixin.buttonContainer.getVisibility();
                            }
                            footerBarMixin.footerBarHiddenByIme = true;
                            footerBarMixin.buttonContainer.setVisibility(8);
                        }
                        footerBarMixin.ensureFooterBarGuard();
                    } else {
                        if (z) {
                            footerBarMixin.footerBarHiddenByIme = false;
                            FooterBarMixin.LOG.atInfo("Restoring FooterBar visibility to original state: " + footerBarMixin.originalFooterVisibility);
                            footerBarMixin.buttonContainer.setVisibility(footerBarMixin.originalFooterVisibility);
                        }
                        if (footerBarMixin.buttonContainer.getVisibility() == 0) {
                            if (PartnerConfigHelper.isGlifExpressiveEnabled(footerBarMixin.context) ? footerBarMixin.downButtonEnable : false) {
                                footerBarMixin.setDownButtonForExpressiveStyle();
                            } else {
                                LinearLayout linearLayout3 = footerBarMixin.buttonContainer;
                                FooterBarMixin$$ExternalSyntheticLambda7 footerBarMixin$$ExternalSyntheticLambda7 = new FooterBarMixin$$ExternalSyntheticLambda7();
                                footerBarMixin$$ExternalSyntheticLambda7.f$0 = footerBarMixin;
                                VarHandle.storeStoreFence();
                                linearLayout3.post(footerBarMixin$$ExternalSyntheticLambda7);
                            }
                        }
                    }
                }
            }
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // com.google.android.setupcompat.PartnerCustomizationLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        FooterBarMixin footerBarMixin;
        super.onAttachedToWindow();
        FloatingSetupProgressIndicatorMixin floatingSetupProgressIndicatorMixin = (FloatingSetupProgressIndicatorMixin) getMixin(FloatingSetupProgressIndicatorMixin.class);
        if (floatingSetupProgressIndicatorMixin != null) {
            floatingSetupProgressIndicatorMixin.onAttachedToWindow();
        }
        if (!isGlifExpressiveEnabled() || (footerBarMixin = (FooterBarMixin) getMixin(FooterBarMixin.class)) == null) {
            return;
        }
        footerBarMixin.ensureFooterBarGuard();
    }

    @Override // com.google.android.setupcompat.PartnerCustomizationLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (WizardManagerHelper.isAnySetupWizard(this.activity.getIntent()) && PartnerConfigHelper.isGlifExpressiveEnabled(getContext())) {
            FloatingBackButtonMixin floatingBackButtonMixin = (FloatingBackButtonMixin) getMixin(FloatingBackButtonMixin.class);
            CustomEvent customEventCreate = CustomEvent.create(MetricKey.get(this.activity, "SetupDesignMetrics"), floatingBackButtonMixin != null ? floatingBackButtonMixin.getMetrics() : PersistableBundle.EMPTY);
            SetupMetricsLogger.logCustomEvent(getContext(), customEventCreate);
            Logger logger = LOG;
            CustomEvent.toBundle(customEventCreate).toString();
            logger.getClass();
        }
        ScrollView scrollView = getScrollView();
        if (scrollView != null) {
            scrollView.getViewTreeObserver().removeOnScrollChangedListener(this.onScrollChangedListener);
            scrollView.getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        }
        ScrollView headerScrollView = getHeaderScrollView();
        if (headerScrollView != null) {
            headerScrollView.getViewTreeObserver().removeOnScrollChangedListener(this.onScrollChangedListener);
            headerScrollView.getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        }
        FloatingSetupProgressIndicatorMixin floatingSetupProgressIndicatorMixin = (FloatingSetupProgressIndicatorMixin) getMixin(FloatingSetupProgressIndicatorMixin.class);
        if (floatingSetupProgressIndicatorMixin != null) {
            floatingSetupProgressIndicatorMixin.onDetachFromWindow();
        }
        FooterBarMixin footerBarMixin = (FooterBarMixin) getMixin(FooterBarMixin.class);
        if (footerBarMixin == null || footerBarMixin.getButtonContainer() == null) {
            return;
        }
        LinearLayout buttonContainer = footerBarMixin.getButtonContainer();
        if (buttonContainer instanceof ButtonBarLayout) {
            ((ButtonBarLayout) buttonContainer).setOnVisibilityChangeListener(null);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        FrameLayout containerView;
        super.onFinishInflate();
        ((IconMixin) getMixin(IconMixin.class)).tryApplyPartnerCustomizationStyle();
        ((HeaderMixin) getMixin(HeaderMixin.class)).tryApplyPartnerCustomizationStyle();
        GlifLayout glifLayout = ((DescriptionMixin) getMixin(DescriptionMixin.class)).templateLayout;
        TextView textView = (TextView) glifLayout.findManagedViewById(R.id.sud_layout_subtitle);
        if (textView != null && PartnerStyleHelper.shouldApplyPartnerResource(glifLayout)) {
            TextViewPartnerStyler.applyPartnerCustomizationStyle(textView, new TextViewPartnerStyler.TextPartnerConfigs(PartnerConfig.CONFIG_DESCRIPTION_TEXT_COLOR, PartnerConfig.CONFIG_DESCRIPTION_LINK_TEXT_COLOR, PartnerConfig.CONFIG_DESCRIPTION_TEXT_SIZE, PartnerConfig.CONFIG_DESCRIPTION_FONT_FAMILY, PartnerConfig.CONFIG_DESCRIPTION_FONT_WEIGHT, PartnerConfig.CONFIG_DESCRIPTION_LINK_FONT_FAMILY, PartnerConfig.CONFIG_DESCRIPTION_TEXT_MARGIN_TOP, PartnerConfig.CONFIG_DESCRIPTION_TEXT_MARGIN_BOTTOM, PartnerStyleHelper.getLayoutGravity(textView.getContext())));
        }
        ProgressBarMixin progressBarMixin = (ProgressBarMixin) getMixin(ProgressBarMixin.class);
        ProgressBar progressBarPeekProgressBar = progressBarMixin.peekProgressBar();
        if (progressBarMixin.useBottomProgressBar && progressBarPeekProgressBar != null) {
            if (progressBarMixin.templateLayout.shouldApplyPartnerHeavyThemeResource()) {
                Context context = progressBarPeekProgressBar.getContext();
                ViewGroup.LayoutParams layoutParams = progressBarPeekProgressBar.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int dimension = marginLayoutParams.topMargin;
                    PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
                    PartnerConfig partnerConfig = PartnerConfig.CONFIG_PROGRESS_BAR_MARGIN_TOP;
                    if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
                        dimension = (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig, PartnerConfigHelper.isGlifExpressiveEnabled(context) ? context.getResources().getDimension(R.dimen.sud_glif_expressive_progress_bar_margin_top) : context.getResources().getDimension(R.dimen.sud_progress_bar_margin_top));
                    }
                    int dimension2 = marginLayoutParams.bottomMargin;
                    PartnerConfigHelper partnerConfigHelper2 = PartnerConfigHelper.get(context);
                    PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_PROGRESS_BAR_MARGIN_BOTTOM;
                    if (partnerConfigHelper2.isPartnerConfigAvailable(partnerConfig2)) {
                        dimension2 = (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig2, PartnerConfigHelper.isGlifExpressiveEnabled(context) ? context.getResources().getDimension(R.dimen.sud_glif_expressive_progress_bar_margin_bottom) : context.getResources().getDimension(R.dimen.sud_progress_bar_margin_bottom));
                    }
                    if (dimension != marginLayoutParams.topMargin || dimension2 != marginLayoutParams.bottomMargin) {
                        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, dimension, marginLayoutParams.rightMargin, dimension2);
                    }
                }
            } else {
                ViewGroup.LayoutParams layoutParams2 = progressBarPeekProgressBar.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, (int) progressBarMixin.context.getResources().getDimension(R.dimen.sud_progress_bar_margin_top), marginLayoutParams2.rightMargin, (int) progressBarMixin.context.getResources().getDimension(R.dimen.sud_progress_bar_margin_bottom));
                }
            }
        }
        ((ProfileMixin) getMixin(ProfileMixin.class)).tryApplyPartnerCustomizationStyle();
        FloatingBackButtonMixin floatingBackButtonMixin = (FloatingBackButtonMixin) getMixin(FloatingBackButtonMixin.class);
        if (PartnerStyleHelper.shouldApplyPartnerResource(floatingBackButtonMixin.templateLayout) && floatingBackButtonMixin.getContainerView() != null && (containerView = floatingBackButtonMixin.getContainerView()) != null) {
            Context context2 = containerView.getContext();
            ViewGroup.LayoutParams layoutParams3 = containerView.getLayoutParams();
            int dimension3 = (int) context2.getResources().getDimension(R.dimen.sud_glif_expressive_back_button_height);
            int partnerConfigDimension = HeaderAreaStyler.getPartnerConfigDimension(context2, PartnerConfig.CONFIG_ICON_SIZE, 0);
            int i = partnerConfigDimension > dimension3 ? partnerConfigDimension - dimension3 : 0;
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
            int partnerConfigDimension2 = HeaderAreaStyler.getPartnerConfigDimension(context2, PartnerConfig.CONFIG_ICON_MARGIN_TOP, marginLayoutParams3.topMargin);
            if (i != 0) {
                partnerConfigDimension2 += i / 2;
            }
            int partnerConfigDimension3 = marginLayoutParams3.leftMargin;
            PartnerConfigHelper partnerConfigHelper3 = PartnerConfigHelper.get(context2);
            PartnerConfig partnerConfig3 = PartnerConfig.CONFIG_LAYOUT_MARGIN_START;
            if (partnerConfigHelper3.isPartnerConfigAvailable(partnerConfig3)) {
                partnerConfigDimension3 = HeaderAreaStyler.getPartnerConfigDimension(context2, partnerConfig3, marginLayoutParams3.leftMargin) - ((int) context2.getResources().getDimension(R.dimen.sud_glif_expressive_back_button_padding_start));
            }
            if (partnerConfigDimension2 != marginLayoutParams3.topMargin || partnerConfigDimension3 != marginLayoutParams3.leftMargin) {
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams4.setMargins(marginLayoutParams3.leftMargin, partnerConfigDimension2, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                layoutParams4.setMarginStart(partnerConfigDimension3);
                containerView.setLayoutParams(layoutParams4);
            }
        }
        TextView textView2 = (TextView) findManagedViewById(R.id.sud_layout_description);
        if (textView2 != null) {
            if (this.applyPartnerHeavyThemeResource) {
                DescriptionStyler.applyPartnerCustomizationHeavyStyle(textView2);
            } else if (shouldApplyPartnerResource()) {
                DescriptionStyler.applyPartnerCustomizationLightStyle(textView2);
            }
        }
    }

    @Override // com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public View onInflateTemplate(LayoutInflater layoutInflater, int i) {
        if (i == 0) {
            i = isEmbeddedActivityOnePaneEnabled(getContext()) ? isGlifExpressiveEnabled() ? R.layout.sud_glif_expressive_embedded_template : R.layout.sud_glif_embedded_template : isGlifExpressiveEnabled() ? R.layout.sud_glif_expressive_template : PartnerConfigHelper.isForceTwoPaneEnabled(getContext()) ? R.layout.sud_glif_template_two_pane : R.layout.sud_glif_template;
        }
        return inflateTemplate(layoutInflater, R.style.SudThemeGlif_Light, i);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GlifSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GlifSavedState glifSavedState = (GlifSavedState) parcelable;
        super.onRestoreInstanceState(glifSavedState.getSuperState());
        RequireScrollMixin requireScrollMixin = (RequireScrollMixin) getMixin(RequireScrollMixin.class);
        boolean z = glifSavedState.everScrolledToBottom;
        if (z) {
            requireScrollMixin.setEverScrolledToBottom(z);
        } else {
            requireScrollMixin.getClass();
            Log.d("RequireScrollMixin", "Don't restore the state due to the value is the same as default value");
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        GlifSavedState glifSavedState = new GlifSavedState(super.onSaveInstanceState());
        glifSavedState.everScrolledToBottom = false;
        glifSavedState.everScrolledToBottom = ((RequireScrollMixin) getMixin(RequireScrollMixin.class)).everScrolledToBottom;
        return glifSavedState;
    }

    public void setBackgroundBaseColor(ColorStateList colorStateList) {
        this.backgroundBaseColor = colorStateList;
        updateBackground();
    }

    public void setBackgroundPatterned(boolean z) {
        this.backgroundPatterned = z;
        updateBackground();
    }

    public void setDescriptionText(int i) {
        ((DescriptionMixin) getMixin(DescriptionMixin.class)).setText(i);
    }

    public void setHeaderColor(ColorStateList colorStateList) {
        ((HeaderMixin) getMixin(HeaderMixin.class)).setTextColor(colorStateList);
    }

    public void setHeaderText(int i) {
        ((HeaderMixin) getMixin(HeaderMixin.class)).setText(i);
    }

    public void setIcon(Drawable drawable) {
        ((IconMixin) getMixin(IconMixin.class)).setIcon(drawable);
    }

    public void setIconVisible(boolean z) {
        ((IconMixin) getMixin(IconMixin.class)).setVisibility(z ? 0 : 4);
    }

    @TargetApi(31)
    public void setLandscapeHeaderAreaVisible(boolean z) throws Resources.NotFoundException {
        View viewFindManagedViewById = findManagedViewById(R.id.sud_landscape_header_area);
        if (viewFindManagedViewById == null) {
            return;
        }
        if (z) {
            viewFindManagedViewById.setVisibility(0);
        } else {
            viewFindManagedViewById.setVisibility(8);
        }
        updateLandscapeMiddleHorizontalSpacing();
    }

    public void setPrimaryColor(ColorStateList colorStateList) {
        this.primaryColor = colorStateList;
        updateBackground();
        ((ProgressBarMixin) getMixin(ProgressBarMixin.class)).setColor(colorStateList);
    }

    public void setProgressBarShown(boolean z) {
        ((ProgressBarMixin) getMixin(ProgressBarMixin.class)).setShown(z);
    }

    public final boolean shouldApplyPartnerHeavyThemeResource() {
        if (this.applyPartnerHeavyThemeResource) {
            return true;
        }
        return shouldApplyPartnerResource() && PartnerConfigHelper.shouldApplyExtendedPartnerConfig(getContext());
    }

    public final void tryApplyPartnerCustomizationContentPaddingTopStyle(View view) {
        int dimension;
        Context context = view.getContext();
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_CONTENT_PADDING_TOP;
        boolean zIsPartnerConfigAvailable = partnerConfigHelper.isPartnerConfigAvailable(partnerConfig);
        if (shouldApplyPartnerResource() && zIsPartnerConfigAvailable && (dimension = (int) PartnerConfigHelper.get(context).getDimension(context, partnerConfig, 0.0f)) != view.getPaddingTop()) {
            view.setPadding(view.getPaddingStart(), dimension, view.getPaddingEnd(), view.getPaddingBottom());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateBackground() {
        int defaultColor;
        ColorDrawable colorDrawable;
        if (findManagedViewById(R.id.suc_layout_status) != null) {
            ColorStateList colorStateList = this.backgroundBaseColor;
            if (colorStateList != null) {
                defaultColor = colorStateList.getDefaultColor();
            } else {
                ColorStateList colorStateList2 = this.primaryColor;
                defaultColor = colorStateList2 != null ? colorStateList2.getDefaultColor() : 0;
            }
            if (this.backgroundPatterned) {
                GlifPatternDrawable glifPatternDrawable = new GlifPatternDrawable();
                glifPatternDrawable.tempPaint = new Paint(1);
                glifPatternDrawable.setColor(defaultColor);
                VarHandle.storeStoreFence();
                colorDrawable = glifPatternDrawable;
            } else {
                colorDrawable = new ColorDrawable(defaultColor);
            }
            ((StatusBarMixin) getMixin(StatusBarMixin.class)).setStatusBarBackground(colorDrawable);
        }
    }

    public final void updateBackgroundColor(boolean z) {
        LinearLayout buttonContainer;
        FooterBarMixin footerBarMixin = (FooterBarMixin) getMixin(FooterBarMixin.class);
        SystemNavBarMixin systemNavBarMixin = (SystemNavBarMixin) getMixin(SystemNavBarMixin.class);
        if (footerBarMixin == null || (buttonContainer = footerBarMixin.getButtonContainer()) == null) {
            return;
        }
        int footerBackgroundColor = z ? getFooterBackgroundColor() : getFooterBarMoreToScrollBackgroundColor();
        buttonContainer.setBackgroundColor(footerBackgroundColor);
        if (systemNavBarMixin != null) {
            systemNavBarMixin.setSystemNavBarBackground(footerBackgroundColor);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateLandscapeMiddleHorizontalSpacing() throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            android.content.res.Resources r0 = r8.getResources()
            r1 = 2131173436(0x7f07203c, float:1.7961315E38)
            int r0 = r0.getDimensionPixelSize(r1)
            boolean r1 = r8.shouldApplyPartnerResource()
            r2 = 0
            if (r1 == 0) goto L33
            android.content.Context r1 = r8.getContext()
            com.google.android.setupcompat.partnerconfig.PartnerConfigHelper r1 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.get(r1)
            com.google.android.setupcompat.partnerconfig.PartnerConfig r3 = com.google.android.setupcompat.partnerconfig.PartnerConfig.CONFIG_LAND_MIDDLE_HORIZONTAL_SPACING
            boolean r1 = r1.isPartnerConfigAvailable(r3)
            if (r1 == 0) goto L33
            android.content.Context r0 = r8.getContext()
            com.google.android.setupcompat.partnerconfig.PartnerConfigHelper r0 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.get(r0)
            android.content.Context r1 = r8.getContext()
            float r0 = r0.getDimension(r1, r3, r2)
            int r0 = (int) r0
        L33:
            r1 = 2131365475(0x7f0a0e63, float:1.8350816E38)
            android.view.View r1 = r8.findManagedViewById(r1)
            r3 = 0
            if (r1 == 0) goto L8e
            boolean r4 = r8.shouldApplyPartnerResource()
            if (r4 == 0) goto L65
            android.content.Context r4 = r8.getContext()
            com.google.android.setupcompat.partnerconfig.PartnerConfigHelper r4 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.get(r4)
            com.google.android.setupcompat.partnerconfig.PartnerConfig r5 = com.google.android.setupcompat.partnerconfig.PartnerConfig.CONFIG_LAYOUT_MARGIN_END
            boolean r4 = r4.isPartnerConfigAvailable(r5)
            if (r4 == 0) goto L65
            android.content.Context r4 = r8.getContext()
            com.google.android.setupcompat.partnerconfig.PartnerConfigHelper r4 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.get(r4)
            android.content.Context r6 = r8.getContext()
            float r4 = r4.getDimension(r6, r5, r2)
            int r4 = (int) r4
            goto L7c
        L65:
            android.content.Context r4 = r8.getContext()
            r5 = 2130971632(0x7f040bf0, float:1.7552008E38)
            int[] r5 = new int[]{r5}
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5)
            int r5 = r4.getDimensionPixelSize(r3, r3)
            r4.recycle()
            r4 = r5
        L7c:
            int r5 = r0 / 2
            int r5 = r5 - r4
            int r4 = r1.getPaddingStart()
            int r6 = r1.getPaddingTop()
            int r7 = r1.getPaddingBottom()
            r1.setPaddingRelative(r4, r6, r5, r7)
        L8e:
            r4 = 2131365474(0x7f0a0e62, float:1.8350814E38)
            android.view.View r4 = r8.findManagedViewById(r4)
            if (r4 == 0) goto Leb
            boolean r5 = r8.shouldApplyPartnerResource()
            if (r5 == 0) goto Lbf
            android.content.Context r5 = r8.getContext()
            com.google.android.setupcompat.partnerconfig.PartnerConfigHelper r5 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.get(r5)
            com.google.android.setupcompat.partnerconfig.PartnerConfig r6 = com.google.android.setupcompat.partnerconfig.PartnerConfig.CONFIG_LAYOUT_MARGIN_START
            boolean r5 = r5.isPartnerConfigAvailable(r6)
            if (r5 == 0) goto Lbf
            android.content.Context r5 = r8.getContext()
            com.google.android.setupcompat.partnerconfig.PartnerConfigHelper r5 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.get(r5)
            android.content.Context r8 = r8.getContext()
            float r8 = r5.getDimension(r8, r6, r2)
            int r8 = (int) r8
            goto Ld6
        Lbf:
            android.content.Context r8 = r8.getContext()
            r2 = 2130971633(0x7f040bf1, float:1.755201E38)
            int[] r2 = new int[]{r2}
            android.content.res.TypedArray r8 = r8.obtainStyledAttributes(r2)
            int r2 = r8.getDimensionPixelSize(r3, r3)
            r8.recycle()
            r8 = r2
        Ld6:
            if (r1 == 0) goto Ldc
            int r0 = r0 / 2
            int r3 = r0 - r8
        Ldc:
            int r8 = r4.getPaddingTop()
            int r0 = r4.getPaddingEnd()
            int r1 = r4.getPaddingBottom()
            r4.setPaddingRelative(r3, r8, r0, r1)
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.setupdesign.GlifLayout.updateLandscapeMiddleHorizontalSpacing():void");
    }

    public void setDescriptionText(CharSequence charSequence) {
        ((DescriptionMixin) getMixin(DescriptionMixin.class)).setText(charSequence);
    }

    public void setHeaderText(CharSequence charSequence) {
        ((HeaderMixin) getMixin(HeaderMixin.class)).setText(charSequence);
    }

    public GlifLayout(Context context, int i) {
        this(context, i, 0);
    }

    public GlifLayout(Context context) {
        this(context, 0, 0);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.setupdesign.GlifLayout$2] */
    public GlifLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        super(context, attributeSet);
        this.backgroundPatterned = true;
        this.applyPartnerHeavyThemeResource = false;
        this.onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.setupdesign.GlifLayout.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                GlifLayout glifLayout = GlifLayout.this;
                Logger logger = GlifLayout.LOG;
                if (glifLayout.canWholeViewsScrollDown().isPresent()) {
                    glifLayout.updateBackgroundColor(!((Boolean) r0.get()).booleanValue());
                }
            }
        };
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.setupdesign.GlifLayout.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlifLayout glifLayout = GlifLayout.this;
                Logger logger = GlifLayout.LOG;
                if (glifLayout.canWholeViewsScrollDown().isPresent()) {
                    glifLayout.updateBackgroundColor(!((Boolean) r0.get()).booleanValue());
                }
            }
        };
        init$2(attributeSet, R.attr.sudLayoutTheme);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.setupdesign.GlifLayout$2] */
    @TargetApi(11)
    public GlifLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        super(context, attributeSet, i);
        this.backgroundPatterned = true;
        this.applyPartnerHeavyThemeResource = false;
        this.onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.setupdesign.GlifLayout.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                GlifLayout glifLayout = GlifLayout.this;
                Logger logger = GlifLayout.LOG;
                if (glifLayout.canWholeViewsScrollDown().isPresent()) {
                    glifLayout.updateBackgroundColor(!((Boolean) r0.get()).booleanValue());
                }
            }
        };
        this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.setupdesign.GlifLayout.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlifLayout glifLayout = GlifLayout.this;
                Logger logger = GlifLayout.LOG;
                if (glifLayout.canWholeViewsScrollDown().isPresent()) {
                    glifLayout.updateBackgroundColor(!((Boolean) r0.get()).booleanValue());
                }
            }
        };
        init$2(attributeSet, i);
    }
}
