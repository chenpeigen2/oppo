package com.android.systemui.shared.recents.model;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.window.TaskSnapshot;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ThumbnailData {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ThumbnailData";
    public final int appearance;
    public Rect insets;
    public final boolean isRealSnapshot;
    public boolean isTranslucent;
    public Rect letterboxInsets;
    public int orientation;
    public final boolean reducedResolution;
    public final int rotation;
    public final float scale;
    public long snapshotId;
    private final Bitmap thumbnail;
    public final int windowingMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:18:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.android.systemui.shared.recents.model.ThumbnailData fromSnapshot(android.window.TaskSnapshot r19) {
            /*
                r18 = this;
                java.lang.String r1 = "ThumbnailData"
                r2 = 0
                android.graphics.Bitmap r3 = r19.wrapToBitmap()     // Catch: java.lang.IllegalArgumentException -> Ld
                r19.closeBuffer()     // Catch: java.lang.IllegalArgumentException -> Lb
                goto L14
            Lb:
                r0 = move-exception
                goto Lf
            Ld:
                r0 = move-exception
                r3 = r2
            Lf:
                java.lang.String r4 = "Unexpected snapshot without USAGE_GPU_SAMPLED_IMAGE"
                android.util.Log.e(r1, r4, r0)
            L14:
                int r0 = r19.getDensityDpi()
                if (r0 <= 0) goto L57
                if (r3 == 0) goto L27
                int r0 = r3.getDensity()
                int r4 = r19.getDensityDpi()
                if (r0 != r4) goto L27
                goto L57
            L27:
                if (r3 == 0) goto L31
                int r0 = r3.getDensity()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            L31:
                int r0 = r19.getDensityDpi()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "Updating thumbnail.density from "
                r4.<init>(r5)
                r4.append(r2)
                java.lang.String r2 = " to "
                r4.append(r2)
                r4.append(r0)
                java.lang.String r0 = r4.toString()
                android.util.Log.d(r1, r0)
                if (r3 == 0) goto L57
                int r0 = r19.getDensityDpi()
                r3.setDensity(r0)
            L57:
                if (r3 != 0) goto L70
                android.graphics.Point r0 = r19.getTaskSize()
                int r0 = r0.x
                android.graphics.Point r1 = r19.getTaskSize()
                int r1 = r1.y
                android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
                android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r0, r1, r2)
                r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                r3.eraseColor(r0)
            L70:
                r5 = r3
                android.graphics.Rect r8 = new android.graphics.Rect
                android.graphics.Rect r0 = r19.getContentInsets()
                r8.<init>(r0)
                android.graphics.Rect r9 = new android.graphics.Rect
                android.graphics.Rect r0 = r19.getLetterboxInsets()
                r9.<init>(r0)
                int r6 = r19.getOrientation()
                int r7 = r19.getRotation()
                boolean r10 = r19.isLowResolution()
                int r0 = r5.getWidth()
                float r0 = (float) r0
                android.graphics.Point r1 = r19.getTaskSize()
                int r1 = r1.x
                float r1 = (float) r1
                float r15 = r0 / r1
                boolean r11 = r19.isRealSnapshot()
                boolean r12 = r19.isTranslucent()
                int r13 = r19.getWindowingMode()
                int r14 = r19.getAppearance()
                long r16 = r19.getId()
                com.android.systemui.shared.recents.model.ThumbnailData r4 = new com.android.systemui.shared.recents.model.ThumbnailData
                r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.recents.model.ThumbnailData.Companion.fromSnapshot(android.window.TaskSnapshot):com.android.systemui.shared.recents.model.ThumbnailData");
        }

        public final HashMap<Integer, ThumbnailData> wrap(int[] iArr, TaskSnapshot[] taskSnapshotArr) {
            HashMap<Integer, ThumbnailData> map = new HashMap<>();
            if (iArr != null && taskSnapshotArr != null && iArr.length == taskSnapshotArr.length) {
                int length = taskSnapshotArr.length;
                for (int i = 0; i < length; i++) {
                    TaskSnapshot taskSnapshot = taskSnapshotArr[i];
                    if (taskSnapshot != null) {
                        map.put(Integer.valueOf(iArr[i]), ThumbnailData.Companion.fromSnapshot(taskSnapshot));
                    }
                }
            }
            return map;
        }
    }

    public ThumbnailData(Bitmap bitmap, int i, int i2, Rect rect, Rect rect2, boolean z, boolean z2, boolean z3, int i3, int i4, float f, long j) {
        this.thumbnail = bitmap;
        this.orientation = i;
        this.rotation = i2;
        this.insets = rect;
        this.letterboxInsets = rect2;
        this.reducedResolution = z;
        this.isRealSnapshot = z2;
        this.isTranslucent = z3;
        this.windowingMode = i3;
        this.appearance = i4;
        this.scale = f;
        this.snapshotId = j;
    }

    public static final ThumbnailData fromSnapshot(TaskSnapshot taskSnapshot) {
        return Companion.fromSnapshot(taskSnapshot);
    }

    public static final HashMap<Integer, ThumbnailData> wrap(int[] iArr, TaskSnapshot[] taskSnapshotArr) {
        return Companion.wrap(iArr, taskSnapshotArr);
    }

    public final Bitmap component1() {
        return this.thumbnail;
    }

    public final Rect component4() {
        return this.insets;
    }

    public final Rect component5() {
        return this.letterboxInsets;
    }

    public final ThumbnailData copy(Bitmap bitmap, int i, int i2, Rect rect, Rect rect2, boolean z, boolean z2, boolean z3, int i3, int i4, float f, long j) {
        return new ThumbnailData(bitmap, i, i2, rect, rect2, z, z2, z3, i3, i4, f, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbnailData)) {
            return false;
        }
        ThumbnailData thumbnailData = (ThumbnailData) obj;
        return Intrinsics.areEqual(this.thumbnail, thumbnailData.thumbnail) && this.orientation == thumbnailData.orientation && this.rotation == thumbnailData.rotation && Intrinsics.areEqual(this.insets, thumbnailData.insets) && Intrinsics.areEqual(this.letterboxInsets, thumbnailData.letterboxInsets) && this.reducedResolution == thumbnailData.reducedResolution && this.isRealSnapshot == thumbnailData.isRealSnapshot && this.isTranslucent == thumbnailData.isTranslucent && this.windowingMode == thumbnailData.windowingMode && this.appearance == thumbnailData.appearance && Float.compare(this.scale, thumbnailData.scale) == 0 && this.snapshotId == thumbnailData.snapshotId;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final long getSnapshotId() {
        return this.snapshotId;
    }

    public final Bitmap getThumbnail() {
        return this.thumbnail;
    }

    public final int hashCode() {
        Bitmap bitmap = this.thumbnail;
        return Long.hashCode(this.snapshotId) + ChangeSize$$ExternalSyntheticOutline0.m(this.scale, MonoSpline$$ExternalSyntheticOutline0.m(this.appearance, MonoSpline$$ExternalSyntheticOutline0.m(this.windowingMode, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.letterboxInsets, EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.insets, MonoSpline$$ExternalSyntheticOutline0.m(this.rotation, MonoSpline$$ExternalSyntheticOutline0.m(this.orientation, (bitmap == null ? 0 : bitmap.hashCode()) * 31, 31), 31), 31), 31), 31, this.reducedResolution), 31, this.isRealSnapshot), 31, this.isTranslucent), 31), 31), 31);
    }

    public final void recycleBitmap() {
        Bitmap bitmap = this.thumbnail;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    public final void setOrientation(int i) {
        this.orientation = i;
    }

    public final void setSnapshotId(long j) {
        this.snapshotId = j;
    }

    public final void setTranslucent(boolean z) {
        this.isTranslucent = z;
    }

    public String toString() {
        Bitmap bitmap = this.thumbnail;
        int i = this.orientation;
        Rect rect = this.insets;
        Rect rect2 = this.letterboxInsets;
        boolean z = this.isTranslucent;
        long j = this.snapshotId;
        StringBuilder sb = new StringBuilder("ThumbnailData(thumbnail=");
        sb.append(bitmap);
        sb.append(", orientation=");
        sb.append(i);
        sb.append(", rotation=");
        sb.append(this.rotation);
        sb.append(", insets=");
        sb.append(rect);
        sb.append(", letterboxInsets=");
        sb.append(rect2);
        sb.append(", reducedResolution=");
        sb.append(this.reducedResolution);
        sb.append(", isRealSnapshot=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isTranslucent=", ", windowingMode=", sb, this.isRealSnapshot, z);
        RectList$$ExternalSyntheticOutline0.m(this.windowingMode, this.appearance, ", appearance=", ", scale=", sb);
        sb.append(this.scale);
        sb.append(", snapshotId=");
        sb.append(j);
        sb.append(")");
        return sb.toString();
    }

    public ThumbnailData() {
        this(null, 0, -1, new Rect(), new Rect(), false, true, false, 0, 0, 1.0f, 0L);
    }
}
