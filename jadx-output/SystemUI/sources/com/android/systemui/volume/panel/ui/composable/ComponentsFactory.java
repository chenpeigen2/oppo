package com.android.systemui.volume.panel.ui.composable;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.volume.panel.shared.model.VolumePanelUiComponent;
import java.util.Map;
import javax.inject.Provider;
import kotlin.collections.MapsKt__MapsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ComponentsFactory {
    private final Map<String, Provider> componentByKey;

    public ComponentsFactory(Map<String, Provider> map) {
        this.componentByKey = map;
    }

    public final VolumePanelUiComponent createComponent(String str) {
        if (this.componentByKey.containsKey(str)) {
            return (VolumePanelUiComponent) ((Provider) MapsKt__MapsKt.getValue(this.componentByKey, str)).get();
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) Bundler$$ExternalSyntheticOutline0.m("Component for key=", str, " is not bound."));
        return null;
    }
}
