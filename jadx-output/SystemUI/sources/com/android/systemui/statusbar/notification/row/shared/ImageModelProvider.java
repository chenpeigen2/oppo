package com.android.systemui.statusbar.notification.row.shared;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ImageModelProvider {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class IdentityImageTransform extends ImageTransform {
        public static final IdentityImageTransform INSTANCE = new IdentityImageTransform("Identity");

        @Override // com.android.systemui.statusbar.notification.row.shared.ImageModelProvider.ImageTransform
        public Drawable transformDrawable(Drawable drawable) {
            return drawable;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class ImageSizeClass {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ImageSizeClass[] $VALUES;
        public static final ImageSizeClass MediumSquare;
        public static final ImageSizeClass SmallSquare;

        static {
            ImageSizeClass imageSizeClass = new ImageSizeClass("SmallSquare", 0);
            SmallSquare = imageSizeClass;
            ImageSizeClass imageSizeClass2 = new ImageSizeClass("MediumSquare", 1);
            MediumSquare = imageSizeClass2;
            ImageSizeClass[] imageSizeClassArr = {imageSizeClass, imageSizeClass2, new ImageSizeClass("LargeWide", 2)};
            $VALUES = imageSizeClassArr;
            $ENTRIES = EnumEntriesKt.enumEntries(imageSizeClassArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ImageSizeClass valueOf(String str) {
            return (ImageSizeClass) Enum.valueOf(ImageSizeClass.class, str);
        }

        public static ImageSizeClass[] values() {
            return (ImageSizeClass[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ImageTransform {
        private final String key;

        public ImageTransform(String str) {
            this.key = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof ImageTransform)) {
                return Intrinsics.areEqual(this.key, ((ImageTransform) obj).key);
            }
            return false;
        }

        public final String getKey() {
            return this.key;
        }

        public boolean getRequiresSoftwareBitmapInput() {
            return false;
        }

        public final int hashCode() {
            return this.key.hashCode();
        }

        public abstract Drawable transformDrawable(Drawable drawable);
    }

    ImageModel getImageModel(Icon icon, ImageSizeClass imageSizeClass, ImageTransform imageTransform);
}
