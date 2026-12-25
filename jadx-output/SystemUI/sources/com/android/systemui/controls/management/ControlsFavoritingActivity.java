package com.android.systemui.controls.management;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import androidx.activity.ComponentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.android.systemui.Prefs;
import com.android.systemui.R;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.TooltipManager;
import com.android.systemui.controls.controller.ControlInfo;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.ui.ControlsActivity;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.utils.SafeIconLoader;
import java.lang.invoke.VarHandle;
import java.text.Collator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ControlsFavoritingActivity extends ComponentActivity implements ControlsManagementActivity {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_APP = "extra_app_label";
    public static final String EXTRA_SINGLE_STRUCTURE = "extra_single_structure";
    public static final String EXTRA_SOURCE = "extra_source";
    public static final String EXTRA_STRUCTURE = "extra_structure";
    private static final String EXTRA_TRANSITION_ALPHA = "extra_transition_alpha";
    private static final String TAG = "ControlsFavoritingActivity";
    private static final String TOOLTIP_PREFS_KEY = "ControlsStructureSwipeTooltipCount";
    private CharSequence appName;
    private Runnable cancelLoadRunnable;
    public ControlsFavoritingActivity$onCreate$$inlined$compareBy$1 comparator;
    private ComponentName component;
    private final ControlsControllerImpl controller;
    private final ControlsListingController controlsListingController;
    private final ControlsFavoritingActivity$controlsModelCallback$1 controlsModelCallback;
    public View doneButton;
    private final Executor executor;
    public boolean isPagerLoaded;
    private List<StructureContainer> listOfStructures = CollectionsKt__CollectionsKt.emptyList();
    private final OnBackInvokedCallback mOnBackInvokedCallback;
    private TooltipManager mTooltipManager;
    public byte openSource;
    public ManagementPageIndicator pageIndicator;
    public boolean playTransitionAlphaConfigChanged;
    public Button rearrangeButton;
    private final SafeIconLoader.Factory safeIconLoaderFactory;
    public TextView statusText;
    private CharSequence structureExtra;
    public ViewPager2 structurePager;
    public TextView subtitleView;
    public TextView titleView;
    private final UserTracker userTracker;
    private final UserTracker.Callback userTrackerCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public static Unit $r8$lambda$hlzzFiybiZDDHIYHM5yM5vfIDow(ControlsFavoritingActivity controlsFavoritingActivity, int i) {
        TooltipManager tooltipManager;
        if (i != 0 && (tooltipManager = controlsFavoritingActivity.mTooltipManager) != null) {
            tooltipManager.hide(true);
        }
        return Unit.INSTANCE;
    }

    public ControlsFavoritingActivity(Executor executor, ControlsControllerImpl controlsControllerImpl, UserTracker userTracker, SafeIconLoader.Factory factory, ControlsListingController controlsListingController) {
        this.executor = executor;
        this.controller = controlsControllerImpl;
        this.userTracker = userTracker;
        this.safeIconLoaderFactory = factory;
        this.controlsListingController = controlsListingController;
        ControlsFavoritingActivity$userTrackerCallback$1 controlsFavoritingActivity$userTrackerCallback$1 = new ControlsFavoritingActivity$userTrackerCallback$1();
        controlsFavoritingActivity$userTrackerCallback$1.this$0 = this;
        controlsFavoritingActivity$userTrackerCallback$1.startingUser = controlsControllerImpl.getCurrentUserId();
        VarHandle.storeStoreFence();
        this.userTrackerCallback = controlsFavoritingActivity$userTrackerCallback$1;
        ControlsFavoritingActivity$mOnBackInvokedCallback$1 controlsFavoritingActivity$mOnBackInvokedCallback$1 = new ControlsFavoritingActivity$mOnBackInvokedCallback$1();
        controlsFavoritingActivity$mOnBackInvokedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnBackInvokedCallback = controlsFavoritingActivity$mOnBackInvokedCallback$1;
        ControlsFavoritingActivity$controlsModelCallback$1 controlsFavoritingActivity$controlsModelCallback$1 = new ControlsFavoritingActivity$controlsModelCallback$1();
        controlsFavoritingActivity$controlsModelCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.controlsModelCallback = controlsFavoritingActivity$controlsModelCallback$1;
    }

    public static final void access$saveFavorites(ControlsFavoritingActivity controlsFavoritingActivity) {
        for (StructureContainer structureContainer : controlsFavoritingActivity.listOfStructures) {
            List<ControlInfo> favorites = structureContainer.getModel().getFavorites();
            ControlsControllerImpl controlsControllerImpl = controlsFavoritingActivity.controller;
            ComponentName componentName = controlsFavoritingActivity.component;
            componentName.getClass();
            controlsControllerImpl.replaceFavoritesForStructure(new StructureInfo(componentName, structureContainer.getStructureName(), favorites));
        }
    }

    private final boolean getFromEditing() {
        return this.openSource == 2;
    }

    private final boolean getFromProviderSelector() {
        return this.openSource == 1;
    }

    public void animateExitAndFinish$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.controls_management_root);
        ControlsFavoritingActivity$animateExitAndFinish$1 controlsFavoritingActivity$animateExitAndFinish$1 = new ControlsFavoritingActivity$animateExitAndFinish$1();
        controlsFavoritingActivity$animateExitAndFinish$1.this$0 = this;
        VarHandle.storeStoreFence();
        ControlsAnimations.exitAnimation(viewGroup, controlsFavoritingActivity$animateExitAndFinish$1).start();
    }

    @Override // com.android.systemui.controls.management.ControlsManagementActivity
    public Activity getActivity() {
        return this;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (getFromEditing()) {
            animateExitAndFinish$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        }
        if (!getFromProviderSelector()) {
            startActivity(new Intent(getApplicationContext(), (Class<?>) ControlsActivity.class), ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle());
        }
        animateExitAndFinish$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TooltipManager tooltipManager = this.mTooltipManager;
        if (tooltipManager != null) {
            tooltipManager.hide(false);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        int i = 0;
        Collator collator = Collator.getInstance(getResources().getConfiguration().getLocales().get(0));
        collator.getClass();
        ControlsFavoritingActivity$onCreate$$inlined$compareBy$1 controlsFavoritingActivity$onCreate$$inlined$compareBy$1 = new ControlsFavoritingActivity$onCreate$$inlined$compareBy$1();
        controlsFavoritingActivity$onCreate$$inlined$compareBy$1.$comparator = collator;
        VarHandle.storeStoreFence();
        this.comparator = controlsFavoritingActivity$onCreate$$inlined$compareBy$1;
        this.appName = getIntent().getCharSequenceExtra("extra_app_label");
        this.structureExtra = getIntent().getCharSequenceExtra("extra_structure");
        this.component = (ComponentName) getIntent().getParcelableExtra("android.intent.extra.COMPONENT_NAME");
        this.openSource = getIntent().getByteExtra(EXTRA_SOURCE, (byte) 0);
        setContentView(R.layout.controls_management);
        ControlsManagementActivityKt.applyInsets(this, R.id.controls_management_root);
        getLifecycle().addObserver(ControlsAnimations.INSTANCE.observerForAnimations((ViewGroup) requireViewById(R.id.controls_management_root), getWindow(), getIntent(), true));
        ViewStub viewStub = (ViewStub) requireViewById(R.id.stub);
        viewStub.setLayoutResource(R.layout.controls_management_favorites);
        viewStub.inflate();
        this.statusText = (TextView) requireViewById(R.id.status_message);
        if (Prefs.getInt(getApplicationContext(), TOOLTIP_PREFS_KEY, 0) < 2) {
            TextView textView = this.statusText;
            if (textView == null) {
                textView = null;
            }
            TooltipManager tooltipManager = new TooltipManager(textView.getContext(), TOOLTIP_PREFS_KEY, 2, true);
            this.mTooltipManager = tooltipManager;
            addContentView(tooltipManager.getLayout(), new FrameLayout.LayoutParams(-2, -2, 51));
        }
        ManagementPageIndicator managementPageIndicator = (ManagementPageIndicator) requireViewById(R.id.structure_page_indicator);
        ControlsFavoritingActivity$$ExternalSyntheticLambda0 controlsFavoritingActivity$$ExternalSyntheticLambda0 = new ControlsFavoritingActivity$$ExternalSyntheticLambda0();
        controlsFavoritingActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        managementPageIndicator.setVisibilityListener(controlsFavoritingActivity$$ExternalSyntheticLambda0);
        this.pageIndicator = managementPageIndicator;
        CharSequence text = this.structureExtra;
        if (text == null && (text = this.appName) == null) {
            text = getResources().getText(R.string.controls_favorite_default_title);
        }
        TextView textView2 = (TextView) requireViewById(R.id.title);
        textView2.setText(text);
        this.titleView = textView2;
        TextView textView3 = (TextView) requireViewById(R.id.subtitle);
        textView3.setText(textView3.getResources().getText(R.string.controls_favorite_subtitle));
        this.subtitleView = textView3;
        ViewPager2 viewPager2 = (ViewPager2) requireViewById(R.id.structure_pager);
        this.structurePager = viewPager2;
        ViewPager2 viewPager22 = viewPager2 != null ? viewPager2 : null;
        ControlsFavoritingActivity$bindViews$5 controlsFavoritingActivity$bindViews$5 = new ControlsFavoritingActivity$bindViews$5(i);
        controlsFavoritingActivity$bindViews$5.this$0 = this;
        VarHandle.storeStoreFence();
        viewPager22.registerOnPageChangeCallback(controlsFavoritingActivity$bindViews$5);
        Button button = (Button) requireViewById(R.id.rearrange);
        button.setText(getFromEditing() ? getString(R.string.controls_favorite_back_to_editing) : getString(R.string.controls_favorite_rearrange_button));
        button.setEnabled(false);
        button.setVisibility(0);
        ControlsFavoritingActivity$bindButtons$1$1 controlsFavoritingActivity$bindButtons$1$1 = new ControlsFavoritingActivity$bindButtons$1$1();
        controlsFavoritingActivity$bindButtons$1$1.this$0 = this;
        controlsFavoritingActivity$bindButtons$1$1.$this_apply = button;
        VarHandle.storeStoreFence();
        button.setOnClickListener(controlsFavoritingActivity$bindButtons$1$1);
        this.rearrangeButton = button;
        View viewRequireViewById = requireViewById(R.id.done);
        Button button2 = (Button) viewRequireViewById;
        button2.setEnabled(false);
        ControlsFavoritingActivity$bindButtons$2$1 controlsFavoritingActivity$bindButtons$2$1 = new ControlsFavoritingActivity$bindButtons$2$1();
        controlsFavoritingActivity$bindButtons$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(controlsFavoritingActivity$bindButtons$2$1);
        this.doneButton = viewRequireViewById;
        if (bundle != null) {
            this.playTransitionAlphaConfigChanged = bundle.getBoolean(EXTRA_TRANSITION_ALPHA, false);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Runnable runnable = this.cancelLoadRunnable;
        if (runnable != null) {
            runnable.run();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        TooltipManager tooltipManager = this.mTooltipManager;
        if (tooltipManager != null) {
            tooltipManager.hide(false);
        }
    }

    @Override // android.app.Activity
    public final void onResume() throws Resources.NotFoundException {
        Object next;
        String packageName;
        ServiceInfo serviceInfo;
        ApplicationInfo applicationInfo;
        super.onResume();
        if (this.isPagerLoaded) {
            return;
        }
        ViewPager2 viewPager2 = this.structurePager;
        if (viewPager2 == null) {
            viewPager2 = null;
        }
        viewPager2.setAlpha(0.0f);
        ManagementPageIndicator managementPageIndicator = this.pageIndicator;
        if (managementPageIndicator == null) {
            managementPageIndicator = null;
        }
        managementPageIndicator.setAlpha(0.0f);
        Iterator<T> it = this.controlsListingController.getCurrentServices().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((ControlsServiceInfo) next).componentName, this.component)) {
                    break;
                }
            }
        }
        ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) next;
        int i = (controlsServiceInfo == null || (serviceInfo = controlsServiceInfo.getServiceInfo()) == null || (applicationInfo = serviceInfo.applicationInfo) == null) ? -1 : applicationInfo.uid;
        ComponentName componentName = getComponentName();
        if (componentName == null || (packageName = componentName.getPackageName()) == null) {
            packageName = "";
        }
        SafeIconLoader safeIconLoaderCreate = this.safeIconLoaderFactory.create(i, packageName, this.userTracker.getUserId());
        ViewPager2 viewPager22 = this.structurePager;
        if (viewPager22 == null) {
            viewPager22 = null;
        }
        viewPager22.setAdapter(new StructureAdapter(CollectionsKt__CollectionsKt.emptyList(), this.userTracker.getUserId(), safeIconLoaderCreate));
        ControlsFavoritingActivity$bindViews$5 controlsFavoritingActivity$bindViews$5 = new ControlsFavoritingActivity$bindViews$5(1);
        controlsFavoritingActivity$bindViews$5.this$0 = this;
        VarHandle.storeStoreFence();
        viewPager22.registerOnPageChangeCallback(controlsFavoritingActivity$bindViews$5);
        ComponentName componentName2 = this.component;
        if (componentName2 != null) {
            TextView textView = this.statusText;
            (textView != null ? textView : null).setText(getResources().getText(android.R.string.miniresolver_use_work_browser));
            CharSequence text = getResources().getText(R.string.controls_favorite_other_zone_header);
            ControlsControllerImpl controlsControllerImpl = this.controller;
            ControlsFavoritingActivity$loadControls$1$1 controlsFavoritingActivity$loadControls$1$1 = new ControlsFavoritingActivity$loadControls$1$1();
            controlsFavoritingActivity$loadControls$1$1.this$0 = this;
            controlsFavoritingActivity$loadControls$1$1.$componentName = componentName2;
            controlsFavoritingActivity$loadControls$1$1.$emptyZoneString = text;
            VarHandle.storeStoreFence();
            ControlsFavoritingActivity$loadControls$1$2 controlsFavoritingActivity$loadControls$1$2 = new ControlsFavoritingActivity$loadControls$1$2();
            controlsFavoritingActivity$loadControls$1$2.this$0 = this;
            VarHandle.storeStoreFence();
            controlsControllerImpl.loadForComponent(componentName2, controlsFavoritingActivity$loadControls$1$1, controlsFavoritingActivity$loadControls$1$2);
        }
        this.isPagerLoaded = true;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(EXTRA_TRANSITION_ALPHA, true);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.userTracker.addCallback(this.userTrackerCallback, this.executor);
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.mOnBackInvokedCallback);
        if (this.playTransitionAlphaConfigChanged) {
            ControlsAnimations.INSTANCE.ensureViewTransitionAlpha(requireViewById(R.id.controls_management_root));
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.userTracker.removeCallback(this.userTrackerCallback);
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mOnBackInvokedCallback);
    }
}
