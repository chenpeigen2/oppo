package com.android.systemui.qs.tiles.base.shared.model;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.Switch;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSTileState {
    public static final Companion Companion = new Companion();
    private final ActivationState activationState;
    private final CharSequence contentDescription;
    private final EnabledState enabledState;
    private final String expandedAccessibilityClassName;
    private final Icon icon;
    private final CharSequence label;
    private final CharSequence secondaryLabel;
    private final SideViewIcon sideViewIcon;
    private final CharSequence stateDescription;
    private final Set<UserAction> supportedActions;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ActivationState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActivationState[] $VALUES;
        public static final ActivationState ACTIVE;
        public static final Companion Companion;
        public static final ActivationState INACTIVE;
        public static final ActivationState UNAVAILABLE;
        private final int legacyState;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final ActivationState valueOf(int i) {
                return i != 1 ? i != 2 ? ActivationState.UNAVAILABLE : ActivationState.ACTIVE : ActivationState.INACTIVE;
            }
        }

        static {
            ActivationState activationState = new ActivationState("UNAVAILABLE", 0, 0);
            UNAVAILABLE = activationState;
            ActivationState activationState2 = new ActivationState("ACTIVE", 1, 2);
            ACTIVE = activationState2;
            ActivationState activationState3 = new ActivationState("INACTIVE", 2, 1);
            INACTIVE = activationState3;
            ActivationState[] activationStateArr = {activationState, activationState2, activationState3};
            $VALUES = activationStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(activationStateArr);
            Companion = new Companion();
        }

        public ActivationState(String str, int i, int i2) {
            this.legacyState = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ActivationState valueOf(String str) {
            return (ActivationState) Enum.valueOf(ActivationState.class, str);
        }

        public static ActivationState[] values() {
            return (ActivationState[]) $VALUES.clone();
        }

        public final int getLegacyState() {
            return this.legacyState;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Builder {
        private CharSequence contentDescription;
        private Icon icon;
        private CharSequence label;
        private CharSequence secondaryLabel;
        private CharSequence stateDescription;
        private ActivationState activationState = ActivationState.INACTIVE;
        private Set<? extends UserAction> supportedActions = SetsKt__SetsJVMKt.setOf(UserAction.CLICK);
        private SideViewIcon sideViewIcon = SideViewIcon.None.INSTANCE;
        private EnabledState enabledState = EnabledState.ENABLED;
        private KClass expandedAccessibilityClass = Reflection.getOrCreateKotlinClass(Switch.class);

        public Builder(Icon icon, CharSequence charSequence) {
            this.icon = icon;
            this.label = charSequence;
        }

        public final QSTileState build() {
            Icon icon = this.icon;
            CharSequence charSequence = this.label;
            ActivationState activationState = this.activationState;
            CharSequence charSequence2 = this.secondaryLabel;
            Set<? extends UserAction> set = this.supportedActions;
            CharSequence charSequence3 = this.contentDescription;
            CharSequence charSequence4 = this.stateDescription;
            SideViewIcon sideViewIcon = this.sideViewIcon;
            EnabledState enabledState = this.enabledState;
            KClass kClass = this.expandedAccessibilityClass;
            return new QSTileState(icon, charSequence, activationState, charSequence2, set, charSequence3, charSequence4, sideViewIcon, enabledState, kClass != null ? kClass.getQualifiedName() : null);
        }

        public final ActivationState getActivationState() {
            return this.activationState;
        }

        public final CharSequence getContentDescription() {
            return this.contentDescription;
        }

        public final EnabledState getEnabledState() {
            return this.enabledState;
        }

        public final KClass getExpandedAccessibilityClass() {
            return this.expandedAccessibilityClass;
        }

        public final Icon getIcon() {
            return this.icon;
        }

        public final CharSequence getLabel() {
            return this.label;
        }

        public final CharSequence getSecondaryLabel() {
            return this.secondaryLabel;
        }

        public final SideViewIcon getSideViewIcon() {
            return this.sideViewIcon;
        }

        public final CharSequence getStateDescription() {
            return this.stateDescription;
        }

        public final Set<UserAction> getSupportedActions() {
            return this.supportedActions;
        }

        public final void setActivationState(ActivationState activationState) {
            this.activationState = activationState;
        }

        public final void setContentDescription(CharSequence charSequence) {
            this.contentDescription = charSequence;
        }

        public final void setEnabledState(EnabledState enabledState) {
            this.enabledState = enabledState;
        }

        public final void setExpandedAccessibilityClass(KClass kClass) {
            this.expandedAccessibilityClass = kClass;
        }

        public final void setIcon(Icon icon) {
            this.icon = icon;
        }

        public final void setLabel(CharSequence charSequence) {
            this.label = charSequence;
        }

        public final void setSecondaryLabel(CharSequence charSequence) {
            this.secondaryLabel = charSequence;
        }

        public final void setSideViewIcon(SideViewIcon sideViewIcon) {
            this.sideViewIcon = sideViewIcon;
        }

        public final void setStateDescription(CharSequence charSequence) {
            this.stateDescription = charSequence;
        }

        public final void setSupportedActions(Set<? extends UserAction> set) {
            this.supportedActions = set;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class EnabledState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EnabledState[] $VALUES;
        public static final EnabledState DISABLED;
        public static final EnabledState ENABLED;

        static {
            EnabledState enabledState = new EnabledState("ENABLED", 0);
            ENABLED = enabledState;
            EnabledState enabledState2 = new EnabledState("DISABLED", 1);
            DISABLED = enabledState2;
            EnabledState[] enabledStateArr = {enabledState, enabledState2};
            $VALUES = enabledStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(enabledStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static EnabledState valueOf(String str) {
            return (EnabledState) Enum.valueOf(EnabledState.class, str);
        }

        public static EnabledState[] values() {
            return (EnabledState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface SideViewIcon {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Chevron implements SideViewIcon {
            public static final Chevron INSTANCE = new Chevron();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Chevron);
            }

            public final int hashCode() {
                return -923439722;
            }

            public String toString() {
                return "Chevron";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Custom implements SideViewIcon {
            private final Icon icon;

            public Custom(Icon icon) {
                this.icon = icon;
            }

            public final Icon component1() {
                return this.icon;
            }

            public final Custom copy(Icon icon) {
                return new Custom(icon);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Custom) && Intrinsics.areEqual(this.icon, ((Custom) obj).icon);
            }

            public final Icon getIcon() {
                return this.icon;
            }

            public final int hashCode() {
                return this.icon.hashCode();
            }

            public String toString() {
                return "Custom(icon=" + this.icon + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class None implements SideViewIcon {
            public static final None INSTANCE = new None();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof None);
            }

            public final int hashCode() {
                return -1521842755;
            }

            public String toString() {
                return "None";
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class UserAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UserAction[] $VALUES;
        public static final UserAction CLICK;
        public static final UserAction LONG_CLICK;
        public static final UserAction TOGGLE_CLICK;

        static {
            UserAction userAction = new UserAction("CLICK", 0);
            CLICK = userAction;
            UserAction userAction2 = new UserAction("TOGGLE_CLICK", 1);
            TOGGLE_CLICK = userAction2;
            UserAction userAction3 = new UserAction("LONG_CLICK", 2);
            LONG_CLICK = userAction3;
            UserAction[] userActionArr = {userAction, userAction2, userAction3};
            $VALUES = userActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(userActionArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static UserAction valueOf(String str) {
            return (UserAction) Enum.valueOf(UserAction.class, str);
        }

        public static UserAction[] values() {
            return (UserAction[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QSTileState(Icon icon, CharSequence charSequence, ActivationState activationState, CharSequence charSequence2, Set<? extends UserAction> set, CharSequence charSequence3, CharSequence charSequence4, SideViewIcon sideViewIcon, EnabledState enabledState, String str) {
        this.icon = icon;
        this.label = charSequence;
        this.activationState = activationState;
        this.secondaryLabel = charSequence2;
        this.supportedActions = set;
        this.contentDescription = charSequence3;
        this.stateDescription = charSequence4;
        this.sideViewIcon = sideViewIcon;
        this.enabledState = enabledState;
        this.expandedAccessibilityClassName = str;
    }

    public final Icon component1() {
        return this.icon;
    }

    public final String component10() {
        return this.expandedAccessibilityClassName;
    }

    public final CharSequence component2() {
        return this.label;
    }

    public final ActivationState component3() {
        return this.activationState;
    }

    public final CharSequence component4() {
        return this.secondaryLabel;
    }

    public final Set<UserAction> component5() {
        return this.supportedActions;
    }

    public final CharSequence component6() {
        return this.contentDescription;
    }

    public final CharSequence component7() {
        return this.stateDescription;
    }

    public final SideViewIcon component8() {
        return this.sideViewIcon;
    }

    public final EnabledState component9() {
        return this.enabledState;
    }

    public final QSTileState copy(Icon icon, CharSequence charSequence, ActivationState activationState, CharSequence charSequence2, Set<? extends UserAction> set, CharSequence charSequence3, CharSequence charSequence4, SideViewIcon sideViewIcon, EnabledState enabledState, String str) {
        return new QSTileState(icon, charSequence, activationState, charSequence2, set, charSequence3, charSequence4, sideViewIcon, enabledState, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QSTileState)) {
            return false;
        }
        QSTileState qSTileState = (QSTileState) obj;
        return Intrinsics.areEqual(this.icon, qSTileState.icon) && Intrinsics.areEqual(this.label, qSTileState.label) && this.activationState == qSTileState.activationState && Intrinsics.areEqual(this.secondaryLabel, qSTileState.secondaryLabel) && Intrinsics.areEqual(this.supportedActions, qSTileState.supportedActions) && Intrinsics.areEqual(this.contentDescription, qSTileState.contentDescription) && Intrinsics.areEqual(this.stateDescription, qSTileState.stateDescription) && Intrinsics.areEqual(this.sideViewIcon, qSTileState.sideViewIcon) && this.enabledState == qSTileState.enabledState && Intrinsics.areEqual(this.expandedAccessibilityClassName, qSTileState.expandedAccessibilityClassName);
    }

    public final ActivationState getActivationState() {
        return this.activationState;
    }

    public final CharSequence getContentDescription() {
        return this.contentDescription;
    }

    public final EnabledState getEnabledState() {
        return this.enabledState;
    }

    public final String getExpandedAccessibilityClassName() {
        return this.expandedAccessibilityClassName;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final CharSequence getSecondaryLabel() {
        return this.secondaryLabel;
    }

    public final SideViewIcon getSideViewIcon() {
        return this.sideViewIcon;
    }

    public final CharSequence getStateDescription() {
        return this.stateDescription;
    }

    public final Set<UserAction> getSupportedActions() {
        return this.supportedActions;
    }

    public final int hashCode() {
        Icon icon = this.icon;
        int iHashCode = (this.activationState.hashCode() + KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.label, (icon == null ? 0 : icon.hashCode()) * 31, 31)) * 31;
        CharSequence charSequence = this.secondaryLabel;
        int iHashCode2 = (this.supportedActions.hashCode() + ((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31)) * 31;
        CharSequence charSequence2 = this.contentDescription;
        int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.stateDescription;
        int iHashCode4 = (this.enabledState.hashCode() + ((this.sideViewIcon.hashCode() + ((iHashCode3 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31)) * 31)) * 31;
        String str = this.expandedAccessibilityClassName;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Icon icon = this.icon;
        CharSequence charSequence = this.label;
        ActivationState activationState = this.activationState;
        CharSequence charSequence2 = this.secondaryLabel;
        Set<UserAction> set = this.supportedActions;
        CharSequence charSequence3 = this.contentDescription;
        CharSequence charSequence4 = this.stateDescription;
        return "QSTileState(icon=" + icon + ", label=" + ((Object) charSequence) + ", activationState=" + activationState + ", secondaryLabel=" + ((Object) charSequence2) + ", supportedActions=" + set + ", contentDescription=" + ((Object) charSequence3) + ", stateDescription=" + ((Object) charSequence4) + ", sideViewIcon=" + this.sideViewIcon + ", enabledState=" + this.enabledState + ", expandedAccessibilityClassName=" + this.expandedAccessibilityClassName + ")";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public final QSTileState build(Resources resources, Resources.Theme theme, QSTileUIConfig qSTileUIConfig, Function1 function1) throws Resources.NotFoundException {
            Drawable drawable = resources.getDrawable(qSTileUIConfig.getIconRes(), theme);
            drawable.getClass();
            return build(new Icon.Loaded(drawable, (ContentDescription) null, Integer.valueOf(qSTileUIConfig.getIconRes()), 8), resources.getString(qSTileUIConfig.getLabelRes()), function1);
        }

        public final QSTileState build(Icon icon, CharSequence charSequence, Function1 function1) {
            Builder builder = new Builder(icon, charSequence);
            function1.invoke(builder);
            return builder.build();
        }
    }
}
