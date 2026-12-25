package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.ColorDrawable;
import com.android.launcher3.icons.ShapeRenderer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IconShape {
    public static final Companion Companion = new Companion();
    public static final IconShape EMPTY;
    public final Path path;
    public final int pathSize;
    public final Bitmap shadowLayer;
    public final ShapeRenderer shapeRenderer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        AdaptiveIconDrawable adaptiveIconDrawable = new AdaptiveIconDrawable(new ColorDrawable(-1), null);
        adaptiveIconDrawable.setBounds(0, 0, 100, 100);
        Path iconMask = adaptiveIconDrawable.getIconMask();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(-1);
        EMPTY = new IconShape(100, iconMask, bitmapCreateBitmap, new ShapeRenderer.PathRenderer(iconMask));
    }

    public IconShape(int i, Path path, Bitmap bitmap, ShapeRenderer shapeRenderer) {
        this.pathSize = i;
        this.path = path;
        this.shadowLayer = bitmap;
        this.shapeRenderer = shapeRenderer;
    }

    public final Path component2() {
        return this.path;
    }

    public final Bitmap component3() {
        return this.shadowLayer;
    }

    public final ShapeRenderer component4() {
        return this.shapeRenderer;
    }

    public final IconShape copy(int i, Path path, Bitmap bitmap, ShapeRenderer shapeRenderer) {
        return new IconShape(i, path, bitmap, shapeRenderer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconShape)) {
            return false;
        }
        IconShape iconShape = (IconShape) obj;
        return this.pathSize == iconShape.pathSize && Intrinsics.areEqual(this.path, iconShape.path) && Intrinsics.areEqual(this.shadowLayer, iconShape.shadowLayer) && Intrinsics.areEqual(this.shapeRenderer, iconShape.shapeRenderer);
    }

    public final int hashCode() {
        return this.shapeRenderer.hashCode() + ((this.shadowLayer.hashCode() + ((this.path.hashCode() + (Integer.hashCode(this.pathSize) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "IconShape(pathSize=" + this.pathSize + ", path=" + this.path + ", shadowLayer=" + this.shadowLayer + ", shapeRenderer=" + this.shapeRenderer + ")";
    }
}
