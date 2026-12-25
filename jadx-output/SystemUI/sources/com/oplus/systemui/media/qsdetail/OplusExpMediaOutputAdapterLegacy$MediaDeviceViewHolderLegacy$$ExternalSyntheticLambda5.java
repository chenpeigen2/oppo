package com.oplus.systemui.media.qsdetail;

import android.content.res.ColorStateList;
import android.graphics.drawable.Icon;
import android.text.TextUtils;
import com.android.settingslib.media.MediaDevice;
import com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy f$0;
    public /* synthetic */ MediaDevice f$1;
    public /* synthetic */ Icon f$2;

    @Override // java.lang.Runnable
    public final void run() {
        OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy = this.f$0;
        MediaDevice mediaDevice = this.f$1;
        Icon icon = this.f$2;
        if (TextUtils.equals(mediaDeviceViewHolderLegacy.mDeviceId, mediaDevice.getId())) {
            mediaDeviceViewHolderLegacy.mTitleIcon.setImageIcon(icon);
            mediaDeviceViewHolderLegacy.mTitleIcon.setImageTintList(ColorStateList.valueOf(OplusExpMediaOutputAdapterLegacy.this.mMediaOutputColorSchemeLegacy.getColorItemContent()));
        }
    }
}
