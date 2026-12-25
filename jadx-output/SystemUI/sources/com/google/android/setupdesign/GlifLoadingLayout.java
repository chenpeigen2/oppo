package com.google.android.setupdesign;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.PersistableBundle;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.airbnb.lottie.LottieAnimationView;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.partnerconfig.ResourceEntry;
import com.google.android.setupcompat.template.FooterBarMixin;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.template.ProgressBarMixin;
import com.google.android.setupdesign.util.LayoutStyler;
import com.google.android.setupdesign.util.LottieAnimationHelper;
import com.google.android.setupdesign.view.IllustrationVideoView;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class GlifLoadingLayout extends GlifLayout {
    public static final Logger LOG = new Logger("GlifLoadingLayout");
    static final float MIN_ALLOWED_ILLUSTRATION_HEIGHT_RATIO = 0.25f;
    LottieAnimationConfig animationConfig;
    public List<LottieAnimationFinishListener> animationFinishListeners;
    public AnonymousClass1 animatorListener;
    int customLottieResource;
    public boolean hasLogged;
    String illustrationType;
    public View inflatedView;
    public boolean isHeaderFullTextEnabled;
    public boolean runRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.GlifLoadingLayout$1, reason: invalid class name */
    public final class AnonymousClass1 implements Animator.AnimatorListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        private final void onAnimationCancel$com$google$android$setupdesign$GlifLoadingLayout$1(Animator animator) {
        }

        private final void onAnimationCancel$com$google$android$setupdesign$GlifLoadingLayout$LottieAnimationFinishListener$1(Animator animator) {
        }

        private final void onAnimationRepeat$com$google$android$setupdesign$GlifLoadingLayout$1(Animator animator) {
        }

        private final void onAnimationRepeat$com$google$android$setupdesign$GlifLoadingLayout$LottieAnimationFinishListener$1(Animator animator) {
        }

        private final void onAnimationStart$com$google$android$setupdesign$GlifLoadingLayout$1(Animator animator) {
        }

        private final void onAnimationStart$com$google$android$setupdesign$GlifLoadingLayout$LottieAnimationFinishListener$1(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            int i = this.$r8$classId;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    Logger logger = GlifLoadingLayout.LOG;
                    StringBuilder sb = new StringBuilder("Animate enable:");
                    boolean z = Settings.Global.getFloat(((GlifLoadingLayout) this.this$0).getContext().getContentResolver(), VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE) != 0.0f;
                    sb.append(z);
                    sb.append(". Animation end.");
                    logger.atInfo(sb.toString());
                    break;
                default:
                    ((LottieAnimationFinishListener) this.this$0).onAnimationFinished();
                    break;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            int i = this.$r8$classId;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i = this.$r8$classId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupdesign.GlifLoadingLayout$2, reason: invalid class name */
    public final class AnonymousClass2 implements ViewTreeObserver.OnGlobalLayoutListener {
        public /* synthetic */ GlifLoadingLayout this$0;
        public /* synthetic */ View val$headerView;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            View viewFindViewById;
            this.this$0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            GlifLoadingLayout glifLoadingLayout = this.this$0;
            View view = this.val$headerView;
            Logger logger = GlifLoadingLayout.LOG;
            Context context = glifLoadingLayout.getContext();
            float f = context.getResources().getDisplayMetrics().heightPixels / context.getResources().getDisplayMetrics().density;
            float height = view.getHeight() / context.getResources().getDisplayMetrics().density;
            float f2 = f - height;
            if (f <= 0.0f) {
                return;
            }
            Logger logger2 = GlifLoadingLayout.LOG;
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("deviceHeightDp : ", f, " viewHeightDp : ", height, " remainingHeightDp : ");
            sbM.append(f2);
            sbM.append(" remainingHeightRatio : ");
            float f3 = f2 / f;
            sbM.append(f3);
            logger2.atInfo(sbM.toString());
            if (f3 < 0.25f) {
                GlifLoadingLayout glifLoadingLayout2 = this.this$0;
                if (glifLoadingLayout2.isGlifExpressiveEnabled()) {
                    viewFindViewById = ((ProgressBarMixin) glifLoadingLayout2.getMixin(ProgressBarMixin.class)).peekProgressBar();
                    if (viewFindViewById == null) {
                        ViewStub viewStub = (ViewStub) glifLoadingLayout2.findViewById(R.id.sud_glif_top_progress_indicator_stub);
                        if (viewStub != null) {
                            viewStub.inflate();
                        }
                        viewFindViewById = ((ProgressBarMixin) glifLoadingLayout2.getMixin(ProgressBarMixin.class)).peekProgressBar();
                    }
                } else {
                    viewFindViewById = glifLoadingLayout2.findViewById(R.id.sud_glif_top_progress_bar);
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                View viewFindViewById2 = this.this$0.findViewById(R.id.sud_lottie_view);
                if (viewFindViewById2 == null) {
                    return;
                }
                viewFindViewById2.setVisibility(8);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum LottieAnimationConfig {
        CONFIG_DEFAULT(PartnerConfig.CONFIG_PROGRESS_ILLUSTRATION_DEFAULT, PartnerConfig.CONFIG_LOADING_LOTTIE_DEFAULT, PartnerConfig.CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_DEFAULT, PartnerConfig.CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_DEFAULT),
        CONFIG_ACCOUNT(PartnerConfig.CONFIG_PROGRESS_ILLUSTRATION_ACCOUNT, PartnerConfig.CONFIG_LOADING_LOTTIE_ACCOUNT, PartnerConfig.CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_ACCOUNT, PartnerConfig.CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_ACCOUNT),
        CONFIG_CONNECTION(PartnerConfig.CONFIG_PROGRESS_ILLUSTRATION_CONNECTION, PartnerConfig.CONFIG_LOADING_LOTTIE_CONNECTION, PartnerConfig.CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_CONNECTION, PartnerConfig.CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_CONNECTION),
        CONFIG_UPDATE(PartnerConfig.CONFIG_PROGRESS_ILLUSTRATION_UPDATE, PartnerConfig.CONFIG_LOADING_LOTTIE_UPDATE, PartnerConfig.CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_UPDATE, PartnerConfig.CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_UPDATE),
        CONFIG_FINAL_HOLD(PartnerConfig.CONFIG_PROGRESS_ILLUSTRATION_FINAL_HOLD, PartnerConfig.CONFIG_LOADING_LOTTIE_FINAL_HOLD, PartnerConfig.CONFIG_LOTTIE_LIGHT_THEME_CUSTOMIZATION_FINAL_HOLD, PartnerConfig.CONFIG_LOTTIE_DARK_THEME_CUSTOMIZATION_FINAL_HOLD);

        private final PartnerConfig darkThemeCustomization;
        private final PartnerConfig illustrationConfig;
        private final PartnerConfig lightThemeCustomization;
        private final PartnerConfig lottieConfig;

        LottieAnimationConfig(PartnerConfig partnerConfig, PartnerConfig partnerConfig2, PartnerConfig partnerConfig3, PartnerConfig partnerConfig4) {
            PartnerConfig.ResourceType resourceType = partnerConfig.getResourceType();
            PartnerConfig.ResourceType resourceType2 = PartnerConfig.ResourceType.ILLUSTRATION;
            if (resourceType != resourceType2 || partnerConfig2.getResourceType() != resourceType2) {
                Path$$ExternalSyntheticBUOutline0.m("Illustration progress only allow illustration resource");
                throw null;
            }
            this.illustrationConfig = partnerConfig;
            this.lottieConfig = partnerConfig2;
            this.lightThemeCustomization = partnerConfig3;
            this.darkThemeCustomization = partnerConfig4;
        }

        public PartnerConfig getDarkThemeCustomization() {
            return this.darkThemeCustomization;
        }

        public PartnerConfig getIllustrationConfig() {
            return this.illustrationConfig;
        }

        public PartnerConfig getLightThemeCustomization() {
            return this.lightThemeCustomization;
        }

        public PartnerConfig getLottieConfig() {
            return this.lottieConfig;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class LottieAnimationFinishListener {
        Animator.AnimatorListener animatorListener;
        public final GlifLoadingLayout glifLoadingLayout;
        public final LottieAnimationView lottieAnimationView;
        public final Runnable runnable;

        public LottieAnimationFinishListener(GlifLoadingLayout glifLoadingLayout, Runnable runnable) throws Resources.NotFoundException {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.animatorListener = anonymousClass1;
            if (runnable == null) {
                ViewKt$$ExternalSyntheticBUOutline0.m("Runnable can not be null");
                throw null;
            }
            this.glifLoadingLayout = glifLoadingLayout;
            this.runnable = runnable;
            Logger logger = GlifLoadingLayout.LOG;
            LottieAnimationView lottieAnimationViewFindLottieAnimationView = glifLoadingLayout.findLottieAnimationView();
            this.lottieAnimationView = lottieAnimationViewFindLottieAnimationView;
            boolean z = PartnerConfigHelper.get(glifLoadingLayout.getContext()).getBoolean(glifLoadingLayout.getContext(), PartnerConfig.CONFIG_LOADING_LAYOUT_WAIT_FOR_ANIMATION_FINISHED, true);
            if (!glifLoadingLayout.isLottieLayoutVisible() || !lottieAnimationViewFindLottieAnimationView.isAnimating() || isZeroAnimatorDurationScale() || !z) {
                onAnimationFinished();
                return;
            }
            GlifLoadingLayout.LOG.atInfo("Register animation finish.");
            lottieAnimationViewFindLottieAnimationView.addAnimatorListener(this.animatorListener);
            lottieAnimationViewFindLottieAnimationView.setRepeatCount(0);
        }

        public boolean isZeroAnimatorDurationScale() {
            return Settings.Global.getFloat(this.glifLoadingLayout.getContext().getContentResolver(), VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE) == 0.0f;
        }

        public void onAnimationFinished() {
            this.runnable.run();
            LottieAnimationView lottieAnimationView = this.lottieAnimationView;
            if (lottieAnimationView != null) {
                lottieAnimationView.removeAnimatorListener(this.animatorListener);
            }
            this.glifLoadingLayout.animationFinishListeners.remove(this);
        }
    }

    public GlifLoadingLayout(Context context) throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        super(context, 0, 0);
        this.illustrationType = "default";
        this.animationConfig = LottieAnimationConfig.CONFIG_DEFAULT;
        this.customLottieResource = 0;
        this.isHeaderFullTextEnabled = false;
        this.animationFinishListeners = new ArrayList();
        this.hasLogged = false;
        init(null, R.attr.sudLayoutTheme);
    }

    private void setIllustrationLayoutVisibility(int i) {
        View viewFindViewById = findViewById(R.id.sud_layout_progress_illustration);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(i);
        }
    }

    private void setLottieLayoutVisibility(int i) {
        View viewFindViewById = findViewById(R.id.sud_layout_lottie_illustration);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(i);
        }
    }

    @Override // com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public final ViewGroup findContainer(int i) {
        if (i == 0) {
            i = R.id.sud_layout_content;
        }
        return super.findContainer(i);
    }

    public final LottieAnimationView findLottieAnimationView() {
        return (LottieAnimationView) findViewById(R.id.sud_lottie_view);
    }

    public synchronized void finishRunnable(Runnable runnable) {
        try {
            if (this.runRunnable) {
                runnable.run();
            }
            this.runRunnable = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public int getAnimationType() {
        if (findLottieAnimationView() == null || !isLottieLayoutVisible()) {
            return ((IllustrationVideoView) findViewById(R.id.sud_progress_illustration)) != null ? 2 : 3;
        }
        return 1;
    }

    public final void inflateLottieView() throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        ViewStub viewStub;
        if (findViewById(R.id.sud_layout_lottie_illustration) != null || (viewStub = (ViewStub) findViewById(R.id.sud_loading_layout_lottie_stub)) == null) {
            return;
        }
        View viewInflate = viewStub.inflate();
        this.inflatedView = viewInflate;
        if (viewInflate instanceof LinearLayout) {
            updateContentPadding((LinearLayout) viewInflate);
        }
        setLottieResource();
    }

    public final void init(AttributeSet attributeSet, int i) throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        registerMixin(FooterBarMixin.class, new LoadingFooterBarMixin(this, attributeSet, i));
        int i2 = 0;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SudGlifLoadingLayout, i, 0);
        this.customLottieResource = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        String string = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        if (this.customLottieResource != 0) {
            inflateLottieView();
            findContainer(0).setVisibility(0);
        } else {
            if (string != null) {
                setIllustrationType(string);
            }
            inflateLottieView();
        }
        View viewFindViewById = findViewById(R.id.sud_layout_loading_content);
        if (viewFindViewById != null) {
            if (shouldApplyPartnerResource()) {
                LayoutStyler.applyPartnerCustomizationExtraPaddingStyle(viewFindViewById);
            }
            tryApplyPartnerCustomizationContentPaddingTopStyle(viewFindViewById);
        }
        updateHeaderHeight();
        updateLandscapeMiddleHorizontalSpacing();
        this.runRunnable = true;
        LottieAnimationView lottieAnimationViewFindLottieAnimationView = findLottieAnimationView();
        if (lottieAnimationViewFindLottieAnimationView != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.animatorListener = anonymousClass1;
            lottieAnimationViewFindLottieAnimationView.addAnimatorListener(anonymousClass1);
        }
        initBackButton();
    }

    public boolean isLottieLayoutVisible() {
        View viewFindViewById = findViewById(R.id.sud_layout_lottie_illustration);
        return viewFindViewById != null && viewFindViewById.getVisibility() == 0;
    }

    @Override // com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("GlifLayoutType", "LoadingLayout");
        setLayoutTypeMetrics(persistableBundle);
        super.onDetachedFromWindow();
    }

    @Override // com.google.android.setupdesign.GlifLayout, com.google.android.setupcompat.PartnerCustomizationLayout, com.google.android.setupcompat.internal.TemplateLayout
    public final View onInflateTemplate(LayoutInflater layoutInflater, int i) {
        Context context = getContext();
        if (i == 0) {
            i = PartnerConfigHelper.get(context).getBoolean(context, PartnerConfig.CONFIG_LOADING_LAYOUT_FULL_SCREEN_ILLUSTRATION_ENABLED, false) ? GlifLayout.isEmbeddedActivityOnePaneEnabled(context) ? isGlifExpressiveEnabled() ? R.layout.sud_glif_expressive_fullscreen_loading_embedded_template : R.layout.sud_glif_fullscreen_loading_embedded_template : isGlifExpressiveEnabled() ? R.layout.sud_glif_expressive_fullscreen_loading_template : PartnerConfigHelper.isForceTwoPaneEnabled(getContext()) ? R.layout.sud_glif_fullscreen_loading_template_two_pane : R.layout.sud_glif_fullscreen_loading_template : GlifLayout.isEmbeddedActivityOnePaneEnabled(context) ? isGlifExpressiveEnabled() ? R.layout.sud_glif_expressive_loading_embedded_template : R.layout.sud_glif_loading_embedded_template : isGlifExpressiveEnabled() ? R.layout.sud_glif_expressive_loading_template : PartnerConfigHelper.isForceTwoPaneEnabled(getContext()) ? R.layout.sud_glif_loading_template_two_pane : R.layout.sud_glif_loading_template;
        }
        return inflateTemplate(layoutInflater, R.style.SudThemeGlif_Light, i);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        String packageName;
        String action;
        String name;
        super.onMeasure(i, i2);
        if (!this.hasLogged) {
            this.hasLogged = true;
            Context context = getContext();
            Activity activity = this.activity;
            packageName = "";
            if (activity != null) {
                Intent intent = activity.getIntent();
                String packageName2 = this.activity.getPackageName();
                name = this.activity.getClass().getName();
                action = intent != null ? intent.getAction() : "";
                packageName = packageName2;
            } else if (context != null) {
                name = "";
                packageName = context.getPackageName();
                action = name;
            } else {
                action = "";
                name = action;
            }
            String str = packageName + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + name + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + action;
            LOG.w("SUWLoadingScreen: " + Integer.toHexString(str.hashCode()) + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + str);
        }
        View view = this.inflatedView;
        if (view instanceof LinearLayout) {
            updateContentPadding((LinearLayout) view);
        }
    }

    public boolean setAnimation(String str) {
        LottieAnimationView lottieAnimationViewFindLottieAnimationView = findLottieAnimationView();
        if (lottieAnimationViewFindLottieAnimationView == null) {
            return false;
        }
        lottieAnimationViewFindLottieAnimationView.setAnimation(str);
        return true;
    }

    public void setHeaderFullTextEnabled(boolean z) {
        this.isHeaderFullTextEnabled = z;
        updateHeaderHeight();
    }

    public void setIllustrationType(String str) throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        if (this.customLottieResource != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("custom illustration already applied, should not set illustration.");
            return;
        }
        if (!this.illustrationType.equals(str)) {
            this.illustrationType = str;
        }
        str.getClass();
        switch (str) {
            case "final_hold":
                this.animationConfig = LottieAnimationConfig.CONFIG_FINAL_HOLD;
                break;
            case "account":
                this.animationConfig = LottieAnimationConfig.CONFIG_ACCOUNT;
                break;
            case "update":
                this.animationConfig = LottieAnimationConfig.CONFIG_UPDATE;
                break;
            case "connection":
                this.animationConfig = LottieAnimationConfig.CONFIG_CONNECTION;
                break;
            default:
                this.animationConfig = LottieAnimationConfig.CONFIG_DEFAULT;
                break;
        }
        setLottieResource();
    }

    public final void setLottieResource() throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        ViewStub viewStub;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.sud_lottie_view);
        if (lottieAnimationView == null) {
            LOG.w("Lottie view not found, skip set resource. Wait for layout inflated.");
            return;
        }
        if (this.customLottieResource != 0) {
            try {
                LOG.atInfo("setCustom Lottie resource=" + getResources().getResourceName(this.customLottieResource));
            } catch (Exception unused) {
                LOG.atInfo("setCustom Lottie resource 0x" + Integer.toHexString(this.customLottieResource));
            }
            lottieAnimationView.setAnimation(getResources().openRawResource(this.customLottieResource), (String) null);
            lottieAnimationView.playAnimation();
            return;
        }
        ResourceEntry illustrationResourceEntry = PartnerConfigHelper.get(getContext()).getIllustrationResourceEntry(getContext(), this.animationConfig.getLottieConfig());
        if (illustrationResourceEntry == null) {
            Logger logger = LOG;
            logger.w("Can not find the resource entry for " + this.animationConfig.getLottieConfig().getResourceName());
            setLottieLayoutVisibility(8);
            setIllustrationLayoutVisibility(0);
            if (findViewById(R.id.sud_layout_progress_illustration) != null || (viewStub = (ViewStub) findViewById(R.id.sud_loading_layout_illustration_stub)) == null) {
                return;
            }
            View viewInflate = viewStub.inflate();
            this.inflatedView = viewInflate;
            if (viewInflate instanceof LinearLayout) {
                updateContentPadding((LinearLayout) viewInflate);
            }
            if (findViewById(R.id.sud_layout_progress_illustration) == null) {
                logger.atInfo("Illustration stub not inflated, skip set resource");
                return;
            }
            IllustrationVideoView illustrationVideoView = (IllustrationVideoView) findViewById(R.id.sud_progress_illustration);
            ProgressBar progressBar = (ProgressBar) findViewById(R.id.sud_progress_bar);
            ResourceEntry illustrationResourceEntry2 = PartnerConfigHelper.get(getContext()).getIllustrationResourceEntry(getContext(), this.animationConfig.getIllustrationConfig());
            if (illustrationResourceEntry2 == null) {
                progressBar.setVisibility(0);
                illustrationVideoView.setVisibility(8);
                return;
            } else {
                progressBar.setVisibility(8);
                illustrationVideoView.setVisibility(0);
                illustrationVideoView.setVideoResourceEntry(illustrationResourceEntry2);
                return;
            }
        }
        InputStream inputStreamOpenRawResource = illustrationResourceEntry.getResources().openRawResource(illustrationResourceEntry.getResourceId());
        try {
            LOG.atInfo("setAnimation " + illustrationResourceEntry.getResourceName() + " length=" + inputStreamOpenRawResource.available());
        } catch (IOException unused2) {
            LOG.w("IOException while length of " + illustrationResourceEntry.getResourceName());
        }
        lottieAnimationView.setAnimation(inputStreamOpenRawResource, (String) null);
        lottieAnimationView.playAnimation();
        setLottieLayoutVisibility(0);
        setIllustrationLayoutVisibility(8);
        LottieAnimationHelper lottieAnimationHelper = LottieAnimationHelper.get();
        Context context = getContext();
        LottieAnimationView lottieAnimationViewFindLottieAnimationView = findLottieAnimationView();
        boolean z = (getResources().getConfiguration().uiMode & 48) == 32;
        LottieAnimationConfig lottieAnimationConfig = this.animationConfig;
        PartnerConfig darkThemeCustomization = z ? lottieAnimationConfig.getDarkThemeCustomization() : lottieAnimationConfig.getLightThemeCustomization();
        lottieAnimationHelper.getClass();
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(context);
        partnerConfigHelper.getClass();
        if (darkThemeCustomization.getResourceType() != PartnerConfig.ResourceType.STRING_ARRAY) {
            Path$$ExternalSyntheticBUOutline0.m("Not a string array resource");
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            ResourceEntry resourceEntryFromKey = partnerConfigHelper.getResourceEntryFromKey(context, darkThemeCustomization.getResourceName());
            Collections.addAll(arrayList, resourceEntryFromKey.getResources().getStringArray(resourceEntryFromKey.getResourceId()));
        } catch (NullPointerException unused3) {
        }
        lottieAnimationHelper.applyColor(context, lottieAnimationViewFindLottieAnimationView, arrayList);
    }

    public final void updateContentPadding(LinearLayout linearLayout) throws Resources.NotFoundException {
        int paddingTop = linearLayout.getPaddingTop();
        int paddingLeft = linearLayout.getPaddingLeft();
        int paddingRight = linearLayout.getPaddingRight();
        int paddingBottom = linearLayout.getPaddingBottom();
        PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(getContext());
        PartnerConfig partnerConfig = PartnerConfig.CONFIG_LOADING_LAYOUT_PADDING_TOP;
        if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
            float dimension = PartnerConfigHelper.get(getContext()).getDimension(getContext(), partnerConfig, 0.0f);
            if (dimension >= 0.0f) {
                paddingTop = (int) dimension;
            }
        }
        PartnerConfigHelper partnerConfigHelper2 = PartnerConfigHelper.get(getContext());
        PartnerConfig partnerConfig2 = PartnerConfig.CONFIG_LOADING_LAYOUT_PADDING_START;
        if (partnerConfigHelper2.isPartnerConfigAvailable(partnerConfig2)) {
            float dimension2 = PartnerConfigHelper.get(getContext()).getDimension(getContext(), partnerConfig2, 0.0f);
            if (dimension2 >= 0.0f) {
                paddingLeft = (int) dimension2;
            }
        }
        PartnerConfigHelper partnerConfigHelper3 = PartnerConfigHelper.get(getContext());
        PartnerConfig partnerConfig3 = PartnerConfig.CONFIG_LOADING_LAYOUT_PADDING_END;
        if (partnerConfigHelper3.isPartnerConfigAvailable(partnerConfig3)) {
            float dimension3 = PartnerConfigHelper.get(getContext()).getDimension(getContext(), partnerConfig3, 0.0f);
            if (dimension3 >= 0.0f) {
                paddingRight = (int) dimension3;
            }
        }
        PartnerConfigHelper partnerConfigHelper4 = PartnerConfigHelper.get(getContext());
        PartnerConfig partnerConfig4 = PartnerConfig.CONFIG_LOADING_LAYOUT_PADDING_BOTTOM;
        if (partnerConfigHelper4.isPartnerConfigAvailable(partnerConfig4)) {
            float dimension4 = PartnerConfigHelper.get(getContext()).getDimension(getContext(), partnerConfig4, 0.0f);
            if (dimension4 >= 0.0f) {
                FooterBarMixin footerBarMixin = (FooterBarMixin) getMixin(FooterBarMixin.class);
                if (footerBarMixin == null || footerBarMixin.getButtonContainer() == null) {
                    paddingBottom = (int) dimension4;
                } else {
                    LinearLayout buttonContainer = footerBarMixin.getButtonContainer();
                    buttonContainer.measure(View.MeasureSpec.makeMeasureSpec(buttonContainer.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(buttonContainer.getMeasuredHeight(), 1073741824));
                    paddingBottom = ((int) dimension4) - ((int) Math.min(dimension4, buttonContainer.getMeasuredHeight()));
                }
            }
        }
        linearLayout.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public final void updateHeaderHeight() {
        View viewFindViewById = findViewById(R.id.sud_header_scroll_view);
        boolean z = findViewById(R.id.sud_landscape_content_area) == null;
        if (viewFindViewById != null) {
            PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(getContext());
            PartnerConfig partnerConfig = PartnerConfig.CONFIG_LOADING_LAYOUT_HEADER_HEIGHT;
            if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig) && z) {
                if (!this.isHeaderFullTextEnabled) {
                    viewFindViewById.getLayoutParams().height = (int) PartnerConfigHelper.get(getContext()).getDimension(getContext(), partnerConfig, 0.0f);
                    return;
                }
                viewFindViewById.getLayoutParams().height = -2;
                ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = this;
                anonymousClass2.val$headerView = viewFindViewById;
                VarHandle.storeStoreFence();
                viewTreeObserver.addOnGlobalLayoutListener(anonymousClass2);
            }
        }
    }

    public boolean setAnimation(int i) {
        LottieAnimationView lottieAnimationViewFindLottieAnimationView = findLottieAnimationView();
        if (lottieAnimationViewFindLottieAnimationView == null) {
            return false;
        }
        lottieAnimationViewFindLottieAnimationView.setAnimation(i);
        return true;
    }

    public GlifLoadingLayout(Context context, AttributeSet attributeSet) throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        super(context, attributeSet);
        this.illustrationType = "default";
        this.animationConfig = LottieAnimationConfig.CONFIG_DEFAULT;
        this.customLottieResource = 0;
        this.isHeaderFullTextEnabled = false;
        this.animationFinishListeners = new ArrayList();
        this.hasLogged = false;
        init(attributeSet, R.attr.sudLayoutTheme);
    }

    public GlifLoadingLayout(Context context, AttributeSet attributeSet, int i) throws IllegalStateException, Resources.NotFoundException, PackageManager.NameNotFoundException, IOException, SecurityException, IllegalArgumentException {
        super(context, attributeSet, i);
        this.illustrationType = "default";
        this.animationConfig = LottieAnimationConfig.CONFIG_DEFAULT;
        this.customLottieResource = 0;
        this.isHeaderFullTextEnabled = false;
        this.animationFinishListeners = new ArrayList();
        this.hasLogged = false;
        init(attributeSet, i);
    }
}
