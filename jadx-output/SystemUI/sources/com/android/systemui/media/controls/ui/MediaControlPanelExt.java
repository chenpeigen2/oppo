package com.android.systemui.media.controls.ui;

import android.content.Context;
import android.media.session.MediaController;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel;
import com.android.systemui.media.controls.ui.controller.MediaViewController;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.notification.NotificationEx;
import com.android.systemui.plugins.FalsingManager;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class MediaControlPanelExt implements NotificationEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaControlPanelExt";
    public MediaControlPanel mediaControlPanel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public void bind(MediaControlPanel mediaControlPanel) {
        setMediaControlPanel(mediaControlPanel);
    }

    public boolean bindActionButtons(MediaViewHolder mediaViewHolder, MediaData mediaData, ConstraintSet constraintSet, Function2 function2) {
        return false;
    }

    public void bindNoIntentClickListener(Context context, MediaViewHolder mediaViewHolder, String str) {
    }

    public final MediaControlPanel getMediaControlPanel() {
        MediaControlPanel mediaControlPanel = this.mediaControlPanel;
        if (mediaControlPanel != null) {
            return mediaControlPanel;
        }
        return null;
    }

    public void initButtonColor(ImageButton imageButton, int i) {
    }

    public boolean isBuffering(MediaController mediaController) {
        return false;
    }

    public boolean isValidTap(FalsingManager falsingManager, MediaController mediaController) {
        return !falsingManager.isFalseTap(2);
    }

    public boolean proxyAttachPlayer(MediaViewHolder mediaViewHolder, SeekBarViewModel seekBarViewModel, MediaViewController mediaViewController) {
        return false;
    }

    public boolean proxyBindArtworkAndColors(MediaData mediaData, String str, boolean z) {
        return false;
    }

    public void recordClickPanelButton(String str, CharSequence charSequence) {
    }

    public final void setMediaControlPanel(MediaControlPanel mediaControlPanel) {
        this.mediaControlPanel = mediaControlPanel;
    }

    public boolean updateScrubbingTimeVisibility(MediaViewHolder mediaViewHolder) {
        return false;
    }

    public boolean updateTextWithoutAnim(TextView textView, TextView textView2, MediaData mediaData, long j) {
        return false;
    }
}
