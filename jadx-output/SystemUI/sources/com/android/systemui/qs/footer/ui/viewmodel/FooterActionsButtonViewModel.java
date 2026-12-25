package com.android.systemui.qs.footer.ui.viewmodel;

import android.content.Context;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface FooterActionsButtonViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PowerActionViewModel implements FooterActionsButtonViewModel {
        private final Context context;
        public final int iconTintFallback;
        private final Function1 onClick;
        private final Icon icon = new Icon.Resource(R.drawable.ic_qs_footer_power, new ContentDescription.Resource(R.string.accessibility_quick_settings_power_menu));
        public final int backgroundColorFallback = R.attr.shadeActive;

        public PowerActionViewModel(Context context, Function1 function1) {
            this.context = context;
            this.onClick = function1;
            this.iconTintFallback = Utils.getColorAttrDefaultColor(R.attr.onShadeActive, 0, context);
        }

        public final Function1 component2() {
            return this.onClick;
        }

        public final PowerActionViewModel copy(Context context, Function1 function1) {
            return new PowerActionViewModel(context, function1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PowerActionViewModel)) {
                return false;
            }
            PowerActionViewModel powerActionViewModel = (PowerActionViewModel) obj;
            return Intrinsics.areEqual(this.context, powerActionViewModel.context) && Intrinsics.areEqual(this.onClick, powerActionViewModel.onClick);
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public int getBackgroundColorFallback() {
            return this.backgroundColorFallback;
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public Integer getIconTintFallback() {
            return Integer.valueOf(this.iconTintFallback);
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public int getId() {
            return R.id.pm_lite;
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public Function1 getOnClick() {
            return this.onClick;
        }

        public final int hashCode() {
            return this.onClick.hashCode() + (this.context.hashCode() * 31);
        }

        public String toString() {
            return "PowerActionViewModel(context=" + this.context + ", onClick=" + this.onClick + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingsActionViewModel implements FooterActionsButtonViewModel {
        private final Context context;
        public final int iconTintFallback;
        private final Function1 onClick;
        private final Icon icon = new Icon.Resource(R.drawable.ic_qs_footer_settings, new ContentDescription.Resource(R.string.accessibility_quick_settings_settings));
        public final int backgroundColorFallback = R.attr.shadeInactive;

        public SettingsActionViewModel(Context context, Function1 function1) {
            this.context = context;
            this.onClick = function1;
            this.iconTintFallback = Utils.getColorAttrDefaultColor(R.attr.onShadeInactiveVariant, 0, context);
        }

        public final Function1 component2() {
            return this.onClick;
        }

        public final SettingsActionViewModel copy(Context context, Function1 function1) {
            return new SettingsActionViewModel(context, function1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SettingsActionViewModel)) {
                return false;
            }
            SettingsActionViewModel settingsActionViewModel = (SettingsActionViewModel) obj;
            return Intrinsics.areEqual(this.context, settingsActionViewModel.context) && Intrinsics.areEqual(this.onClick, settingsActionViewModel.onClick);
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public int getBackgroundColorFallback() {
            return this.backgroundColorFallback;
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public Integer getIconTintFallback() {
            return Integer.valueOf(this.iconTintFallback);
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public int getId() {
            return R.id.settings_button_container;
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public Function1 getOnClick() {
            return this.onClick;
        }

        public final int hashCode() {
            return this.onClick.hashCode() + (this.context.hashCode() * 31);
        }

        public String toString() {
            return "SettingsActionViewModel(context=" + this.context + ", onClick=" + this.onClick + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UserSwitcherViewModel implements FooterActionsButtonViewModel {
        private final Icon icon;
        private final Integer iconTintFallback;
        private final Function1 onClick;

        public UserSwitcherViewModel(Icon icon, Function1 function1) {
            this.icon = icon;
            this.onClick = function1;
        }

        public final Icon component1() {
            return this.icon;
        }

        public final Function1 component2() {
            return this.onClick;
        }

        public final UserSwitcherViewModel copy(Icon icon, Function1 function1) {
            return new UserSwitcherViewModel(icon, function1);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UserSwitcherViewModel)) {
                return false;
            }
            UserSwitcherViewModel userSwitcherViewModel = (UserSwitcherViewModel) obj;
            return Intrinsics.areEqual(this.icon, userSwitcherViewModel.icon) && Intrinsics.areEqual(this.onClick, userSwitcherViewModel.onClick);
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public int getBackgroundColorFallback() {
            return R.attr.shadeInactive;
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public Integer getIconTintFallback() {
            return this.iconTintFallback;
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public int getId() {
            return R.id.multi_user_switch;
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public Function1 getOnClick() {
            return this.onClick;
        }

        public final int hashCode() {
            return this.onClick.hashCode() + (this.icon.hashCode() * 31);
        }

        public String toString() {
            return "UserSwitcherViewModel(icon=" + this.icon + ", onClick=" + this.onClick + ")";
        }
    }

    int getBackgroundColorFallback();

    Icon getIcon();

    Integer getIconTintFallback();

    int getId();

    Function1 getOnClick();
}
