package com.android.systemui.keyboard.shortcut.ui.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModelKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ShortcutCustomizationUiState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AddShortcutDialog implements ShortcutCustomizationUiState {
        private final ShortcutKey.Icon.ResIdIcon defaultCustomShortcutModifierKey;
        private final String errorMessage;
        private final List<ShortcutKey> pressedKeys;
        private final String pressedKeysDescription;
        private final String shortcutLabel;

        /* JADX WARN: Multi-variable type inference failed */
        public AddShortcutDialog(String str, String str2, ShortcutKey.Icon.ResIdIcon resIdIcon, List<? extends ShortcutKey> list, String str3) {
            this.shortcutLabel = str;
            this.errorMessage = str2;
            this.defaultCustomShortcutModifierKey = resIdIcon;
            this.pressedKeys = list;
            this.pressedKeysDescription = str3;
        }

        public static /* synthetic */ AddShortcutDialog copy$default(AddShortcutDialog addShortcutDialog, String str, List list, String str2, int i) {
            String str3 = addShortcutDialog.shortcutLabel;
            ShortcutKey.Icon.ResIdIcon resIdIcon = addShortcutDialog.defaultCustomShortcutModifierKey;
            if ((i & 8) != 0) {
                list = addShortcutDialog.pressedKeys;
            }
            List list2 = list;
            if ((i & 16) != 0) {
                str2 = addShortcutDialog.pressedKeysDescription;
            }
            return addShortcutDialog.copy(str3, str, resIdIcon, list2, str2);
        }

        public final String component1() {
            return this.shortcutLabel;
        }

        public final String component2() {
            return this.errorMessage;
        }

        public final ShortcutKey.Icon.ResIdIcon component3() {
            return this.defaultCustomShortcutModifierKey;
        }

        public final List<ShortcutKey> component4() {
            return this.pressedKeys;
        }

        public final String component5() {
            return this.pressedKeysDescription;
        }

        public final AddShortcutDialog copy(String str, String str2, ShortcutKey.Icon.ResIdIcon resIdIcon, List<? extends ShortcutKey> list, String str3) {
            return new AddShortcutDialog(str, str2, resIdIcon, list, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AddShortcutDialog)) {
                return false;
            }
            AddShortcutDialog addShortcutDialog = (AddShortcutDialog) obj;
            return Intrinsics.areEqual(this.shortcutLabel, addShortcutDialog.shortcutLabel) && Intrinsics.areEqual(this.errorMessage, addShortcutDialog.errorMessage) && Intrinsics.areEqual(this.defaultCustomShortcutModifierKey, addShortcutDialog.defaultCustomShortcutModifierKey) && Intrinsics.areEqual(this.pressedKeys, addShortcutDialog.pressedKeys) && Intrinsics.areEqual(this.pressedKeysDescription, addShortcutDialog.pressedKeysDescription);
        }

        public final ShortcutKey.Icon.ResIdIcon getDefaultCustomShortcutModifierKey() {
            return this.defaultCustomShortcutModifierKey;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final List<ShortcutKey> getPressedKeys() {
            return this.pressedKeys;
        }

        public final String getPressedKeysDescription() {
            return this.pressedKeysDescription;
        }

        public final String getShortcutLabel() {
            return this.shortcutLabel;
        }

        public final int hashCode() {
            return this.pressedKeysDescription.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.defaultCustomShortcutModifierKey.drawableResId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.shortcutLabel.hashCode() * 31, 31, this.errorMessage), 31), 31, this.pressedKeys);
        }

        public String toString() {
            String str = this.shortcutLabel;
            String str2 = this.errorMessage;
            ShortcutKey.Icon.ResIdIcon resIdIcon = this.defaultCustomShortcutModifierKey;
            List<ShortcutKey> list = this.pressedKeys;
            String str3 = this.pressedKeysDescription;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("AddShortcutDialog(shortcutLabel=", str, ", errorMessage=", str2, ", defaultCustomShortcutModifierKey=");
            sbM.append(resIdIcon);
            sbM.append(", pressedKeys=");
            sbM.append(list);
            sbM.append(", pressedKeysDescription=");
            return DebugInfo$$ExternalSyntheticOutline0.m(sbM, str3, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeleteShortcutDialog implements ShortcutCustomizationUiState {
        public static final DeleteShortcutDialog INSTANCE = new DeleteShortcutDialog();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof DeleteShortcutDialog);
        }

        public final int hashCode() {
            return -1302184232;
        }

        public String toString() {
            return "DeleteShortcutDialog";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive implements ShortcutCustomizationUiState {
        public static final Inactive INSTANCE = new Inactive();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Inactive);
        }

        public final int hashCode() {
            return -141128182;
        }

        public String toString() {
            return WifiNetworkModelKt.TYPE_INACTIVE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResetShortcutDialog implements ShortcutCustomizationUiState {
        public static final ResetShortcutDialog INSTANCE = new ResetShortcutDialog();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetShortcutDialog);
        }

        public final int hashCode() {
            return 1087295838;
        }

        public String toString() {
            return "ResetShortcutDialog";
        }
    }
}
