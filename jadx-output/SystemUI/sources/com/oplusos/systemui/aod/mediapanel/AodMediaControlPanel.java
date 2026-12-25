package com.oplusos.systemui.aod.mediapanel;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.media.controls.models.player.OplusMediaDataEx;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplus.systemui.notification.mediapanel.AodMediaPromptController;
import com.oplus.systemui.notification.mediapanel.SpotifyMediaControl;
import com.oplus.systemui.notification.mediapanel.util.AodMediaStatisticUtil;
import com.oplus.systemui.notification.mediapanel.widget.AodMediaPanelView;
import com.oplusos.systemui.aod.mediapanel.viewstate.AodMediaViewStateHolderExpanded;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodMediaControlPanel implements IBackSreenCallBack {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AodMediaControlPanel";
    private AodMediaController aodMediaController;
    private final AodMediaPromptController aodMediaPromptController;
    private final AodMediaViewStateController aodMediaViewStateController;
    private final AodMediaControlPanel$configChangeListener$1 configChangeListener;
    private final ConfigurationController configurationController;
    public Context context;
    private MediaController controller;
    public final int mediaAppIconSize;
    public final int mediaPanelActionImageSize;
    public final int mediaPanelAlbumSize;
    public final int mediaPanelGroupPaddingHorizontal;
    public final int mediaPanelGroupPaddingVertical;
    private AodMediaViewHolder mediaViewHolder;
    private AodMediaPanelView player;
    public final int radiusCorner;
    private SpotifyMediaControl spotifyMediaControl;
    private MediaSession.Token token;
    private final AodMediaViewStateHolderExpanded viewStateExpanded;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public AodMediaControlPanel(Context context, ConfigurationController configurationController, AodMediaPromptController aodMediaPromptController, AodMediaViewStateController aodMediaViewStateController, AodMediaViewStateHolderExpanded aodMediaViewStateHolderExpanded) {
        this.configurationController = configurationController;
        this.aodMediaPromptController = aodMediaPromptController;
        this.aodMediaViewStateController = aodMediaViewStateController;
        this.viewStateExpanded = aodMediaViewStateHolderExpanded;
        this.context = AodUtils.getFixContext(context);
        this.spotifyMediaControl = new SpotifyMediaControl(aodMediaPromptController);
        AodMediaControlPanel$configChangeListener$1 aodMediaControlPanel$configChangeListener$1 = new AodMediaControlPanel$configChangeListener$1();
        aodMediaControlPanel$configChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configChangeListener = aodMediaControlPanel$configChangeListener$1;
        configurationController.addCallback(aodMediaControlPanel$configChangeListener$1);
        this.radiusCorner = this.context.getResources().getDimensionPixelSize(R.dimen.aod_custom_action_drawable_corner);
        this.mediaPanelAlbumSize = this.context.getResources().getDimensionPixelSize(R.dimen.aod_media_album_art_size_collapse);
        this.mediaPanelActionImageSize = this.context.getResources().getDimensionPixelSize(R.dimen.aod_custom_action_drawable_size);
        this.mediaPanelGroupPaddingHorizontal = this.context.getResources().getDimensionPixelSize(R.dimen.aod_media_panel_group_padding_horizontal);
        this.mediaAppIconSize = this.context.getResources().getDimensionPixelSize(R.dimen.aod_media_app_icon_size);
        this.mediaPanelGroupPaddingVertical = this.context.getResources().getDimensionPixelSize(R.dimen.aod_media_panel_group_padding_vertical);
    }

    public static void setSemanticButton$default(AodMediaControlPanel aodMediaControlPanel, ImageButton imageButton, MediaAction mediaAction) {
        if (imageButton == null) {
            OplusNotificationLogger.logAodMediaPanel(TAG, "setSemanticButton --> button is null!");
            return;
        }
        if (mediaAction == null) {
            imageButton.setImageIcon(null);
            imageButton.setContentDescription(null);
            imageButton.setEnabled(false);
            imageButton.setTag(R.id.force_showing_tag, null);
            imageButton.setVisibility(8);
            return;
        }
        Drawable iconForAod = mediaAction.getMediaActionEx().getIconForAod();
        if (iconForAod == null) {
            Icon icon = mediaAction.getMediaActionEx().getIcon();
            Drawable drawableLoadDrawable = icon != null ? icon.loadDrawable(aodMediaControlPanel.context) : null;
            iconForAod = drawableLoadDrawable == null ? mediaAction.getIcon() : drawableLoadDrawable;
        }
        if (iconForAod instanceof Animatable) {
            ((Animatable) iconForAod).start();
        }
        imageButton.setImageDrawable(iconForAod);
        imageButton.setContentDescription(mediaAction.getContentDescription());
        Runnable action = mediaAction.getAction();
        if (action == null || !mediaAction.getMediaActionEx().getEnabled()) {
            imageButton.setEnabled(false);
        } else {
            imageButton.setEnabled(true);
            AodMediaControlPanel$setSemanticButton$1 aodMediaControlPanel$setSemanticButton$1 = new AodMediaControlPanel$setSemanticButton$1();
            aodMediaControlPanel$setSemanticButton$1.$action = action;
            VarHandle.storeStoreFence();
            imageButton.setOnClickListener(aodMediaControlPanel$setSemanticButton$1);
        }
        imageButton.setTag(R.id.force_showing_tag, 1);
        imageButton.setVisibility(0);
    }

    public final void attachPlayer(AodMediaViewHolder aodMediaViewHolder, AodMediaController aodMediaController) {
        this.mediaViewHolder = aodMediaViewHolder;
        this.player = aodMediaViewHolder.getPlayer();
        this.aodMediaController = aodMediaController;
    }

    public final void bindArtistText(MediaData mediaData) {
        OplusMediaDataEx mediaDataEx;
        AodMediaViewHolder aodMediaViewHolder = this.mediaViewHolder;
        CharSequence artist = null;
        TextView artistText = aodMediaViewHolder != null ? aodMediaViewHolder.getArtistText() : null;
        if (artistText != null) {
            if (this.aodMediaViewStateController.getRehearsing()) {
                if (mediaData != null && (mediaDataEx = mediaData.getMediaDataEx()) != null) {
                    artist = mediaDataEx.getArtist2();
                }
            } else if (mediaData != null) {
                artist = mediaData.getArtist();
            }
            artistText.setText(artist);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04f0 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v17, types: [T, android.graphics.drawable.Drawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindPlayer(com.android.systemui.media.controls.shared.model.MediaData r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 1329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.aod.mediapanel.AodMediaControlPanel.bindPlayer(com.android.systemui.media.controls.shared.model.MediaData, java.lang.String):void");
    }

    public final void destroy() {
        OplusNotificationLogger.logAodMediaPanel(TAG, "destroy");
        AodMediaViewHolder aodMediaViewHolder = this.mediaViewHolder;
        if (aodMediaViewHolder != null) {
            aodMediaViewHolder.unRegisterBSCb();
        }
        this.configurationController.removeCallback(this.configChangeListener);
        AodMediaController aodMediaController = this.aodMediaController;
        if (aodMediaController != null) {
            aodMediaController.release();
        }
        this.aodMediaController = null;
    }

    public final String getClickTargetEvent(int i) {
        MediaData boundMediaData;
        if (i == R.id.aod_media_container) {
            return this.aodMediaViewStateController.getRehearsing() ? AodMediaStatisticUtil.EVENT_REHEARSING : AodMediaStatisticUtil.EVENT_MEDIA_ROOT;
        }
        if (i != R.id.actionPlayPause) {
            return i == R.id.actionPrev ? AodMediaStatisticUtil.EVENT_PREV : i == R.id.actionNext ? AodMediaStatisticUtil.EVENT_NEXT : i == R.id.like ? AodMediaStatisticUtil.EVENT_LIKE : i == R.id.action0 ? AodMediaStatisticUtil.EVENT_CUSTOM_ACTION_0 : i == R.id.action1 ? AodMediaStatisticUtil.EVENT_CUSTOM_ACTION_1 : i == R.id.action2 ? AodMediaStatisticUtil.EVENT_CUSTOM_ACTION_2 : i == R.id.action3 ? AodMediaStatisticUtil.EVENT_CUSTOM_ACTION_3 : "";
        }
        AodMediaController aodMediaController = this.aodMediaController;
        return (aodMediaController == null || (boundMediaData = aodMediaController.getBoundMediaData()) == null) ? false : Intrinsics.areEqual(boundMediaData.isPlaying(), Boolean.TRUE) ? "pause" : AodMediaStatisticUtil.EVENT_PLAY;
    }

    public final AodMediaPanelView getPlayerView() {
        return this.player;
    }

    public final void onElementClick(int i) {
        String strM;
        AodMediaController aodMediaController;
        if (LogUtil.getNormalDebug()) {
            try {
                Resources resources = this.context.getResources();
                if (resources == null || (strM = resources.getResourceName(i)) == null) {
                    strM = "unKnow_" + i;
                }
            } catch (Exception unused) {
                strM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "exception_");
            }
            OplusNotificationLogger.logAodMediaPanel(TAG, "onElementClick() called with: resName = " + strM + " animating = " + this.aodMediaViewStateController.getAnimating());
        } else {
            strM = "";
        }
        if (this.aodMediaViewStateController.getAnimating()) {
            return;
        }
        if (i == R.id.aod_media_container) {
            if (this.aodMediaViewStateController.getRehearsing()) {
                AodMediaStatisticUtil.collectAodMediaActionClicked(this.context, getClickTargetEvent(i));
                this.aodMediaPromptController.onRehearsingClick();
            }
            if (this.aodMediaViewStateController.aodLayoutDirection == 2 || (aodMediaController = this.aodMediaController) == null) {
                return;
            }
            aodMediaController.toggleUpdatePanelExpandedState();
            return;
        }
        if (i != R.id.actionPlayPause && i != R.id.actionPrev && i != R.id.actionNext && i != R.id.like) {
            if (i == R.id.action0 || i == R.id.action1 || i == R.id.action2 || i == R.id.action3) {
                AodMediaViewHolder aodMediaViewHolder = this.mediaViewHolder;
                LinearLayout customButtonLayoutById = aodMediaViewHolder != null ? aodMediaViewHolder.getCustomButtonLayoutById(i) : null;
                if (customButtonLayoutById != null) {
                    customButtonLayoutById.performClick();
                }
                AodMediaController aodMediaController2 = this.aodMediaController;
                if (aodMediaController2 != null) {
                    aodMediaController2.resetOperateTimeout(this.aodMediaViewStateController.getCurState(), true);
                }
                AodMediaStatisticUtil.collectAodMediaActionClicked(this.context, getClickTargetEvent(i));
                return;
            }
            return;
        }
        AodMediaViewHolder aodMediaViewHolder2 = this.mediaViewHolder;
        ImageButton actionButton = aodMediaViewHolder2 != null ? aodMediaViewHolder2.getActionButton(i) : null;
        if (actionButton == null || !actionButton.isEnabled()) {
            if (LogUtil.getNormalDebug()) {
                OplusNotificationLogger.logAodMediaPanel(TAG, "onElementClick Failed : action click failed resName = ".concat(strM));
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug()) {
            boolean zIsAttachedToWindow = actionButton.isAttachedToWindow();
            ViewParent parent = actionButton.getParent();
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onElementClick: action click resName = ", strM, ", ", zIsAttachedToWindow, " -- ");
            sbM.append(parent);
            OplusNotificationLogger.logAodMediaPanel(TAG, sbM.toString());
        }
        actionButton.performClick();
        AodMediaController aodMediaController3 = this.aodMediaController;
        if (aodMediaController3 != null) {
            aodMediaController3.resetOperateTimeout(this.aodMediaViewStateController.getCurState(), true);
        }
        AodMediaStatisticUtil.collectAodMediaActionClicked(this.context, getClickTargetEvent(i));
    }

    public final void registerBlackScreenGestureCallback() {
        OplusNotificationLogger.logAodMediaPanel(TAG, "registerBlackScreenGestureCallback: " + (this.mediaViewHolder != null));
        AodMediaViewHolder aodMediaViewHolder = this.mediaViewHolder;
        if (aodMediaViewHolder != null) {
            aodMediaViewHolder.registerBSCb(this);
        }
    }

    public final void tryAddPlayerToMediaViewGroup(ViewGroup viewGroup) {
        if (viewGroup != null) {
            AodMediaPanelView aodMediaPanelView = this.player;
            if (aodMediaPanelView == null || aodMediaPanelView.isAttachedToWindow()) {
                AodMediaPanelView aodMediaPanelView2 = this.player;
                if ((aodMediaPanelView2 != null ? aodMediaPanelView2.getParent() : null) != null) {
                    return;
                }
            }
            OplusNotificationLogger.logAodMediaPanel(TAG, "addPlayerToMediaViewGroup");
            viewGroup.setPadding(0, 0, 0, 0);
            AodMediaPanelView aodMediaPanelView3 = this.player;
            if (aodMediaPanelView3 != null) {
                int i = this.mediaPanelGroupPaddingHorizontal;
                int i2 = this.mediaPanelGroupPaddingVertical;
                aodMediaPanelView3.setPaddingRelative(i, i2, i, i2);
            }
            viewGroup.removeAllViews();
            AodMediaPanelView aodMediaPanelView4 = this.player;
            if ((aodMediaPanelView4 != null ? aodMediaPanelView4.getParent() : null) != null) {
                AodMediaPanelView aodMediaPanelView5 = this.player;
                ((ViewGroup) (aodMediaPanelView5 != null ? aodMediaPanelView5.getParent() : null)).removeView(this.player);
            }
            viewGroup.addView(this.player, new ViewGroup.MarginLayoutParams(-2, -2));
        }
    }

    public final void unRegisterBlackScreenGestureCallback() {
        OplusNotificationLogger.logAodMediaPanel(TAG, "unRegisterBlackScreenGestureCallback: " + (this.mediaViewHolder != null));
        AodMediaViewHolder aodMediaViewHolder = this.mediaViewHolder;
        if (aodMediaViewHolder != null) {
            aodMediaViewHolder.unRegisterBSCb();
        }
    }
}
