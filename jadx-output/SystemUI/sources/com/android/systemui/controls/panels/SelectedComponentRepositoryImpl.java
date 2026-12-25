package com.android.systemui.controls.panels;

import android.content.ComponentName;
import android.content.SharedPreferences;
import android.os.UserHandle;
import com.android.systemui.controls.panels.SelectedComponentRepository;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl;
import com.android.systemui.util.kotlin.SharedPreferencesExt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SelectedComponentRepositoryImpl implements SelectedComponentRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String PREF_COMPONENT = "controls_component";

    @Deprecated
    public static final String PREF_IS_PANEL = "controls_is_panel";

    @Deprecated
    public static final String PREF_STRUCTURE_OR_APP_NAME = "controls_structure";

    @Deprecated
    public static final String SHOULD_ADD_DEFAULT_PANEL = "should_add_default_panel";
    private final CoroutineDispatcher bgDispatcher;
    private final UserFileManager userFileManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SelectedComponentRepositoryImpl(UserFileManager userFileManager, UserTracker userTracker, CoroutineDispatcher coroutineDispatcher) {
        this.userFileManager = userFileManager;
        this.userTracker = userTracker;
        this.bgDispatcher = coroutineDispatcher;
    }

    @Override // com.android.systemui.controls.panels.SelectedComponentRepository
    public SelectedComponentRepository.SelectedComponent getSelectedComponent(UserHandle userHandle) {
        SharedPreferences sharedPreferencesForUser = getSharedPreferencesForUser(Intrinsics.areEqual(userHandle, UserHandle.CURRENT) ? this.userTracker.getUserId() : userHandle.getIdentifier());
        String string = sharedPreferencesForUser.getString(PREF_COMPONENT, null);
        if (string == null) {
            return null;
        }
        String string2 = sharedPreferencesForUser.getString(PREF_STRUCTURE_OR_APP_NAME, "");
        string2.getClass();
        return new SelectedComponentRepository.SelectedComponent(string2, ComponentName.unflattenFromString(string), sharedPreferencesForUser.getBoolean(PREF_IS_PANEL, false));
    }

    public final SharedPreferences getSharedPreferencesForUser(int i) {
        return this.userFileManager.getSharedPreferences(DeviceControlsControllerImpl.PREFS_CONTROLS_FILE, 0, i);
    }

    public final void removeSelectedComponent() {
        getSharedPreferencesForUser(this.userTracker.getUserId()).edit().remove(PREF_COMPONENT).remove(PREF_STRUCTURE_OR_APP_NAME).remove(PREF_IS_PANEL).apply();
    }

    @Override // com.android.systemui.controls.panels.SelectedComponentRepository
    public Flow selectedComponentFlow(UserHandle userHandle) {
        Flow flowOnStart = FlowKt.onStart(SharedPreferencesExt.INSTANCE.observe(getSharedPreferencesForUser(userHandle.getIdentifier())), new SelectedComponentRepositoryImpl$selectedComponentFlow$$inlined$emitOnStart$1(2, null));
        SelectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1 selectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1 = new SelectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1();
        selectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        selectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1.this$0 = this;
        selectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1.$userHandle$inlined = userHandle;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(selectedComponentRepositoryImpl$selectedComponentFlow$$inlined$map$1, this.bgDispatcher);
    }

    @Override // com.android.systemui.controls.panels.SelectedComponentRepository
    public void setSelectedComponent(SelectedComponentRepository.SelectedComponent selectedComponent) {
        SharedPreferences.Editor editorEdit = getSharedPreferencesForUser(this.userTracker.getUserId()).edit();
        ComponentName componentName = selectedComponent.getComponentName();
        editorEdit.putString(PREF_COMPONENT, componentName != null ? componentName.flattenToString() : null).putString(PREF_STRUCTURE_OR_APP_NAME, selectedComponent.getName()).putBoolean(PREF_IS_PANEL, selectedComponent.isPanel).apply();
    }

    @Override // com.android.systemui.controls.panels.SelectedComponentRepository
    public void setShouldAddDefaultComponent(boolean z) {
        getSharedPreferencesForUser(this.userTracker.getUserId()).edit().putBoolean(SHOULD_ADD_DEFAULT_PANEL, z).apply();
    }

    public final boolean shouldAddDefaultComponent() {
        return getSharedPreferencesForUser(this.userTracker.getUserId()).getBoolean(SHOULD_ADD_DEFAULT_PANEL, true);
    }
}
