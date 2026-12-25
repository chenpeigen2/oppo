package com.android.systemui.controls.management;

import android.app.Activity;
import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import androidx.activity.ComponentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.CustomIconCache;
import com.android.systemui.controls.controller.ControlInfo;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.utils.SafeIconLoader;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ControlsEditingActivity extends ComponentActivity implements ControlsManagementActivity {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_APP = "extra_app_label";
    public static final String EXTRA_FROM_FAVORITING = "extra_from_favoriting";
    public static final String EXTRA_STRUCTURE = "extra_structure";
    private static final String TAG = "ControlsEditingActivity";
    public ComponentName component;
    private final ControlsControllerImpl controller;
    private final ControlsListingController controlsListingController;
    private final CustomIconCache customIconCache;
    private final ControlsEditingActivity$favoritesModelCallback$1 favoritesModelCallback;
    public boolean isFromFavoriting;
    private final OnBackInvokedCallback mOnBackInvokedCallback;
    private final Executor mainExecutor;
    public FavoritesModel model;
    private final SafeIconLoader.Factory safeIconLoaderFactory;
    public View saveButton;
    public CharSequence structure;
    public TextView subtitle;
    private final UserTracker userTracker;
    private final UserTracker.Callback userTrackerCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.management.ControlsEditingActivity$animateExitAndFinish$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ControlsEditingActivity this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.finish();
        }
    }

    public ControlsEditingActivity(Executor executor, ControlsControllerImpl controlsControllerImpl, UserTracker userTracker, CustomIconCache customIconCache, ControlsListingController controlsListingController, SafeIconLoader.Factory factory) {
        this.mainExecutor = executor;
        this.controller = controlsControllerImpl;
        this.userTracker = userTracker;
        this.customIconCache = customIconCache;
        this.controlsListingController = controlsListingController;
        this.safeIconLoaderFactory = factory;
        ControlsEditingActivity$userTrackerCallback$1 controlsEditingActivity$userTrackerCallback$1 = new ControlsEditingActivity$userTrackerCallback$1();
        controlsEditingActivity$userTrackerCallback$1.this$0 = this;
        controlsEditingActivity$userTrackerCallback$1.startingUser = controlsControllerImpl.getCurrentUserId();
        VarHandle.storeStoreFence();
        this.userTrackerCallback = controlsEditingActivity$userTrackerCallback$1;
        ControlsEditingActivity$mOnBackInvokedCallback$1 controlsEditingActivity$mOnBackInvokedCallback$1 = new ControlsEditingActivity$mOnBackInvokedCallback$1();
        controlsEditingActivity$mOnBackInvokedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnBackInvokedCallback = controlsEditingActivity$mOnBackInvokedCallback$1;
        ControlsEditingActivity$favoritesModelCallback$1 controlsEditingActivity$favoritesModelCallback$1 = new ControlsEditingActivity$favoritesModelCallback$1();
        controlsEditingActivity$favoritesModelCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.favoritesModelCallback = controlsEditingActivity$favoritesModelCallback$1;
    }

    public static final void access$saveFavorites(ControlsEditingActivity controlsEditingActivity) {
        ControlsControllerImpl controlsControllerImpl = controlsEditingActivity.controller;
        ComponentName componentName = controlsEditingActivity.component;
        if (componentName == null) {
            componentName = null;
        }
        CharSequence charSequence = controlsEditingActivity.structure;
        if (charSequence == null) {
            charSequence = null;
        }
        FavoritesModel favoritesModel = controlsEditingActivity.model;
        controlsControllerImpl.replaceFavoritesForStructure(new StructureInfo(componentName, charSequence, (favoritesModel != null ? favoritesModel : null).getFavorites()));
    }

    public final void animateExitAndFinish() {
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.controls_management_root);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ControlsAnimations.exitAnimation(viewGroup, anonymousClass1).start();
    }

    @Override // com.android.systemui.controls.management.ControlsManagementActivity
    public Activity getActivity() {
        return this;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        animateExitAndFinish();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ComponentName componentName = (ComponentName) getIntent().getParcelableExtra("android.intent.extra.COMPONENT_NAME");
        if (componentName != null) {
            this.component = componentName;
        } else {
            finish();
        }
        this.isFromFavoriting = getIntent().getBooleanExtra(EXTRA_FROM_FAVORITING, false);
        CharSequence charSequenceExtra = getIntent().getCharSequenceExtra("extra_structure");
        if (charSequenceExtra != null) {
            this.structure = charSequenceExtra;
        } else {
            finish();
        }
        setContentView(R.layout.controls_management);
        ControlsManagementActivityKt.applyInsets(this, R.id.controls_management_root);
        getLifecycle().addObserver(ControlsAnimations.INSTANCE.observerForAnimations((ViewGroup) requireViewById(R.id.controls_management_root), getWindow(), getIntent(), true));
        ViewStub viewStub = (ViewStub) requireViewById(R.id.stub);
        viewStub.setLayoutResource(R.layout.controls_management_editing);
        viewStub.inflate();
        TextView textView = (TextView) requireViewById(R.id.title);
        CharSequence charSequence = this.structure;
        if (charSequence == null) {
            charSequence = null;
        }
        textView.setText(charSequence);
        CharSequence charSequence2 = this.structure;
        setTitle(charSequence2 != null ? charSequence2 : null);
        TextView textView2 = (TextView) requireViewById(R.id.subtitle);
        textView2.setText(R.string.controls_favorite_rearrange);
        this.subtitle = textView2;
        Button button = (Button) requireViewById(R.id.addControls);
        button.setEnabled(true);
        button.setVisibility(0);
        ControlsEditingActivity$bindButtons$1$1 controlsEditingActivity$bindButtons$1$1 = new ControlsEditingActivity$bindButtons$1$1();
        controlsEditingActivity$bindButtons$1$1.this$0 = this;
        controlsEditingActivity$bindButtons$1$1.$this_apply = button;
        VarHandle.storeStoreFence();
        button.setOnClickListener(controlsEditingActivity$bindButtons$1$1);
        View viewRequireViewById = requireViewById(R.id.done);
        Button button2 = (Button) viewRequireViewById;
        button2.setEnabled(this.isFromFavoriting);
        button2.setText(R.string.save);
        ControlsEditingActivity$bindButtons$2$1 controlsEditingActivity$bindButtons$2$1 = new ControlsEditingActivity$bindButtons$2$1();
        controlsEditingActivity$bindButtons$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(controlsEditingActivity$bindButtons$2$1);
        this.saveButton = viewRequireViewById;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.userTracker.removeCallback(this.userTrackerCallback);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onStart() throws Resources.NotFoundException {
        Object next;
        ServiceInfo serviceInfo;
        ApplicationInfo applicationInfo;
        super.onStart();
        ControlsControllerImpl controlsControllerImpl = this.controller;
        ComponentName componentName = this.component;
        if (componentName == null) {
            componentName = null;
        }
        CharSequence charSequence = this.structure;
        if (charSequence == null) {
            charSequence = null;
        }
        List<ControlInfo> favoritesForStructure = controlsControllerImpl.getFavoritesForStructure(componentName, charSequence);
        CustomIconCache customIconCache = this.customIconCache;
        ComponentName componentName2 = this.component;
        if (componentName2 == null) {
            componentName2 = null;
        }
        this.model = new FavoritesModel(customIconCache, componentName2, favoritesForStructure, this.favoritesModelCallback);
        float f = getResources().getFloat(R.dimen.control_card_elevation);
        RecyclerView recyclerView = (RecyclerView) requireViewById(R.id.list);
        recyclerView.setAlpha(0.0f);
        Iterator<T> it = this.controlsListingController.getCurrentServices().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ComponentName componentName3 = ((ControlsServiceInfo) next).componentName;
            ComponentName componentName4 = this.component;
            if (componentName4 == null) {
                componentName4 = null;
            }
            if (Intrinsics.areEqual(componentName3, componentName4)) {
                break;
            }
        }
        ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) next;
        int i = (controlsServiceInfo == null || (serviceInfo = controlsServiceInfo.getServiceInfo()) == null || (applicationInfo = serviceInfo.applicationInfo) == null) ? -1 : applicationInfo.uid;
        ComponentName componentName5 = this.component;
        if (componentName5 == null) {
            componentName5 = null;
        }
        final ControlAdapter controlAdapter = new ControlAdapter(f, this.userTracker.getUserId(), this.safeIconLoaderFactory.create(i, componentName5.getPackageName(), this.userTracker.getUserId()));
        ControlsEditingActivity$setUpList$adapter$1$1 controlsEditingActivity$setUpList$adapter$1$1 = new ControlsEditingActivity$setUpList$adapter$1$1();
        controlsEditingActivity$setUpList$adapter$1$1.$recyclerView = recyclerView;
        VarHandle.storeStoreFence();
        controlAdapter.registerAdapterDataObserver(controlsEditingActivity$setUpList$adapter$1$1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.controls_card_margin);
        MarginItemDecorator marginItemDecorator = new MarginItemDecorator(dimensionPixelSize, dimensionPixelSize);
        final int iFindMaxColumns = ControlAdapter.Companion.findMaxColumns(getResources());
        recyclerView.setAdapter(controlAdapter);
        ControlsEditingActivity$setUpList$1$1 controlsEditingActivity$setUpList$1$1 = new ControlsEditingActivity$setUpList$1$1(recyclerView.getContext(), iFindMaxColumns);
        controlsEditingActivity$setUpList$1$1.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.android.systemui.controls.management.ControlsEditingActivity$setUpList$1$2$1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i2) {
                if (controlAdapter.getItemViewType(i2) == 1) {
                    return 1;
                }
                return iFindMaxColumns;
            }
        });
        recyclerView.setLayoutManager(controlsEditingActivity$setUpList$1$1);
        recyclerView.addItemDecoration(marginItemDecorator);
        FavoritesModel favoritesModel = this.model;
        if (favoritesModel == null) {
            favoritesModel = null;
        }
        controlAdapter.changeModel(favoritesModel);
        FavoritesModel favoritesModel2 = this.model;
        if (favoritesModel2 == null) {
            favoritesModel2 = null;
        }
        favoritesModel2.attachAdapter(controlAdapter);
        FavoritesModel favoritesModel3 = this.model;
        new ItemTouchHelper((favoritesModel3 != null ? favoritesModel3 : null).getItemTouchHelperCallback()).attachToRecyclerView(recyclerView);
        this.userTracker.addCallback(this.userTrackerCallback, this.mainExecutor);
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.mOnBackInvokedCallback);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.userTracker.removeCallback(this.userTrackerCallback);
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mOnBackInvokedCallback);
    }
}
