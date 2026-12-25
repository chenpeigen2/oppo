package com.android.systemui.controls.panels;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.UserHandle;
import com.android.systemui.R;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl;
import com.android.systemui.util.kotlin.SharedPreferencesExt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthorizedPanelsRepositoryImpl implements AuthorizedPanelsRepository {
    public static final Companion Companion = new Companion();
    private static final String KEY = "authorized_panels";
    private final Context context;
    private final UserFileManager userFileManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AuthorizedPanelsRepositoryImpl(Context context, UserFileManager userFileManager, UserTracker userTracker) {
        this.context = context;
        this.userFileManager = userFileManager;
        this.userTracker = userTracker;
    }

    @Override // com.android.systemui.controls.panels.AuthorizedPanelsRepository
    public void addAuthorizedPanels(Set<String> set) {
        SharedPreferences sharedPreferencesInstantiateSharedPrefs = instantiateSharedPrefs(this.userTracker.getUserHandle());
        Set<String> stringSet = sharedPreferencesInstantiateSharedPrefs.getStringSet(KEY, SetsKt__SetsKt.emptySet());
        stringSet.getClass();
        sharedPreferencesInstantiateSharedPrefs.edit().putStringSet(KEY, SetsKt___SetsKt.plus((Set) stringSet, (Iterable) set)).apply();
    }

    @Override // com.android.systemui.controls.panels.AuthorizedPanelsRepository
    public Set<String> getAuthorizedPanels() {
        Set<String> stringSet = instantiateSharedPrefs(this.userTracker.getUserHandle()).getStringSet(KEY, SetsKt__SetsKt.emptySet());
        stringSet.getClass();
        return stringSet;
    }

    @Override // com.android.systemui.controls.panels.AuthorizedPanelsRepository
    public Set<String> getPreferredPackages() {
        return ArraysKt___ArraysKt.toSet(this.context.getResources().getStringArray(R.array.config_controlsPreferredPackages));
    }

    public final SharedPreferences instantiateSharedPrefs(UserHandle userHandle) {
        SharedPreferences sharedPreferences = this.userFileManager.getSharedPreferences(DeviceControlsControllerImpl.PREFS_CONTROLS_FILE, 0, userHandle.getIdentifier());
        if (sharedPreferences.getStringSet(KEY, null) == null) {
            sharedPreferences.edit().putStringSet(KEY, getPreferredPackages()).apply();
        }
        return sharedPreferences;
    }

    @Override // com.android.systemui.controls.panels.AuthorizedPanelsRepository
    public Flow observeAuthorizedPanels(UserHandle userHandle) {
        SharedPreferences sharedPreferencesInstantiateSharedPrefs = instantiateSharedPrefs(userHandle);
        Flow flowOnStart = FlowKt.onStart(SharedPreferencesExt.INSTANCE.observe(sharedPreferencesInstantiateSharedPrefs), new AuthorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$emitOnStart$1(2, null));
        AuthorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1 authorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1 = new AuthorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1();
        authorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        authorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1.this$0 = this;
        authorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1.$prefs$inlined = sharedPreferencesInstantiateSharedPrefs;
        VarHandle.storeStoreFence();
        return authorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1;
    }

    @Override // com.android.systemui.controls.panels.AuthorizedPanelsRepository
    public void removeAuthorizedPanels(Set<String> set) {
        SharedPreferences sharedPreferencesInstantiateSharedPrefs = instantiateSharedPrefs(this.userTracker.getUserHandle());
        Set<String> stringSet = sharedPreferencesInstantiateSharedPrefs.getStringSet(KEY, SetsKt__SetsKt.emptySet());
        stringSet.getClass();
        sharedPreferencesInstantiateSharedPrefs.edit().putStringSet(KEY, SetsKt___SetsKt.minus((Set) stringSet, (Iterable) set)).apply();
    }
}
