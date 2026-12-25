package com.android.systemui.media.controls.ui.controller;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda10 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws PendingIntent.CanceledException {
        switch (this.$r8$classId) {
            case 0:
                MediaControlPanel mediaControlPanel = this.f$0;
                PendingIntent pendingIntent = (PendingIntent) this.f$1;
                if (!mediaControlPanel.mMediaViewController.isGutsVisible) {
                    mediaControlPanel.mLogger.logTapContentView(mediaControlPanel.mUid, mediaControlPanel.mPackageName, mediaControlPanel.mInstanceId);
                    if (!((KeyguardStateControllerImpl) mediaControlPanel.mKeyguardStateController).mShowing || !mediaControlPanel.mActivityIntentHelper.wouldPendingShowOverLockscreen(mediaControlPanel.mLockscreenUserManager.getCurrentUserId(), pendingIntent)) {
                        mediaControlPanel.mActivityStarter.postStartActivityDismissingKeyguard(pendingIntent, mediaControlPanel.buildLaunchAnimatorController(mediaControlPanel.mMediaViewHolder.getPlayer()));
                        break;
                    } else {
                        mediaControlPanel.mActivityStarter.startPendingIntentMaybeDismissingKeyguard(pendingIntent, true, null, mediaControlPanel.buildLaunchAnimatorController(mediaControlPanel.mMediaViewHolder.getPlayer()), null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                MediaControlPanel mediaControlPanel2 = this.f$0;
                MediaDeviceData mediaDeviceData = (MediaDeviceData) this.f$1;
                if (!mediaControlPanel2.mFalsingManager.isFalseTap(2)) {
                    mediaControlPanel2.mLogger.logOpenOutputSwitcher(mediaControlPanel2.mUid, mediaControlPanel2.mPackageName, mediaControlPanel2.mInstanceId);
                    if (mediaDeviceData.getIntent() == null) {
                        mediaControlPanel2.mMediaOutputDialogManager.createAndShow(mediaControlPanel2.mPackageName, true, mediaControlPanel2.mMediaViewHolder.getSeamlessButton(), UserHandle.getUserHandleForUid(mediaControlPanel2.mUid), mediaControlPanel2.mToken, false, false);
                        break;
                    } else {
                        PendingIntent intent = mediaDeviceData.getIntent();
                        boolean z = ((KeyguardStateControllerImpl) mediaControlPanel2.mKeyguardStateController).mShowing && mediaControlPanel2.mActivityIntentHelper.wouldPendingShowOverLockscreen(mediaControlPanel2.mLockscreenUserManager.getCurrentUserId(), intent);
                        if (!intent.isActivity()) {
                            Log.w("MediaControlPanel", "Device pending intent is not an activity.");
                            break;
                        } else if (!z) {
                            mediaControlPanel2.mActivityStarter.postStartActivityDismissingKeyguard(intent);
                            break;
                        } else {
                            try {
                                BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
                                broadcastOptionsMakeBasic.setInteractive(true);
                                broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                                intent.send(broadcastOptionsMakeBasic.toBundle());
                                break;
                            } catch (PendingIntent.CanceledException unused) {
                                Log.e("MediaControlPanel", "Device pending intent was canceled");
                                return;
                            }
                        }
                    }
                }
                break;
            default:
                MediaControlPanel mediaControlPanel3 = this.f$0;
                MediaControlPanel$$ExternalSyntheticLambda19 mediaControlPanel$$ExternalSyntheticLambda19 = (MediaControlPanel$$ExternalSyntheticLambda19) this.f$1;
                if (!mediaControlPanel3.mFalsingManager.isFalseTap(1)) {
                    mediaControlPanel3.mLogger.logLongPressDismiss(mediaControlPanel3.mUid, mediaControlPanel3.mPackageName, mediaControlPanel3.mInstanceId);
                    mediaControlPanel$$ExternalSyntheticLambda19.run();
                    break;
                }
                break;
        }
    }
}
