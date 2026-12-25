package com.oplus.systemui.media.output;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.media.dialog.MediaOutputAdapterBase;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.media.output.OplusMediaOutputAdapter;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputAdapter$MediaDeviceViewHolder$updateCheckBox$1 implements View.OnClickListener {
    public /* synthetic */ boolean $connected;
    public /* synthetic */ MediaDevice $device;
    public /* synthetic */ MediaOutputAdapterBase.GroupStatus $groupStatus;
    public /* synthetic */ OplusMediaOutputAdapter this$0;
    public /* synthetic */ OplusMediaOutputAdapter.MediaDeviceViewHolder this$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean zInAudioSharing = this.this$0.audioSharingInteractor.inAudioSharing();
        boolean zInAudioSharingTemporary = this.this$0.audioSharingInteractor.inAudioSharingTemporary();
        String name = this.$device.getName();
        OplusMediaOutputAdapter oplusMediaOutputAdapter = this.this$0;
        MediaDevice mediaDevice = this.$device;
        oplusMediaOutputAdapter.getClass();
        int role = OplusMediaOutputAdapter.getRole(mediaDevice);
        MediaOutputAdapterBase.GroupStatus groupStatus = this.$groupStatus;
        boolean z = this.$connected;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(role, "click device:", name, " role: ", " inAudioSharing: ");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", inAudioSharingTemporary: ", " groupStatus: ", sbM4621m, zInAudioSharing, zInAudioSharingTemporary);
        sbM4621m.append(groupStatus);
        sbM4621m.append(", connected: ");
        sbM4621m.append(z);
        LogUtil.i$default(LogUtil.TAG_QS, "OplusMediaOutputAdapter", sbM4621m.toString(), null, 8);
        MediaOutputAdapterBase.GroupStatus groupStatus2 = this.$groupStatus;
        if (groupStatus2 != null) {
            int i = OplusMediaOutputAdapter.MediaDeviceViewHolder.$r8$clinit;
            if (!groupStatus2.getSelected() || groupStatus2.getDeselectable()) {
                if (zInAudioSharingTemporary) {
                    OplusMediaOutputAdapter oplusMediaOutputAdapter2 = this.this$0;
                    MediaDevice mediaDevice2 = this.$device;
                    oplusMediaOutputAdapter2.getClass();
                    if (OplusMediaOutputAdapter.getRole(mediaDevice2) == 1) {
                        MediaDevice mediaDeviceAccess$findTransferTargetAfterTemporarySharingDeselect = OplusMediaOutputAdapter.access$findTransferTargetAfterTemporarySharingDeselect(this.this$0);
                        if (mediaDeviceAccess$findTransferTargetAfterTemporarySharingDeselect == null || mediaDeviceAccess$findTransferTargetAfterTemporarySharingDeselect.getDeviceType() != 1) {
                            OplusMediaOutputAdapter.MediaDeviceViewHolder mediaDeviceViewHolder = this.this$1;
                            MediaDevice mediaDevice3 = this.$device;
                            if (mediaDeviceAccess$findTransferTargetAfterTemporarySharingDeselect == null) {
                                LogUtil.w$default(LogUtil.TAG_QS, "OplusMediaOutputAdapter", "transferCustomOutput: no target for deselected=" + mediaDevice3, null, 8);
                            } else {
                                LogUtil.i$default(LogUtil.TAG_QS, "OplusMediaOutputAdapter", "transferCustomOutput deselected=" + mediaDevice3 + " --> target=" + mediaDeviceAccess$findTransferTargetAfterTemporarySharingDeselect, null, 8);
                                mediaDeviceViewHolder.transferOutput(mediaDeviceAccess$findTransferTargetAfterTemporarySharingDeselect);
                            }
                        } else {
                            String name2 = this.$device.getName();
                            int deviceType = mediaDeviceAccess$findTransferTargetAfterTemporarySharingDeselect.getDeviceType();
                            boolean z2 = this.$connected;
                            StringBuilder sbM4621m2 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(deviceType, "deselect deselectedDevice: ", name2, ", deviceType:", " connected: ");
                            sbM4621m2.append(z2);
                            LogUtil.i$default(LogUtil.TAG_QS, "OplusMediaOutputAdapter", sbM4621m2.toString(), null, 8);
                            this.this$1.onGroupActionTriggered(!this.$groupStatus.getSelected(), this.$device);
                        }
                    } else {
                        LogUtil.i$default(LogUtil.TAG_QS, "OplusMediaOutputAdapter", KeyguardLogger$$ExternalSyntheticOutline0.m("deselect deselectedDevice: ", this.$device.getName(), ", connected: ", this.$connected), null, 8);
                        this.this$1.onGroupActionTriggered(!this.$groupStatus.getSelected(), this.$device);
                    }
                } else {
                    String name3 = this.$device.getName();
                    boolean selected = this.$groupStatus.getSelected();
                    boolean z3 = this.$connected;
                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onGroupActionTriggered device: ", name3, ", selected:", selected, " connected: ");
                    sbM.append(z3);
                    LogUtil.i$default(LogUtil.TAG_QS, "OplusMediaOutputAdapter", sbM.toString(), null, 8);
                    this.this$1.onGroupActionTriggered(!this.$groupStatus.getSelected(), this.$device);
                }
            }
        }
        MediaOutputAdapterBase.GroupStatus groupStatus3 = this.$groupStatus;
        if (groupStatus3 != null) {
            EffectiveAnimationView effectiveAnimationView = this.this$1.checkBox;
            String str = groupStatus3.getSelected() ? "qs/qs_media_output_item_check_box_un_check.json" : "qs/qs_media_output_item_check_box_checked.json";
            effectiveAnimationView.effectiveOnCompositionLoadedListeners.clear();
            OplusMediaOutputAdapter$MediaDeviceViewHolder$updateAnimation$1 oplusMediaOutputAdapter$MediaDeviceViewHolder$updateAnimation$1 = new OplusMediaOutputAdapter$MediaDeviceViewHolder$updateAnimation$1();
            oplusMediaOutputAdapter$MediaDeviceViewHolder$updateAnimation$1.$view = effectiveAnimationView;
            VarHandle.storeStoreFence();
            if (effectiveAnimationView.composition != null) {
                oplusMediaOutputAdapter$MediaDeviceViewHolder$updateAnimation$1.onCompositionLoaded();
            }
            effectiveAnimationView.effectiveOnCompositionLoadedListeners.add(oplusMediaOutputAdapter$MediaDeviceViewHolder$updateAnimation$1);
            effectiveAnimationView.setAnimation(str);
        }
    }
}
