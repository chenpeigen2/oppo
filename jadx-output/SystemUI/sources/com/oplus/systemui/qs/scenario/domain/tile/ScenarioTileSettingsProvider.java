package com.oplus.systemui.qs.scenario.domain.tile;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import com.android.systemui.util.settings.SettingsProxy;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider;
import com.oplus.systemui.scenario.host.api.data.model.ScenarioTileSettingsActionInfo;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.TileHandlerThread;
import dagger.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileSettingsProvider implements ScenarioTileActionProvider.ScenarioTileStateWriteProvider, ScenarioTileActionProvider.ScenarioTileStateReadProvider, ScenarioTileActionProvider {
    public static final Companion Companion = new Companion();
    private static final String GLOBAL = "Global";
    private static final String SECURE = "Secure";
    private static final String SYSTEM = "System";
    private static final String TAG = "ScenarioTileSettingsProvider";
    private final MutableStateFlow _tileState;
    private final Lazy globalSettings;
    private final Handler handler;
    public boolean isListening;
    private final ScenarioTileSettingsProvider$observer$1 observer;
    private final Lazy secureSettings;
    private final ScenarioTileSettingsActionInfo settingsInfo;
    private final Lazy systemSettings;
    private final StateFlow tileState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ScenarioTileSettingsProviderFactory {
        ScenarioTileSettingsProvider create(ScenarioTileSettingsActionInfo scenarioTileSettingsActionInfo);
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileSettingsProvider$observer$1] */
    public ScenarioTileSettingsProvider(ScenarioTileSettingsActionInfo scenarioTileSettingsActionInfo, Lazy lazy, Lazy lazy2, Lazy lazy3) {
        this.settingsInfo = scenarioTileSettingsActionInfo;
        this.systemSettings = lazy;
        this.secureSettings = lazy2;
        this.globalSettings = lazy3;
        final Handler handler = new Handler(TileHandlerThread.Companion.getInstance().getLooper());
        this.handler = handler;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow("");
        this._tileState = MutableStateFlow;
        this.tileState = FlowKt.asStateFlow(MutableStateFlow);
        this.observer = new ContentObserver(handler) { // from class: com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileSettingsProvider$observer$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                super.onChange(z, uri);
                this.this$0.queryTileStateValue();
            }
        };
    }

    private final SettingsProxy getSettings() {
        String owner = this.settingsInfo.getOwner();
        int iHashCode = owner.hashCode();
        if (iHashCode != -1822406761) {
            if (iHashCode != -1803461041) {
                if (iHashCode == 2135814083 && owner.equals(GLOBAL)) {
                    return (SettingsProxy) this.globalSettings.get();
                }
            } else if (owner.equals(SYSTEM)) {
                return (SettingsProxy) this.systemSettings.get();
            }
        } else if (owner.equals(SECURE)) {
            return (SettingsProxy) this.secureSettings.get();
        }
        return (SettingsProxy) this.systemSettings.get();
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateReadProvider
    public StateFlow getTileState() {
        return this.tileState;
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateReadProvider
    public final boolean isActive() {
        return Intrinsics.areEqual(getTileState().getValue(), this.settingsInfo.getOn()) || Intrinsics.areEqual(getTileState().getValue(), this.settingsInfo.getInoperable());
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateReadProvider
    public final boolean isInoperable() {
        return Intrinsics.areEqual(getTileState().getValue(), this.settingsInfo.getInoperable());
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateReadProvider
    public final boolean isUnavailable() {
        return Intrinsics.areEqual(getTileState().getValue(), this.settingsInfo.getUnavailable());
    }

    public final void queryTileStateValue() {
        String key = this.settingsInfo.getKey();
        String off = this.settingsInfo.getOff();
        if (off == null) {
            off = "";
        }
        String string = getSettings().getString(key);
        if (string != null) {
            off = string;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardSettingProvider$$ExternalSyntheticOutline0.m("queryTileStateValue: state = ", off, "ScenarioTileSettingsProvider-->", "SystemUi--QuickSettings");
        }
        this._tileState.setValue(off);
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateReadProvider
    public void setListening(boolean z) {
        if (this.isListening != z) {
            SettingsProxy settings = getSettings();
            if (z) {
                settings.registerContentObserverSync(settings.getUriFor(this.settingsInfo.getKey()), false, (ContentObserver) this.observer);
                queryTileStateValue();
            } else {
                settings.unregisterContentObserverSync(this.observer);
            }
            this.isListening = z;
        }
    }

    @Override // com.oplus.systemui.qs.scenario.domain.tile.ScenarioTileActionProvider.ScenarioTileStateWriteProvider
    public String switchTileState(boolean z, boolean z2, boolean z3) {
        String on;
        if (z2) {
            on = this.settingsInfo.getUnavailable();
        } else if (z3) {
            on = this.settingsInfo.getInoperable();
        } else {
            ScenarioTileSettingsActionInfo scenarioTileSettingsActionInfo = this.settingsInfo;
            on = z ? scenarioTileSettingsActionInfo.getOn() : scenarioTileSettingsActionInfo.getOff();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "ScenarioTileSettingsProvider-->".concat("switchTileState: state = " + on + ", settingsInfo = " + this.settingsInfo));
        }
        String key = this.settingsInfo.getKey();
        if (on == null) {
            on = "";
        }
        getSettings().putString(key, on);
        return null;
    }
}
