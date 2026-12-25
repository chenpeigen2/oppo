package com.android.systemui.screenrecord.shared.model;

import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ScreenRecording {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class NotSaved implements ScreenRecording {
        public final int notificationId;
        private final Uri uri;

        public NotSaved(Uri uri, int i) {
            this.uri = uri;
            this.notificationId = i;
        }

        public final Uri component1() {
            return this.uri;
        }

        public final NotSaved copy(Uri uri, int i) {
            return new NotSaved(uri, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NotSaved)) {
                return false;
            }
            NotSaved notSaved = (NotSaved) obj;
            return Intrinsics.areEqual(this.uri, notSaved.uri) && this.notificationId == notSaved.notificationId;
        }

        @Override // com.android.systemui.screenrecord.shared.model.ScreenRecording
        public int getNotificationId() {
            return this.notificationId;
        }

        @Override // com.android.systemui.screenrecord.shared.model.ScreenRecording
        public Uri getUri() {
            return this.uri;
        }

        public final int hashCode() {
            Uri uri = this.uri;
            return Integer.hashCode(this.notificationId) + ((uri == null ? 0 : uri.hashCode()) * 31);
        }

        public String toString() {
            return "NotSaved(uri=" + this.uri + ", notificationId=" + this.notificationId + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Saved implements ScreenRecording {
        public final int notificationId;
        private final Icon thumbnail;
        private final Uri uri;

        public Saved(Uri uri, Icon icon, int i) {
            this.uri = uri;
            this.thumbnail = icon;
            this.notificationId = i;
        }

        public final Uri component1() {
            return this.uri;
        }

        public final Icon component2() {
            return this.thumbnail;
        }

        public final Saved copy(Uri uri, Icon icon, int i) {
            return new Saved(uri, icon, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Saved)) {
                return false;
            }
            Saved saved = (Saved) obj;
            return Intrinsics.areEqual(this.uri, saved.uri) && Intrinsics.areEqual(this.thumbnail, saved.thumbnail) && this.notificationId == saved.notificationId;
        }

        @Override // com.android.systemui.screenrecord.shared.model.ScreenRecording
        public int getNotificationId() {
            return this.notificationId;
        }

        public final Icon getThumbnail() {
            return this.thumbnail;
        }

        @Override // com.android.systemui.screenrecord.shared.model.ScreenRecording
        public Uri getUri() {
            return this.uri;
        }

        public final int hashCode() {
            int iHashCode = this.uri.hashCode() * 31;
            Icon icon = this.thumbnail;
            return Integer.hashCode(this.notificationId) + ((iHashCode + (icon == null ? 0 : icon.hashCode())) * 31);
        }

        public String toString() {
            Uri uri = this.uri;
            Icon icon = this.thumbnail;
            StringBuilder sb = new StringBuilder("Saved(uri=");
            sb.append(uri);
            sb.append(", thumbnail=");
            sb.append(icon);
            sb.append(", notificationId=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.notificationId, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Saving implements ScreenRecording {
        public final int notificationId;
        private final Uri uri;

        public Saving(Uri uri, int i) {
            this.uri = uri;
            this.notificationId = i;
        }

        public final Uri component1() {
            return this.uri;
        }

        public final Saving copy(Uri uri, int i) {
            return new Saving(uri, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Saving)) {
                return false;
            }
            Saving saving = (Saving) obj;
            return Intrinsics.areEqual(this.uri, saving.uri) && this.notificationId == saving.notificationId;
        }

        @Override // com.android.systemui.screenrecord.shared.model.ScreenRecording
        public int getNotificationId() {
            return this.notificationId;
        }

        @Override // com.android.systemui.screenrecord.shared.model.ScreenRecording
        public Uri getUri() {
            return this.uri;
        }

        public final int hashCode() {
            return Integer.hashCode(this.notificationId) + (this.uri.hashCode() * 31);
        }

        public String toString() {
            return "Saving(uri=" + this.uri + ", notificationId=" + this.notificationId + ")";
        }
    }

    int getNotificationId();

    Uri getUri();
}
