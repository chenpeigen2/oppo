package com.oplus.systemui.volume.subDisplay;

import android.view.View;
import com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumeDialogImplSubDisplay$$ExternalSyntheticLambda9 implements View.OnClickListener {
    public /* synthetic */ VolumeDialogImplSubDisplay f$0;
    public /* synthetic */ VolumeDialogImplSubDisplay.VolumeRow f$1;
    public /* synthetic */ int f$2;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r9) {
        /*
            r8 = this;
            com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay r9 = r8.f$0
            com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$VolumeRow r0 = r8.f$1
            int r8 = r8.f$2
            int r1 = r0.stream
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r0.iconState
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            r2 = 7
            com.android.systemui.volume.Events.writeEvent(r2, r1)
            r9.rescheduleTimeoutH()
            com.android.systemui.plugins.VolumeDialogController r1 = r9.mController
            int r2 = r0.stream
            r3 = 0
            r1.setActiveStream(r2, r3)
            int r1 = r0.stream
            r2 = 1
            r4 = 2
            if (r1 != r4) goto L53
            com.oplusos.systemui.common.feature.FeatureOption r1 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isOplusAlertSlider()
            if (r1 != 0) goto L53
            android.content.Context r8 = r9.mContext
            int r8 = com.oplusos.systemui.volume.VolumeSettingsValueProxy.getVibrateWhenSilentToggleState(r8)
            if (r8 == 0) goto L40
            r8 = r2
            goto L41
        L40:
            r8 = r3
        L41:
            com.android.systemui.plugins.VolumeDialogController$State r1 = r9.mState
            int r1 = r1.ringerModeInternal
            if (r1 != r4) goto L4c
            if (r8 == 0) goto L4a
            goto L4d
        L4a:
            r2 = r3
            goto L4d
        L4c:
            r2 = r4
        L4d:
            com.android.systemui.plugins.VolumeDialogController r8 = r9.mController
            r8.setRingerMode(r2, r3)
            goto Lb9
        L53:
            com.android.systemui.plugins.VolumeDialogController$StreamState r1 = r0.ss
            int r4 = r1.level
            int r1 = r1.levelMin
            if (r4 != r1) goto L5d
            r5 = r2
            goto L5e
        L5d:
            r5 = r3
        L5e:
            java.lang.String r6 = "_lastAudibleLevel"
            if (r5 == 0) goto L80
            android.content.Context r1 = r9.mWindowContext
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r7 = r0.stream
            java.lang.String r7 = android.media.AudioSystem.streamToString(r7)
            r4.append(r7)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            int r1 = com.android.systemui.Prefs.getInt(r1, r4, r2)
            r0.lastAudibleLevel = r1
            goto La0
        L80:
            if (r4 <= r1) goto La0
            android.content.Context r1 = r9.mWindowContext
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r4 = r0.stream
            java.lang.String r4 = android.media.AudioSystem.streamToString(r4)
            r2.append(r4)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            com.android.systemui.plugins.VolumeDialogController$StreamState r4 = r0.ss
            int r4 = r4.level
            com.android.systemui.Prefs.putInt(r1, r2, r4)
        La0:
            com.android.systemui.plugins.VolumeDialogController r9 = r9.mController
            if (r5 == 0) goto La7
            int r1 = r0.lastAudibleLevel
            goto Lab
        La7:
            com.android.systemui.plugins.VolumeDialogController$StreamState r1 = r0.ss
            int r1 = r1.levelMin
        Lab:
            r9.setStreamVolume(r8, r1, r3)
            if (r5 == 0) goto Lb3
            int r8 = r0.lastAudibleLevel
            goto Lb7
        Lb3:
            com.android.systemui.plugins.VolumeDialogController$StreamState r8 = r0.ss
            int r8 = r8.levelMin
        Lb7:
            r0.preLevel = r8
        Lb9:
            r8 = 0
            r0.userAttempt = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay$$ExternalSyntheticLambda9.onClick(android.view.View):void");
    }
}
