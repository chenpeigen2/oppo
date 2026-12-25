package com.android.systemui.statusbar.notification.row.shared;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class IconData {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BitmapIcon extends IconData {
        public final boolean isAdaptive;
        private final Bitmap sourceBitmap;
        private final IconTint tint;

        public BitmapIcon(Bitmap bitmap, boolean z, IconTint iconTint) {
            this.sourceBitmap = bitmap;
            this.isAdaptive = z;
            this.tint = iconTint;
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj.equals(Boolean.valueOf(obj == this))) {
                return true;
            }
            if (!(obj instanceof BitmapIcon)) {
                return false;
            }
            BitmapIcon bitmapIcon = (BitmapIcon) obj;
            return bitmapIcon.isAdaptive == this.isAdaptive && Intrinsics.areEqual(bitmapIcon.tint, this.tint) && bitmapIcon.sourceBitmap.sameAs(this.sourceBitmap);
        }

        public final Bitmap getSourceBitmap() {
            return this.sourceBitmap;
        }

        public final IconTint getTint() {
            return this.tint;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m((this.sourceBitmap.getHeight() + (this.sourceBitmap.getWidth() * 31)) * 31, 31, this.isAdaptive);
            IconTint iconTint = this.tint;
            return iM + (iconTint != null ? iconTint.hashCode() : 0);
        }

        @Override // com.android.systemui.statusbar.notification.row.shared.IconData
        public Icon toIcon() {
            Companion companion = IconData.Companion;
            Bitmap bitmap = this.sourceBitmap;
            Icon iconCreateWithAdaptiveBitmap = this.isAdaptive ? Icon.createWithAdaptiveBitmap(bitmap) : Icon.createWithBitmap(bitmap);
            iconCreateWithAdaptiveBitmap.getClass();
            Companion.access$withTint(companion, iconCreateWithAdaptiveBitmap, this.tint);
            return iconCreateWithAdaptiveBitmap;
        }

        public String toString() {
            return "BitmapIcon(sourceBitmap=" + this.sourceBitmap + ", isAdaptive=" + this.isAdaptive + ", tint=" + this.tint + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final void access$withTint(Companion companion, Icon icon, IconTint iconTint) {
            companion.getClass();
            if (iconTint != null) {
                icon.setTintList(iconTint.getTintList());
                icon.setTintBlendMode(iconTint.getBlendMode());
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public final IconData fromIcon(Icon icon) {
            ColorStateList tintList = icon.getTintList();
            IconTint iconTint = tintList != null ? new IconTint(tintList, icon.getTintBlendMode()) : null;
            switch (icon.getType()) {
                case 1:
                    Bitmap bitmap = icon.getBitmap();
                    if (bitmap != null) {
                        return new BitmapIcon(bitmap, false, iconTint);
                    }
                    return null;
                case 2:
                    return new ResourceIcon(icon.getResPackage(), icon.getResId(), iconTint);
                case 3:
                    byte[] dataBytes = icon.getDataBytes();
                    int dataLength = icon.getDataLength();
                    int dataOffset = icon.getDataOffset();
                    if (dataOffset != 0 || dataLength != dataBytes.length) {
                        dataBytes = dataLength < dataBytes.length - dataOffset ? null : ArraysKt___ArraysJvmKt.copyOfRange(dataBytes, dataOffset, dataLength + dataOffset);
                    }
                    if (dataBytes != null) {
                        return new DataIcon(dataBytes, iconTint);
                    }
                    return null;
                case 4:
                    return new UriIcon(icon.getUri(), false, iconTint);
                case 5:
                    Bitmap bitmap2 = icon.getBitmap();
                    if (bitmap2 != null) {
                        return new BitmapIcon(bitmap2, true, iconTint);
                    }
                    return null;
                case 6:
                    return new UriIcon(icon.getUri(), true, iconTint);
                default:
                    return null;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DataIcon extends IconData {
        private final byte[] data;
        private final IconTint tint;

        public DataIcon(byte[] bArr, IconTint iconTint) {
            this.data = bArr;
            this.tint = iconTint;
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj.equals(Boolean.valueOf(obj == this))) {
                return true;
            }
            if (!(obj instanceof DataIcon)) {
                return false;
            }
            DataIcon dataIcon = (DataIcon) obj;
            return Arrays.equals(dataIcon.data, this.data) && Intrinsics.areEqual(dataIcon.tint, this.tint);
        }

        public final byte[] getData() {
            return this.data;
        }

        public final IconTint getTint() {
            return this.tint;
        }

        public final int hashCode() {
            int iHashCode = Arrays.hashCode(this.data) * 31;
            IconTint iconTint = this.tint;
            return iHashCode + (iconTint != null ? iconTint.hashCode() : 0);
        }

        @Override // com.android.systemui.statusbar.notification.row.shared.IconData
        public Icon toIcon() {
            Companion companion = IconData.Companion;
            byte[] bArr = this.data;
            Icon iconCreateWithData = Icon.createWithData(bArr, 0, bArr.length);
            Companion.access$withTint(companion, iconCreateWithData, this.tint);
            return iconCreateWithData;
        }

        public String toString() {
            byte[] bArr = this.data;
            int length = bArr.length;
            int iHashCode = Arrays.hashCode(bArr);
            IconTint iconTint = this.tint;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("DataIcon(data.size=", length, iHashCode, ", data.hashCode=", ", tint=");
            sbM.append(iconTint);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResourceIcon extends IconData {
        private final String packageName;
        public final int resId;
        private final IconTint tint;

        public ResourceIcon(String str, int i, IconTint iconTint) {
            this.packageName = str;
            this.resId = i;
            this.tint = iconTint;
        }

        public final String component1() {
            return this.packageName;
        }

        public final IconTint component3() {
            return this.tint;
        }

        public final ResourceIcon copy(String str, int i, IconTint iconTint) {
            return new ResourceIcon(str, i, iconTint);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResourceIcon)) {
                return false;
            }
            ResourceIcon resourceIcon = (ResourceIcon) obj;
            return Intrinsics.areEqual(this.packageName, resourceIcon.packageName) && this.resId == resourceIcon.resId && Intrinsics.areEqual(this.tint, resourceIcon.tint);
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getResId() {
            return this.resId;
        }

        public final IconTint getTint() {
            return this.tint;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.resId, this.packageName.hashCode() * 31, 31);
            IconTint iconTint = this.tint;
            return iM + (iconTint == null ? 0 : iconTint.hashCode());
        }

        @Override // com.android.systemui.statusbar.notification.row.shared.IconData
        @SuppressLint({"ResourceType"})
        public Icon toIcon() {
            Companion companion = IconData.Companion;
            Icon iconCreateWithResource = Icon.createWithResource(this.packageName, this.resId);
            Companion.access$withTint(companion, iconCreateWithResource, this.tint);
            return iconCreateWithResource;
        }

        public String toString() {
            String str = this.packageName;
            IconTint iconTint = this.tint;
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.resId, "ResourceIcon(packageName=", str, ", resId=", ", tint=");
            sbM4621m.append(iconTint);
            sbM4621m.append(")");
            return sbM4621m.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UriIcon extends IconData {
        public final boolean isAdaptive;
        private final IconTint tint;
        private final Uri uri;

        public UriIcon(Uri uri, boolean z, IconTint iconTint) {
            this.uri = uri;
            this.isAdaptive = z;
            this.tint = iconTint;
        }

        public final Uri component1() {
            return this.uri;
        }

        public final IconTint component3() {
            return this.tint;
        }

        public final UriIcon copy(Uri uri, boolean z, IconTint iconTint) {
            return new UriIcon(uri, z, iconTint);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UriIcon)) {
                return false;
            }
            UriIcon uriIcon = (UriIcon) obj;
            return Intrinsics.areEqual(this.uri, uriIcon.uri) && this.isAdaptive == uriIcon.isAdaptive && Intrinsics.areEqual(this.tint, uriIcon.tint);
        }

        public final IconTint getTint() {
            return this.tint;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.uri.hashCode() * 31, 31, this.isAdaptive);
            IconTint iconTint = this.tint;
            return iM + (iconTint == null ? 0 : iconTint.hashCode());
        }

        @Override // com.android.systemui.statusbar.notification.row.shared.IconData
        public Icon toIcon() {
            Companion companion = IconData.Companion;
            Uri uri = this.uri;
            Icon iconCreateWithAdaptiveBitmapContentUri = this.isAdaptive ? Icon.createWithAdaptiveBitmapContentUri(uri) : Icon.createWithContentUri(uri);
            iconCreateWithAdaptiveBitmapContentUri.getClass();
            Companion.access$withTint(companion, iconCreateWithAdaptiveBitmapContentUri, this.tint);
            return iconCreateWithAdaptiveBitmapContentUri;
        }

        public String toString() {
            return "UriIcon(uri=" + this.uri + ", isAdaptive=" + this.isAdaptive + ", tint=" + this.tint + ")";
        }
    }

    public abstract Icon toIcon();
}
