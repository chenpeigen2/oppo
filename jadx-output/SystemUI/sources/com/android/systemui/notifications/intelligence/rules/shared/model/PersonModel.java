package com.android.systemui.notifications.intelligence.rules.shared.model;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PersonModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Contact implements PersonModel {
        private final String displayLabel;
        private final String id;
        private final Uri lookupUri;
        private final String name;
        private final Uri photoUri;

        public Contact(Uri uri, String str, Uri uri2) {
            this.lookupUri = uri;
            this.name = str;
            this.photoUri = uri2;
            this.displayLabel = str;
            this.id = uri.toString();
        }

        public final Uri component1() {
            return this.lookupUri;
        }

        public final String component2() {
            return this.name;
        }

        public final Uri component3() {
            return this.photoUri;
        }

        public final Contact copy(Uri uri, String str, Uri uri2) {
            return new Contact(uri, str, uri2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Contact)) {
                return false;
            }
            Contact contact = (Contact) obj;
            return Intrinsics.areEqual(this.lookupUri, contact.lookupUri) && Intrinsics.areEqual(this.name, contact.name) && Intrinsics.areEqual(this.photoUri, contact.photoUri);
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel
        public String getDisplayLabel() {
            return this.displayLabel;
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel
        public String getId() {
            return this.id;
        }

        public final Uri getLookupUri() {
            return this.lookupUri;
        }

        public final String getName() {
            return this.name;
        }

        public final Uri getPhotoUri() {
            return this.photoUri;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.lookupUri.hashCode() * 31, 31, this.name);
            Uri uri = this.photoUri;
            return iM + (uri == null ? 0 : uri.hashCode());
        }

        public String toString() {
            return "Contact(lookupUri=" + this.lookupUri + ", name=" + this.name + ", photoUri=" + this.photoUri + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConversationPartner implements PersonModel {
        private final Drawable appBadgeIcon;
        private final Icon avatarIcon;
        private final String displayLabel;
        private final String id;

        public ConversationPartner(String str, String str2, Icon icon, Drawable drawable) {
            this.id = str;
            this.displayLabel = str2;
            this.avatarIcon = icon;
            this.appBadgeIcon = drawable;
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.displayLabel;
        }

        public final Icon component3() {
            return this.avatarIcon;
        }

        public final Drawable component4() {
            return this.appBadgeIcon;
        }

        public final ConversationPartner copy(String str, String str2, Icon icon, Drawable drawable) {
            return new ConversationPartner(str, str2, icon, drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConversationPartner)) {
                return false;
            }
            ConversationPartner conversationPartner = (ConversationPartner) obj;
            return Intrinsics.areEqual(this.id, conversationPartner.id) && Intrinsics.areEqual(this.displayLabel, conversationPartner.displayLabel) && Intrinsics.areEqual(this.avatarIcon, conversationPartner.avatarIcon) && Intrinsics.areEqual(this.appBadgeIcon, conversationPartner.appBadgeIcon);
        }

        public final Drawable getAppBadgeIcon() {
            return this.appBadgeIcon;
        }

        public final Icon getAvatarIcon() {
            return this.avatarIcon;
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel
        public String getDisplayLabel() {
            return this.displayLabel;
        }

        @Override // com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel
        public String getId() {
            return this.id;
        }

        public final int hashCode() {
            int iHashCode = (this.avatarIcon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.displayLabel)) * 31;
            Drawable drawable = this.appBadgeIcon;
            return iHashCode + (drawable == null ? 0 : drawable.hashCode());
        }

        public String toString() {
            String str = this.id;
            String str2 = this.displayLabel;
            Icon icon = this.avatarIcon;
            Drawable drawable = this.appBadgeIcon;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ConversationPartner(id=", str, ", displayLabel=", str2, ", avatarIcon=");
            sbM.append(icon);
            sbM.append(", appBadgeIcon=");
            sbM.append(drawable);
            sbM.append(")");
            return sbM.toString();
        }
    }

    String getDisplayLabel();

    String getId();
}
