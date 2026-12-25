package com.android.systemui.qs.footer.domain.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface FooterTextButtonModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FooterBasicButtonModel implements FooterTextButtonModel {
        public final boolean hasNewChanges;
        private final Icon icon;
        private final String text;

        public FooterBasicButtonModel(Icon icon, String str, boolean z) {
            this.icon = icon;
            this.text = str;
            this.hasNewChanges = z;
        }

        public final Icon component1() {
            return this.icon;
        }

        public final String component2() {
            return this.text;
        }

        public final FooterBasicButtonModel copy(Icon icon, String str, boolean z) {
            return new FooterBasicButtonModel(icon, str, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FooterBasicButtonModel)) {
                return false;
            }
            FooterBasicButtonModel footerBasicButtonModel = (FooterBasicButtonModel) obj;
            return Intrinsics.areEqual(this.icon, footerBasicButtonModel.icon) && Intrinsics.areEqual(this.text, footerBasicButtonModel.text) && this.hasNewChanges == footerBasicButtonModel.hasNewChanges;
        }

        @Override // com.android.systemui.qs.footer.domain.model.FooterTextButtonModel
        public boolean getHasNewChanges() {
            return this.hasNewChanges;
        }

        @Override // com.android.systemui.qs.footer.domain.model.FooterTextButtonModel
        public Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.footer.domain.model.FooterTextButtonModel
        public String getText() {
            return this.text;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.hasNewChanges) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.icon.hashCode() * 31, 31, this.text);
        }

        public String toString() {
            Icon icon = this.icon;
            String str = this.text;
            StringBuilder sb = new StringBuilder("FooterBasicButtonModel(icon=");
            sb.append(icon);
            sb.append(", text=");
            sb.append(str);
            sb.append(", hasNewChanges=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.hasNewChanges);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FooterForegroundServicesButtonModel implements FooterTextButtonModel {
        public final boolean displayText;
        public final int foregroundServicesCount;
        public final boolean hasNewChanges;
        private final Icon icon;
        private final String text;

        public FooterForegroundServicesButtonModel(Icon icon, String str, boolean z, boolean z2, int i) {
            this.icon = icon;
            this.text = str;
            this.hasNewChanges = z;
            this.displayText = z2;
            this.foregroundServicesCount = i;
        }

        public final Icon component1() {
            return this.icon;
        }

        public final String component2() {
            return this.text;
        }

        public final FooterForegroundServicesButtonModel copy(Icon icon, String str, boolean z, boolean z2, int i) {
            return new FooterForegroundServicesButtonModel(icon, str, z, z2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FooterForegroundServicesButtonModel)) {
                return false;
            }
            FooterForegroundServicesButtonModel footerForegroundServicesButtonModel = (FooterForegroundServicesButtonModel) obj;
            return Intrinsics.areEqual(this.icon, footerForegroundServicesButtonModel.icon) && Intrinsics.areEqual(this.text, footerForegroundServicesButtonModel.text) && this.hasNewChanges == footerForegroundServicesButtonModel.hasNewChanges && this.displayText == footerForegroundServicesButtonModel.displayText && this.foregroundServicesCount == footerForegroundServicesButtonModel.foregroundServicesCount;
        }

        public final boolean getDisplayText() {
            return this.displayText;
        }

        public final int getForegroundServicesCount() {
            return this.foregroundServicesCount;
        }

        @Override // com.android.systemui.qs.footer.domain.model.FooterTextButtonModel
        public boolean getHasNewChanges() {
            return this.hasNewChanges;
        }

        @Override // com.android.systemui.qs.footer.domain.model.FooterTextButtonModel
        public Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.footer.domain.model.FooterTextButtonModel
        public String getText() {
            return this.text;
        }

        public final int hashCode() {
            return Integer.hashCode(this.foregroundServicesCount) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.icon.hashCode() * 31, 31, this.text), 31, this.hasNewChanges), 31, this.displayText);
        }

        public String toString() {
            Icon icon = this.icon;
            String str = this.text;
            StringBuilder sb = new StringBuilder("FooterForegroundServicesButtonModel(icon=");
            sb.append(icon);
            sb.append(", text=");
            sb.append(str);
            sb.append(", hasNewChanges=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", displayText=", ", foregroundServicesCount=", sb, this.hasNewChanges, this.displayText);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.foregroundServicesCount, ")", sb);
        }
    }

    boolean getHasNewChanges();

    Icon getIcon();

    String getText();
}
