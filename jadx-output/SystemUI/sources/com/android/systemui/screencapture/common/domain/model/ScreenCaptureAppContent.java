package com.android.systemui.screencapture.common.domain.model;

import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.projection.MediaProjectionAppContent;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureAppContent implements TargetModel {
    public final int contentId;
    private final Icon icon;
    private final CharSequence label;
    private final String packageName;
    private final Bitmap thumbnail;
    private final String traceTag;

    public ScreenCaptureAppContent(String str, int i, CharSequence charSequence, Bitmap bitmap, Icon icon) {
        this.packageName = str;
        this.contentId = i;
        this.label = charSequence;
        this.thumbnail = bitmap;
        this.icon = icon;
        this.traceTag = ConstraintSet$$ExternalSyntheticOutline0.m(i, "AppContent(", str, ", ", ")");
    }

    public final String component1() {
        return this.packageName;
    }

    public final CharSequence component3() {
        return this.label;
    }

    public final Bitmap component4() {
        return this.thumbnail;
    }

    public final Icon component5() {
        return this.icon;
    }

    public final ScreenCaptureAppContent copy(String str, int i, CharSequence charSequence, Bitmap bitmap, Icon icon) {
        return new ScreenCaptureAppContent(str, i, charSequence, bitmap, icon);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenCaptureAppContent)) {
            return false;
        }
        ScreenCaptureAppContent screenCaptureAppContent = (ScreenCaptureAppContent) obj;
        return Intrinsics.areEqual(this.packageName, screenCaptureAppContent.packageName) && this.contentId == screenCaptureAppContent.contentId && Intrinsics.areEqual(this.label, screenCaptureAppContent.label) && Intrinsics.areEqual(this.thumbnail, screenCaptureAppContent.thumbnail) && Intrinsics.areEqual(this.icon, screenCaptureAppContent.icon);
    }

    public final int getContentId() {
        return this.contentId;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Bitmap getThumbnail() {
        return this.thumbnail;
    }

    @Override // com.android.systemui.screencapture.common.domain.model.TargetModel
    public String getTraceTag() {
        return this.traceTag;
    }

    public final int hashCode() {
        int iM = KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.label, MonoSpline$$ExternalSyntheticOutline0.m(this.contentId, this.packageName.hashCode() * 31, 31), 31);
        Bitmap bitmap = this.thumbnail;
        int iHashCode = (iM + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Icon icon = this.icon;
        return iHashCode + (icon != null ? icon.hashCode() : 0);
    }

    public String toString() {
        String str = this.packageName;
        CharSequence charSequence = this.label;
        Bitmap bitmap = this.thumbnail;
        Icon icon = this.icon;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.contentId, "ScreenCaptureAppContent(packageName=", str, ", contentId=", ", label=");
        sbM4621m.append((Object) charSequence);
        sbM4621m.append(", thumbnail=");
        sbM4621m.append(bitmap);
        sbM4621m.append(", icon=");
        sbM4621m.append(icon);
        sbM4621m.append(")");
        return sbM4621m.toString();
    }

    public ScreenCaptureAppContent(String str, MediaProjectionAppContent mediaProjectionAppContent) {
        this(str, mediaProjectionAppContent.getId(), mediaProjectionAppContent.getTitle(), mediaProjectionAppContent.getThumbnail(), mediaProjectionAppContent.getIcon());
    }
}
