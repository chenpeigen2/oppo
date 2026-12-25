package com.android.systemui.controls.controller;

import android.app.PendingIntent;
import android.app.backup.BackupManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.os.UserHandle;
import android.service.controls.Control;
import android.service.controls.actions.ControlAction;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.backup.BackupHelper;
import com.android.systemui.controls.ControlStatus;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsBindingController;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.panels.AuthorizedPanelsRepository;
import com.android.systemui.controls.panels.SelectedComponentRepository;
import com.android.systemui.controls.ui.ControlsUiController;
import com.android.systemui.controls.ui.SelectedItem;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ControlsControllerImpl implements Dumpable, ControlsController {
    public static final Companion Companion = new Companion();
    private static final String PERMISSION_SELF = "com.android.systemui.permission.SELF";
    private static final String TAG = "ControlsControllerImpl";
    private final AuthorizedPanelsRepository authorizedPanelsRepository;
    private AuxiliaryPersistenceWrapper auxiliaryPersistenceWrapper;
    private final ControlsBindingController bindingController;
    private final Context context;
    private UserHandle currentUser;
    private final DelayableExecutor executor;
    private final ControlsControllerImpl$listingCallback$1 listingCallback;
    private final ControlsListingController listingController;
    private final ControlsFavoritePersistenceWrapper persistenceWrapper;
    private final BroadcastReceiver restoreFinishedReceiver;
    private final List<Consumer<Boolean>> seedingCallbacks = new ArrayList();
    public boolean seedingInProgress;
    private final SelectedComponentRepository selectedComponentRepository;
    private final ContentObserver settingObserver;
    private final ControlsUiController uiController;
    public boolean userChanging;
    private final UserFileManager userFileManager;
    private UserStructure userStructure;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsControllerImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements Supplier {
        public /* synthetic */ ControlsControllerImpl this$0;

        @Override // java.util.function.Supplier
        public final ControlsFavoritePersistenceWrapper get() {
            return new ControlsFavoritePersistenceWrapper(this.this$0.userStructure.getFile(), this.this$0.executor, new BackupManager(this.this$0.userStructure.getUserContext()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsControllerImpl$addFavorite$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC12991 implements Runnable {
        public /* synthetic */ ComponentName $componentName;
        public /* synthetic */ Object $controlInfo;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $structureName;
        public /* synthetic */ ControlsControllerImpl this$0;

        public /* synthetic */ RunnableC12991(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    Favorites favorites = Favorites.INSTANCE;
                    if (favorites.addFavorite(this.$componentName, (CharSequence) this.$structureName, (ControlInfo) this.$controlInfo)) {
                        this.this$0.authorizedPanelsRepository.addAuthorizedPanels(SetsKt__SetsJVMKt.setOf(this.$componentName.getPackageName()));
                        this.this$0.persistenceWrapper.storeFavorites(favorites.getAllStructures());
                        break;
                    }
                    break;
                default:
                    this.this$0.loadForComponent(this.$componentName, (Consumer) this.$structureName, (Consumer) this.$controlInfo);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsControllerImpl$loadForComponent$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements ControlsBindingController.LoadCallback {
        public /* synthetic */ ComponentName $componentName;
        public /* synthetic */ Consumer $dataCallback;
        public /* synthetic */ ControlsControllerImpl this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            DelayableExecutor delayableExecutor = this.this$0.executor;
            ComponentName componentName = this.$componentName;
            ControlsControllerImpl controlsControllerImpl = this.this$0;
            Consumer consumer = this.$dataCallback;
            ControlsControllerImpl$startSeeding$1$error$1 controlsControllerImpl$startSeeding$1$error$1 = new ControlsControllerImpl$startSeeding$1$error$1(1);
            controlsControllerImpl$startSeeding$1$error$1.$componentName = componentName;
            controlsControllerImpl$startSeeding$1$error$1.$remaining = (List) obj;
            controlsControllerImpl$startSeeding$1$error$1.this$0 = controlsControllerImpl;
            controlsControllerImpl$startSeeding$1$error$1.$callback = consumer;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$startSeeding$1$error$1);
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingController.LoadCallback
        public final void error(String str) {
            DelayableExecutor delayableExecutor = this.this$0.executor;
            ComponentName componentName = this.$componentName;
            Consumer consumer = this.$dataCallback;
            ControlsControllerImpl controlsControllerImpl = this.this$0;
            RunnableC13001 runnableC13001 = new RunnableC13001(1);
            runnableC13001.$componentName = componentName;
            runnableC13001.$control = consumer;
            runnableC13001.this$0 = controlsControllerImpl;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(runnableC13001);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsControllerImpl$refreshStatus$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC13001 implements Runnable {
        public /* synthetic */ Object $componentName;
        public /* synthetic */ Object $control;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ControlsControllerImpl this$0;

        public /* synthetic */ RunnableC13001(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    Favorites favorites = Favorites.INSTANCE;
                    if (favorites.updateControls((ComponentName) this.$componentName, CollectionsKt__CollectionsJVMKt.listOf((Control) this.$control))) {
                        this.this$0.persistenceWrapper.storeFavorites(favorites.getAllStructures());
                        break;
                    }
                    break;
                case 1:
                    List<StructureInfo> structuresForComponent = Favorites.INSTANCE.getStructuresForComponent((ComponentName) this.$componentName);
                    ControlsControllerImpl controlsControllerImpl = this.this$0;
                    ComponentName componentName = (ComponentName) this.$componentName;
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = structuresForComponent.iterator();
                    while (true) {
                        int i = 0;
                        if (!it.hasNext()) {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                arrayList2.add(((ControlStatus) obj).getControl().getControlId());
                            }
                            ((Consumer) this.$control).accept(ControlsControllerKt.createLoadDataObject(arrayList, arrayList2, true));
                            break;
                        } else {
                            StructureInfo structureInfo = (StructureInfo) it.next();
                            List<ControlInfo> controls = structureInfo.getControls();
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(controls, 10));
                            Iterator<T> it2 = controls.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(controlsControllerImpl.createRemovedStatus(componentName, (ControlInfo) it2.next(), structureInfo.getStructure(), false));
                            }
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList3);
                        }
                    }
                default:
                    this.this$0.seedFavoritesForComponents((List) this.$componentName, (Consumer) this.$control);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsControllerImpl$removeFavorites$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC13011 implements Runnable {
        public /* synthetic */ Object $componentName;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ControlsControllerImpl this$0;

        public /* synthetic */ RunnableC13011(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Set<String> setEmptySet;
            switch (this.$r8$classId) {
                case 0:
                    Favorites favorites = Favorites.INSTANCE;
                    if (favorites.removeStructures((ComponentName) this.$componentName)) {
                        this.this$0.persistenceWrapper.storeFavorites(favorites.getAllStructures());
                    }
                    this.this$0.authorizedPanelsRepository.removeAuthorizedPanels(SetsKt__SetsJVMKt.setOf(((ComponentName) this.$componentName).getPackageName()));
                    break;
                case 1:
                    ControlsControllerImpl controlsControllerImpl = this.this$0;
                    boolean z = controlsControllerImpl.seedingInProgress;
                    Consumer consumer = (Consumer) this.$componentName;
                    if (z) {
                        controlsControllerImpl.seedingCallbacks.add(consumer);
                        break;
                    } else {
                        consumer.accept(Boolean.FALSE);
                        break;
                    }
                case 2:
                    List list = (List) this.$componentName;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ControlsServiceInfo) it.next()).componentName);
                    }
                    Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
                    List<StructureInfo> allStructures = Favorites.INSTANCE.getAllStructures();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allStructures, 10));
                    Iterator<T> it2 = allStructures.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((StructureInfo) it2.next()).getComponentName());
                    }
                    Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList2);
                    boolean z2 = false;
                    SharedPreferences sharedPreferences = this.this$0.userFileManager.getSharedPreferences(DeviceControlsControllerImpl.PREFS_CONTROLS_FILE, 0, this.this$0.userTracker.getUserId());
                    Set<String> stringSet = sharedPreferences.getStringSet(DeviceControlsControllerImpl.PREFS_CONTROLS_SEEDING_COMPLETED, new LinkedHashSet());
                    Set set3 = set;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set3, 10));
                    Iterator it3 = set3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((ComponentName) it3.next()).getPackageName());
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    if (stringSet == null || (setEmptySet = CollectionsKt___CollectionsKt.intersect(stringSet, arrayList3)) == null) {
                        setEmptySet = SetsKt__SetsKt.emptySet();
                    }
                    editorEdit.putStringSet(DeviceControlsControllerImpl.PREFS_CONTROLS_SEEDING_COMPLETED, setEmptySet).apply();
                    Set set4 = set2;
                    Set<ComponentName> setSubtract = CollectionsKt___CollectionsKt.subtract(set4, set3);
                    ControlsControllerImpl controlsControllerImpl2 = this.this$0;
                    for (ComponentName componentName : setSubtract) {
                        Favorites favorites2 = Favorites.INSTANCE;
                        componentName.getClass();
                        favorites2.removeStructures(componentName);
                        controlsControllerImpl2.bindingController.onComponentRemoved(componentName);
                        z2 = true;
                    }
                    if (!this.this$0.getAuxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getFavorites().isEmpty()) {
                        Set<ComponentName> setSubtract2 = CollectionsKt___CollectionsKt.subtract(set3, set4);
                        ControlsControllerImpl controlsControllerImpl3 = this.this$0;
                        for (ComponentName componentName2 : setSubtract2) {
                            AuxiliaryPersistenceWrapper auxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = controlsControllerImpl3.getAuxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
                            componentName2.getClass();
                            List<StructureInfo> cachedFavoritesAndRemoveFor = auxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.getCachedFavoritesAndRemoveFor(componentName2);
                            if (!cachedFavoritesAndRemoveFor.isEmpty()) {
                                Iterator<T> it4 = cachedFavoritesAndRemoveFor.iterator();
                                while (it4.hasNext()) {
                                    Favorites.INSTANCE.replaceControls((StructureInfo) it4.next());
                                }
                                z2 = true;
                            }
                        }
                        Set<ComponentName> setIntersect = CollectionsKt___CollectionsKt.intersect(set3, set4);
                        ControlsControllerImpl controlsControllerImpl4 = this.this$0;
                        for (ComponentName componentName3 : setIntersect) {
                            AuxiliaryPersistenceWrapper auxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core2 = controlsControllerImpl4.getAuxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
                            componentName3.getClass();
                            auxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core2.getCachedFavoritesAndRemoveFor(componentName3);
                        }
                    }
                    if (z2) {
                        Log.d(ControlsControllerImpl.TAG, "Detected change in available services, storing updated favorites");
                        this.this$0.persistenceWrapper.storeFavorites(Favorites.INSTANCE.getAllStructures());
                        break;
                    }
                    break;
                default:
                    Favorites favorites3 = Favorites.INSTANCE;
                    favorites3.replaceControls((StructureInfo) this.$componentName);
                    this.this$0.persistenceWrapper.storeFavorites(favorites3.getAllStructures());
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.controller.ControlsControllerImpl$startSeeding$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C13021 implements ControlsBindingController.LoadCallback {
        public /* synthetic */ Consumer $callback;
        public /* synthetic */ ComponentName $componentName;
        public /* synthetic */ boolean $didAnyFail;
        public /* synthetic */ List $remaining;
        public /* synthetic */ ControlsControllerImpl this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            DelayableExecutor delayableExecutor = this.this$0.executor;
            ControlsControllerImpl controlsControllerImpl = this.this$0;
            Consumer consumer = this.$callback;
            ComponentName componentName = this.$componentName;
            List list = this.$remaining;
            boolean z = this.$didAnyFail;
            ControlsControllerImpl$startSeeding$1$accept$1 controlsControllerImpl$startSeeding$1$accept$1 = new ControlsControllerImpl$startSeeding$1$accept$1();
            controlsControllerImpl$startSeeding$1$accept$1.$controls = (List) obj;
            controlsControllerImpl$startSeeding$1$accept$1.this$0 = controlsControllerImpl;
            controlsControllerImpl$startSeeding$1$accept$1.$callback = consumer;
            controlsControllerImpl$startSeeding$1$accept$1.$componentName = componentName;
            controlsControllerImpl$startSeeding$1$accept$1.$remaining = list;
            controlsControllerImpl$startSeeding$1$accept$1.$didAnyFail = z;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$startSeeding$1$accept$1);
        }

        @Override // com.android.systemui.controls.controller.ControlsBindingController.LoadCallback
        public final void error(String str) {
            Log.e(ControlsControllerImpl.TAG, "Unable to seed favorites: " + str);
            DelayableExecutor delayableExecutor = this.this$0.executor;
            Consumer consumer = this.$callback;
            ComponentName componentName = this.$componentName;
            ControlsControllerImpl controlsControllerImpl = this.this$0;
            List list = this.$remaining;
            ControlsControllerImpl$startSeeding$1$error$1 controlsControllerImpl$startSeeding$1$error$1 = new ControlsControllerImpl$startSeeding$1$error$1(0);
            controlsControllerImpl$startSeeding$1$error$1.$callback = consumer;
            controlsControllerImpl$startSeeding$1$error$1.$componentName = componentName;
            controlsControllerImpl$startSeeding$1$error$1.this$0 = controlsControllerImpl;
            controlsControllerImpl$startSeeding$1$error$1.$remaining = list;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$startSeeding$1$error$1);
        }
    }

    public ControlsControllerImpl(Context context, DelayableExecutor delayableExecutor, ControlsUiController controlsUiController, SelectedComponentRepository selectedComponentRepository, ControlsBindingController controlsBindingController, ControlsListingController controlsListingController, UserFileManager userFileManager, UserTracker userTracker, AuthorizedPanelsRepository authorizedPanelsRepository, Optional<ControlsFavoritePersistenceWrapper> optional, DumpManager dumpManager) {
        this.context = context;
        this.executor = delayableExecutor;
        this.uiController = controlsUiController;
        this.selectedComponentRepository = selectedComponentRepository;
        this.bindingController = controlsBindingController;
        this.listingController = controlsListingController;
        this.userFileManager = userFileManager;
        this.userTracker = userTracker;
        this.authorizedPanelsRepository = authorizedPanelsRepository;
        this.userChanging = true;
        UserHandle userHandle = userTracker.getUserHandle();
        this.currentUser = userHandle;
        this.userStructure = new UserStructure(context, userHandle, userFileManager);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.persistenceWrapper = optional.orElseGet(anonymousClass1);
        this.auxiliaryPersistenceWrapper = new AuxiliaryPersistenceWrapper(this.userStructure.getAuxiliaryFile(), delayableExecutor);
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.controls.controller.ControlsControllerImpl$restoreFinishedReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (intent.getIntExtra("android.intent.extra.USER_ID", -10000) == this.this$0.getCurrentUserId()) {
                    DelayableExecutor delayableExecutor2 = this.this$0.executor;
                    ControlsControllerImpl controlsControllerImpl = this.this$0;
                    ControlsControllerImpl$restoreFinishedReceiver$1$onReceive$1 controlsControllerImpl$restoreFinishedReceiver$1$onReceive$1 = new ControlsControllerImpl$restoreFinishedReceiver$1$onReceive$1();
                    controlsControllerImpl$restoreFinishedReceiver$1$onReceive$1.this$0 = controlsControllerImpl;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor2).execute(controlsControllerImpl$restoreFinishedReceiver$1$onReceive$1);
                }
            }
        };
        this.restoreFinishedReceiver = broadcastReceiver;
        this.settingObserver = new ContentObserver() { // from class: com.android.systemui.controls.controller.ControlsControllerImpl$settingObserver$1
            {
                super(null);
            }

            public final void onChange(boolean z, Collection collection, int i, int i2) {
                ControlsControllerImpl controlsControllerImpl = this.this$0;
                if (controlsControllerImpl.userChanging || i2 != controlsControllerImpl.getCurrentUserId()) {
                    return;
                }
                this.this$0.resetFavorites();
            }
        };
        ControlsControllerImpl$listingCallback$1 controlsControllerImpl$listingCallback$1 = new ControlsControllerImpl$listingCallback$1();
        controlsControllerImpl$listingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.listingCallback = controlsControllerImpl$listingCallback$1;
        dumpManager.registerDumpable(this);
        resetFavorites();
        this.userChanging = false;
        context.registerReceiver(broadcastReceiver, new IntentFilter(BackupHelper.ACTION_RESTORE_FINISHED), "com.android.systemui.permission.SELF", null, 4);
        ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) controlsListingController;
        controlsListingControllerImpl.getClass();
        controlsListingControllerImpl.addCallback((ControlsListingController.ControlsListingCallback) controlsControllerImpl$listingCallback$1);
    }

    @VisibleForTesting
    public static /* synthetic */ void getAuxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getRestoreFinishedReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getSettingObserver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    private final void setValuesForUser(UserHandle userHandle) {
        Log.d(TAG, "Changing to user: " + userHandle);
        this.currentUser = userHandle;
        UserStructure userStructure = new UserStructure(this.context, userHandle, this.userFileManager);
        this.userStructure = userStructure;
        this.persistenceWrapper.changeFileAndBackupManager(userStructure.getFile(), new BackupManager(this.userStructure.getUserContext()));
        this.auxiliaryPersistenceWrapper.changeFile(this.userStructure.getAuxiliaryFile());
        resetFavorites();
        this.bindingController.changeUser(userHandle);
        this.listingController.changeUser(userHandle);
        this.userChanging = false;
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public void action(ComponentName componentName, ControlInfo controlInfo, ControlAction controlAction) {
        if (confirmAvailability()) {
            this.bindingController.action(componentName, controlInfo, controlAction);
        }
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public void addFavorite(ComponentName componentName, CharSequence charSequence, ControlInfo controlInfo) {
        if (confirmAvailability()) {
            DelayableExecutor delayableExecutor = this.executor;
            RunnableC12991 runnableC12991 = new RunnableC12991(0);
            runnableC12991.$componentName = componentName;
            runnableC12991.$structureName = charSequence;
            runnableC12991.$controlInfo = controlInfo;
            runnableC12991.this$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(runnableC12991);
        }
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public boolean addSeedingFavoritesCallback(Consumer<Boolean> consumer) {
        if (!this.seedingInProgress) {
            return false;
        }
        DelayableExecutor delayableExecutor = this.executor;
        RunnableC13011 runnableC13011 = new RunnableC13011(1);
        runnableC13011.this$0 = this;
        runnableC13011.$componentName = consumer;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(runnableC13011);
        return true;
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public void bindComponentForPanel(ComponentName componentName) {
        this.bindingController.bindServiceForPanel(componentName);
    }

    @Override // com.android.systemui.controls.controller.ControlsController, com.android.systemui.util.UserAwareController
    public void changeUser(UserHandle userHandle) {
        this.userChanging = true;
        if (Intrinsics.areEqual(this.currentUser, userHandle)) {
            this.userChanging = false;
        } else {
            setValuesForUser(userHandle);
        }
    }

    public final boolean confirmAvailability() {
        if (!this.userChanging) {
            return true;
        }
        Log.w(TAG, "Controls not available while user is changing");
        return false;
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public int countFavoritesForComponent(ComponentName componentName) {
        return Favorites.INSTANCE.getControlsForComponent(componentName).size();
    }

    public final ControlStatus createRemovedStatus(ComponentName componentName, ControlInfo controlInfo, CharSequence charSequence, boolean z) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(componentName.getPackageName());
        return new ControlStatus(new Control.StatelessBuilder(controlInfo.getControlId(), PendingIntent.getActivity(this.context, componentName.hashCode(), intent, 67108864)).setTitle(controlInfo.getControlTitle()).setSubtitle(controlInfo.getControlSubtitle()).setStructure(charSequence).setDeviceType(controlInfo.getDeviceType()).build(), componentName, true, z);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("ControlsController state:");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  Changing users: ", this.userChanging);
        printWriter.println("  Current user: " + this.currentUser.getIdentifier());
        printWriter.println("  Favorites:");
        for (StructureInfo structureInfo : Favorites.INSTANCE.getAllStructures()) {
            printWriter.println("    " + structureInfo);
            Iterator<T> it = structureInfo.getControls().iterator();
            while (it.hasNext()) {
                printWriter.println("      " + ((ControlInfo) it.next()));
            }
        }
        printWriter.println(this.bindingController.toString());
    }

    public final AuxiliaryPersistenceWrapper getAuxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.auxiliaryPersistenceWrapper;
    }

    @Override // com.android.systemui.controls.controller.ControlsController, com.android.systemui.util.UserAwareController
    public int getCurrentUserId() {
        return this.currentUser.getIdentifier();
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public List<StructureInfo> getFavorites() {
        return Favorites.INSTANCE.getAllStructures();
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public List<StructureInfo> getFavoritesForComponent(ComponentName componentName) {
        return Favorites.INSTANCE.getStructuresForComponent(componentName);
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public List<ControlInfo> getFavoritesForStructure(ComponentName componentName, CharSequence charSequence) {
        return Favorites.INSTANCE.getControlsForStructure(new StructureInfo(componentName, charSequence, CollectionsKt__CollectionsKt.emptyList()));
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public SelectedItem getPreferredSelection() {
        return this.uiController.getPreferredSelectedItem(getFavorites());
    }

    public final BroadcastReceiver getRestoreFinishedReceiver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.restoreFinishedReceiver;
    }

    public final ContentObserver getSettingObserver$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.settingObserver;
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public void loadForComponent(ComponentName componentName, Consumer<ControlsController.LoadData> consumer, Consumer<Runnable> consumer2) {
        if (!confirmAvailability()) {
            int i = 1;
            if (this.userChanging) {
                DelayableExecutor delayableExecutor = this.executor;
                RunnableC12991 runnableC12991 = new RunnableC12991(i);
                runnableC12991.this$0 = this;
                runnableC12991.$componentName = componentName;
                runnableC12991.$structureName = consumer;
                runnableC12991.$controlInfo = consumer2;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).executeDelayed(runnableC12991, 500L, TimeUnit.MILLISECONDS);
            }
            consumer.accept(ControlsControllerKt.createLoadDataObject(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), true));
        }
        ControlsBindingController controlsBindingController = this.bindingController;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$componentName = componentName;
        anonymousClass2.$dataCallback = consumer;
        VarHandle.storeStoreFence();
        consumer2.accept(controlsBindingController.bindAndLoad(componentName, anonymousClass2));
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public void onActionResponse(ComponentName componentName, String str, int i) {
        if (confirmAvailability()) {
            this.uiController.onActionResponse(componentName, str, i);
        }
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public void refreshStatus(ComponentName componentName, Control control) {
        if (!confirmAvailability()) {
            Log.d(TAG, "Controls not available");
            return;
        }
        if (control.getStatus() == 1) {
            DelayableExecutor delayableExecutor = this.executor;
            RunnableC13001 runnableC13001 = new RunnableC13001(0);
            runnableC13001.$componentName = componentName;
            runnableC13001.$control = control;
            runnableC13001.this$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(runnableC13001);
        }
        this.uiController.onRefreshState(componentName, CollectionsKt__CollectionsJVMKt.listOf(control));
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public boolean removeFavorites(ComponentName componentName) {
        int i = 0;
        if (!confirmAvailability()) {
            return false;
        }
        DelayableExecutor delayableExecutor = this.executor;
        RunnableC13011 runnableC13011 = new RunnableC13011(i);
        runnableC13011.$componentName = componentName;
        runnableC13011.this$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(runnableC13011);
        return true;
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public void replaceFavoritesForStructure(StructureInfo structureInfo) {
        if (confirmAvailability()) {
            DelayableExecutor delayableExecutor = this.executor;
            RunnableC13011 runnableC13011 = new RunnableC13011(3);
            runnableC13011.$componentName = structureInfo;
            runnableC13011.this$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(runnableC13011);
        }
    }

    public final void resetFavorites() {
        Favorites favorites = Favorites.INSTANCE;
        favorites.getClass();
        Favorites.clear();
        favorites.load(this.persistenceWrapper.readFavorites());
        AuthorizedPanelsRepository authorizedPanelsRepository = this.authorizedPanelsRepository;
        List<StructureInfo> allStructures = favorites.getAllStructures();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allStructures, 10));
        Iterator<T> it = allStructures.iterator();
        while (it.hasNext()) {
            arrayList.add(((StructureInfo) it.next()).getComponentName().getPackageName());
        }
        authorizedPanelsRepository.addAuthorizedPanels(CollectionsKt___CollectionsKt.toSet(arrayList));
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public void seedFavoritesForComponents(List<ComponentName> list, Consumer<SeedResponse> consumer) {
        if (this.seedingInProgress || list.isEmpty()) {
            return;
        }
        if (confirmAvailability()) {
            this.seedingInProgress = true;
            startSeeding(list, consumer, false);
            return;
        }
        if (!this.userChanging) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                consumer.accept(new SeedResponse(((ComponentName) it.next()).getPackageName(), false));
            }
            return;
        }
        DelayableExecutor delayableExecutor = this.executor;
        RunnableC13001 runnableC13001 = new RunnableC13001(2);
        runnableC13001.this$0 = this;
        runnableC13001.$componentName = list;
        runnableC13001.$control = consumer;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).executeDelayed(runnableC13001, 500L, TimeUnit.MILLISECONDS);
    }

    public final void setAuxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(AuxiliaryPersistenceWrapper auxiliaryPersistenceWrapper) {
        this.auxiliaryPersistenceWrapper = auxiliaryPersistenceWrapper;
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public void setPreferredSelection(SelectedItem selectedItem) {
        this.selectedComponentRepository.setSelectedComponent(new SelectedComponentRepository.SelectedComponent(selectedItem));
    }

    public final void startSeeding(List list, Consumer consumer, boolean z) {
        if (list.isEmpty()) {
            boolean z2 = !z;
            this.seedingInProgress = false;
            Iterator<T> it = this.seedingCallbacks.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(Boolean.valueOf(z2));
            }
            this.seedingCallbacks.clear();
            return;
        }
        ComponentName componentName = (ComponentName) list.get(0);
        Log.d(TAG, "Beginning request to seed favorites for: " + componentName);
        List listDrop = CollectionsKt___CollectionsKt.drop(list, 1);
        ControlsBindingController controlsBindingController = this.bindingController;
        C13021 c13021 = new C13021();
        c13021.this$0 = this;
        c13021.$callback = consumer;
        c13021.$componentName = componentName;
        c13021.$remaining = listDrop;
        c13021.$didAnyFail = z;
        VarHandle.storeStoreFence();
        controlsBindingController.bindAndLoadSuggested(componentName, c13021);
    }

    @Override // com.android.systemui.controls.controller.ControlsController
    public void subscribeToFavorites(StructureInfo structureInfo) {
        if (confirmAvailability()) {
            this.bindingController.subscribe(structureInfo);
        }
    }

    public final void unsubscribe() {
        if (confirmAvailability()) {
            ((ControlsBindingControllerImpl) this.bindingController).unsubscribe();
        }
    }
}
