package com.android.systemui.media.dialog;

import com.android.systemui.monet.ColorScheme;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputColorSchemeDynamic extends MediaOutputColorScheme {
    public final DynamicScheme mMaterialScheme;

    public MediaOutputColorSchemeDynamic(ColorScheme colorScheme) {
        this.mMaterialScheme = colorScheme.getMaterialScheme();
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getOnPrimary() {
        return this.mMaterialScheme.getOnPrimary();
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getOnSurface() {
        return this.mMaterialScheme.getOnSurface();
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getOnSurfaceVariant() {
        return this.mMaterialScheme.getOnSurfaceVariant();
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getOutline() {
        return this.mMaterialScheme.getOutline();
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getOutlineVariant() {
        return this.mMaterialScheme.getOutlineVariant();
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getPrimary() {
        return this.mMaterialScheme.getPrimary();
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getSecondary() {
        return this.mMaterialScheme.getSecondary();
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getSecondaryContainer() {
        return this.mMaterialScheme.getSecondaryContainer();
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getSurfaceContainer() {
        return this.mMaterialScheme.getSurfaceContainer();
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorScheme
    public int getSurfaceContainerHigh() {
        return this.mMaterialScheme.getSurfaceContainerHigh();
    }
}
