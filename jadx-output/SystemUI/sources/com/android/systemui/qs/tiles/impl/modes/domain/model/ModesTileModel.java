package com.android.systemui.qs.tiles.impl.modes.domain.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.common.shared.model.Icon;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ModesTileModel {
    private final List<ActiveMode> activeModes;
    private final Icon.Loaded icon;
    public final boolean isActivated;
    private final ZenMode quickMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ActiveMode {
        private final String id;
        private final String name;

        public ActiveMode(String str, String str2) {
            this.id = str;
            this.name = str2;
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final ActiveMode copy(String str, String str2) {
            return new ActiveMode(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActiveMode)) {
                return false;
            }
            ActiveMode activeMode = (ActiveMode) obj;
            return Intrinsics.areEqual(this.id, activeMode.id) && Intrinsics.areEqual(this.name, activeMode.name);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return this.name.hashCode() + (this.id.hashCode() * 31);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("ActiveMode(id=", this.id, ", name=", this.name, ")");
        }
    }

    public ModesTileModel(boolean z, List<ActiveMode> list, Icon.Loaded loaded, ZenMode zenMode) {
        this.isActivated = z;
        this.activeModes = list;
        this.icon = loaded;
        this.quickMode = zenMode;
    }

    public final List<ActiveMode> component2() {
        return this.activeModes;
    }

    public final Icon.Loaded component3() {
        return this.icon;
    }

    public final ZenMode component4() {
        return this.quickMode;
    }

    public final ModesTileModel copy(boolean z, List<ActiveMode> list, Icon.Loaded loaded, ZenMode zenMode) {
        return new ModesTileModel(z, list, loaded, zenMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModesTileModel)) {
            return false;
        }
        ModesTileModel modesTileModel = (ModesTileModel) obj;
        return this.isActivated == modesTileModel.isActivated && Intrinsics.areEqual(this.activeModes, modesTileModel.activeModes) && Intrinsics.areEqual(this.icon, modesTileModel.icon) && Intrinsics.areEqual(this.quickMode, modesTileModel.quickMode);
    }

    public final List<ActiveMode> getActiveModes() {
        return this.activeModes;
    }

    public final Icon.Loaded getIcon() {
        return this.icon;
    }

    public final ZenMode getQuickMode() {
        return this.quickMode;
    }

    public final int hashCode() {
        return this.quickMode.hashCode() + ((this.icon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isActivated) * 31, 31, this.activeModes)) * 31);
    }

    public String toString() {
        return "ModesTileModel(isActivated=" + this.isActivated + ", activeModes=" + this.activeModes + ", icon=" + this.icon + ", quickMode=" + this.quickMode + ")";
    }
}
