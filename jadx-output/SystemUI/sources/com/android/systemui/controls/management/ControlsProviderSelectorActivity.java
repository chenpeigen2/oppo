package com.android.systemui.controls.management;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowInsetsController;
import android.widget.Button;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import androidx.activity.ComponentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.settingslib.oplus.IntentUtils;
import com.android.systemui.R;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.panels.AuthorizedPanelsRepository;
import com.android.systemui.controls.ui.ControlsActivity;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ControlsProviderSelectorActivity extends ComponentActivity implements ControlsManagementActivity {
    public static final String BACK_SHOULD_EXIT = "back_should_exit";
    public static final Companion Companion = new Companion();
    private static final String TAG = "ControlsProviderSelectorActivity";
    private final AuthorizedPanelsRepository authorizedPanelsRepository;
    private final Executor backExecutor;
    public boolean backShouldExit;
    private final ControlsController controlsController;
    private Dialog dialog;
    private final Executor executor;
    private final ControlsListingController listingController;
    private final OnBackInvokedCallback mOnBackInvokedCallback;
    private final PanelConfirmationDialogFactory panelConfirmationDialogFactory;
    public RecyclerView recyclerView;
    private final UserTracker userTracker;
    private final UserTracker.Callback userTrackerCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlsProviderSelectorActivity$onAppSelected$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ CharSequence $appName;
        public /* synthetic */ ControlsServiceInfo $serviceInfo;
        public /* synthetic */ ControlsProviderSelectorActivity this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                this.this$0.authorizedPanelsRepository.addAuthorizedPanels(SetsKt__SetsJVMKt.setOf(this.$serviceInfo.componentName.getPackageName()));
                this.this$0.controlsController.setPreferredSelection(new SelectedItem.PanelItem(this.$appName, this.$serviceInfo.componentName));
                this.this$0.animateExitAndFinish$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
                ControlsProviderSelectorActivity controlsProviderSelectorActivity = this.this$0;
                controlsProviderSelectorActivity.startActivity(new Intent(controlsProviderSelectorActivity.getApplicationContext(), (Class<?>) ControlsActivity.class), ActivityOptions.makeSceneTransitionAnimation(controlsProviderSelectorActivity, new Pair[0]).toBundle());
            }
            this.this$0.dialog = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlsProviderSelectorActivity$onStart$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final /* synthetic */ class C13071 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((ControlsProviderSelectorActivity) this.receiver).onAppSelected((ControlsServiceInfo) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlsProviderSelectorActivity$onStart$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Integer.valueOf(((ControlsController) this.receiver).countFavoritesForComponent((ComponentName) obj));
        }
    }

    public ControlsProviderSelectorActivity(Executor executor, Executor executor2, ControlsListingController controlsListingController, ControlsController controlsController, UserTracker userTracker, AuthorizedPanelsRepository authorizedPanelsRepository, PanelConfirmationDialogFactory panelConfirmationDialogFactory) {
        this.executor = executor;
        this.backExecutor = executor2;
        this.listingController = controlsListingController;
        this.controlsController = controlsController;
        this.userTracker = userTracker;
        this.authorizedPanelsRepository = authorizedPanelsRepository;
        this.panelConfirmationDialogFactory = panelConfirmationDialogFactory;
        ControlsProviderSelectorActivity$userTrackerCallback$1 controlsProviderSelectorActivity$userTrackerCallback$1 = new ControlsProviderSelectorActivity$userTrackerCallback$1();
        controlsProviderSelectorActivity$userTrackerCallback$1.this$0 = this;
        controlsProviderSelectorActivity$userTrackerCallback$1.startingUser = controlsListingController.getCurrentUserId();
        VarHandle.storeStoreFence();
        this.userTrackerCallback = controlsProviderSelectorActivity$userTrackerCallback$1;
        ControlsProviderSelectorActivity$mOnBackInvokedCallback$1 controlsProviderSelectorActivity$mOnBackInvokedCallback$1 = new ControlsProviderSelectorActivity$mOnBackInvokedCallback$1();
        controlsProviderSelectorActivity$mOnBackInvokedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnBackInvokedCallback = controlsProviderSelectorActivity$mOnBackInvokedCallback$1;
    }

    public void animateExitAndFinish$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.controls_management_root);
        ControlsProviderSelectorActivity$animateExitAndFinish$1 controlsProviderSelectorActivity$animateExitAndFinish$1 = new ControlsProviderSelectorActivity$animateExitAndFinish$1();
        controlsProviderSelectorActivity$animateExitAndFinish$1.this$0 = this;
        VarHandle.storeStoreFence();
        ControlsAnimations.exitAnimation(viewGroup, controlsProviderSelectorActivity$animateExitAndFinish$1).start();
    }

    @Override // com.android.systemui.controls.management.ControlsManagementActivity
    public Activity getActivity() {
        return this;
    }

    public final void onAppSelected(ControlsServiceInfo controlsServiceInfo) {
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.cancel();
        }
        if (controlsServiceInfo.getPanelActivity() == null) {
            ComponentName componentName = controlsServiceInfo.componentName;
            Executor executor = this.executor;
            ControlsProviderSelectorActivity$launchFavoritingActivity$1 controlsProviderSelectorActivity$launchFavoritingActivity$1 = new ControlsProviderSelectorActivity$launchFavoritingActivity$1();
            controlsProviderSelectorActivity$launchFavoritingActivity$1.$component = componentName;
            controlsProviderSelectorActivity$launchFavoritingActivity$1.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(controlsProviderSelectorActivity$launchFavoritingActivity$1);
            return;
        }
        CharSequence charSequenceLoadLabel = controlsServiceInfo.loadLabel();
        if (charSequenceLoadLabel == null) {
            charSequenceLoadLabel = "";
        }
        PanelConfirmationDialogFactory panelConfirmationDialogFactory = this.panelConfirmationDialogFactory;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$serviceInfo = controlsServiceInfo;
        anonymousClass1.$appName = charSequenceLoadLabel;
        VarHandle.storeStoreFence();
        Dialog dialogCreateConfirmationDialog = panelConfirmationDialogFactory.createConfirmationDialog(this, charSequenceLoadLabel, anonymousClass1);
        dialogCreateConfirmationDialog.show();
        this.dialog = dialogCreateConfirmationDialog;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (!this.backShouldExit) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(getApplicationContext(), (Class<?>) ControlsActivity.class));
            startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle());
        }
        animateExitAndFinish$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.controls_management);
        updateStatusBarAppearance();
        getLifecycle().addObserver(ControlsAnimations.INSTANCE.observerForAnimations((ViewGroup) requireViewById(R.id.controls_management_root), getWindow(), getIntent(), true));
        ControlsManagementActivityKt.applyInsets(this, R.id.controls_management_root);
        ViewStub viewStub = (ViewStub) requireViewById(R.id.stub);
        viewStub.setLayoutResource(R.layout.controls_management_apps);
        viewStub.inflate();
        RecyclerView recyclerView = (RecyclerView) requireViewById(R.id.list);
        this.recyclerView = recyclerView;
        if (recyclerView == null) {
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        TextView textView = (TextView) requireViewById(R.id.title);
        textView.setText(textView.getResources().getText(R.string.controls_providers_title));
        Button button = (Button) requireViewById(R.id.other_apps);
        button.setVisibility(0);
        button.setText(android.R.string.cancel);
        button.setTextColor(button.getResources().getColor(R.color.coui_color_secondary_neutral));
        ControlsProviderSelectorActivity$onCreate$3$1 controlsProviderSelectorActivity$onCreate$3$1 = new ControlsProviderSelectorActivity$onCreate$3$1();
        controlsProviderSelectorActivity$onCreate$3$1.this$0 = this;
        VarHandle.storeStoreFence();
        button.setOnClickListener(controlsProviderSelectorActivity$onCreate$3$1);
        requireViewById(R.id.done).setVisibility(8);
        this.backShouldExit = IntentUtils.getBooleanExtra(BACK_SHOULD_EXIT, getIntent(), false);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.userTracker.removeCallback(this.userTrackerCallback);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        updateStatusBarAppearance();
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.userTracker.addCallback(this.userTrackerCallback, this.executor);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            recyclerView = null;
        }
        recyclerView.setAlpha(0.0f);
        RecyclerView recyclerView2 = this.recyclerView;
        RecyclerView recyclerView3 = recyclerView2 == null ? null : recyclerView2;
        RecyclerView.Adapter appAdapter = new AppAdapter(this.backExecutor, this.executor, getLifecycle(), this.listingController, LayoutInflater.from(this), new C13071(1, this, ControlsProviderSelectorActivity.class, "onAppSelected", "onAppSelected(Lcom/android/systemui/controls/ControlsServiceInfo;)V", 0), new FavoritesRenderer(getResources(), new AnonymousClass2(1, this.controlsController, ControlsController.class, "countFavoritesForComponent", "countFavoritesForComponent(Landroid/content/ComponentName;)I", 0)), getResources(), this.authorizedPanelsRepository.getAuthorizedPanels());
        ControlsProviderSelectorActivity$onStart$3$1 controlsProviderSelectorActivity$onStart$3$1 = new ControlsProviderSelectorActivity$onStart$3$1();
        controlsProviderSelectorActivity$onStart$3$1.this$0 = this;
        VarHandle.storeStoreFence();
        appAdapter.registerAdapterDataObserver(controlsProviderSelectorActivity$onStart$3$1);
        recyclerView3.setAdapter(appAdapter);
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.mOnBackInvokedCallback);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.userTracker.removeCallback(this.userTrackerCallback);
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mOnBackInvokedCallback);
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public final void updateStatusBarAppearance() {
        boolean z = (getResources().getConfiguration().uiMode & 48) == 32;
        WindowInsetsController insetsController = getWindow().getInsetsController();
        if (insetsController != null) {
            insetsController.setSystemBarsAppearance(z ? 0 : 8, 8);
        }
    }
}
