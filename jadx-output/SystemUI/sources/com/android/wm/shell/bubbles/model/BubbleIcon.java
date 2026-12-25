package com.android.wm.shell.bubbles.model;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.android.launcher3.icons.BitmapInfo;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class BubbleIcon {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppIcon extends BubbleIcon {
        private final BitmapInfo bitmapInfo;

        public AppIcon(BitmapInfo bitmapInfo) {
            super(null);
            this.bitmapInfo = bitmapInfo;
        }

        public static /* synthetic */ AppIcon copy$default(AppIcon appIcon, BitmapInfo bitmapInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                bitmapInfo = appIcon.bitmapInfo;
            }
            return appIcon.copy(bitmapInfo);
        }

        public final BitmapInfo component1() {
            return this.bitmapInfo;
        }

        public final AppIcon copy(BitmapInfo bitmapInfo) {
            return new AppIcon(bitmapInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AppIcon) && Intrinsics.areEqual(this.bitmapInfo, ((AppIcon) obj).bitmapInfo);
        }

        public final BitmapInfo getBitmapInfo() {
            return this.bitmapInfo;
        }

        public int hashCode() {
            return this.bitmapInfo.hashCode();
        }

        public String toString() {
            return "AppIcon(bitmapInfo=" + this.bitmapInfo + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Custom extends BubbleIcon {
        private final Bitmap bitmap;

        public Custom(Bitmap bitmap) {
            super(null);
            this.bitmap = bitmap;
        }

        public static /* synthetic */ Custom copy$default(Custom custom, Bitmap bitmap, int i, Object obj) {
            if ((i & 1) != 0) {
                bitmap = custom.bitmap;
            }
            return custom.copy(bitmap);
        }

        public final Bitmap component1() {
            return this.bitmap;
        }

        public final Custom copy(Bitmap bitmap) {
            return new Custom(bitmap);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Custom) && Intrinsics.areEqual(this.bitmap, ((Custom) obj).bitmap);
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public int hashCode() {
            return this.bitmap.hashCode();
        }

        public String toString() {
            return "Custom(bitmap=" + this.bitmap + ")";
        }
    }

    public /* synthetic */ BubbleIcon(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void setOnImageView(ImageView imageView) {
        if (this instanceof AppIcon) {
            imageView.setImageDrawable(BitmapInfo.newIcon$default(((AppIcon) this).getBitmapInfo(), imageView.getContext(), 0, 6));
        } else if (this instanceof Custom) {
            imageView.setImageBitmap(((Custom) this).getBitmap());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    private BubbleIcon() {
    }
}
