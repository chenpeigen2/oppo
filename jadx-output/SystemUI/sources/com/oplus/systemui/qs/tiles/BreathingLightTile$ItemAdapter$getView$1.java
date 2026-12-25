package com.oplus.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.tiles.BreathingLightTile;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BreathingLightTile$ItemAdapter$getView$1 implements View.OnClickListener {
    public /* synthetic */ int $position;
    public /* synthetic */ BreathingLightTile.ItemAdapter this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BreathingLightTile.OnItemClickListener onItemClickListener = this.this$0.mItemClickListener;
        if (onItemClickListener != null) {
            int i = this.$position;
            BreathingLightTile$BreathingLightDetailAdapter$createDetailView$1 breathingLightTile$BreathingLightDetailAdapter$createDetailView$1 = (BreathingLightTile$BreathingLightDetailAdapter$createDetailView$1) onItemClickListener;
            BreathingLightTile breathingLightTile = breathingLightTile$BreathingLightDetailAdapter$createDetailView$1.this$0;
            boolean zIsItemChecked = breathingLightTile.isItemChecked(i);
            int i2 = !zIsItemChecked ? 1 : 0;
            String str = breathingLightTile.TAG;
            Context context = breathingLightTile$BreathingLightDetailAdapter$createDetailView$1.$context;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "click item,pos=", ",title=", context != null ? context.getString(BreathingLightTile.itemRes[i]) : null, ",newValue=");
                sbM.append(i2);
                sbM16m.append(sbM.toString());
                Log.d("SystemUi--Statusbar", sbM16m.toString());
            }
            int i3 = BreathingLightTile.itemRes[i];
            if (i3 == R.string.qs_center_breathing_light_incall) {
                AbsSettingsValueProxy.Companion.setGlobalIntValue(breathingLightTile.mContext, "customize_breath_light_incoming_call", i2);
            } else if (i3 == R.string.qs_center_breathing_light_notification) {
                AbsSettingsValueProxy.Companion.setGlobalIntValue(breathingLightTile.mContext, "customize_breath_light_mms", i2);
            } else if (i3 == R.string.qs_center_breathing_light_music) {
                Context context2 = breathingLightTile.mContext;
                if (zIsItemChecked) {
                    AbsSettingsValueProxy.Companion.setGlobalIntValue(context2, "customize_breath_light_music_reminder", i2);
                } else {
                    AbsSettingsValueProxy.Companion companion = AbsSettingsValueProxy.Companion;
                    int globalIntValue = companion.getGlobalIntValue(context2, "breathing_light_multi_led_music_status", 1);
                    String str2 = breathingLightTile.TAG;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                        BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(globalIntValue, "lastMusicState=", "SystemUi--Statusbar", Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR));
                    }
                    companion.setGlobalIntValue(breathingLightTile.mContext, "customize_breath_light_music_reminder", globalIntValue);
                }
            } else if (i3 == R.string.multi_led_always_on) {
                AbsSettingsValueProxy.Companion.setGlobalIntValue(breathingLightTile.mContext, "customize_breath_light_always_on", i2);
                Intent intent = new Intent();
                intent.setAction(i2 == 1 ? "oplus.intent.action.settings.BREATHING_LIGHT_SETTINGS_ON" : "oplus.intent.action.settings.BREATHING_LIGHT_SETTINGS_OFF");
                intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
                breathingLightTile.broadcastSender.sendBroadcast(intent);
            }
            BreathingLightTile.ItemAdapter itemAdapter = breathingLightTile.mAdapter;
            if (itemAdapter != null) {
                itemAdapter.notifyDataSetChanged();
            }
        }
    }
}
