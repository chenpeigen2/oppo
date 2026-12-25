package com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel;

import com.android.systemui.common.shared.model.Color;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DeviceIconViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IsNotPlaying implements DeviceIconViewModel {
        private final Color backgroundColor;
        private final Icon icon;
        private final Color iconColor;

        public IsNotPlaying(Icon icon, Color color, Color color2) {
            this.icon = icon;
            this.iconColor = color;
            this.backgroundColor = color2;
        }

        public final Icon component1() {
            return this.icon;
        }

        public final Color component2() {
            return this.iconColor;
        }

        public final Color component3() {
            return this.backgroundColor;
        }

        public final IsNotPlaying copy(Icon icon, Color color, Color color2) {
            return new IsNotPlaying(icon, color, color2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IsNotPlaying)) {
                return false;
            }
            IsNotPlaying isNotPlaying = (IsNotPlaying) obj;
            return Intrinsics.areEqual(this.icon, isNotPlaying.icon) && Intrinsics.areEqual(this.iconColor, isNotPlaying.iconColor) && Intrinsics.areEqual(this.backgroundColor, isNotPlaying.backgroundColor);
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public Color getBackgroundColor() {
            return this.backgroundColor;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public Color getIconColor() {
            return this.iconColor;
        }

        public final int hashCode() {
            return this.backgroundColor.hashCode() + ((this.iconColor.hashCode() + (this.icon.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "IsNotPlaying(icon=" + this.icon + ", iconColor=" + this.iconColor + ", backgroundColor=" + this.backgroundColor + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IsPlaying implements DeviceIconViewModel {
        private final Color backgroundColor;
        private final Icon icon;
        private final Color iconColor;

        public IsPlaying(Icon icon, Color color, Color color2) {
            this.icon = icon;
            this.iconColor = color;
            this.backgroundColor = color2;
        }

        public final Icon component1() {
            return this.icon;
        }

        public final Color component2() {
            return this.iconColor;
        }

        public final Color component3() {
            return this.backgroundColor;
        }

        public final IsPlaying copy(Icon icon, Color color, Color color2) {
            return new IsPlaying(icon, color, color2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IsPlaying)) {
                return false;
            }
            IsPlaying isPlaying = (IsPlaying) obj;
            return Intrinsics.areEqual(this.icon, isPlaying.icon) && Intrinsics.areEqual(this.iconColor, isPlaying.iconColor) && Intrinsics.areEqual(this.backgroundColor, isPlaying.backgroundColor);
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public Color getBackgroundColor() {
            return this.backgroundColor;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public Color getIconColor() {
            return this.iconColor;
        }

        public final int hashCode() {
            return this.backgroundColor.hashCode() + ((this.iconColor.hashCode() + (this.icon.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "IsPlaying(icon=" + this.icon + ", iconColor=" + this.iconColor + ", backgroundColor=" + this.backgroundColor + ")";
        }
    }

    Color getBackgroundColor();

    Icon getIcon();

    Color getIconColor();
}
