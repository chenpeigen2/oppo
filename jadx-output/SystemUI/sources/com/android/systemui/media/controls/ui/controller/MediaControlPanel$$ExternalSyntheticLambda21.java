package com.android.systemui.media.controls.ui.controller;

import android.app.WallpaperColors;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Log;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda21 implements Runnable {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ MediaData f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ boolean f$7;

    @Override // java.lang.Runnable
    public final void run() {
        Drawable colorDrawable;
        ColorScheme colorScheme;
        MediaControlPanel mediaControlPanel = this.f$0;
        MediaData mediaData = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        int i3 = this.f$4;
        String str = this.f$5;
        int i4 = this.f$6;
        boolean z = this.f$7;
        Intent intent = MediaControlPanel.SETTINGS_INTENT;
        Icon artwork = mediaData.getArtwork();
        WallpaperColors wallpaperColor = mediaControlPanel.getWallpaperColor(artwork);
        boolean z2 = false;
        if (wallpaperColor != null) {
            colorScheme = new ColorScheme(wallpaperColor, false, 6);
            colorDrawable = mediaControlPanel.addGradientToPlayerAlbum(artwork, colorScheme, i, i2);
            z2 = true;
        } else {
            colorDrawable = new ColorDrawable(0);
            try {
                colorScheme = new ColorScheme(WallpaperColors.fromDrawable(mediaControlPanel.mContext.getPackageManager().getApplicationIcon(mediaControlPanel.mContext.getPackageManager().getApplicationInfoAsUser(mediaData.getPackageName(), 0, mediaControlPanel.mMediaData.getUserId()))), false, 6);
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("MediaControlPanel", "Cannot find icon for package " + mediaData.getPackageName(), e);
                colorScheme = null;
            }
        }
        DelayableExecutor delayableExecutor = mediaControlPanel.mMainExecutor;
        MediaControlPanel$$ExternalSyntheticLambda22 mediaControlPanel$$ExternalSyntheticLambda22 = new MediaControlPanel$$ExternalSyntheticLambda22();
        mediaControlPanel$$ExternalSyntheticLambda22.f$0 = mediaControlPanel;
        mediaControlPanel$$ExternalSyntheticLambda22.f$1 = i3;
        mediaControlPanel$$ExternalSyntheticLambda22.f$2 = str;
        mediaControlPanel$$ExternalSyntheticLambda22.f$3 = i4;
        mediaControlPanel$$ExternalSyntheticLambda22.f$4 = colorScheme;
        mediaControlPanel$$ExternalSyntheticLambda22.f$5 = z;
        mediaControlPanel$$ExternalSyntheticLambda22.f$6 = z2;
        mediaControlPanel$$ExternalSyntheticLambda22.f$7 = colorDrawable;
        mediaControlPanel$$ExternalSyntheticLambda22.f$8 = i;
        mediaControlPanel$$ExternalSyntheticLambda22.f$9 = i2;
        mediaControlPanel$$ExternalSyntheticLambda22.f$10 = mediaData;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(mediaControlPanel$$ExternalSyntheticLambda22);
    }
}
