package com.oplus.systemui.volume.ability;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.plugins.VolumeDialogController;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class IconAbility {
    public static final Companion Companion = new Companion();
    private static final String IC_ANIM_MEDIA_BLUETOOTH = "ic_volume_media_bluetooth";
    private static final String IC_ANIM_MEDIA_BLUETOOTH_MUTE = "ic_volume_media_bluetooth_mute";
    private static final String LIGHT_SUFFIX = "_light.json";
    private static final String SUFFIX = ".json";
    private static final String TAG = "IconAbility";
    private final Context context;
    private final OplusVolumeDialogImpl volumeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public IconAbility(Context context, OplusVolumeDialogImpl oplusVolumeDialogImpl) {
        this.context = context;
        this.volumeInteractor = oplusVolumeDialogImpl;
    }

    public static boolean isStreamMuted(VolumeDialogController.StreamState streamState) {
        return streamState.level == 0 || streamState.muted;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getStreamLabelH(VolumeDialogController.StreamState streamState) throws Resources.NotFoundException {
        String string;
        if (streamState == null) {
            return "";
        }
        String str = streamState.remoteLabel;
        if (str != null) {
            LogUtil.i$default(LogUtil.TAG_VOLUME, TAG, "getStreamLabelH, ss.remoteLabel=".concat(str), null, 8);
            string = streamState.remoteLabel;
        } else {
            try {
                string = this.context.getResources().getString(streamState.name);
            } catch (Resources.NotFoundException unused) {
                LogUtil.e$default(LogUtil.TAG_VOLUME, TAG, "Can't find translation for stream " + streamState, null, 8);
                string = "";
            }
        }
        return string == null ? "" : string;
    }

    public final OplusVolumeDialogImpl getVolumeInteractor() {
        return this.volumeInteractor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0127 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x018d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x07a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:497:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0954  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x0a5d  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x0a62 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:660:0x0a68  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x0a75 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0a7f  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x0aad  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x0ac7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateVolumeRowH(com.oplus.systemui.volume.view.OplusVolumeRow r41, boolean r42, com.android.systemui.plugins.VolumeDialogController.State r43) {
        /*
            Method dump skipped, instructions count: 2841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.ability.IconAbility.updateVolumeRowH(com.oplus.systemui.volume.view.OplusVolumeRow, boolean, com.android.systemui.plugins.VolumeDialogController$State):void");
    }
}
