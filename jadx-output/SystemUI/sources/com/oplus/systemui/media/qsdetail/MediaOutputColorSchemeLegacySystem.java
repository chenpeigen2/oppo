package com.oplus.systemui.media.qsdetail;

import android.content.Context;
import com.android.settingslib.Utils;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MediaOutputColorSchemeLegacySystem extends OplusExpMediaOutputColorSchemeLegacy {
    private final Context mContext;

    public MediaOutputColorSchemeLegacySystem(Context context) {
        this.mContext = context;
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorButtonBackground() {
        return Utils.getColorStateListDefaultColor(R.color.media_dialog_button_background, this.mContext);
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorConnectedItemBackground() {
        return Utils.getColorStateListDefaultColor(R.color.media_dialog_connected_item_background, this.mContext);
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorDialogBackground() {
        return Utils.getColorStateListDefaultColor(R.color.media_dialog_background, this.mContext);
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorItemBackground() {
        return Utils.getColorStateListDefaultColor(R.color.media_dialog_item_background, this.mContext);
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorItemContent() {
        return Utils.getColorStateListDefaultColor(R.color.media_dialog_item_main_content, this.mContext);
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorPositiveButtonText() {
        return Utils.getColorStateListDefaultColor(R.color.media_dialog_solid_button_text, this.mContext);
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorSeekbarProgress() {
        return Utils.getColorStateListDefaultColor(R.color.media_dialog_seekbar_progress, this.mContext);
    }
}
