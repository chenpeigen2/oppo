package com.android.settingslib.bluetooth.devicesettings.shared.model;

import android.graphics.Bitmap;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface DeviceSettingIcon {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BitmapIcon implements DeviceSettingIcon {
        private final Bitmap bitmap;

        public BitmapIcon(Bitmap bitmap) {
            this.bitmap = bitmap;
        }

        public final Bitmap component1() {
            return this.bitmap;
        }

        public final BitmapIcon copy(Bitmap bitmap) {
            return new BitmapIcon(bitmap);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BitmapIcon) && Intrinsics.areEqual(this.bitmap, ((BitmapIcon) obj).bitmap);
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final int hashCode() {
            return this.bitmap.hashCode();
        }

        public String toString() {
            return "BitmapIcon(bitmap=" + this.bitmap + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResourceIcon implements DeviceSettingIcon {
        public final int resId;

        public ResourceIcon(int i) {
            this.resId = i;
        }

        public final ResourceIcon copy(int i) {
            return new ResourceIcon(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ResourceIcon) && this.resId == ((ResourceIcon) obj).resId;
        }

        public final int getResId() {
            return this.resId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.resId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.resId, "ResourceIcon(resId=", ")");
        }
    }
}
