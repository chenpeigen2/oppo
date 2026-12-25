package com.android.systemui.media.dialog;

import android.content.Context;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputColorSchemeSystem extends MediaOutputColorScheme {
    private final Context mContext;

    public MediaOutputColorSchemeSystem(Context context) {
        this.mContext = context;
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getOnPrimary() {
        return this.mContext.getColor(R.color.media_dialog_on_primary);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getOnSurface() {
        return this.mContext.getColor(R.color.media_dialog_on_surface);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getOnSurfaceVariant() {
        return this.mContext.getColor(R.color.media_dialog_on_surface_variant);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getOutline() {
        return this.mContext.getColor(R.color.media_dialog_outline);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getOutlineVariant() {
        return this.mContext.getColor(R.color.media_dialog_outline_variant);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getPrimary() {
        return this.mContext.getColor(R.color.media_dialog_primary);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getSecondary() {
        return this.mContext.getColor(R.color.media_dialog_secondary);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getSecondaryContainer() {
        return this.mContext.getColor(R.color.media_dialog_secondary_container);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getSurfaceContainer() {
        return this.mContext.getColor(R.color.media_dialog_surface_container);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getSurfaceContainerHigh() {
        return this.mContext.getColor(R.color.media_dialog_surface_container_high);
    }
}
