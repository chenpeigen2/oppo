package com.android.systemui.statusbar.phone;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class StatusBarIconHolder {
    public static final Companion Companion = new Companion();
    private StatusBarIcon icon;
    public int tag;
    public int type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BindableIconHolder extends StatusBarIconHolder {
        private final ModernStatusBarViewCreator initializer;
        private final String slot;
        public int type = 5;
        public boolean isVisible = true;

        public BindableIconHolder(ModernStatusBarViewCreator modernStatusBarViewCreator, String str) {
            this.initializer = modernStatusBarViewCreator;
            this.slot = str;
        }

        public final ModernStatusBarViewCreator getInitializer() {
            return this.initializer;
        }

        public final String getSlot() {
            return this.slot;
        }

        @Override // com.android.systemui.statusbar.phone.StatusBarIconHolder
        public int getType() {
            return this.type;
        }

        @Override // com.android.systemui.statusbar.phone.StatusBarIconHolder
        public final boolean isVisible() {
            return this.isVisible;
        }

        @Override // com.android.systemui.statusbar.phone.StatusBarIconHolder
        public void setType$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(int i) {
            this.type = i;
        }

        @Override // com.android.systemui.statusbar.phone.StatusBarIconHolder
        public void setVisible(boolean z) {
            this.isVisible = z;
        }

        @Override // com.android.systemui.statusbar.phone.StatusBarIconHolder
        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("StatusBarIconHolder(type=BINDABLE, slot=", this.slot, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        @Deprecated
        public static /* synthetic */ void getTYPE_MOBILE_NEW$annotations() {
        }

        @Deprecated
        public static /* synthetic */ void getTYPE_WIFI_NEW$annotations() {
        }

        public final StatusBarIconHolder forNewWifiIcon() {
            StatusBarIconHolder statusBarIconHolder = new StatusBarIconHolder();
            statusBarIconHolder.setType$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(4);
            return statusBarIconHolder;
        }

        public final StatusBarIconHolder fromIcon(StatusBarIcon statusBarIcon) {
            StatusBarIconHolder statusBarIconHolder = new StatusBarIconHolder();
            statusBarIconHolder.setIcon(statusBarIcon);
            return statusBarIconHolder;
        }

        public final StatusBarIconHolder fromSubIdForModernMobileIcon(int i) {
            StatusBarIconHolder statusBarIconHolder = new StatusBarIconHolder();
            statusBarIconHolder.setType$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(3);
            statusBarIconHolder.tag = i;
            return statusBarIconHolder;
        }

        public final String getTypeString(int i) {
            return i != 0 ? i != 3 ? i != 4 ? "UNKNOWN" : "WIFI_NEW" : "MOBILE_NEW" : "ICON";
        }
    }

    public static final StatusBarIconHolder forNewWifiIcon() {
        return Companion.forNewWifiIcon();
    }

    public static final StatusBarIconHolder fromIcon(StatusBarIcon statusBarIcon) {
        return Companion.fromIcon(statusBarIcon);
    }

    public static final StatusBarIconHolder fromSubIdForModernMobileIcon(int i) {
        return Companion.fromSubIdForModernMobileIcon(i);
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public final StatusBarIcon getIcon() {
        return this.icon;
    }

    public final int getTag() {
        return this.tag;
    }

    public int getType() {
        return this.type;
    }

    public boolean isVisible() {
        if (getType() != 0) {
            return true;
        }
        StatusBarIcon statusBarIcon = this.icon;
        if (statusBarIcon != null) {
            return statusBarIcon.visible;
        }
        return false;
    }

    public final void setIcon(StatusBarIcon statusBarIcon) {
        this.icon = statusBarIcon;
    }

    public void setType$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(int i) {
        this.type = i;
    }

    public void setVisible(boolean z) {
        StatusBarIcon statusBarIcon;
        if (isVisible() == z || getType() != 0 || (statusBarIcon = this.icon) == null) {
            return;
        }
        statusBarIcon.visible = z;
    }

    public String toString() {
        String typeString = Companion.getTypeString(getType());
        int i = this.tag;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "StatusBarIconHolder(type=", typeString, " tag=", " visible="), isVisible());
    }
}
