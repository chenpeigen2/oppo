package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.interactor;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusDeviceLayoutConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusShortcutsUiState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Active extends OplusShortcutsUiState {
        public final int deviceId;
        private final OplusDeviceLayoutConfig layoutConfig;
        private final List<OplusShortcutListItem> shortcutList;

        /* JADX WARN: Multi-variable type inference failed */
        public Active(List<? extends OplusShortcutListItem> list, OplusDeviceLayoutConfig oplusDeviceLayoutConfig, int i) {
            this.shortcutList = list;
            this.layoutConfig = oplusDeviceLayoutConfig;
            this.deviceId = i;
        }

        public final List<OplusShortcutListItem> component1() {
            return this.shortcutList;
        }

        public final OplusDeviceLayoutConfig component2() {
            return this.layoutConfig;
        }

        public final Active copy(List<? extends OplusShortcutListItem> list, OplusDeviceLayoutConfig oplusDeviceLayoutConfig, int i) {
            return new Active(list, oplusDeviceLayoutConfig, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return Intrinsics.areEqual(this.shortcutList, active.shortcutList) && Intrinsics.areEqual(this.layoutConfig, active.layoutConfig) && this.deviceId == active.deviceId;
        }

        public final int getDeviceId() {
            return this.deviceId;
        }

        public final OplusDeviceLayoutConfig getLayoutConfig() {
            return this.layoutConfig;
        }

        public final List<OplusShortcutListItem> getShortcutList() {
            return this.shortcutList;
        }

        public final int hashCode() {
            return Integer.hashCode(this.deviceId) + ((this.layoutConfig.hashCode() + (this.shortcutList.hashCode() * 31)) * 31);
        }

        public String toString() {
            List<OplusShortcutListItem> list = this.shortcutList;
            OplusDeviceLayoutConfig oplusDeviceLayoutConfig = this.layoutConfig;
            StringBuilder sb = new StringBuilder("Active(shortcutList=");
            sb.append(list);
            sb.append(", layoutConfig=");
            sb.append(oplusDeviceLayoutConfig);
            sb.append(", deviceId=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.deviceId, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive extends OplusShortcutsUiState {
        public static final Inactive INSTANCE = new Inactive();
    }
}
