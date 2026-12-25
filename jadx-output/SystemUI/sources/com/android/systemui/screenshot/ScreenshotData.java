package com.android.systemui.screenshot;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Rect;
import android.net.Uri;
import android.os.UserHandle;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.internal.util.ScreenshotRequest;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotData {
    public static final Companion Companion = new Companion();
    private Bitmap bitmap;
    private final Uri customSaveUri;
    public final int displayId;
    private final Insets originalInsets;
    private final Rect originalScreenBounds;
    public final int source;
    public final boolean suppressLongScreenshot;
    public final int taskId;
    private final ComponentName topComponent;
    public final int type;
    private final UserHandle userHandle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ScreenshotData forTesting(UserHandle userHandle, int i, ComponentName componentName, Bitmap bitmap, Uri uri) {
            return new ScreenshotData(1, i, userHandle, componentName, 0, null, Insets.NONE, bitmap, 0, uri, false);
        }

        public final ScreenshotData fromRequest(ScreenshotRequest screenshotRequest, int i) {
            return new ScreenshotData(screenshotRequest.getType(), screenshotRequest.getSource(), UserHandle.of(screenshotRequest.getUserId()), screenshotRequest.getTopComponent(), screenshotRequest.getTaskId(), screenshotRequest.getBoundsInScreen(), screenshotRequest.getInsets(), screenshotRequest.getBitmap(), i, screenshotRequest.getCustomSaveUri(), false);
        }
    }

    public ScreenshotData(@WindowManager.ScreenshotType int i, @WindowManager.ScreenshotSource int i2, UserHandle userHandle, ComponentName componentName, int i3, Rect rect, Insets insets, Bitmap bitmap, int i4, Uri uri, boolean z) {
        this.type = i;
        this.source = i2;
        this.userHandle = userHandle;
        this.topComponent = componentName;
        this.taskId = i3;
        this.originalScreenBounds = rect;
        this.originalInsets = insets;
        this.bitmap = bitmap;
        this.displayId = i4;
        this.customSaveUri = uri;
        this.suppressLongScreenshot = z;
    }

    public static /* synthetic */ ScreenshotData copy$default(ScreenshotData screenshotData, int i, UserHandle userHandle, ComponentName componentName, int i2, Rect rect, Bitmap bitmap, int i3) {
        if ((i3 & 1) != 0) {
            i = screenshotData.type;
        }
        int i4 = i;
        int i5 = screenshotData.source;
        if ((i3 & 4) != 0) {
            userHandle = screenshotData.userHandle;
        }
        UserHandle userHandle2 = userHandle;
        if ((i3 & 8) != 0) {
            componentName = screenshotData.topComponent;
        }
        return screenshotData.copy(i4, i5, userHandle2, componentName, (i3 & 16) != 0 ? screenshotData.taskId : i2, (i3 & 32) != 0 ? screenshotData.originalScreenBounds : rect, screenshotData.originalInsets, (i3 & 128) != 0 ? screenshotData.bitmap : bitmap, screenshotData.displayId, screenshotData.customSaveUri, (i3 & 1024) != 0 ? screenshotData.suppressLongScreenshot : true);
    }

    public static final ScreenshotData fromRequest(ScreenshotRequest screenshotRequest, int i) {
        return Companion.fromRequest(screenshotRequest, i);
    }

    public final Uri component10() {
        return this.customSaveUri;
    }

    public final UserHandle component3() {
        return this.userHandle;
    }

    public final ComponentName component4() {
        return this.topComponent;
    }

    public final Rect component6() {
        return this.originalScreenBounds;
    }

    public final Insets component7() {
        return this.originalInsets;
    }

    public final Bitmap component8() {
        return this.bitmap;
    }

    public final ScreenshotData copy(@WindowManager.ScreenshotType int i, @WindowManager.ScreenshotSource int i2, UserHandle userHandle, ComponentName componentName, int i3, Rect rect, Insets insets, Bitmap bitmap, int i4, Uri uri, boolean z) {
        return new ScreenshotData(i, i2, userHandle, componentName, i3, rect, insets, bitmap, i4, uri, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenshotData)) {
            return false;
        }
        ScreenshotData screenshotData = (ScreenshotData) obj;
        return this.type == screenshotData.type && this.source == screenshotData.source && Intrinsics.areEqual(this.userHandle, screenshotData.userHandle) && Intrinsics.areEqual(this.topComponent, screenshotData.topComponent) && this.taskId == screenshotData.taskId && Intrinsics.areEqual(this.originalScreenBounds, screenshotData.originalScreenBounds) && Intrinsics.areEqual(this.originalInsets, screenshotData.originalInsets) && Intrinsics.areEqual(this.bitmap, screenshotData.bitmap) && this.displayId == screenshotData.displayId && Intrinsics.areEqual(this.customSaveUri, screenshotData.customSaveUri) && this.suppressLongScreenshot == screenshotData.suppressLongScreenshot;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final Uri getCustomSaveUri() {
        return this.customSaveUri;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final Insets getOriginalInsets() {
        return this.originalInsets;
    }

    public final Rect getOriginalScreenBounds() {
        return this.originalScreenBounds;
    }

    public final String getPackageNameString() {
        String packageName;
        ComponentName componentName = this.topComponent;
        return (componentName == null || (packageName = componentName.getPackageName()) == null) ? "" : packageName;
    }

    public final int getSource() {
        return this.source;
    }

    public final boolean getSuppressLongScreenshot() {
        return this.suppressLongScreenshot;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final ComponentName getTopComponent() {
        return this.topComponent;
    }

    public final int getType() {
        return this.type;
    }

    public final UserHandle getUserHandle() {
        return this.userHandle;
    }

    public final int hashCode() {
        int iHashCode = (this.userHandle.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.source, Integer.hashCode(this.type) * 31, 31)) * 31;
        ComponentName componentName = this.topComponent;
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, (iHashCode + (componentName == null ? 0 : componentName.hashCode())) * 31, 31);
        Rect rect = this.originalScreenBounds;
        int iHashCode2 = (this.originalInsets.hashCode() + ((iM + (rect == null ? 0 : rect.hashCode())) * 31)) * 31;
        Bitmap bitmap = this.bitmap;
        int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, (iHashCode2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31);
        Uri uri = this.customSaveUri;
        return Boolean.hashCode(this.suppressLongScreenshot) + ((iM2 + (uri != null ? uri.hashCode() : 0)) * 31);
    }

    public final void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public String toString() {
        UserHandle userHandle = this.userHandle;
        ComponentName componentName = this.topComponent;
        Rect rect = this.originalScreenBounds;
        Insets insets = this.originalInsets;
        Bitmap bitmap = this.bitmap;
        Uri uri = this.customSaveUri;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("ScreenshotData(type=", this.type, this.source, ", source=", ", userHandle=");
        sbM.append(userHandle);
        sbM.append(", topComponent=");
        sbM.append(componentName);
        sbM.append(", taskId=");
        sbM.append(this.taskId);
        sbM.append(", originalScreenBounds=");
        sbM.append(rect);
        sbM.append(", originalInsets=");
        sbM.append(insets);
        sbM.append(", bitmap=");
        sbM.append(bitmap);
        sbM.append(", displayId=");
        sbM.append(this.displayId);
        sbM.append(", customSaveUri=");
        sbM.append(uri);
        sbM.append(", suppressLongScreenshot=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.suppressLongScreenshot);
    }
}
