package com.android.systemui.controls.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.LayerDrawable;
import android.os.UserHandle;
import android.service.controls.Control;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListPopupWindow;
import android.widget.Space;
import android.widget.TextView;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.controls.ControlsMetricsLogger;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.CustomIconCache;
import com.android.systemui.controls.controller.ControlInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.management.ControlAdapter;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.management.ControlsProviderSelectorActivity;
import com.android.systemui.controls.panels.AuthorizedPanelsRepository;
import com.android.systemui.controls.panels.SelectedComponentRepository;
import com.android.systemui.controls.settings.ControlsSettingsRepository;
import com.android.systemui.controls.ui.OverflowMenuAdapter;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.utils.SafeIconLoader;
import com.android.wm.shell.taskview.TaskViewFactory;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ControlsUiControllerImpl implements ControlsUiController, Dumpable {
    public static final Companion Companion = new Companion();
    public Context activityContext;
    private final ActivityStarter activityStarter;
    public List allStructures;
    private final AuthorizedPanelsRepository authorizedPanelsRepository;
    private final DelayableExecutor bgExecutor;
    private final Context context;
    private final ControlActionCoordinator controlActionCoordinator;
    private final Lazy controlsController;
    private final Lazy controlsListingController;
    private final ControlsMetricsLogger controlsMetricsLogger;
    private final ControlsSettingsRepository controlsSettingsRepository;
    private final ControlsDialogsFactory dialogsFactory;
    private final FeatureFlags featureFlags;
    private final CustomIconCache iconCache;
    private final KeyguardStateController keyguardStateController;
    public ControlsUiControllerImpl$createCallback$1 listingCallback;
    private final Comparator<SelectionItem> localeComparator;
    public Runnable onDismiss;
    private final Consumer<Boolean> onSeedingComplete;
    private Intent openAppIntent;
    private BaseAdapter overflowMenuAdapter;
    private final PackageManager packageManager;
    public ViewGroup parent;
    private ListPopupWindow popup;
    private final ContextThemeWrapper popupThemedContext;
    private Dialog removeAppDialog;
    public boolean retainCache;
    private final SafeIconLoader.Factory safeIconLoaderFactory;
    private final SelectedComponentRepository selectedComponentRepository;
    private SelectionItem selectionItem;
    private PanelTaskViewController taskViewController;
    private final Optional<TaskViewFactory> taskViewFactory;
    private final DelayableExecutor uiExecutor;
    private final UserTracker userTracker;
    private SelectedItem selectedItem = SelectedItem.Companion.getEMPTY_SELECTION();
    private final Map<ControlKey, ControlWithState> controlsById = new LinkedHashMap();
    private final Map<ControlKey, ControlViewHolder> controlViewsById = new LinkedHashMap();
    public boolean hidden = true;
    private List<SelectionItem> lastSelections = CollectionsKt__CollectionsKt.emptyList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$onActionResponse$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ControlKey $key;
        public /* synthetic */ int $response;
        public /* synthetic */ ControlsUiControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ControlViewHolder controlViewHolder = (ControlViewHolder) this.this$0.controlViewsById.get(this.$key);
            if (controlViewHolder != null) {
                controlViewHolder.actionResponse(this.$response);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$show$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final /* synthetic */ class C13091 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ControlsUiControllerImpl.access$showSeedingView((ControlsUiControllerImpl) this.receiver);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$show$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invoke(java.lang.Object r4) throws android.content.res.Resources.NotFoundException {
            /*
                r3 = this;
                java.util.List r4 = (java.util.List) r4
                java.lang.Object r3 = r3.receiver
                com.android.systemui.controls.ui.ControlsUiControllerImpl r3 = (com.android.systemui.controls.ui.ControlsUiControllerImpl) r3
                r3.getClass()
                r0 = r4
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                boolean r1 = r0 instanceof java.util.Collection
                if (r1 == 0) goto L1a
                r1 = r0
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L1a
                goto L32
            L1a:
                java.util.Iterator r0 = r0.iterator()
            L1e:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L32
                java.lang.Object r1 = r0.next()
                com.android.systemui.controls.ui.SelectionItem r1 = (com.android.systemui.controls.ui.SelectionItem) r1
                boolean r1 = r1.isPanel
                if (r1 == 0) goto L1e
                r3.showControlsView(r4)
                goto L51
            L32:
                android.content.Intent r4 = new android.content.Intent
                android.content.Context r0 = r3.activityContext
                r1 = 0
                if (r0 != 0) goto L3a
                r0 = r1
            L3a:
                java.lang.Class<com.android.systemui.controls.management.ControlsProviderSelectorActivity> r2 = com.android.systemui.controls.management.ControlsProviderSelectorActivity.class
                r4.<init>(r0, r2)
                java.lang.String r0 = "back_should_exit"
                r2 = 1
                r4.putExtra(r0, r2)
                r3.startActivity(r4, r2)
                java.lang.Runnable r3 = r3.onDismiss
                if (r3 != 0) goto L4d
                goto L4e
            L4d:
                r1 = r3
            L4e:
                r1.run()
            L51:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.controls.ui.ControlsUiControllerImpl.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$show$5, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) throws Resources.NotFoundException {
            ((ControlsUiControllerImpl) this.receiver).showControlsView((List) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$showControlsView$3, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ SelectionItem $selectionItem;
        public /* synthetic */ ControlsUiControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Object next;
            Intent intentAddFlags = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(this.$selectionItem.getComponentName().getPackageName()).addFlags(270532608);
            Iterator<T> it = this.this$0.packageManager.queryIntentActivities(intentAddFlags, PackageManager.ResolveInfoFlags.of(0L)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((ResolveInfo) next).activityInfo.exported) {
                        break;
                    }
                }
            }
            ResolveInfo resolveInfo = (ResolveInfo) next;
            if (resolveInfo != null) {
                ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
                intentAddFlags.setPackage(null);
                intentAddFlags.setComponent(resolveInfo.activityInfo.getComponentName());
                controlsUiControllerImpl.openAppIntent = intentAddFlags;
                ViewGroup viewGroup = controlsUiControllerImpl.parent;
                ViewGroup viewGroup2 = viewGroup != null ? viewGroup : null;
                ControlsUiControllerImpl$showControlsView$3$2$1 controlsUiControllerImpl$showControlsView$3$2$1 = new ControlsUiControllerImpl$showControlsView$3$2$1(0);
                controlsUiControllerImpl$showControlsView$3$2$1.this$0 = controlsUiControllerImpl;
                VarHandle.storeStoreFence();
                viewGroup2.post(controlsUiControllerImpl$showControlsView$3$2$1);
            }
        }
    }

    public static boolean $r8$lambda$neg2UgQcHQ6Jn2EhPW3ksXwhNuo(ControlsUiControllerImpl controlsUiControllerImpl, OverflowMenuAdapter overflowMenuAdapter, int i) {
        return (overflowMenuAdapter.getItemId(i) == 0 && controlsUiControllerImpl.openAppIntent == null) ? false : true;
    }

    public ControlsUiControllerImpl(Lazy lazy, Context context, PackageManager packageManager, DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, Lazy lazy2, ControlActionCoordinator controlActionCoordinator, ActivityStarter activityStarter, CustomIconCache customIconCache, ControlsMetricsLogger controlsMetricsLogger, KeyguardStateController keyguardStateController, UserTracker userTracker, Optional<TaskViewFactory> optional, ControlsSettingsRepository controlsSettingsRepository, AuthorizedPanelsRepository authorizedPanelsRepository, SelectedComponentRepository selectedComponentRepository, FeatureFlags featureFlags, SafeIconLoader.Factory factory, ControlsDialogsFactory controlsDialogsFactory, DumpManager dumpManager) {
        this.controlsController = lazy;
        this.context = context;
        this.packageManager = packageManager;
        this.uiExecutor = delayableExecutor;
        this.bgExecutor = delayableExecutor2;
        this.controlsListingController = lazy2;
        this.controlActionCoordinator = controlActionCoordinator;
        this.activityStarter = activityStarter;
        this.iconCache = customIconCache;
        this.controlsMetricsLogger = controlsMetricsLogger;
        this.keyguardStateController = keyguardStateController;
        this.userTracker = userTracker;
        this.taskViewFactory = optional;
        this.controlsSettingsRepository = controlsSettingsRepository;
        this.authorizedPanelsRepository = authorizedPanelsRepository;
        this.selectedComponentRepository = selectedComponentRepository;
        this.featureFlags = featureFlags;
        this.safeIconLoaderFactory = factory;
        this.dialogsFactory = controlsDialogsFactory;
        this.popupThemedContext = new ContextThemeWrapper(context, R.style.Control_ListPopupWindow);
        Collator collator = Collator.getInstance(context.getResources().getConfiguration().getLocales().get(0));
        ControlsUiControllerImpl$special$$inlined$compareBy$1 controlsUiControllerImpl$special$$inlined$compareBy$1 = new ControlsUiControllerImpl$special$$inlined$compareBy$1();
        controlsUiControllerImpl$special$$inlined$compareBy$1.$comparator = collator;
        VarHandle.storeStoreFence();
        this.localeComparator = controlsUiControllerImpl$special$$inlined$compareBy$1;
        ControlsUiControllerImpl$onSeedingComplete$1 controlsUiControllerImpl$onSeedingComplete$1 = new ControlsUiControllerImpl$onSeedingComplete$1();
        controlsUiControllerImpl$onSeedingComplete$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onSeedingComplete = controlsUiControllerImpl$onSeedingComplete$1;
        dumpManager.registerDumpable(this);
    }

    public static final void access$showAppRemovalDialog(ControlsUiControllerImpl controlsUiControllerImpl, ComponentName componentName, CharSequence charSequence) {
        Dialog dialog = controlsUiControllerImpl.removeAppDialog;
        if (dialog != null) {
            dialog.cancel();
        }
        ControlsDialogsFactory controlsDialogsFactory = controlsUiControllerImpl.dialogsFactory;
        Context context = controlsUiControllerImpl.context;
        ControlsUiControllerImpl$showAppRemovalDialog$1 controlsUiControllerImpl$showAppRemovalDialog$1 = new ControlsUiControllerImpl$showAppRemovalDialog$1();
        controlsUiControllerImpl$showAppRemovalDialog$1.this$0 = controlsUiControllerImpl;
        controlsUiControllerImpl$showAppRemovalDialog$1.$componentName = componentName;
        VarHandle.storeStoreFence();
        Dialog dialogCreateRemoveAppDialog = controlsDialogsFactory.createRemoveAppDialog(context, charSequence, controlsUiControllerImpl$showAppRemovalDialog$1);
        dialogCreateRemoveAppDialog.show();
        controlsUiControllerImpl.removeAppDialog = dialogCreateRemoveAppDialog;
    }

    public static final void access$showSeedingView(ControlsUiControllerImpl controlsUiControllerImpl) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(controlsUiControllerImpl.context);
        ViewGroup viewGroup = controlsUiControllerImpl.parent;
        if (viewGroup == null) {
            viewGroup = null;
        }
        layoutInflaterFrom.inflate(R.layout.controls_no_favorites, viewGroup, true);
        ViewGroup viewGroup2 = controlsUiControllerImpl.parent;
        ((TextView) (viewGroup2 != null ? viewGroup2 : null).requireViewById(R.id.controls_subtitle)).setText(controlsUiControllerImpl.context.getResources().getString(R.string.controls_seeding_in_progress));
    }

    public static final void access$startDefaultActivity(ControlsUiControllerImpl controlsUiControllerImpl) {
        Intent intent = controlsUiControllerImpl.openAppIntent;
        if (intent != null) {
            controlsUiControllerImpl.startActivity(intent, false);
        }
    }

    public static void reload$default(final ControlsUiControllerImpl controlsUiControllerImpl, final ViewGroup viewGroup) {
        if (controlsUiControllerImpl.hidden) {
            return;
        }
        ControlsListingController controlsListingController = (ControlsListingController) controlsUiControllerImpl.controlsListingController.get();
        ControlsUiControllerImpl$createCallback$1 controlsUiControllerImpl$createCallback$1 = controlsUiControllerImpl.listingCallback;
        if (controlsUiControllerImpl$createCallback$1 == null) {
            controlsUiControllerImpl$createCallback$1 = null;
        }
        ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) controlsListingController;
        controlsListingControllerImpl.getClass();
        controlsListingControllerImpl.removeCallback((ControlsListingController.ControlsListingCallback) controlsUiControllerImpl$createCallback$1);
        ((ControlsControllerImpl) ((ControlsController) controlsUiControllerImpl.controlsController.get())).unsubscribe();
        PanelTaskViewController panelTaskViewController = controlsUiControllerImpl.taskViewController;
        if (panelTaskViewController != null) {
            panelTaskViewController.removeTask();
        }
        controlsUiControllerImpl.taskViewController = null;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator(1.0f));
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.controls.ui.ControlsUiControllerImpl$reload$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.controlViewsById.clear();
                this.this$0.controlsById.clear();
                ControlsUiControllerImpl controlsUiControllerImpl2 = this.this$0;
                ViewGroup viewGroup2 = viewGroup;
                Runnable runnable = controlsUiControllerImpl2.onDismiss;
                if (runnable == null) {
                    runnable = null;
                }
                Context context = controlsUiControllerImpl2.activityContext;
                controlsUiControllerImpl2.show(viewGroup2, runnable, context != null ? context : null);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.0f));
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.start();
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final void createListView(SelectionItem selectionItem) throws Resources.NotFoundException {
        StructureInfo structureInfo;
        Object obj;
        boolean z;
        SelectedItem selectedItem = this.selectedItem;
        if (selectedItem instanceof SelectedItem.StructureItem) {
            StructureInfo structure = ((SelectedItem.StructureItem) selectedItem).getStructure();
            SafeIconLoader safeIconLoaderCreate = this.safeIconLoaderFactory.create(selectionItem.getUid(), selectionItem.getComponentName().getPackageName(), ((ControlsController) this.controlsController.get()).getCurrentUserId());
            Context context = this.activityContext;
            if (context == null) {
                context = null;
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            ControlAdapter.Companion companion = ControlAdapter.Companion;
            Context context2 = this.activityContext;
            if (context2 == null) {
                context2 = null;
            }
            int iFindMaxColumns = companion.findMaxColumns(context2.getResources());
            ViewGroup viewGroup = this.parent;
            ViewGroup viewGroup2 = (ViewGroup) (viewGroup != null ? viewGroup : null).findViewById(R.id.controls_list);
            if (viewGroup2 == null) {
                Log.i("ControlsUiController", "createListView: listView is null, return");
                return;
            }
            viewGroup2.removeAllViews();
            layoutInflaterFrom.getClass();
            int i = R.layout.controls_row;
            boolean z2 = 0;
            ViewGroup viewGroup3 = (ViewGroup) layoutInflaterFrom.inflate(R.layout.controls_row, viewGroup2, false);
            viewGroup2.addView(viewGroup3);
            Iterator it = structure.getControls().iterator();
            ?? r2 = layoutInflaterFrom;
            while (it.hasNext()) {
                ControlKey controlKey = new ControlKey(structure.getComponentName(), ((ControlInfo) it.next()).getControlId());
                ControlWithState controlWithState = this.controlsById.get(controlKey);
                if (controlWithState != null) {
                    if (viewGroup3.getChildCount() == iFindMaxColumns) {
                        viewGroup3 = (ViewGroup) r2.inflate(i, viewGroup2, z2);
                        viewGroup2.addView(viewGroup3);
                    }
                    ViewGroup viewGroup4 = (ViewGroup) r2.inflate(R.layout.controls_base_item, viewGroup3, z2);
                    viewGroup3.addView(viewGroup4);
                    if (viewGroup3.getChildCount() == 1) {
                        ((ViewGroup.MarginLayoutParams) viewGroup4.getLayoutParams()).setMarginStart(z2);
                    }
                    structureInfo = structure;
                    z = z2;
                    obj = r2;
                    ControlViewHolder controlViewHolder = new ControlViewHolder(viewGroup4, (ControlsController) this.controlsController.get(), this.uiExecutor, this.bgExecutor, this.controlActionCoordinator, this.controlsMetricsLogger, selectionItem.getUid(), ((ControlsController) this.controlsController.get()).getCurrentUserId(), safeIconLoaderCreate);
                    controlViewHolder.bindData(controlWithState, z);
                    this.controlViewsById.put(controlKey, controlViewHolder);
                    viewGroup3 = viewGroup3;
                } else {
                    structureInfo = structure;
                    obj = r2;
                    z = z2;
                }
                z2 = z;
                structure = structureInfo;
                r2 = obj;
                i = R.layout.controls_row;
            }
            int i2 = z2;
            int size = structure.getControls().size() % iFindMaxColumns;
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.control_spacing);
            for (int i3 = size == 0 ? i2 : iFindMaxColumns - size; i3 > 0; i3--) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2, 1.0f);
                layoutParams.setMarginStart(dimensionPixelSize);
                viewGroup3.addView(new Space(this.context), layoutParams);
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("ControlsUiControllerImpl:");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            indentingPrintWriterAsIndenting.println("hidden: " + this.hidden);
            indentingPrintWriterAsIndenting.println("selectedItem: " + this.selectedItem);
            indentingPrintWriterAsIndenting.println("lastSelections: " + this.lastSelections);
            indentingPrintWriterAsIndenting.println("setting: " + this.controlsSettingsRepository.getAllowActionOnTrivialControlsInLockscreen().getValue());
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    public final DelayableExecutor getBgExecutor() {
        return this.bgExecutor;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Lazy getControlsController() {
        return this.controlsController;
    }

    public final Lazy getControlsListingController() {
        return this.controlsListingController;
    }

    @Override // com.android.systemui.controls.ui.ControlsUiController
    public SelectedItem getPreferredSelectedItem(List<StructureInfo> list) {
        ComponentName empty_component;
        Object obj;
        SelectedComponentRepository.SelectedComponent selectedComponent = this.selectedComponentRepository.getSelectedComponent(UserHandle.CURRENT);
        if (selectedComponent == null || (empty_component = selectedComponent.getComponentName()) == null) {
            empty_component = StructureInfo.Companion.getEMPTY_COMPONENT();
        }
        if (selectedComponent != null && selectedComponent.isPanel) {
            return new SelectedItem.PanelItem(selectedComponent.getName(), empty_component);
        }
        if (list.isEmpty()) {
            return SelectedItem.Companion.getEMPTY_SELECTION();
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            StructureInfo structureInfo = (StructureInfo) next;
            if (Intrinsics.areEqual(empty_component, structureInfo.getComponentName())) {
                if (Intrinsics.areEqual(selectedComponent != null ? selectedComponent.getName() : null, structureInfo.getStructure())) {
                    obj = next;
                    break;
                }
            }
        }
        StructureInfo structureInfo2 = (StructureInfo) obj;
        if (structureInfo2 == null) {
            structureInfo2 = list.get(0);
        }
        return new SelectedItem.StructureItem(structureInfo2);
    }

    public final DelayableExecutor getUiExecutor() {
        return this.uiExecutor;
    }

    @Override // com.android.systemui.controls.ui.ControlsUiController
    public void hide(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = this.parent;
        if (viewGroup2 != null && Intrinsics.areEqual(viewGroup, viewGroup2)) {
            Log.d("ControlsUiController", "hide()");
            this.hidden = true;
            ListPopupWindow listPopupWindow = this.popup;
            if (listPopupWindow != null) {
                listPopupWindow.dismissImmediate();
            }
            this.popup = null;
            Iterator<Map.Entry<ControlKey, ControlViewHolder>> it = this.controlViewsById.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().dismiss();
            }
            ((ControlActionCoordinatorImpl) this.controlActionCoordinator).closeDialogs();
            Dialog dialog = this.removeAppDialog;
            if (dialog != null) {
                dialog.cancel();
            }
            ((ControlsControllerImpl) ((ControlsController) this.controlsController.get())).unsubscribe();
            PanelTaskViewController panelTaskViewController = this.taskViewController;
            if (panelTaskViewController != null) {
                panelTaskViewController.removeTask();
            }
            this.taskViewController = null;
            this.controlsById.clear();
            this.controlViewsById.clear();
            ControlsListingController controlsListingController = (ControlsListingController) this.controlsListingController.get();
            ControlsUiControllerImpl$createCallback$1 controlsUiControllerImpl$createCallback$1 = this.listingCallback;
            ControlsUiControllerImpl$createCallback$1 controlsUiControllerImpl$createCallback$12 = controlsUiControllerImpl$createCallback$1 != null ? controlsUiControllerImpl$createCallback$1 : null;
            ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) controlsListingController;
            controlsListingControllerImpl.getClass();
            controlsListingControllerImpl.removeCallback((ControlsListingController.ControlsListingCallback) controlsUiControllerImpl$createCallback$12);
            if (!this.retainCache) {
                RenderInfo.Companion.getClass();
                RenderInfo.iconMap.clear();
                RenderInfo.appIconMap.clear();
            }
        }
        viewGroup.removeAllViews();
    }

    public final boolean maybeUpdateSelectedItem(SelectionItem selectionItem) {
        SelectedItem structureItem;
        if (selectionItem.isPanel) {
            structureItem = new SelectedItem.PanelItem(selectionItem.getAppName(), selectionItem.getComponentName());
        } else {
            List list = this.allStructures;
            Object obj = null;
            if (list == null) {
                list = null;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                StructureInfo structureInfo = (StructureInfo) next;
                if (Intrinsics.areEqual(structureInfo.getStructure(), selectionItem.getStructure()) && Intrinsics.areEqual(structureInfo.getComponentName(), selectionItem.getComponentName())) {
                    obj = next;
                    break;
                }
            }
            StructureInfo empty_structure = (StructureInfo) obj;
            if (empty_structure == null) {
                empty_structure = StructureInfo.Companion.getEMPTY_STRUCTURE();
            }
            structureItem = new SelectedItem.StructureItem(empty_structure);
        }
        if (structureItem.equals(this.selectedItem)) {
            return false;
        }
        this.selectedItem = structureItem;
        updatePreferences(structureItem);
        return true;
    }

    @Override // com.android.systemui.controls.ui.ControlsUiController
    public void onActionResponse(ComponentName componentName, String str, int i) {
        ControlKey controlKey = new ControlKey(componentName, str);
        DelayableExecutor delayableExecutor = this.uiExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$key = controlKey;
        anonymousClass1.$response = i;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }

    @Override // com.android.systemui.controls.ui.ControlsUiController
    public void onRefreshState(ComponentName componentName, List<Control> list) {
        boolean z = !this.keyguardStateController.isUnlocked();
        for (Control control : list) {
            ControlWithState controlWithState = this.controlsById.get(new ControlKey(componentName, control.getControlId()));
            if (controlWithState != null) {
                Fragment$5$$ExternalSyntheticOutline0.m("onRefreshState() for id: ", control.getControlId(), "ControlsUiController");
                this.iconCache.store(componentName, control.getControlId(), control.getCustomIcon());
                ControlWithState controlWithState2 = new ControlWithState(componentName, controlWithState.getCi(), control);
                ControlKey controlKey = new ControlKey(componentName, control.getControlId());
                this.controlsById.put(controlKey, controlWithState2);
                ControlViewHolder controlViewHolder = this.controlViewsById.get(controlKey);
                if (controlViewHolder != null) {
                    DelayableExecutor delayableExecutor = this.uiExecutor;
                    ControlsUiControllerImpl$onRefreshState$1$1$1$1 controlsUiControllerImpl$onRefreshState$1$1$1$1 = new ControlsUiControllerImpl$onRefreshState$1$1$1$1();
                    controlsUiControllerImpl$onRefreshState$1$1$1$1.$it = controlViewHolder;
                    controlsUiControllerImpl$onRefreshState$1$1$1$1.$cws = controlWithState2;
                    controlsUiControllerImpl$onRefreshState$1$1$1$1.$isLocked = z;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(controlsUiControllerImpl$onRefreshState$1$1$1$1);
                }
            }
        }
    }

    public final void onSizeChange() throws Resources.NotFoundException {
        SelectionItem selectionItem = this.selectionItem;
        if (selectionItem == null) {
            ViewGroup viewGroup = this.parent;
            reload$default(this, viewGroup != null ? viewGroup : null);
            return;
        }
        SelectedItem selectedItem = this.selectedItem;
        if (selectedItem instanceof SelectedItem.StructureItem) {
            createListView(selectionItem);
            return;
        }
        if (!(selectedItem instanceof SelectedItem.PanelItem)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        PanelTaskViewController panelTaskViewController = this.taskViewController;
        if (panelTaskViewController != null) {
            panelTaskViewController.refreshBounds();
        } else {
            ViewGroup viewGroup2 = this.parent;
            reload$default(this, viewGroup2 != null ? viewGroup2 : null);
        }
    }

    @Override // com.android.systemui.controls.ui.ControlsUiController
    public Class<?> resolveActivity() {
        List<StructureInfo> favorites = ((ControlsController) this.controlsController.get()).getFavorites();
        SelectedItem preferredSelectedItem = getPreferredSelectedItem(favorites);
        List<ControlsServiceInfo> currentServices = ((ControlsListingController) this.controlsListingController.get()).getCurrentServices();
        boolean z = false;
        if (!(currentServices instanceof Collection) || !currentServices.isEmpty()) {
            Iterator<T> it = currentServices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((ControlsServiceInfo) it.next()).getPanelActivity() != null) {
                    z = true;
                    break;
                }
            }
        }
        return (((ControlsController) this.controlsController.get()).addSeedingFavoritesCallback(this.onSeedingComplete) || preferredSelectedItem.getHasControls() || favorites.size() > 1 || z) ? ControlsActivity.class : ControlsProviderSelectorActivity.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a8  */
    @Override // com.android.systemui.controls.ui.ControlsUiController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void show(android.view.ViewGroup r12, java.lang.Runnable r13, android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.controls.ui.ControlsUiControllerImpl.show(android.view.ViewGroup, java.lang.Runnable, android.content.Context):void");
    }

    public final void showControlsView(List list) throws Resources.NotFoundException {
        Object obj;
        StructureInfo empty_structure;
        this.controlViewsById.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((SelectionItem) obj2).isPanel) {
                arrayList.add(obj2);
            } else {
                arrayList2.add(obj2);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list2 = (List) pair.component1();
        List list3 = (List) pair.component2();
        List list4 = list2;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList3.add(((SelectionItem) it.next()).getComponentName());
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList3);
        List list5 = list3;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj3 : list5) {
            linkedHashMap.put(((SelectionItem) obj3).getComponentName(), obj3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!set.contains(entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList4 = new ArrayList();
        List<StructureInfo> list6 = this.allStructures;
        if (list6 == null) {
            list6 = null;
        }
        for (StructureInfo structureInfo : list6) {
            SelectionItem selectionItem = (SelectionItem) linkedHashMap2.get(structureInfo.getComponentName());
            SelectionItem selectionItemCopy = selectionItem != null ? selectionItem.copy(selectionItem.appName, structureInfo.getStructure(), selectionItem.icon, selectionItem.componentName, selectionItem.uid, selectionItem.panelComponentName) : null;
            if (selectionItemCopy != null) {
                arrayList4.add(selectionItemCopy);
            }
        }
        List list7 = list2;
        arrayList4.addAll(list7);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList4, this.localeComparator);
        this.lastSelections = arrayList4;
        SelectedItem selectedItem = this.selectedItem;
        int size = arrayList4.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList4.get(i2);
            i2++;
            if (((SelectionItem) obj).matches(selectedItem)) {
                break;
            }
        }
        SelectionItem selectionItem2 = (SelectionItem) obj;
        if (selectionItem2 == null) {
            selectionItem2 = !list7.isEmpty() ? (SelectionItem) list2.get(0) : (SelectionItem) list.get(0);
        }
        maybeUpdateSelectedItem(selectionItem2);
        boolean z = selectionItem2.isPanel;
        Context context = this.activityContext;
        if (context == null) {
            context = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ViewGroup viewGroup = this.parent;
        if (viewGroup == null) {
            viewGroup = null;
        }
        layoutInflaterFrom.inflate(R.layout.controls_with_favorites, viewGroup, true);
        ViewGroup viewGroup2 = this.parent;
        if (viewGroup2 == null) {
            viewGroup2 = null;
        }
        ImageView imageView = (ImageView) viewGroup2.requireViewById(R.id.controls_close);
        ControlsUiControllerImpl$createControlsSpaceFrame$1$1 controlsUiControllerImpl$createControlsSpaceFrame$1$1 = new ControlsUiControllerImpl$createControlsSpaceFrame$1$1();
        controlsUiControllerImpl$createControlsSpaceFrame$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        imageView.setOnClickListener(controlsUiControllerImpl$createControlsSpaceFrame$1$1);
        imageView.setVisibility(0);
        if (this.taskViewFactory.isPresent() && z) {
            ComponentName panelComponentName = selectionItem2.getPanelComponentName();
            panelComponentName.getClass();
            boolean zBooleanValue = ((Boolean) this.controlsSettingsRepository.getAllowActionOnTrivialControlsInLockscreen().getValue()).booleanValue();
            Context context2 = this.context;
            Intent intent = new Intent();
            intent.setComponent(panelComponentName);
            intent.putExtra("android.service.controls.extra.LOCKSCREEN_ALLOW_TRIVIAL_CONTROLS", zBooleanValue);
            intent.putExtra("android.service.controls.extra.CONTROLS_SURFACE", 0);
            PendingIntent activityAsUser = PendingIntent.getActivityAsUser(context2, 0, intent, 201326592, ActivityOptions.makeBasic().setPendingIntentCreatorBackgroundActivityStartMode(1).toBundle(), this.userTracker.getUserHandle());
            ViewGroup viewGroup3 = this.parent;
            if (viewGroup3 == null) {
                viewGroup3 = null;
            }
            viewGroup3.requireViewById(R.id.controls_scroll_view).setVisibility(8);
            ViewGroup viewGroup4 = this.parent;
            if (viewGroup4 == null) {
                viewGroup4 = null;
            }
            FrameLayout frameLayout = (FrameLayout) viewGroup4.requireViewById(R.id.controls_panel);
            frameLayout.setVisibility(0);
            ControlsUiControllerImpl$createPanelView$1 controlsUiControllerImpl$createPanelView$1 = new ControlsUiControllerImpl$createPanelView$1(i);
            controlsUiControllerImpl$createPanelView$1.this$0 = this;
            controlsUiControllerImpl$createPanelView$1.$pendingIntent = activityAsUser;
            controlsUiControllerImpl$createPanelView$1.$container = frameLayout;
            VarHandle.storeStoreFence();
            frameLayout.post(controlsUiControllerImpl$createPanelView$1);
        } else if (z) {
            Log.w("ControlsUiController", "Not TaskViewFactory to display panel " + selectionItem2);
        } else {
            this.controlsMetricsLogger.refreshBegin(selectionItem2.getUid(), !this.keyguardStateController.isUnlocked());
            createListView(selectionItem2);
        }
        this.selectionItem = selectionItem2;
        DelayableExecutor delayableExecutor = this.bgExecutor;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$selectionItem = selectionItem2;
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass3);
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList4.get(i3);
            i3++;
            SelectionItem selectionItem3 = (SelectionItem) obj4;
            RenderInfo.Companion.registerComponentIcon(selectionItem3.getComponentName(), selectionItem3.getIcon());
        }
        ItemAdapter itemAdapter = new ItemAdapter(this.context, R.layout.controls_spinner_item);
        itemAdapter.add(selectionItem2);
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj5 = arrayList4.get(i4);
            i4++;
            if (((SelectionItem) obj5) != selectionItem2) {
                arrayList5.add(obj5);
            }
        }
        itemAdapter.addAll(CollectionsKt___CollectionsKt.sortedWith(arrayList5, new ControlsUiControllerImpl$createDropDown$lambda$21$$inlined$sortedBy$1()));
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.controls_header_app_icon_size);
        ViewGroup viewGroup5 = this.parent;
        if (viewGroup5 == null) {
            viewGroup5 = null;
        }
        TextView textView = (TextView) viewGroup5.requireViewById(R.id.app_or_structure_spinner);
        textView.setText(selectionItem2.getTitle());
        ((LayerDrawable) textView.getBackground()).getDrawable(0).setTint(textView.getContext().getResources().getColor(R.color.control_spinner_dropdown, null));
        selectionItem2.getIcon().setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        ViewGroup viewGroup6 = this.parent;
        if (viewGroup6 == null) {
            viewGroup6 = null;
        }
        ImageView imageView2 = (ImageView) viewGroup6.requireViewById(R.id.app_or_structure_spinner_icon);
        imageView2.setImageDrawable(selectionItem2.getIcon());
        imageView2.getLayoutParams().width = dimensionPixelSize;
        imageView2.getLayoutParams().height = dimensionPixelSize;
        ViewGroup viewGroup7 = this.parent;
        if (viewGroup7 == null) {
            viewGroup7 = null;
        }
        LinearLayout linearLayout = (LinearLayout) viewGroup7.requireViewById(R.id.spinner_anchor_layout);
        ViewGroup viewGroup8 = this.parent;
        if (viewGroup8 == null) {
            viewGroup8 = null;
        }
        View viewRequireViewById = viewGroup8.requireViewById(R.id.app_or_structure_spinner);
        if (arrayList4.size() == 1) {
            textView.setBackground(null);
            viewRequireViewById.setOnClickListener(null);
            viewRequireViewById.setClickable(false);
        } else {
            ViewGroup viewGroup9 = this.parent;
            if (viewGroup9 == null) {
                viewGroup9 = null;
            }
            textView.setBackground(viewGroup9.getContext().getResources().getDrawable(R.drawable.control_spinner_background));
            ControlsUiControllerImpl$createDropDown$3 controlsUiControllerImpl$createDropDown$3 = new ControlsUiControllerImpl$createDropDown$3();
            controlsUiControllerImpl$createDropDown$3.this$0 = this;
            controlsUiControllerImpl$createDropDown$3.$anchorViewLayout = linearLayout;
            controlsUiControllerImpl$createDropDown$3.$adapter = itemAdapter;
            VarHandle.storeStoreFence();
            viewRequireViewById.setOnClickListener(controlsUiControllerImpl$createDropDown$3);
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
        int size4 = arrayList4.size();
        while (i < size4) {
            Object obj6 = arrayList4.get(i);
            i++;
            arrayList6.add(((SelectionItem) obj6).getComponentName());
        }
        Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList6);
        List<ControlsServiceInfo> currentServices = ((ControlsListingController) this.controlsListingController.get()).getCurrentServices();
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentServices, 10));
        Iterator<T> it2 = currentServices.iterator();
        while (it2.hasNext()) {
            arrayList7.add(((ControlsServiceInfo) it2.next()).componentName);
        }
        boolean zIsEmpty = SetsKt___SetsKt.minus(CollectionsKt___CollectionsKt.toSet(arrayList7), (Iterable) set2).isEmpty();
        boolean z2 = this.selectedItem instanceof SelectedItem.PanelItem;
        BluetoothUtils$$ExternalSyntheticOutline0.m("createMenu isPanel ", "ControlsUiController", z2);
        SelectedItem selectedItem2 = this.selectedItem;
        SelectedItem.StructureItem structureItem = selectedItem2 instanceof SelectedItem.StructureItem ? (SelectedItem.StructureItem) selectedItem2 : null;
        if (structureItem == null || (empty_structure = structureItem.getStructure()) == null) {
            empty_structure = StructureInfo.Companion.getEMPTY_STRUCTURE();
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listCreateListBuilder.add(new OverflowMenuAdapter.MenuItem(this.context.getText(R.string.controls_open_app), 0L));
        if (!zIsEmpty) {
            listCreateListBuilder.add(new OverflowMenuAdapter.MenuItem(this.context.getText(R.string.controls_menu_add_another_app), 2L));
        }
        listCreateListBuilder.add(new OverflowMenuAdapter.MenuItem(this.context.getText(R.string.controls_menu_remove), 4L));
        if (!z2) {
            listCreateListBuilder.add(new OverflowMenuAdapter.MenuItem(this.context.getText(R.string.controls_menu_edit), 3L));
        }
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        Context context3 = this.context;
        ControlsUiControllerImpl$$ExternalSyntheticLambda0 controlsUiControllerImpl$$ExternalSyntheticLambda0 = new ControlsUiControllerImpl$$ExternalSyntheticLambda0();
        controlsUiControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        OverflowMenuAdapter overflowMenuAdapter = new OverflowMenuAdapter(context3, R.layout.controls_more_item, listBuild, controlsUiControllerImpl$$ExternalSyntheticLambda0);
        ViewGroup viewGroup10 = this.parent;
        ImageView imageView3 = (ImageView) (viewGroup10 != null ? viewGroup10 : null).requireViewById(R.id.controls_more);
        ControlsUiControllerImpl$createMenu$1 controlsUiControllerImpl$createMenu$1 = new ControlsUiControllerImpl$createMenu$1();
        controlsUiControllerImpl$createMenu$1.this$0 = this;
        controlsUiControllerImpl$createMenu$1.$anchor = imageView3;
        controlsUiControllerImpl$createMenu$1.$adapter = overflowMenuAdapter;
        controlsUiControllerImpl$createMenu$1.$selectedStructure = empty_structure;
        controlsUiControllerImpl$createMenu$1.$selectionItem = selectionItem2;
        VarHandle.storeStoreFence();
        imageView3.setOnClickListener(controlsUiControllerImpl$createMenu$1);
        this.overflowMenuAdapter = overflowMenuAdapter;
    }

    public final void startActivity(Intent intent, boolean z) {
        if (z) {
            intent.putExtra("extra_animate", true);
        }
        if (((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) {
            this.activityStarter.postStartActivityDismissingKeyguard(intent, 0);
            return;
        }
        Context context = this.activityContext;
        Context context2 = context == null ? null : context;
        if (context == null) {
            context = null;
        }
        context2.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation((Activity) context, new android.util.Pair[0]).toBundle());
    }

    public final void startRemovingApp$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ComponentName componentName, CharSequence charSequence) {
        ActivityStarter activityStarter = this.activityStarter;
        ControlsUiControllerImpl$startRemovingApp$1 controlsUiControllerImpl$startRemovingApp$1 = new ControlsUiControllerImpl$startRemovingApp$1();
        controlsUiControllerImpl$startRemovingApp$1.this$0 = this;
        controlsUiControllerImpl$startRemovingApp$1.$componentName = componentName;
        controlsUiControllerImpl$startRemovingApp$1.$appName = charSequence;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(controlsUiControllerImpl$startRemovingApp$1, null, true);
    }

    public final void startTargetedActivity(StructureInfo structureInfo, Class cls) {
        Context context = this.activityContext;
        if (context == null) {
            context = null;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.putExtra("extra_app_label", ((ControlsListingController) this.controlsListingController.get()).getAppLabel(structureInfo.getComponentName()));
        intent.putExtra("extra_structure", structureInfo.getStructure());
        intent.putExtra("android.intent.extra.COMPONENT_NAME", structureInfo.getComponentName());
        startActivity(intent, true);
        this.retainCache = true;
    }

    public final void updatePreferences(SelectedItem selectedItem) {
        this.selectedComponentRepository.setSelectedComponent(new SelectedComponentRepository.SelectedComponent(selectedItem));
    }
}
