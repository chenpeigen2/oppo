package com.android.systemui.qs.tiles.impl.internet.domain.model;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileIconModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface InternetTileModel {
    ContentDescription getContentDescription();

    InternetTileIconModel getIcon();

    Text getSecondaryLabel();

    CharSequence getSecondaryTitle();

    ContentDescription getStateDescription();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Active implements InternetTileModel {
        private final ContentDescription contentDescription;
        private final InternetTileIconModel icon;
        private final Text secondaryLabel;
        private final CharSequence secondaryTitle;
        private final ContentDescription stateDescription;

        public /* synthetic */ Active(CharSequence charSequence, Text text, InternetTileIconModel internetTileIconModel, ContentDescription.Loaded loaded, ContentDescription contentDescription, int i) {
            this((i & 1) != 0 ? null : charSequence, (i & 2) != 0 ? null : text, internetTileIconModel, loaded, contentDescription);
        }

        public final CharSequence component1() {
            return this.secondaryTitle;
        }

        public final Text component2() {
            return this.secondaryLabel;
        }

        public final InternetTileIconModel component3() {
            return this.icon;
        }

        public final ContentDescription component4() {
            return this.stateDescription;
        }

        public final ContentDescription component5() {
            return this.contentDescription;
        }

        public final Active copy(CharSequence charSequence, Text text, InternetTileIconModel internetTileIconModel, ContentDescription contentDescription, ContentDescription contentDescription2) {
            return new Active(charSequence, text, internetTileIconModel, contentDescription, contentDescription2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return Intrinsics.areEqual(this.secondaryTitle, active.secondaryTitle) && Intrinsics.areEqual(this.secondaryLabel, active.secondaryLabel) && Intrinsics.areEqual(this.icon, active.icon) && Intrinsics.areEqual(this.stateDescription, active.stateDescription) && Intrinsics.areEqual(this.contentDescription, active.contentDescription);
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public InternetTileIconModel getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public Text getSecondaryLabel() {
            return this.secondaryLabel;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public CharSequence getSecondaryTitle() {
            return this.secondaryTitle;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public ContentDescription getStateDescription() {
            return this.stateDescription;
        }

        public final int hashCode() {
            CharSequence charSequence = this.secondaryTitle;
            int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            Text text = this.secondaryLabel;
            int iHashCode2 = (this.icon.hashCode() + ((iHashCode + (text == null ? 0 : text.hashCode())) * 31)) * 31;
            ContentDescription contentDescription = this.stateDescription;
            int iHashCode3 = (iHashCode2 + (contentDescription == null ? 0 : contentDescription.hashCode())) * 31;
            ContentDescription contentDescription2 = this.contentDescription;
            return iHashCode3 + (contentDescription2 != null ? contentDescription2.hashCode() : 0);
        }

        public String toString() {
            CharSequence charSequence = this.secondaryTitle;
            return "Active(secondaryTitle=" + ((Object) charSequence) + ", secondaryLabel=" + this.secondaryLabel + ", icon=" + this.icon + ", stateDescription=" + this.stateDescription + ", contentDescription=" + this.contentDescription + ")";
        }

        public Active(CharSequence charSequence, Text text, InternetTileIconModel internetTileIconModel, ContentDescription contentDescription, ContentDescription contentDescription2) {
            this.secondaryTitle = charSequence;
            this.secondaryLabel = text;
            this.icon = internetTileIconModel;
            this.stateDescription = contentDescription;
            this.contentDescription = contentDescription2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Inactive implements InternetTileModel {
        private final ContentDescription contentDescription;
        private final InternetTileIconModel icon;
        private final Text secondaryLabel;
        private final CharSequence secondaryTitle;
        private final ContentDescription stateDescription;

        public /* synthetic */ Inactive(CharSequence charSequence, Text.Resource resource, InternetTileIconModel.ResourceId resourceId, ContentDescription contentDescription, int i) {
            this((i & 1) != 0 ? null : charSequence, (i & 2) != 0 ? null : resource, resourceId, (ContentDescription) null, contentDescription);
        }

        public final CharSequence component1() {
            return this.secondaryTitle;
        }

        public final Text component2() {
            return this.secondaryLabel;
        }

        public final InternetTileIconModel component3() {
            return this.icon;
        }

        public final ContentDescription component4() {
            return this.stateDescription;
        }

        public final ContentDescription component5() {
            return this.contentDescription;
        }

        public final Inactive copy(CharSequence charSequence, Text text, InternetTileIconModel internetTileIconModel, ContentDescription contentDescription, ContentDescription contentDescription2) {
            return new Inactive(charSequence, text, internetTileIconModel, contentDescription, contentDescription2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Inactive)) {
                return false;
            }
            Inactive inactive = (Inactive) obj;
            return Intrinsics.areEqual(this.secondaryTitle, inactive.secondaryTitle) && Intrinsics.areEqual(this.secondaryLabel, inactive.secondaryLabel) && Intrinsics.areEqual(this.icon, inactive.icon) && Intrinsics.areEqual(this.stateDescription, inactive.stateDescription) && Intrinsics.areEqual(this.contentDescription, inactive.contentDescription);
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public InternetTileIconModel getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public Text getSecondaryLabel() {
            return this.secondaryLabel;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public CharSequence getSecondaryTitle() {
            return this.secondaryTitle;
        }

        @Override // com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel
        public ContentDescription getStateDescription() {
            return this.stateDescription;
        }

        public final int hashCode() {
            CharSequence charSequence = this.secondaryTitle;
            int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            Text text = this.secondaryLabel;
            int iHashCode2 = (this.icon.hashCode() + ((iHashCode + (text == null ? 0 : text.hashCode())) * 31)) * 31;
            ContentDescription contentDescription = this.stateDescription;
            int iHashCode3 = (iHashCode2 + (contentDescription == null ? 0 : contentDescription.hashCode())) * 31;
            ContentDescription contentDescription2 = this.contentDescription;
            return iHashCode3 + (contentDescription2 != null ? contentDescription2.hashCode() : 0);
        }

        public String toString() {
            CharSequence charSequence = this.secondaryTitle;
            return "Inactive(secondaryTitle=" + ((Object) charSequence) + ", secondaryLabel=" + this.secondaryLabel + ", icon=" + this.icon + ", stateDescription=" + this.stateDescription + ", contentDescription=" + this.contentDescription + ")";
        }

        public Inactive(CharSequence charSequence, Text text, InternetTileIconModel internetTileIconModel, ContentDescription contentDescription, ContentDescription contentDescription2) {
            this.secondaryTitle = charSequence;
            this.secondaryLabel = text;
            this.icon = internetTileIconModel;
            this.stateDescription = contentDescription;
            this.contentDescription = contentDescription2;
        }
    }
}
