package com.android.systemui.media.dialog;

import android.app.Dialog;
import android.media.session.MediaSession;
import android.os.UserHandle;
import android.view.View;
import com.android.systemui.DependencyEx;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.media.MediaSwitchingDialogEx;
import com.android.systemui.media.dialog.MediaOutputDialogDelegate;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class MediaOutputDialogManager {
    public static final Companion Companion = new Companion();
    public static final String INTERACTION_JANK_TAG = "media_output";
    public static final String TAG = "MediaOutputDialogFactory";
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private MediaSwitchingController mController;
    private String mPackageName;
    private MediaSession.Token mToken;
    private MediaOutputDialogDelegate mediaOutputDialogDelegate;
    private final MediaOutputDialogDelegate.Factory mediaOutputDialogDelegateFactory;
    private final MediaSwitchingController.Factory mediaSwitchingControllerFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public MediaOutputDialogManager(DialogTransitionAnimator dialogTransitionAnimator, MediaSwitchingController.Factory factory, MediaOutputDialogDelegate.Factory factory2) {
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.mediaSwitchingControllerFactory = factory;
        this.mediaOutputDialogDelegateFactory = factory2;
    }

    public static /* synthetic */ View create$default(MediaOutputDialogManager mediaOutputDialogManager, String str, boolean z, View view, boolean z2, boolean z3, MediaSession.Token token, boolean z4, int i) {
        if ((i & 4) != 0) {
            view = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z3 = true;
        }
        boolean z5 = (i & 32) == 0;
        if ((i & 64) != 0) {
            token = null;
        }
        return mediaOutputDialogManager.create(str, z, view, z2, z3, z5, token, (i & 128) != 0 ? false : z4);
    }

    public final View create(String str, boolean z, View view, boolean z2, boolean z3, boolean z4, MediaSession.Token token, boolean z5) {
        MediaSwitchingDialogEx mediaSwitchingDialogEx = (MediaSwitchingDialogEx) DependencyEx.sDependency.getDependency(MediaSwitchingDialogEx.class);
        MediaSwitchingController mediaSwitchingControllerCreate = this.mController;
        if (mediaSwitchingControllerCreate == null || !Intrinsics.areEqual(str, this.mPackageName) || !Intrinsics.areEqual(token, this.mToken) || z5) {
            if (mediaSwitchingControllerCreate != null) {
                mediaSwitchingControllerCreate.stop();
            }
            mediaSwitchingControllerCreate = this.mediaSwitchingControllerFactory.create(str, null, token, MediaSwitchingType.OUTPUT);
            this.mController = mediaSwitchingControllerCreate;
            this.mPackageName = str;
            this.mToken = token;
            OplusNotificationLogger.logMediaPanel(TAG, "getMediaOutputController mPackageName: " + str + " mToken: " + token + " " + mediaSwitchingControllerCreate);
        }
        return mediaSwitchingDialogEx.showSysUIDetailDialog(mediaSwitchingControllerCreate, view, z2, z3, z4);
    }

    public final void createAndShow(UserHandle userHandle, String str, boolean z, DialogTransitionAnimator.Controller controller, boolean z2, MediaSession.Token token, MediaSwitchingType mediaSwitchingType, boolean z3) {
        MediaOutputDialogDelegate mediaOutputDialogDelegate = this.mediaOutputDialogDelegate;
        if (mediaOutputDialogDelegate != null) {
            mediaOutputDialogDelegate.dismiss();
        }
        MediaOutputDialogDelegate mediaOutputDialogDelegateCreate = this.mediaOutputDialogDelegateFactory.create(z, this.mediaSwitchingControllerFactory.create(str, userHandle, token, mediaSwitchingType), z2, null, z3);
        this.mediaOutputDialogDelegate = mediaOutputDialogDelegateCreate;
        SystemUIDialog systemUIDialogCreateDialog = mediaOutputDialogDelegateCreate.createDialog();
        if (controller == null) {
            systemUIDialogCreateDialog.show();
            return;
        }
        DialogTransitionAnimator dialogTransitionAnimator = this.dialogTransitionAnimator;
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        dialogTransitionAnimator.show((Dialog) systemUIDialogCreateDialog, controller, false);
    }

    public void createAndShowForSystemRouting(DialogTransitionAnimator.Controller controller, MediaOutputDialogDelegate.OnDialogEventListener onDialogEventListener, MediaSwitchingType mediaSwitchingType, UserHandle userHandle) {
        createAndShow(userHandle, null, false, controller, false, null, mediaSwitchingType, true);
    }

    public void createAndShowWithController(String str, boolean z, DialogTransitionAnimator.Controller controller, UserHandle userHandle, MediaSession.Token token, MediaOutputDialogDelegate.OnDialogEventListener onDialogEventListener, MediaSwitchingType mediaSwitchingType, boolean z2) {
        createAndShow(userHandle, str, z, controller, true, token, mediaSwitchingType, z2);
    }

    public final void dismiss() {
        MediaOutputDialogDelegate mediaOutputDialogDelegate = this.mediaOutputDialogDelegate;
        if (mediaOutputDialogDelegate != null) {
            mediaOutputDialogDelegate.dismiss();
        }
        this.mediaOutputDialogDelegate = null;
        MediaSwitchingController mediaSwitchingController = this.mController;
        if (mediaSwitchingController != null) {
            mediaSwitchingController.stop();
        }
    }

    public final MediaOutputDialogDelegate getMediaOutputDialogDelegate() {
        return this.mediaOutputDialogDelegate;
    }

    public final void setMediaOutputDialogDelegate(MediaOutputDialogDelegate mediaOutputDialogDelegate) {
        this.mediaOutputDialogDelegate = mediaOutputDialogDelegate;
    }

    public void createAndShow(String str, boolean z, View view, UserHandle userHandle, MediaSession.Token token, boolean z2, boolean z3) {
        create$default(this, str, z, view, false, true, token, z3, 32);
    }
}
