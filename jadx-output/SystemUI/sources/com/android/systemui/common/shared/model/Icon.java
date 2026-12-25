package com.android.systemui.common.shared.model;

import android.graphics.drawable.Drawable;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class Icon {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Resource extends Icon {
        private final ContentDescription contentDescription;
        public final int resId;

        public Resource(int i, ContentDescription contentDescription) {
            this.resId = i;
            this.contentDescription = contentDescription;
        }

        public final ContentDescription component2() {
            return this.contentDescription;
        }

        public final Resource copy(int i, ContentDescription contentDescription) {
            return new Resource(i, contentDescription);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) obj;
            return this.resId == resource.resId && Intrinsics.areEqual(this.contentDescription, resource.contentDescription);
        }

        @Override // com.android.systemui.common.shared.model.Icon
        public ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        @Override // com.android.systemui.common.shared.model.Icon
        public Integer getResId() {
            return Integer.valueOf(this.resId);
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.resId) * 31;
            ContentDescription contentDescription = this.contentDescription;
            return iHashCode + (contentDescription == null ? 0 : contentDescription.hashCode());
        }

        public String toString() {
            return "Resource(resId=" + this.resId + ", contentDescription=" + this.contentDescription + ")";
        }
    }

    public abstract ContentDescription getContentDescription();

    public abstract Integer getResId();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Loaded extends Icon {
        private final ContentDescription contentDescription;
        private final Drawable drawable;
        private final String packageName;
        private final Integer resId;

        public Loaded(Drawable drawable, ContentDescription contentDescription, Integer num, String str) {
            this.drawable = drawable;
            this.contentDescription = contentDescription;
            this.resId = num;
            this.packageName = str;
            if (str == null || getResId() != null) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Bundler$$ExternalSyntheticOutline0.m("resId is required if packageName is not null (got ", str, ")"));
            throw null;
        }

        public static /* synthetic */ Loaded copy$default(Loaded loaded, Drawable drawable, ContentDescription contentDescription, int i) {
            if ((i & 1) != 0) {
                drawable = loaded.drawable;
            }
            if ((i & 2) != 0) {
                contentDescription = loaded.contentDescription;
            }
            return loaded.copy(drawable, contentDescription, loaded.resId, loaded.packageName);
        }

        public final Drawable component1() {
            return this.drawable;
        }

        public final ContentDescription component2() {
            return this.contentDescription;
        }

        public final Integer component3() {
            return this.resId;
        }

        public final String component4() {
            return this.packageName;
        }

        public final Loaded copy(Drawable drawable, ContentDescription contentDescription, Integer num, String str) {
            return new Loaded(drawable, contentDescription, num, str);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Loaded)) {
                return false;
            }
            if (getResId() != null) {
                Loaded loaded = (Loaded) obj;
                if (loaded.getResId() != null) {
                    return Intrinsics.areEqual(getResId(), loaded.getResId()) && Intrinsics.areEqual(this.packageName, loaded.packageName) && Intrinsics.areEqual(getContentDescription(), loaded.getContentDescription());
                }
            }
            Loaded loaded2 = (Loaded) obj;
            return Intrinsics.areEqual(getResId(), loaded2.getResId()) && Intrinsics.areEqual(this.packageName, loaded2.packageName) && Intrinsics.areEqual(this.drawable, loaded2.drawable) && Intrinsics.areEqual(getContentDescription(), loaded2.getContentDescription());
        }

        @Override // com.android.systemui.common.shared.model.Icon
        public ContentDescription getContentDescription() {
            return this.contentDescription;
        }

        public final Drawable getDrawable() {
            return this.drawable;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        @Override // com.android.systemui.common.shared.model.Icon
        public Integer getResId() {
            return this.resId;
        }

        public final int hashCode() {
            return getResId() != null ? Objects.hash(getResId(), this.packageName, getContentDescription()) : Objects.hash(this.drawable, getContentDescription());
        }

        public String toString() {
            return "Loaded(drawable=" + this.drawable + ", contentDescription=" + this.contentDescription + ", resId=" + this.resId + ", packageName=" + this.packageName + ")";
        }

        public Loaded(Drawable drawable, ContentDescription contentDescription, Integer num) {
            this(drawable, contentDescription, num, 8);
        }

        public Loaded(Drawable drawable, ContentDescription contentDescription) {
            this(drawable, contentDescription, (Integer) null, 12);
        }

        public /* synthetic */ Loaded(Drawable drawable, ContentDescription contentDescription, Integer num, int i) {
            this(drawable, contentDescription, (i & 4) != 0 ? null : num, (String) null);
        }
    }
}
