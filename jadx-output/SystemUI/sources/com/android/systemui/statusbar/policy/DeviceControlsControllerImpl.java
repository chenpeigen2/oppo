package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.qs.pipeline.domain.autoaddable.DeviceControlsAutoAddable$autoAddSignal$1$callback$1;
import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.statusbar.policy.DeviceControlsController;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceControlsControllerImpl implements DeviceControlsController {
    public static final Companion Companion = new Companion();
    public static final String PREFS_CONTROLS_FILE = "controls_prefs";
    public static final String PREFS_CONTROLS_SEEDING_COMPLETED = "SeedingCompleted";
    private static final String TAG = "DeviceControlsControllerImpl";
    private DeviceControlsController.Callback callback;
    private final Context context;
    private final ControlsComponent controlsComponent;
    private final DeviceControlsControllerImpl$listingCallback$1 listingCallback;
    private Integer position;
    private final SecureSettings secureSettings;
    private final UserContextProvider userContextProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.DeviceControlsControllerImpl$setCallback$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DeviceControlsControllerImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    DeviceControlsControllerImpl$listingCallback$1 deviceControlsControllerImpl$listingCallback$1 = this.this$0.listingCallback;
                    ControlsListingControllerImpl controlsListingControllerImpl = (ControlsListingControllerImpl) ((ControlsListingController) obj);
                    controlsListingControllerImpl.getClass();
                    controlsListingControllerImpl.addCallback((ControlsListingController.ControlsListingCallback) deviceControlsControllerImpl$listingCallback$1);
                    break;
                case 1:
                    if (!((ControlsController) obj).getFavorites().isEmpty()) {
                        this.this$0.setPosition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(3);
                        this.this$0.fireControlsUpdate();
                        break;
                    }
                    break;
                case 2:
                    DeviceControlsControllerImpl$listingCallback$1 deviceControlsControllerImpl$listingCallback$12 = this.this$0.listingCallback;
                    ControlsListingControllerImpl controlsListingControllerImpl2 = (ControlsListingControllerImpl) ((ControlsListingController) obj);
                    controlsListingControllerImpl2.getClass();
                    controlsListingControllerImpl2.removeCallback((ControlsListingController.ControlsListingCallback) deviceControlsControllerImpl$listingCallback$12);
                    break;
                default:
                    DeviceControlsControllerImpl$listingCallback$1 deviceControlsControllerImpl$listingCallback$13 = this.this$0.listingCallback;
                    ControlsListingControllerImpl controlsListingControllerImpl3 = (ControlsListingControllerImpl) ((ControlsListingController) obj);
                    controlsListingControllerImpl3.getClass();
                    controlsListingControllerImpl3.removeCallback((ControlsListingController.ControlsListingCallback) deviceControlsControllerImpl$listingCallback$13);
                    break;
            }
        }
    }

    public DeviceControlsControllerImpl(Context context, ControlsComponent controlsComponent, UserContextProvider userContextProvider, SecureSettings secureSettings) {
        this.context = context;
        this.controlsComponent = controlsComponent;
        this.userContextProvider = userContextProvider;
        this.secureSettings = secureSettings;
        DeviceControlsControllerImpl$listingCallback$1 deviceControlsControllerImpl$listingCallback$1 = new DeviceControlsControllerImpl$listingCallback$1();
        deviceControlsControllerImpl$listingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.listingCallback = deviceControlsControllerImpl$listingCallback$1;
    }

    public static final void access$seedFavorites(DeviceControlsControllerImpl deviceControlsControllerImpl, List list) throws Resources.NotFoundException {
        String[] stringArray = deviceControlsControllerImpl.context.getResources().getStringArray(R.array.config_controlsPreferredPackages);
        SharedPreferences sharedPreferences = deviceControlsControllerImpl.userContextProvider.getUserContext().getSharedPreferences(PREFS_CONTROLS_FILE, 0);
        Set<String> stringSet = sharedPreferences.getStringSet(PREFS_CONTROLS_SEEDING_COMPLETED, SetsKt__SetsKt.emptySet());
        if (stringSet == null) {
            stringSet = SetsKt__SetsKt.emptySet();
        }
        ControlsController controlsController = deviceControlsControllerImpl.controlsComponent.getControlsController().get();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < Math.min(2, stringArray.length); i++) {
            String str = stringArray[i];
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ControlsServiceInfo controlsServiceInfo = (ControlsServiceInfo) it.next();
                if (str.equals(controlsServiceInfo.componentName.getPackageName()) && !stringSet.contains(str)) {
                    if (controlsController.countFavoritesForComponent(controlsServiceInfo.componentName) > 0) {
                        addPackageToSeededSet(sharedPreferences, str);
                    } else if (controlsServiceInfo.getPanelActivity() != null) {
                        addPackageToSeededSet(sharedPreferences, str);
                    } else {
                        arrayList.add(controlsServiceInfo.componentName);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        DeviceControlsControllerImpl$seedFavorites$2 deviceControlsControllerImpl$seedFavorites$2 = new DeviceControlsControllerImpl$seedFavorites$2();
        deviceControlsControllerImpl$seedFavorites$2.this$0 = deviceControlsControllerImpl;
        deviceControlsControllerImpl$seedFavorites$2.$prefs = sharedPreferences;
        VarHandle.storeStoreFence();
        controlsController.seedFavoritesForComponents(arrayList, deviceControlsControllerImpl$seedFavorites$2);
    }

    public static void addPackageToSeededSet(SharedPreferences sharedPreferences, String str) {
        Set<String> stringSet = sharedPreferences.getStringSet(PREFS_CONTROLS_SEEDING_COMPLETED, SetsKt__SetsKt.emptySet());
        if (stringSet == null) {
            stringSet = SetsKt__SetsKt.emptySet();
        }
        Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(stringSet);
        mutableSet.add(str);
        sharedPreferences.edit().putStringSet(PREFS_CONTROLS_SEEDING_COMPLETED, mutableSet).apply();
    }

    public final void fireControlsUpdate() {
        Log.i(TAG, "Setting DeviceControlsTile position: " + this.position);
        DeviceControlsController.Callback callback = this.callback;
        if (callback != null) {
            ((DeviceControlsAutoAddable$autoAddSignal$1$callback$1) callback).onControlsUpdate(this.position);
        }
    }

    public final Integer getPosition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.position;
    }

    public final void removeCallback() {
        this.position = null;
        this.callback = null;
        Optional<ControlsListingController> controlsListingController = this.controlsComponent.getControlsListingController();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        controlsListingController.ifPresent(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.policy.DeviceControlsController
    public void setCallback(DeviceControlsController.Callback callback) {
        if (!this.controlsComponent.featureEnabled) {
            DeviceControlsAutoAddable$autoAddSignal$1$callback$1 deviceControlsAutoAddable$autoAddSignal$1$callback$1 = (DeviceControlsAutoAddable$autoAddSignal$1$callback$1) callback;
            deviceControlsAutoAddable$autoAddSignal$1$callback$1.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(new AutoAddSignal.Remove(deviceControlsAutoAddable$autoAddSignal$1$callback$1.this$0.spec));
            return;
        }
        removeCallback();
        this.callback = callback;
        int i = 1;
        if (this.secureSettings.getInt("controls_enabled", 1) == 0) {
            fireControlsUpdate();
            return;
        }
        Optional<ControlsController> controlsController = this.controlsComponent.getControlsController();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        controlsController.ifPresent(anonymousClass1);
        Optional<ControlsListingController> controlsListingController = this.controlsComponent.getControlsListingController();
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(0);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        controlsListingController.ifPresent(anonymousClass12);
    }

    public final void setPosition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(Integer num) {
        this.position = num;
    }
}
