package com.android.systemui.statusbar.pipeline.shared.ui.model;

import android.annotation.SuppressLint;
import android.content.Context;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface InternetTileModel {
    @SuppressLint({"UseCompatLoadingForDrawables"})
    default void applyTo(QSTile.BooleanState booleanState, Context context) {
        QSTile.Icon iconMaybeLoadResourceIcon;
        if (getSecondaryLabel() != null) {
            booleanState.secondaryLabel = Text.Companion.loadText(getSecondaryLabel(), context);
        } else {
            booleanState.secondaryLabel = getSecondaryTitle();
        }
        ContentDescription.Companion companion = ContentDescription.Companion;
        booleanState.stateDescription = companion.loadContentDescription(getStateDescription(), context);
        booleanState.contentDescription = companion.loadContentDescription(getContentDescription(), context);
        if (getIcon() instanceof QSTileImpl.ResourceIcon) {
            iconMaybeLoadResourceIcon = QSTileImpl.maybeLoadResourceIcon(((QSTileImpl.ResourceIcon) getIcon()).getResId(), context);
        } else if (getIcon() != null) {
            iconMaybeLoadResourceIcon = getIcon();
        } else if (getIconId() != null) {
            Integer iconId = getIconId();
            iconId.getClass();
            iconMaybeLoadResourceIcon = QSTileImpl.maybeLoadResourceIcon(iconId.intValue(), context);
        } else {
            iconMaybeLoadResourceIcon = null;
        }
        booleanState.icon = iconMaybeLoadResourceIcon;
        booleanState.state = this instanceof Active ? 2 : 1;
    }

    ContentDescription getContentDescription();

    QSTile.Icon getIcon();

    Integer getIconId();

    Text getSecondaryLabel();

    CharSequence getSecondaryTitle();

    ContentDescription getStateDescription();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Active implements InternetTileModel {
        private final ContentDescription contentDescription;
        private final QSTile.Icon icon;
        private final Integer iconId;
        private final Text secondaryLabel;
        private final CharSequence secondaryTitle;
        private final ContentDescription stateDescription;

        public /* synthetic */ Active(CharSequence charSequence, Text text, Integer num, QSTile.Icon icon, ContentDescription.Loaded loaded, ContentDescription contentDescription, int i) {
            this((i & 1) != 0 ? null : charSequence, (i & 2) != 0 ? null : text, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : icon, loaded, contentDescription);
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        @SuppressLint({"UseCompatLoadingForDrawables"})
        public /* bridge */ /* synthetic */ void applyTo(QSTile.BooleanState booleanState, Context context) {
            super.applyTo(booleanState, context);
        }

        public final CharSequence component1() {
            return this.secondaryTitle;
        }

        public final Text component2() {
            return this.secondaryLabel;
        }

        public final Integer component3() {
            return this.iconId;
        }

        public final QSTile.Icon component4() {
            return this.icon;
        }

        public final ContentDescription component5() {
            return this.stateDescription;
        }

        public final ContentDescription component6() {
            return this.contentDescription;
        }

        public final Active copy(CharSequence charSequence, Text text, Integer num, QSTile.Icon icon, ContentDescription contentDescription, ContentDescription contentDescription2) {
            return new Active(charSequence, text, num, icon, contentDescription, contentDescription2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return Intrinsics.areEqual(this.secondaryTitle, active.secondaryTitle) && Intrinsics.areEqual(this.secondaryLabel, active.secondaryLabel) && Intrinsics.areEqual(this.iconId, active.iconId) && Intrinsics.areEqual(this.icon, active.icon) && Intrinsics.areEqual(this.stateDescription, active.stateDescription) && Intrinsics.areEqual(this.contentDescription, active.contentDescription);
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public QSTile.Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public Integer getIconId() {
            return this.iconId;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public Text getSecondaryLabel() {
            return this.secondaryLabel;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public CharSequence getSecondaryTitle() {
            return this.secondaryTitle;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public ContentDescription getStateDescription() {
            return this.stateDescription;
        }

        public final int hashCode() {
            CharSequence charSequence = this.secondaryTitle;
            int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            Text text = this.secondaryLabel;
            int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
            Integer num = this.iconId;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            QSTile.Icon icon = this.icon;
            int iHashCode4 = (iHashCode3 + (icon == null ? 0 : icon.hashCode())) * 31;
            ContentDescription contentDescription = this.stateDescription;
            int iHashCode5 = (iHashCode4 + (contentDescription == null ? 0 : contentDescription.hashCode())) * 31;
            ContentDescription contentDescription2 = this.contentDescription;
            return iHashCode5 + (contentDescription2 != null ? contentDescription2.hashCode() : 0);
        }

        public String toString() {
            CharSequence charSequence = this.secondaryTitle;
            return "Active(secondaryTitle=" + ((Object) charSequence) + ", secondaryLabel=" + this.secondaryLabel + ", iconId=" + this.iconId + ", icon=" + this.icon + ", stateDescription=" + this.stateDescription + ", contentDescription=" + this.contentDescription + ")";
        }

        public Active(CharSequence charSequence, Text text, Integer num, QSTile.Icon icon, ContentDescription contentDescription, ContentDescription contentDescription2) {
            this.secondaryTitle = charSequence;
            this.secondaryLabel = text;
            this.iconId = num;
            this.icon = icon;
            this.stateDescription = contentDescription;
            this.contentDescription = contentDescription2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive implements InternetTileModel {
        private final ContentDescription contentDescription;
        private final QSTile.Icon icon;
        private final Integer iconId;
        private final Text secondaryLabel;
        private final CharSequence secondaryTitle;
        private final ContentDescription stateDescription;

        public /* synthetic */ Inactive(CharSequence charSequence, Text.Resource resource, Integer num, QSTile.Icon icon, ContentDescription contentDescription, int i) {
            this((i & 1) != 0 ? null : charSequence, (i & 2) != 0 ? null : resource, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : icon, (ContentDescription) null, contentDescription);
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        @SuppressLint({"UseCompatLoadingForDrawables"})
        public /* bridge */ /* synthetic */ void applyTo(QSTile.BooleanState booleanState, Context context) {
            super.applyTo(booleanState, context);
        }

        public final CharSequence component1() {
            return this.secondaryTitle;
        }

        public final Text component2() {
            return this.secondaryLabel;
        }

        public final Integer component3() {
            return this.iconId;
        }

        public final QSTile.Icon component4() {
            return this.icon;
        }

        public final ContentDescription component5() {
            return this.stateDescription;
        }

        public final ContentDescription component6() {
            return this.contentDescription;
        }

        public final Inactive copy(CharSequence charSequence, Text text, Integer num, QSTile.Icon icon, ContentDescription contentDescription, ContentDescription contentDescription2) {
            return new Inactive(charSequence, text, num, icon, contentDescription, contentDescription2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Inactive)) {
                return false;
            }
            Inactive inactive = (Inactive) obj;
            return Intrinsics.areEqual(this.secondaryTitle, inactive.secondaryTitle) && Intrinsics.areEqual(this.secondaryLabel, inactive.secondaryLabel) && Intrinsics.areEqual(this.iconId, inactive.iconId) && Intrinsics.areEqual(this.icon, inactive.icon) && Intrinsics.areEqual(this.stateDescription, inactive.stateDescription) && Intrinsics.areEqual(this.contentDescription, inactive.contentDescription);
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public QSTile.Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public Integer getIconId() {
            return this.iconId;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public Text getSecondaryLabel() {
            return this.secondaryLabel;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public CharSequence getSecondaryTitle() {
            return this.secondaryTitle;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel
        public ContentDescription getStateDescription() {
            return this.stateDescription;
        }

        public final int hashCode() {
            CharSequence charSequence = this.secondaryTitle;
            int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            Text text = this.secondaryLabel;
            int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
            Integer num = this.iconId;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            QSTile.Icon icon = this.icon;
            int iHashCode4 = (iHashCode3 + (icon == null ? 0 : icon.hashCode())) * 31;
            ContentDescription contentDescription = this.stateDescription;
            int iHashCode5 = (iHashCode4 + (contentDescription == null ? 0 : contentDescription.hashCode())) * 31;
            ContentDescription contentDescription2 = this.contentDescription;
            return iHashCode5 + (contentDescription2 != null ? contentDescription2.hashCode() : 0);
        }

        public String toString() {
            CharSequence charSequence = this.secondaryTitle;
            return "Inactive(secondaryTitle=" + ((Object) charSequence) + ", secondaryLabel=" + this.secondaryLabel + ", iconId=" + this.iconId + ", icon=" + this.icon + ", stateDescription=" + this.stateDescription + ", contentDescription=" + this.contentDescription + ")";
        }

        public Inactive(CharSequence charSequence, Text text, Integer num, QSTile.Icon icon, ContentDescription contentDescription, ContentDescription contentDescription2) {
            this.secondaryTitle = charSequence;
            this.secondaryLabel = text;
            this.iconId = num;
            this.icon = icon;
            this.stateDescription = contentDescription;
            this.contentDescription = contentDescription2;
        }
    }
}
