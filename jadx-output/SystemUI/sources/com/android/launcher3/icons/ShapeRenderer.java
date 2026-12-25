package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ShapeRenderer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AlphaMaskRenderer implements ShapeRenderer {
        private final Bitmap mask;

        public AlphaMaskRenderer(Path path, int i) {
            GraphicsUtils.noteNewBitmapCreated();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap).drawPath(path, new Paint(1));
            this.mask = bitmapCreateBitmap.extractAlpha();
        }

        @Override // com.android.launcher3.icons.ShapeRenderer
        public void render(Canvas canvas, Paint paint) {
            canvas.drawBitmap(this.mask, 0.0f, 0.0f, paint);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CircleRenderer implements ShapeRenderer {
        public float r;

        @Override // com.android.launcher3.icons.ShapeRenderer
        public void render(Canvas canvas, Paint paint) {
            float f = this.r;
            canvas.drawCircle(f, f, f, paint);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PathRenderer implements ShapeRenderer {
        private final Path path;

        public PathRenderer(Path path) {
            this.path = path;
        }

        @Override // com.android.launcher3.icons.ShapeRenderer
        public void render(Canvas canvas, Paint paint) {
            canvas.drawPath(this.path, paint);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RoundedRectRenderer implements ShapeRenderer {
        public float r;
        public float size;

        @Override // com.android.launcher3.icons.ShapeRenderer
        public void render(Canvas canvas, Paint paint) {
            float f = this.size;
            float f2 = this.r;
            canvas.drawRoundRect(0.0f, 0.0f, f, f, f2, f2, paint);
        }
    }

    void render(Canvas canvas, Paint paint);
}
