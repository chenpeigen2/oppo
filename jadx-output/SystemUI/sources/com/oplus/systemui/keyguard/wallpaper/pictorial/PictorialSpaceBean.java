package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.graphics.drawable.Drawable;
import android.os.ParcelFileDescriptor;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PictorialSpaceBean {
    private final String fileUri;
    private final ParcelFileDescriptor pfd;
    private final String pictorialExtra;
    private Drawable previewDrawable;

    public PictorialSpaceBean(String str, String str2, ParcelFileDescriptor parcelFileDescriptor, Drawable drawable) {
        this.fileUri = str;
        this.pictorialExtra = str2;
        this.pfd = parcelFileDescriptor;
        this.previewDrawable = drawable;
    }

    public final String component1() {
        return this.fileUri;
    }

    public final String component2() {
        return this.pictorialExtra;
    }

    public final ParcelFileDescriptor component3() {
        return this.pfd;
    }

    public final Drawable component4() {
        return this.previewDrawable;
    }

    public final PictorialSpaceBean copy(String str, String str2, ParcelFileDescriptor parcelFileDescriptor, Drawable drawable) {
        return new PictorialSpaceBean(str, str2, parcelFileDescriptor, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PictorialSpaceBean)) {
            return false;
        }
        PictorialSpaceBean pictorialSpaceBean = (PictorialSpaceBean) obj;
        return Intrinsics.areEqual(this.fileUri, pictorialSpaceBean.fileUri) && Intrinsics.areEqual(this.pictorialExtra, pictorialSpaceBean.pictorialExtra) && Intrinsics.areEqual(this.pfd, pictorialSpaceBean.pfd) && Intrinsics.areEqual(this.previewDrawable, pictorialSpaceBean.previewDrawable);
    }

    public final String getFileUri() {
        return this.fileUri;
    }

    public final ParcelFileDescriptor getPfd() {
        return this.pfd;
    }

    public final String getPictorialExtra() {
        return this.pictorialExtra;
    }

    public final Drawable getPreviewDrawable() {
        return this.previewDrawable;
    }

    public final int hashCode() {
        String str = this.fileUri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pictorialExtra;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ParcelFileDescriptor parcelFileDescriptor = this.pfd;
        int iHashCode3 = (iHashCode2 + (parcelFileDescriptor == null ? 0 : parcelFileDescriptor.hashCode())) * 31;
        Drawable drawable = this.previewDrawable;
        return iHashCode3 + (drawable != null ? drawable.hashCode() : 0);
    }

    public final void setPreviewDrawable(Drawable drawable) {
        this.previewDrawable = drawable;
    }

    public String toString() {
        String str = this.fileUri;
        String str2 = this.pictorialExtra;
        ParcelFileDescriptor parcelFileDescriptor = this.pfd;
        Drawable drawable = this.previewDrawable;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("PictorialSpaceBean(fileUri=", str, ", pictorialExtra=", str2, ", pfd=");
        sbM.append(parcelFileDescriptor);
        sbM.append(", previewDrawable=");
        sbM.append(drawable);
        sbM.append(")");
        return sbM.toString();
    }
}
