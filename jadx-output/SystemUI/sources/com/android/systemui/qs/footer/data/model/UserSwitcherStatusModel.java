package com.android.systemui.qs.footer.data.model;

import android.graphics.drawable.Drawable;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class UserSwitcherStatusModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Disabled extends UserSwitcherStatusModel {
        public static final Disabled INSTANCE = new Disabled();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Enabled extends UserSwitcherStatusModel {
        private final Drawable currentUserImage;
        private final String currentUserName;
        public final boolean isGuestUser;

        public Enabled(String str, Drawable drawable, boolean z) {
            this.currentUserName = str;
            this.currentUserImage = drawable;
            this.isGuestUser = z;
        }

        public final String component1() {
            return this.currentUserName;
        }

        public final Drawable component2() {
            return this.currentUserImage;
        }

        public final Enabled copy(String str, Drawable drawable, boolean z) {
            return new Enabled(str, drawable, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Enabled)) {
                return false;
            }
            Enabled enabled = (Enabled) obj;
            return Intrinsics.areEqual(this.currentUserName, enabled.currentUserName) && Intrinsics.areEqual(this.currentUserImage, enabled.currentUserImage) && this.isGuestUser == enabled.isGuestUser;
        }

        public final Drawable getCurrentUserImage() {
            return this.currentUserImage;
        }

        public final String getCurrentUserName() {
            return this.currentUserName;
        }

        public final int hashCode() {
            String str = this.currentUserName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Drawable drawable = this.currentUserImage;
            return Boolean.hashCode(this.isGuestUser) + ((iHashCode + (drawable != null ? drawable.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.currentUserName;
            Drawable drawable = this.currentUserImage;
            StringBuilder sb = new StringBuilder("Enabled(currentUserName=");
            sb.append(str);
            sb.append(", currentUserImage=");
            sb.append(drawable);
            sb.append(", isGuestUser=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isGuestUser);
        }
    }
}
