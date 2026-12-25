package com.google.android.setupcompat;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.android.systemui.R;
import com.google.android.setupcompat.internal.LifecycleFragment;
import com.google.android.setupcompat.internal.PersistableBundles;
import com.google.android.setupcompat.internal.SetupCompatServiceInvoker;
import com.google.android.setupcompat.internal.SetupCompatServiceInvoker$$ExternalSyntheticLambda1;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.LoggingObserver;
import com.google.android.setupcompat.logging.MetricKey;
import com.google.android.setupcompat.logging.SetupMetricsLogger;
import com.google.android.setupcompat.logging.internal.FooterBarMixinMetrics;
import com.google.android.setupcompat.partnerconfig.PartnerConfig;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.template.FooterBarMixin;
import com.google.android.setupcompat.template.FooterButton;
import com.google.android.setupcompat.template.StatusBarMixin;
import com.google.android.setupcompat.template.SystemNavBarMixin;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupcompat.util.WizardManagerHelper;
import com.google.android.setupcompat.view.StatusBarBackgroundLayout;
import com.oplus.flashback.base.Repository;
import com.oplus.systemui.notification.log.OplusNotifiEventLog;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PartnerCustomizationLayout extends TemplateLayout {
    public static final Logger LOG = new Logger("PartnerCustomizationLayout");
    public Activity activity;
    public int footerBarPaddingBottom;
    FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks;
    public PersistableBundle layoutTypeBundle;
    public boolean useDynamicColor;
    public boolean useFullDynamicColorAttr;
    public boolean usePartnerResourceAttr;
    final ViewTreeObserver.OnWindowFocusChangeListener windowFocusChangeListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupcompat.PartnerCustomizationLayout$1, reason: invalid class name */
    public final class AnonymousClass1 extends FragmentManager.FragmentLifecycleCallbacks {
        public /* synthetic */ PartnerCustomizationLayout this$0;

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentAttached(Fragment fragment) {
            PartnerCustomizationLayout partnerCustomizationLayout = this.this$0;
            Logger logger = PartnerCustomizationLayout.LOG;
            if (fragment != null) {
                int id = fragment.getId();
                String resourceEntryName = id == 0 ? "" : partnerCustomizationLayout.getResources().getResourceEntryName(id);
                PartnerCustomizationLayout.LOG.atDebug("onFragmentAttached fragment name=" + fragment.getClass().getSimpleName() + ", tag=" + fragment.getTag() + ", id=" + fragment.getId() + ", name=" + resourceEntryName);
            }
            ((FooterBarMixin) partnerCustomizationLayout.getMixin(FooterBarMixin.class)).setFragmentInfo(fragment);
        }
    }

    public static void $r8$lambda$LkXYrnw5DYvjSfWXKSuSlNqcyss(PartnerCustomizationLayout partnerCustomizationLayout, boolean z) {
        SetupCompatServiceInvoker setupCompatServiceInvoker = SetupCompatServiceInvoker.get(partnerCustomizationLayout.getContext());
        String shortString = partnerCustomizationLayout.activity.getComponentName().toShortString();
        Activity activity = partnerCustomizationLayout.activity;
        Bundle bundle = new Bundle();
        bundle.putString("packageName", activity.getComponentName().getPackageName());
        bundle.putString("screenName", activity.getComponentName().getShortClassName());
        bundle.putInt(OplusNotifiEventLog.TYPE_NOTIFICATION_HASH, partnerCustomizationLayout.hashCode());
        bundle.putBoolean(Repository.FUNC_REQUEST_FOCUS, z);
        bundle.putLong("timeInMillis", System.currentTimeMillis());
        setupCompatServiceInvoker.getClass();
        try {
            ExecutorService executorService = setupCompatServiceInvoker.loggingExecutor;
            SetupCompatServiceInvoker$$ExternalSyntheticLambda1 setupCompatServiceInvoker$$ExternalSyntheticLambda1 = new SetupCompatServiceInvoker$$ExternalSyntheticLambda1();
            setupCompatServiceInvoker$$ExternalSyntheticLambda1.f$0 = setupCompatServiceInvoker;
            setupCompatServiceInvoker$$ExternalSyntheticLambda1.f$1 = shortString;
            setupCompatServiceInvoker$$ExternalSyntheticLambda1.f$2 = bundle;
            VarHandle.storeStoreFence();
            executorService.execute(setupCompatServiceInvoker$$ExternalSyntheticLambda1);
        } catch (RejectedExecutionException e) {
            SetupCompatServiceInvoker.LOG.e("Screen " + shortString + " report focus changed failed.", e);
        }
    }

    public PartnerCustomizationLayout(Context context, int i, int i2) {
        super(context);
        this.mixins = new HashMap();
        init(i, i2, null, R.attr.sucLayoutTheme);
        PartnerCustomizationLayout$$ExternalSyntheticLambda0 partnerCustomizationLayout$$ExternalSyntheticLambda0 = new PartnerCustomizationLayout$$ExternalSyntheticLambda0();
        partnerCustomizationLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowFocusChangeListener = partnerCustomizationLayout$$ExternalSyntheticLambda0;
        init$3(null, R.attr.sucLayoutTheme);
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public ViewGroup findContainer(int i) {
        if (i == 0) {
            i = R.id.suc_layout_content;
        }
        return (ViewGroup) findViewById(i);
    }

    public PersistableBundle getLayoutTypeMetrics() {
        return this.layoutTypeBundle;
    }

    public final void init$3(AttributeSet attributeSet, int i) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SucPartnerCustomizationLayout, i, 0);
        boolean z = true;
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, R$styleable.SucFooterBarMixin, i, 0);
        this.footerBarPaddingBottom = typedArrayObtainStyledAttributes2.getDimensionPixelSize(15, typedArrayObtainStyledAttributes2.getDimensionPixelSize(19, 0));
        typedArrayObtainStyledAttributes2.recycle();
        if (z2) {
            setSystemUiVisibility(1024);
        }
        Window window = this.activity.getWindow();
        StatusBarMixin statusBarMixin = new StatusBarMixin();
        statusBarMixin.partnerCustomizationLayout = this;
        View viewFindManagedViewById = findManagedViewById(R.id.suc_layout_status);
        if (viewFindManagedViewById == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("sucLayoutStatus cannot be null in StatusBarMixin");
            return;
        }
        if (viewFindManagedViewById instanceof StatusBarBackgroundLayout) {
            statusBarMixin.statusBarLayout = (StatusBarBackgroundLayout) viewFindManagedViewById;
        } else {
            statusBarMixin.linearLayout = (LinearLayout) viewFindManagedViewById;
        }
        View decorView = window.getDecorView();
        statusBarMixin.decorView = decorView;
        window.setStatusBarColor(0);
        TypedArray typedArrayObtainStyledAttributes3 = getContext().obtainStyledAttributes(attributeSet, R$styleable.SucStatusBarMixin, i, 0);
        statusBarMixin.setLightStatusBar(typedArrayObtainStyledAttributes3.getBoolean(0, (decorView.getSystemUiVisibility() & 8192) == 8192));
        statusBarMixin.setStatusBarBackground(typedArrayObtainStyledAttributes3.getDrawable(1));
        typedArrayObtainStyledAttributes3.recycle();
        VarHandle.storeStoreFence();
        registerMixin(StatusBarMixin.class, statusBarMixin);
        registerMixin(SystemNavBarMixin.class, new SystemNavBarMixin(this, this.activity.getWindow()));
        registerMixin(FooterBarMixin.class, new FooterBarMixin(this, attributeSet, i));
        SystemNavBarMixin systemNavBarMixin = (SystemNavBarMixin) getMixin(SystemNavBarMixin.class);
        PartnerCustomizationLayout partnerCustomizationLayout = systemNavBarMixin.templateLayout;
        TypedArray typedArrayObtainStyledAttributes4 = partnerCustomizationLayout.getContext().obtainStyledAttributes(attributeSet, R$styleable.SucSystemNavBarMixin, i, 0);
        systemNavBarMixin.setSystemNavBarBackground(typedArrayObtainStyledAttributes4.getColor(1, 0));
        Window window2 = systemNavBarMixin.windowOfActivity;
        if (window2 != null && (window2.getDecorView().getSystemUiVisibility() & 16) != 16) {
            z = false;
        }
        systemNavBarMixin.setLightSystemNavBar(typedArrayObtainStyledAttributes4.getBoolean(0, z));
        TypedArray typedArrayObtainStyledAttributes5 = partnerCustomizationLayout.getContext().obtainStyledAttributes(new int[]{android.R.attr.navigationBarDividerColor});
        systemNavBarMixin.setSystemNavBarDividerColor(typedArrayObtainStyledAttributes4.getColor(2, typedArrayObtainStyledAttributes5.getColor(0, 0)));
        typedArrayObtainStyledAttributes5.recycle();
        typedArrayObtainStyledAttributes4.recycle();
        this.activity.getWindow().addFlags(Integer.MIN_VALUE);
        this.activity.getWindow().clearFlags(67108864);
        this.activity.getWindow().clearFlags(134217728);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (PartnerConfigHelper.isGlifExpressiveEnabled(getContext())) {
            Logger logger = LOG;
            logger.atInfo("onApplyWindowInsets SystemWindowInsetBottom=" + windowInsets.getSystemWindowInsetBottom());
            if (windowInsets.getSystemWindowInsetBottom() >= 0) {
                logger.atDebug("NavigationBarHeight: " + windowInsets.getSystemWindowInsetBottom());
                if (PartnerConfigHelper.shouldApplyModalDialog(getContext())) {
                    return super.onApplyWindowInsets(windowInsets);
                }
                FooterBarMixin footerBarMixin = (FooterBarMixin) getMixin(FooterBarMixin.class);
                LinearLayout buttonContainer = footerBarMixin.getButtonContainer();
                View viewFindViewById = findViewById(R.id.suc_layout_status);
                PartnerConfigHelper partnerConfigHelper = PartnerConfigHelper.get(getContext());
                PartnerConfig partnerConfig = PartnerConfig.CONFIG_FOOTER_BUTTON_PADDING_BOTTOM;
                if (partnerConfigHelper.isPartnerConfigAvailable(partnerConfig)) {
                    this.footerBarPaddingBottom = (int) PartnerConfigHelper.get(getContext()).getDimension(getContext(), partnerConfig, 0.0f);
                }
                if (footerBarMixin.getButtonContainer() != null && footerBarMixin.getButtonContainer().getVisibility() != 8) {
                    buttonContainer.setPadding(buttonContainer.getPaddingLeft(), buttonContainer.getPaddingTop(), buttonContainer.getPaddingRight(), windowInsets.getSystemWindowInsetBottom() + this.footerBarPaddingBottom);
                    View viewFindViewById2 = findViewById(R.id.suc_intrinsic_size_layout);
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setPadding(viewFindViewById2.getPaddingLeft(), viewFindViewById2.getPaddingTop(), viewFindViewById2.getPaddingRight(), 0);
                    }
                    viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), 0);
                } else if (windowInsets.getSystemWindowInsetBottom() > 0) {
                    View viewFindViewById3 = findViewById(R.id.suc_intrinsic_size_layout);
                    if (viewFindViewById3 != null) {
                        logger.atDebug("intrinsicSizeView is not null");
                        viewFindViewById3.setPadding(viewFindViewById3.getPaddingLeft(), viewFindViewById3.getPaddingTop(), viewFindViewById3.getPaddingRight(), windowInsets.getSystemWindowInsetBottom() + this.footerBarPaddingBottom);
                        viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), 0);
                    } else {
                        logger.atDebug("intrinsicSizeView is null");
                        viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), windowInsets.getSystemWindowInsetBottom() + this.footerBarPaddingBottom);
                    }
                }
            }
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        android.app.FragmentManager fragmentManager;
        super.onAttachedToWindow();
        Activity activity = this.activity;
        PartnerCustomizationLayout$$ExternalSyntheticLambda1 partnerCustomizationLayout$$ExternalSyntheticLambda1 = new PartnerCustomizationLayout$$ExternalSyntheticLambda1();
        partnerCustomizationLayout$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        Logger logger = LifecycleFragment.LOG;
        LifecycleFragment lifecycleFragment = null;
        if (!WizardManagerHelper.isAnySetupWizard(activity.getIntent()) || (fragmentManager = activity.getFragmentManager()) == null || fragmentManager.isDestroyed()) {
            LifecycleFragment.LOG.atDebug("Skip attach " + activity.getClass().getSimpleName() + " because it's not in SUW flow.");
        } else {
            android.app.Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("lifecycle_monitor");
            if (fragmentFindFragmentByTag == null) {
                LifecycleFragment lifecycleFragment2 = new LifecycleFragment();
                lifecycleFragment2.setOnFragmentLifecycleChangeListener(partnerCustomizationLayout$$ExternalSyntheticLambda1);
                try {
                    fragmentManager.beginTransaction().add(lifecycleFragment2, "lifecycle_monitor").commitNow();
                    fragmentFindFragmentByTag = lifecycleFragment2;
                } catch (IllegalStateException e) {
                    LifecycleFragment.LOG.e("Error occurred when attach to Activity:" + activity.getComponentName(), e);
                }
            } else if (fragmentFindFragmentByTag instanceof LifecycleFragment) {
                LifecycleFragment.LOG.atDebug("Find an existing fragment that belongs to ".concat(activity.getClass().getSimpleName()));
            } else {
                Log.wtf("LifecycleFragment", activity.getClass().getSimpleName().concat(" Incorrect instance on lifecycle fragment."));
            }
            lifecycleFragment = (LifecycleFragment) fragmentFindFragmentByTag;
        }
        if (lifecycleFragment == null) {
            Logger logger2 = LOG;
            Activity activity2 = this.activity;
            logger2.atDebug("Unable to attach lifecycle fragment to the host activity. Activity=".concat(activity2 != null ? activity2.getClass().getSimpleName() : "null"));
        }
        if (WizardManagerHelper.isAnySetupWizard(this.activity.getIntent())) {
            getViewTreeObserver().addOnWindowFocusChangeListener(this.windowFocusChangeListener);
        }
        FooterBarMixin footerBarMixin = (FooterBarMixin) getMixin(FooterBarMixin.class);
        FooterBarMixinMetrics footerBarMixinMetrics = footerBarMixin.metrics;
        String str = "Invisible";
        footerBarMixinMetrics.primaryButtonVisibility = footerBarMixinMetrics.primaryButtonVisibility.equals("Unknown") ? footerBarMixin.isPrimaryButtonVisible() ? "Visible" : "Invisible" : footerBarMixinMetrics.primaryButtonVisibility;
        FooterBarMixinMetrics footerBarMixinMetrics2 = footerBarMixin.metrics;
        footerBarMixinMetrics2.secondaryButtonVisibility = footerBarMixinMetrics2.secondaryButtonVisibility.equals("Unknown") ? footerBarMixin.isSecondaryButtonVisible() ? "Visible" : "Invisible" : footerBarMixinMetrics2.secondaryButtonVisibility;
        FooterBarMixinMetrics footerBarMixinMetrics3 = footerBarMixin.metrics;
        boolean zIsTertiaryButtonVisible = footerBarMixin.isTertiaryButtonVisible();
        if (!footerBarMixinMetrics3.tertiaryButtonVisibility.equals("Unknown")) {
            str = footerBarMixinMetrics3.tertiaryButtonVisibility;
        } else if (zIsTertiaryButtonVisible) {
            str = "Visible";
        }
        footerBarMixinMetrics3.tertiaryButtonVisibility = str;
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public final void onBeforeTemplateInflated(AttributeSet attributeSet, int i) {
        boolean z = true;
        this.usePartnerResourceAttr = true;
        this.activity = PartnerConfigHelper.lookupActivityFromContext(getContext());
        Logger logger = LOG;
        logger.atDebug("Flag of isEnhancedSetupDesignMetricsEnabled=" + PartnerConfigHelper.isEnhancedSetupDesignMetricsEnabled(getContext()));
        if (PartnerConfigHelper.isEnhancedSetupDesignMetricsEnabled(getContext())) {
            Activity activity = this.activity;
            if (activity instanceof FragmentActivity) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                this.fragmentLifecycleCallbacks = anonymousClass1;
                ((FragmentActivity) activity).getSupportFragmentManager().mLifecycleCallbacksDispatcher.registerFragmentLifecycleCallbacks(this.fragmentLifecycleCallbacks, true);
                logger.atDebug("Register the onFragmentAttached lifecycle callbacks to ".concat(activity.getClass().getSimpleName()));
            }
        }
        boolean zIsAnySetupWizard = WizardManagerHelper.isAnySetupWizard(this.activity.getIntent());
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SucPartnerCustomizationLayout, i, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            logger.e("Attribute sucUsePartnerResource not found in " + this.activity.getComponentName());
        }
        if (!zIsAnySetupWizard && !typedArrayObtainStyledAttributes.getBoolean(2, true)) {
            z = false;
        }
        this.usePartnerResourceAttr = z;
        this.useDynamicColor = typedArrayObtainStyledAttributes.hasValue(0);
        this.useFullDynamicColorAttr = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        logger.atDebug("activity=" + this.activity.getClass().getSimpleName() + " isSetupFlow=" + zIsAnySetupWizard + " enablePartnerResourceLoading=true usePartnerResourceAttr=" + this.usePartnerResourceAttr + " useDynamicColor=" + this.useDynamicColor + " useFullDynamicColorAttr=" + this.useFullDynamicColorAttr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (WizardManagerHelper.isAnySetupWizard(this.activity.getIntent())) {
            FooterBarMixin footerBarMixin = (FooterBarMixin) getMixin(FooterBarMixin.class);
            if (footerBarMixin != null) {
                footerBarMixin.onDetachedFromWindow();
                FooterButton primaryButton = footerBarMixin.getPrimaryButton();
                FooterButton secondaryButton = footerBarMixin.getSecondaryButton();
                FooterButton tertiaryButton = footerBarMixin.getTertiaryButton();
                PersistableBundle metrics = primaryButton != null ? primaryButton.getMetrics("PrimaryFooterButton") : PersistableBundle.EMPTY;
                PersistableBundle metrics2 = secondaryButton != null ? secondaryButton.getMetrics("SecondaryFooterButton") : PersistableBundle.EMPTY;
                PersistableBundle metrics3 = tertiaryButton != null ? tertiaryButton.getMetrics("TertiaryFooterButton") : PersistableBundle.EMPTY;
                PersistableBundle persistableBundle = this.layoutTypeBundle;
                if (persistableBundle == null) {
                    persistableBundle = PersistableBundle.EMPTY;
                }
                PersistableBundle persistableBundle2 = new PersistableBundle();
                persistableBundle2.putLong("onDetachedFromWindow", System.nanoTime());
                SetupMetricsLogger.logCustomEvent(getContext(), CustomEvent.create(MetricKey.get(this.activity, "SetupCompatMetrics"), PersistableBundles.mergeBundles(footerBarMixin.getLoggingMetrics(), metrics, metrics2, metrics3, persistableBundle, persistableBundle2)));
            } else {
                LOG.w("FooterBarMixin is null");
                PersistableBundle persistableBundle3 = new PersistableBundle();
                persistableBundle3.putLong("onDetachedFromWindow", System.nanoTime());
                SetupMetricsLogger.logCustomEvent(getContext(), CustomEvent.create(MetricKey.get(this.activity, "SetupCompatMetrics"), persistableBundle3));
            }
        }
        getViewTreeObserver().removeOnWindowFocusChangeListener(this.windowFocusChangeListener);
        if (PartnerConfigHelper.isEnhancedSetupDesignMetricsEnabled(getContext())) {
            Activity activity = this.activity;
            if (activity instanceof FragmentActivity) {
                ((FragmentActivity) activity).getSupportFragmentManager().mLifecycleCallbacksDispatcher.unregisterFragmentLifecycleCallbacks(this.fragmentLifecycleCallbacks);
            }
        }
    }

    @Override // com.google.android.setupcompat.internal.TemplateLayout
    public View onInflateTemplate(LayoutInflater layoutInflater, int i) {
        if (i == 0) {
            i = R.layout.partner_customization_layout;
        }
        return inflateTemplate(layoutInflater, 0, i);
    }

    public void setLayoutTypeMetrics(PersistableBundle persistableBundle) {
        this.layoutTypeBundle = persistableBundle;
    }

    public void setLoggingObserver(LoggingObserver loggingObserver) {
        new LoggingObserver.SetupCompatUiEvent.LayoutInflatedEvent(this);
        loggingObserver.log();
        ((FooterBarMixin) getMixin(FooterBarMixin.class)).setLoggingObserver(loggingObserver);
    }

    public final boolean shouldApplyDynamicColor() {
        if (PartnerConfigHelper.get(getContext()).isAvailable()) {
            return this.useDynamicColor || PartnerConfigHelper.isSetupWizardDynamicColorEnabled(getContext());
        }
        return false;
    }

    public final boolean shouldApplyPartnerResource() {
        return this.usePartnerResourceAttr && PartnerConfigHelper.get(getContext()).isAvailable();
    }

    public final boolean useFullDynamicColor() {
        if (shouldApplyDynamicColor()) {
            return this.useFullDynamicColorAttr || PartnerConfigHelper.isSetupWizardFullDynamicColorEnabled(getContext());
        }
        return false;
    }

    public PartnerCustomizationLayout(Context context) {
        this(context, 0, 0);
    }

    public PartnerCustomizationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        PartnerCustomizationLayout$$ExternalSyntheticLambda0 partnerCustomizationLayout$$ExternalSyntheticLambda0 = new PartnerCustomizationLayout$$ExternalSyntheticLambda0();
        partnerCustomizationLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowFocusChangeListener = partnerCustomizationLayout$$ExternalSyntheticLambda0;
        init$3(attributeSet, R.attr.sucLayoutTheme);
    }

    public PartnerCustomizationLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        PartnerCustomizationLayout$$ExternalSyntheticLambda0 partnerCustomizationLayout$$ExternalSyntheticLambda0 = new PartnerCustomizationLayout$$ExternalSyntheticLambda0();
        partnerCustomizationLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowFocusChangeListener = partnerCustomizationLayout$$ExternalSyntheticLambda0;
        init$3(attributeSet, i);
    }
}
