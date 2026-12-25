package com.android.systemui.people;

import android.graphics.ImageDecoder;
import android.util.Size;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleTileViewHelper$$ExternalSyntheticLambda5 implements ImageDecoder.OnHeaderDecodedListener {
    public /* synthetic */ PeopleTileViewHelper f$0;

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        PeopleTileViewHelper peopleTileViewHelper = this.f$0;
        int iMax = Math.max((int) RowView$$ExternalSyntheticOutline0.m(peopleTileViewHelper.mContext, 1, peopleTileViewHelper.mWidth), (int) RowView$$ExternalSyntheticOutline0.m(peopleTileViewHelper.mContext, 1, peopleTileViewHelper.mHeight));
        int iMin = (int) (Math.min(r9, r6) * 1.5d);
        if (iMin < iMax) {
            iMax = iMin;
        }
        Size size = imageInfo.getSize();
        imageDecoder.setTargetSampleSize(Math.max(1, Integer.highestOneBit((int) Math.floor(Math.max(size.getHeight(), size.getWidth()) > iMax ? (r6 * 1.0f) / iMax : 1.0d))));
    }
}
