package com.android.systemui.media.controls.ui.controller;

import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Trace;
import android.util.Log;
import android.widget.ImageView;
import com.android.systemui.R;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.monet.ColorScheme;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda22 implements Runnable {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ MediaData f$10;
    public /* synthetic */ String f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ ColorScheme f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Drawable f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // java.lang.Runnable
    public final void run() {
        MediaControlPanel mediaControlPanel = this.f$0;
        int i = this.f$1;
        String str = this.f$2;
        int i2 = this.f$3;
        ColorScheme colorScheme = this.f$4;
        boolean z = this.f$5;
        boolean z2 = this.f$6;
        Drawable drawable = this.f$7;
        int i3 = this.f$8;
        int i4 = this.f$9;
        MediaData mediaData = this.f$10;
        if (i < mediaControlPanel.mArtworkBoundId) {
            Trace.endAsyncSection(str, i2);
            return;
        }
        mediaControlPanel.mArtworkBoundId = i;
        boolean zUpdateColorScheme = mediaControlPanel.mColorSchemeTransition.updateColorScheme(colorScheme);
        ImageView albumView = mediaControlPanel.mMediaViewHolder.getAlbumView();
        albumView.setPadding(0, 0, 0, 0);
        if (z || zUpdateColorScheme || (!mediaControlPanel.mIsArtworkBound && z2)) {
            if (mediaControlPanel.mPrevArtwork == null) {
                albumView.setImageDrawable(drawable);
            } else {
                TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{mediaControlPanel.mPrevArtwork, drawable});
                MediaControlPanel.scaleTransitionDrawableLayer(transitionDrawable, 0, i3, i4);
                MediaControlPanel.scaleTransitionDrawableLayer(transitionDrawable, 1, i3, i4);
                transitionDrawable.setLayerGravity(0, 17);
                transitionDrawable.setLayerGravity(1, 17);
                transitionDrawable.setCrossFadeEnabled(true);
                albumView.setImageDrawable(transitionDrawable);
                transitionDrawable.startTransition(z2 ? 333 : 80);
            }
            mediaControlPanel.mPrevArtwork = drawable;
            mediaControlPanel.mIsArtworkBound = z2;
        }
        ImageView appIcon = mediaControlPanel.mMediaViewHolder.getAppIcon();
        appIcon.clearColorFilter();
        if (mediaData.getAppIcon() == null || mediaData.getResumption()) {
            appIcon.setColorFilter(mediaControlPanel.getGrayscaleFilter());
            try {
                appIcon.setImageDrawable(mediaControlPanel.mContext.getPackageManager().getApplicationIcon(mediaControlPanel.mContext.getPackageManager().getApplicationInfoAsUser(mediaData.getPackageName(), 0, mediaControlPanel.mMediaData.getUserId())));
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("MediaControlPanel", "Cannot find icon for package " + mediaData.getPackageName(), e);
                appIcon.setImageResource(R.drawable.ic_music_note);
                appIcon.setColorFilter(-1);
            }
        } else {
            appIcon.setImageIcon(mediaData.getAppIcon());
            appIcon.setColorFilter(mediaControlPanel.mColorSchemeTransition.getAppIconColor());
        }
        Trace.endAsyncSection(str, i2);
    }
}
