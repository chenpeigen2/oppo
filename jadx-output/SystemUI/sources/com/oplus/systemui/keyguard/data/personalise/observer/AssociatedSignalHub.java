package com.oplus.systemui.keyguard.data.personalise.observer;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.collection.ArraySet;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockConfigRecord;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AssociatedSignalHub {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AssociatedSignalHub";
    public boolean childrenModeEnable;
    private final AssociatedSignalHub$childrenModeObserver$1 childrenModeObserver;
    private final ClockDirectionObserver clockDirectionListenerData;
    private final Context context;
    private final Set<AbstractObserver> dataAssociatedSwitchList;
    private final Lazy dataAssociatedSwitchObserver$delegate;
    private final Set<IDataChangedCallback> dataChangedCallbacks;
    public boolean dataObserverRegister;
    private final Set<AbstractObserver> dataSecondaryDislayAssociatedSwitchListy;
    private final Lazy dataSecondaryDislayAssociatedSwitchObserver$delegate;
    public boolean dataSecondaryDislayObserverRegister;
    private final KeyguardStyleClockEnabledSettingsObserver enabledSettingsObserver;
    public boolean fbeModeEnable;
    public boolean festivalWallpaperEnable;
    private final AssociatedSignalHub$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    private final LockPatternUtils lockPatternUtils;
    private final LunarSwitchObserver lunarSwitchListenerData;
    private String personalityData;
    private final PersonalityDataSettingsObserver personalityDataListenerData;
    private final PersonalityDataSettingsSecondaryDislayObserver personalityDataListenerDataSecondaryDislay;
    private String personalityDataSecondaryDislay;
    public boolean pictorialAutoPlayEnable;
    private final PictorialMediator pictorialMediator;
    private final SharedPreferences.OnSharedPreferenceChangeListener sharedPreferencesListener;
    public boolean sharedPreferencesListenerRegister;
    private final SharedPreferences sharedPrefs;
    public int state;
    private final Set<IStateChangedCallback> stateChangedCallbacks = new ArraySet(0);
    public boolean stateObserverRegister;
    public boolean superPowerSaveEnable;
    private final KeyguardUpdateMonitor updateMonitor;
    private final UserFileManager userFileManager;
    public boolean userSwitcherSecure;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IDataChangedCallback {
        default void onDataChanged(String str) {
        }

        default void onSecondaryDislayDataChanged(String str) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IStateChangedCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.personalise.observer.AssociatedSignalHub$startListening$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements PictorialStateWatcher.Observer {
        public /* synthetic */ AssociatedSignalHub this$0;

        @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
        public final void onPictorialAutoSwitchChange(boolean z) {
            AssociatedSignalHub associatedSignalHub = this.this$0;
            associatedSignalHub.pictorialAutoPlayEnable = z;
            associatedSignalHub.updateClockViewState();
        }

        @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
        public final void onPictorialFestivalWallpaperChange(boolean z) {
            AssociatedSignalHub associatedSignalHub = this.this$0;
            associatedSignalHub.festivalWallpaperEnable = z;
            associatedSignalHub.updateClockViewState();
        }

        @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
        public final void onPictorialMainSwitchChange(boolean z) {
            AssociatedSignalHub associatedSignalHub = this.this$0;
            boolean z2 = false;
            if (z && associatedSignalHub.pictorialMediator.isAutoPlaySwitchOn() && associatedSignalHub.pictorialMediator.mPictorialExist) {
                z2 = true;
            }
            associatedSignalHub.pictorialAutoPlayEnable = z2;
            associatedSignalHub.updateClockViewState();
        }
    }

    public AssociatedSignalHub(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, PictorialMediator pictorialMediator, UserFileManager userFileManager, UserTracker userTracker, LockPatternUtils lockPatternUtils) {
        this.context = context;
        this.updateMonitor = keyguardUpdateMonitor;
        this.pictorialMediator = pictorialMediator;
        this.userFileManager = userFileManager;
        this.userTracker = userTracker;
        this.lockPatternUtils = lockPatternUtils;
        AssociatedSignalHub$keyguardUpdateMonitorCallback$1 associatedSignalHub$keyguardUpdateMonitorCallback$1 = new AssociatedSignalHub$keyguardUpdateMonitorCallback$1();
        associatedSignalHub$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = associatedSignalHub$keyguardUpdateMonitorCallback$1;
        this.dataChangedCallbacks = new ArraySet(0);
        KeyguardStyleClockEnabledSettingsObserver keyguardStyleClockEnabledSettingsObserver = new KeyguardStyleClockEnabledSettingsObserver(context);
        this.enabledSettingsObserver = keyguardStyleClockEnabledSettingsObserver;
        PersonalityDataSettingsObserver personalityDataSettingsObserver = new PersonalityDataSettingsObserver(context, userFileManager);
        this.personalityDataListenerData = personalityDataSettingsObserver;
        PersonalityDataSettingsSecondaryDislayObserver personalityDataSettingsSecondaryDislayObserver = new PersonalityDataSettingsSecondaryDislayObserver(context, userFileManager);
        this.personalityDataListenerDataSecondaryDislay = personalityDataSettingsSecondaryDislayObserver;
        ClockDirectionObserver clockDirectionObserver = new ClockDirectionObserver(context);
        this.clockDirectionListenerData = clockDirectionObserver;
        LunarSwitchObserver lunarSwitchObserver = new LunarSwitchObserver(context);
        this.lunarSwitchListenerData = lunarSwitchObserver;
        this.dataAssociatedSwitchList = SetsKt__SetsKt.setOf((Object[]) new AbstractObserver[]{keyguardStyleClockEnabledSettingsObserver, personalityDataSettingsObserver, clockDirectionObserver, lunarSwitchObserver});
        AssociatedSignalHub$$ExternalSyntheticLambda0 associatedSignalHub$$ExternalSyntheticLambda0 = new AssociatedSignalHub$$ExternalSyntheticLambda0(0);
        associatedSignalHub$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dataAssociatedSwitchObserver$delegate = LazyKt__LazyJVMKt.lazy(associatedSignalHub$$ExternalSyntheticLambda0);
        this.dataSecondaryDislayAssociatedSwitchListy = SetsKt__SetsKt.setOf((Object[]) new AbstractObserver[]{keyguardStyleClockEnabledSettingsObserver, personalityDataSettingsSecondaryDislayObserver, clockDirectionObserver, lunarSwitchObserver});
        AssociatedSignalHub$$ExternalSyntheticLambda0 associatedSignalHub$$ExternalSyntheticLambda02 = new AssociatedSignalHub$$ExternalSyntheticLambda0(1);
        associatedSignalHub$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.dataSecondaryDislayAssociatedSwitchObserver$delegate = LazyKt__LazyJVMKt.lazy(associatedSignalHub$$ExternalSyntheticLambda02);
        AssociatedSignalHub$childrenModeObserver$1 associatedSignalHub$childrenModeObserver$1 = new AssociatedSignalHub$childrenModeObserver$1();
        associatedSignalHub$childrenModeObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.childrenModeObserver = associatedSignalHub$childrenModeObserver$1;
        this.sharedPrefs = userFileManager.getSharedPreferences("quick_affordance_selections", 0, userTracker.getUserId());
        AssociatedSignalHub$sharedPreferencesListener$1 associatedSignalHub$sharedPreferencesListener$1 = new AssociatedSignalHub$sharedPreferencesListener$1();
        associatedSignalHub$sharedPreferencesListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sharedPreferencesListener = associatedSignalHub$sharedPreferencesListener$1;
        this.state = 2;
    }

    public static final void access$clearUserSwitcherSecureIfReady(AssociatedSignalHub associatedSignalHub, String str, int i) {
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        boolean zIsUserUnlocked = associatedSignalHub.updateMonitor.mUserManager.isUserUnlocked(i);
        boolean z = associatedSignalHub.userSwitcherSecure && (i == currentUser) && zIsUserUnlocked;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            boolean z2 = associatedSignalHub.userSwitcherSecure;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" currentUser=");
            sb.append(currentUser);
            sb.append(" userId=");
            sb.append(i);
            OplusLockIconView$$ExternalSyntheticOutline0.m(" unlocked=", " userSwitcherSecure=", sb, zIsUserUnlocked, z2);
            sb.append(" shouldClear=");
            sb.append(z);
            Log.d("SystemUi--Keyguard", "AssociatedSignalHub-->".concat(sb.toString()));
        }
        if (z) {
            associatedSignalHub.userSwitcherSecure = false;
            associatedSignalHub.updateFbeMode(str.concat("_clearUserSwitcherSecure"));
        }
    }

    public static final void access$updatePersonalityData(AssociatedSignalHub associatedSignalHub) {
        associatedSignalHub.personalityData = associatedSignalHub.personalityDataListenerData.getData();
        Iterator<T> it = associatedSignalHub.dataChangedCallbacks.iterator();
        while (it.hasNext()) {
            ((KeyguardStyleClockControllerImpl.AnonymousClass4) ((IDataChangedCallback) it.next())).onDataChanged(associatedSignalHub.personalityData);
        }
    }

    public static final void access$updatePersonalityDataSecondaryDislay(AssociatedSignalHub associatedSignalHub) {
        associatedSignalHub.personalityDataSecondaryDislay = associatedSignalHub.personalityDataListenerDataSecondaryDislay.getData();
        Iterator<T> it = associatedSignalHub.dataChangedCallbacks.iterator();
        while (it.hasNext()) {
            ((KeyguardStyleClockControllerImpl.AnonymousClass4) ((IDataChangedCallback) it.next())).onSecondaryDislayDataChanged(associatedSignalHub.personalityDataSecondaryDislay);
        }
    }

    private final IObserverListener getDataAssociatedSwitchObserver() {
        return (IObserverListener) this.dataAssociatedSwitchObserver$delegate.getValue();
    }

    private final IObserverListener getDataSecondaryDislayAssociatedSwitchObserver() {
        return (IObserverListener) this.dataSecondaryDislayAssociatedSwitchObserver$delegate.getValue();
    }

    private final int getNewViewState() {
        int i = this.pictorialAutoPlayEnable ? 10 : 2;
        if (this.festivalWallpaperEnable) {
            i |= 66;
        }
        if (this.superPowerSaveEnable) {
            i |= 50;
        }
        if (this.childrenModeEnable) {
            i |= 34;
        }
        return (this.fbeModeEnable || this.userSwitcherSecure) ? i | 34 : i;
    }

    public final void addDataChangedCallback(IDataChangedCallback iDataChangedCallback) {
        this.dataChangedCallbacks.add(iDataChangedCallback);
        startListening();
        KeyguardStyleClockControllerImpl.AnonymousClass4 anonymousClass4 = (KeyguardStyleClockControllerImpl.AnonymousClass4) iDataChangedCallback;
        anonymousClass4.onDataChanged(this.personalityDataListenerData.getData());
        anonymousClass4.onSecondaryDislayDataChanged(this.personalityDataListenerDataSecondaryDislay.getData());
    }

    public final void addStateChangedCallback(IStateChangedCallback iStateChangedCallback) {
        this.stateChangedCallbacks.add(iStateChangedCallback);
        startListening();
        ((KeyguardStyleClockControllerImpl.C20623) iStateChangedCallback).onStateChanged(this.state);
    }

    public final boolean getChildrenModeEnable() {
        return this.childrenModeEnable;
    }

    public final boolean getFestivalWallpaperEnable() {
        return this.festivalWallpaperEnable;
    }

    public final String getPersonalityData() {
        return this.personalityData;
    }

    public final String getPersonalityDataSecondaryDislay() {
        return this.personalityDataSecondaryDislay;
    }

    public final boolean getPictorialAutoPlayEnable() {
        return this.pictorialAutoPlayEnable;
    }

    public final int getState() {
        return this.state;
    }

    public final boolean getSuperPowerSaveEnable() {
        return this.superPowerSaveEnable;
    }

    public final void recordDataSecondaryDislaySwitchState() {
        if (this.dataSecondaryDislayObserverRegister) {
            for (Object obj : this.dataSecondaryDislayAssociatedSwitchListy) {
                if (obj instanceof IPersonalityDataRecorder) {
                    ((IPersonalityDataRecorder) obj).readContentValue$3();
                }
            }
            this.enabledSettingsObserver.getClass();
            this.personalityDataSecondaryDislay = this.personalityDataListenerDataSecondaryDislay.getData();
        }
    }

    public final void recordDataSwitchState() {
        if (this.dataObserverRegister) {
            for (Object obj : this.dataAssociatedSwitchList) {
                if (obj instanceof IPersonalityDataRecorder) {
                    ((IPersonalityDataRecorder) obj).readContentValue$3();
                }
            }
            this.enabledSettingsObserver.getClass();
            this.personalityData = this.personalityDataListenerData.getData();
        }
    }

    public final void recordStateSwitchState() {
        if (this.stateObserverRegister) {
            this.pictorialAutoPlayEnable = this.pictorialMediator.isAutoPlaySwitchOn() && this.pictorialMediator.mPictorialExist;
            this.pictorialMediator.getClass();
            this.festivalWallpaperEnable = PictorialMediator.sPictorialFestivalWallpaperUsed.get() && this.pictorialMediator.mPictorialExist && !((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().isConfigPackageAsGalleryClock();
            this.superPowerSaveEnable = CommonSettingsValueProxy.Companion.getSuperPowerSaveState(this.context) == 1;
            this.childrenModeEnable = ChildrenModeObserver.getInstance().mIsChildrenMode;
            this.fbeModeEnable = KeyguardUtils.Companion.isSystemFbeMode(this.context);
            updateClockViewState();
        }
    }

    public final void removeCallback(IStateChangedCallback iStateChangedCallback) {
        this.stateChangedCallbacks.remove(iStateChangedCallback);
        if (this.sharedPreferencesListenerRegister) {
            this.sharedPrefs.unregisterOnSharedPreferenceChangeListener(this.sharedPreferencesListener);
        }
    }

    public final void removeDataChangedCallback(IDataChangedCallback iDataChangedCallback) {
        this.dataChangedCallbacks.remove(iDataChangedCallback);
    }

    public final void startListening() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor.getCurrentUser(), "startListening user: ", "AssociatedSignalHub-->", "SystemUi--Keyguard");
        }
        if (!this.stateChangedCallbacks.isEmpty() && !this.stateObserverRegister) {
            this.updateMonitor.registerCallback(this.keyguardUpdateMonitorCallback);
            PictorialStateWatcher pictorialStateWatcher = PictorialStateWatcher.getInstance();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            pictorialStateWatcher.addCallback((PictorialStateWatcher.Observer) anonymousClass2);
            ChildrenModeObserver.getInstance().addListener(this.childrenModeObserver);
            this.stateObserverRegister = true;
            recordStateSwitchState();
        }
        if (!this.dataChangedCallbacks.isEmpty() && !this.dataObserverRegister) {
            for (AbstractObserver abstractObserver : this.dataAssociatedSwitchList) {
                abstractObserver.register(this.context, false);
                abstractObserver.addListener(getDataAssociatedSwitchObserver());
            }
            this.dataObserverRegister = true;
            recordDataSwitchState();
        }
        if (!this.dataChangedCallbacks.isEmpty() && !this.dataSecondaryDislayObserverRegister) {
            for (AbstractObserver abstractObserver2 : this.dataSecondaryDislayAssociatedSwitchListy) {
                abstractObserver2.register(this.context, false);
                abstractObserver2.addListener(getDataSecondaryDislayAssociatedSwitchObserver());
            }
            this.dataSecondaryDislayObserverRegister = true;
            recordDataSecondaryDislaySwitchState();
        }
        if (this.sharedPreferencesListenerRegister) {
            return;
        }
        this.sharedPrefs.registerOnSharedPreferenceChangeListener(this.sharedPreferencesListener);
        this.sharedPreferencesListenerRegister = true;
        updateAffordanceConfig();
    }

    public final void updateAffordanceConfig() {
        AffordanceSqlHelper.Companion companion = AffordanceSqlHelper.Companion;
        KeyguardStyleClockConfigRecord.INSTANCE.updateAffordanceConfig(this.context, companion.getInstance().queryStartSelection(this.context), companion.getInstance().queryEndSelection(this.context), true, true, this.userFileManager);
    }

    public final void updateClockViewState() {
        int newViewState = getNewViewState();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "AssociatedSignalHub-->".concat(MutableVectorKt$$ExternalSyntheticOutline0.m("updateCurrentState: state=", this.state, newViewState, ", newState=", " ")));
        }
        if (newViewState != this.state) {
            this.state = newViewState;
            Iterator<T> it = this.stateChangedCallbacks.iterator();
            while (it.hasNext()) {
                ((KeyguardStyleClockControllerImpl.C20623) ((IStateChangedCallback) it.next())).onStateChanged(newViewState);
            }
        }
    }

    public final void updateFbeMode(String str) {
        boolean zIsSystemFbeMode = KeyguardUtils.Companion.isSystemFbeMode(this.context);
        boolean z = this.fbeModeEnable;
        boolean z2 = zIsSystemFbeMode != z;
        if (zIsSystemFbeMode != z) {
            this.fbeModeEnable = zIsSystemFbeMode;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("AssociatedSignalHub-->", "SystemUi--Keyguard", KeyguardLogger$$ExternalSyntheticOutline0.m("updateFbeMode reason=", str, " fbeMode=", zIsSystemFbeMode, " changed="), z2);
        }
        updateClockViewState();
    }
}
