package com.oplus.systemui.media.controls.pipeline;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaController;
import com.android.systemui.R;
import com.android.systemui.media.controls.models.player.OplusMediaActionEx;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusMediaDataManagerStrategy implements BaseMediaDataManagerStrategy {
    private static final String ACTION_PLACEHOLDER = "placeholder";
    public static final Companion Companion = new Companion();
    private static final String DISABLE_PREBUTTON_PACKAGENAME = "tv.danmaku.bili";
    private static final String OPLUS_CUSTOM_ACTION_ICON_KEY = "icon";
    private static final String OPLUS_CUSTOM_ACTION_KEY = "showOnSystemUiMediaControlPanel";
    private static final String TAG = "OplusMediaDataManagerSt";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerStrategy$getStandardAction$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ MediaController $controller;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OplusNotificationLogger.logAodMediaPanel(OplusMediaDataManagerStrategy.TAG, "click media panel resume song");
                    this.$controller.getTransportControls().play();
                    break;
                case 1:
                    OplusNotificationLogger.logAodMediaPanel(OplusMediaDataManagerStrategy.TAG, "click media panel resume song when state is buffering");
                    this.$controller.getTransportControls().play();
                    break;
                case 2:
                    OplusNotificationLogger.logAodMediaPanel(OplusMediaDataManagerStrategy.TAG, "click media panel pause song");
                    this.$controller.getTransportControls().pause();
                    break;
                case 3:
                    OplusNotificationLogger.logAodMediaPanel(OplusMediaDataManagerStrategy.TAG, "click media panel pre song");
                    this.$controller.getTransportControls().skipToPrevious();
                    break;
                default:
                    OplusNotificationLogger.logAodMediaPanel(OplusMediaDataManagerStrategy.TAG, "click media panel next song");
                    this.$controller.getTransportControls().skipToNext();
                    break;
            }
        }
    }

    public OplusMediaDataManagerStrategy(Context context) {
        this.context = context;
    }

    public static final MediaAction createActionsFromState$lambda$4$nextCustomAction(Iterator it) {
        if (it.hasNext()) {
            return (MediaAction) it.next();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03a5 A[PHI: r12
  0x03a5: PHI (r12v1 com.android.systemui.media.controls.shared.model.MediaAction) = 
  (r12v0 com.android.systemui.media.controls.shared.model.MediaAction)
  (r12v3 com.android.systemui.media.controls.shared.model.MediaAction)
 binds: [B:130:0x039d, B:132:0x03a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0139 A[LOOP:0: B:25:0x0137->B:26:0x0139, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x030a  */
    @Override // com.oplus.systemui.media.controls.pipeline.BaseMediaDataManagerStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.systemui.media.controls.shared.model.MediaButton createActionsFromState(java.lang.String r35, com.android.systemui.media.controls.shared.model.MediaData r36, android.media.session.MediaController r37) {
        /*
            Method dump skipped, instructions count: 1278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerStrategy.createActionsFromState(java.lang.String, com.android.systemui.media.controls.shared.model.MediaData, android.media.session.MediaController):com.android.systemui.media.controls.shared.model.MediaButton");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.media.controls.pipeline.BaseMediaDataManagerStrategy
    public MediaAction getHeartAction(MediaController mediaController, String str) {
        if (((MediaActionPrioritySelectorImpl) MediaActionPrioritySelector.Companion.getInstance()).supportOplusActionConfig(mediaController.getPackageName())) {
            MediaMetadata metadata = mediaController.getMetadata();
            Rating rating = metadata != null ? metadata.getRating("android.media.metadata.USER_RATING") : null;
            if (rating == null) {
                MediaMetadata metadata2 = mediaController.getMetadata();
                rating = metadata2 != null ? metadata2.getRating("android.media.metadata.RATING") : null;
            }
            if (LogUtil.getNormalDebug()) {
                String strValueOf = rating != null ? Boolean.valueOf(rating.hasHeart()) : "null";
                OplusNotificationLogger.logAodMediaPanel(TAG, "Has heart rating = " + strValueOf + " for " + mediaController.getPackageName());
            }
            if (rating != null) {
                boolean zHasHeart = rating.hasHeart();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                if (str != null) {
                    MediaMetadata metadata3 = mediaController.getMetadata();
                    ref$ObjectRef.element = metadata3 != null ? metadata3.getString(str) : 0;
                }
                Context context = this.context;
                if (zHasHeart) {
                    Icon iconCreateWithResource = Icon.createWithResource(context, R.drawable.ic_normal_media_remove_from_collection);
                    OplusMediaDataManagerStrategy$getCustomAction$1$1 oplusMediaDataManagerStrategy$getCustomAction$1$1 = new OplusMediaDataManagerStrategy$getCustomAction$1$1(1);
                    oplusMediaDataManagerStrategy$getCustomAction$1$1.$it = ref$ObjectRef;
                    oplusMediaDataManagerStrategy$getCustomAction$1$1.$controller = mediaController;
                    VarHandle.storeStoreFence();
                    return new MediaAction(null, oplusMediaDataManagerStrategy$getCustomAction$1$1, this.context.getResources().getString(R.string.accessibility_control_change_unfavorite), null, null, new OplusMediaActionEx(false, iconCreateWithResource, null, null, false, Boolean.TRUE, false, str, 29), 16);
                }
                Icon iconCreateWithResource2 = Icon.createWithResource(context, R.drawable.ic_normal_media_add_to_collection);
                OplusMediaDataManagerStrategy$getCustomAction$1$1 oplusMediaDataManagerStrategy$getCustomAction$1$12 = new OplusMediaDataManagerStrategy$getCustomAction$1$1(2);
                oplusMediaDataManagerStrategy$getCustomAction$1$12.$it = ref$ObjectRef;
                oplusMediaDataManagerStrategy$getCustomAction$1$12.$controller = mediaController;
                VarHandle.storeStoreFence();
                return new MediaAction(null, oplusMediaDataManagerStrategy$getCustomAction$1$12, this.context.getResources().getString(R.string.accessibility_control_change_favorite), null, null, new OplusMediaActionEx(false, iconCreateWithResource2, null, null, false, Boolean.FALSE, false, str, 29), 16);
            }
        }
        return null;
    }

    public final MediaAction getStandardAction(MediaController mediaController, long j, long j2) {
        if (((j2 != 4 && j2 != 2) || (j & 512) <= 0) && (j & j2) == 0) {
            return null;
        }
        if (j2 == 4) {
            Icon iconCreateWithResource = Icon.createWithResource(this.context, R.drawable.qs_media_container_action_play);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.$controller = mediaController;
            VarHandle.storeStoreFence();
            return new MediaAction(null, anonymousClass1, this.context.getString(R.string.controls_media_button_play), null, null, new OplusMediaActionEx(false, iconCreateWithResource, this.context.getDrawable(R.drawable.aod_media_panel_action_play), null, false, null, true, null, 185), 16);
        }
        if (j2 == 2) {
            Icon iconCreateWithResource2 = Icon.createWithResource(this.context, R.drawable.qs_media_container_action_pause);
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(2);
            anonymousClass12.$controller = mediaController;
            VarHandle.storeStoreFence();
            return new MediaAction(null, anonymousClass12, this.context.getString(R.string.controls_media_button_pause), null, null, new OplusMediaActionEx(false, iconCreateWithResource2, this.context.getDrawable(R.drawable.aod_media_panel_action_pause), null, false, null, true, null, 185), 16);
        }
        if (j2 == 16) {
            Icon iconCreateWithResource3 = Icon.createWithResource(this.context, R.drawable.qs_media_container_action_pre);
            AnonymousClass1 anonymousClass13 = new AnonymousClass1(3);
            anonymousClass13.$controller = mediaController;
            VarHandle.storeStoreFence();
            return new MediaAction(null, anonymousClass13, this.context.getString(R.string.controls_media_button_prev), null, null, new OplusMediaActionEx(false, iconCreateWithResource3, this.context.getDrawable(R.drawable.aod_media_panel_action_pre), null, false, null, true, null, 185), 16);
        }
        if (j2 != 32) {
            return null;
        }
        Icon iconCreateWithResource4 = Icon.createWithResource(this.context, R.drawable.qs_media_container_action_after);
        AnonymousClass1 anonymousClass14 = new AnonymousClass1(4);
        anonymousClass14.$controller = mediaController;
        VarHandle.storeStoreFence();
        return new MediaAction(null, anonymousClass14, this.context.getString(R.string.controls_media_button_next), null, null, new OplusMediaActionEx(false, iconCreateWithResource4, this.context.getDrawable(R.drawable.aod_media_panel_action_after), null, false, null, true, null, 185), 16);
    }

    @Override // com.oplus.systemui.media.controls.pipeline.BaseMediaDataManagerStrategy
    public boolean onMatching(String str) {
        return true;
    }
}
